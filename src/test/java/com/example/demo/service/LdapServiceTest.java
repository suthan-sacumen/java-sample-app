package com.example.demo.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.example.demo.exception.LdapAuthenticationException;
import com.example.demo.exception.UserNotFoundException;
import com.example.demo.model.LdapUser;
import java.util.List;
import javax.naming.NamingException;
import javax.naming.directory.Attributes;
import javax.naming.directory.BasicAttributes;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.ldap.core.AttributesMapper;
import org.springframework.ldap.core.LdapTemplate;
import org.springframework.ldap.query.LdapQuery;

@ExtendWith(MockitoExtension.class)
@DisplayName("LdapService Unit Tests")
class LdapServiceTest {

    @Mock
    private LdapTemplate ldapTemplate;

    @InjectMocks
    private LdapService ldapService;

    private static final String BASE_DN = "dc=example,dc=com";
    private static final String TEST_USERNAME = "jdoe";
    private static final String TEST_DN = "uid=" + TEST_USERNAME + ",ou=users," + BASE_DN;
    private static final String TEST_PASSWORD = "s3cret";
    private static final String TEST_EMAIL = "jdoe@example.com";

    private Attributes createUserAttributes(String uid, String mail) {
        Attributes attrs = new BasicAttributes();
        attrs.put("uid", uid);
        attrs.put("mail", mail);
        return attrs;
    }

    private LdapUser expectedUser(String uid, String dn, String mail) {
        return LdapUser.builder()
                .uid(uid)
                .dn(dn)
                .email(mail)
                .build();
    }

    @Nested
    @DisplayName("findUserByUsername")
    class FindUserByUsername {

        @Test
        @DisplayName("Should return user when found in LDAP")
        void shouldReturnUserWhenFound() {
            Attributes attrs = createUserAttributes(TEST_USERNAME, TEST_EMAIL);
            when(ldapTemplate.search(any(LdapQuery.class), any(AttributesMapper.class)))
                    .thenReturn(List.of(expectedUser(TEST_USERNAME, TEST_DN, TEST_EMAIL)));

            LdapUser result = ldapService.findUserByUsername(TEST_USERNAME);

            assertThat(result).isNotNull();
            assertThat(result.getUid()).isEqualTo(TEST_USERNAME);
            assertThat(result.getDn()).isEqualTo(TEST_DN);
            assertThat(result.getEmail()).isEqualTo(TEST_EMAIL);

            verify(ldapTemplate).search(any(LdapQuery.class), any(AttributesMapper.class));
        }

        @Test
        @DisplayName("Should throw UserNotFoundException when user not found")
        void shouldThrowExceptionWhenUserNotFound() {
            when(ldapTemplate.search(any(LdapQuery.class), any(AttributesMapper.class)))
                    .thenReturn(List.of());

            assertThatThrownBy(() -> ldapService.findUserByUsername("nonexistent"))
                    .isInstanceOf(UserNotFoundException.class)
                    .hasMessageContaining("nonexistent");
        }
    }

    @Nested
    @DisplayName("authenticate")
    class Authenticate {

        @Test
        @DisplayName("Should authenticate successfully with correct credentials")
        void shouldAuthenticateSuccessfully() {
            when(ldapTemplate.authenticate(any(LdapQuery.class), eq(TEST_PASSWORD)))
                    .thenReturn(true);

            boolean result = ldapService.authenticate(TEST_USERNAME, TEST_PASSWORD);

            assertThat(result).isTrue();
        }

        @Test
        @DisplayName("Should throw LdapAuthenticationException on invalid credentials")
        void shouldThrowExceptionOnInvalidCredentials() {
            when(ldapTemplate.authenticate(any(LdapQuery.class), eq("wrong")))
                    .thenReturn(false);

            assertThatThrownBy(() -> ldapService.authenticate(TEST_USERNAME, "wrong"))
                    .isInstanceOf(LdapAuthenticationException.class)
                    .hasMessageContaining("Invalid credentials");
        }

        @Test
        @DisplayName("Should wrap NamingException into LdapAuthenticationException")
        void shouldWrapNamingException() {
            when(ldapTemplate.authenticate(any(LdapQuery.class), anyString()))
                    .thenThrow(new org.springframework.ldap.NamingException(
                            new NamingException("Connection failed")));

            assertThatThrownBy(() -> ldapService.authenticate(TEST_USERNAME, TEST_PASSWORD))
                    .isInstanceOf(LdapAuthenticationException.class)
                    .hasMessageContaining("LDAP authentication failed");
        }
    }

    @Nested
    @DisplayName("getAllUsers")
    class GetAllUsers {

        @Test
        @DisplayName("Should return list of all users")
        void shouldReturnAllUsers() {
            LdapUser user1 = expectedUser("jdoe", "uid=jdoe,ou=users," + BASE_DN, "jdoe@example.com");
            LdapUser user2 = expectedUser("asmith", "uid=asmith,ou=users," + BASE_DN, "asmith@example.com");
            when(ldapTemplate.search(any(LdapQuery.class), any(AttributesMapper.class)))
                    .thenReturn(List.of(user1, user2));

            List<LdapUser> users = ldapService.getAllUsers();

            assertThat(users).hasSize(2)
                    .extracting(LdapUser::getUid)
                    .containsExactly("jdoe", "asmith");
        }
    }
}
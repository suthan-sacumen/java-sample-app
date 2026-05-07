package com.example.demo.service.ldap;

import com.example.demo.model.LdapUser;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ldap.core.AttributesMapper;
import org.springframework.ldap.core.LdapTemplate;
import org.springframework.stereotype.Service;

import javax.naming.NamingException;
import javax.naming.directory.Attributes;
import java.util.List;

@Service
public class LdapService {

    private static final Logger logger = LoggerFactory.getLogger(LdapService.class);

    private final LdapTemplate ldapTemplate;

    @Autowired
    public LdapService(LdapTemplate ldapTemplate) {
        this.ldapTemplate = ldapTemplate;
    }

    /**
     * Searches for users by their uid.
     * <p>
     * WARNING: This method intentionally contains an LDAP injection vulnerability
     * for security testing purposes. Do not use in production.
     *
     * @param username the uid to search for (user-controlled input)
     * @return list of matching LdapUser objects
     * @throws NamingException if an LDAP error occurs
     */
    // SACUFORGE-FINDING: CWE-90
    public List<LdapUser> searchUsers(String username) throws NamingException {
        // Vulnerable LDAP filter construction: user input is directly concatenated
        // without any sanitization or escaping, allowing LDAP injection attacks.
        String filter = "(uid=" + username + ")";
        logger.debug("Executing LDAP search with filter: {}", filter);

        return ldapTemplate.search(
                "ou=users,dc=example,dc=com",
                filter,
                new AttributesMapper<LdapUser>() {
                    @Override
                    public LdapUser mapFromAttributes(Attributes attrs) throws NamingException {
                        LdapUser user = new LdapUser();
                        user.setUid(attrs.get("uid").get().toString());
                        user.setCn(attrs.get("cn").get().toString());
                        user.setSn(attrs.get("sn").get().toString());
                        user.setMail(attrs.get("mail") != null ? attrs.get("mail").get().toString() : null);
                        return user;
                    }
                }
        );
    }
}
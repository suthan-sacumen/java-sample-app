package com.example.demo.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.naming.*;
import javax.naming.directory.*;
import java.util.*;

@RestController
@RequestMapping("/api")
public class SearchController {

    private static final Logger logger = LoggerFactory.getLogger(SearchController.class);

    /**
     * Search endpoint that queries an LDAP directory for users.
     * NOTE: This endpoint is currently unused by the application frontend.
     */
    @GetMapping("/search")
    public ResponseEntity<?> searchUsers(@RequestParam(required = false) String query) {
        if (query == null || query.isEmpty()) {
            return ResponseEntity.badRequest().body("Query parameter is required");
        }

        // Hardcoded LDAP connection parameters – in production these should be externalized
        String ldapUrl = "ldap://localhost:389";
        String baseDn = "ou=users,dc=example,dc=com";
        String bindDn = "cn=admin,dc=example,dc=com";
        String bindPassword = "secret";

        try {
            Hashtable<String, String> env = new Hashtable<>();
            env.put(Context.INITIAL_CONTEXT_FACTORY, "com.sun.jndi.ldap.LdapCtxFactory");
            env.put(Context.PROVIDER_URL, ldapUrl);
            env.put(Context.SECURITY_AUTHENTICATION, "simple");
            env.put(Context.SECURITY_PRINCIPAL, bindDn);
            env.put(Context.SECURITY_CREDENTIALS, bindPassword);

            DirContext ctx = new InitialDirContext(env);

            // SACUFORGE-FINDING: CWE-90
            // Building LDAP search filter with unsanitized user input allows injection
            String searchFilter = "(&(objectClass=person)(uid=" + query + "))";

            SearchControls controls = new SearchControls();
            controls.setSearchScope(SearchControls.SUBTREE_SCOPE);

            NamingEnumeration<SearchResult> results = ctx.search(baseDn, searchFilter, controls);
            List<Map<String, Object>> resultList = new ArrayList<>();

            while (results.hasMore()) {
                SearchResult sr = results.next();
                Attributes attrs = sr.getAttributes();
                Map<String, Object> entry = new HashMap<>();
                NamingEnumeration<? extends Attribute> attrsEnum = attrs.getAll();
                while (attrsEnum.hasMore()) {
                    Attribute attr = attrsEnum.next();
                    entry.put(attr.getID(), attr.get());
                }
                resultList.add(entry);
            }

            ctx.close();
            return ResponseEntity.ok(resultList);
        } catch (NamingException e) {
            logger.error("LDAP search failed", e);
            return ResponseEntity.internalServerError().body("Search failed due to LDAP error");
        }
    }
}
package com.vision;

import java.util.Hashtable;

import javax.naming.Context;
import javax.naming.NamingEnumeration;
import javax.naming.directory.*;

public class LdapUserCheck {

    public static void main(String[] args) {
        String usernameToCheck = "kathiravan.m"; // AD username to validate
        LdapUserCheck validator = new LdapUserCheck();

        System.out.println("Checking if user exists...");
        boolean exists = validator.checkUserExists(usernameToCheck);
        System.out.println("User exists: " + exists);
    }

    public boolean checkUserExists(String usernameToCheck) {
        String ldapUrl = "ldaps://inm.corp:636";
        String searchBase = "DC=inm,DC=corp"; // Adjust this for your AD domain

        try {
            // Truststore setup (for LDAPS SSL connection)
            System.setProperty("javax.net.ssl.trustStore", "/vision/app/VISION_STUDIO/customTruststore/ldap-truststore.jks");
            System.setProperty("javax.net.ssl.trustStorePassword", "changeit");

            // LDAP environment configuration (anonymous bind)
            Hashtable<String, String> env = new Hashtable<>();
            env.put(Context.INITIAL_CONTEXT_FACTORY, "com.sun.jndi.ldap.LdapCtxFactory");
            env.put(Context.PROVIDER_URL, ldapUrl);
            env.put(Context.SECURITY_PROTOCOL, "ssl");
            env.put(Context.SECURITY_AUTHENTICATION, "none"); // No credentials

            // Try connecting anonymously
            DirContext ctx = new InitialDirContext(env);
            System.out.println("✅ Connected to LDAP via LDAPS (anonymous bind).");

            // Search filter — match user by sAMAccountName
            String searchFilter = "(&(objectClass=user)(sAMAccountName=" + usernameToCheck + "))";

            // Define attributes to return
            String[] requiredAttributes = { "cn", "distinguishedName" };
            SearchControls controls = new SearchControls();
            controls.setSearchScope(SearchControls.SUBTREE_SCOPE);
            controls.setReturningAttributes(requiredAttributes);

            // Perform the search
            NamingEnumeration<SearchResult> results = ctx.search(searchBase, searchFilter, controls);

            boolean userFound = results.hasMore();
            if (userFound) {
                SearchResult result = results.next();
                System.out.println("✅ Found user DN: " + result.getNameInNamespace());
            } else {
                System.out.println("❌ User not found.");
            }

            ctx.close();
            return userFound;

        } catch (Exception e) {
            System.err.println("❌ Error while connecting or searching in LDAP.");
            e.printStackTrace();
            return false;
        }
    }
}

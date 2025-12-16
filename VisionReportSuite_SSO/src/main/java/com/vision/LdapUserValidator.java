package com.vision;

import java.util.Hashtable;

import javax.naming.Context;
import javax.naming.NamingEnumeration;
import javax.naming.directory.DirContext;
import javax.naming.directory.InitialDirContext;
import javax.naming.directory.SearchControls;
import javax.naming.directory.SearchResult;

public class LdapUserValidator {

    public static void main(String[] args) {
        String ldapUrl = "ldaps://inm.corp:636"; // your AD LDAPS URL
        String searchBase = "DC=inm,DC=corp";   // your domain base DN
        String usernameToCheck = "kathiravan.m"; // change to your username

        System.out.println("🔍 Checking if user exists in Active Directory...");
        boolean exists = checkUserExists(ldapUrl, searchBase, usernameToCheck);
        System.out.println("User exists: " + exists);
    }

    public static boolean checkUserExists(String ldapUrl, String searchBase, String username) {
        boolean exists = false;

        try {
            // 🔒 Configure your JKS truststore (certificate)
            System.setProperty("javax.net.ssl.trustStore", "/vision/app/VISION_STUDIO/customTruststore/ldap-truststore.jks");
            System.setProperty("javax.net.ssl.trustStorePassword", "changeit");

            // 🔧 Setup LDAP environment
            Hashtable<String, String> env = new Hashtable<>();
            env.put(Context.INITIAL_CONTEXT_FACTORY, "com.sun.jndi.ldap.LdapCtxFactory");
            env.put(Context.PROVIDER_URL, ldapUrl);
            env.put(Context.SECURITY_PROTOCOL, "ssl");
            env.put(Context.SECURITY_AUTHENTICATION, "none"); // 👈 No bind user or password

            // 🔌 Connect to LDAP
            DirContext ctx = new InitialDirContext(env);
            System.out.println("✅ Connected to LDAP via LDAPS (anonymous bind).");

            // 🔍 Search for the username
            String searchFilter = "(sAMAccountName=" + username + ")";
            SearchControls controls = new SearchControls();
            controls.setSearchScope(SearchControls.SUBTREE_SCOPE);
            controls.setReturningAttributes(new String[]{"sAMAccountName"});

            NamingEnumeration<SearchResult> results = ctx.search(searchBase, searchFilter, controls);

            if (results.hasMore()) {
                exists = true;
                System.out.println("✅ User found in Active Directory.");
            } else {
                System.out.println("❌ User not found in Active Directory.");
            }

            results.close();
            ctx.close();
        } catch (Exception e) {
            System.out.println("❌ Error while connecting or searching in LDAP.");
            e.printStackTrace();
        }

        return exists;
    }
}

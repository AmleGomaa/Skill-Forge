package com.skillforge;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;

import java.io.FileReader;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.List;

/**
 * Main entry point for the Skill Forge application.
 * This class initializes the application and handles startup logic.
 */
public class Main {
    
    private static final Gson gson = new GsonBuilder().setPrettyPrinting().create();
    
    public static void main(String[] args) {
            System.out.println("===========================================");
            System.out.println("  Welcome to Skill Forge LMS");
            System.out.println("===========================================");
            System.out.println();
            
            // Test 1: Hello World
            System.out.println("✓ Hello World from Skill Forge!");
            System.out.println();
            
            // Test 2: Gson Library Test
            System.out.println("✓ Testing Gson library...");
            testGsonLibrary();
            System.out.println();
            
            // Test 3: Read dummy JSON data
            System.out.println("✓ Reading dummy JSON data from file...");
            readDummyData();
            System.out.println();
            
            System.out.println("===========================================");
            System.out.println("  All tests passed successfully!");
            System.out.println("  Project setup is complete.");
            System.out.println("===========================================");
    }
    
    /**
     * Test Gson library functionality
     */
    private static void testGsonLibrary() {
        // Create a test object
        TestUser user = new TestUser("john_doe", "john@example.com", "STUDENT");
        
        // Convert to JSON
        String json = gson.toJson(user);
        System.out.println("  Serialized object to JSON:");
        System.out.println("  " + json);
        
        // Convert back to object
        TestUser deserializedUser = gson.fromJson(json, TestUser.class);
        System.out.println("  Deserialized JSON to object:");
        System.out.println("  " + deserializedUser);
    }
    
    /**
     * Read and display dummy JSON data from file
     */
    private static void readDummyData() {
        try (FileReader reader = new FileReader("data/dummy.json")) {
            Type listType = new TypeToken<List<TestUser>>(){}.getType();
            List<TestUser> users = gson.fromJson(reader, listType);
            
            System.out.println("  Found " + users.size() + " users in dummy data:");
            System.out.println();
            
            for (int i = 0; i < users.size(); i++) {
                TestUser user = users.get(i);
                System.out.println("  User " + (i + 1) + ":");
                System.out.println("    Username: " + user.username);
                System.out.println("    Email: " + user.email);
                System.out.println("    Role: " + user.role);
                System.out.println();
            }
            
        } catch (IOException e) {
            System.err.println("  Error reading dummy data: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }
    
    /**
     * Test user class for demonstration purposes
     */
    static class TestUser {
        private String username;
        private String email;
        private String role;
        
        public TestUser(String username, String email, String role) {
            this.username = username;
            this.email = email;
            this.role = role;
        }
        
        @Override
        public String toString() {
            return "TestUser{username='" + username + "', email='" + email + 
                   "', role='" + role + "'}";
        }
    }
}

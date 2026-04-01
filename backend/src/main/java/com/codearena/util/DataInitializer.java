package com.codearena.util;

import com.codearena.model.User;
import com.codearena.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

/**
 * DataInitializer seeds the database with initial data after Spring context is ready.
 * This ensures that all tables are created before data is inserted.
 */
@Component
public class DataInitializer {
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    /**
     * Initialize database with seed data after application startup.
     * Triggered only once when application context is ready.
     */
    @EventListener(ApplicationReadyEvent.class)
    public void initializeData() {
        // Check if data already exists to avoid duplicate inserts
        if (userRepository.findByUsername("admin").isEmpty()) {
            createDefaultUsers();
        }
    }
    
    /**
     * Create default users for demo/testing purposes.
     * Creates: admin user, paid user, and free user with hashed passwords.
     */
    private void createDefaultUsers() {
        // Admin user - full access to platform
        User admin = new User();
        admin.setUsername("admin");
        admin.setEmail("admin@codearena.com");
        admin.setPassword(passwordEncoder.encode("Admin@1234"));
        admin.setRole(User.Role.ADMIN);
        admin.setSubscription(User.Subscription.PAID);
        userRepository.save(admin);
        
        // Paid user - access to all features including AI explanations
        User paidUser = new User();
        paidUser.setUsername("paid_user");
        paidUser.setEmail("paid@codearena.com");
        paidUser.setPassword(passwordEncoder.encode("Paid@1234"));
        paidUser.setRole(User.Role.USER);
        paidUser.setSubscription(User.Subscription.PAID);
        userRepository.save(paidUser);
        
        // Free user - limited access, no AI explanations
        User freeUser = new User();
        freeUser.setUsername("free_user");
        freeUser.setEmail("free@codearena.com");
        freeUser.setPassword(passwordEncoder.encode("Free@1234"));
        freeUser.setRole(User.Role.USER);
        freeUser.setSubscription(User.Subscription.FREE);
        userRepository.save(freeUser);
    }
}


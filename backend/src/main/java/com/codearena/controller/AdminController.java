package com.codearena.controller;

import com.codearena.model.Problem;
import com.codearena.model.StarterCode;
import com.codearena.model.TestCase;
import com.codearena.model.User;
import com.codearena.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * AdminController handles admin-only operations.
 * Requires ADMIN role for all endpoints.
 * Manages problems, test cases, and user subscriptions.
 */
@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = {"http://localhost:5173", "http://localhost:3000"})
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {
    
    @Autowired
    private ProblemRepository problemRepository;
    
    @Autowired
    private TestCaseRepository testCaseRepository;
    
    @Autowired
    private StarterCodeRepository starterCodeRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    /**
     * Create a new problem.
     * 
     * POST /api/admin/problems
     * 
     * @param problemData Problem information
     * @return Created problem
     */
    @PostMapping("/problems")
    public ResponseEntity<Problem> createProblem(@RequestBody Problem problemData) {
        Problem problem = problemRepository.save(problemData);
        return new ResponseEntity<>(problem, HttpStatus.CREATED);
    }
    
    /**
     * Update an existing problem.
     * 
     * PUT /api/admin/problems/:id
     * 
     * @param id Problem ID
     * @param problemData Updated problem information
     * @return Updated problem
     */
    @PutMapping("/problems/{id}")
    public ResponseEntity<Problem> updateProblem(@PathVariable Long id, @RequestBody Problem problemData) {
        Problem problem = problemRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Problem not found"));
        
        problem.setTitle(problemData.getTitle());
        problem.setDescription(problemData.getDescription());
        problem.setDifficulty(problemData.getDifficulty());
        problem.setTags(problemData.getTags());
        problem.setConstraints(problemData.getConstraints());
        problem.setExamples(problemData.getExamples());
        problem.setHints(problemData.getHints());
        problem.setIsPremium(problemData.getIsPremium());
        
        problem = problemRepository.save(problem);
        return ResponseEntity.ok(problem);
    }
    
    /**
     * Delete a problem.
     * 
     * DELETE /api/admin/problems/:id
     * 
     * @param id Problem ID
     * @return No content
     */
    @DeleteMapping("/problems/{id}")
    public ResponseEntity<Void> deleteProblem(@PathVariable Long id) {
        problemRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
    
    /**
     * Add a test case to a problem.
     * 
     * POST /api/admin/problems/:id/testcases
     * 
     * @param problemId Problem ID
     * @param testCaseData Test case information
     * @return Created test case
     */
    @PostMapping("/problems/{problemId}/testcases")
    public ResponseEntity<TestCase> addTestCase(
            @PathVariable Long problemId,
            @RequestBody TestCase testCaseData) {
        
        Problem problem = problemRepository.findById(problemId)
                .orElseThrow(() -> new RuntimeException("Problem not found"));
        
        testCaseData.setProblem(problem);
        TestCase testCase = testCaseRepository.save(testCaseData);
        return new ResponseEntity<>(testCase, HttpStatus.CREATED);
    }
    
    /**
     * Delete a test case.
     * 
     * DELETE /api/admin/testcases/:id
     * 
     * @param id Test case ID
     * @return No content
     */
    @DeleteMapping("/testcases/{id}")
    public ResponseEntity<Void> deleteTestCase(@PathVariable Long id) {
        testCaseRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
    
    /**
     * Set or update starter code for a problem language.
     * 
     * POST /api/admin/problems/:problemId/starter-code
     * 
     * @param problemId Problem ID
     * @param data Starter code data with language and code
     * @return Created or updated starter code
     */
    @PostMapping("/problems/{problemId}/starter-code")
    public ResponseEntity<StarterCode> setStarterCode(
            @PathVariable Long problemId,
            @RequestBody Map<String, String> data) {
        
        Problem problem = problemRepository.findById(problemId)
                .orElseThrow(() -> new RuntimeException("Problem not found"));
        
        String language = data.get("language");
        String code = data.get("code");
        
        StarterCode.Language lang = StarterCode.Language.valueOf(language.toUpperCase());
        StarterCode starterCode = starterCodeRepository.findByProblemIdAndLanguage(problemId, lang)
                .orElse(new StarterCode());
        
        starterCode.setProblem(problem);
        starterCode.setLanguage(lang);
        starterCode.setCode(code);
        
        starterCode = starterCodeRepository.save(starterCode);
        return new ResponseEntity<>(starterCode, HttpStatus.CREATED);
    }
    
    /**
     * Get list of all users.
     * 
     * GET /api/admin/users
     * 
     * @return List of all users
     */
    @GetMapping("/users")
    public ResponseEntity<List<User>> getAllUsers() {
        List<User> users = userRepository.findAll();
        return ResponseEntity.ok(users);
    }
    
    /**
     * Toggle user subscription between FREE and PAID.
     * 
     * PUT /api/admin/users/:id/subscription
     * 
     * @param id User ID
     * @return Updated user
     */
    @PutMapping("/users/{id}/subscription")
    public ResponseEntity<User> toggleSubscription(@PathVariable Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        // Toggle subscription
        User.Subscription newSubscription = user.getSubscription() == User.Subscription.FREE 
                ? User.Subscription.PAID 
                : User.Subscription.FREE;
        
        user.setSubscription(newSubscription);
        user = userRepository.save(user);
        return ResponseEntity.ok(user);
    }
    
    /**
     * Toggle user role between USER and ADMIN.
     * 
     * PUT /api/admin/users/:id/role
     * 
     * @param id User ID
     * @return Updated user
     */
    @PutMapping("/users/{id}/role")
    public ResponseEntity<User> toggleRole(@PathVariable Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        // Toggle role
        User.Role newRole = user.getRole() == User.Role.USER 
                ? User.Role.ADMIN 
                : User.Role.USER;
        
        user.setRole(newRole);
        user = userRepository.save(user);
        return ResponseEntity.ok(user);
    }
}


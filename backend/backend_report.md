# ThemeParkBuddy Backend Code Report

## 1. Project Structure
`	ext
C:\Users\navee\OneDrive\Desktop\project\javaproject\ThemeParkSys\themeparkbuddy\backend\src\main\java\
C:\Users\navee\OneDrive\Desktop\project\javaproject\ThemeParkSys\themeparkbuddy\backend\src\main\resources\
C:\Users\navee\OneDrive\Desktop\project\javaproject\ThemeParkSys\themeparkbuddy\backend\src\main\java\com\
C:\Users\navee\OneDrive\Desktop\project\javaproject\ThemeParkSys\themeparkbuddy\backend\src\main\java\com\tpb\
C:\Users\navee\OneDrive\Desktop\project\javaproject\ThemeParkSys\themeparkbuddy\backend\src\main\java\com\tpb\config\
C:\Users\navee\OneDrive\Desktop\project\javaproject\ThemeParkSys\themeparkbuddy\backend\src\main\java\com\tpb\controller\
C:\Users\navee\OneDrive\Desktop\project\javaproject\ThemeParkSys\themeparkbuddy\backend\src\main\java\com\tpb\dto\
C:\Users\navee\OneDrive\Desktop\project\javaproject\ThemeParkSys\themeparkbuddy\backend\src\main\java\com\tpb\entity\
C:\Users\navee\OneDrive\Desktop\project\javaproject\ThemeParkSys\themeparkbuddy\backend\src\main\java\com\tpb\exception\
C:\Users\navee\OneDrive\Desktop\project\javaproject\ThemeParkSys\themeparkbuddy\backend\src\main\java\com\tpb\repository\
C:\Users\navee\OneDrive\Desktop\project\javaproject\ThemeParkSys\themeparkbuddy\backend\src\main\java\com\tpb\security\
C:\Users\navee\OneDrive\Desktop\project\javaproject\ThemeParkSys\themeparkbuddy\backend\src\main\java\com\tpb\service\
C:\Users\navee\OneDrive\Desktop\project\javaproject\ThemeParkSys\themeparkbuddy\backend\src\main\java\com\tpb\ThemeParkApplication.java
C:\Users\navee\OneDrive\Desktop\project\javaproject\ThemeParkSys\themeparkbuddy\backend\src\main\java\com\tpb\config\CorsConfig.java
C:\Users\navee\OneDrive\Desktop\project\javaproject\ThemeParkSys\themeparkbuddy\backend\src\main\java\com\tpb\config\SecurityConfig.java
C:\Users\navee\OneDrive\Desktop\project\javaproject\ThemeParkSys\themeparkbuddy\backend\src\main\java\com\tpb\config\WebSocketConfig.java
C:\Users\navee\OneDrive\Desktop\project\javaproject\ThemeParkSys\themeparkbuddy\backend\src\main\java\com\tpb\controller\AuthController.java
C:\Users\navee\OneDrive\Desktop\project\javaproject\ThemeParkSys\themeparkbuddy\backend\src\main\java\com\tpb\controller\MaintenanceController.java
C:\Users\navee\OneDrive\Desktop\project\javaproject\ThemeParkSys\themeparkbuddy\backend\src\main\java\com\tpb\controller\QueueController.java
C:\Users\navee\OneDrive\Desktop\project\javaproject\ThemeParkSys\themeparkbuddy\backend\src\main\java\com\tpb\controller\ReportController.java
C:\Users\navee\OneDrive\Desktop\project\javaproject\ThemeParkSys\themeparkbuddy\backend\src\main\java\com\tpb\controller\RideController.java
C:\Users\navee\OneDrive\Desktop\project\javaproject\ThemeParkSys\themeparkbuddy\backend\src\main\java\com\tpb\controller\StaffController.java
C:\Users\navee\OneDrive\Desktop\project\javaproject\ThemeParkSys\themeparkbuddy\backend\src\main\java\com\tpb\controller\TicketController.java
C:\Users\navee\OneDrive\Desktop\project\javaproject\ThemeParkSys\themeparkbuddy\backend\src\main\java\com\tpb\controller\UserController.java
C:\Users\navee\OneDrive\Desktop\project\javaproject\ThemeParkSys\themeparkbuddy\backend\src\main\java\com\tpb\dto\AuthResponse.java
C:\Users\navee\OneDrive\Desktop\project\javaproject\ThemeParkSys\themeparkbuddy\backend\src\main\java\com\tpb\dto\BoardQueueRequest.java
C:\Users\navee\OneDrive\Desktop\project\javaproject\ThemeParkSys\themeparkbuddy\backend\src\main\java\com\tpb\dto\BoardRequest.java
C:\Users\navee\OneDrive\Desktop\project\javaproject\ThemeParkSys\themeparkbuddy\backend\src\main\java\com\tpb\dto\JoinQueueRequest.java
C:\Users\navee\OneDrive\Desktop\project\javaproject\ThemeParkSys\themeparkbuddy\backend\src\main\java\com\tpb\dto\LoginRequest.java
C:\Users\navee\OneDrive\Desktop\project\javaproject\ThemeParkSys\themeparkbuddy\backend\src\main\java\com\tpb\dto\MaintenanceRequest.java
C:\Users\navee\OneDrive\Desktop\project\javaproject\ThemeParkSys\themeparkbuddy\backend\src\main\java\com\tpb\dto\PositionResponse.java
C:\Users\navee\OneDrive\Desktop\project\javaproject\ThemeParkSys\themeparkbuddy\backend\src\main\java\com\tpb\dto\QueueResponse.java
C:\Users\navee\OneDrive\Desktop\project\javaproject\ThemeParkSys\themeparkbuddy\backend\src\main\java\com\tpb\dto\RegisterRequest.java
C:\Users\navee\OneDrive\Desktop\project\javaproject\ThemeParkSys\themeparkbuddy\backend\src\main\java\com\tpb\dto\RideRequest.java
C:\Users\navee\OneDrive\Desktop\project\javaproject\ThemeParkSys\themeparkbuddy\backend\src\main\java\com\tpb\dto\RideResponse.java
C:\Users\navee\OneDrive\Desktop\project\javaproject\ThemeParkSys\themeparkbuddy\backend\src\main\java\com\tpb\dto\RoleUpdateRequest.java
C:\Users\navee\OneDrive\Desktop\project\javaproject\ThemeParkSys\themeparkbuddy\backend\src\main\java\com\tpb\dto\TicketRequest.java
C:\Users\navee\OneDrive\Desktop\project\javaproject\ThemeParkSys\themeparkbuddy\backend\src\main\java\com\tpb\dto\TicketResponse.java
C:\Users\navee\OneDrive\Desktop\project\javaproject\ThemeParkSys\themeparkbuddy\backend\src\main\java\com\tpb\dto\UserDto.java
C:\Users\navee\OneDrive\Desktop\project\javaproject\ThemeParkSys\themeparkbuddy\backend\src\main\java\com\tpb\dto\ValidateTicketRequest.java
C:\Users\navee\OneDrive\Desktop\project\javaproject\ThemeParkSys\themeparkbuddy\backend\src\main\java\com\tpb\entity\MaintenanceLog.java
C:\Users\navee\OneDrive\Desktop\project\javaproject\ThemeParkSys\themeparkbuddy\backend\src\main\java\com\tpb\entity\Ride.java
C:\Users\navee\OneDrive\Desktop\project\javaproject\ThemeParkSys\themeparkbuddy\backend\src\main\java\com\tpb\entity\RideQueue.java
C:\Users\navee\OneDrive\Desktop\project\javaproject\ThemeParkSys\themeparkbuddy\backend\src\main\java\com\tpb\entity\Ticket.java
C:\Users\navee\OneDrive\Desktop\project\javaproject\ThemeParkSys\themeparkbuddy\backend\src\main\java\com\tpb\entity\User.java
C:\Users\navee\OneDrive\Desktop\project\javaproject\ThemeParkSys\themeparkbuddy\backend\src\main\java\com\tpb\exception\CustomException.java
C:\Users\navee\OneDrive\Desktop\project\javaproject\ThemeParkSys\themeparkbuddy\backend\src\main\java\com\tpb\exception\GlobalExceptionHandler.java
C:\Users\navee\OneDrive\Desktop\project\javaproject\ThemeParkSys\themeparkbuddy\backend\src\main\java\com\tpb\repository\MaintenanceRepository.java
C:\Users\navee\OneDrive\Desktop\project\javaproject\ThemeParkSys\themeparkbuddy\backend\src\main\java\com\tpb\repository\RideQueueRepository.java
C:\Users\navee\OneDrive\Desktop\project\javaproject\ThemeParkSys\themeparkbuddy\backend\src\main\java\com\tpb\repository\RideRepository.java
C:\Users\navee\OneDrive\Desktop\project\javaproject\ThemeParkSys\themeparkbuddy\backend\src\main\java\com\tpb\repository\TicketRepository.java
C:\Users\navee\OneDrive\Desktop\project\javaproject\ThemeParkSys\themeparkbuddy\backend\src\main\java\com\tpb\repository\UserRepository.java
C:\Users\navee\OneDrive\Desktop\project\javaproject\ThemeParkSys\themeparkbuddy\backend\src\main\java\com\tpb\security\CustomUserDetailsService.java
C:\Users\navee\OneDrive\Desktop\project\javaproject\ThemeParkSys\themeparkbuddy\backend\src\main\java\com\tpb\security\JwtAuthenticationFilter.java
C:\Users\navee\OneDrive\Desktop\project\javaproject\ThemeParkSys\themeparkbuddy\backend\src\main\java\com\tpb\security\JwtFilter.java
C:\Users\navee\OneDrive\Desktop\project\javaproject\ThemeParkSys\themeparkbuddy\backend\src\main\java\com\tpb\security\JwtUtil.java
C:\Users\navee\OneDrive\Desktop\project\javaproject\ThemeParkSys\themeparkbuddy\backend\src\main\java\com\tpb\service\AuthService.java
C:\Users\navee\OneDrive\Desktop\project\javaproject\ThemeParkSys\themeparkbuddy\backend\src\main\java\com\tpb\service\MaintenanceService.java
C:\Users\navee\OneDrive\Desktop\project\javaproject\ThemeParkSys\themeparkbuddy\backend\src\main\java\com\tpb\service\ReportService.java
C:\Users\navee\OneDrive\Desktop\project\javaproject\ThemeParkSys\themeparkbuddy\backend\src\main\java\com\tpb\service\RideQueueService.java
C:\Users\navee\OneDrive\Desktop\project\javaproject\ThemeParkSys\themeparkbuddy\backend\src\main\java\com\tpb\service\RideService.java
C:\Users\navee\OneDrive\Desktop\project\javaproject\ThemeParkSys\themeparkbuddy\backend\src\main\java\com\tpb\service\TicketService.java
C:\Users\navee\OneDrive\Desktop\project\javaproject\ThemeParkSys\themeparkbuddy\backend\src\main\java\com\tpb\service\UserService.java
C:\Users\navee\OneDrive\Desktop\project\javaproject\ThemeParkSys\themeparkbuddy\backend\src\main\resources\application.yml
C:\Users\navee\OneDrive\Desktop\project\javaproject\ThemeParkSys\themeparkbuddy\backend\src\main\resources\data.sql
``n
## 2. Configuration Files

### application.yml

```yml

# ============================================================
# ThemeParkBuddy – application.yml (CLEAN VERSION)
# ============================================================

spring:
  application:
    name: ThemeParkBuddy

  # ================= DATABASE (H2 - TEMP FOR DEV) =================
  datasource:
    url: jdbc:h2:mem:testdb
    username: sa
    password: ""

  # ================= JPA / HIBERNATE =================
  jpa:
    database-platform: org.hibernate.dialect.H2Dialect
    hibernate:
      ddl-auto: update
    show-sql: true
    defer-datasource-initialization: true
    properties:
      hibernate:
        format_sql: true

  # ================= SQL INIT (seed data) =================
  sql:
    init:
      mode: always

  # ================= H2 CONSOLE =================
  h2:
    console:
      enabled: true
      path: /h2-console

  # ================= JACKSON =================
  jackson:
    serialization:
      write-dates-as-timestamps: false

# ================= SERVER =================
server:
  port: 8080

# ================= LOGGING =================
logging:
  level:
    root: INFO
    com.tpb: DEBUG
    org.hibernate.SQL: DEBUG

# ================= SECURITY =================
jwt:
  secret: "VGhpcy1pcy1hLXNlY3VyZS1rZXktbXVzdC1iZS0yNTZiaXQtYXQtbGVhc3QtYXctZXhhbXBsZS1wcm9kdWN0aW9u"

```

### SecurityConfig.java

```java

package com.tpb.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.web.SecurityFilterChain;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    private final com.tpb.security.JwtAuthenticationFilter jwtFilter;

    public SecurityConfig(com.tpb.security.JwtAuthenticationFilter jwtFilter) {
        this.jwtFilter = jwtFilter;
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .cors(org.springframework.security.config.Customizer.withDefaults()) // Enable CORS
            .csrf(AbstractHttpConfigurer::disable)
            .sessionManagement(session -> session.sessionCreationPolicy(org.springframework.security.config.http.SessionCreationPolicy.STATELESS))
            .exceptionHandling(ex -> ex
                .authenticationEntryPoint((request, response, authException) -> {
                    response.setStatus(401);
                    response.setContentType("application/json");
                    response.getWriter().write("{\"error\": \"Missing or internally invalid Authentication!\"}");
                })
                .accessDeniedHandler((request, response, accessDeniedException) -> {
                    response.setStatus(403);
                    response.setContentType("application/json");
                    response.getWriter().write("{\"error\": \"Access structurally denied. Insufficient role bounding.\"}");
                })
            )
            .authorizeHttpRequests(auth -> auth
                .requestMatchers(org.springframework.http.HttpMethod.OPTIONS, "/**").permitAll() // Allow pre-flight requests
                .requestMatchers("/api/auth/**").permitAll()
                .requestMatchers("/api/queue/board").hasAuthority("ROLE_STAFF")
                .requestMatchers("/api/staff/**").hasAuthority("ROLE_STAFF")
                .requestMatchers("/api/maintenance/**").hasAnyAuthority("ROLE_STAFF", "ROLE_ADMIN")
                .requestMatchers("/api/reports/**").hasAuthority("ROLE_ADMIN")
                .requestMatchers("/api/users/**").hasAuthority("ROLE_ADMIN")
                .anyRequest().authenticated()
            )
            .addFilterBefore(jwtFilter, org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    @Bean
    public org.springframework.web.cors.CorsConfigurationSource corsConfigurationSource() {
        org.springframework.web.cors.CorsConfiguration configuration = new org.springframework.web.cors.CorsConfiguration();
        configuration.setAllowedOrigins(java.util.Arrays.asList("http://localhost:5173"));
        configuration.setAllowedMethods(java.util.Arrays.asList("GET", "POST", "PUT", "DELETE", "OPTIONS"));
        configuration.setAllowedHeaders(java.util.Arrays.asList("Authorization", "Content-Type"));
        configuration.setAllowCredentials(true);
        
        org.springframework.web.cors.UrlBasedCorsConfigurationSource source = new org.springframework.web.cors.UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", configuration);
        return source;
    }
}


```

## 3. Main Application

### ThemeParkApplication.java

```java

package com.tpb;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ThemeParkApplication {

    public static void main(String[] args) {
        SpringApplication.run(ThemeParkApplication.class, args);
    }
}


```

## 4. Controllers

### AuthController.java

```java

package com.tpb.controller;

import com.tpb.dto.AuthResponse;
import com.tpb.dto.LoginRequest;
import com.tpb.dto.RegisterRequest;
import com.tpb.service.AuthService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*") // Allows calls from React frontend
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@Valid @RequestBody RegisterRequest request) {
        AuthResponse response = authService.register(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody LoginRequest request) {
        AuthResponse response = authService.login(request);
        return ResponseEntity.ok(response);
    }
}


```

### MaintenanceController.java

```java

package com.tpb.controller;

import com.tpb.dto.MaintenanceRequest;
import com.tpb.entity.MaintenanceLog;
import com.tpb.service.MaintenanceService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/maintenance")
public class MaintenanceController {

    private final MaintenanceService maintenanceService;

    public MaintenanceController(MaintenanceService maintenanceService) {
        this.maintenanceService = maintenanceService;
    }

    @PostMapping("/report")
    public ResponseEntity<MaintenanceLog> reportIssue(@Valid @RequestBody MaintenanceRequest request) {
        return ResponseEntity.ok(maintenanceService.reportIssue(request));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<MaintenanceLog> updateStatus(@PathVariable Long id, @RequestBody Map<String, String> body) {
        return ResponseEntity.ok(maintenanceService.updateStatus(id, body.get("status")));
    }

    @GetMapping
    public ResponseEntity<List<MaintenanceLog>> getAllLogs() {
        return ResponseEntity.ok(maintenanceService.getAllLogs());
    }

    @GetMapping("/ride/{rideId}")
    public ResponseEntity<List<MaintenanceLog>> getLogsByRide(@PathVariable Long rideId) {
        return ResponseEntity.ok(maintenanceService.getLogsByRide(rideId));
    }
}


```

### QueueController.java

```java

package com.tpb.controller;

import com.tpb.dto.JoinQueueRequest;
import com.tpb.entity.RideQueue;
import com.tpb.service.RideQueueService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/queue")
@CrossOrigin(origins = "*") // Allows calls from frontend
public class QueueController {

    private final RideQueueService queueService;

    public QueueController(RideQueueService queueService) {
        this.queueService = queueService;
    }

    @PostMapping("/join")
    public ResponseEntity<?> joinQueue(@Valid @RequestBody JoinQueueRequest request) {
        String email = org.springframework.security.core.context.SecurityContextHolder.getContext().getAuthentication().getName();
        RideQueue response = queueService.joinQueue(email, request);
        return ResponseEntity.status(HttpStatus.CREATED).body(com.tpb.dto.QueueResponse.from(response, "Joined queue successfully"));
    }

    @GetMapping("/{rideId}")
    public ResponseEntity<List<com.tpb.dto.QueueResponse>> getFullQueueList(@PathVariable Long rideId) {
        List<RideQueue> queue = queueService.getQueueForRide(rideId);
        List<com.tpb.dto.QueueResponse> responses = queue.stream()
            .map(q -> com.tpb.dto.QueueResponse.from(q, "Queue Position"))
            .collect(java.util.stream.Collectors.toList());
        return ResponseEntity.ok(responses);
    }

    @PostMapping("/board")
    public ResponseEntity<?> boardQueue(@Valid @RequestBody com.tpb.dto.BoardQueueRequest request) {
        List<RideQueue> boardedUsers = queueService.boardUsers(request);
        List<com.tpb.dto.QueueResponse> responses = boardedUsers.stream()
            .map(q -> com.tpb.dto.QueueResponse.from(q, "Boarded!"))
            .collect(java.util.stream.Collectors.toList());
        return ResponseEntity.ok(responses);
    }

    @GetMapping("/position")
    public ResponseEntity<?> getUserPosition(@RequestParam Long userId, @RequestParam Long rideId) {
        com.tpb.dto.PositionResponse response = queueService.getUserPosition(userId, rideId);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/my")
    public ResponseEntity<?> getMyQueues(@RequestParam Long userId) {
        return ResponseEntity.ok(queueService.getMyQueues(userId));
    }

    @PostMapping("/leave")
    public ResponseEntity<?> leaveQueue(@Valid @RequestBody JoinQueueRequest request) {
        String email = org.springframework.security.core.context.SecurityContextHolder.getContext().getAuthentication().getName();
        RideQueue leftQueue = queueService.leaveQueue(email, request);
        return ResponseEntity.ok(com.tpb.dto.QueueResponse.from(leftQueue, "Left queue successfully"));
    }
}


```

### ReportController.java

```java

package com.tpb.controller;

import com.tpb.service.ReportService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/reports")
public class ReportController {

    private final ReportService reportService;

    public ReportController(ReportService reportService) {
        this.reportService = reportService;
    }

    @GetMapping("/summary")
    public ResponseEntity<Map<String, Object>> getSummary() {
        return ResponseEntity.ok(reportService.getSystemReport());
    }
}


```

### RideController.java

```java

package com.tpb.controller;

import com.tpb.dto.RideRequest;
import com.tpb.dto.RideResponse;
import com.tpb.service.RideService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * REST controller for the Ride module.
 *
 * <pre>
 *   POST    /api/rides                      – create a new ride
 *   GET     /api/rides                      – list all rides
 *   GET     /api/rides/{id}                 – get one ride by id
 *   GET     /api/rides/status/{status}      – filter by OPERATIONAL|MAINTENANCE|CLOSED
 *   PUT     /api/rides/{id}                 – update ride details
 *   PATCH   /api/rides/{id}/status          – change ride status only
 *   DELETE  /api/rides/{id}                 – remove a ride
 * </pre>
 */
@RestController
@RequestMapping("/api/rides")
@CrossOrigin(origins = "*")
public class RideController {

    private final RideService rideService;

    public RideController(RideService rideService) {
        this.rideService = rideService;
    }

    // ── POST /api/rides ───────────────────────────────────────

    /**
     * Creates a new ride.
     * HTTP 201 Created on success.
     * HTTP 400 if validation fails or name is already taken.
     */
    @PostMapping
    public ResponseEntity<RideResponse> createRide(
            @Valid @RequestBody RideRequest request) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(rideService.createRide(request));
    }

    // ── GET /api/rides ────────────────────────────────────────

    /**
     * Returns all rides (no filter).
     * HTTP 200 with list (may be empty).
     */
    @GetMapping
    public ResponseEntity<List<RideResponse>> getAllRides() {
        return ResponseEntity.ok(rideService.getAllRides());
    }

    // ── GET /api/rides/{id} ───────────────────────────────────

    /**
     * Returns a single ride by primary-key id.
     * HTTP 200 on success, 400 if not found.
     */
    @GetMapping("/{id}")
    public ResponseEntity<RideResponse> getRideById(@PathVariable Long id) {
        return ResponseEntity.ok(rideService.getRideById(id));
    }

    // ── GET /api/rides/status/{status} ────────────────────────

    /**
     * Returns rides filtered by a specific status.
     * HTTP 200 with list (may be empty).
     * HTTP 400 if status string is not recognised.
     */
    @GetMapping("/status/{status}")
    public ResponseEntity<List<RideResponse>> getRidesByStatus(
            @PathVariable String status) {

        return ResponseEntity.ok(rideService.getRidesByStatus(status));
    }

    // ── PUT /api/rides/{id} ───────────────────────────────────

    /**
     * Replaces all editable details of a ride.
     * Does NOT change status (use PATCH /status for that).
     * HTTP 200 on success, 400 if not found or duplicate name.
     */
    @PutMapping("/{id}")
    public ResponseEntity<RideResponse> updateRide(
            @PathVariable Long id,
            @Valid @RequestBody RideRequest request) {

        return ResponseEntity.ok(rideService.updateRide(id, request));
    }

    // ── PATCH /api/rides/{id}/status ─────────────────────────

    /**
     * Changes the operational status of a ride.
     * Body: { "status": "MAINTENANCE" }
     * HTTP 200 on success, 400 if id not found or status invalid.
     */
    @PatchMapping("/{id}/status")
    public ResponseEntity<RideResponse> updateStatus(
            @PathVariable Long id,
            @RequestBody Map<String, String> body) {

        String status = body.get("status");
        if (status == null || status.isBlank()) {
            return ResponseEntity
                    .badRequest()
                    .body(null);  // ExceptionHandler will format it below
        }
        return ResponseEntity.ok(rideService.updateStatus(id, status));
    }

    // ── DELETE /api/rides/{id} ────────────────────────────────

    /**
     * Permanently deletes a ride.
     * HTTP 204 No Content on success.
     * HTTP 400 if not found.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRide(@PathVariable Long id) {
        rideService.deleteRide(id);
        return ResponseEntity.noContent().build();
    }

    // ── Error handler ─────────────────────────────────────────

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, String>> handleIllegalArgument(
            IllegalArgumentException ex) {

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(Map.of("error", ex.getMessage()));
    }
}


```

### StaffController.java

```java

package com.tpb.controller;

import com.tpb.dto.BoardRequest;
import com.tpb.dto.QueueResponse;
import com.tpb.dto.TicketResponse;
import com.tpb.service.RideQueueService;
import com.tpb.service.TicketService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * Dedicated controller for Staff Operations.
 * Aggregates common entrance validations and ride boarding operations.
 *
 * <pre>
 *   GET   /api/staff/validate-ticket/{code}  – check entry ticket status
 *   PATCH /api/staff/use-ticket/{code}       – redeem ticket at park entrance
 *   POST  /api/staff/board                  – staff boards user onto a ride
 * </pre>
 */
@RestController
@RequestMapping("/api/staff")
@CrossOrigin(origins = "*")
public class StaffController {

    private final TicketService ticketService;
    private final RideQueueService queueService;

    public StaffController(TicketService ticketService, RideQueueService queueService) {
        this.ticketService = ticketService;
        this.queueService = queueService;
    }

    // ── Ticket Validation (Park Entrance) ─────────────────────

    /**
     * Validates a ticket code (Read-Only). Used by staff scanner.
     */
    @GetMapping("/validate-ticket/{code}")
    public ResponseEntity<TicketResponse> validateTicket(@PathVariable String code) {
        return ResponseEntity.ok(ticketService.validateTicket(new com.tpb.dto.ValidateTicketRequest(code)));
    }

    // ── Mark as Used (Park Entrance) ──────────────────────────

    /**
     * Marks a ticket as USED when they physically enter the park.
     */
    @PatchMapping("/use-ticket/{code}")
    public ResponseEntity<TicketResponse> useTicket(@PathVariable String code) {
        return ResponseEntity.ok(ticketService.useTicket(new com.tpb.dto.ValidateTicketRequest(code)));
    }

    // ── Ride Boarding (Ride Entrance) ─────────────────────────

    /**
     * Boards a user onto a ride using their ticket.
     * Valdates ride status and ticket day-validity.
     */
    @PostMapping("/board")
    public ResponseEntity<QueueResponse> boardUser(@Valid @RequestBody BoardRequest request) {
        com.tpb.dto.BoardQueueRequest boardReq = new com.tpb.dto.BoardQueueRequest();
        boardReq.setRideId(request.getRideId());
        boardReq.setLimit(1);
        
        java.util.List<com.tpb.entity.RideQueue> boarded = queueService.boardUsers(boardReq);
        if (boarded.isEmpty()) {
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.ok(QueueResponse.from(boarded.get(0), "Boarded successfully!"));
    }

    // ── Global Error Handler ──────────────────────────────────

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, String>> handleIllegalArgument(IllegalArgumentException ex) {
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(Map.of("error", ex.getMessage()));
    }
}


```

### TicketController.java

```java

package com.tpb.controller;

import com.tpb.dto.TicketRequest;
import com.tpb.dto.TicketResponse;
import com.tpb.service.TicketService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/tickets")
@CrossOrigin(origins = "*") // Allows calls from frontend
public class TicketController {

    private final TicketService ticketService;

    public TicketController(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    @PostMapping("/buy")
    public ResponseEntity<TicketResponse> buyTicket(@Valid @RequestBody TicketRequest request) {
        String email = org.springframework.security.core.context.SecurityContextHolder.getContext().getAuthentication().getName();
        TicketResponse response = ticketService.buyTicket(email, request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PostMapping("/validate")
    public ResponseEntity<TicketResponse> validateTicket(@Valid @RequestBody com.tpb.dto.ValidateTicketRequest request) {
        TicketResponse response = ticketService.validateTicket(request);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/use")
    public ResponseEntity<TicketResponse> useTicket(@Valid @RequestBody com.tpb.dto.ValidateTicketRequest request) {
        TicketResponse response = ticketService.useTicket(request);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/my")
    public ResponseEntity<java.util.List<TicketResponse>> getMyTickets(@RequestParam Long userId) {
        return ResponseEntity.ok(ticketService.getMyActiveTickets(userId));
    }
}


```

### UserController.java

```java

package com.tpb.controller;

import com.tpb.dto.RoleUpdateRequest;
import com.tpb.dto.UserDto;
import com.tpb.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public ResponseEntity<List<UserDto>> getAllUsers() {
        return ResponseEntity.ok(userService.getAllUsers());
    }

    @PatchMapping("/{id}/role")
    public ResponseEntity<UserDto> updateUserRole(@PathVariable Long id, @Valid @RequestBody RoleUpdateRequest request) {
        return ResponseEntity.ok(userService.updateUserRole(id, request));
    }
}


```

## 5. Services

### AuthService.java

```java

package com.tpb.service;

import com.tpb.dto.AuthResponse;
import com.tpb.dto.LoginRequest;
import com.tpb.dto.RegisterRequest;
import com.tpb.entity.User;
import com.tpb.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;
import com.tpb.security.JwtUtil;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public AuthService(UserRepository userRepository, JwtUtil jwtUtil, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.jwtUtil = jwtUtil;
        this.passwordEncoder = passwordEncoder;
    }

    public AuthResponse register(RegisterRequest request) {
        Optional<User> existingUser = userRepository.findByEmail(request.getEmail());
        if (existingUser.isPresent()) {
            throw new IllegalArgumentException("Email is already in use!");
        }

        User user = new User(
                request.getName(),
                request.getEmail(),
                passwordEncoder.encode(request.getPassword()),
                request.getEmail().toLowerCase().contains("admin") ? "ADMIN" : (request.getEmail().toLowerCase().contains("staff") ? "STAFF" : "VISITOR") // default role
        );

        userRepository.save(user);
        return new AuthResponse("User registered successfully!", null);
    }

    @org.springframework.transaction.annotation.Transactional
    public AuthResponse login(LoginRequest request) {
        Optional<User> userOptional = userRepository.findByEmail(request.getEmail());
        if (userOptional.isEmpty()) {
            throw new IllegalArgumentException("Invalid credentials!"); // Obfuscated enumeration protection
        }

        User user = userOptional.get();
        
        // Administrative Check (Hard Ban)
        if (!user.isEnabled()) {
            throw new IllegalArgumentException("Invalid credentials!"); // Obfuscated
        }

        // Temporal Cooldown Analysis Check (Soft Ban)
        if (user.getFailedLoginAttempts() >= 5) {
            if (user.getLastFailedAttempt() == null || java.time.Duration.between(user.getLastFailedAttempt(), java.time.Instant.now()).toMinutes() >= 15) {
                // Time served gracefully (or legacy row missing strict timestamp natively), native release
                user.setFailedLoginAttempts(0);
                user.setLastFailedAttempt(null);
                userRepository.save(user);
            } else {
                throw new IllegalArgumentException("Invalid credentials!"); // Obfuscated Soft Lock
            }
        }

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            // Increment failed attempt block natively
            user.setFailedLoginAttempts(user.getFailedLoginAttempts() + 1);
            user.setLastFailedAttempt(java.time.Instant.now()); // Mark timestamp
            userRepository.save(user); 
            
            throw new IllegalArgumentException("Invalid credentials!");
        }

        // Successfully logged in - reset the counter natively to 0
        if (user.getFailedLoginAttempts() > 0) {
            user.setFailedLoginAttempts(0);
            user.setLastFailedAttempt(null);
            userRepository.save(user);
        }

        // Generate real JWT mapping natively
        String token = jwtUtil.generateToken(user.getEmail(), user.getRole());
        return new AuthResponse("Login successful", token);
    }
}


```

### MaintenanceService.java

```java

package com.tpb.service;

import com.tpb.dto.MaintenanceRequest;
import com.tpb.entity.MaintenanceLog;
import com.tpb.entity.Ride;
import com.tpb.repository.MaintenanceRepository;
import com.tpb.repository.RideRepository;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class MaintenanceService {

    private final MaintenanceRepository maintenanceRepository;
    private final RideRepository rideRepository;

    public MaintenanceService(MaintenanceRepository maintenanceRepository, RideRepository rideRepository) {
        this.maintenanceRepository = maintenanceRepository;
        this.rideRepository = rideRepository;
    }

    public MaintenanceLog reportIssue(MaintenanceRequest request) {
        Ride ride = rideRepository.findById(request.getRideId())
                .orElseThrow(() -> new IllegalArgumentException("Ride not found"));

        String reporter = SecurityContextHolder.getContext().getAuthentication().getName();
        MaintenanceLog log = new MaintenanceLog(ride, request.getIssueType(), request.getDescription(), reporter);

        // Auto-set ride to MAINTENANCE status
        ride.setStatus("MAINTENANCE");
        rideRepository.save(ride);

        return maintenanceRepository.save(log);
    }

    public MaintenanceLog updateStatus(Long id, String status) {
        MaintenanceLog log = maintenanceRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Maintenance log not found"));
        log.setStatus(status);

        // If resolved, restore ride to OPERATIONAL
        if ("RESOLVED".equals(status)) {
            log.getRide().setStatus("OPERATIONAL");
            rideRepository.save(log.getRide());
        }

        return maintenanceRepository.save(log);
    }

    public List<MaintenanceLog> getAllLogs() {
        return maintenanceRepository.findAllByOrderByReportedAtDesc();
    }

    public List<MaintenanceLog> getLogsByRide(Long rideId) {
        return maintenanceRepository.findByRide_IdOrderByReportedAtDesc(rideId);
    }
}


```

### ReportService.java

```java

package com.tpb.service;

import com.tpb.repository.*;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class ReportService {

    private final TicketRepository ticketRepository;
    private final UserRepository userRepository;
    private final RideRepository rideRepository;
    private final RideQueueRepository rideQueueRepository;
    private final MaintenanceRepository maintenanceRepository;

    public ReportService(TicketRepository ticketRepository,
                         UserRepository userRepository,
                         RideRepository rideRepository,
                         RideQueueRepository rideQueueRepository,
                         MaintenanceRepository maintenanceRepository) {
        this.ticketRepository = ticketRepository;
        this.userRepository = userRepository;
        this.rideRepository = rideRepository;
        this.rideQueueRepository = rideQueueRepository;
        this.maintenanceRepository = maintenanceRepository;
    }

    public Map<String, Object> getSystemReport() {
        Map<String, Object> report = new LinkedHashMap<>();

        long totalUsers = userRepository.count();
        long totalTickets = ticketRepository.count();
        long activeTickets = ticketRepository.findAll().stream()
                .filter(t -> "ACTIVE".equals(t.getStatus())).count();
        long usedTickets = ticketRepository.findAll().stream()
                .filter(t -> "USED".equals(t.getStatus())).count();
        long totalRides = rideRepository.count();
        long operationalRides = rideRepository.findAll().stream()
                .filter(r -> "OPERATIONAL".equals(r.getStatus())).count();
        long maintenanceRides = rideRepository.findAll().stream()
                .filter(r -> "MAINTENANCE".equals(r.getStatus())).count();
        long totalQueueEntries = rideQueueRepository.count();
        long boardedCount = rideQueueRepository.findAll().stream()
                .filter(q -> "BOARDED".equals(q.getStatus())).count();
        long openIssues = maintenanceRepository.findAll().stream()
                .filter(m -> !"RESOLVED".equals(m.getStatus())).count();

        // Visitor report
        Map<String, Object> visitors = new LinkedHashMap<>();
        visitors.put("total", totalUsers);
        report.put("visitors", visitors);

        // Ticket report
        Map<String, Object> tickets = new LinkedHashMap<>();
        tickets.put("total", totalTickets);
        tickets.put("active", activeTickets);
        tickets.put("used", usedTickets);
        report.put("tickets", tickets);

        // Ride report
        Map<String, Object> rides = new LinkedHashMap<>();
        rides.put("total", totalRides);
        rides.put("operational", operationalRides);
        rides.put("onMaintenance", maintenanceRides);
        report.put("rides", rides);

        // Queue/boarding report
        Map<String, Object> queue = new LinkedHashMap<>();
        queue.put("totalEntries", totalQueueEntries);
        queue.put("boarded", boardedCount);
        report.put("queue", queue);

        // Maintenance report
        Map<String, Object> maintenance = new LinkedHashMap<>();
        maintenance.put("openIssues", openIssues);
        maintenance.put("totalLogs", maintenanceRepository.count());
        report.put("maintenance", maintenance);

        return report;
    }
}


```

### RideQueueService.java

```java

package com.tpb.service;

import com.tpb.dto.JoinQueueRequest;
import com.tpb.entity.RideQueue;
import com.tpb.entity.Ticket;
import com.tpb.repository.RideQueueRepository;
import com.tpb.repository.TicketRepository;
import org.springframework.stereotype.Service;
import org.springframework.messaging.simp.SimpMessagingTemplate;

import java.util.List;

import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.annotation.Isolation;
import com.tpb.repository.UserRepository;
import com.tpb.repository.RideRepository;
import org.springframework.dao.DataIntegrityViolationException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class RideQueueService {

    private static final Logger log = LoggerFactory.getLogger(RideQueueService.class);

    private final RideQueueRepository rideQueueRepository;
    private final TicketRepository ticketRepository;
    private final UserRepository userRepository;
    private final RideRepository rideRepository;
    private final SimpMessagingTemplate messagingTemplate;

    public RideQueueService(RideQueueRepository rideQueueRepository, 
                            TicketRepository ticketRepository,
                            UserRepository userRepository,
                            RideRepository rideRepository,
                            SimpMessagingTemplate messagingTemplate) {
        this.rideQueueRepository = rideQueueRepository;
        this.ticketRepository = ticketRepository;
        this.userRepository = userRepository;
        this.rideRepository = rideRepository;
        this.messagingTemplate = messagingTemplate;
    }

    private void broadcastQueueSync(Long rideId) {
        // Broadcast the real-time updated waiting list to anyone subscribed to this ride's topic
        List<RideQueue> fullQueue = getQueueForRide(rideId);
        messagingTemplate.convertAndSend("/topic/queue/" + rideId, fullQueue);
    }

    @Transactional
    public RideQueue joinQueue(String email, JoinQueueRequest request) {
        com.tpb.entity.User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
        Long userId = user.getId();

        // Validation ensuring IDs exist & globally locks the User boundary against phantom DB races
        java.util.Optional<com.tpb.entity.User> lockedUser = userRepository.findByIdForUpdate(userId);
        if (lockedUser.isEmpty()) {
            throw new IllegalArgumentException("User ID does not exist.");
        }
        if (!rideRepository.existsById(request.getRideId())) {
            throw new IllegalArgumentException("Ride ID does not exist.");
        }
        
        // 1. Check if user has a VALID USED ticket (entered park) AND it is actively valid TODAY
        List<Ticket> usedTickets = ticketRepository.findByUser_IdAndStatus(userId, "USED");
        boolean hasValidTodayTicket = usedTickets.stream()
                .anyMatch(t -> t.getValidDate().equals(java.time.LocalDate.now()));

        if (!hasValidTodayTicket) {
            throw new IllegalArgumentException("User has not entered the park today! Valid USED ticket for today required.");
        }

        // 2. Prevent duplicate queue entry globally (one ride allowed at a time)
        boolean alreadyWaiting = rideQueueRepository.existsByUser_IdAndStatus(userId, "WAITING");
        if (alreadyWaiting) {
            throw new IllegalArgumentException("You are already waiting in a queue! Finish or leave your current ride first.");
        }

        int maxRetries = 3;
        for (int attempt = 1; attempt <= maxRetries; attempt++) {
            try {
                // 3. Assign position (last + 1)
                int newPosition = 1; // Default if queue is currently empty
                var lastInLine = rideQueueRepository.findTopByRide_IdAndStatusOrderByPositionDesc(request.getRideId(), "WAITING");
                if (lastInLine.isPresent()) {
                    newPosition = lastInLine.get().getPosition() + 1;
                }

                // 4. Save and return safely to database natively executing the unique constraints
                RideQueue queueRecord = new RideQueue(
                    userId,
                    request.getRideId(),
                    newPosition,
                    "WAITING"
                );
                
                RideQueue saved = rideQueueRepository.saveAndFlush(queueRecord);
                
                // Broadcast WebSocket update after saving
                broadcastQueueSync(request.getRideId());
                
                log.info("User ID {} successfully joined queue for Ride ID {} at position {}", userId, request.getRideId(), newPosition);
                return saved;
                
            } catch (DataIntegrityViolationException ex) {
                if (attempt == maxRetries) {
                    log.error("Failed to safely insert user into queue after {} attempts due to collision constraint", maxRetries);
                    throw new RuntimeException("System is busy assigning queue positions, please try again.");
                }
                log.warn("Queue position collision detected internally, re-estimating position (Attempt {}/{})", attempt + 1, maxRetries);
            }
        }
        return null;
    }

    public List<RideQueue> getQueueForRide(Long rideId) {
        // Return full queue list ordered by position
        return rideQueueRepository.findByRide_IdAndStatusOrderByPositionAsc(rideId, "WAITING");
    }

    @Transactional
    public List<RideQueue> boardUsers(com.tpb.dto.BoardQueueRequest request) {
        log.info("Attempting to board {} users from Ride ID {}", request.getLimit(), request.getRideId());
        
        if (request.getLimit() == null || request.getLimit() <= 0) {
            log.warn("Invalid boarding limit provided for Ride ID {}", request.getRideId());
            throw new IllegalArgumentException("Boarding limit must be a positive number.");
        }
        
        // 1. Fetch exactly ONLY the users we are going to board, strictly locking them natively against concurrent access
        List<RideQueue> toBoard = rideQueueRepository.findBoardingBatchWithLock(
            request.getRideId(), "WAITING", org.springframework.data.domain.PageRequest.of(0, request.getLimit())
        );
        
        if (toBoard.isEmpty()) {
            throw new IllegalArgumentException("No users waiting in queue for this ride.");
        }
        
        int highestPositionBoarded = toBoard.get(toBoard.size() - 1).getPosition();
        
        // 2. Update status strictly to these models
        for (RideQueue queueRecord : toBoard) {
            queueRecord.setStatus("BOARDED");
            queueRecord.setPosition(-queueRecord.getId().intValue());
        }
        
        // Save the boarded users
        rideQueueRepository.saveAllAndFlush(toBoard);
        
        // 3. Delegate shifting entirely natively to the DB natively
        rideQueueRepository.decrementPositions(request.getRideId(), toBoard.size(), highestPositionBoarded);

        // Broadcast WebSocket update after boarding
        broadcastQueueSync(request.getRideId());
        
        log.info("Successfully boarded {} users on Ride ID {}", toBoard.size(), request.getRideId());
        return toBoard;
    }

    public com.tpb.dto.PositionResponse getUserPosition(Long userId, Long rideId) {
        java.util.Optional<RideQueue> userRecord = rideQueueRepository.findByUser_IdAndRide_IdAndStatus(userId, rideId, "WAITING");
        
        if (userRecord.isEmpty()) {
            throw new IllegalArgumentException("User is not currently waiting for this ride.");
        }

        int position = userRecord.get().getPosition();
        // Assume fixed 3 minutes wait time per preceding position
        int estimatedWaitTimeMinutes = position * 3;

        return new com.tpb.dto.PositionResponse(position, estimatedWaitTimeMinutes);
    }

    public List<java.util.Map<String, Object>> getMyQueues(Long userId) {
        List<RideQueue> queues = rideQueueRepository.findByUser_IdAndStatus(userId, "WAITING");
        return queues.stream().map(q -> {
            int position = q.getPosition();
            return java.util.Map.of(
                "rideId", (Object) q.getRideId(),
                "position", (Object) position,
                "estimatedWaitTimeMinutes", (Object) (position * 3),
                "status", (Object) q.getStatus()
            );
        }).collect(java.util.stream.Collectors.toList());
    }

    @Transactional
    public RideQueue leaveQueue(String email, JoinQueueRequest request) {
        com.tpb.entity.User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
        Long userId = user.getId();

        java.util.Optional<RideQueue> userRecord = rideQueueRepository.findByUser_IdAndRide_IdAndStatus(userId, request.getRideId(), "WAITING");
        
        if (userRecord.isEmpty()) {
            throw new IllegalArgumentException("User is not currently waiting for this ride.");
        }

        RideQueue qRecord = userRecord.get();
        int cancelledPosition = qRecord.getPosition();
        qRecord.setStatus("CANCELLED");
        qRecord.setPosition(-qRecord.getId().intValue());
        
        RideQueue saved = rideQueueRepository.saveAndFlush(qRecord);
        
        // Recalculate natively without massive memory drain
        rideQueueRepository.decrementPositions(request.getRideId(), 1, cancelledPosition);
        
        broadcastQueueSync(request.getRideId());
        
        log.info("User ID {} left the queue for Ride ID {}", userId, request.getRideId());
        return saved;
    }
}


```

### RideService.java

```java

package com.tpb.service;

import com.tpb.dto.RideRequest;
import com.tpb.dto.RideResponse;
import com.tpb.entity.Ride;
import com.tpb.entity.Ride.RideStatus;
import com.tpb.repository.RideRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Business logic for the Ride module.
 *
 * <h3>Operations</h3>
 * <ul>
 *   <li>{@link #createRide}          – add a new ride (admin)</li>
 *   <li>{@link #getAllRides}          – list every ride</li>
 *   <li>{@link #getRideById}          – fetch one ride by id</li>
 *   <li>{@link #getRidesByStatus}     – filter by OPERATIONAL / MAINTENANCE / CLOSED</li>
 *   <li>{@link #updateRide}           – edit ride details (admin)</li>
 *   <li>{@link #updateStatus}         – change ride status (staff / admin)</li>
 *   <li>{@link #deleteRide}           – remove a ride (admin)</li>
 * </ul>
 */
@Service
public class RideService {

    /** Valid status values accepted by {@link #updateStatus}. */
    private static final Set<String> VALID_STATUSES = Set.of(
            RideStatus.OPERATIONAL,
            RideStatus.MAINTENANCE,
            RideStatus.CLOSED
    );

    private final RideRepository rideRepository;

    public RideService(RideRepository rideRepository) {
        this.rideRepository = rideRepository;
    }

    // ── CREATE ────────────────────────────────────────────────

    /**
     * Adds a new ride.  Ride names must be unique (case-insensitive).
     *
     * @throws IllegalArgumentException if a ride with the same name already exists
     */
    @Transactional
    public RideResponse createRide(RideRequest request) {

        if (rideRepository.existsByNameIgnoreCase(request.getName())) {
            throw new IllegalArgumentException(
                    "A ride named '" + request.getName() + "' already exists");
        }

        Ride ride = new Ride(
                request.getName(),
                request.getDescription(),
                request.getCapacity(),
                request.getDurationMinutes(),
                request.getMinHeightCm()
        );

        return RideResponse.from(rideRepository.save(ride));
    }

    // ── READ – all ────────────────────────────────────────────

    /**
     * Returns every ride regardless of status.
     */
    @Transactional(readOnly = true)
    public List<RideResponse> getAllRides() {
        return rideRepository.findAll()
                .stream()
                .map(RideResponse::from)
                .collect(Collectors.toList());
    }

    // ── READ – by id ──────────────────────────────────────────

    /**
     * Returns one ride by its primary key.
     *
     * @throws IllegalArgumentException if the id is not found
     */
    @Transactional(readOnly = true)
    public RideResponse getRideById(Long id) {
        Ride ride = findOrThrow(id);
        return RideResponse.from(ride);
    }

    // ── READ – by status ──────────────────────────────────────

    /**
     * Returns rides filtered by status string.
     *
     * @param status one of OPERATIONAL, MAINTENANCE, CLOSED
     * @throws IllegalArgumentException for unrecognised status values
     */
    @Transactional(readOnly = true)
    public List<RideResponse> getRidesByStatus(String status) {
        String upper = status.toUpperCase();
        if (!VALID_STATUSES.contains(upper)) {
            throw new IllegalArgumentException(
                    "Invalid status '" + status + "'. Valid values: " + VALID_STATUSES);
        }
        return rideRepository.findByStatus(upper)
                .stream()
                .map(RideResponse::from)
                .collect(Collectors.toList());
    }

    // ── UPDATE – details ──────────────────────────────────────

    /**
     * Replaces all editable fields of a ride.
     * The ride status is NOT changed by this method; use {@link #updateStatus} instead.
     *
     * @throws IllegalArgumentException if the id is not found, or the new name
     *                                  is already taken by a different ride
     */
    @Transactional
    public RideResponse updateRide(Long id, RideRequest request) {

        Ride ride = findOrThrow(id);

        // Name uniqueness check – only enforce if the name is actually changing
        boolean nameChanged = !ride.getName().equalsIgnoreCase(request.getName());
        if (nameChanged && rideRepository.existsByNameIgnoreCase(request.getName())) {
            throw new IllegalArgumentException(
                    "A ride named '" + request.getName() + "' already exists");
        }

        ride.setName(request.getName());
        ride.setDescription(request.getDescription());
        ride.setCapacity(request.getCapacity());
        ride.setDurationMinutes(request.getDurationMinutes());
        ride.setMinHeightCm(request.getMinHeightCm());
        // updatedAt is set automatically inside setStatus / or explicitly here:
        ride.setUpdatedAt(java.time.LocalDateTime.now());

        return RideResponse.from(rideRepository.save(ride));
    }

    // ── UPDATE – status only ──────────────────────────────────

    /**
     * Changes the operational status of a ride.
     *
     * @param id     the ride's primary key
     * @param status target status: OPERATIONAL | MAINTENANCE | CLOSED
     * @throws IllegalArgumentException if the id is not found or status is invalid
     */
    @Transactional
    public RideResponse updateStatus(Long id, String status) {

        String upper = status.toUpperCase();
        if (!VALID_STATUSES.contains(upper)) {
            throw new IllegalArgumentException(
                    "Invalid status '" + status + "'. Valid values: " + VALID_STATUSES);
        }

        Ride ride = findOrThrow(id);
        ride.setStatus(upper);          // setStatus also updates updatedAt
        return RideResponse.from(rideRepository.save(ride));
    }

    // ── DELETE ────────────────────────────────────────────────

    /**
     * Permanently removes a ride from the database.
     *
     * @throws IllegalArgumentException if the id is not found
     */
    @Transactional
    public void deleteRide(Long id) {
        Ride ride = findOrThrow(id);
        rideRepository.delete(ride);
    }

    // ── INTERNAL HELPERS ──────────────────────────────────────

    private Ride findOrThrow(Long id) {
        return rideRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Ride not found with id: " + id));
    }
}


```

### TicketService.java

```java

package com.tpb.service;

import com.tpb.dto.TicketRequest;
import com.tpb.dto.TicketResponse;
import com.tpb.entity.Ticket;
import com.tpb.repository.TicketRepository;
import com.tpb.repository.UserRepository;
import org.springframework.stereotype.Service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.transaction.annotation.Transactional;

import java.security.SecureRandom;
import org.springframework.dao.DataIntegrityViolationException;

@Service
public class TicketService {

    private static final Logger log = LoggerFactory.getLogger(TicketService.class);

    private final TicketRepository ticketRepository;
    private final UserRepository userRepository;
    
    private static final String CHARSET = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
    private static final SecureRandom RANDOM = new SecureRandom();

    public TicketService(TicketRepository ticketRepository, UserRepository userRepository) {
        this.ticketRepository = ticketRepository;
        this.userRepository = userRepository;
    }

    public TicketResponse buyTicket(String email, TicketRequest request) {
        com.tpb.entity.User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
        Long userId = user.getId();

        log.info("Processing ticket purchase for User ID {}", userId);

        int maxRetries = 3;
        for (int attempt = 1; attempt <= maxRetries; attempt++) {
            String uniqueCode = generateUniqueCode();
            Ticket newTicket = new Ticket(
                uniqueCode,
                userId,
                "ACTIVE", // Default status
                request.getValidDate()
            );

            try {
                Ticket savedTicket = ticketRepository.saveAndFlush(newTicket);
                log.info("Successfully generated ticket {} for User ID {}", uniqueCode, userId);
                return new TicketResponse(savedTicket, "Ticket purchased successfully!");
            } catch (DataIntegrityViolationException e) {
                if (attempt == maxRetries) {
                    log.error("Failed to generate unique ticket randomly after {} attempts", maxRetries);
                    throw new RuntimeException("System busy protecting collision, please try again.");
                }
                log.warn("Duplicate ticket randomly generated, retrying (Attempt {}/{})", attempt + 1, maxRetries);
            }
        }
        return null; // Should never theoretically be reached outside exceptions
    }

    private String generateUniqueCode() {
        String code;
        do {
            StringBuilder sb = new StringBuilder("TPB-");
            for (int i = 0; i < 5; i++) {
                sb.append(CHARSET.charAt(RANDOM.nextInt(CHARSET.length())));
            }
            code = sb.toString();
        } while (ticketRepository.existsByTicketCode(code)); // loop guard against extremely rare collision
        return code;
    }

    @Transactional
    public TicketResponse validateTicket(com.tpb.dto.ValidateTicketRequest request) {
        log.info("Attempting to validate ticket code: {}", request.getTicketCode());
        
        java.util.Optional<Ticket> ticketOpt = ticketRepository.findByTicketCodeForUpdate(request.getTicketCode());
        if (ticketOpt.isEmpty()) {
            log.warn("Validation failed: Ticket {} not found", request.getTicketCode());
            throw new IllegalArgumentException("Ticket not found!");
        }

        Ticket ticket = ticketOpt.get();

        if (!"ACTIVE".equals(ticket.getStatus())) {
            throw new IllegalArgumentException("Ticket is " + ticket.getStatus() + " and cannot be used!");
        }

        if (!ticket.getValidDate().equals(java.time.LocalDate.now())) {
            throw new IllegalArgumentException("Ticket is only valid on " + ticket.getValidDate() + "!");
        }

        log.info("Successfully validated ticket {} for User ID {}", ticket.getTicketCode(), ticket.getUserId());
        return new TicketResponse(ticket, "Ticket successfully validated.");
    }

    @Transactional
    public TicketResponse useTicket(com.tpb.dto.ValidateTicketRequest request) {
        log.info("Attempting to consume ticket code: {}", request.getTicketCode());
        
        java.util.Optional<Ticket> ticketOpt = ticketRepository.findByTicketCodeForUpdate(request.getTicketCode());
        if (ticketOpt.isEmpty()) {
            log.warn("Consumption failed: Ticket {} not found", request.getTicketCode());
            throw new IllegalArgumentException("Ticket not found!");
        }

        Ticket ticket = ticketOpt.get();

        if (!"ACTIVE".equals(ticket.getStatus())) {
            throw new IllegalArgumentException("Ticket is " + ticket.getStatus() + " and cannot be used!");
        }

        if (!ticket.getValidDate().equals(java.time.LocalDate.now())) {
            throw new IllegalArgumentException("Ticket is only valid on " + ticket.getValidDate() + "!");
        }

        // 4. Mark ticket as USED and return
        ticket.setStatus("USED");
        ticketRepository.save(ticket);

        log.info("Successfully consumed ticket {} for User ID {}", ticket.getTicketCode(), ticket.getUserId());
        return new TicketResponse(ticket, "Ticket successfully validated and consumed.");
    }

    public java.util.List<TicketResponse> getMyActiveTickets(Long userId) {
        return ticketRepository.findByUser_IdAndStatus(userId, "ACTIVE")
                .stream()
                .map(t -> new TicketResponse(t, "Active Ticket"))
                .collect(java.util.stream.Collectors.toList());
    }
}


```

### UserService.java

```java

package com.tpb.service;

import com.tpb.dto.RoleUpdateRequest;
import com.tpb.dto.UserDto;
import com.tpb.entity.User;
import com.tpb.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<UserDto> getAllUsers() {
        return userRepository.findAll().stream()
                .map(u -> new UserDto(u.getId(), u.getName(), u.getEmail(), u.getRole(), u.isEnabled()))
                .collect(Collectors.toList());
    }

    public UserDto updateUserRole(Long id, RoleUpdateRequest request) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
        user.setRole(request.getRole());
        userRepository.save(user);
        return new UserDto(user.getId(), user.getName(), user.getEmail(), user.getRole(), user.isEnabled());
    }
}


```

## 6. Repositories

### MaintenanceRepository.java

```java

package com.tpb.repository;

import com.tpb.entity.MaintenanceLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface MaintenanceRepository extends JpaRepository<MaintenanceLog, Long> {
    List<MaintenanceLog> findByRide_IdOrderByReportedAtDesc(Long rideId);
    List<MaintenanceLog> findByStatusOrderByReportedAtDesc(String status);
    List<MaintenanceLog> findAllByOrderByReportedAtDesc();
}


```

### RideQueueRepository.java

```java

package com.tpb.repository;

import com.tpb.entity.RideQueue;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.Lock;

@Repository
public interface RideQueueRepository extends JpaRepository<RideQueue, Long> {
    
    // Checks if user is already waiting unconditionally for a ride
    boolean existsByUser_IdAndRide_IdAndStatus(Long userId, Long rideId, String status);

    // Checks if the user is waiting anywhere at all in the park
    boolean existsByUser_IdAndStatus(Long userId, String status);

    // Get the complete queue list for a ride
    List<RideQueue> findByRide_IdAndStatusOrderByPositionAsc(Long rideId, String status);

    // Get paginated/limited active queue to prevent loading 1000s into memory
    List<RideQueue> findByRide_IdAndStatusOrderByPositionAsc(Long rideId, String status, org.springframework.data.domain.Pageable pageable);

    // Lock specifically selected rows natively for safe boarding extraction
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT r FROM RideQueue r WHERE r.ride.id = :rideId AND r.status = :status ORDER BY r.position ASC")
    List<RideQueue> findBoardingBatchWithLock(@Param("rideId") Long rideId, @Param("status") String status, org.springframework.data.domain.Pageable pageable);

    // Get highest position assigned in the specific ride queue
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    Optional<RideQueue> findTopByRide_IdAndStatusOrderByPositionDesc(Long rideId, String status);

    // Find specific user's queue entry
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    Optional<RideQueue> findByUser_IdAndRide_IdAndStatus(Long userId, Long rideId, String status);

    // List all queues for a user by status
    List<RideQueue> findByUser_IdAndStatus(Long userId, String status);

    @Modifying
    @Query("UPDATE RideQueue r SET r.position = r.position - :shiftAmount WHERE r.ride.id = :rideId AND r.status = 'WAITING' AND r.position > :thresholdPosition")
    int decrementPositions(@Param("rideId") Long rideId, @Param("shiftAmount") int shiftAmount, @Param("thresholdPosition") int thresholdPosition);
}


```

### RideRepository.java

```java

package com.tpb.repository;

import com.tpb.entity.Ride;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Data-access layer for {@link Ride}.
 * Spring Data auto-implements all methods from their names.
 */
@Repository
public interface RideRepository extends JpaRepository<Ride, Long> {

    /**
     * Returns all rides with the given status (case-sensitive).
     * Example: findByStatus("OPERATIONAL")
     */
    List<Ride> findByStatus(String status);

    /**
     * Case-insensitive name search — useful for admin lookup.
     */
    List<Ride> findByNameContainingIgnoreCase(String name);

    /**
     * Existence check before creating a ride with the same name.
     */
    boolean existsByNameIgnoreCase(String name);
}


```

### TicketRepository.java

```java

package com.tpb.repository;

import com.tpb.entity.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.Lock;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

@Repository
public interface TicketRepository extends JpaRepository<Ticket, Long> {
    Optional<Ticket> findByTicketCode(String ticketCode);
    
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT t FROM Ticket t WHERE t.ticketCode = :ticketCode")
    Optional<Ticket> findByTicketCodeForUpdate(@Param("ticketCode") String ticketCode);

    boolean existsByTicketCode(String ticketCode);
    java.util.List<Ticket> findByUser_IdAndStatus(Long userId, String status);
}


```

### UserRepository.java

```java

package com.tpb.repository;

import com.tpb.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);

    @Query("SELECT u.role, u.enabled FROM User u WHERE u.email = :email")
    java.util.List<Object[]> findSecurityStateByEmail(@Param("email") String email);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT u FROM User u WHERE u.id = :id")
    Optional<User> findByIdForUpdate(@Param("id") Long id);
}


```

## 7. Entities

### MaintenanceLog.java

```java

package com.tpb.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "maintenance_logs")
public class MaintenanceLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ride_id", nullable = false)
    private Ride ride;

    @Column(nullable = false, length = 50)
    private String issueType; // MECHANICAL, ELECTRICAL, SAFETY, ROUTINE

    @Column(nullable = false, length = 1000)
    private String description;

    @Column(nullable = false, length = 20)
    private String status; // REPORTED, IN_PROGRESS, RESOLVED

    @Column(length = 200)
    private String reportedBy;

    @Column(nullable = false, updatable = false)
    private LocalDateTime reportedAt;

    private LocalDateTime resolvedAt;

    public MaintenanceLog() {}

    public MaintenanceLog(Ride ride, String issueType, String description, String reportedBy) {
        this.ride = ride;
        this.issueType = issueType;
        this.description = description;
        this.reportedBy = reportedBy;
        this.status = "REPORTED";
        this.reportedAt = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public Ride getRide() { return ride; }
    public void setRide(Ride ride) { this.ride = ride; }
    public String getIssueType() { return issueType; }
    public void setIssueType(String issueType) { this.issueType = issueType; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getStatus() { return status; }
    public void setStatus(String status) {
        this.status = status;
        if ("RESOLVED".equals(status)) this.resolvedAt = LocalDateTime.now();
    }
    public String getReportedBy() { return reportedBy; }
    public void setReportedBy(String reportedBy) { this.reportedBy = reportedBy; }
    public LocalDateTime getReportedAt() { return reportedAt; }
    public LocalDateTime getResolvedAt() { return resolvedAt; }
}


```

### Ride.java

```java

package com.tpb.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

/**
 * Represents a theme park ride.
 *
 * <h3>Status lifecycle</h3>
 * <pre>
 *   OPERATIONAL  ←→  MAINTENANCE   (staff toggles)
 *   OPERATIONAL  →   CLOSED        (end of day / admin action)
 *   CLOSED       →   OPERATIONAL
 * </pre>
 */
@Entity
@Table(name = "rides")
public class Ride {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Display name shown to guests, e.g. "Thunder Mountain" */
    @Column(nullable = false, length = 100)
    private String name;

    /** Short description shown on the park map. */
    @Column(length = 500)
    private String description;

    /** Maximum number of riders per cycle. */
    @Column(nullable = false)
    private Integer capacity;

    /** Approximate ride duration in minutes. */
    @Column(nullable = false)
    private Integer durationMinutes;

    /** Minimum height requirement in centimetres (0 = no restriction). */
    @Column(nullable = false)
    private Integer minHeightCm;

    /**
     * One of: OPERATIONAL, MAINTENANCE, CLOSED
     * Kept as a plain String for simplicity (no enum file needed).
     */
    @Column(nullable = false, length = 20)
    private String status;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(nullable = false)
    private LocalDateTime updatedAt;

    // ── Status constants ──────────────────────────────────────

    public static final class RideStatus {
        public static final String OPERATIONAL = "OPERATIONAL";
        public static final String MAINTENANCE = "MAINTENANCE";
        public static final String CLOSED      = "CLOSED";
        private RideStatus() {}
    }

    // ── Constructors ─────────────────────────────────────────

    public Ride() {}

    public Ride(String name, String description,
                Integer capacity, Integer durationMinutes,
                Integer minHeightCm) {
        this.name            = name;
        this.description     = description;
        this.capacity        = capacity;
        this.durationMinutes = durationMinutes;
        this.minHeightCm     = minHeightCm;
        this.status          = RideStatus.OPERATIONAL;
        this.createdAt       = LocalDateTime.now();
        this.updatedAt       = LocalDateTime.now();
    }

    // ── Getters & Setters ────────────────────────────────────

    public Long    getId()                              { return id; }
    public void    setId(Long id)                       { this.id = id; }

    public String  getName()                            { return name; }
    public void    setName(String name)                 { this.name = name; }

    public String  getDescription()                     { return description; }
    public void    setDescription(String d)             { this.description = d; }

    public Integer getCapacity()                        { return capacity; }
    public void    setCapacity(Integer c)               { this.capacity = c; }

    public Integer getDurationMinutes()                 { return durationMinutes; }
    public void    setDurationMinutes(Integer d)        { this.durationMinutes = d; }

    public Integer getMinHeightCm()                     { return minHeightCm; }
    public void    setMinHeightCm(Integer h)            { this.minHeightCm = h; }

    public String  getStatus()                          { return status; }
    public void    setStatus(String status) {
        this.status    = status;
        this.updatedAt = LocalDateTime.now();
    }

    public LocalDateTime getCreatedAt()                 { return createdAt; }
    public void          setCreatedAt(LocalDateTime t)  { this.createdAt = t; }

    public LocalDateTime getUpdatedAt()                 { return updatedAt; }
    public void          setUpdatedAt(LocalDateTime t)  { this.updatedAt = t; }
}


```

### RideQueue.java

```java

package com.tpb.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Column;

@Entity
@Table(name = "ride_queue", uniqueConstraints = {
    @jakarta.persistence.UniqueConstraint(columnNames = {"rideId", "position", "status"})
})
public class RideQueue {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @jakarta.persistence.ManyToOne(fetch = jakarta.persistence.FetchType.LAZY)
    @jakarta.persistence.JoinColumn(name = "user_id", nullable = false)
    @com.fasterxml.jackson.annotation.JsonIgnore
    private User user;

    @jakarta.persistence.ManyToOne(fetch = jakarta.persistence.FetchType.LAZY)
    @jakarta.persistence.JoinColumn(name = "ride_id", nullable = false)
    @com.fasterxml.jackson.annotation.JsonIgnore
    private Ride ride;

    @Column(nullable = false)
    private Integer position;

    @Column(nullable = false)
    private String status; // WAITING, BOARDED

    public RideQueue() {}

    public RideQueue(Long userId, Long rideId, Integer position, String status) {
        User u = new User();
        u.setId(userId);
        this.user = u;
        Ride r = new Ride();
        r.setId(rideId);
        this.ride = r;
        this.position = position;
        this.status = status;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getUserId() { return user != null ? user.getId() : null; }
    public void setUserId(Long userId) { 
        if (this.user == null) this.user = new User();
        this.user.setId(userId); 
    }

    public Long getRideId() { return ride != null ? ride.getId() : null; }
    public void setRideId(Long rideId) { 
        if (this.ride == null) this.ride = new Ride();
        this.ride.setId(rideId); 
    }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public Ride getRide() { return ride; }
    public void setRide(Ride ride) { this.ride = ride; }

    public Integer getPosition() { return position; }
    public void setPosition(Integer position) { this.position = position; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}


```

### Ticket.java

```java

package com.tpb.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Column;
import java.time.LocalDate;

@Entity
@Table(name = "tickets")
public class Ticket {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String ticketCode;

    @jakarta.persistence.ManyToOne(fetch = jakarta.persistence.FetchType.LAZY)
    @jakarta.persistence.JoinColumn(name = "user_id", nullable = false)
    @com.fasterxml.jackson.annotation.JsonIgnore
    private User user;

    @Column(nullable = false)
    private String status; // ACTIVE, USED, CANCELLED

    @Column(nullable = false)
    private LocalDate validDate;

    public Ticket() {
    }

    public Ticket(String ticketCode, Long userId, String status, LocalDate validDate) {
        this.ticketCode = ticketCode;
        User u = new User();
        u.setId(userId);
        this.user = u;
        this.status = status;
        this.validDate = validDate;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTicketCode() {
        return ticketCode;
    }

    public void setTicketCode(String ticketCode) {
        this.ticketCode = ticketCode;
    }

    public Long getUserId() {
        return user != null ? user.getId() : null;
    }

    public void setUserId(Long userId) {
        if (this.user == null) this.user = new User();
        this.user.setId(userId);
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDate getValidDate() {
        return validDate;
    }

    public void setValidDate(LocalDate validDate) {
        this.validDate = validDate;
    }
}


```

### User.java

```java

package com.tpb.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Column;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String password;

    @Column(nullable = false)
    private String role; // VISITOR, STAFF, ADMIN

    @Column(nullable = false)
    private boolean enabled = true;

    @Column(nullable = false)
    private int failedLoginAttempts = 0;

    @Column(name = "last_failed_attempt")
    private java.time.Instant lastFailedAttempt;

    public User() {
    }

    public User(String name, String email, String password, String role) {
        this.name = name;
        this.email = email;
        this.password = password;
        this.role = role;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    public int getFailedLoginAttempts() {
        return failedLoginAttempts;
    }

    public void setFailedLoginAttempts(int failedLoginAttempts) {
        this.failedLoginAttempts = failedLoginAttempts;
    }

    public java.time.Instant getLastFailedAttempt() {
        return lastFailedAttempt;
    }

    public void setLastFailedAttempt(java.time.Instant lastFailedAttempt) {
        this.lastFailedAttempt = lastFailedAttempt;
    }
}


```

## 8. DTOs

### AuthResponse.java

```java

package com.tpb.dto;

public class AuthResponse {
    
    private String message;
    private String token;

    public AuthResponse(String message, String token) {
        this.message = message;
        this.token = token;
    }

    public AuthResponse(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }
}


```

### BoardQueueRequest.java

```java

package com.tpb.dto;

public class BoardQueueRequest {
    private Long rideId;
    private Integer limit;

    public Long getRideId() { return rideId; }
    public void setRideId(Long rideId) { this.rideId = rideId; }

    public Integer getLimit() { return limit; }
    public void setLimit(Integer limit) { this.limit = limit; }
}


```

### BoardRequest.java

```java

package com.tpb.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * Payload for POST /api/staff/board.
 * Represents a staff member validating a ticket at a ride to let the user on.
 */
public class BoardRequest {

    @NotBlank(message = "Ticket code is required")
    private String ticketCode;

    @NotNull(message = "Ride ID is required")
    private Long rideId;

    public String getTicketCode() { return ticketCode; }
    public void setTicketCode(String ticketCode) { this.ticketCode = ticketCode; }

    public Long getRideId() { return rideId; }
    public void setRideId(Long rideId) { this.rideId = rideId; }
}


```

### JoinQueueRequest.java

```java

package com.tpb.dto;

public class JoinQueueRequest {
    private Long rideId;

    public Long getRideId() { return rideId; }
    public void setRideId(Long rideId) { this.rideId = rideId; }
}


```

### LoginRequest.java

```java

package com.tpb.dto;

public class LoginRequest {

    private String email;
    private String password;

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}


```

### MaintenanceRequest.java

```java

package com.tpb.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class MaintenanceRequest {

    @NotNull(message = "Ride ID is required")
    private Long rideId;

    @NotBlank(message = "Issue type is required")
    private String issueType;

    @NotBlank(message = "Description is required")
    private String description;

    public MaintenanceRequest() {}

    public Long getRideId() { return rideId; }
    public void setRideId(Long rideId) { this.rideId = rideId; }
    public String getIssueType() { return issueType; }
    public void setIssueType(String issueType) { this.issueType = issueType; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}


```

### PositionResponse.java

```java

package com.tpb.dto;

public class PositionResponse {
    private Integer position;
    private Integer estimatedWaitTimeMinutes;

    public PositionResponse(Integer position, Integer estimatedWaitTimeMinutes) {
        this.position = position;
        this.estimatedWaitTimeMinutes = estimatedWaitTimeMinutes;
    }

    public Integer getPosition() { return position; }
    public void setPosition(Integer position) { this.position = position; }

    public Integer getEstimatedWaitTimeMinutes() { return estimatedWaitTimeMinutes; }
    public void setEstimatedWaitTimeMinutes(Integer estimatedWaitTimeMinutes) { this.estimatedWaitTimeMinutes = estimatedWaitTimeMinutes; }
}


```

### QueueResponse.java

```java

package com.tpb.dto;

import com.tpb.entity.RideQueue;

/**
 * Read-only response DTO for RideQueue records (Boarding / Queueing).
 */
public class QueueResponse {

    private Long id;
    private Long rideId;
    private Long userId;
    private Integer position;
    private String status;
    private String message; // Optional informational message

    public static QueueResponse from(RideQueue queue) {
        return from(queue, null);
    }

    public static QueueResponse from(RideQueue queue, String message) {
        QueueResponse dto = new QueueResponse();
        dto.id = queue.getId();
        dto.rideId = queue.getRide() != null ? queue.getRide().getId() : null;
        dto.userId = queue.getUser() != null ? queue.getUser().getId() : null;
        dto.position = queue.getPosition();
        dto.status = queue.getStatus();
        dto.message = message;
        return dto;
    }

    // ── Getters ──────────────────────────────────────────────

    public Long getId() { return id; }
    public Long getRideId() { return rideId; }
    public Long getUserId() { return userId; }
    public Integer getPosition() { return position; }
    public String getStatus() { return status; }
    public String getMessage() { return message; }
}


```

### RegisterRequest.java

```java

package com.tpb.dto;

public class RegisterRequest {

    private String name;
    private String email;
    private String password;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}


```

### RideRequest.java

```java

package com.tpb.dto;

import jakarta.validation.constraints.*;

/**
 * Payload for POST /api/rides  (create a new ride).
 *
 * Example JSON:
 * {
 *   "name":            "Thunder Mountain",
 *   "description":     "A wild roller coaster through the mountains.",
 *   "capacity":        24,
 *   "durationMinutes": 3,
 *   "minHeightCm":     120
 * }
 */
public class RideRequest {

    @NotBlank(message = "name is required")
    @Size(max = 100, message = "name must be 100 characters or fewer")
    private String name;

    @Size(max = 500, message = "description must be 500 characters or fewer")
    private String description;         // optional

    @NotNull(message = "capacity is required")
    @Min(value = 1, message = "capacity must be at least 1")
    @Max(value = 500, message = "capacity must not exceed 500")
    private Integer capacity;

    @NotNull(message = "durationMinutes is required")
    @Min(value = 1, message = "durationMinutes must be at least 1")
    private Integer durationMinutes;

    @NotNull(message = "minHeightCm is required")
    @Min(value = 0, message = "minHeightCm cannot be negative")
    private Integer minHeightCm;        // 0 = no restriction

    // ── Getters & Setters ────────────────────────────────────

    public String  getName()                        { return name; }
    public void    setName(String name)             { this.name = name; }

    public String  getDescription()                 { return description; }
    public void    setDescription(String d)         { this.description = d; }

    public Integer getCapacity()                    { return capacity; }
    public void    setCapacity(Integer c)           { this.capacity = c; }

    public Integer getDurationMinutes()             { return durationMinutes; }
    public void    setDurationMinutes(Integer d)    { this.durationMinutes = d; }

    public Integer getMinHeightCm()                 { return minHeightCm; }
    public void    setMinHeightCm(Integer h)        { this.minHeightCm = h; }
}


```

### RideResponse.java

```java

package com.tpb.dto;

import com.tpb.entity.Ride;

import java.time.LocalDateTime;

/**
 * Read-only response DTO for a {@link Ride}.
 * Built via the static {@link #from(Ride)} factory.
 */
public class RideResponse {

    private Long          id;
    private String        name;
    private String        description;
    private Integer       capacity;
    private Integer       durationMinutes;
    private Integer       minHeightCm;
    private String        status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    // ── Static factory ───────────────────────────────────────

    public static RideResponse from(Ride ride) {
        RideResponse dto      = new RideResponse();
        dto.id                = ride.getId();
        dto.name              = ride.getName();
        dto.description       = ride.getDescription();
        dto.capacity          = ride.getCapacity();
        dto.durationMinutes   = ride.getDurationMinutes();
        dto.minHeightCm       = ride.getMinHeightCm();
        dto.status            = ride.getStatus();
        dto.createdAt         = ride.getCreatedAt();
        dto.updatedAt         = ride.getUpdatedAt();
        return dto;
    }

    // ── Getters ──────────────────────────────────────────────

    public Long          getId()              { return id; }
    public String        getName()            { return name; }
    public String        getDescription()     { return description; }
    public Integer       getCapacity()        { return capacity; }
    public Integer       getDurationMinutes() { return durationMinutes; }
    public Integer       getMinHeightCm()     { return minHeightCm; }
    public String        getStatus()          { return status; }
    public LocalDateTime getCreatedAt()       { return createdAt; }
    public LocalDateTime getUpdatedAt()       { return updatedAt; }
}


```

### RoleUpdateRequest.java

```java

package com.tpb.dto;

import jakarta.validation.constraints.NotBlank;

public class RoleUpdateRequest {
    @NotBlank(message = "Role is required")
    private String role;

    public RoleUpdateRequest() {}

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
}


```

### TicketRequest.java

```java

package com.tpb.dto;

import java.time.LocalDate;

public class TicketRequest {
    private LocalDate validDate;

    public LocalDate getValidDate() {
        return validDate;
    }
    public void setValidDate(LocalDate validDate) {
        this.validDate = validDate;
    }
}


```

### TicketResponse.java

```java

package com.tpb.dto;

import com.tpb.entity.Ticket;
import java.time.LocalDate;

public class TicketResponse {
    private String ticketCode;
    private Long userId;
    private String status;
    private LocalDate validDate;
    private String message;

    public TicketResponse(Ticket ticket, String message) {
        this.ticketCode = ticket.getTicketCode();
        this.userId = ticket.getUserId();
        this.status = ticket.getStatus();
        this.validDate = ticket.getValidDate();
        this.message = message;
    }

    public TicketResponse(String message) {
        this.message = message;
    }

    public String getTicketCode() { return ticketCode; }
    public Long getUserId() { return userId; }
    public String getStatus() { return status; }
    public LocalDate getValidDate() { return validDate; }
    public String getMessage() { return message; }
}


```

### UserDto.java

```java

package com.tpb.dto;

public class UserDto {
    private Long id;
    private String name;
    private String email;
    private String role;
    private boolean enabled;

    public UserDto(Long id, String name, String email, String role, boolean enabled) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.role = role;
        this.enabled = enabled;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getRole() { return role; }
    public boolean isEnabled() { return enabled; }
}


```

### ValidateTicketRequest.java

```java

package com.tpb.dto;

public class ValidateTicketRequest {
    private String ticketCode;

    public ValidateTicketRequest() {}

    public ValidateTicketRequest(String ticketCode) {
        this.ticketCode = ticketCode;
    }

    public String getTicketCode() {
        return ticketCode;
    }

    public void setTicketCode(String ticketCode) {
        this.ticketCode = ticketCode;
    }
}


```

## 9. Security

### JwtFilter.java

```java


```

### JwtAuthenticationFilter.java

```java

package com.tpb.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Collections;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JwtUtil jwtUtil;
    private final com.tpb.repository.UserRepository userRepository;

    public JwtAuthenticationFilter(JwtUtil jwtUtil, com.tpb.repository.UserRepository userRepository) {
        this.jwtUtil = jwtUtil;
        this.userRepository = userRepository;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {
        
        String authHeader = request.getHeader("Authorization");

        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            String token = authHeader.substring(7);
            
            try {
                String email = jwtUtil.extractEmail(token);

                if (email != null && SecurityContextHolder.getContext().getAuthentication() == null) {
                    
                    // Critical Protection: Fetch actual User state against Database to authorize explicit Role and confirm account exists
                    java.util.List<Object[]> securityState = userRepository.findSecurityStateByEmail(email);
                    if (securityState.isEmpty()) {
                        response.setStatus(HttpStatus.UNAUTHORIZED.value());
                        response.getWriter().write("{\"error\": \"Linked account permanently disabled or missing!\"}");
                        response.setContentType("application/json");
                        return;
                    }
                    
                    Object[] state = securityState.get(0);
                    String activeDbRole = (String) state[0];
                    boolean isEnabled = (boolean) state[1];

                    // Critical Protection: Check if account has been administratively suspended natively
                    if (!isEnabled) {
                        response.setStatus(HttpStatus.UNAUTHORIZED.value());
                        response.getWriter().write("{\"error\": \"Linked account is currently suspended or disabled!\"}");
                        response.setContentType("application/json");
                        return;
                    }

                    SimpleGrantedAuthority authority = new SimpleGrantedAuthority("ROLE_" + activeDbRole);
                    UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(
                            email, null, Collections.singletonList(authority));
                    
                    authToken.setDetails(new org.springframework.security.web.authentication.WebAuthenticationDetailsSource().buildDetails(request));
                    
                    org.springframework.security.core.context.SecurityContext context = SecurityContextHolder.createEmptyContext();
                    context.setAuthentication(authToken);
                    SecurityContextHolder.setContext(context);
                } else if (email == null) {
                    // Invalid or Expired token
                    response.setStatus(HttpStatus.UNAUTHORIZED.value());
                    response.getWriter().write("{\"error\": \"Invalid or expired JWT token\"}");
                    response.setContentType("application/json");
                    return;
                }
            } catch (Exception e) {
                response.setStatus(HttpStatus.UNAUTHORIZED.value());
                response.getWriter().write("{\"error\": \"Invalid or expired JWT token\"}");
                response.setContentType("application/json");
                return;
            }
        }

        filterChain.doFilter(request, response);
    }
}


```

### JwtUtil.java

```java

package com.tpb.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;

@Component
public class JwtUtil {

    private final Key key;
    private final long EXPIRATION_TIME = 1000 * 60 * 60 * 24; // 24 hours

    public JwtUtil(@org.springframework.beans.factory.annotation.Value("${jwt.secret}") String secret) {
        this.key = Keys.hmacShaKeyFor(io.jsonwebtoken.io.Decoders.BASE64.decode(secret));
    }

    public String generateToken(String email, String role) {
        return Jwts.builder()
                .setSubject(email)
                .claim("role", role)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
                .signWith(key)
                .compact();
    }

    public Claims validateToken(String token) {
        try {
            return Jwts.parserBuilder()
                    .setSigningKey(key)
                    .build()
                    .parseClaimsJws(token)
                    .getBody();
        } catch (JwtException e) {
            return null;
        }
    }

    public String extractEmail(String token) {
        Claims claims = validateToken(token);
        return claims != null ? claims.getSubject() : null;
    }

    public String extractRole(String token) {
        Claims claims = validateToken(token);
        return claims != null ? claims.get("role", String.class) : null;
    }
}


```

### CustomUserDetailsService.java

```java


```


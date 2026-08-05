package lk.ijse.ad2.user_service.Controller;

import jakarta.validation.Valid;
import lk.ijse.ad2.user_service.Dto.authRequestDto;
import lk.ijse.ad2.user_service.Dto.UserDto;
import lk.ijse.ad2.user_service.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/user")
public class UserController {

    @Autowired
    private UserService userService;

    // Status / Health Check

    @GetMapping("/")
    public ResponseEntity<?> home() {
        try {
            return ResponseEntity.ok(
                    Map.of(
                            "success", true,
                            "message", "User Service is running successfully!"
                    )
            );
        } catch (Exception e) {
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(
                            Map.of(
                                    "success", false,
                                    "message", e.getMessage()
                            )
                    );
        }
    }

    @GetMapping("/test")
    public ResponseEntity<?> test() {
        try {
            return ResponseEntity.ok(
                    Map.of(
                            "success", true,
                            "message", "User Service test endpoint is working!"
                    )
            );
        } catch (Exception e) {
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(
                            Map.of(
                                    "success", false,
                                    "message", e.getMessage()
                            )
                    );
        }
    }

    // 1. User Registration

    @PostMapping("/register")
    public ResponseEntity<?> registerUser(
            @Valid @RequestBody UserDto userDto
    ) {
        try {

            UserDto savedUser = userService.registerUser(userDto);

            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(
                            Map.of(
                                    "success", true,
                                    "message", "User registered successfully",
                                    "data", savedUser
                            )
                    );

        } catch (RuntimeException e) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(
                            Map.of(
                                    "success", false,
                                    "message", e.getMessage()
                            )
                    );

        } catch (Exception e) {
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(
                            Map.of(
                                    "success", false,
                                    "message", "An unexpected error occurred"
                            )
                    );
        }
    }

    // 2. User Login

    @PostMapping("/login")
    public ResponseEntity<?> login(
            @Valid @RequestBody authRequestDto authRequest
    ) {
        try {
            String result = userService.loginUser(authRequest);

            return ResponseEntity.ok(
                    Map.of(
                            "success", true,
                            "message", result
                    )
            );

        } catch (RuntimeException e) {
            return ResponseEntity
                    .status(HttpStatus.UNAUTHORIZED)
                    .body(
                            Map.of(
                                    "success", false,
                                    "message", e.getMessage()
                            )
                    );

        } catch (Exception e) {
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(
                            Map.of(
                                    "success", false,
                                    "message", "An unexpected error occurred"
                            )
                    );
        }
    }

    // 3. View User Profile

    @GetMapping("/getProfile/{id}")
    public ResponseEntity<?> getUserProfile(
            @PathVariable Long id
    ) {
        try {
            UserDto userProfile = userService.getUserProfile(id);
            System.out.println(userProfile.getEmail() + userProfile.getFullName() + "User profile =============");

            return ResponseEntity.ok(
                    Map.of(
                            "success", true,
                            "data", userProfile
                    )
            );

        } catch (RuntimeException e) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body(
                            Map.of(
                                    "success", false,
                                    "message", e.getMessage()
                            )
                    );

        } catch (Exception e) {
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(
                            Map.of(
                                    "success", false,
                                    "message", "An unexpected error occurred"
                            )
                    );
        }
    }

    // 4. Update User Profile

    @PutMapping("/updateProfile/{id}")
    public ResponseEntity<?> updateUserProfile(
            @PathVariable Long id,
            @Valid @RequestBody UserDto userDto
    ) {
        try {
            UserDto updatedProfile = userService.updateUserProfile(id, userDto);

            return ResponseEntity.ok(
                    Map.of(
                            "success", true,
                            "message", "User profile updated successfully",
                            "data", updatedProfile
                    )
            );

        } catch (RuntimeException e) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body(
                            Map.of(
                                    "success", false,
                                    "message", e.getMessage()
                            )
                    );

        } catch (Exception e) {
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(
                            Map.of(
                                    "success", false,
                                    "message", "An unexpected error occurred"
                            )
                    );
        }
    }

    // 5. Access Booking History

    @GetMapping("/{id}/history")
    public ResponseEntity<?> getUserBookingHistory(
            @PathVariable Long id
    ) {
        try {
            List<Object> history =
                    userService.getUserBookingHistory(id);

            return ResponseEntity.ok(
                    Map.of(
                            "success", true,
                            "data", history
                    )
            );

        } catch (RuntimeException e) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body(
                            Map.of(
                                    "success", false,
                                    "message", e.getMessage()
                            )
                    );

        } catch (Exception e) {
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(
                            Map.of(
                                    "success", false,
                                    "message", "An unexpected error occurred"
                            )
                    );
        }
    }

    // 6. Access User Activity Logs

    @GetMapping("/{id}/logs")
    public ResponseEntity<?> getUserLogs(
            @PathVariable Long id
    ) {
        try {
            List<String> logs = userService.getUserLogs(id);

            return ResponseEntity.ok(
                    Map.of(
                            "success", true,
                            "data", logs
                    )
            );

        } catch (RuntimeException e) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body(
                            Map.of(
                                    "success", false,
                                    "message", e.getMessage()
                            )
                    );

        } catch (Exception e) {
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(
                            Map.of(
                                    "success", false,
                                    "message", "An unexpected error occurred"
                            )
                    );
        }
    }
}


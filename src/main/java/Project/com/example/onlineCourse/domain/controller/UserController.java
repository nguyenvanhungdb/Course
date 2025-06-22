package Project.com.example.onlineCourse.domain.controller;

import Project.com.example.onlineCourse.application.dto.request.user.AccountStatusRequest;
import Project.com.example.onlineCourse.application.dto.request.user.PasswordRequest;
import Project.com.example.onlineCourse.application.dto.request.user.UserRequest;
import Project.com.example.onlineCourse.application.dto.response.ApiResponse;
import Project.com.example.onlineCourse.application.dto.response.UserResponse;
import Project.com.example.onlineCourse.domain.entity.User;
import Project.com.example.onlineCourse.domain.factory.ResponseFactory;
import Project.com.example.onlineCourse.domain.service.user.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequiredArgsConstructor
@RequestMapping("${api.prefix}/users")
public class UserController {
  private final UserService userService;
  private final ResponseFactory responseFactory;

  @PostMapping("")
  public ResponseEntity<ApiResponse<Object>> createUser(@RequestBody UserRequest userRequest) {
    UserResponse user = userService.createUser(userRequest);
    return responseFactory.successResponseFactory(user, "User created successfully", HttpStatus.OK.value(), Optional.of(HttpStatus.CREATED.value()));
  }

  @GetMapping("/{id}")
  public ResponseEntity<ApiResponse<Object>> getUserById(@PathVariable Long id) {
    UserResponse user = userService.getUserById(id);
    return responseFactory.successResponseFactory(user, "Get user by id success", HttpStatus.OK.value(), Optional.of(HttpStatus.OK.value()));
  }

  @PatchMapping("/{id}")
  public ResponseEntity<ApiResponse<Object>> updateTotalUser(@PathVariable Long id, @RequestBody User userUpdate) {
    UserResponse user = userService.updateTotalUser(id, userUpdate);
    return responseFactory.successResponseFactory(user, "Update user by id success", HttpStatus.OK.value(), Optional.of(HttpStatus.OK.value()));
  }

  @PatchMapping("/details/{id}")
  public ResponseEntity<ApiResponse<Object>> updateDetails(@PathVariable Long id, @RequestBody UserRequest request) {
    UserResponse user = userService.updateDetails(id, request);
    return responseFactory.successResponseFactory(user, "Update user details success", HttpStatus.OK.value(), Optional.of(HttpStatus.OK.value()));
  }

  // TODO: test it when degisn CMS
//  @GetMapping("/getByEmail")
//  public ResponseEntity<ApiResponse<Object>> getUserByEmail(@RequestParam String email) {
//    User user = userService.getUserByEmail(email);
//    return responseFactory.successResponseFactory(user, "Get user by email success", HttpStatus.OK.value(), Optional.of(HttpStatus.OK.value()));
//  }

  //  @PostMapping("/role/{id}")
//  public ResponseEntity<ApiResponse<Object>> addRoleById(@PathVariable Long id, @RequestParam List<RoleStatus> role) {
//    User user = userService.addRole(id, role);
//    return responseFactory.successResponseFactory(user, "Add role to user success", HttpStatus.OK.value(), Optional.of(HttpStatus.OK.value()));
//  }
//
//  @DeleteMapping("/{id}")
//  public ResponseEntity<ApiResponse<Object>> removeRoleById(@PathVariable Long id, @RequestParam List<RoleStatus> role) {
//    User user = userService.removeRole(id, role);
//    return responseFactory.successResponseFactory(user, "Remove role to user success", HttpStatus.OK.value(), Optional.of(HttpStatus.OK.value()));
//  }
//  @PostMapping("/updateRole/{id}")
//  public ResponseEntity<ApiResponse<Object>> updateRoles(@PathVariable Long id, @RequestBody RoleUpdateRequest request) {
//    User user = userService.updateRoles(id, request.getRoles());
//    return responseFactory.successResponseFactory(user, "Update user roles success", HttpStatus.OK.value(), Optional.of(HttpStatus.OK.value()));
//  }

  @PostMapping("/password/{id}")
  public ResponseEntity<ApiResponse<Object>> updatePassword(@PathVariable Long id, @RequestBody PasswordRequest request) {
    UserResponse user = userService.updatePassword(id, request.getPassword());
    return responseFactory.successResponseFactory(user, "Update user password success", HttpStatus.OK.value(), Optional.of(HttpStatus.OK.value()));
  }

  @PostMapping("/status/{id}")
  public ResponseEntity<ApiResponse<Object>> updateAccountStatus(@PathVariable Long id, @RequestBody AccountStatusRequest request) {
    UserResponse user = userService.updateAccountStatus(id, request.getStatus(), request.getBannedReason(), request.getBannedAt());
    return responseFactory.successResponseFactory(user, "Update user account status success", HttpStatus.OK.value(), Optional.of(HttpStatus.OK.value()));
  }

  // TODO: test it when set up AWS
//  @PostMapping("/profile-image/{id}")
//  public ResponseEntity<ApiResponse<Object>> updateProfileImage(@PathVariable Long id, @RequestParam Blob profileImage) {
//    UserResponse user = userService.updateProfileImage(id, profileImage);
//    return responseFactory.successResponseFactory(user, "Update user profile image success", HttpStatus.OK.value(), Optional.of(HttpStatus.OK.value()));
//  }
//
//  @PostMapping("/thumbnail-image/{id}")
//  public ResponseEntity<ApiResponse<Object>> updateThumbnailImage(@PathVariable Long id, @RequestParam Blob thumbnailImage) {
//    UserResponse user = userService.updateThumbnailImage(id, thumbnailImage);
//    return responseFactory.successResponseFactory(user, "Update user thumbnail image success", HttpStatus.OK.value(), Optional.of(HttpStatus.OK.value()));
//  }
}

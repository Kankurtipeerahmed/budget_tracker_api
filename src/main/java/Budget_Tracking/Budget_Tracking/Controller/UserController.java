package Budget_Tracking.Budget_Tracking.Controller;

import Budget_Tracking.Budget_Tracking.DTOs.PhotoInfoDTO;
import Budget_Tracking.Budget_Tracking.DTOs.UploadPhotoResponseDTO;
import Budget_Tracking.Budget_Tracking.Entity.User;

import Budget_Tracking.Budget_Tracking.Services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@CrossOrigin
@RestController
@RequestMapping("/api/user")
public class UserController {
//    @Autowired private CurrentUser currentUser;
    @Autowired private UserService userService;
    @DeleteMapping("/delete")
    public String deleteUser(String email){
        userService.deleteUser(email);
        return "User and all related data deleted";
    }
    @PostMapping("/upload")
    public String upload(
            @RequestParam String email,
            @RequestParam MultipartFile file) throws Exception {

        userService.uploadPhoto(email, file);
        return "PHOTO_UPLOADED";
    }
    @GetMapping("/get")
    public ResponseEntity<byte[]> get(@RequestParam String email) {
        byte[] photo = userService.getPhoto(email);

        if (photo == null) return ResponseEntity.notFound().build();

        return ResponseEntity.ok()
                .contentType(MediaType.IMAGE_JPEG)
                .body(photo);
    }

    @DeleteMapping("/deletephoto")
    public String delete(@RequestParam String email) {
        userService.deletePhoto(email);
        return "PHOTO_DELETED";
    }
    @GetMapping("/info")
    public PhotoInfoDTO info(@RequestParam String email) {
        return userService.info(email);
    }
}
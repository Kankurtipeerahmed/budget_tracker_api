package Budget_Tracking.Budget_Tracking.Services;

import Budget_Tracking.Budget_Tracking.DTOs.PhotoInfoDTO;
import Budget_Tracking.Budget_Tracking.Entity.User;
import Budget_Tracking.Budget_Tracking.Repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service

public class UserService {
    @Autowired private UserRepository userRepo;
    public void deleteUser(String email){
        User user =userRepo.findByEmail(email).orElseThrow();
        userRepo.delete(user);
    }
    @Transactional
    public String uploadPhoto(String email, MultipartFile file) throws Exception{
        User user = userRepo.findByEmail(email).orElseThrow(()->new RuntimeException("user not found"));
        if(file==null||file.isEmpty()){
            throw  new Exception("File is empty");
        }
        user.setPhoto(file.getBytes());
        user.setPhotoType(file.getContentType());
        user.setPhotoName(file.getOriginalFilename());

        userRepo.save(user);
        return "Photo upload successfully";
    }

    public byte[] getPhoto(String email ){
        User user =userRepo.findByEmail(email).orElseThrow();
            return user.getPhoto();

    }
    @Transactional
    public String deletePhoto(String email){
        User user = userRepo.findByEmail(email).orElseThrow();
        user.setPhoto(null);
        user.setPhotoName(null);
        user.setPhotoType(null);
        userRepo.save(user);
        return "Photo Delete";
    }
    public PhotoInfoDTO info(String email){
        User user = userRepo.findByEmail(email).orElseThrow();
        return  new PhotoInfoDTO(user.getPhoto()!=null);

    }
}

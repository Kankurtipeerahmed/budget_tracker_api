package Budget_Tracking.Budget_Tracking.DTOs;

public class PhotoInfoDTO {
    private  String email;
    private  boolean hasPhoto;
    private String photoType;
    private String photoName;

    public PhotoInfoDTO() {
    }

    public PhotoInfoDTO(String email, boolean hasPhoto, String photoType, String photoName) {
        this.email = email;
        this.hasPhoto = hasPhoto;
        this.photoType = photoType;
        this.photoName = photoName;
    }

    public PhotoInfoDTO(boolean b) {
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public boolean isHasPhoto() {
        return hasPhoto;
    }

    public void setHasPhoto(boolean hasPhoto) {
        this.hasPhoto = hasPhoto;
    }

    public String getPhotoType() {
        return photoType;
    }

    public void setPhotoType(String photoType) {
        this.photoType = photoType;
    }

    public String getPhotoName() {
        return photoName;
    }

    public void setPhotoName(String photoName) {
        this.photoName = photoName;
    }
}

package Budget_Tracking.Budget_Tracking.DTOs;

public class UploadPhotoResponseDTO {
    private String message;

    public String getMessage() {
        return message;
    }

    public UploadPhotoResponseDTO(String message) {
        this.message = message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}

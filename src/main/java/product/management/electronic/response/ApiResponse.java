package product.management.electronic.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ApiResponse {
    private int statusCode;
    private String message;
    private Object data;

    public ApiResponse(int statusCode, Object data) {
        this.statusCode = statusCode;
        this.data = data;
        this.message = "Successfully";
    }

    public ApiResponse(int statusCode) {
        this.statusCode = statusCode;
        this.data = null;
        this.message = "Successfully";
    }
}

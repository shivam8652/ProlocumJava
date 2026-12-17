package in.prolocum.dto;

import java.io.Serializable;

public class ApiResponse implements Serializable {

    String httpStautsCode;
    String message;
    Object data;

    public ApiResponse(String httpStautsCode, String message, Object data) {
        this.httpStautsCode = httpStautsCode;
        this.message = message;
        this.data = data;
    }


    public String getHttpStautsCode() {
        return httpStautsCode;
    }

    public void setHttpStautsCode(String httpStautsCode) {
        this.httpStautsCode = httpStautsCode;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Object getData() {
        return data;
    }

    public void setData(Object data) {
        this.data = data;
    }
}

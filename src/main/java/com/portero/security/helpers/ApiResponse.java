package com.portero.security.helpers;

import org.springframework.stereotype.Component;

@Component("apiResponseBean")
public class ApiResponse<T> {
    private String status;
    private String message;
    private T data;
    private Object metadata;

    
    /**
	 * @param status
	 * @param message
	 * @param data
	 * @param metadata
	 */
	public ApiResponse() {
	
	}

	public ApiResponse(String status, String message, T data, Object metadata) {
        this.status = status;
        this.message = message;
        this.data = data;
        this.metadata = metadata;
    }

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public T getData() {
		return data;
	}

	public void setData(T data) {
		this.data = data;
	}

	public Object getMetadata() {
		return metadata;
	}

	public void setMetadata(Object metadata) {
		this.metadata = metadata;
	}

	@Override
	public String toString() {
		return "ApiResponse [status=" + status + ", message=" + message + ", data=" + data + ", metadata=" + metadata
				+ "]";
	}

    
}
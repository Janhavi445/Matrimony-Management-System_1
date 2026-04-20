package matrimony_management_system.Responce;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;



public class ErrorResponse {

	private int status;
	private String message;
	private LocalDateTime localdatetime;
	// getters and setters
		public int getStatus() {
			return status;
		}

		public void setStatus(int status) {
			this.status = status;
		}

		public String getMessage() {
			return message;
		}

		public void setMessage(String message) {
			this.message = message;
		}

		public LocalDateTime getLocaldatetime() {
			return localdatetime;
		}

		public void setLocaldatetime(LocalDateTime localdatetime) {
			this.localdatetime = localdatetime;
		}

		// constructors
		public ErrorResponse(int status, String message) {
			this.status = status;
			this.message = message;
			this.localdatetime = LocalDateTime.now();
		}

		public ErrorResponse() {
		}
}

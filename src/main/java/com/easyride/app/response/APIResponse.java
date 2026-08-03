package com.easyride.app.response;

import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
public class APIResponse {
	
	String message;
	Object data;

}

package com.bensmann.glue.service.v1

/**
 * 
 */
interface MailService {
	
	/**
	 * 
	 */
	boolean sendEmail(String apiKey, String to, String cc, String bcc, String subject, String body)
	
}

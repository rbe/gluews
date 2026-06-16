package com.bensmann.glue.service.v1.impl

import com.bensmann.glue.service.*
import com.bensmann.glue.service.v1.*
import javax.jws.*
import org.apache.commons.mail.SimpleEmail

/**
 * 
 */
//@WebService()
class GxmailService implements MailService {
	
	/**
	 * The scope. See http://www.grails.org/Services.
	def scope = "singleton" // prototype request flash flow conversation session singleton
	 */
	
	/**
	 * Transactional?
	boolean transactional = true
	 */
	
	/**
	 * The API helper service.
	 */
	def apiHelperService
	
	/**
	 * Expose as CXF web service.
	 */
	static expose = ["cxf"]
	
	/*
		// MultiPart - Create the email message
		MultiPartEmail email = new MultiPartEmail();
		// Create the attachment
		EmailAttachment attachment = new EmailAttachment();
		attachment.setURL(new URL("http://www.apache.org/images/asf_logo_wide.gif"));
		attachment.setDisposition(EmailAttachment.ATTACHMENT);
		attachment.setDescription("Apache logo");
		attachment.setName("Apache logo");
		//
		// HTML - Create the email message
		HtmlEmail email = new HtmlEmail();
		// embed the image and get the content id
		URL url = new URL("http://www.apache.org/images/asf_logo_wide.gif");
		String cid = email.embed(url, "Apache logo");
		// set the html message
		email.setHtmlMsg("<html>The apache logo - <img src=\"cid:"+cid+"\"></html>");
		// set the alternative message
		email.setTextMsg("Your email client does not support HTML messages");
		//
		// SSL, TLS
		email.setTLS(true)
		email.setSSL(true)
	 */
	
	/**
	 * 
	 */
	//@WebResult(name="sendEmailResult")
	//@WebMethod(operationName="sendEmail")
	//@WebParam(name="apiKey") String apiKey,
	//@WebParam(name="to") String to,
	//@WebParam(name="cc") String cc,
	//@WebParam(name="bcc") String bcc,
	//@WebParam(name="subject") String subject,
	//@WebParam(name="body") String body
	@Override
	boolean sendEmail(
		String apiKey,
		String to,
		String cc,
		String bcc,
		String subject,
		String body
	) {
		// Build ident
		def ident = "apikey=${apiKey} to=${to}, cc=${cc}, bcc=${bcc}, subject=${subject}, body length=${body?.length() ?: 0}"
		if (log.traceEnabled) log.trace "sendEmail: ident=${ident}"
		// Result
		def result = false
		// Get service profile
		def serviceProfile = apiHelperService.serviceProfile(apiKey: apiKey, serviceName: this.class.name)
		if (serviceProfile) {
			// Set default values for missing values
			// Charset
			if (!serviceProfile.charset) serviceProfile.charset = "UTF-8"
			// Host
			if (!serviceProfile.host) serviceProfile.host = "localhost"
			// Port
			if (!serviceProfile.port) {
				serviceProfile.port = 25
			} else {
				serviceProfile.port = serviceProfile.port.toInteger() // Convert String -> Integer
			}
			// Standard SSL port
			if (serviceProfile.useSSL || !serviceProfile.port) {
				serviceProfile.port = 465
			}
			// Proceed if "From:" is set
			if (serviceProfile?.from) {
				try {
					// Send email
					def email = new SimpleEmail()
					email.with {
						// Host, port, ...
						setHostName(serviceProfile.host)
						setSmtpPort(serviceProfile.port)
						if (serviceProfile.username && serviceProfile.password) {
							setAuthentication(serviceProfile.username, serviceProfile.password)
						}
						if (serviceProfile.useSSL || serviceProfile.port == 465) {
							setSSL(true)
						}
						// Set charset and body
						setCharset(serviceProfile.charset)
						// To
						if (to?.length() > 2) {
							def toBytes = new String(to.getBytes(serviceProfile.charset))
							if (toBytes.length() > 0) {
								toBytes.split(",").each {
									def s = new String(it.getBytes(serviceProfile.charset), serviceProfile.charset)
									addTo(s, s, serviceProfile.charset)
								}
							}
						}
						// Cc
						if (cc?.length() > 2) {
							def ccBytes = new String(cc.getBytes(serviceProfile.charset))
							if (ccBytes.length() > 0) {
								ccBytes.split(",").each {
									def s = new String(it.getBytes(serviceProfile.charset), serviceProfile.charset)
									addCc(s, s, serviceProfile.charset)
								}
							}
						}
						// Bcc
						if (bcc?.length() > 2) {
							def bccBytes = new String(bcc?.getBytes(serviceProfile.charset))
							if (bccBytes.length() > 0) {
								bccBytes.split(",").each {
									def s = new String(it.getBytes(serviceProfile.charset), serviceProfile.charset)
									addBcc(s, s, serviceProfile.charset)
								}
							}
						}
						// Reply-to
						//// TODO setReplyTo()
						// From
						setFrom(serviceProfile.from, serviceProfile.fromName ?: "GxMail Service")
						// Subject
						setSubject(subject ?: "Forgotton subject.")
						// Set body
						if (!body) body = "The surprise is - there  i s  n o  surprise."
						setMsg(new String(body.getBytes(serviceProfile.charset), serviceProfile.charset))
						// Send it
						addHeader("X-Mailer", "${this.class.simpleName}/0" as String)
						send()
					}
					apiHelperService.logInfo(message: "Successfully sent email: from=${serviceProfile.from}, ${ident}")
					result = true
				} catch (e) {
					/*if (log.debugEnabled)*/ e.printStackTrace()
					apiHelperService.logError(message: "Cannot send email from ${serviceProfile.from} ${ident}: ${e}")
					log.error "sendEmail: ${ident}: ${e}"
				}
			} else {
				apiHelperService.logError(message: "Cannot send email: ${ident}: no from address")
				log.error "sendEmail: ${ident}: No from"
			}
		} else {
			apiHelperService.logError(message: "No service profile for ${ident}")
		}
		result
	}
	
}

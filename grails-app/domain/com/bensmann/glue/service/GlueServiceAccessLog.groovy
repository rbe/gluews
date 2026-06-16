package com.bensmann.glue.service

/**
 * 
 */
class GlueServiceAccessLog {
	
	Date dateCreated
	String name
	
	String remoteHost
	String remoteAddr
	String remotePort
	String localName
	String localAddr
	String localPort
	String requestedSessionIdFromUrl
	Boolean requestedSessionIdValid
	String requestURL
	String contentType
	String method
	String secure
	String xRealIP
	String xForwardedFor
	
	String messageType
	String message
	
	def beforeInsert = {
		checkName()
	}
	
	def checkName() {
		if (!name || name ==~ /GENERATED.*/) {
			name = "Log entry: ${remoteAddr}:${remotePort} -> ${requestURL}"
		}
	}
	
	static mapping = {
		table "T0_SVCXSLOG"
	}
	
	static constraints = {
		name(nullable: true)
		remoteHost(nullable: false)
		remoteAddr(nullable: false)
		remotePort(nullable: false)
		localName(nullable: false)
		localAddr(nullable: false)
		localPort(nullable: false)
		requestedSessionIdFromUrl(nullable: false)
		requestedSessionIdValid(nullable: false)
		requestURL(nullable: false)
		contentType(nullable: false)
		method(nullable: false)
		secure(nullable: false)
		xRealIP(nullable: true)
		xForwardedFor(nullable: true)
		messageType(nullable: false, inList: ["INFO", "DEBUG", "WARNING", "ERROR"])
		message(nullable: true, maxSize: 4000)
	}
	
	static glueConstraints = {
		glue {
		}
	}
	
}

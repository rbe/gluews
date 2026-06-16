package com.bensmann.glue.service

import java.util.UUID
import org.springframework.web.context.request.RequestContextHolder as RCH

/**
 * 
 */
class ApiHelperService {
	
	/**
	 * The scope. See http://www.grails.org/Services.
	 */
	def scope = "singleton" // prototype request flash flow conversation session singleton
	
	/**
	 * Transactional?
	 */
	boolean transactional = false
	
	/**
	 * Glue's name service.
	 */
	def glueNameService
	
	/**
	 * Get information about remote client.
	 */
	def getRemoteInfo() {
		def req = RCH.currentRequestAttributes()?.currentRequest
		if (req) {
			def m = [:]
			// Standard information form request
			["remoteHost", "remoteAddr", "remotePort",
			"localName", "localAddr", "localPort",
			"requestedSessionIdFromUrl", "requestedSessionIdValid",
			"requestURL", "contentType", "method", "secure"].each {
				m[it] = req."${it}"
			}
			// Special HTTP headers
			["X-Real-IP", "X-Forwarded-For"].each {
				// Convert X-Real-IP -> xRealIP
				m[glueNameService.lcFirst(glueNameService.mapDashToCamelCase(it))] = req.getHeader(it)
			}
			m
		}
	}
	
	/**
	 * 
	 */
	def logInfo(arg) {
		new GlueServiceAccessLog(getRemoteInfo() + [message: arg?.message, messageType: "INFO"]).save(flush: true)
	}
	
	/**
	 * 
	 */
	def logWarning(arg) {
		new GlueServiceAccessLog(getRemoteInfo() + [message: arg?.message, messageType: "WARNING"]).save(flush: true)
	}
	
	/**
	 * 
	 */
	def logDebug(arg) {
		new GlueServiceAccessLog(getRemoteInfo() + [message: arg?.message, messageType: "DEBUG"]).save(flush: true)
	}
	
	/**
	 * 
	 */
	def logError(arg) {
		new GlueServiceAccessLog(getRemoteInfo() + [message: arg?.message, messageType: "ERROR"]).save(flush: true)
	}
	
	/**
	 * Check an API key: look it up from database.
	 */
	def checkAPIKey(arg) {
		// Compare API key and domain
		if (arg.domain) {
			assert arg.apiKey == UUID.nameUUIDFromBytes(domain.bytes)
		} else {
			def m = "Could not check API key, no domain!"
			logWarning(message: m)
			log.warn "checkAPIKey(${arg.inspect()}): ${m}"
		}
		def glueApiKey = GlueApiKey.findByApiKey(arg.apiKey)
		if (glueApiKey) {
			glueApiKey
		} else {
			log.error "checkAPIKey: Wrong API key: ${arg.apiKey ?: "no key given"}"
		}
	}
	
	/**
	 * Get service profile settings for a certain service and API key.
	 */
	def serviceProfile(arg) {
		def settings = checkAPIKey(apiKey: arg.apiKey, domain: arg.domain)?.serviceProfileSettings(name: arg.serviceName)
		if (settings) {
			settings
		} else {
			log.error "serviceProfile: No service profile for ${arg.serviceName} found for API key ${arg.apiKey ?: "no key given"}. Maybe wrong API key?"
		}
	}
	
}

package com.bensmann.glue.service

import java.util.UUID

/**
 * 
 */
class GlueApiKey {
	
	Date dateCreated
	Date lastUpdated
	
	/**
	 * Just a name.
	 */
	String name
	
	/**
	 * The client's domain.
	 */
	String domain
	
	/**
	 * The generated UUID.
	 */
	String apiKey
	
	/**
	 * 
	 */
	def beforeInsert = {
		if (!name || name ==~ /GENERATED.*/) {
			name = "API Key for ${domain}"
		}
	}
	
	/**
	 * Generate an API key.
	 */
	def static generateApiKey(arg) {
		(arg.domain ? UUID.nameUUIDFromBytes(arg.domain.bytes) : UUID.randomUUID()).toString()
	}
	
	/**
	 * Create a map of all settings for a certain service.
	 */
	def serviceProfileSettings(arg) {
		def m = [:]
		serviceProfile?.grep { it.name == arg.name }.each {
			m[it.key] = it.value
		}
		m
	}
	
	static hasMany = [
		serviceProfile: GlueServiceProfile
	]
	
	static mapping = {
		table "T0_APIKEY"
	}
	
	static constraints = {
		//dateCreated(nullable: true)
		lastUpdated(nullable: true)
		name(nullable: true)
		domain(nullable: false, unique: true, editable: false)
		apiKey(nullable: false, unique: true, editable: false)
		serviceProfile(nullable: true)
	}
	
	static glueConstraints = {
		glue {
			property(name: "serviceProfile") {
				mapping(type: "one-to-my-many")
				widget {
					component(test: "lessThan", value: 10, type: "checkbox")
					component(test: "moreThan", value: 10, type: "list")
				}
				autoComplete true
			}
		}
	}
	
}

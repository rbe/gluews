package com.bensmann.glue.service

/**
 * Manage settings for a certain service.
 */
class GlueServiceProfile {
	
	/**
	 * The class name of a service.
	 */
	String name
	
	String key
	String value
	
	static mapping = {
		table "T0_SVCPROF"
	}
	
	static contraints = {
		name(nullable: false)
		key(nullable: false, unique: true)
		value(nullable: false)
	}
	
	static glueConstraints = {
		glue {
		}
	}
	
}

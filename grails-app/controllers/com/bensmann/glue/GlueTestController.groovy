package com.bensmann.glue

import com.bensmann.glue.GlueWsClientService

/**
 * 
 */
class GlueTestController {
	
	/**
	 * Use Glue: dynamically injected controller methods.
	 */
	def useGlue = true
	
	/**
	 * 
	 */
	def glueWsClientService
	
	/**
	 * The before interceptor.
	 */
	def beforeInterceptor = {
		responseNoCache()
	}
	
	//
	// WEB SERVICE
	//
	
	/**
	 * 
	 */
	def mailwebservice = {
		def start = System.currentTimeMillis()
		if (log.traceEnabled) log.trace "mailwebservice(${params.inspect()})"
		def result = glueWsClientService.mailService()?.sendEmail(
			"gluekey1-ralf-xaxa-ybyb-bensmann1234",
			["ralfbensmann@googlemail.com"],
			[], [],
			"betreff üäöß",
			new String("hier text\n\nhallo üäöÄÖÜß @ € ".getBytes("UTF-8"), "UTF-8")
		)
		def stop = System.currentTimeMillis()
		render "mailwebservice(${params.inspect()}): result=${result} in ${stop - start} ms"
	}
	
}

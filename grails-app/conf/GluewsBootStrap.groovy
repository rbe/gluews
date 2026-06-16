import com.bensmann.glue.service.*

/**
 * 
 */
class GluewsBootStrap {
	
	/**
	 * Create an API key including service profile(s).
	 */
	def private _addApiKey(arg) {
		def apiKey = GlueApiKey.findByApiKey(arg.apiKey)
		if (!apiKey) {
			apiKey = new GlueApiKey(apiKey: arg.apiKey, domain: arg.domain)
			/*apiKey.save(flush: true)
			apiKey.refresh()*/
			arg.serviceProfile?.each {
				apiKey.addToServiceProfile(it)
			}
			apiKey.save(flush: true)
		}
	}
	
	def init = { servletContext ->
		println "GluewsBootStrap.init"
		// Create an API key
		/*
		def apiKey = GlueApiKey.generateApiKey(domain: "de.corma")
		println "apiKey=${apiKey}"
		def g = new GlueApiKey(name: "GENERATED", domain: "de.corma", apiKey: apiKey)
		g.save(flush: true)
		*/
		//
		def apiKeys = [
			rbe: [
				apiKey: "gluekey1-ralf-xaxa-ybyb-bensmann1234",
				domain: "bensmann.com",
				serviceProfile: [
					new GlueServiceProfile(name: "com.bensmann.glue.service.v1.impl.GxmailService", key: "host", value: "mail.1ci.net"),
					new GlueServiceProfile(name: "com.bensmann.glue.service.v1.impl.GxmailService", key: "port", value: "465"),
					new GlueServiceProfile(name: "com.bensmann.glue.service.v1.impl.GxmailService", key: "useSSL", value: "true"),
					new GlueServiceProfile(name: "com.bensmann.glue.service.v1.impl.GxmailService", key: "username", value: "ralf@1ci.net"),
					new GlueServiceProfile(name: "com.bensmann.glue.service.v1.impl.GxmailService", key: "password", value: "blabla"),
					new GlueServiceProfile(name: "com.bensmann.glue.service.v1.impl.GxmailService", key: "fromName", value: "Bensmann - Support"),
					new GlueServiceProfile(name: "com.bensmann.glue.service.v1.impl.GxmailService", key: "from", value: "support@bensmann.com"),
				]
			],
			corma: [
				apiKey: "ed38f003-9fd4-3b31-9a7d-9116bfd0e7d9",
				domain: "corma.de",
				serviceProfile: [
					new GlueServiceProfile(name: "com.bensmann.glue.service.v1.impl.GxmailService", key: "host", value: "mail.1ci.net"),
					new GlueServiceProfile(name: "com.bensmann.glue.service.v1.impl.GxmailService", key: "port", value: "465"),
					new GlueServiceProfile(name: "com.bensmann.glue.service.v1.impl.GxmailService", key: "useSSL", value: "true"),
					new GlueServiceProfile(name: "com.bensmann.glue.service.v1.impl.GxmailService", key: "username", value: "corma@1ci.net"),
					new GlueServiceProfile(name: "com.bensmann.glue.service.v1.impl.GxmailService", key: "password", value: "corma1ci"),
					new GlueServiceProfile(name: "com.bensmann.glue.service.v1.impl.GxmailService", key: "fromName", value: "corma DataDownloader"),
					new GlueServiceProfile(name: "com.bensmann.glue.service.v1.impl.GxmailService", key: "from", value: "corma@1ci.net"),
				]
			]
		]
		apiKeys.each { k, v ->
			println "GluewsBootStrap.init: checking API key for ${k}"
			_addApiKey(v)
		}
	}
	
	def destroy = {
	}
	
}

import grails.util.GrailsUtil

/**
 * 
 */
class GluewsGrailsPlugin {
	
	/**
	 * Author and plugin.
	 */
	def author = "Ralf Bensmann"
	def authorEmail = "grails@bensmann.com"
	def title = "Glue WS -- Glue web services"
	def description = """SOAP and REST web services for Glue."""
	
	/**
	 * URL to the plugin's documentation.
	 */
	def documentation = "http://grails.org/gluews+Plugin"
	
	/**
	 * The plugin version.
	 */
	def version = "1.1.0"
	
	/**
	 * The version or versions of Grails the plugin is designed for.
	 */
	def grailsVersion = "1.3.1 > *"
	
	/**
	 * Other plugins this plugin depends on.
	 */
	def dependsOn = [
		controllers: GrailsUtil.grailsVersion,
		core: GrailsUtil.grailsVersion,
		hibernate: GrailsUtil.grailsVersion,
		cxf: "0.5.1 > *",
		glue: "1.3.0 > *"
	]
	
	/**
	 * 
	 */
	def loadAfter = [
		"controllers",
		"hibernate",
		"glue"
	]
	
	/**
	 * Other plugins influenced by this plugin.
	 * See http://www.grails.org/Auto+Reloading+Plugins
	 */
	def influences = []
	
	/**
	 * Plugins to observe for changes.
	 * See http://www.grails.org/Auto+Reloading+Plugins
	 */
	def observe = [
		"controllers",
		"hibernate"
	]
	
	/**
	 * Resources to watch.
	 * See http://www.grails.org/Auto+Reloading+Plugins
	 */
	def watchedResources = []
	
	/**
	 * Resources that are excluded from plugin packaging.
	 */
	def pluginExcludes = [
		"grails-app/views/"
	]
	
	/**
	 * Implement runtime spring config (optional).
	 * See http://www.grails.org/Runtime+Configuration+Plugins
	 */
	def doWithSpring = {
	}
	
	/**
	 * Implement post initialization spring config (optional).
	 * See http://www.grails.org/Runtime+Configuration+Plugins
	 */
	def doWithApplicationContext = { applicationContext ->
	}
	
	/**
	 * Implement additions to web.xml (optional).
	 * See http://www.grails.org/Runtime+Configuration+Plugins
	 */
	def doWithWebDescriptor = { xml ->
	}
	
	/**
	 * Implement registering dynamic methods to classes (optional).
	 * See http://www.grails.org/Plugin+Dynamic+Methods
	 */
	def doWithDynamicMethods = { ctx ->
	}
	
	/**
	 * Implement code that is executed when any artefact that this plugin is
	 * watching is modified and reloaded. The event contains: event.source,
	 * event.application, event.manager, event.ctx, and event.plugin.
	 */
	def onChange = { event ->
		println "${this.class.name}: onChange"
	}
	
	/**
	 * Implement code that is executed when the project configuration changes.
	 * The event is the same as for 'onChange'.
	 */
	def onConfigChange = { event ->
		println "${this.class.name}: onConfigChange"
	}
	
	/**
	 * 
	 */
	def onShutdown = { event ->
		println "${this.class.name}: shutdown"
	}
	
}

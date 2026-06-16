package com.bensmann.glue.service.v1

/**
 * 
 */
interface DefinitionService {
	
	boolean createTable(String name)
	boolean addFieldToTable(String tableName, String fieldName)
	
	boolean createView(String name)
	boolean addFieldToView(String viewName, String fieldName, String component)
	void getView(String name)
	
}

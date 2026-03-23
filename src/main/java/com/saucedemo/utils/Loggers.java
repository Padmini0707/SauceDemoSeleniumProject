package com.saucedemo.utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.core.Logger;

public class Loggers {
	
	private static Logger logger;
	
	public static Logger assignLogger(Class<?> classes) {
		logger=(Logger) LogManager.getLogger(classes);
		return logger;
	}

}

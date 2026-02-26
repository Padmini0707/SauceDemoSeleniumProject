package com.saucedemo.utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Properties;

public class ConfigReader {
	
	private static String configFilePath=".//src//test//resources//config.properties";
	
	public static HashMap<String,String> readConfigFile() throws IOException {
		HashMap<String,String> hmap=new HashMap<>();
		Properties prop=new Properties();
		
		FileInputStream fis=new FileInputStream(configFilePath);
		
		prop.load(fis);
		
		hmap.put("baseUrl",prop.getProperty("base_url"));
		
		return hmap;
			
		
	}
	
	public static String getUrl()  {
		try {
			String url=readConfigFile().get("baseUrl");
			if(url==null ||url.isEmpty()) {
				throw new IllegalStateException("Base URL not found in configuration file");
			}
			return url;
		} catch (Exception e) {
			throw new RuntimeException("Configuration file could not be read", e);
		}
	}

}

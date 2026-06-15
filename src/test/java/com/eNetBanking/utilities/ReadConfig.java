package com.eNetBanking.utilities;

import java.io.File;
import java.io.FileInputStream;
import java.util.Properties;

public class ReadConfig {
	Properties pro;
	
	public ReadConfig() {
		File src = new File("./Configuration/config.properties");
		try {
			FileInputStream fis= new FileInputStream(src);
			pro=new Properties();
			pro.load(fis);
		}catch(Exception e) {
			System.out.println(e.getMessage());
		}
	}
	
	public String getApplicationURL() {
		String url = pro.getProperty("baseUrl");
		return url;
	}
	
	public String getUsername() {
		String username = pro.getProperty("uName");
		return username;
	}
	
	public String getUserpwd() {
		String userpwd = pro.getProperty("uPwd");
		return userpwd;
	}
	
	public String getChromePath() {
		String chpath= pro.getProperty("chromepath");
		return chpath;
	}
	
	public String getGeckoPath() {
		String gepath= pro.getProperty("firefoxpath");
		return gepath;
	}
	
	public String getTransferAmount() {
	    return pro.getProperty("transferAmount");
	}
	
}

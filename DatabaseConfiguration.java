package com.srinuvasulu.Value;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Autowired;
@Component
public class DatabaseConfiguration{
	//private int port;
	//private String url;
	//private String userName;
	//private String password;
	//@Value("1521")
	@Value("${db.port.number}")
	private int port;
	//@Value("localhost:1521:xe")
	@Value("${db.url}")
	private String url;
	//@Value("Srinuvasulu")
	@Value("${db.userName}")
	private String userName;
	//@Value("srinu@05")
	@Value("${db.password}")
	private String password;
	@Autowired
	private DbProfile dbProfile;
	public DatabaseConfiguration() {
		System.out.println("Database Configuration is Created......");
	}
	public int getPort() {
		return port;
	}
	public void setPort(int port) {
		this.port = port;
	}
	public String getUrl() {
		return url;
	}
	public void setUrl(String url) {
		this.url = url;
	}
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public DbProfile getDbProfile() {
		return dbProfile;
	}
	public void setDbProfile(DbProfile dbProfile) {
		this.dbProfile = dbProfile;
	}
}

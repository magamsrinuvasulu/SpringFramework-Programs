package com.srinuvasulu.Value;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import java.util.List;
@Component
public class DbProfile {
	@Value("${db.applicationName}")
	private String applicationName;
	@Value("${db.driverClassName}")
	 private String driverClassName;
	@Value("${db.poolSize}")
	 private int poolSize;
	@Value("${db.connectionTimeout}")
	 private long connectionTimeout;
	@Value("${db.scheme.name}")
	 private String schemaName;
	@Value("${db.sslEnabled}")
	 private boolean sslEnabled;
	@Value("${db.showSql}")
	 private boolean showSql;
	@Value("${db.environment}")
	 private String environment;
	@Value("${db.supportedRoles}")
	 private List<String> supportedRoles;
	 public DbProfile() {
		 System.out.println("**********DB Profile is Created************");
	 }
	 public String getApplicationName() {
		 return applicationName;
	 }
	 public void setApplicationName(String applicationName) {
		 this.applicationName = applicationName;
	 }
	 public String getDriverClassName() {
		 return driverClassName;
	 }
	 public void setDriverClassName(String driverClassName) {
		 this.driverClassName = driverClassName;
	 }
	 public int getPoolSize() {
		 return poolSize;
	 }
	 public void setPoolSize(int poolSize) {
		 this.poolSize = poolSize;
	 }
	 public long getConnectionTimeout() {
		 return connectionTimeout;
	 }
	 public void setConnectionTimeout(long connectionTimeout) {
		 this.connectionTimeout = connectionTimeout;
	 }
	 public String getSchemaName() {
		 return schemaName;
	 }
	 public void setSchemaName(String schemaName) {
		 this.schemaName = schemaName;
	 }
	 public boolean isSslEnabled() {
		 return sslEnabled;
	 }
	 public void setSslEnabled(boolean sslEnabled) {
		 this.sslEnabled = sslEnabled;
	 }
	 public boolean isShowSql() {
		 return showSql;
	 }
	 public void setShowSql(boolean showSql) {
		 this.showSql = showSql;
	 }
	 public String getEnvironment() {
		 return environment;
	 }
	 public void setEnvironment(String environment) {
		 this.environment = environment;
	 }
	 public List<String> getSupportedRoles() {
		 return supportedRoles;
	 }
	 public void setSupportedRoles(List<String> supportedRoles) {
		 this.supportedRoles = supportedRoles;
	 }
	 @Override
	 public String toString() {
		return "DbProfile [applicationName=" + applicationName + ", driverClassName=" + driverClassName + ", poolSize="
				+ poolSize + ", connectionTimeout=" + connectionTimeout + ", schemaName=" + schemaName + ", sslEnabled="
				+ sslEnabled + ", showSql=" + showSql + ", environment=" + environment + ", supportedRoles="
				+ supportedRoles + "]";
	 }
}

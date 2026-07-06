package Utilities;

	import java.io.FileInputStream;
	import java.util.Properties;

	public class ConfigReader {

	    Properties prop;

	    public ConfigReader() {

	        try {
	            FileInputStream fis = new FileInputStream("C:\\Users\\ajay gonate\\eclipse-workspace\\28octcorejava\\GoWorldTrade\\src\\test\\resources\\configprope\\config.properties");
	            prop = new Properties();
	            prop.load(fis);
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }

	    public String getUrl() {
	        return prop.getProperty("url");
	    }

	    public String getBrowser() {
	        return prop.getProperty("browser");
	    }
	}


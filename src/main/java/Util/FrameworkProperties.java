package Util;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class FrameworkProperties {
    private InputStream inputStream;
    private String value;

    public String getProperty(String key) {

        try {
            Properties properties = new Properties();
            String propFileName = Constants.prop_file_name;
            inputStream = getClass().getClassLoader().getResourceAsStream(propFileName);

            if (inputStream != null) {
                properties.load(inputStream);
            } else throw new FileNotFoundException("frameworkFile is missing");

            value = (String) properties.get(key);


        } catch (IOException e) {
            e.printStackTrace();
        }
        return value;
    }


}

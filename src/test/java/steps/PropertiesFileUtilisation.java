package steps;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class PropertiesFileUtilisation {
    public static void main(String[] args) throws IOException {
        Properties properties = null;
        try {
            FileInputStream f = new FileInputStream("src/test/resources/config.proprties");
           properties = new Properties();
           properties.load(f);


        }catch (IOException e) {
            System.out.println(e.getMessage());



        }
        System.out.println(System.getProperty("browser"));
        System.out.println(properties.getProperty("browser"));
        System.out.println( System.getenv("test"));
        String.format("%s%s", "sss","sss");


    }
}

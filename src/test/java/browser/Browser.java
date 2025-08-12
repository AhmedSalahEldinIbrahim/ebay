package browser;

import driver.WebDriverSingleton;
import pages.Search;

import java.io.IOException;


public class Browser {
    private final WebDriverSingleton webDriverSingleton = WebDriverSingleton.getDriverSingleton();
    public static Search search;



    public Browser() throws IOException {
        search= new Search();
    }


}



package utils;

import org.testng.annotations.DataProvider;

public class SortingDataProvider {

    // task1 data provider for multiple sorting options
    @DataProvider(name = "sortingOptions")
    public static Object[][] getSortingOptions() {
        return new Object[][]{
                {"Price (low to high)"},
                {"Price (high to low)"},
                {"Name (A to Z)"}
        };
    }
    
    // task2 data provider for Name (A to Z) sorting option
    @DataProvider(name = "nameAZOption")
    public static Object[][] getNameAZOption() {
        return new Object[][]{
                {"Name (A to Z)"}
        };
    }
}

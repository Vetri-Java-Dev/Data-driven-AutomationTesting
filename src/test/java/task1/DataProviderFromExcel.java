package task1;

import org.testng.annotations.DataProvider;
import com.utility.ExcelUtils;

public class DataProviderFromExcel {
	
	@DataProvider(name="testDataForValidLogin",parallel=true)
	public static Object[][] getValidData() {
	    return ExcelUtils.readExcel("testDataForTutorialNinja.xlsx", "Sheet1");
	}

    @DataProvider(name = "testDataForInvalidLogin" , parallel = true)
    public static Object[][] getInvalidData() {
        return ExcelUtils.readExcel("testDataForTutorialNinja.xlsx", "Sheet2");
    }
    
    @DataProvider(name="testDataForValidSearch",parallel=true)
	public static Object[][] getValidDataSearch() {
	    return ExcelUtils.readExcel("testDataForTutorialNinja.xlsx", "Sheet3");
	}
    
    @DataProvider(name="testDataForInvalidSearch",parallel=true)
	public static Object[][] getInvalidDataSearch() {
	    return ExcelUtils.readExcel("testDataForTutorialNinja.xlsx", "Sheet4");
	}
    
}
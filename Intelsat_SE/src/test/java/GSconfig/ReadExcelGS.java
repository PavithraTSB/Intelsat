package GSconfig;

import java.io.File;

import javax.swing.plaf.basic.BasicInternalFrameTitlePane.SystemMenuBar;

import io.cucumber.java.en.Given;

public class ReadExcelGS {
	
@Given ("Retreive datas from GS template Airline specific \"(.*)\" and \"(.*)\" from Testdata $")
public void gstemplate(String Airline,String Revision) {
	String Filename="D21903-"+Airline+"_"+Revision+"_Ground_Service_Configuration.xlsx";
	File file= new File(System.getProperty("user.dir")+"/src/test/resources/Testdata/"+Filename);
	System.out.println("Filename"+Filename);
	
	
	
}

		
	

}

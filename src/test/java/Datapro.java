import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Datapro {


    @Test(dataProvider = "method")

    public  void datamethod(String s,String s1){
        System.out.println(s+" "+s1);
    }

    @DataProvider
    public Object[][] method(){
//        Object[][] data = new Object[2][2];
//        data[0][0] = "firstsetusername";
//        data[0][1] = "secondsetpassword";
//
//        data[1][0] = "secondsetusername";
//        data[1][1] = "secondsetpassword";



        return new Object[][]{{"hello","1234"},{"say","1234"}} ;

    }
}

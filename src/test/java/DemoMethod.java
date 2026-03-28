import org.testng.Assert;
import org.testng.annotations.Test;

public class DemoMethod {
    @Test(enabled = false)
    public void method(){
        System.out.println(" hello");

    }
    @Test(timeOut = 5000 )
    public void bmethod(){
        System.out.println(" b hello");
    }

    @Test
    public void cmethod(){
        System.out.println(" c hello");

    }
}

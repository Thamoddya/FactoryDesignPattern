package src;

import com.phone.Android;
import com.phone.OS;

/**
 *
 * @author thamoddyarashmitha
 */
public class FactoryMain {
    public static void main(String[] args) {
        
        OperatingSystemFactory osf = new OperatingSystemFactory();
        OS osobj = osf.getInstance("Closed");
        osobj.spec();
        
    }
}

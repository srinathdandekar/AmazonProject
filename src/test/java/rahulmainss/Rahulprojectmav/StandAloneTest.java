package rahulmainss.Rahulprojectmav;

import org.testng.annotations.Test;
import Orghrm.Orghmrmlaunch;

public class StandAloneTest extends Lauchingbroser {

    @Test
    public void m1() {

        Orghmrmlaunch obj = new Orghmrmlaunch(driver);
        obj.enterUsername("Admin");
        obj.enterPassword("admin123");
        obj.login();

    }
}
package screen_test;

import base.Base;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;

public class HomeTest extends Base {
    @Test
    public void testHome() {
        Assert.assertEquals(HomePage.InHomePage(), "نحو منظومة توريد أكثر كفاءة، شفافية، واستدامة");
    }
}

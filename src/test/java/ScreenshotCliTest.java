import org.testng.annotations.Test;
import static org.testng.Assert.assertThrows;

public class ScreenshotCliTest {
    @Test
    public void rejectsInvalidArguments() {
        assertThrows(IllegalArgumentException.class, () ->
            com.celikgumusdag.screenshot.ScreenshotCli.main(new String[]{"file:///tmp/test"}));
        assertThrows(IllegalArgumentException.class, () ->
            com.celikgumusdag.screenshot.ScreenshotCli.main(new String[]{"a", "b", "c"}));
    }
}

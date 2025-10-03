import net.serenitybdd.junit5.SerenityJUnit5Extension;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.platform.suite.api.IncludeEngines;
import org.junit.platform.suite.api.IncludeTags;
import org.junit.platform.suite.api.SelectClasspathResource;
import org.junit.platform.suite.api.Suite;

@Suite
@ExtendWith(SerenityJUnit5Extension.class)
@IncludeEngines("cucumber")
@SelectClasspathResource("/features")
@IncludeTags({"UI"})
public class TestRunner {
}


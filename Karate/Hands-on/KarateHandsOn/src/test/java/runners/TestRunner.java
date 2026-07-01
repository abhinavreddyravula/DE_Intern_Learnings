package runners;

import com.intuit.karate.junit5.Karate;

public class TestRunner {

    @Karate.Test
    Karate testAll() {
        return Karate.run(
                "classpath:features/GetUser.feature",
                "classpath:features/EnvironmentDemo.feature",
                "classpath:features/SchemaValidation.feature",
                "classpath:features/Assertions.feature",
                "classpath:features/GetUserData.feature",
                "classpath:features/CallFeatureDemo.feature",
                "classpath:features/ApiChaining.feature"

        );
    }
}
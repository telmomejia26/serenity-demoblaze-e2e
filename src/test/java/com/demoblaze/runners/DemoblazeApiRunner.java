package com.demoblaze.runners;

import com.intuit.karate.KarateOptions;
import com.intuit.karate.junit4.Karate;
import org.junit.runner.RunWith;

@RunWith(Karate.class)
@KarateOptions(features = {
        "classpath:api/signup.feature",
        "classpath:api/login.feature"
})
public class DemoblazeApiRunner {
}
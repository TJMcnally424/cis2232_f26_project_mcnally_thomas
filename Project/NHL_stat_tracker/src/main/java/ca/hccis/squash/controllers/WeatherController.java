package ca.hccis.squash.controllers;

import ca.hccis.squash.entity.Weather;
import ca.hccis.squash.util.CisUtilityNetwork;
import org.json.JSONArray;
import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;

import jakarta.servlet.http.HttpSession;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

/**
 * Controller to administer call to api for pirate translator
 *
 * @author BJM
 * @since 20241107
 */
@Controller
@RequestMapping("/weather")
public class WeatherController {

    private static final Logger logger = LoggerFactory.getLogger(WeatherController.class);

    /**
     * Send the user to the weather view
     *
     * @param model
     * @param session
     * @return To the appropriate view
     * @author TJM
     * @since 20261206
     */
    @RequestMapping("")
    public String home(Model model, HttpSession session) {

        //BJM 20241104 Connect to the network to get some json
        //String result = CisUtilityNetwork.connectToApi("https://api.funtranslations.com/translate/pirate.json?text=My%20friend");
        //System.out.println("BJM Network:"+result);

        model.addAttribute("weather", new Weather());

        return "weather/show";
    }

    /**
     * Process the translation
     *
     * @param weather Object containing inputs for the weather
     * @return view to show result
     * @author TJM
     * @since 2026-12-06
     */
    @RequestMapping("/submit")
    public String submitWeather(Model model, @ModelAttribute("weather") Weather weather) {

        float longitude = weather.getLongitude();
        float latitude = weather.getLatitude();

        String url = "https://api.open-meteo.com/v1/forecast?latitude=" + latitude
                + "&longitude=" + longitude
                + "&&hourly=temperature_2m&models=cmc_gem_seamless&current=temperature_2m,apparent_temperature,weather_code&timezone=auto&forecast_days=1";

        String result = CisUtilityNetwork.connectToApi(url);

        if (result != null && !result.isEmpty()) {
            JSONObject jsonResponse = new JSONObject(result);
            JSONObject current = jsonResponse.getJSONObject("current");

            // Get data from response
            double temperature = current.getDouble("temperature_2m");
            double apparentTemp = current.getDouble("apparent_temperature");
            int weatherCode = current.getInt("weather_code");
            String time = current.getString("time");

            // Return retrieved variables
            String weatherGot =  "Current temp is "+temperature + " °C    " +
                    "Feels like" + apparentTemp + " °C";
            weather.setWeather(weatherGot);
        }

        model.addAttribute("weather", weather);
        return "weather/show";
    }

}

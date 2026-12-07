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

    //Weather code values for open-meteo
    private static final String[] WEATHER_CODES = new String[100];
    static {
        WEATHER_CODES[0] = "Clear sky";
        WEATHER_CODES[1] = "Mainly clear";
        WEATHER_CODES[2] = "Partly cloudy";
        WEATHER_CODES[3] = "Overcast";
        WEATHER_CODES[45] = "Fog";
        WEATHER_CODES[48] = "Depositing rime fog";
        WEATHER_CODES[51] = "Light drizzle";
        WEATHER_CODES[53] = "Moderate drizzle";
        WEATHER_CODES[55] = "Dense drizzle";
        WEATHER_CODES[56] = "Light freezing drizzle";
        WEATHER_CODES[57] = "Dense freezing drizzle";
        WEATHER_CODES[61] = "Slight rain";
        WEATHER_CODES[63] = "Moderate rain";
        WEATHER_CODES[65] = "Heavy rain";
        WEATHER_CODES[66] = "Light freezing rain";
        WEATHER_CODES[67] = "Heavy freezing rain";
        WEATHER_CODES[71] = "Slight snowfall";
        WEATHER_CODES[73] = "Moderate snowfall";
        WEATHER_CODES[75] = "Heavy snowfall";
        WEATHER_CODES[77] = "Snow grains";
        WEATHER_CODES[80] = "Slight rain showers";
        WEATHER_CODES[81] = "Moderate rain showers";
        WEATHER_CODES[82] = "Violent rain showers";
        WEATHER_CODES[85] = "Slight snow showers";
        WEATHER_CODES[86] = "Heavy snow showers";
        WEATHER_CODES[95] = "Thunderstorm";
        WEATHER_CODES[96] = "Thunderstorm with slight hail";
        WEATHER_CODES[97] = "Heavy thunderstorm";
        WEATHER_CODES[99] = "Thunderstorm with heavy hail";
    }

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

            // Return retrieved variables
            String tempGot =  "Current temp is "+temperature + " °C    " +
                    "Feels like" + apparentTemp + " °C";
            String weatherGot = "The weather is currently: " + WEATHER_CODES[weatherCode];
            weather.setTemperature(tempGot);
            weather.setWeather(weatherGot);


        }

        model.addAttribute("weather", weather);
        return "weather/show";
    }

}

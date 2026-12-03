package com.example.androidassigments;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.AsyncTask;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserFactory;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;

public class WeatherForecast extends AppCompatActivity {

    private static final String ACTIVITY_NAME = "WeatherForecast";

    private static final String API_KEY = "968f795a9d984f5b91f822cb85d66b34";

    private ImageView weatherIcon;
    private TextView currentTemperature;
    private TextView minTemperature;
    private TextView maxTemperature;
    private ProgressBar weatherProgress;

    private String currentTemp;
    private String minTemp;
    private String maxTemp;
    private String iconName;

    private Bitmap weatherBitmap;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_weather_forecast);

        weatherIcon = findViewById(R.id.weather_image);
        currentTemperature = findViewById(R.id.current_temperature);
        minTemperature = findViewById(R.id.min_temperature);
        maxTemperature = findViewById(R.id.max_temperature);
        weatherProgress = findViewById(R.id.weather_progress);

        Log.i(ACTIVITY_NAME, "Weather Forecast Activity started");

        weatherProgress.setProgress(0);
        weatherProgress.setVisibility(View.VISIBLE);

        String selectedCity = getIntent().getStringExtra("city");

        if (selectedCity == null) {
            selectedCity = "Ottawa,ca";
        }

        new ForecastQuery().execute(selectedCity);
    }

    // The app keeps downloaded icons in its private storage so they can be reused.
    private boolean fileExistance(String fname) {

        File file = getBaseContext().getFileStreamPath(fname);

        boolean exists = file.exists();

        Log.i(ACTIVITY_NAME,
                "Checking file: " + fname + " | Exists: " + exists);

        return exists;
    }

    private class ForecastQuery
            extends AsyncTask<String, Integer, String> {

        @Override
        protected String doInBackground(String... cities) {

            HttpURLConnection connection = null;

            try {
                String city = URLEncoder.encode(cities[0], "UTF-8");

                String weatherURL =
                        "http://api.openweathermap.org/data/2.5/weather?q="
                                + city
                                + "&appid=" + API_KEY
                                + "&mode=xml&units=metric";

                URL url = new URL(weatherURL);

                connection =
                        (HttpURLConnection) url.openConnection();

                connection.setRequestMethod("GET");
                connection.connect();

                int responseCode = connection.getResponseCode();

                if (responseCode != 200) {
                    return "Weather request failed. HTTP " + responseCode;
                }

                InputStream inputStream = connection.getInputStream();

                XmlPullParserFactory factory =
                        XmlPullParserFactory.newInstance();

                XmlPullParser parser = factory.newPullParser();
                parser.setInput(inputStream, null);

                int eventType = parser.getEventType();

                // The weather response is XML, so each tag is checked as the parser moves through it.
                while (eventType != XmlPullParser.END_DOCUMENT) {

                    if (eventType == XmlPullParser.START_TAG) {

                        String tagName = parser.getName();

                        if (tagName.equals("temperature")) {

                            // OpenWeather provides all three temperatures as attributes of this tag.
                            currentTemp =
                                    parser.getAttributeValue(null, "value");
                            publishProgress(25);

                            minTemp =
                                    parser.getAttributeValue(null, "min");
                            publishProgress(50);

                            maxTemp =
                                    parser.getAttributeValue(null, "max");
                            publishProgress(75);

                        } else if (tagName.equals("weather")) {

                            // The icon code is used to build the image filename.
                            iconName =
                                    parser.getAttributeValue(null, "icon");
                        }
                    }

                    eventType = parser.next();
                }

                inputStream.close();
                connection.disconnect();
                connection = null;

                if (currentTemp == null || minTemp == null
                        || maxTemp == null || iconName == null) {

                    return "Weather information was missing from the response.";
                }

                String fileName = iconName + ".png";

                if (fileExistance(fileName)) {

                    Log.i(ACTIVITY_NAME,
                            "Loading icon from internal storage: " + fileName);

                    // Reading the saved file avoids downloading the same icon again.
                    FileInputStream fileInputStream =
                            openFileInput(fileName);

                    weatherBitmap =
                            BitmapFactory.decodeStream(fileInputStream);

                    fileInputStream.close();

                } else {

                    Log.i(ACTIVITY_NAME,
                            "Icon not found. Downloading: " + fileName);

                    String imageURL =
                            "http://openweathermap.org/img/w/" + fileName;

                    URL imageUrl = new URL(imageURL);

                    HttpURLConnection imageConnection =
                            (HttpURLConnection) imageUrl.openConnection();

                    imageConnection.connect();

                    InputStream imageStream =
                            imageConnection.getInputStream();

                    weatherBitmap =
                            BitmapFactory.decodeStream(imageStream);

                    imageStream.close();
                    imageConnection.disconnect();

                    if (weatherBitmap == null) {
                        return "Could not download weather icon.";
                    }

                    // MODE_PRIVATE keeps the cached image inside this app's storage.
                    FileOutputStream outputStream =
                            openFileOutput(fileName, MODE_PRIVATE);

                    weatherBitmap.compress(
                            Bitmap.CompressFormat.PNG,
                            80,
                            outputStream);

                    outputStream.flush();
                    outputStream.close();
                }

                if (weatherBitmap == null) {
                    return "Could not load weather icon.";
                }

                publishProgress(100);

                return "Success";

            } catch (Exception e) {

                Log.e(ACTIVITY_NAME,
                        "Error retrieving weather information", e);

                return "Error: " + e.getMessage();

            } finally {

                // Make sure the connection is closed even if the request fails.
                if (connection != null) {
                    connection.disconnect();
                }
            }
        }

        @Override
        protected void onProgressUpdate(Integer... values) {

            weatherProgress.setVisibility(View.VISIBLE);
            weatherProgress.setProgress(values[0]);

            Log.i(ACTIVITY_NAME,
                    "Download progress: " + values[0] + "%");
        }

        @Override
        protected void onPostExecute(String result) {

            weatherProgress.setVisibility(View.INVISIBLE);

            if (!result.equals("Success")) {

                Log.e(ACTIVITY_NAME, result);

                Toast.makeText(
                        WeatherForecast.this,
                        result,
                        Toast.LENGTH_LONG
                ).show();

                return;
            }

            currentTemperature.setText(
                    "Current temperature: " + currentTemp + "°C");

            minTemperature.setText(
                    "Minimum temperature: " + minTemp + "°C");

            maxTemperature.setText(
                    "Maximum temperature: " + maxTemp + "°C");

            weatherIcon.setImageBitmap(weatherBitmap);

            Log.i(ACTIVITY_NAME,
                    "Weather information displayed successfully");
        }
    }
}

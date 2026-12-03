package com.example.androidassigments;

import android.os.Bundle;
import android.content.Intent;
import android.app.Activity;
import android.util.Log;
import android.widget.Button;
import android.widget.Toast;
import android.widget.Spinner;
import android.widget.ArrayAdapter;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private static final String ACTIVITY_NAME = "MainActivity";

    private Spinner cityMenu;
    private final String[] canadianCities = {
                "Abbotsford",
                "Airdrie",
                "Armstrong",
                "Barrie",
                "Bathurst",
                "Beaumont",
                "Belleville",
                "Brampton",
                "Brandon",
                "Brant",
                "Brantford",
                "Brockville",
                "Brooks",
                "Burlington",
                "Burnaby",
                "Calgary",
                "Cambridge",
                "Campbell River",
                "Campbellton",
                "Camrose",
                "Castlegar",
                "Charlottetown",
                "Chestermere",
                "Chilliwack",
                "Clarence-Rockland",
                "Cold Lake",
                "Colwood",
                "Coquitlam",
                "Corner Brook",
                "Cornwall",
                "Courtenay",
                "Cranbrook",
                "Dauphin",
                "Dawson Creek",
                "Delta",
                "Dieppe",
                "Dryden",
                "Duncan",
                "Edmonton",
                "Edmundston",
                "Elliot Lake",
                "Enderby",
                "Estevan",
                "Fernie",
                "Flin Flon",
                "Fort Saskatchewan",
                "Fort St. John",
                "Fredericton",
                "Grand Forks",
                "Grande Prairie",
                "Greater Sudbury / Grand Sudbury",
                "Greenwood",
                "Guelph",
                "Haldimand County",
                "Hamilton",
                "Humboldt",
                "Iqaluit",
                "Kamloops",
                "Kawartha Lakes",
                "Kelowna",
                "Kenora",
                "Kimberley",
                "Kingston",
                "Kitchener",
                "Lacombe",
                "Langford",
                "Langley",
                "Leduc",
                "Lethbridge",
                "Lloydminster",
                "London",
                "Maple Ridge",
                "Markham",
                "Martensville",
                "Meadow Lake",
                "Medicine Hat",
                "Melfort",
                "Melville",
                "Merritt",
                "Miramichi",
                "Mississauga",
                "Moncton",
                "Moose Jaw",
                "Morden",
                "Mount Pearl",
                "Nanaimo",
                "Nelson",
                "New Westminster",
                "Niagara Falls",
                "Norfolk County",
                "North Battleford",
                "North Bay",
                "North Vancouver",
                "Orillia",
                "Oshawa",
                "Ottawa",
                "Owen Sound",
                "Parksville",
                "Pembroke",
                "Penticton",
                "Peterborough",
                "Pickering",
                "Pitt Meadows",
                "Port Alberni",
                "Port Colborne",
                "Port Coquitlam",
                "Port Moody",
                "Portage la Prairie",
                "Powell River",
                "Prince Albert",
                "Prince Edward County",
                "Prince George",
                "Prince Rupert",
                "Quesnel",
                "Quinte West",
                "Red Deer",
                "Regina",
                "Revelstoke",
                "Richmond",
                "Richmond Hill",
                "Rossland",
                "Saint John",
                "Salmon Arm",
                "Sarnia",
                "Saskatoon",
                "Sault Ste. Marie",
                "Selkirk",
                "Spruce Grove",
                "St. Albert",
                "St. Catharines",
                "St. John's",
                "St. Thomas",
                "Steinbach",
                "Stratford",
                "Summerside",
                "Surrey",
                "Swift Current",
                "Temiskaming Shores",
                "Terrace",
                "Thompson",
                "Thorold",
                "Thunder Bay",
                "Timmins",
                "Toronto",
                "Trail",
                "Vancouver",
                "Vaughan",
                "Vernon",
                "Victoria",
                "Warman",
                "Waterloo",
                "Welland",
                "West Kelowna",
                "Wetaskiwin",
                "Weyburn",
                "White Rock",
                "Whitehorse",
                "Williams Lake",
                "Windsor",
                "Winkler",
                "Winnipeg",
                "Woodstock",
                "Yellowknife",
                "Yorkton"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Log.i(ACTIVITY_NAME, "onCreate() called");

        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(
                findViewById(R.id.main), (v, insets) -> {

                    Insets systemBars = insets.getInsets(
                            WindowInsetsCompat.Type.systemBars());

                    v.setPadding(
                            systemBars.left,
                            systemBars.top,
                            systemBars.right,
                            systemBars.bottom);

                    return insets;
                });

        // Populate the Canadian city dropdown.
        cityMenu = findViewById(R.id.city_spinner);

        ArrayAdapter<String> cityAdapter =
                new ArrayAdapter<>(
                        this,
                        android.R.layout.simple_spinner_item,
                        canadianCities);

        cityAdapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item);

        cityMenu.setAdapter(cityAdapter);

        // Assignment 2-2: Launch ListItemsActivity
        Button nextButton = findViewById(R.id.im_a_button);

        nextButton.setOnClickListener(v -> {
            Intent intent = new Intent(
                    MainActivity.this,
                    ListItemsActivity.class);

            startActivityForResult(intent, 10);
        });

        Button startChatButton =
                findViewById(R.id.start_chat_button);
        startChatButton.setOnClickListener(v -> {
            Log.i(ACTIVITY_NAME, "User clicked Start Chat");
            Intent intent = new Intent(
                    MainActivity.this, ChatWindow.class);
            Log.i(ACTIVITY_NAME, "ChatWindow launched");
            startActivity(intent);
        });

        Button testToolbarButton =
                findViewById(R.id.test_toolbar_button);

        testToolbarButton.setOnClickListener(v -> {
            Intent intent = new Intent(
                    MainActivity.this, TestToolbar.class);

            startActivity(intent);
        });

        Button weatherButton =
                findViewById(R.id.weather_forecast_button);

        weatherButton.setOnClickListener(v -> {
            Log.i(ACTIVITY_NAME, "User clicked Weather Forecast");

            String selectedCity =
                    cityMenu.getSelectedItem().toString();

            Intent intent = new Intent(
                    MainActivity.this,
                    WeatherForecast.class);

            intent.putExtra("city", selectedCity + ",ca");

            startActivity(intent);
        });
    }

    @Override
    protected void onActivityResult(int requestCode,
                                    int resultCode,
                                    Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 10) {
            Log.i(ACTIVITY_NAME,
                    "Returned to MainActivity.onActivityResult");
            if (resultCode == Activity.RESULT_OK && data != null) {
                String messagePassed =
                        data.getStringExtra("Response");
                Toast.makeText(
                        this,
                        "ListItemsActivity passed: " + messagePassed,
                        Toast.LENGTH_LONG
                ).show();
            }
        }
    }

    @Override
    protected void onStart() {
        super.onStart();
        Log.i(ACTIVITY_NAME, "onStart() called");
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.i(ACTIVITY_NAME, "onResume() called");
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.i(ACTIVITY_NAME, "onPause() called");
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.i(ACTIVITY_NAME, "onStop() called");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.i(ACTIVITY_NAME, "onDestroy() called");
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        Log.i(ACTIVITY_NAME, "onSaveInstanceState() called");
    }

    @Override
    protected void onRestoreInstanceState(Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        Log.i(ACTIVITY_NAME, "onRestoreInstanceState() called");
    }
}

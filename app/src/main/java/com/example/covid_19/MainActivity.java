package com.example.covid_19;
//package com.gfg.covid_java;

//package com.example.covid19tracker;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;
import org.json.JSONException;
import com.google.firebase.auth.FirebaseAuth;

import org.json.JSONObject;

public class MainActivity extends AppCompatActivity {
    private TextView tvCases, tvRecovered, tvCritical, tvActive,
            tvTodayCases, tvTotalDeaths, tvTodayDeaths, tvAffectedCountries;
    private RequestQueue queue;

    @Override
    protected void onStart() {
        super.onStart();
        if (FirebaseAuth.getInstance().getCurrentUser() == null) {
            startActivity(new Intent(this, LoginActivity.class));
            finish();
        }
    }
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvCases = findViewById(R.id.tvCases);
        tvRecovered = findViewById(R.id.tvRecovered);
        tvCritical = findViewById(R.id.tvCritical);
        tvActive = findViewById(R.id.tvActive);
        tvTodayCases = findViewById(R.id.tvTodayCases);
        tvTotalDeaths = findViewById(R.id.tvTotalDeaths);
        tvTodayDeaths = findViewById(R.id.tvTodayDeaths);
        tvAffectedCountries = findViewById(R.id.tvAffectedCountries);

        queue = Volley.newRequestQueue(this);

        String url = "https://disease.sh/v3/covid-19/all";

        JsonObjectRequest request = new JsonObjectRequest(Request.Method.GET, url, null,
                response -> {
                    try {
                        tvCases.setText(String.format("%,d", response.getInt("cases")));
                        tvRecovered.setText(String.format("%,d", response.getInt("recovered")));
                        tvCritical.setText(String.format("%,d", response.getInt("critical")));
                        tvActive.setText(String.format("%,d", response.getInt("active")));
                        tvTodayCases.setText(String.format("%,d", response.getInt("todayCases")));
                        tvTotalDeaths.setText(String.format("%,d", response.getInt("deaths")));
                        tvTodayDeaths.setText(String.format("%,d", response.getInt("todayDeaths")));
                        tvAffectedCountries.setText(String.format("%,d", response.getInt("affectedCountries")));
                    } catch (JSONException e) {
                        Toast.makeText(this, "Error parsing data", Toast.LENGTH_SHORT).show();
                    }
                },
                error -> {
                    Log.e("COVID_APP", "Error fetching data", error);
                    Toast.makeText(this, "Failed to fetch data", Toast.LENGTH_SHORT).show();
                });

        queue.add(request);
    }
}

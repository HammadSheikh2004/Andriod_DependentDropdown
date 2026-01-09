package com.example.dependentdropdown;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    Spinner stateSpinner, citySpinner;
    ArrayList<String> stateList = new ArrayList<String>();
    ArrayList<String> sindhList, punjabList, balochistanList, kpkList;
    ArrayAdapter<String> stateAdapter, cityAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        stateSpinner = findViewById(R.id.State);
        citySpinner = findViewById(R.id.City);

        stateList.add("Sindh");
        stateList.add("Punjab");
        stateList.add("Balochistan");
        stateList.add("KPK");

        stateAdapter = new ArrayAdapter<>(MainActivity.this, android.R.layout.simple_list_item_1, stateList);
        stateSpinner.setAdapter(stateAdapter);

        stateSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                // Initialize city lists
                sindhList = new ArrayList<String>() {{
                    add("Karachi");
                    add("Larkana");
                    add("Hyderabad");
                }};

                punjabList = new ArrayList<String>() {{
                    add("Lahore");
                    add("Faisalabad");
                    add("Multan");
                }};

                balochistanList = new ArrayList<String>() {{
                    add("Quetta");
                    add("Turbat");
                    add("Chaman");
                }};

                kpkList = new ArrayList<String>() {{
                    add("Peshawar");
                    add("Abbottabad");
                    add("Swabi");
                }};

                // Set the city adapter based on the selected state
                if (position == 0) {
                    cityAdapter = new ArrayAdapter<>(getApplicationContext(), android.R.layout.simple_list_item_1, sindhList);
                } else if (position == 1) {
                    cityAdapter = new ArrayAdapter<>(getApplicationContext(), android.R.layout.simple_list_item_1, punjabList);
                } else if (position == 2) {
                    cityAdapter = new ArrayAdapter<>(getApplicationContext(), android.R.layout.simple_list_item_1, balochistanList);
                } else if (position == 3) {
                    cityAdapter = new ArrayAdapter<>(getApplicationContext(), android.R.layout.simple_list_item_1, kpkList);
                }

                // Set the city adapter to the city spinner
                citySpinner.setAdapter(cityAdapter);


            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });

        // Show AlertDialog here
        AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
        builder.setTitle("Show Drop Down Data.");
        builder.setMessage("Your State is " + stateSpinner.getSelectedItem().toString());
        builder.setIcon(R.drawable.city_icon);

        AlertDialog dialog = builder.create();
        dialog.show();
    }
}

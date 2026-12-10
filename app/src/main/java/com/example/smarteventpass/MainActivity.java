package com.example.smarteventpass;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private EditText etEventName;
    private EditText etLocation;
    private EditText etGuestsCount;
    private EditText etOrganizerPhone;
    private RadioGroup rgCategory;
    private RadioButton rbSport;
    private RadioButton rbGaming;
    private RadioButton rbParty;
    private CheckBox cbRefreshments;
    private Button btnCreateTicket;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        
        etEventName = findViewById(R.id.etEventName);
        etLocation = findViewById(R.id.etLocation);
        etGuestsCount = findViewById(R.id.etGuestsCount);
        etOrganizerPhone = findViewById(R.id.etOrganizerPhone);
        rgCategory = findViewById(R.id.rgCategory);
        rbSport = findViewById(R.id.rbSport);
        rbGaming = findViewById(R.id.rbGaming);
        rbParty = findViewById(R.id.rbParty);
        cbRefreshments = findViewById(R.id.cbRefreshments);
        btnCreateTicket = findViewById(R.id.btnCreateTicket);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    public void onButtonClick(View view) {
        String eventName = etEventName.getText().toString();
        String location = etLocation.getText().toString();
        String organizerPhone = etOrganizerPhone.getText().toString();

        if (eventName.isEmpty()) {
            Toast.makeText(MainActivity.this, "אנא בחר שם לאירוע!", Toast.LENGTH_SHORT).show();
            return;
        } 
        if (location.isEmpty()) {
            Toast.makeText(MainActivity.this, "אנא הזן מקום!", Toast.LENGTH_SHORT).show();
            return;
        } 
        if (organizerPhone.isEmpty()|| organizerPhone.length()!=10) {
            Toast.makeText(MainActivity.this, "אנא הזן מספר טלפון!", Toast.LENGTH_SHORT).show();
            return;
        } 
        if (etGuestsCount.getText().toString().isEmpty()) {
            Toast.makeText(MainActivity.this, "אנא הזן מספר אורחים", Toast.LENGTH_SHORT).show();
            return;
        }

        int guestsCount = Integer.parseInt(etGuestsCount.getText().toString());

        int selectedId = rgCategory.getCheckedRadioButtonId();
        if (selectedId == -1) {
            Toast.makeText(MainActivity.this, "אנא בחר סוג אירוע!", Toast.LENGTH_SHORT).show();
            return;
        }
        
        RadioButton selectedRadio = findViewById(selectedId);
        String category = selectedRadio.getText().toString();

        boolean hasRefreshments = cbRefreshments.isChecked();

        Toast.makeText(MainActivity.this, "הכרטיס נוצר בהצלחה!", Toast.LENGTH_SHORT).show();

        Intent intent = new Intent(this, TicketActivity.class);
        intent.putExtra("EVENT_NAME", eventName);
        intent.putExtra("LOCATION", location);
        intent.putExtra("PHONE", organizerPhone);
        intent.putExtra("GUESTS", guestsCount);
        intent.putExtra("CATEGORY_KEY", category);
        intent.putExtra("REFRESHMENTS", hasRefreshments);
        startActivity(intent);
    }
}

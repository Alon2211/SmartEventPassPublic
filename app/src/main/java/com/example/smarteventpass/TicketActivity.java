package com.example.smarteventpass;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class TicketActivity extends AppCompatActivity {
    private ImageView bgGaming, bgSport, bgParty;
    private TextView tvTicketSummary;
    private String phone;
    private String location;
    private String eventName;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_ticket);

        bgGaming = findViewById(R.id.bgGaming);
        bgSport = findViewById(R.id.bgSport);
        bgParty = findViewById(R.id.bgParty);
        tvTicketSummary = findViewById(R.id.tvTicketSummary);

        String category = getIntent().getStringExtra("CATEGORY_KEY");
        eventName = getIntent().getStringExtra("EVENT_NAME");
        location = getIntent().getStringExtra("LOCATION");
        phone = getIntent().getStringExtra("PHONE");
        int guests = getIntent().getIntExtra("GUESTS", 0);
        boolean refreshments = getIntent().getBooleanExtra("REFRESHMENTS", false);

        if (category.equals("גיימינג")) {
            bgGaming.setVisibility(View.VISIBLE);
        } else if (category.equals("ספורט")) {
            bgSport.setVisibility(View.VISIBLE);
        } else if (category.equals("מסיבה")) {
            bgParty.setVisibility(View.VISIBLE);
        }

        String summary = "שם האירוע: " + eventName + "\n" + "מיקום: " + location + "\n" + "טלפון: " + phone + "\n" + "כמות אורחים: " + guests + "\n" + "סוג אירוע: " + category;

        if (refreshments) {
            summary += "\nכיבוד קל: כלול";
        }
        tvTicketSummary.setText(summary);
    }

    public void onMapClick(View view) {
        Uri gmmIntentUri = Uri.parse("geo:0,0?q=" + Uri.encode(location));
        Intent mapIntent = new Intent(Intent.ACTION_VIEW, gmmIntentUri);
        startActivity(mapIntent);
    }

    public void onCallOrganizerClick(View view) {
        Uri phoneNumber = Uri.parse("tel:" + phone);
        Intent dialIntent = new Intent(Intent.ACTION_DIAL, phoneNumber);
        startActivity(dialIntent);
    }

    public void onSendSmsClick(View view) {
        Uri smsUri = Uri.parse("smsto:" + phone);
        Intent smsIntent = new Intent(Intent.ACTION_SENDTO, smsUri);
        smsIntent.putExtra("sms_body", "היי! מגיע לאירוע " + eventName);
        startActivity(smsIntent);
    }

    public void onShareInviteClick(View view) {
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, "הזמנה לאירוע: " + eventName + " ב" + location);
        startActivity(Intent.createChooser(shareIntent, "שתף הזמנה באמצעות"));
    }

    public void onBackClick(View view) {
        finish();
    }
}

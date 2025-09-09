package com.example.tchan.fivescreenapp;

import android.content.Intent;
import android.net.wifi.WifiManager;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

public class Five extends AppCompatActivity {
    Button b11,b12,b13;
    WifiManager w1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_five);
        b11=(Button)findViewById(R.id.button11);
        b12=(Button)findViewById(R.id.button12);
        b13=(Button)findViewById(R.id.button13);
        w1=(WifiManager)getSystemService(WIFI_SERVICE);
        b11.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                w1.setWifiEnabled(true);
            }
        });
        b12.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                w1.setWifiEnabled(false);
            }
        });
        b13.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i4=new Intent(Five.this,MainActivity.class);
                startActivity(i4);
                finish();
            }
        });
    }
}

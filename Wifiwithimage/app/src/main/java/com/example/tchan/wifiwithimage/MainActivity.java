package com.example.tchan.wifiwithimage;

import android.media.Image;
import android.net.wifi.WifiManager;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;

public class MainActivity extends AppCompatActivity {
    ImageButton ib;
    WifiManager w1;
    private boolean wifi=false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        ib=(ImageButton)findViewById(R.id.imageButton);
        w1=(WifiManager)getSystemService(WIFI_SERVICE);
        ib.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (wifi== false){
                    w1.setWifiEnabled(true);
                    wifi=true;
                    ib.setImageResource(R.drawable.z);
                }
                else {
                    w1.setWifiEnabled(false);
                    wifi=false;
                    ib.setImageResource(R.drawable.p);
                }

            }
        });
    }
}

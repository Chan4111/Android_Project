package com.example.tchan.wifiwithsound;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraManager;
import android.media.MediaPlayer;
import android.net.wifi.WifiManager;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;

public class MainActivity extends AppCompatActivity {
    ImageButton ib;
    CameraManager cm;
    WifiManager w1;
    MediaPlayer m1;
    private boolean function=false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        ib=(ImageButton)findViewById(R.id.imageButton);
        w1=(WifiManager)getSystemService(WIFI_SERVICE);
        cm=(CameraManager)getSystemService(CAMERA_SERVICE);
        m1=(MediaPlayer.create(this,R.raw.y));
        ib.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(function==false){
                    try{
                        String id =cm.getCameraIdList()[0];
                        cm.setTorchMode(id,true);
                        w1.setWifiEnabled(true);
                        m1.start();
                        function=true;
                        ib.setImageResource(R.drawable.p);
                    }
                    catch (CameraAccessException e){

                    }
                }
                else{
                    try {
                        String id=cm.getCameraIdList()[0];
                        cm.setTorchMode(id,false);
                        w1.setWifiEnabled(false);
                        m1.pause();
                        function=false;
                        ib.setImageResource(R.drawable.z);
                    }
                    catch (CameraAccessException e){

                    }
                }
            }
        });
    }
}

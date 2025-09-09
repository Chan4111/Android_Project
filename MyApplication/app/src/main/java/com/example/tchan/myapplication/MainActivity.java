package com.example.tchan.myapplication;

import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import static android.view.View.*;

public class MainActivity extends AppCompatActivity {
    Button b1;
    Button b2;
    Button b3;
    Button b4;
    Button b5;
    Button b6;
    Button b7;
    Button b8;
    Button b9;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        b1=(Button)findViewById(R.id.button1);
        b1.setOnClickListener(new OnClickListener() {
            @Override
            public void onClick(View view) {
                Toast.makeText(MainActivity.this, "Name:Chandan Kumar Thakur", Toast.LENGTH_SHORT).show();
            }
        });
        b2=(Button) findViewById(R.id.button2);
        b2.setOnClickListener(new OnClickListener() {
        @Override
            public void onClick(View view) {
                Toast.makeText(MainActivity.this, "Roll Number : 22036301000XX", Toast.LENGTH_SHORT).show();
            }
        });
        b3=(Button)findViewById(R.id.button3);
        b3.setOnClickListener(new OnClickListener() {
            @Override
            public void onClick(View view) {
                Toast.makeText(MainActivity.this, "Branch:B.tech", Toast.LENGTH_SHORT).show();
            }
        });
        b4=(Button)findViewById(R.id.button4);
        b4.setOnClickListener(new OnClickListener() {
            @Override
            public void onClick(View view) {
                Toast.makeText(MainActivity.this, "Department: CSE", Toast.LENGTH_SHORT).show();
            }
        });
        b5=(Button)findViewById(R.id.button5);
        b5.setOnClickListener(new OnClickListener() {
            @Override
            public void onClick(View view) {
                Toast.makeText(MainActivity.this, "Ambalika Institute of Mang. $ Technology", Toast.LENGTH_SHORT).show();
            }
        });
        b6=(Button)findViewById(R.id.button6);
        b6.setOnClickListener(new OnClickListener() {
            @Override
            public void onClick(View view) {
                Toast.makeText(MainActivity.this, "Location:Mohanlalganj", Toast.LENGTH_SHORT).show();
            }
        });
        b7=(Button)findViewById(R.id.button7);
        b7.setOnClickListener(new OnClickListener() {
            @Override
            public void onClick(View view) {
                Toast.makeText(MainActivity.this, "Semester:7th", Toast.LENGTH_SHORT).show();
            }
        });
        b8=(Button)findViewById(R.id.button8);
        b8.setOnClickListener(new OnClickListener() {
            @Override
            public void onClick(View view) {
                Toast.makeText(MainActivity.this, "Year:4th", Toast.LENGTH_SHORT).show();
            }
        });
        b9=(Button)findViewById(R.id.button9);
        b9.setOnClickListener(new OnClickListener() {
            @Override
            public void onClick(View view) {
                Toast.makeText(MainActivity.this, "View All:" +
                        "Name:chandan kumar Thakur" +
                        "Roll Number:22036301000XX" +
                        "Branch:B.Tech" +
                        "Department:CSE" +
                        "College:Ambalika Institute of management and Technology" +
                        "Location:Mohanlalganj" +
                        "Semester:7th" +
                        "Year:4th", Toast.LENGTH_SHORT).show();
            }
        });

    }
}

package com.example.tchan.calculatorusedonlyfloat;

import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {
    EditText e1,e2;
    Button b1,b2,b3,b4,b5;
    TextView t1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        e1=(EditText)findViewById(R.id.editText);
        e2=(EditText)findViewById(R.id.editText2);
        t1=(TextView)findViewById(R.id.textView);
        b1=(Button)findViewById(R.id.button);
        b2=(Button)findViewById(R.id.button2);
        b3=(Button)findViewById(R.id.button3);
        b4=(Button)findViewById(R.id.button4);
        b5=(Button)findViewById(R.id.button5);
        b1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String s1=e1.getText().toString();
                String s2=e2.getText().toString();
                if(s1.isEmpty() ||s2.isEmpty() ){
                    Toast.makeText(MainActivity.this, "Kuchh nhi hoga", Toast.LENGTH_SHORT).show();
                }
               else{
                    Float i1=Float.parseFloat(s1);
                    Float i2=Float.parseFloat(s2);
                    Float i3=i1+i2;
                    String s3=Float.toString(i3);
                    t1.setText(s3);
                    Toast.makeText(MainActivity.this, "The Result is"+s3, Toast.LENGTH_SHORT).show();
                }
            }
        });
        b2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String s1=e1.getText().toString();
                String s2=e2.getText().toString();
                if(s1.isEmpty() ||s2.isEmpty() ){
                    Toast.makeText(MainActivity.this, "Kuchh nhi hoga", Toast.LENGTH_SHORT).show();
                }
                else{
                    Float i1=Float.parseFloat(s1);
                    Float i2=Float.parseFloat(s2);
                    Float i3=i1-i2;
                    String s3=Float.toString(i3);
                    t1.setText(s3);
                    Toast.makeText(MainActivity.this, "The Result is"+s3, Toast.LENGTH_SHORT).show();
                }
            }
        });
        b3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String s1=e1.getText().toString();
                String s2=e2.getText().toString();
                if(s1.isEmpty() ||s2.isEmpty() ){
                    Toast.makeText(MainActivity.this, "Kuchh nhi hoga", Toast.LENGTH_SHORT).show();
                }
                else{
                    Float i1=Float.parseFloat(s1);
                    Float i2=Float.parseFloat(s2);
                    Float i3=i1*i2;
                    String s3=Float.toString(i3);
                    t1.setText(s3);
                    Toast.makeText(MainActivity.this, "The Result is"+s3, Toast.LENGTH_SHORT).show();
                }
            }
        });
        b4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String s1=e1.getText().toString();
                String s2=e2.getText().toString();
                if(s1.isEmpty() ||s2.isEmpty() ){
                    Toast.makeText(MainActivity.this, "Kuchh nhi hoga", Toast.LENGTH_SHORT).show();
                }
                else{
                    Float i1=Float.parseFloat(s1);
                    Float i2=Float.parseFloat(s2);
                    Float i3=i1/i2;
                    String s3=Float.toString(i3);
                    t1.setText(s3);
                    Toast.makeText(MainActivity.this, "The Result is"+s3, Toast.LENGTH_SHORT).show();
                }
            }
        });
        b5.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String s1=e1.getText().toString();
                String s2=e2.getText().toString();
                if(s1.isEmpty() ||s2.isEmpty() ){
                    Toast.makeText(MainActivity.this, "Kuchh nhi hoga", Toast.LENGTH_SHORT).show();
                }
                else{
                    Float i1=Float.parseFloat(s1);
                    Float i2=Float.parseFloat(s2);
                    Float i3=i1%i2;
                    String s3=Float.toString(i3);
                    t1.setText(s3);
                    Toast.makeText(MainActivity.this, "The Result is"+s3, Toast.LENGTH_SHORT).show();
                }
            }
        });

    }
}

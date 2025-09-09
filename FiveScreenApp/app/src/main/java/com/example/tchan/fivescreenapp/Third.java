package com.example.tchan.fivescreenapp;

import android.content.Intent;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class Third extends AppCompatActivity {
    EditText e3,e4;
    Button b3,b4,b5,b6,b7;
    TextView t1;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_third);
        e3=(EditText)findViewById(R.id.editText2);
        e4=(EditText)findViewById(R.id.editText3);
        b3=(Button)findViewById(R.id.button3);
        b4=(Button)findViewById(R.id.button4);
        b5=(Button)findViewById(R.id.button5);
        b6=(Button)findViewById(R.id.button6);
        b7=(Button)findViewById(R.id.button7);
        t1=(TextView)findViewById(R.id.textView);
        b3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String s2=e3.getText().toString();
                String s3=e4.getText().toString();
                Integer i2=Integer.parseInt(s2);
                Integer i3=Integer.parseInt(s3);
                Integer i4=i2+i3;
                String s4=Integer.toString(i4);
                t1.setText(s4);
                Toast.makeText(Third.this, "Sum:"+s4, Toast.LENGTH_SHORT).show();

            }
        });
        b4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String s2=e3.getText().toString();
                String s3=e4.getText().toString();
                Integer i2=Integer.parseInt(s2);
                Integer i3=Integer.parseInt(s3);
                Integer i4=i2-i3;
                String s4=Integer.toString(i4);
                t1.setText(s4);
                Toast.makeText(Third.this, "Sub:"+s4, Toast.LENGTH_SHORT).show();

            }
        });
        b5.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String s2=e3.getText().toString();
                String s3=e4.getText().toString();
                Integer i2=Integer.parseInt(s2);
                Integer i3=Integer.parseInt(s3);
                Integer i4=i2*i3;
                String s4=Integer.toString(i4);
                t1.setText(s4);
                Toast.makeText(Third.this, "Mul:"+s4, Toast.LENGTH_SHORT).show();

            }
        });
        b6.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String s2=e3.getText().toString();
                String s3=e4.getText().toString();
                Integer i2=Integer.parseInt(s2);
                Integer i3=Integer.parseInt(s3);
                Integer i4=i2/i3;
                String s4=Integer.toString(i4);
                t1.setText(s4);
                Toast.makeText(Third.this, "Div:"+s4, Toast.LENGTH_SHORT).show();

            }
        });
        b7.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i1=new Intent(Third.this,Fourth.class);
                startActivity(i1);
                finish();
            }
        });
    }
}

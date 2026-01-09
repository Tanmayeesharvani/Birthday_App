package com.example.agecalculater;

import androidx.appcompat.app.AppCompatActivity;

import android.app.DatePickerDialog;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Map;

public class reminder extends AppCompatActivity {

    private TextView bd_txt;
    private EditText n_txt;
    private Button findbd_bt,setbd_bt,vr_bt;
    String b_txt,birthday;

    DatePickerDialog.OnDateSetListener dateSetListener;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reminder);

        n_txt=findViewById(R.id.name);
        bd_txt=findViewById(R.id.bday);
        bd_txt.setText("");

        findbd_bt=findViewById(R.id.bday_bt);
        setbd_bt=findViewById(R.id.set_bt);
        vr_bt=findViewById(R.id.v_bt);

        Calendar calendar=Calendar.getInstance();

        final int year=calendar.get(Calendar.YEAR);
        final int month=calendar.get(Calendar.MONTH);
        final int day=calendar.get(Calendar.DAY_OF_MONTH);

        SimpleDateFormat simpleDateFormat=new SimpleDateFormat("dd/MM/yyyy");
        b_txt=simpleDateFormat.format(Calendar.getInstance().getTime());
       // bd_txt.setText(b_txt);

        findbd_bt.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                DatePickerDialog datePickerDialog=new DatePickerDialog(view.getContext(),dateSetListener,year,month,day);
                datePickerDialog.getDatePicker().setMaxDate(new Date().getTime());
                datePickerDialog.show();
            }
        });

        dateSetListener=new DatePickerDialog.OnDateSetListener() {
            @Override
            public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {
                month=month+1;
                birthday=dayOfMonth+"/"+month+"/"+year;
                bd_txt.setText("Birthday:"+birthday);

            }
        };

        setbd_bt.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(birthday==null){
                    Toast.makeText(getApplicationContext(),"Please enter your Date of Birth!!!",Toast.LENGTH_SHORT).show();
                }else {
                    SharedPreferences sp=getSharedPreferences("bday", Context.MODE_PRIVATE);
                    SharedPreferences.Editor ed=sp.edit();
                    ed.putString(n_txt.getText().toString(),bd_txt.getText().toString());
                    ed.commit();
                    Toast.makeText(getApplicationContext(), "Birthday reminder is set!!!", Toast.LENGTH_SHORT).show();
                }
            }
        });

        vr_bt.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                SharedPreferences sp = getSharedPreferences("bday", Context.MODE_PRIVATE);

                Map<String, ?> keys = sp.getAll();
                String str="";
                for (Map.Entry<String, ?> entry : keys.entrySet()) {
                    str+=entry.getKey() + ": " + entry.getValue()+"\n";
                   // Toast.makeText(getApplicationContext(), entry.getKey() + ": " + entry.getValue().toString(), Toast.LENGTH_LONG).show();
                }
              //  Toast.makeText(getApplicationContext(), str, Toast.LENGTH_LONG).show();
            }

        });
    }
}
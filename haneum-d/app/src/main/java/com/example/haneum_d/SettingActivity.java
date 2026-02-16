package com.example.haneum_d;


import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.graphics.Color;
import android.os.Bundle;
import android.util.Log;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;

import java.io.File;
import java.util.ArrayList;


public class SettingActivity extends AppCompatActivity implements View.OnClickListener, View.OnTouchListener {

    String language;
    int locale_number;
    Button menu;// 현재 설정되어 있는 언어

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_setting);

        Resources resource = getResources();

        int status_bar_id = 0;
        int navigation_bar_id = 0;

        status_bar_id = resource.getIdentifier("status_bar_height", "dimen", "android");
        navigation_bar_id = resource.getIdentifier("navigation_bar_height", "dimen", "android");


        ConstraintLayout inner = findViewById(R.id.inner);
        inner.setPadding(0,
                resource.getDimensionPixelSize(status_bar_id),
                0,
                resource.getDimensionPixelSize(navigation_bar_id));


        /* 언어 설정*/
        LanguageSet languageSet = new LanguageSet();
        language = languageSet.getLanguage(this);

        if (language.equals("ko")){
            locale_number = 0;
        }else if(language.equals("en")){
            locale_number = 1;
        }else{
            locale_number = 0;
        }
        menu = findViewById(R.id.menu);
        menu.setOnClickListener(this);
        menu.setOnTouchListener(this);
        menu.setText(languageSet.getStringLocal(this, R.string.back, language));

        /* Spinner */
        Spinner spinner = (Spinner) findViewById(R.id.selec_language);


        ArrayList<String> locales = new ArrayList<>();
        locales.add("Korean, 한국어");
        locales.add("English, 영어");

        ArrayAdapter adapter = new ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, locales);
        spinner.setAdapter(adapter);

        SharedPreferences sharedPreferences = getSharedPreferences("settings", MODE_PRIVATE);

        if(sharedPreferences.contains("language")){
            spinner.setSelection(locale_number);
        }else{
            spinner.setSelection(0); // 선택된 item을 보여줌
        }


        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                if (i != locale_number) { // 선택한 아이템이 내부 저장소에 저장된 언어 설정 값과 다를 때

                    SharedPreferences.Editor editor = sharedPreferences.edit();
                    if(i == 0){
                        editor.putString("language", "ko");
                    }else if(i == 1){
                        editor.putString("language", "en");
                    }

                    editor.commit();

                    Intent intent = getBaseContext().getPackageManager()
                            .getLaunchIntentForPackage(getBaseContext().getPackageName());
                    intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK);
                    intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                    finish();
                    startActivity(intent);
                }
            }
            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {
                spinner.setSelection(locale_number);
            }
        });


    }

    @Override
    public void onClick(View v){
        if (v == menu){
            Intent intent = new Intent(getApplicationContext(), MainActivity.class);
            startActivity(intent);
        }
    }

    @Override
    public boolean onTouch(View v, MotionEvent event){
        TextView temp_text = null;

        if(v == menu){
            temp_text = menu;
        }

        if (event.getAction() == MotionEvent.ACTION_DOWN) {
            temp_text.setTextColor(Color.rgb(255, 255, 255));
        } else if (event.getAction() == MotionEvent.ACTION_UP) {
            temp_text.setTextColor(Color.rgb(0, 0, 0));
        } else if (event.getAction() == MotionEvent.ACTION_MOVE ) {
            if(!v.isPressed()){
                temp_text.setTextColor(Color.rgb(0, 0, 0));
            }else if(v.isPressed()){
                temp_text.setTextColor(Color.rgb(255, 255, 255));
            }
        }

        return false;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item){
        if (item.getItemId() == android.R.id.home) {
            finish();
        }
        return true;
    }


}
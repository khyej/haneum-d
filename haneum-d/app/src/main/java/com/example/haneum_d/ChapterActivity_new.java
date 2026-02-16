package com.example.haneum_d;

import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StyleSpan;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;

import java.util.Locale;

public class ChapterActivity_new extends AppCompatActivity implements View.OnClickListener, View.OnTouchListener, RadioGroup.OnCheckedChangeListener{ //View.OnTouchListener

    //LinearLayout ;
    TextView select_topic, select_chapter, select_step;
    TextView select_chapter_de, select_step_de;
    RadioButton chap_rb_1, chap_rb_2,chap_rb_3,chap_rb_4;
    RadioButton step_rb_1, step_rb_2, step_rb_3;
    String getSituation;
    Button st_start;

    String chapter;
    int step;

    String language;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chapter_new);

        getSituation = getIntent().getStringExtra("situation");

        int status_bar_id = 0;
        int navigation_bar_id = 0;


        Resources resource = getResources();

        status_bar_id = resource.getIdentifier("status_bar_height", "dimen", "android");
        navigation_bar_id = resource.getIdentifier("navigation_bar_height", "dimen", "android");


        ConstraintLayout inner = findViewById(R.id.inner);
        inner.setPadding(0,
                resource.getDimensionPixelSize(status_bar_id),
                0,
                resource.getDimensionPixelSize(navigation_bar_id));

        LanguageSet languageSet = new LanguageSet();
        language = languageSet.getLanguage(this);


        st_start = findViewById(R.id.st_start);
        st_start.setOnClickListener(this);
        st_start.setOnTouchListener(this);
        st_start.setText(languageSet.getStringLocal(this, R.string.start_st, language));

        String en_situ = "";
        if(getSituation.equals("대학생활")){
            en_situ = languageSet.getStringLocal(this, R.string.College, language);
        }else if(getSituation.equals("K-문화")){
            en_situ = languageSet.getStringLocal(this, R.string.Kculture, language);
        }else if(getSituation.equals("K-음식")){
            en_situ = languageSet.getStringLocal(this, R.string.Kfood, language);
        }else if(getSituation.equals("지역관광")){
            en_situ = languageSet.getStringLocal(this, R.string.localTourism, language);
        }else if(getSituation.equals("취업면접")){
            en_situ = languageSet.getStringLocal(this, R.string.jobInterview, language);
        }else if(getSituation.equals("병원가기")){
            en_situ = languageSet.getStringLocal(this, R.string.hospital, language);
        }
        select_topic = findViewById(R.id.select_topic);
        select_topic.setText("-  "+en_situ+"  -");

        chapter = "chapter1";
        step = 1;
        select_chapter = findViewById(R.id.select_chapter);
        select_step = findViewById(R.id.select_step);
        select_chapter.setText(languageSet.getStringLocal(this, R.string.chapter1, language));
        select_step.setText(languageSet.getStringLocal(this, R.string.step1, language));

        select_chapter_de = findViewById(R.id.select_chapter_de);
        select_chapter_de.setText(languageSet.getStringLocal(this, R.string.select_chap1, language));
        select_step_de = findViewById(R.id.select_step_de);
        select_step_de.setText(languageSet.getStringLocal(this, R.string.step1_de, language));


        RadioGroup chap_rg = findViewById(R.id.chap_rg);
        chap_rg.setOnCheckedChangeListener(this);

        RadioGroup step_rg = findViewById(R.id.step_rg);
        step_rg.setOnCheckedChangeListener(this);

    }

    @Override
    public void onClick(View v){

        if (v == st_start){
            Log.d("button","click");
            if (step == 1){
                Intent intent = new Intent(getApplicationContext(), StepOneActivity.class);
                intent.putExtra("situation", getSituation);
                intent.putExtra("chapter", chapter);
                startActivity(intent);
            }else if(step ==2){
                Intent intent = new Intent(getApplicationContext(), StepTwoActivity.class);
                intent.putExtra("situation", getSituation);
                intent.putExtra("chapter", chapter);
                startActivity(intent);
            }else if(step==3){
                Log.d("3단계",getSituation + "  +  " + chapter + Integer.toString(step));
                Intent intent = new Intent(getApplicationContext(), StepThreeActivity.class);
                intent.putExtra("situation", getSituation);
                intent.putExtra("chapter", chapter);
                startActivity(intent);
            }

        }

    }

    @Override
    public void onCheckedChanged(RadioGroup g, int checkedId){
        LanguageSet languageSet = new LanguageSet();
        language = languageSet.getLanguage(this);

        if (checkedId == R.id.chap_rb_1){
            chapter = "chapter1";
            select_chapter.setText(languageSet.getStringLocal(this, R.string.chapter1, language));
            select_chapter_de.setText(languageSet.getStringLocal(this, R.string.select_chap1, language));
        }else if(checkedId == R.id.chap_rb_2){
            chapter = "chapter2";
            select_chapter.setText(languageSet.getStringLocal(this, R.string.chapter2, language));
            select_chapter_de.setText(languageSet.getStringLocal(this, R.string.select_chap2, language));
        }else if(checkedId == R.id.chap_rb_3){
            chapter = "chapter3";
            select_chapter.setText(languageSet.getStringLocal(this, R.string.chapter3, language));
            select_chapter_de.setText(languageSet.getStringLocal(this, R.string.select_chap3, language));
        }else if(checkedId == R.id.chap_rb_4){
            chapter = "chapter4";
            select_chapter.setText(languageSet.getStringLocal(this, R.string.chapter4, language));
            select_chapter_de.setText(languageSet.getStringLocal(this, R.string.select_chap4, language));
        }else if(checkedId == R.id.step_rb_1){
            step = 1;
            select_step.setText(languageSet.getStringLocal(this, R.string.step1, language));
            select_step_de.setText(languageSet.getStringLocal(this, R.string.step1_de, language));
        }else if(checkedId == R.id.step_rb_2){
            step = 2;
            select_step.setText(languageSet.getStringLocal(this, R.string.step2, language));
            select_step_de.setText(languageSet.getStringLocal(this, R.string.step2_de, language));
        }else if(checkedId == R.id.step_rb_3){
            step = 3;
            select_step.setText(languageSet.getStringLocal(this, R.string.step3, language));
            select_step_de.setText(languageSet.getStringLocal(this, R.string.step3_de, language));
        }
    }


    @Override
    public boolean onTouch(View v, MotionEvent event){
        Button temp_btn = null;

        if(v == st_start){
            temp_btn = st_start;
        }

        if (event.getAction() == MotionEvent.ACTION_DOWN) {
            temp_btn.setTextColor(Color.rgb(255, 255, 255));
        } else if (event.getAction() == MotionEvent.ACTION_UP) {
            temp_btn.setTextColor(Color.rgb(0, 0, 0));
        } else if (event.getAction() == MotionEvent.ACTION_MOVE ) {
            if(!v.isPressed()){
                temp_btn.setTextColor(Color.rgb(0, 0, 0));
            }else if(v.isPressed()){
                temp_btn.setTextColor(Color.rgb(255, 255, 255));
            }
        }

        return false;
    }
}

//        /* 부분 Bold 처리 */
//        TextView textview1 = findViewById(R.id.textview1);
//        String text1 = "[ " + getSituation + " ] 주제를 통해\n한국어를 공부해봅시다.";
//        String part1 = "[ " + getSituation + " ] 주제를 통해";
//
//        int start = text1.indexOf(part1);
//        int end = start + part1.length();
//
//        SpannableString spanString = new SpannableString(text1);
//        spanString.setSpan(new ForegroundColorSpan(Color.parseColor("#000000")), start, end, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
//        spanString.setSpan(new StyleSpan(Typeface.BOLD), start, end, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
//        spanString.setSpan(new RelativeSizeSpan(1.0f), start, end, SpannableString.SPAN_EXCLUSIVE_EXCLUSIVE);
//
//        textview1.setText(spanString);
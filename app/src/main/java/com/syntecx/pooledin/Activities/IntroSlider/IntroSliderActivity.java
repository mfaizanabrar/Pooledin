package com.syntecx.pooledin.Activities.IntroSlider;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import androidx.viewpager.widget.ViewPager;
import androidx.appcompat.app.AppCompatActivity;
import android.text.Html;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.syntecx.pooledin.Activities.General.Forgot.ForgotPasswordFirstActivity;
import com.syntecx.pooledin.Activities.General.Login.FirstActivity;
import com.syntecx.pooledin.Activities.General.PooledInAccountActivity;
import com.syntecx.pooledin.Activities.General.Register.LoginActivity;
import com.syntecx.pooledin.Activities.General.SplashActivity;
import com.syntecx.pooledin.Pref.PrefsManager;
import com.syntecx.pooledin.R;


public class IntroSliderActivity extends AppCompatActivity {

    private ViewPager slideViewPager;
    LinearLayout dotsLayout;

    private TextView[] mDots;

    private SliderApater sliderApater;


    int mCurrentPage;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_intro_slider);

        slideViewPager = (ViewPager) findViewById(R.id.slideViewPager);
        dotsLayout = (LinearLayout) findViewById(R.id.dotsLayout);



        sliderApater = new SliderApater(this);
        slideViewPager.setAdapter(sliderApater);

        addDotsIndicator(0);

        slideViewPager.addOnPageChangeListener(viewListener);


        Button loginBtn = (Button) findViewById(R.id.loginBtn);
        loginBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent loginIntent = new Intent(IntroSliderActivity.this, FirstActivity.class);
                startActivity(loginIntent);

            }
        });

        TextView forgotPinTV = (TextView) findViewById(R.id.forgotPinTV);
        forgotPinTV.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent forgotIntent = new Intent(IntroSliderActivity.this, ForgotPasswordFirstActivity.class);
                startActivity(forgotIntent);
            }
        });




        TextView activateAccountTV = (TextView) findViewById(R.id.activateAccountTV);
        activateAccountTV.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent accountIntent = new Intent(IntroSliderActivity.this, PooledInAccountActivity.class);
                startActivity(accountIntent);
            }
        });


    }


    public void addDotsIndicator(int position) {

        mDots = new TextView[3];
        dotsLayout.removeAllViews();

        for (int i = 0; i < mDots.length; i++) {

            mDots[i] = new TextView(this);
            mDots[i].setText(Html.fromHtml("&#8226;"));
            mDots[i].setTextSize(70);
            mDots[i].setTextColor(getResources().getColor(R.color.greyColor));

            dotsLayout.addView(mDots[i]);
        }

        if (mDots.length > 0) {
            mDots[position].setTextColor(getResources().getColor(R.color.colorPrimary));

        }

    }


    ViewPager.OnPageChangeListener viewListener = new ViewPager.OnPageChangeListener() {
        @Override
        public void onPageScrolled(int i, float v, int i1) {

        }

        @Override
        public void onPageSelected(int i) {

            addDotsIndicator(i);

            mCurrentPage = i;

        }

        @Override
        public void onPageScrollStateChanged(int i) {

        }
    };


}


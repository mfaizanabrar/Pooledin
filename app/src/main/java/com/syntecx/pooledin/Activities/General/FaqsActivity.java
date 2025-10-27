package com.syntecx.pooledin.Activities.General;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.syntecx.pooledin.R;

import androidx.appcompat.app.AppCompatActivity;

public class FaqsActivity extends AppCompatActivity {

    //First Question
    LinearLayout firstCardLayout;
    TextView firstTV;
    LinearLayout firstOtherLayout;

    //Second Question
    LinearLayout secondCardLayout;
    TextView secondTV;
    LinearLayout secondOtherLayout;


    //Third Question
    LinearLayout thirdCardLayout;
    TextView thirdTV;
    LinearLayout thirdOtherLayout;


    //Four Question
    LinearLayout fourCardLayout;
    TextView fourTV;
    LinearLayout fourOtherLayout;


    //five Question
    LinearLayout fiveCardLayout;
    TextView fiveTV;
    LinearLayout fiveOtherLayout;


    //Six Question
    LinearLayout sixCardLayout;
    TextView sixTV;
    LinearLayout sixOtherLayout;


    //Seven Question
    LinearLayout sevenCardLayout;
    TextView sevenTV;
    LinearLayout sevenOtherLayout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_faqs);

        ImageView arrow = (ImageView) findViewById(R.id.arrow);
        arrow.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
                finish();
            }
        });

        firstTV = (TextView) findViewById(R.id.firstTV);
        firstOtherLayout = (LinearLayout) findViewById(R.id.firstOtherLayout);
        firstCardLayout = (LinearLayout) findViewById(R.id.firstCardLayout);

        firstTV.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if (firstOtherLayout.getVisibility() == View.VISIBLE) {
                    firstOtherLayout.setVisibility(View.GONE);
                    firstTV.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.ic_arrow_down, 0);
                    firstCardLayout.setBackgroundResource(R.drawable.rectangular_expand_grey_shape);
                } else {
                    firstOtherLayout.setVisibility(View.VISIBLE);
                    firstTV.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.ic_keyboard_arrow_up, 0);
                    firstCardLayout.setBackgroundResource(R.drawable.expland);
                }
            }
        });


        secondTV = (TextView) findViewById(R.id.secondTV);
        secondOtherLayout = (LinearLayout) findViewById(R.id.secondOtherLayout);
        secondCardLayout = (LinearLayout) findViewById(R.id.secondCardLayout);

        secondTV.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if (secondOtherLayout.getVisibility() == View.VISIBLE) {
                    secondOtherLayout.setVisibility(View.GONE);
                    secondTV.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.ic_arrow_down, 0);
                    secondCardLayout.setBackgroundResource(R.drawable.rectangular_expand_grey_shape);
                } else {
                    secondOtherLayout.setVisibility(View.VISIBLE);
                    secondTV.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.ic_keyboard_arrow_up, 0);
                    secondCardLayout.setBackgroundResource(R.drawable.expland);
                }
            }
        });


        thirdTV = (TextView) findViewById(R.id.thirdTV);
        thirdOtherLayout = (LinearLayout) findViewById(R.id.thirdOtherLayout);
        thirdCardLayout = (LinearLayout) findViewById(R.id.thirdCardLayout);

        thirdTV.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if (thirdOtherLayout.getVisibility() == View.VISIBLE) {
                    thirdOtherLayout.setVisibility(View.GONE);
                    thirdTV.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.ic_arrow_down, 0);
                    thirdCardLayout.setBackgroundResource(R.drawable.rectangular_expand_grey_shape);
                } else {
                    thirdOtherLayout.setVisibility(View.VISIBLE);
                    thirdTV.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.ic_keyboard_arrow_up, 0);
                    thirdCardLayout.setBackgroundResource(R.drawable.expland);
                }
            }
        });


        fourTV = (TextView) findViewById(R.id.fourTV);
        fourOtherLayout = (LinearLayout) findViewById(R.id.fourOtherLayout);
        fourCardLayout = (LinearLayout) findViewById(R.id.fourCardLayout);

        fourTV.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if (fourOtherLayout.getVisibility() == View.VISIBLE) {
                    fourOtherLayout.setVisibility(View.GONE);
                    fourTV.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.ic_arrow_down, 0);
                    fourCardLayout.setBackgroundResource(R.drawable.rectangular_expand_grey_shape);
                } else {
                    fourOtherLayout.setVisibility(View.VISIBLE);
                    fourTV.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.ic_keyboard_arrow_up, 0);
                    fourCardLayout.setBackgroundResource(R.drawable.expland);
                }
            }
        });


        fiveTV = (TextView) findViewById(R.id.fiveTV);
        fiveOtherLayout = (LinearLayout) findViewById(R.id.fiveOtherLayout);
        fiveCardLayout = (LinearLayout) findViewById(R.id.fiveCardLayout);

        fiveTV.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if (fiveOtherLayout.getVisibility() == View.VISIBLE) {
                    fiveOtherLayout.setVisibility(View.GONE);
                    fiveTV.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.ic_arrow_down, 0);
                    fiveCardLayout.setBackgroundResource(R.drawable.rectangular_expand_grey_shape);
                } else {
                    fiveOtherLayout.setVisibility(View.VISIBLE);
                    fiveTV.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.ic_keyboard_arrow_up, 0);
                    fiveCardLayout.setBackgroundResource(R.drawable.expland);
                }
            }
        });


        sixTV = (TextView) findViewById(R.id.sixTV);
        sixOtherLayout = (LinearLayout) findViewById(R.id.sixOtherLayout);
        sixCardLayout = (LinearLayout) findViewById(R.id.sixCardLayout);

        sixTV.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if (sixOtherLayout.getVisibility() == View.VISIBLE) {
                    sixOtherLayout.setVisibility(View.GONE);
                    sixTV.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.ic_arrow_down, 0);
                    sixCardLayout.setBackgroundResource(R.drawable.rectangular_expand_grey_shape);
                } else {
                    sixOtherLayout.setVisibility(View.VISIBLE);
                    sixTV.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.ic_keyboard_arrow_up, 0);
                    sixCardLayout.setBackgroundResource(R.drawable.expland);
                }
            }
        });


        sevenTV = (TextView) findViewById(R.id.sevenTV);
        sevenOtherLayout = (LinearLayout) findViewById(R.id.sevenOtherLayout);
        sevenCardLayout = (LinearLayout) findViewById(R.id.sevenCardLayout);

        sevenTV.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if (sevenOtherLayout.getVisibility() == View.VISIBLE) {
                    sevenOtherLayout.setVisibility(View.GONE);
                    sevenTV.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.ic_arrow_down, 0);
                    sevenCardLayout.setBackgroundResource(R.drawable.rectangular_expand_grey_shape);
                } else {
                    sevenOtherLayout.setVisibility(View.VISIBLE);
                    sevenTV.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.ic_keyboard_arrow_up, 0);
                    sevenCardLayout.setBackgroundResource(R.drawable.expland);
                }
            }
        });


    }
}

package com.syntecx.pooledin.Activities.Profile;

import android.app.Fragment;
import android.app.FragmentManager;
import android.app.FragmentTransaction;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.syntecx.pooledin.Activities.General.MainActivity;
import com.syntecx.pooledin.Fragments.Profile.ProfileAboutFrag;
import com.syntecx.pooledin.Fragments.Profile.ProfilePasswordFrag;
import com.syntecx.pooledin.Fragments.Profile.ProfileVerifyFrag;
import com.syntecx.pooledin.Pref.PrefsManager;
import com.syntecx.pooledin.R;

import androidx.appcompat.app.AppCompatActivity;

public class ProfileActivity extends AppCompatActivity {

    LinearLayout aboutLayout, verifyLayout, passwordLayout;
    ImageView aboutImageView, verifyImageView, passwordImageView;
    TextView aboutTextView, verifyTextView, passwordTextView;

    ImageView homeCircleImageView,statementCircleImageView,contactCircleImageView;


    public static TextView toolbarTitle;
    public static ImageView editImageView;
    public static TextView textOther;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        ImageView arrow = (ImageView) findViewById(R.id.arrow);
        arrow.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String isProfile = PrefsManager.read(PrefsManager.USERISPROFILE, "");
                if (isProfile.equals("0")) {

                    Intent mainIntent = new Intent(ProfileActivity.this, MainActivity.class);
                    mainIntent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK | Intent.FLAG_ACTIVITY_CLEAR_TOP);
                    startActivity(mainIntent);
                    finish();


                } else {
                    onBackPressed();
                    finish();
                }


            }
        });


        toolbarTitle = (TextView) findViewById(R.id.toolbarTitle);
        toolbarTitle.setText("Profile");

        textOther = (TextView) findViewById(R.id.textOther);
        editImageView = (ImageView) findViewById(R.id.editImageView);

        homeCircleImageView = (ImageView) findViewById(R.id.homeCircleImageView);
        statementCircleImageView = (ImageView) findViewById(R.id.statementCircleImageView);
        contactCircleImageView = (ImageView) findViewById(R.id.contactCircleImageView);


        aboutLayout = (LinearLayout) findViewById(R.id.aboutLayout);
        aboutImageView = (ImageView) findViewById(R.id.aboutImageView);
        aboutTextView = (TextView) findViewById(R.id.aboutTextView);


        verifyLayout = (LinearLayout) findViewById(R.id.verifyLayout);
        verifyImageView = (ImageView) findViewById(R.id.verifyImageView);
        verifyTextView = (TextView) findViewById(R.id.verifyTextView);


        passwordLayout = (LinearLayout) findViewById(R.id.passwordLayout);
        passwordImageView = (ImageView) findViewById(R.id.passwordImageView);
        passwordTextView = (TextView) findViewById(R.id.passwordTextView);


        aboutLayout.setOnClickListener(new MyButtonListner());
        verifyLayout.setOnClickListener(new MyButtonListner());
        passwordLayout.setOnClickListener(new MyButtonListner());

        setFragment();

    }

    @Override
    public void onBackPressed() {
        String isProfile = PrefsManager.read(PrefsManager.USERISPROFILE, "");
        if (isProfile.equals("0")) {

            Intent mainIntent = new Intent(ProfileActivity.this, MainActivity.class);
            mainIntent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK | Intent.FLAG_ACTIVITY_CLEAR_TOP);

            startActivity(mainIntent);
            finish();


        } else {
            super.onBackPressed();
        }

    }

    private void setFragment() {

        // create a FragmentManager
        FragmentManager fm = getFragmentManager();
        // create a FragmentTransaction to begin the transaction and replace the Fragment
        FragmentTransaction fragmentTransaction = fm.beginTransaction();
        // replace the FrameLayout with new Fragment
        fragmentTransaction.replace(R.id.fragment_place, new ProfileAboutFrag());
        fragmentTransaction.commit(); // save the changes

        fragmentChange(1);
    }

    private void fragmentChange(Integer fragment) {

         if (fragment == 1) {

            aboutImageView.setImageResource(R.drawable.user_orange);
            aboutTextView.setTextColor(Color.parseColor("#F69300"));

            verifyImageView.setImageResource(R.drawable.verify_grey);
            verifyTextView.setTextColor(Color.parseColor("#2C3643"));

            passwordImageView.setImageResource(R.drawable.password_grey);
            passwordTextView.setTextColor(Color.parseColor("#2C3643"));


             homeCircleImageView.setVisibility(View.VISIBLE);
             statementCircleImageView.setVisibility(View.GONE);
             contactCircleImageView.setVisibility(View.GONE);


        } else if (fragment == 2) {


            aboutImageView.setImageResource(R.drawable.user_grey);
            aboutTextView.setTextColor(Color.parseColor("#2C3643"));

            verifyImageView.setImageResource(R.drawable.verify_orange);
            verifyTextView.setTextColor(Color.parseColor("#F69300"));

            passwordImageView.setImageResource(R.drawable.password_grey);
            passwordTextView.setTextColor(Color.parseColor("#2C3643"));


             homeCircleImageView.setVisibility(View.GONE);
             statementCircleImageView.setVisibility(View.VISIBLE);
             contactCircleImageView.setVisibility(View.GONE);

        }  if (fragment == 3) {

            aboutImageView.setImageResource(R.drawable.user_grey);
            aboutTextView.setTextColor(Color.parseColor("#2C3643"));

            verifyImageView.setImageResource(R.drawable.verify_grey);
            verifyTextView.setTextColor(Color.parseColor("#2C3643"));

            passwordImageView.setImageResource(R.drawable.password_orange);
            passwordTextView.setTextColor(Color.parseColor("#F69300"));


            homeCircleImageView.setVisibility(View.GONE);
            statementCircleImageView.setVisibility(View.GONE);
            contactCircleImageView.setVisibility(View.VISIBLE);
        }


    }

    private class MyButtonListner implements View.OnClickListener {

        @Override
        public void onClick(View view) {

            Fragment fragment;
            int id = view.getId();


            if (id == R.id.aboutLayout) {

                fragment = new ProfileAboutFrag();
                // create a FragmentManager
                FragmentManager fm = getFragmentManager();
                // create a FragmentTransaction to begin the transaction and replace the Fragment
                FragmentTransaction fragmentTransaction = fm.beginTransaction();
                // replace the FrameLayout with new Fragment
                fragmentTransaction.replace(R.id.fragment_place, fragment);
                fragmentTransaction.commit(); // save the changes

                fragmentChange(1);

            } else if (id == R.id.verifyLayout) {

                fragment = new ProfileVerifyFrag();
                // create a FragmentManager
                FragmentManager fm = getFragmentManager();
                // create a FragmentTransaction to begin the transaction and replace the Fragment
                FragmentTransaction fragmentTransaction = fm.beginTransaction();
                // replace the FrameLayout with new Fragment
                fragmentTransaction.replace(R.id.fragment_place, fragment);
                fragmentTransaction.commit(); // save the changes

                fragmentChange(2);

            } else if (id == R.id.passwordLayout) {

                fragment = new ProfilePasswordFrag();
                // create a FragmentManager
                FragmentManager fm = getFragmentManager();
                // create a FragmentTransaction to begin the transaction and replace the Fragment
                FragmentTransaction fragmentTransaction = fm.beginTransaction();
                // replace the FrameLayout with new Fragment
                fragmentTransaction.replace(R.id.fragment_place, fragment);
                fragmentTransaction.commit(); // save the changes

                fragmentChange(3);

            }


        }
    }
}

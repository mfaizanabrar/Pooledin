package com.syntecx.pooledin.Activities.General;

import android.app.Fragment;
import android.app.FragmentManager;
import android.app.FragmentTransaction;
import android.app.ProgressDialog;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.preference.PreferenceManager;
import android.provider.Settings;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.cardview.widget.CardView;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.navigation.NavigationView;
import com.squareup.picasso.Picasso;
import com.syntecx.pooledin.Activities.ApprovalRequest.ApprovalRequestActivity;
import com.syntecx.pooledin.Activities.IntroSlider.IntroSliderActivity;
import com.syntecx.pooledin.Activities.Profile.ProfileActivity;
import com.syntecx.pooledin.Adapter.OrgRecViewAdapter;
import com.syntecx.pooledin.Fragments.DashBoard.ContactUsFrag;
import com.syntecx.pooledin.Fragments.DashBoard.InfoMainFrag;
import com.syntecx.pooledin.Fragments.DashBoard.StatementFrag;
import com.syntecx.pooledin.Model.OrgModel;
import com.syntecx.pooledin.Network.NetworkManager;
import com.syntecx.pooledin.Network.ResponseListner;
import com.syntecx.pooledin.Pref.PrefsManager;
import com.syntecx.pooledin.R;
import com.syntecx.pooledin.Utils.Constant;
import com.syntecx.pooledin.Utils.Utilss;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import de.hdodenhof.circleimageview.CircleImageView;
import pl.droidsonroids.gif.GifImageView;

public class MainActivity extends AppCompatActivity implements NavigationView.OnNavigationItemSelectedListener, ResponseListner {


    boolean doubleBackToExitPressedOnce = false;
    private ProgressDialog dialog;

    public static LinearLayout homeLayout, statmentLayout, contactLayout;
    public static ImageView homeImageView, statmentImageView, contactImageView;

    ImageView homeCircleImageView, statementCircleImageView, contactCircleImageView;

    FrameLayout notificationLayout;
    TextView toolbarNotificationCounter;


    RecyclerView orgList;
    LinearLayoutManager llm;
    OrgRecViewAdapter mAdapter;
    ArrayList<OrgModel> List;

    ImageView profileImage_ToolBar;
    CircleImageView nav_ProfileImage;
    ImageView verifyTickIV;
    TextView nav_FullName;
    TextView nav_Number;
    ImageView nav_Verify_Step_IV;

    int count;

    int approavlRequestCount;


    SharedPreferences tokenprefs;
    String FirebaseToken;


    TextView approvalRequestCounterTV;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);


        dialog = new ProgressDialog(MainActivity.this, R.style.MyTheme2);
        dialog.setCancelable(false);
        dialog.setProgressStyle(android.R.style.Widget_ProgressBar_Small);


        final DrawerLayout drawer = (DrawerLayout) findViewById(R.id.drawer_layout);

        NavigationView navigationView = (NavigationView) findViewById(R.id.nav_view);
        navigationView.setNavigationItemSelectedListener(this);


        homeLayout = (LinearLayout) findViewById(R.id.homeLayout);
        homeImageView = (ImageView) findViewById(R.id.homeImageView);


        statmentLayout = (LinearLayout) findViewById(R.id.statmentLayout);
        statmentImageView = (ImageView) findViewById(R.id.statmentImageView);

        contactLayout = (LinearLayout) findViewById(R.id.contactLayout);
        contactImageView = (ImageView) findViewById(R.id.contactImageView);


        homeCircleImageView = (ImageView) findViewById(R.id.homeCircleImageView);
        statementCircleImageView = (ImageView) findViewById(R.id.statementCircleImageView);
        contactCircleImageView = (ImageView) findViewById(R.id.contactCircleImageView);


        homeLayout.setOnClickListener(new MyButtonListner());
        statmentLayout.setOnClickListener(new MyButtonListner());
        contactLayout.setOnClickListener(new MyButtonListner());


        nav_ProfileImage = (CircleImageView) findViewById(R.id.nav_ProfileImage);
        nav_ProfileImage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                DrawerLayout drawer = (DrawerLayout) findViewById(R.id.drawer_layout);
                if (drawer.isDrawerOpen(GravityCompat.START)) {
                    drawer.closeDrawer(GravityCompat.START);
                }
                Intent profileIntent = new Intent(MainActivity.this, ProfileActivity.class);
                startActivity(profileIntent);
            }
        });


//        nav_FullName = (TextView) navigationView.getHeaderView(0).findViewById(R.id.nav_FullName);

        nav_FullName = (TextView) findViewById(R.id.nav_FullName);

        nav_Number = (TextView) findViewById(R.id.nav_Number);


        profileImage_ToolBar = (ImageView) findViewById(R.id.profileImage_ToolBar);
        profileImage_ToolBar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                drawer.openDrawer(GravityCompat.START);
            }
        });


        toolbarNotificationCounter = (TextView) findViewById(R.id.toolbarNotificationCounter);
        notificationLayout = (FrameLayout) findViewById(R.id.notificationLayout);
        notificationLayout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent notIntent = new Intent(MainActivity.this, NotificationListActivity.class);
                startActivity(notIntent);

            }
        });


        CardView approvalRequestCardView = (CardView) findViewById(R.id.approvalRequestCardView);
        approvalRequestCardView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //ApprovalRequestCardView
                DrawerLayout drawer = (DrawerLayout) findViewById(R.id.drawer_layout);
                if (drawer.isDrawerOpen(GravityCompat.START)) {
                    drawer.closeDrawer(GravityCompat.START);
                }

                Intent approvalIntent = new Intent(MainActivity.this, ApprovalRequestActivity.class);
                startActivity(approvalIntent);
            }
        });

        CardView statementCardView = (CardView) findViewById(R.id.statementCardView);
        statementCardView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //StatementCardView
                DrawerLayout drawer = (DrawerLayout) findViewById(R.id.drawer_layout);
                if (drawer.isDrawerOpen(GravityCompat.START)) {
                    drawer.closeDrawer(GravityCompat.START);
                }

                // create a FragmentManager
                FragmentManager fm = getFragmentManager();
                // create a FragmentTransaction to begin the transaction and replace the Fragment
                FragmentTransaction fragmentTransaction = fm.beginTransaction();
                // replace the FrameLayout with new Fragment
                fragmentTransaction.replace(R.id.fragment_place, new StatementFrag());
                fragmentTransaction.commit(); // save the changes

                fragmentChange(2);
            }
        });

        CardView bulletinCardView = (CardView) findViewById(R.id.bulletinCardView);
        bulletinCardView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //bulletinCardView
                DrawerLayout drawer = (DrawerLayout) findViewById(R.id.drawer_layout);
                if (drawer.isDrawerOpen(GravityCompat.START)) {
                    drawer.closeDrawer(GravityCompat.START);
                }

                showFeatureComingDialog();
            }
        });

        CardView faqCardView = (CardView) findViewById(R.id.faqCardView);
        faqCardView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //bulletinCardView
                DrawerLayout drawer = (DrawerLayout) findViewById(R.id.drawer_layout);
                if (drawer.isDrawerOpen(GravityCompat.START)) {
                    drawer.closeDrawer(GravityCompat.START);
                }

                Intent faqIntent = new Intent(MainActivity.this, FaqsActivity.class);
                startActivity(faqIntent);
            }
        });

        CardView termsCardView = (CardView) findViewById(R.id.termsCardView);
        termsCardView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //bulletinCardView
                DrawerLayout drawer = (DrawerLayout) findViewById(R.id.drawer_layout);
                if (drawer.isDrawerOpen(GravityCompat.START)) {
                    drawer.closeDrawer(GravityCompat.START);
                }

                Intent faqIntent = new Intent(MainActivity.this, TermsServiceActivity.class);
                startActivity(faqIntent);
            }
        });

        CardView aboutUsCardView = (CardView) findViewById(R.id.aboutUsCardView);
        aboutUsCardView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //bulletinCardView
                DrawerLayout drawer = (DrawerLayout) findViewById(R.id.drawer_layout);
                if (drawer.isDrawerOpen(GravityCompat.START)) {
                    drawer.closeDrawer(GravityCompat.START);
                }

                Intent faqIntent = new Intent(MainActivity.this, AboutActivity.class);
                startActivity(faqIntent);
            }
        });

        CardView contactUsCardView = (CardView) findViewById(R.id.contactUsCardView);
        contactUsCardView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //bulletinCardView
                DrawerLayout drawer = (DrawerLayout) findViewById(R.id.drawer_layout);
                if (drawer.isDrawerOpen(GravityCompat.START)) {
                    drawer.closeDrawer(GravityCompat.START);
                }

                // create a FragmentManager
                FragmentManager fm = getFragmentManager();
                // create a FragmentTransaction to begin the transaction and replace the Fragment
                FragmentTransaction fragmentTransaction = fm.beginTransaction();
                // replace the FrameLayout with new Fragment
                fragmentTransaction.replace(R.id.fragment_place, new ContactUsFrag());
                fragmentTransaction.commit(); // save the changes

                fragmentChange(3);
            }
        });

        CardView logoutCardView = (CardView) findViewById(R.id.logoutCardView);
        logoutCardView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //bulletinCardView
                DrawerLayout drawer = (DrawerLayout) findViewById(R.id.drawer_layout);
                if (drawer.isDrawerOpen(GravityCompat.START)) {
                    drawer.closeDrawer(GravityCompat.START);
                }

                showDialogLogout();
            }
        });


        approvalRequestCounterTV = (TextView) findViewById(R.id.approvalRequestCounterTV);


        setFragment();


        userProfile();
        getNotificationList();
        getApprovalList();


        tokenprefs = PreferenceManager.getDefaultSharedPreferences(this);

        FirebaseToken = tokenprefs.getString("F_Token", "");

        Log.e("firebaseToken", FirebaseToken);
        //sendFirebaseToken();


    }


    @Override
    public void onBackPressed() {
        DrawerLayout drawer = (DrawerLayout) findViewById(R.id.drawer_layout);
        if (drawer.isDrawerOpen(GravityCompat.START)) {
            drawer.closeDrawer(GravityCompat.START);
        } else {
            if (doubleBackToExitPressedOnce) {
                super.onBackPressed();
                return;
            }
            doubleBackToExitPressedOnce = true;
            Toast.makeText(this, "Please click back again to exit", Toast.LENGTH_SHORT).show();
            new Handler().postDelayed(new Runnable() {
                @Override
                public void run() {
                    doubleBackToExitPressedOnce = false;
                }
            }, 2000);
        }
    }

    @SuppressWarnings("StatementWithEmptyBody")
    @Override
    public boolean onNavigationItemSelected(MenuItem item) {
        // Handle navigation view item_consitituency clicks here.
        int id = item.getItemId();


        DrawerLayout drawer = (DrawerLayout) findViewById(R.id.drawer_layout);
        drawer.closeDrawer(GravityCompat.START);
        return true;
    }


    private void showDialogLogout() {

        BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(MainActivity.this, R.style.BottomSheetDialogTheme);

        View bottomSheetView = LayoutInflater.from(MainActivity.this).inflate(R.layout.layout_error_bottom_sheet, null, false);

        GifImageView errorImageView = (GifImageView) bottomSheetView.findViewById(R.id.errorImageView);
        errorImageView.setVisibility(View.VISIBLE);
        GifImageView serverErrorImageView = (GifImageView) bottomSheetView.findViewById(R.id.serverErrorImageView);
        serverErrorImageView.setVisibility(View.GONE);
        GifImageView parsingErrorImageView = (GifImageView) bottomSheetView.findViewById(R.id.parsingErrorImageView);
        parsingErrorImageView.setVisibility(View.GONE);


        TextView messageTV = (TextView) bottomSheetView.findViewById(R.id.messageTV);
        messageTV.setText("Are you sure you want to logout?");

        Button settingBtn = (Button) bottomSheetView.findViewById(R.id.settingBtn);
        settingBtn.setVisibility(View.VISIBLE);
        settingBtn.setText("Logout");
        settingBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                bottomSheetDialog.dismiss();


                if (Utilss.IsInternetAvailable(MainActivity.this)) {
                    // deleteFirebaseToken();
                    logout();
                } else {
                    Utilss.showNoInternetDialog(MainActivity.this);
                }

            }
        });


        bottomSheetView.findViewById(R.id.okBtn).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                bottomSheetDialog.dismiss();

            }
        });


        bottomSheetDialog.setContentView(bottomSheetView);
        bottomSheetDialog.setCancelable(false);
        bottomSheetDialog.show();


    }




    @Override
    public void onSuccess(JSONObject res, String process) {

      try {
          dialog.dismiss();
      }catch (Exception e){}

        try {
            //Logout
            if (process.equals("logout_res")) {
                Log.e("logout_res", res.toString());
                if (res.getString("rescode").equals("1")) {

                    String data = res.getString("data");

                    String message = res.getString("message");
                    Utilss.showSuccessToast(message);

                    PrefsManager.clear();

                    Intent loginIntent = new Intent(MainActivity.this, IntroSliderActivity.class);
                    startActivity(loginIntent);
                    finish();


                } else {
                    String message = res.getString("message");
                    Utilss.showErrorDialog(MainActivity.this, message);
                }
            }


            //UserProfile
            else if (process.equals("profile_res")) {
                Log.e("profile_res", res.toString());
                if (res.getString("rescode").equals("1")) {

                    JSONArray ar = res.getJSONArray("data");

                    for (int i = 0; i < ar.length(); i++) {

                        JSONObject js = ar.getJSONObject(i);

                        String user_id = js.getString("user_id");
                        String prof_name = js.getString("prof_name");
                        String prof_dob = js.getString("prof_dob");
                        String prof_gender = js.getString("prof_gender");
                        String prof_occupation_id = js.getString("prof_occupation_id");
                        String prof_occupation_name = js.getString("prof_occupation_name");
                        String prof_cnic = js.getString("prof_cnic");
                        String prof_image = js.getString("prof_image");
                        String cnic_front = js.getString("cnic_front");
                        String cnic_back = js.getString("cnic_back");
                        String income = js.getString("income");


                        String address = js.getString("address");
                        PrefsManager.write(PrefsManager.address, address);


                        String user_phone = js.getString("user_phone");
                        String user_phone_2 = js.getString("user_phone_2");
                        String prof_email = js.getString("prof_email");
                        String prof_address = js.getString("prof_address");


                        PrefsManager.write(PrefsManager.prof_name, prof_name);
                        PrefsManager.write(PrefsManager.prof_dob, prof_dob);
                        PrefsManager.write(PrefsManager.prof_gender, prof_gender);
                        PrefsManager.write(PrefsManager.prof_occupation_id, prof_occupation_id);
                        PrefsManager.write(PrefsManager.prof_occupation_id, prof_occupation_id);
                        PrefsManager.write(PrefsManager.prof_occupation_name, prof_occupation_name);
                        PrefsManager.write(PrefsManager.prof_cnic, prof_cnic);
                        PrefsManager.write(PrefsManager.prof_image, prof_image);

                        PrefsManager.write(PrefsManager.cnic_front, cnic_front);
                        PrefsManager.write(PrefsManager.cnic_back, cnic_back);
                        PrefsManager.write(PrefsManager.income, income);

//                        JSONArray ar1aaa = js.getJSONArray("salary");
//
//                        for (int ia = 0; ia < ar1aaa.length(); ia++) {
//
//                            JSONObject jsa = ar1aaa.getJSONObject(ia);
//
//                            String sal_amount = jsa.getString("sal_amount");
//
//                            NumberFormat formatter = new DecimalFormat("#,###");
//                            double myNumber = Double.parseDouble(sal_amount);
//                            String formattedNumber = formatter.format(myNumber);
//                            employeeDetailSalaryET.setText("Rs. " + formattedNumber);
//
//
//
//                        }


                        JSONArray ar2 = js.getJSONArray("accounts");

                        for (int iaa = 0; iaa < ar2.length(); iaa++) {

                            PrefsManager.write(PrefsManager.IsAccount, "true");

                            JSONObject jsaa = ar2.getJSONObject(iaa);

                            String acc_id = jsaa.getString("acc_id");
                            String ac_bank_name = jsaa.getString("ac_bank_name");
                            String ac_bank_code = jsaa.getString("ac_bank_code");
                            String ac_title = jsaa.getString("ac_title");
                            String ac_number = jsaa.getString("ac_number");
                            String ac_status = jsaa.getString("ac_status");


                            PrefsManager.write(PrefsManager.ac_number, ac_number);
                            PrefsManager.write(PrefsManager.ac_bank_name, ac_bank_name);
                            PrefsManager.write(PrefsManager.ac_title, ac_title);

                            InfoMainFrag.acountNoTV.setText("A/C " + PrefsManager.read(PrefsManager.ac_number, ""));


                        }


                        if (prof_name.equals("null") || prof_name.equals("")) {
                            nav_FullName.setVisibility(View.GONE);
                        } else {
                            nav_FullName.setText(prof_name);
                        }


                        // nav_Number.setText(PrefsManager.read(PrefsManager.USERPONENUMBER, ""));

                        nav_Number.setText(js.getString("org_reg_id"));


                        if (prof_image.equals("") || prof_image.equals("null")) {
                        } else {
                            Picasso.with(this).load(prof_image)
                                    .placeholder(R.drawable.loading)
                                    .error(R.drawable.loading)
                                    .into(nav_ProfileImage);


                        }


                        JSONArray ar1 = js.getJSONArray("interests");


//                        if (pofileStatus.equals("1")) {
//                            verifyTickIV.setImageResource(R.drawable.cancel_red);
//                            nav_Verify_Step_IV.setImageResource(R.drawable.step_two);
//                        } else if (pofileStatus.equals("2")) {
//                            verifyTickIV.setImageResource(R.drawable.cancel_red);
//                            nav_Verify_Step_IV.setImageResource(R.drawable.step_three);
//                        } else if (pofileStatus.equals("3")) {
//                            verifyTickIV.setImageResource(R.drawable.cancel_red);
//                            nav_Verify_Step_IV.setImageResource(R.drawable.step_four);
//                        } else if (pofileStatus.equals("4")) {
//                            verifyTickIV.setImageResource(R.drawable.verify);
//                            nav_Verify_Step_IV.setImageResource(R.drawable.step_five);
//                        } else {
//                            verifyTickIV.setImageResource(R.drawable.cancel_red);
//                            nav_Verify_Step_IV.setImageResource(R.drawable.step_one);
//                        }


                    }


                } else {
                    dialog.dismiss();
                    String message = res.getString("message");
                    Utilss.showErrorDialog(MainActivity.this, message);
                }
            }

            else if (process.equals("notification_res")) {
                Log.e("notification_res", res.toString());
                try {
                    if (res.getString("rescode").equals("1")) {
                        dialog.dismiss();


                        JSONArray ar = res.getJSONArray("data");

                        for (int i = 0; i < ar.length(); i++) {

                            JSONObject js = ar.getJSONObject(i);

                            String status = js.getString("notify_status");
                            if (status.equals("4")) {
                                toolbarNotificationCounter.setVisibility(View.VISIBLE);

                                count++;
                                String c = String.valueOf(count);
                                toolbarNotificationCounter.setText(c);

                            }


                        }


                    }


                } catch (JSONException e) {
                    e.printStackTrace();
                }


            }


            else if (process.equals("advance_sal_res")) {
                Log.e("advance_sal_res", res.toString());

                try {
                    if (res.getString("rescode").equals("1")) {
                        dialog.dismiss();


                        JSONArray ar = res.getJSONArray("data");

                        for (int i = 0; i < ar.length(); i++) {

                            JSONObject js = ar.getJSONObject(i);

                            String status = js.getString("as_status");
                            if (status.equals("4")) {
                                approvalRequestCounterTV.setVisibility(View.VISIBLE);

                                approavlRequestCount++;
                                String c = String.valueOf(approavlRequestCount);
                                approvalRequestCounterTV.setText(c);

                                PrefsManager.write(PrefsManager.approvalRequestCounter, c);

                            } else {
                                approvalRequestCounterTV.setVisibility(View.GONE);
                            }


                        }


                    }


                } catch (JSONException e) {
                    e.printStackTrace();
                }


            }


        } catch (JSONException e) {
            dialog.dismiss();
            e.printStackTrace();
        }
    }


    @Override
    public void onFailure(String errorMessage, String process) {
        dialog.dismiss();
        String msg = errorMessage.toString();
        Utilss.showErrorDialog(MainActivity.this, msg);


    }


    private void setFragment() {

        // create a FragmentManager
        FragmentManager fm = getFragmentManager();
        // create a FragmentTransaction to begin the transaction and replace the Fragment
        FragmentTransaction fragmentTransaction = fm.beginTransaction();
        // replace the FrameLayout with new Fragment
        fragmentTransaction.replace(R.id.fragment_place, new InfoMainFrag());
        fragmentTransaction.commit(); // save the changes

        fragmentChange(1);
    }

    private void fragmentChange(Integer fragment) {

        if (fragment == 1) {

            homeImageView.setImageResource(R.drawable.home_bottom_orange);


            statmentImageView.setImageResource(R.drawable.statment_bottom_white);

            contactImageView.setImageResource(R.drawable.contact_us_bottom_white);


            homeCircleImageView.setVisibility(View.VISIBLE);
            statementCircleImageView.setVisibility(View.GONE);
            contactCircleImageView.setVisibility(View.GONE);


        } else if (fragment == 2) {

            homeImageView.setImageResource(R.drawable.home_bottom_white);


            statmentImageView.setImageResource(R.drawable.statment_bottom_orange);

            contactImageView.setImageResource(R.drawable.contact_us_bottom_white);


            homeCircleImageView.setVisibility(View.GONE);
            statementCircleImageView.setVisibility(View.VISIBLE);
            contactCircleImageView.setVisibility(View.GONE);


        } else if (fragment == 3) {

            homeImageView.setImageResource(R.drawable.home_bottom_white);


            statmentImageView.setImageResource(R.drawable.statment_bottom_white);

            contactImageView.setImageResource(R.drawable.contact_us_bottom_orange);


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


            if (id == R.id.homeLayout) {

                fragment = new InfoMainFrag();
                // create a FragmentManager
                FragmentManager fm = getFragmentManager();
                // create a FragmentTransaction to begin the transaction and replace the Fragment
                FragmentTransaction fragmentTransaction = fm.beginTransaction();
                // replace the FrameLayout with new Fragment
                fragmentTransaction.replace(R.id.fragment_place, fragment);
                fragmentTransaction.commit(); // save the changes

                fragmentChange(1);

            } else if (id == R.id.statmentLayout) {

                fragment = new StatementFrag();
                // create a FragmentManager
                FragmentManager fm = getFragmentManager();
                // create a FragmentTransaction to begin the transaction and replace the Fragment
                FragmentTransaction fragmentTransaction = fm.beginTransaction();
                // replace the FrameLayout with new Fragment
                fragmentTransaction.replace(R.id.fragment_place, fragment);
                fragmentTransaction.commit(); // save the changes


                fragmentChange(2);


            } else if (id == R.id.contactLayout) {

                fragment = new ContactUsFrag();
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


    public void showSettingDialog() {
        BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(MainActivity.this, R.style.BottomSheetDialogTheme);

        View bottomSheetView = LayoutInflater.from(MainActivity.this).inflate(R.layout.layout_appsetting_bottom_sheet, null, false);


        TextView fingerPrintSettingTV = (TextView) bottomSheetView.findViewById(R.id.fingerPrintSettingTV);
        fingerPrintSettingTV.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                bottomSheetDialog.dismiss();

                Intent memIntent = new Intent(MainActivity.this, FingerPrintSettingActivity.class);
                startActivity(memIntent);

            }
        });

        TextView notificationSettingTV = (TextView) bottomSheetView.findViewById(R.id.notificationSettingTV);
        notificationSettingTV.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                bottomSheetDialog.dismiss();
                Intent intent = new Intent();
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                    intent.setAction(Settings.ACTION_APP_NOTIFICATION_SETTINGS);
                    intent.putExtra(Settings.EXTRA_APP_PACKAGE, MainActivity.this.getPackageName());
                } else if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
                    intent.setAction("android.settings.APP_NOTIFICATION_SETTINGS");
                    intent.putExtra("app_package", MainActivity.this.getPackageName());
                    intent.putExtra("app_uid", MainActivity.this.getApplicationInfo().uid);
                } else {
                    intent.setAction(Settings.ACTION_APPLICATION_DETAILS_SETTINGS);
                    intent.addCategory(Intent.CATEGORY_DEFAULT);
                    intent.setData(Uri.parse("package:" + MainActivity.this.getPackageName()));
                }
                startActivity(intent);
            }
        });

        TextView appUpdateTV = (TextView) bottomSheetView.findViewById(R.id.appUpdateTV);
        appUpdateTV.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                bottomSheetDialog.dismiss();
                showFeatureComingDialog();
            }
        });

        TextView rateUsTV = (TextView) bottomSheetView.findViewById(R.id.rateUsTV);
        rateUsTV.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                bottomSheetDialog.dismiss();
                showFeatureComingDialog();
                //rateUs();
            }
        });


        TextView shareTV = (TextView) bottomSheetView.findViewById(R.id.shareTV);
        shareTV.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                bottomSheetDialog.dismiss();
                Intent sendIntent = new Intent();
                sendIntent.setAction(Intent.ACTION_SEND);
                sendIntent.putExtra(Intent.EXTRA_TEXT, "https://play.google.com/store/apps/details?id=com.syntecx.pooledin");
                sendIntent.setType("text/plain");
                startActivity(sendIntent);
            }
        });


        bottomSheetView.findViewById(R.id.okBtn).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                bottomSheetDialog.dismiss();

            }
        });

        bottomSheetDialog.setContentView(bottomSheetView);
        bottomSheetDialog.show();
    }

    public void rateUs() {
        try {
            startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("market://details?id=" + getPackageName())));
        } catch (ActivityNotFoundException e) {
            startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("https://play.google.com/store/apps/details?id=" + getPackageName())));
        }
    }


    public void showFeatureComingDialog() {

        BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(MainActivity.this, R.style.BottomSheetDialogTheme);

        View bottomSheetView = LayoutInflater.from(MainActivity.this).inflate(R.layout.layout_feature_coming_bottom_sheet, null, false);


        Button settingBtn = (Button) bottomSheetView.findViewById(R.id.settingBtn);
        settingBtn.setVisibility(View.VISIBLE);
        settingBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                bottomSheetDialog.dismiss();
            }
        });


        ImageView okBtn = (ImageView) bottomSheetView.findViewById(R.id.okBtn);
        okBtn.setVisibility(View.VISIBLE);
        okBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                bottomSheetDialog.dismiss();
            }
        });


        bottomSheetDialog.setContentView(bottomSheetView);
        bottomSheetDialog.setCancelable(false);
        bottomSheetDialog.show();
    }


    private void logout() {


        dialog.show();

        Map<String, String> item = new HashMap<>();
        // the POST parameters:
        item.put("process", "USER_LOGOUT");
        item.put("user_id", PrefsManager.read(PrefsManager.USERID, ""));
        item.put("user_msisdn", PrefsManager.read(PrefsManager.USERPONENUMBER, ""));
        item.put("plattype", Constant.plattype);
        item.put("user_cnic", PrefsManager.read(PrefsManager.USERCNIC, ""));


        new NetworkManager(MainActivity.this, MainActivity.this, "logout_res", Constant.HomeUrl, item, PrefsManager.read(PrefsManager.USERTOKEN, ""));

    }

    private void userProfile() {

        //dialog.show();

        Map<String, String> item = new HashMap<>();
        // the POST parameters:

        item.put("process", "VIEW_USER_PROFILE");
        item.put("user_id", PrefsManager.read(PrefsManager.USERID, ""));
        item.put("plattype", Constant.plattype);
        item.put("user_cnic", PrefsManager.read(PrefsManager.USERCNIC, ""));
        item.put("org_reg_id", PrefsManager.read(PrefsManager.org_reg_id, ""));


        new NetworkManager(MainActivity.this, MainActivity.this, "profile_res", Constant.HomeUrl, item, PrefsManager.read(PrefsManager.USERTOKEN, ""));

    }


    private void getNotificationList() {


        Map<String, String> item = new HashMap<>();
        item.put("process", "LIST_NOTIFICATION");
        item.put("user_id", PrefsManager.read(PrefsManager.USERID, ""));
        item.put("plattype", Constant.plattype);
        item.put("org_id", PrefsManager.read(PrefsManager.org_id, ""));

        new NetworkManager(MainActivity.this, MainActivity.this, "notification_res", Constant.HomeUrl, item, PrefsManager.read(PrefsManager.USERTOKEN, ""));
    }

    private void getApprovalList() {


        Map<String, String> item = new HashMap<>();
        item.put("process", "ADV_SAL_LIST");
        item.put("user_id", PrefsManager.read(PrefsManager.USERID, ""));
        item.put("plattype", Constant.plattype);
        item.put("org_id", PrefsManager.read(PrefsManager.org_id, ""));
        item.put("my_members", "1");

        new NetworkManager(MainActivity.this, MainActivity.this, "advance_sal_res", Constant.HomeUrl, item, PrefsManager.read(PrefsManager.USERTOKEN, ""));
    }


}

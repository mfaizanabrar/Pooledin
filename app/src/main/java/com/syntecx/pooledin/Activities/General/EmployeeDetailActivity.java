package com.syntecx.pooledin.Activities.General;

import android.annotation.SuppressLint;
import android.app.ProgressDialog;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;

import com.syntecx.pooledin.Activities.General.Register.LoginVerifyActivity;
import com.syntecx.pooledin.Activities.General.Register.VerifyPinActivity;
import com.syntecx.pooledin.Activities.IntroSlider.IntroSliderActivity;
import com.syntecx.pooledin.Network.NetworkManager;
import com.syntecx.pooledin.Network.ResponseListner;
import com.syntecx.pooledin.R;
import com.syntecx.pooledin.Utils.Constant;
import com.syntecx.pooledin.Utils.Utilss;
import com.tooltip.Tooltip;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;

import androidx.appcompat.app.AppCompatActivity;

public class EmployeeDetailActivity extends AppCompatActivity implements ResponseListner {

    ImageView backArrow;
    EditText orgNameET, cityET, contactPersonET, contactNumberET, noOfEmployeeET;
    Button submitBtn;

    private ProgressDialog dialog;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_employee_detail);

        backArrow = (ImageView) findViewById(R.id.backArrow);
        backArrow.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
                finish();
            }
        });


        dialog = new ProgressDialog(EmployeeDetailActivity.this, R.style.MyTheme2);
        dialog.setCancelable(false);
        dialog.setProgressStyle(android.R.style.Widget_ProgressBar_Small);

        orgNameET = (EditText) findViewById(R.id.orgNameET);
        cityET = (EditText) findViewById(R.id.cityET);
        contactPersonET = (EditText) findViewById(R.id.contactPersonET);
        contactNumberET = (EditText) findViewById(R.id.contactNumberET);
        noOfEmployeeET = (EditText) findViewById(R.id.noOfEmployeeET);


        submitBtn = (Button) findViewById(R.id.submitBtn);
        submitBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (orgNameET.getText().toString().equals("")) {
                    Tooltip tooltip = new Tooltip.Builder(orgNameET)
                            .setText("Organization Name is *mandatory!")
                            .setBackgroundColor(Color.parseColor("#E50027"))
                            .setTextColor(Color.parseColor("#FFFFFF"))
                            .setCornerRadius(8f)
                            .setDismissOnClick(true)
                            .setCancelable(true)
                            .setGravity(Gravity.BOTTOM)
                            .show();
                } else if (cityET.getText().toString().equals("")) {
                    Tooltip tooltip = new Tooltip.Builder(cityET)
                            .setText("City is *mandatory!")
                            .setBackgroundColor(Color.parseColor("#E50027"))
                            .setTextColor(Color.parseColor("#FFFFFF"))
                            .setCornerRadius(8f)
                            .setDismissOnClick(true)
                            .setCancelable(true)
                            .setGravity(Gravity.BOTTOM)
                            .show();
                } else if (contactPersonET.getText().toString().equals("")) {
                    Tooltip tooltip = new Tooltip.Builder(contactPersonET)
                            .setText("Contact Person is *mandatory!")
                            .setBackgroundColor(Color.parseColor("#E50027"))
                            .setTextColor(Color.parseColor("#FFFFFF"))
                            .setCornerRadius(8f)
                            .setDismissOnClick(true)
                            .setCancelable(true)
                            .setGravity(Gravity.BOTTOM)
                            .show();
                } else if (contactNumberET.getText().toString().equals("")) {
                    Tooltip tooltip = new Tooltip.Builder(contactNumberET)
                            .setText("Contact Number is *mandatory!")
                            .setBackgroundColor(Color.parseColor("#E50027"))
                            .setTextColor(Color.parseColor("#FFFFFF"))
                            .setCornerRadius(8f)
                            .setDismissOnClick(true)
                            .setCancelable(true)
                            .setGravity(Gravity.BOTTOM)
                            .show();
                } else if (contactNumberET.getText().toString().length() < 10) {

                    Tooltip tooltip = new Tooltip.Builder(contactNumberET)
                            .setText("Enter Valid Number!")
                            .setBackgroundColor(Color.parseColor("#E50027"))
                            .setTextColor(Color.parseColor("#FFFFFF"))
                            .setCornerRadius(8f)
                            .setDismissOnClick(true)
                            .setCancelable(true)
                            .setGravity(Gravity.BOTTOM)
                            .show();
                } else if (noOfEmployeeET.getText().toString().equals("")) {
                    Tooltip tooltip = new Tooltip.Builder(noOfEmployeeET)
                            .setText("No of Employee is *mandatory!")
                            .setBackgroundColor(Color.parseColor("#E50027"))
                            .setTextColor(Color.parseColor("#FFFFFF"))
                            .setCornerRadius(8f)
                            .setDismissOnClick(true)
                            .setCancelable(true)
                            .setGravity(Gravity.BOTTOM)
                            .show();
                } else {
                    if (Utilss.IsInternetAvailable(EmployeeDetailActivity.this)) {
                        submitInfo();
                    } else {
                        Utilss.showNoInternetDialog(EmployeeDetailActivity.this);
                    }
                }
            }
        });


        if (noOfEmployeeET.getText().toString().length() > 1)     //size as per your requirement
        {
            submitBtn.setTextColor(Color.parseColor("#FFFFFF"));
            submitBtn.setEnabled(true);

        } else {
            submitBtn.setTextColor(Color.parseColor("#aeadad"));
            submitBtn.setEnabled(false);
        }


        noOfEmployeeET.addTextChangedListener(new TextWatcher() {
            int len = 0;

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                // TODO Auto-generated method stub

                String str = noOfEmployeeET.getText().toString();


                if (noOfEmployeeET.getText().toString().length() >= 1)     //size as per your requirement
                {
                    submitBtn.setTextColor(Color.parseColor("#FFFFFF"));
                    submitBtn.setEnabled(true);

                } else {
                    submitBtn.setTextColor(Color.parseColor("#aeadad"));
                    submitBtn.setEnabled(false);
                }

            }

            @Override
            public void afterTextChanged(Editable s) {

            }

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count,
                                          int after) {
                // TODO Auto-generated method stub
                String str = noOfEmployeeET.getText().toString();
                len = str.length();

            }


        });

    }


    private void submitInfo() {

        dialog.show();

        Map<String, String> item = new HashMap<>();
        // the POST parameters:
        item.put("process", "ADD_ORG_META");
        item.put("user_id", "");
        item.put("plattype", Constant.plattype);
        item.put("meta_name", orgNameET.getText().toString());
        item.put("meta_city", cityET.getText().toString());
        item.put("meta_emp_count", noOfEmployeeET.getText().toString());
        item.put("meta_focal_name", contactPersonET.getText().toString());
        item.put("meta_focal_msisdn", contactNumberET.getText().toString());

        new NetworkManager(EmployeeDetailActivity.this, EmployeeDetailActivity.this, "1", Constant.HomeUrl, item, "");

    }


    @SuppressLint("ResourceAsColor")
    @Override
    public void onSuccess(JSONObject res, String process) {
        Log.e("EmployeeDetailAccRes", res.toString());
        dialog.dismiss();

        try {
            //Submit Info
            if (process.equals("1")) {
                if (res.getString("rescode").equals("1")) {

                    String message = res.getString("message");
                    Utilss.showSuccessToast(message);

                    new Handler().postDelayed(new Runnable() {
                        @Override
                        public void run() {
                            Intent loginIntent = new Intent(EmployeeDetailActivity.this, IntroSliderActivity.class);
                            startActivity(loginIntent);
                            finish();
                        }
                    }, 1000);

                } else {
                    dialog.dismiss();
                    String message = res.getString("message");
                    Utilss.showErrorDialog(EmployeeDetailActivity.this, message);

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
        Utilss.showErrorDialog(EmployeeDetailActivity.this, msg);

    }
}

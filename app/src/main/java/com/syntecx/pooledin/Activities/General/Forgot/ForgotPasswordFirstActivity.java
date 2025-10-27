package com.syntecx.pooledin.Activities.General.Forgot;

import android.annotation.SuppressLint;
import android.app.ProgressDialog;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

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

public class ForgotPasswordFirstActivity extends AppCompatActivity implements ResponseListner {

    EditText numberET;
    Button nextBtn;


    private ProgressDialog dialog;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_forgot_password_first);

        dialog = new ProgressDialog(ForgotPasswordFirstActivity.this, R.style.MyTheme2);
        dialog.setCancelable(false);
        dialog.setProgressStyle(android.R.style.Widget_ProgressBar_Small);


        numberET = (EditText) findViewById(R.id.numberET);


        nextBtn = (Button) findViewById(R.id.nextBtn);
        nextBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (numberET.getText().toString().equals("")) {
                    Tooltip tooltip = new Tooltip.Builder(numberET)
                            .setText("Please enter correct phone number")
                            .setBackgroundColor(Color.parseColor("#E50027"))
                            .setTextColor(Color.parseColor("#FFFFFF"))
                            .setCornerRadius(8f)
                            .setDismissOnClick(true)
                            .setCancelable(true)
                            .setGravity(Gravity.BOTTOM)
                            .show();
                } else {

                    if (Utilss.IsInternetAvailable(ForgotPasswordFirstActivity.this)) {

                        forgotPassword();

                    } else {
                        Utilss.showNoInternetDialog(ForgotPasswordFirstActivity.this);
                    }


                }
            }
        });


        if (numberET.getText().toString().length() > 1)     //size as per your requirement
        {
            nextBtn.setTextColor(Color.parseColor("#FFFFFF"));
            nextBtn.setEnabled(true);

        } else {
            nextBtn.setTextColor(Color.parseColor("#aeadad"));
            nextBtn.setEnabled(false);
        }


        numberET.addTextChangedListener(new TextWatcher() {

            public void onTextChanged(CharSequence s, int start, int before, int count) {
                // TODO Auto-generated method stub
                if (numberET.getText().toString().length() == 10)     //size as per your requirement
                {

                    Utilss.hideKeyboard(ForgotPasswordFirstActivity.this);

                    nextBtn.setTextColor(Color.parseColor("#FFFFFF"));
                    nextBtn.setEnabled(true);
                } else {
                    nextBtn.setTextColor(Color.parseColor("#aeadad"));
                    nextBtn.setEnabled(false);
                }
            }

            public void beforeTextChanged(CharSequence s, int start,
                                          int count, int after) {
                // TODO Auto-generated method stub

            }

            public void afterTextChanged(Editable s) {
                // TODO Auto-generated method stub
            }

        });


    }


    private void forgotPassword() {

        String number = "+92" + numberET.getText().toString();

        dialog.show();

        Map<String, String> item = new HashMap<>();
        // the POST parameters:
        item.put("process", "FORGOT_PASSWORD");
        item.put("user_msisdn", number);
        item.put("plattype", Constant.plattype);

        new NetworkManager(ForgotPasswordFirstActivity.this, ForgotPasswordFirstActivity.this, "1", Constant.HomeUrl, item, "");

    }


    @SuppressLint("ResourceAsColor")
    @Override
    public void onSuccess(JSONObject res, String process) {
        Log.e("ForgotResponse", res.toString());
        dialog.dismiss();

        try {
            if (process.equals("1")) {
                if (res.getString("rescode").equals("1")) {

                    String data = res.getString("data");

                    String message = res.getString("message");
                    Utilss.showSuccessToast(message);


                    String number = "+92" + numberET.getText().toString();

                    Intent loginVerifyIntent = new Intent(ForgotPasswordFirstActivity.this, ForgotVerifyPinActivity.class);
                    loginVerifyIntent.putExtra("number", number);
                    startActivity(loginVerifyIntent);
                    finish();

                } else {
                    dialog.dismiss();
                    String message = res.getString("message");
                    Utilss.showErrorDialog(ForgotPasswordFirstActivity.this, message);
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
        Utilss.showErrorDialog(ForgotPasswordFirstActivity.this, msg);

    }


}

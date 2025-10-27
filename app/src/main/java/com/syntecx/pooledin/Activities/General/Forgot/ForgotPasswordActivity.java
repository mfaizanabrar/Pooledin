package com.syntecx.pooledin.Activities.General.Forgot;

import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.util.Log;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import com.syntecx.pooledin.Activities.General.Login.FirstActivity;
import com.syntecx.pooledin.Activities.General.Register.VerifyPinActivity;
import com.syntecx.pooledin.Activities.IntroSlider.IntroSliderActivity;
import com.syntecx.pooledin.Network.NetworkManager;
import com.syntecx.pooledin.Network.ResponseListner;
import com.syntecx.pooledin.Pref.PrefsManager;
import com.syntecx.pooledin.R;
import com.syntecx.pooledin.Utils.Constant;
import com.syntecx.pooledin.Utils.Utilss;
import com.tooltip.Tooltip;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;

public class ForgotPasswordActivity extends AppCompatActivity implements ResponseListner {


    Button loginBtn;

    EditText numberOneET, numberTwoET, numberThreeET, numberFourET;

    String code;
    private ProgressDialog dialog;

    String number;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_forgot_password);


        Intent intent = getIntent();
        number = intent.getStringExtra("number");


        dialog = new ProgressDialog(ForgotPasswordActivity.this, R.style.MyTheme2);
        dialog.setCancelable(false);
        dialog.setProgressStyle(android.R.style.Widget_ProgressBar_Small);

        numberOneET = (EditText) findViewById(R.id.numberOneET);
        numberTwoET = (EditText) findViewById(R.id.numberTwoET);
        numberThreeET = (EditText) findViewById(R.id.numberThreeET);
        numberFourET = (EditText) findViewById(R.id.numberFourET);


        numberOneET.addTextChangedListener(new TextWatcher() {

            public void onTextChanged(CharSequence s, int start, int before, int count) {
                // TODO Auto-generated method stub
                if (numberOneET.getText().toString().length() == 1)     //size as per your requirement
                {
                    numberOneET.setBackgroundResource(R.drawable.rectangular_textview_shape);
                    numberTwoET.requestFocus();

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


        numberTwoET.addTextChangedListener(new TextWatcher() {

            public void onTextChanged(CharSequence s, int start, int before, int count) {
                // TODO Auto-generated method stub
                if (numberTwoET.getText().toString().length() == 1)     //size as per your requirement
                {
                    numberTwoET.setBackgroundResource(R.drawable.rectangular_textview_shape);
                    numberThreeET.requestFocus();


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


        numberThreeET.addTextChangedListener(new TextWatcher() {

            public void onTextChanged(CharSequence s, int start, int before, int count) {
                // TODO Auto-generated method stub
                if (numberThreeET.getText().toString().length() == 1)     //size as per your requirement
                {
                    numberThreeET.setBackgroundResource(R.drawable.rectangular_textview_shape);
                    numberFourET.requestFocus();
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


        numberFourET.addTextChangedListener(new TextWatcher() {

            public void onTextChanged(CharSequence s, int start, int before, int count) {
                // TODO Auto-generated method stub
                if (numberFourET.getText().toString().length() == 1)     //size as per your requirement
                {
                    code = numberOneET.getText().toString() + numberTwoET.getText().toString()
                            + numberThreeET.getText().toString() + numberFourET.getText().toString();
                    numberFourET.setBackgroundResource(R.drawable.rectangular_textview_shape);

                    Utilss.hideKeyboard(ForgotPasswordActivity.this);

                    loginBtn.setTextColor(Color.parseColor("#FFFFFF"));
                    loginBtn.setEnabled(true);

                    PrefsManager.write(PrefsManager.ISSLIDER, "true");

                    loginUser();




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


        loginBtn = (Button) findViewById(R.id.loginBtn);
        loginBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (numberOneET.getText().toString().equals("")) {
                    Tooltip tooltip = new Tooltip.Builder(numberOneET)
                            .setText("Please enter PIN")
                            .setBackgroundColor(Color.parseColor("#E50027"))
                            .setTextColor(Color.parseColor("#FFFFFF"))
                            .setCornerRadius(8f)
                            .setDismissOnClick(true)
                            .setCancelable(true)
                            .setGravity(Gravity.BOTTOM)
                            .show();
                } else if (numberTwoET.getText().toString().equals("")) {
                    Tooltip tooltip = new Tooltip.Builder(numberTwoET)
                            .setText("Please enter PIN")
                            .setBackgroundColor(Color.parseColor("#E50027"))
                            .setTextColor(Color.parseColor("#FFFFFF"))
                            .setCornerRadius(8f)
                            .setDismissOnClick(true)
                            .setCancelable(true)
                            .setGravity(Gravity.BOTTOM)
                            .show();
                } else if (numberThreeET.getText().toString().equals("")) {
                    Tooltip tooltip = new Tooltip.Builder(numberThreeET)
                            .setText("Please enter PIN")
                            .setBackgroundColor(Color.parseColor("#E50027"))
                            .setTextColor(Color.parseColor("#FFFFFF"))
                            .setCornerRadius(8f)
                            .setDismissOnClick(true)
                            .setCancelable(true)
                            .setGravity(Gravity.BOTTOM)
                            .show();
                } else if (numberFourET.getText().toString().equals("")) {
                    Tooltip tooltip = new Tooltip.Builder(numberFourET)
                            .setText("Please enter PIN")
                            .setBackgroundColor(Color.parseColor("#E50027"))
                            .setTextColor(Color.parseColor("#FFFFFF"))
                            .setCornerRadius(8f)
                            .setDismissOnClick(true)
                            .setCancelable(true)
                            .setGravity(Gravity.BOTTOM)
                            .show();
                } else {

                    PrefsManager.write(PrefsManager.ISSLIDER, "true");

                    loginUser();

                }
            }
        });



        if (numberFourET.getText().toString().length() == 1)     //size as per your requirement
        {
            loginBtn.setTextColor(Color.parseColor("#FFFFFF"));
            loginBtn.setEnabled(true);

        }else {
            loginBtn.setTextColor(Color.parseColor("#aeadad"));
            loginBtn.setEnabled(false);
        }


    }

    private void loginUser() {
        dialog.show();

        Map<String, String> item = new HashMap<>();

        // the POST parameters:
        item.put("process", "RESET_PASSWORD");
        item.put("user_msisdn", number);
        item.put("new_password", code);
       // item.put("plattype", Constant.plattype);

        new NetworkManager(ForgotPasswordActivity.this, this, "1", Constant.HomeUrl, item, "");

    }

    @Override
    public void onSuccess(JSONObject res, String process) {
        Log.e("ForgotPasswordActivity", res.toString());
        dialog.dismiss();

        if (process.equals("1")) {
            try {
                if (res.getString("rescode").equals("1")) {

                    String message = res.getString("message");

//                    JSONObject obj = res.getJSONObject("data");
//                    String user_id = obj.getString("user_id");
//                    String user_name = obj.getString("user_name");
//                    String user_phone = obj.getString("user_phone");
//                    String session_token = obj.getString("session_token");
//                    String user_full_name = obj.getString("user_full_name");
//                    String is_profile = obj.getString("is_profile");
//
//
//                    PrefsManager.write(PrefsManager.USERID, user_id);
//                    PrefsManager.write(PrefsManager.USERNAME, user_name);
//                    PrefsManager.write(PrefsManager.USERPONENUMBER, user_phone);
//                    PrefsManager.write(PrefsManager.USERTOKEN, session_token);
//                    PrefsManager.write(PrefsManager.USERFULLNAME, user_full_name);
//                    PrefsManager.write(PrefsManager.USERISPROFILE, is_profile);
//
//
//                    if(user_name.equals("")){
//                        Utilss.showSuccessToast("Welcome");
//                    }else {
//                        Utilss.showSuccessToast("Welcome: "+user_name);
//                    }
//
//
//
//                    Intent mainIntent = new Intent(ForgotPasswordActivity.this, MainActivity.class);
//                    startActivity(mainIntent);
//                    finish();



                    LayoutInflater li = LayoutInflater.from(ForgotPasswordActivity.this);
                    View promptsView = li.inflate(R.layout.confirmation_image_dialog, null);

                    final AlertDialog.Builder alertDialogBuilder = new AlertDialog.Builder(
                            ForgotPasswordActivity.this);

                    alertDialogBuilder.setView(promptsView);

                    final AlertDialog alertDialog = alertDialogBuilder.create();

                    final ImageView messageImageView = (ImageView) promptsView.findViewById(R.id.messageImageView);
                    messageImageView.setImageResource(R.drawable.tick);


                    alertDialog.show();


                    new Handler().postDelayed(new Runnable() {
                        @Override
                        public void run() {
                            alertDialog.dismiss();
                            Intent verifyPinIntent = new Intent(ForgotPasswordActivity.this, IntroSliderActivity.class);
                            verifyPinIntent.putExtra("number", number);
                            startActivity(verifyPinIntent);
                            finish();
                        }
                    }, 1500);





                } else {
                    String message = res.getString("message");
                    Utilss.showErrorDialog(ForgotPasswordActivity.this, message);

                    numberOneET.setText("");
                    numberTwoET.setText("");
                    numberThreeET.setText("");
                    numberFourET.setText("");

                    numberOneET.requestFocus();

                }

            } catch (JSONException e) {
                e.printStackTrace();
            }
        }


    }

    @Override
    public void onFailure(String errorMessage, String process) {
        dialog.dismiss();
        String msg = errorMessage.toString();
        Utilss.showErrorDialog(ForgotPasswordActivity.this, msg);

    }
}


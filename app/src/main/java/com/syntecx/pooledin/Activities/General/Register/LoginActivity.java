package com.syntecx.pooledin.Activities.General.Register;

import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import com.syntecx.pooledin.Activities.General.Login.FirstActivity;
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

public class LoginActivity extends AppCompatActivity implements ResponseListner {

    EditText numberET;
    Button nextBtn;


    private ProgressDialog dialog;

    String number;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        dialog = new ProgressDialog(LoginActivity.this, R.style.MyTheme2);
        dialog.setCancelable(false);
        dialog.setProgressStyle(android.R.style.Widget_ProgressBar_Small);

        Intent intent = getIntent();
        number = intent.getStringExtra("number");


        numberET = (EditText) findViewById(R.id.numberET);
        numberET.setText(number);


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
                    if (Utilss.IsInternetAvailable(LoginActivity.this)) {
                        loginUser();
                    } else {
                        Utilss.showNoInternetDialog(LoginActivity.this);
                    }


                }
            }
        });


        numberET.addTextChangedListener(new TextWatcher() {

            public void onTextChanged(CharSequence s, int start, int before, int count) {
                // TODO Auto-generated method stub
                if (numberET.getText().toString().length() == 10)     //size as per your requirement
                {

                    Utilss.hideKeyboard(LoginActivity.this);
                    loginUser();

                    nextBtn.setTextColor(Color.parseColor("#FFFFFF"));
                    nextBtn.setEnabled(true);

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


        if (numberET.getText().toString().length() == 1)     //size as per your requirement
        {
            nextBtn.setTextColor(Color.parseColor("#FFFFFF"));
            nextBtn.setEnabled(true);

        } else {
            nextBtn.setTextColor(Color.parseColor("#aeadad"));
            nextBtn.setEnabled(false);
        }

        loginUser();


    }


    private void loginUser() {

        String number = "+92" + numberET.getText().toString();

        dialog.show();

        Map<String, String> item = new HashMap<>();
        // the POST parameters:
        item.put("process", "SIGN_UP");
        item.put("user_msisdn", number);

        new NetworkManager(LoginActivity.this, LoginActivity.this, "1", Constant.HomeUrl, item, "");

    }


    @SuppressLint("ResourceAsColor")
    @Override
    public void onSuccess(JSONObject res, String process) {
        Log.e("LoginResponse", res.toString());
        dialog.dismiss();

        try {
            if (process.equals("1")) {
                if (res.getString("rescode").equals("1")) {

                    String data = res.getString("data");

                    String message = res.getString("message");
                    // Utilss.showSuccessToast(message);


                    LayoutInflater li = LayoutInflater.from(LoginActivity.this);
                    View promptsView = li.inflate(R.layout.confirmation_image_dialog, null);

                    final AlertDialog.Builder alertDialogBuilder = new AlertDialog.Builder(
                            LoginActivity.this);

                    alertDialogBuilder.setView(promptsView);

                    final AlertDialog alertDialog = alertDialogBuilder.create();

                    final ImageView messageImageView = (ImageView) promptsView.findViewById(R.id.messageImageView);
                    messageImageView.setImageResource(R.drawable.code_send);


                    alertDialog.show();


                    new Handler().postDelayed(new Runnable() {
                        @Override
                        public void run() {
                            alertDialog.dismiss();

                            String number = "+92" + numberET.getText().toString();

                            Intent loginVerifyIntent = new Intent(LoginActivity.this, LoginVerifyActivity.class);
                            loginVerifyIntent.putExtra("number", number);
                            startActivity(loginVerifyIntent);
                            finish();
                        }
                    }, 1500);


                } else {
                    dialog.dismiss();
                    String message = res.getString("message");
                    Utilss.showErrorDialog(LoginActivity.this, message);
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
        Utilss.showErrorDialog(LoginActivity.this, msg);

    }


}

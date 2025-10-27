package com.syntecx.pooledin.Activities.General;

import android.annotation.SuppressLint;
import android.app.ProgressDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import com.squareup.picasso.Picasso;
import com.syntecx.pooledin.Activities.General.Login.FirstActivity;
import com.syntecx.pooledin.Activities.General.Register.LoginActivity;
import com.syntecx.pooledin.Activities.General.Register.LoginVerifyActivity;
import com.syntecx.pooledin.Network.NetworkManager;
import com.syntecx.pooledin.Network.ResponseListner;
import com.syntecx.pooledin.Pref.PrefsManager;
import com.syntecx.pooledin.R;
import com.syntecx.pooledin.Utils.Constant;
import com.syntecx.pooledin.Utils.Utilss;
import com.tooltip.Tooltip;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import androidx.appcompat.app.AppCompatActivity;

public class PooledInAccountActivity extends AppCompatActivity implements ResponseListner {

    ImageView infoImageView, backArrow;

    EditText employeeIdET, cnicET, firstNameET, lastNameET, numberET, emailAddressET;
    TextView termsConditionTV, employeeDetailTV;
    Button activateBtn;
    CheckBox check;

    private ProgressDialog dialog;

    String userId, userToken;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pooled_in_account);


        backArrow = (ImageView) findViewById(R.id.backArrow);
        backArrow.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
                finish();
            }
        });


        dialog = new ProgressDialog(PooledInAccountActivity.this, R.style.MyTheme2);
        dialog.setCancelable(false);
        dialog.setProgressStyle(android.R.style.Widget_ProgressBar_Small);


        infoImageView = (ImageView) findViewById(R.id.infoImageView);
        infoImageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Tooltip tooltip = new Tooltip.Builder(infoImageView)
                        .setText("You should get this reference from current employer if they are already enrolled to the PooledIn service")
                        .setBackgroundColor(Color.parseColor("#ffa300"))
                        .setTextColor(Color.parseColor("#FFFFFF"))
                        .setCornerRadius(8f)
                        .setDismissOnClick(true)
                        .setCancelable(true)
                        .setGravity(Gravity.BOTTOM)
                        .show();
            }
        });


        employeeIdET = (EditText) findViewById(R.id.employeeIdET);
       // employeeIdET.setText("PLDARB26FF");

        cnicET = (EditText) findViewById(R.id.cnicET);
        firstNameET = (EditText) findViewById(R.id.firstNameET);
        lastNameET = (EditText) findViewById(R.id.lastNameET);
        numberET = (EditText) findViewById(R.id.numberET);
        emailAddressET = (EditText) findViewById(R.id.emailAddressET);

        termsConditionTV = (TextView) findViewById(R.id.termsConditionTV);
        employeeDetailTV = (TextView) findViewById(R.id.employeeDetailTV);

        cnicET.addTextChangedListener(new TextWatcher() {
            int len = 0;

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                // TODO Auto-generated method stub

                String str = cnicET.getText().toString();

                if ((str.length() == 5 && len < str.length()) || (str.length() == 13 && len < str.length())) {
                    //checking length  for backspace.
                    cnicET.append("-");
                }


                if (cnicET.getText().toString().length() == 15)     //size as per your requirement
                {

                    checkCnic();

                    Utilss.hideKeyboard(PooledInAccountActivity.this);

                }

            }

            @Override
            public void afterTextChanged(Editable s) {

            }

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count,
                                          int after) {
                // TODO Auto-generated method stub
                String str = cnicET.getText().toString();
                len = str.length();

            }


        });

        termsConditionTV.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent termIntent = new Intent(PooledInAccountActivity.this, TermsServiceActivity.class);
                startActivity(termIntent);
            }
        });

        employeeDetailTV.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent employeeDetailIntent = new Intent(PooledInAccountActivity.this, EmployeeDetailActivity.class);
                startActivity(employeeDetailIntent);
            }
        });

        activateBtn = (Button) findViewById(R.id.activateBtn);

        activateBtn.setTextColor(Color.parseColor("#aeadad"));
        activateBtn.setEnabled(false);

        check = (CheckBox) findViewById(R.id.check);

//        if (check.isChecked()) {
//            activateBtn.setTextColor(Color.parseColor("#FFFFFF"));
//            activateBtn.setEnabled(true);
//        } else {
//            activateBtn.setTextColor(Color.parseColor("#aeadad"));
//            activateBtn.setEnabled(false);
//        }

//        check.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                if (check.isChecked()) {
//                    activateBtn.setTextColor(Color.parseColor("#FFFFFF"));
//                    activateBtn.setEnabled(true);
//                } else {
//                    activateBtn.setTextColor(Color.parseColor("#aeadad"));
//                    activateBtn.setEnabled(false);
//                }
//            }
//        });


        activateBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (!check.isChecked()) {
                    Utilss.showErrorToast("Kindly Check Terms and Conditions");
                } else if (employeeIdET.getText().toString().equals("")) {

                    Tooltip tooltip = new Tooltip.Builder(employeeIdET)
                            .setText("Employee ID is *mandatory!")
                            .setBackgroundColor(Color.parseColor("#E50027"))
                            .setTextColor(Color.parseColor("#FFFFFF"))
                            .setCornerRadius(8f)
                            .setDismissOnClick(true)
                            .setCancelable(true)
                            .setGravity(Gravity.BOTTOM)
                            .show();
                } else if (cnicET.getText().toString().equals("")) {

                    Tooltip tooltip = new Tooltip.Builder(cnicET)
                            .setText("CNIC is *mandatory!")
                            .setBackgroundColor(Color.parseColor("#E50027"))
                            .setTextColor(Color.parseColor("#FFFFFF"))
                            .setCornerRadius(8f)
                            .setDismissOnClick(true)
                            .setCancelable(true)
                            .setGravity(Gravity.BOTTOM)
                            .show();
                } else if (firstNameET.getText().toString().equals("")) {

                    Tooltip tooltip = new Tooltip.Builder(firstNameET)
                            .setText("First Name is *mandatory!")
                            .setBackgroundColor(Color.parseColor("#E50027"))
                            .setTextColor(Color.parseColor("#FFFFFF"))
                            .setCornerRadius(8f)
                            .setDismissOnClick(true)
                            .setCancelable(true)
                            .setGravity(Gravity.BOTTOM)
                            .show();
                } else if (numberET.getText().toString().equals("")) {

                    Tooltip tooltip = new Tooltip.Builder(numberET)
                            .setText("Number is *mandatory!")
                            .setBackgroundColor(Color.parseColor("#E50027"))
                            .setTextColor(Color.parseColor("#FFFFFF"))
                            .setCornerRadius(8f)
                            .setDismissOnClick(true)
                            .setCancelable(true)
                            .setGravity(Gravity.BOTTOM)
                            .show();
                } else if (emailAddressET.getText().toString().equals("")) {

                    Tooltip tooltip = new Tooltip.Builder(emailAddressET)
                            .setText("Email is *mandatory!")
                            .setBackgroundColor(Color.parseColor("#E50027"))
                            .setTextColor(Color.parseColor("#FFFFFF"))
                            .setCornerRadius(8f)
                            .setDismissOnClick(true)
                            .setCancelable(true)
                            .setGravity(Gravity.BOTTOM)
                            .show();
                } else {

                    String number = numberET.getText().toString();


                    Intent loginVerifyIntent = new Intent(PooledInAccountActivity.this, LoginActivity.class);
                    loginVerifyIntent.putExtra("number", number);
                    startActivity(loginVerifyIntent);
                    finish();

                }

            }
        });


    }


    private void checkCnic() {

        dialog.show();

        Map<String, String> item = new HashMap<>();
        // the POST parameters:
        item.put("process", "VIEW_USER_PROFILE");
        item.put("user_id", "");
        item.put("plattype", Constant.plattype);
        item.put("user_cnic", cnicET.getText().toString());
        item.put("org_reg_id", employeeIdET.getText().toString());

        new NetworkManager(PooledInAccountActivity.this, PooledInAccountActivity.this, "1", Constant.HomeUrl, item, "");

    }


    // Validating Email ID
    private boolean isValidEmailAddress(String emailAddress) {
        String emailRegEx;
        Pattern pattern;
        // Regex for a valid email address
        emailRegEx = "^[A-Za-z0-9._%+\\-]+@[A-Za-z0-9.\\-]+\\.[A-Za-z]{2,4}$";
        // Compare the regex with the email address
        pattern = Pattern.compile(emailRegEx);
        Matcher matcher = pattern.matcher(emailAddress);
        if (!matcher.find()) {
            return false;
        }
        return true;
    }

    @SuppressLint("ResourceAsColor")
    @Override
    public void onSuccess(JSONObject res, String process) {
        Log.e("PooledInAccRes", res.toString());
        dialog.dismiss();

        try {
            //Check Cnic
            if (process.equals("1")) {
                if (res.getString("rescode").equals("1")) {


                    JSONArray ar = res.getJSONArray("data");

                    for (int i = 0; i < ar.length(); i++) {

                        JSONObject js = ar.getJSONObject(i);

                        String user_phone = js.getString("user_phone");
                        String prof_name = js.getString("prof_name");
                        String prof_email = js.getString("prof_email");

                        String number = user_phone.substring(3);


                        TextView addaadaad = (TextView) findViewById(R.id.addaadaad);
                        addaadaad.setText("+92");


                        firstNameET.setEnabled(false);
                        numberET.setEnabled(false);
                        emailAddressET.setEnabled(false);


                        firstNameET.setText(prof_name);
                        numberET.setText(number);


                        emailAddressET.setText(prof_email);


                        activateBtn.setTextColor(Color.parseColor("#FFFFFF"));
                        activateBtn.setEnabled(true);


                    }


                } else {
                    dialog.dismiss();
                    String message = res.getString("message");
                    Utilss.showErrorDialog(PooledInAccountActivity.this, message);


                    activateBtn.setTextColor(Color.parseColor("#aeadad"));
                    activateBtn.setEnabled(false);


                    firstNameET.setEnabled(false);
                    lastNameET.setEnabled(false);
                    numberET.setEnabled(false);
                    emailAddressET.setEnabled(false);

                    employeeIdET.setText("");
                    cnicET.setText("");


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
        Utilss.showErrorDialog(PooledInAccountActivity.this, msg);

    }
}

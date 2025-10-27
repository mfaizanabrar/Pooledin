package com.syntecx.pooledin.Activities.General.Forgot;

import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Color;
import android.os.Bundle;
import android.os.CountDownTimer;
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
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import es.dmoral.toasty.Toasty;

public class ForgotVerifyPinActivity extends AppCompatActivity implements ResponseListner {

    EditText numberOneET, numberTwoET, numberThreeET, numberFourET;

    String code;

    TextView resendCode;


    long MillisecondTime, TimeBuff, UpdateTime = 0L;
    int Seconds, Minutes, MilliSeconds;

    private ProgressDialog dialog;

    Button verifyBtn;


    String number;

//    private static final int REQ_USER_CONSENT = 200;
//    SmsBroadcastReceiver smsBroadcastReceiver;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_forgot_verify_pin);


        Intent intent = getIntent();
        number = intent.getStringExtra("number");

        TextView topTextTv = (TextView) findViewById(R.id.topTextTv);
        topTextTv.setText("Please enter the verification code\nwe sent to your mobile\n" + number);


        dialog = new ProgressDialog(ForgotVerifyPinActivity.this, R.style.MyTheme2);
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


                    Utilss.hideKeyboard(ForgotVerifyPinActivity.this);

                    verifyCode();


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

        resendCode = (TextView) findViewById(R.id.resendCode);
        startTimer();


        verifyBtn = (Button) findViewById(R.id.verifyBtn);
        verifyBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (numberOneET.getText().toString().equals("")) {
                    Tooltip tooltip = new Tooltip.Builder(numberOneET)
                            .setText("Please enter otp code")
                            .setBackgroundColor(Color.parseColor("#E50027"))
                            .setTextColor(Color.parseColor("#FFFFFF"))
                            .setCornerRadius(8f)
                            .setDismissOnClick(true)
                            .setCancelable(true)
                            .setGravity(Gravity.BOTTOM)
                            .show();
                } else if (numberTwoET.getText().toString().equals("")) {
                    Tooltip tooltip = new Tooltip.Builder(numberTwoET)
                            .setText("Please enter otp code")
                            .setBackgroundColor(Color.parseColor("#E50027"))
                            .setTextColor(Color.parseColor("#FFFFFF"))
                            .setCornerRadius(8f)
                            .setDismissOnClick(true)
                            .setCancelable(true)
                            .setGravity(Gravity.BOTTOM)
                            .show();
                } else if (numberThreeET.getText().toString().equals("")) {
                    Tooltip tooltip = new Tooltip.Builder(numberThreeET)
                            .setText("Please enter otp code")
                            .setBackgroundColor(Color.parseColor("#E50027"))
                            .setTextColor(Color.parseColor("#FFFFFF"))
                            .setCornerRadius(8f)
                            .setDismissOnClick(true)
                            .setCancelable(true)
                            .setGravity(Gravity.BOTTOM)
                            .show();
                } else if (numberFourET.getText().toString().equals("")) {
                    Tooltip tooltip = new Tooltip.Builder(numberFourET)
                            .setText("Please enter otp code")
                            .setBackgroundColor(Color.parseColor("#E50027"))
                            .setTextColor(Color.parseColor("#FFFFFF"))
                            .setCornerRadius(8f)
                            .setDismissOnClick(true)
                            .setCancelable(true)
                            .setGravity(Gravity.BOTTOM)
                            .show();
                } else {
                    verifyCode();
                }
            }
        });

      //  startSmsUserConsent();


    }

//    private void startSmsUserConsent() {
//        SmsRetrieverClient client = SmsRetriever.getClient(this);
//        //We can add sender phone number or leave it blank
//        // I'm adding null here
//        client.startSmsUserConsent(null).addOnSuccessListener(new OnSuccessListener<Void>() {
//            @Override
//            public void onSuccess(Void aVoid) {
//                //Toast.makeText(getApplicationContext(), "On Success", Toast.LENGTH_LONG).show();
//            }
//        }).addOnFailureListener(new OnFailureListener() {
//            @Override
//            public void onFailure(@NonNull Exception e) {
//                Toast.makeText(getApplicationContext(), "On OnFailure", Toast.LENGTH_LONG).show();
//            }
//        });
//    }
//
//    @Override
//    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
//        super.onActivityResult(requestCode, resultCode, data);
//        if (requestCode == REQ_USER_CONSENT) {
//            if ((resultCode == RESULT_OK) && (data != null)) {
//                //That gives all message to us.
//                // We need to get the code from inside with regex
//                String message = data.getStringExtra(SmsRetriever.EXTRA_SMS_MESSAGE);
//                //Toast.makeText(getApplicationContext(), message, Toast.LENGTH_LONG).show();
//
//                String input = message;     //input string
//                String lastFourDigits = "";     //substring containing last 4 characters
//
//                if (input.length() > 4) {
//                    lastFourDigits = input.substring(input.length() - 4);
//                } else {
//                    lastFourDigits = input;
//                }
//
//                char ch1 = lastFourDigits.charAt(0);
//                char ch2 = lastFourDigits.charAt(1);
//                char ch3 = lastFourDigits.charAt(2);
//                char ch4 = lastFourDigits.charAt(3);
//
//                String one = String.valueOf(ch1);
//                String two = String.valueOf(ch2);
//                String three = String.valueOf(ch3);
//                String four = String.valueOf(ch4);
//
//                // Utilss.showSuccessToast(one + "  " + two + "  " + three + "  " + four);
//
//                numberOneET.setText(one);
//                numberTwoET.setText(two);
//                numberThreeET.setText(three);
//                numberFourET.setText(four);
//
//                code = one + two + three + four;
//
//                verifyCode();
//
//                getOtpFromMessage(message);
//            }
//        }
//    }
//
//    private void getOtpFromMessage(String message) {
//        // This will match any 6 digit number in the message
//        Pattern pattern = Pattern.compile("(|^)\\d{4}");
//        Matcher matcher = pattern.matcher(message);
//        if (matcher.find()) {
//
//            //otpText.setText(matcher.group(0));
//
//            // Utilss.showErrorDialog(LoginVerifyActivity.this,matcher.group(0));
//        }
//    }
//
//    private void registerBroadcastReceiver() {
//        smsBroadcastReceiver = new SmsBroadcastReceiver();
//        smsBroadcastReceiver.smsBroadcastReceiverListener =
//                new SmsBroadcastReceiver.SmsBroadcastReceiverListener() {
//                    @Override
//                    public void onSuccess(Intent intent) {
//                        startActivityForResult(intent, REQ_USER_CONSENT);
//                    }
//
//                    @Override
//                    public void onFailure() {
//                    }
//                };
//        IntentFilter intentFilter = new IntentFilter(SmsRetriever.SMS_RETRIEVED_ACTION);
//        registerReceiver(smsBroadcastReceiver, intentFilter);
//    }
//
//    @Override
//    protected void onStart() {
//        super.onStart();
//        registerBroadcastReceiver();
//    }
//
//    @Override
//    protected void onStop() {
//        super.onStop();
//        unregisterReceiver(smsBroadcastReceiver);
//    }

    private void verifyCode() {
        dialog.show();

        Map<String, String> item = new HashMap<>();

        // the POST parameters:
        item.put("process", "NEW_ACCOUNT_VERIFICATION");
        item.put("user_msisdn", number);
        item.put("verification_code", code);

        new NetworkManager(ForgotVerifyPinActivity.this, this, "1", Constant.HomeUrl, item, "");

    }

    public void startTimer() {
        new CountDownTimer(75000, 1000) {

            public void onTick(long millisUntilFinished) {

                MillisecondTime = millisUntilFinished;

                UpdateTime = TimeBuff + MillisecondTime;

                Seconds = (int) (UpdateTime / 1000);

                Minutes = Seconds / 60;

                Seconds = Seconds % 60;

                MilliSeconds = (int) (UpdateTime % 1000);

                resendCode.setText("0" + Minutes + ":"
                        + String.format("%02d", Seconds));
            }

            public void onFinish() {
                resendCode.setText("Resend Code");

                resendCode.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        numberOneET.setText("");
                        numberOneET.setBackgroundResource(R.drawable.rectangular_textview_grey_shape);

                        numberTwoET.setText("");
                        numberTwoET.setBackgroundResource(R.drawable.rectangular_textview_grey_shape);

                        numberThreeET.setText("");
                        numberThreeET.setBackgroundResource(R.drawable.rectangular_textview_grey_shape);

                        numberFourET.setText("");
                        numberFourET.setBackgroundResource(R.drawable.rectangular_textview_grey_shape);
                        numberOneET.requestFocus();

                        resendVerficationCode();

                    }
                });

            }
        }.start();


    }

    private void resendVerficationCode() {
        dialog.show();

        Map<String, String> item = new HashMap<>();

        // the POST parameters:
        item.put("process", "FORGOT_PASSWORD");
        item.put("user_msisdn", number);
        item.put("plattype", Constant.plattype);

        new NetworkManager(ForgotVerifyPinActivity.this, this, "2", Constant.HomeUrl, item, "");

    }

    @Override
    public void onSuccess(JSONObject res, String process) {
        Log.e("ForgotVerifyPinActivity", res.toString());
        dialog.dismiss();

        if (process.equals("1")) {
            try {
                if (res.getString("rescode").equals("1")) {

                    String message = res.getString("message");
                    Toasty.success(ForgotVerifyPinActivity.this, "" + message, Toasty.LENGTH_LONG).show();


                    LayoutInflater li = LayoutInflater.from(ForgotVerifyPinActivity.this);
                    View promptsView = li.inflate(R.layout.confirmation_image_dialog, null);

                    final AlertDialog.Builder alertDialogBuilder = new AlertDialog.Builder(
                            ForgotVerifyPinActivity.this);

                    alertDialogBuilder.setView(promptsView);

                    final AlertDialog alertDialog = alertDialogBuilder.create();

                    final ImageView messageImageView = (ImageView) promptsView.findViewById(R.id.messageImageView);
                    messageImageView.setImageResource(R.drawable.verification_dialog);


                    alertDialog.show();


                    new Handler().postDelayed(new Runnable() {
                        @Override
                        public void run() {
                            alertDialog.dismiss();
                            Intent verifyPinIntent = new Intent(ForgotVerifyPinActivity.this, ForgotPasswordActivity.class);
                            verifyPinIntent.putExtra("number", number);
                            startActivity(verifyPinIntent);
                            finish();
                        }
                    }, 1500);


                } else {
                    String message = res.getString("message");
                    Utilss.showErrorDialog(ForgotVerifyPinActivity.this, message);


                    numberOneET.setText("");
                    numberTwoET.setText("");
                    numberThreeET.setText("");
                    numberFourET.setText("");

                    numberOneET.requestFocus();


                }

            } catch (JSONException e) {
                e.printStackTrace();
            }
        } else if (process.equals("2")) {
            try {
                if (res.getString("rescode").equals("1")) {

                    String message = res.getString("message");
                    Toasty.success(ForgotVerifyPinActivity.this, "" + message, Toasty.LENGTH_LONG).show();

                    startTimer();
                //    startSmsUserConsent();

                } else {
                    String message = res.getString("message");
                    Utilss.showErrorDialog(ForgotVerifyPinActivity.this, message);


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
        Utilss.showErrorDialog(ForgotVerifyPinActivity.this, msg);

    }

    @Override
    protected void onResume() {
        LocalBroadcastManager.getInstance(this).registerReceiver(receiver, new IntentFilter("otp"));
        super.onResume();
    }

    @Override
    public void onPause() {
        super.onPause();
        LocalBroadcastManager.getInstance(this).unregisterReceiver(receiver);
    }

    private BroadcastReceiver receiver = new BroadcastReceiver() {
        @Override
        public void onReceive(Context context, Intent intent) {
            if (intent.getAction().equalsIgnoreCase("otp")) {
                final String message = intent.getStringExtra("message");
                // message is the fetching OTP
                Log.e("message", message);
            }
        }
    };
}

package com.syntecx.pooledin.Activities.General.Login;

import android.Manifest;
import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.KeyguardManager;
import android.app.ProgressDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.hardware.fingerprint.FingerprintManager;
import android.os.Build;
import android.os.Bundle;
import android.security.keystore.KeyGenParameterSpec;
import android.security.keystore.KeyPermanentlyInvalidatedException;
import android.security.keystore.KeyProperties;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.syntecx.pooledin.Activities.General.Forgot.ForgotPasswordFirstActivity;
import com.syntecx.pooledin.Activities.General.MainActivity;
import com.syntecx.pooledin.Activities.General.Register.LoginActivity;
import com.syntecx.pooledin.Activities.General.Register.LoginVerifyActivity;
import com.syntecx.pooledin.Network.NetworkManager;
import com.syntecx.pooledin.Network.ResponseListner;
import com.syntecx.pooledin.Pref.PrefsManager;
import com.syntecx.pooledin.R;
import com.syntecx.pooledin.Utils.Constant;
import com.syntecx.pooledin.Utils.FingerprintHandler;
import com.syntecx.pooledin.Utils.Utilss;
import com.tooltip.Tooltip;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;
import java.util.HashMap;
import java.util.Map;

import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;

import pl.droidsonroids.gif.GifImageView;

public class FirstActivity extends AppCompatActivity implements ResponseListner {

    EditText numberET;
    Button nextBtn;


    private ProgressDialog dialog;

    //FingerPrint
    LinearLayout fingerPrintLayout;
    ImageView fingerprintImage;
    TextView paraLabel;
    String fingerEmail, fingerPassword;

    private FingerprintManager fingerprintManager;
    private KeyguardManager keyguardManager;

    private KeyStore keyStore;
    private Cipher cipher;
    private String KEY_NAME = "AndroidKey";

    EditText numberOneET, numberTwoET, numberThreeET, numberFourET;

    String code;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_first);

        dialog = new ProgressDialog(FirstActivity.this, R.style.MyTheme2);
        dialog.setCancelable(false);
        dialog.setProgressStyle(android.R.style.Widget_ProgressBar_Small);


        numberET = (EditText) findViewById(R.id.numberET);
        nextBtn = (Button) findViewById(R.id.nextBtn);

        numberOneET = (EditText) findViewById(R.id.numberOneET);
        numberTwoET = (EditText) findViewById(R.id.numberTwoET);
        numberThreeET = (EditText) findViewById(R.id.numberThreeET);
        numberFourET = (EditText) findViewById(R.id.numberFourET);


        nextBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (numberET.getText().toString().equals("")) {
                    Tooltip tooltip = new Tooltip.Builder(numberET)
                            .setText("Mobile Number is *mandatory!")
                            .setBackgroundColor(Color.parseColor("#E50027"))
                            .setTextColor(Color.parseColor("#FFFFFF"))
                            .setCornerRadius(8f)
                            .setDismissOnClick(true)
                            .setCancelable(true)
                            .setGravity(Gravity.BOTTOM)
                            .show();
                } else if (numberET.getText().toString().length() < 10) {
                    Tooltip tooltip = new Tooltip.Builder(numberET)
                            .setText("Enter Valid Mobile Number![Ex:3xx000xxxx")
                            .setBackgroundColor(Color.parseColor("#E50027"))
                            .setTextColor(Color.parseColor("#FFFFFF"))
                            .setCornerRadius(8f)
                            .setDismissOnClick(true)
                            .setCancelable(true)
                            .setGravity(Gravity.BOTTOM)
                            .show();
                } else if (numberOneET.getText().toString().equals("")) {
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


                    loginUser();


                }
            }
        });


        numberET.addTextChangedListener(new TextWatcher() {

            public void onTextChanged(CharSequence s, int start, int before, int count) {
                // TODO Auto-generated method stub
                if (numberET.getText().toString().length() == 10)     //size as per your requirement
                {
                    numberOneET.requestFocus();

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


        TextView registerTV = (TextView) findViewById(R.id.registerTV);
        registerTV.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {


                String number = "+92" + numberET.getText().toString();
                Intent loginVerifyIntent = new Intent(FirstActivity.this, LoginActivity.class);
                loginVerifyIntent.putExtra("number", number);
                startActivity(loginVerifyIntent);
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


                    Utilss.hideKeyboard(FirstActivity.this);

                    nextBtn.setTextColor(Color.parseColor("#FFFFFF"));
                    nextBtn.setEnabled(true);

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

        if (numberFourET.getText().toString().length() == 1)     //size as per your requirement
        {
            nextBtn.setTextColor(Color.parseColor("#FFFFFF"));
            nextBtn.setEnabled(true);

        } else {
            nextBtn.setTextColor(Color.parseColor("#aeadad"));
            nextBtn.setEnabled(false);
        }

        Button forgotBtn = (Button) findViewById(R.id.forgotBtn);
        forgotBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent forgotIntent = new Intent(FirstActivity.this, ForgotPasswordFirstActivity.class);
                startActivity(forgotIntent);
            }
        });


        fingerPrintLayout = (LinearLayout) findViewById(R.id.fingerPrintLayout);
        fingerprintImage = (ImageView) findViewById(R.id.fingerprintImage);
        paraLabel = (TextView) findViewById(R.id.paraLabel);


        @SuppressLint("WrongConstant") SharedPreferences sh
                = getSharedPreferences("MySharedPref",
                MODE_APPEND);

        fingerEmail = sh.getString("email", "");
        fingerPassword = sh.getString("password", "");

        String isFingerPrintEnable = sh.getString("isFingerPrintEnable", "");
        if (isFingerPrintEnable.equals("true")) {
            fingerPrintLayout.setVisibility(View.VISIBLE);
        }

        fingerprintImage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {


                // Check 1: Android version should be greater or equal to Marshmallow
                // Check 2: Device has Fingerprint Scanner
                // Check 3: Have permission to use fingerprint scanner in the app
                // Check 4: Lock screen is secured with atleast 1 type of lock
                // Check 5: Atleast 1 Fingerprint is registered

                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {

                    fingerprintManager = (FingerprintManager) getSystemService(FINGERPRINT_SERVICE);
                    keyguardManager = (KeyguardManager) getSystemService(KEYGUARD_SERVICE);

                    if (!fingerprintManager.isHardwareDetected()) {

                        paraLabel.setText("Fingerprint Scanner not detected in Device");
                        Utilss.showErrorDialog(FirstActivity.this, "Fingerprint Scanner not detected in Device");


                    } else if (ContextCompat.checkSelfPermission(FirstActivity.this, Manifest.permission.USE_FINGERPRINT) != PackageManager.PERMISSION_GRANTED) {

                        paraLabel.setText("Permission not granted to use Fingerprint Scanner");

                        Utilss.showErrorDialog(FirstActivity.this, "Permission not granted to use Fingerprint Scanner");


                        paraLabel.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View view) {
                                startActivity(new Intent(android.provider.Settings.ACTION_SECURITY_SETTINGS));
                            }
                        });

                    } else if (!keyguardManager.isKeyguardSecure()) {

                        fingerPrintLayout.setVisibility(View.GONE);

                        paraLabel.setText("Add Lock to your Phone in Settings");

                        paraLabel.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View view) {
                                startActivity(new Intent(android.provider.Settings.ACTION_SECURITY_SETTINGS));
                            }
                        });


                    } else if (!fingerprintManager.hasEnrolledFingerprints()) {

                        paraLabel.setText("You should add at least 1 Fingerprint to use this Feature");
                        Utilss.showErrorDialog(FirstActivity.this, "You should add at least 1 Fingerprint to use this Feature");


                    } else {

                        paraLabel.setText("Place your Finger on Scanner to Access the App.");


                        showWaitingDialog();

                    }

                }


            }
        });

//        numberET.setText("3556307224");
//        numberOneET.setText("1");
//        numberTwoET.setText("2");
//        numberThreeET.setText("3");
//        numberFourET.setText("4");


        //Kashif
        numberET.setText("3077773451");
        numberOneET.setText("4");
        numberTwoET.setText("1");
        numberThreeET.setText("2");
        numberFourET.setText("5");


    }


    private void loginUser() {

        PrefsManager.write(PrefsManager.ISSLIDER, "true");

        String number = "+92" + numberET.getText().toString();

        dialog.show();

        Map<String, String> item = new HashMap<>();
        // the POST parameters:
        item.put("process", "USER_LOGIN");
        item.put("user_msisdn", number);
        item.put("user_password", code);
        item.put("plattype", Constant.plattype);

        new NetworkManager(FirstActivity.this, FirstActivity.this, "1", Constant.HomeUrl, item, "");

    }


    @SuppressLint("ResourceAsColor")
    @Override
    public void onSuccess(JSONObject res, String process) {
        Log.e("LoginResponse", res.toString());
        dialog.dismiss();

        try {
            if (process.equals("1")) {
                if (res.getString("rescode").equals("1")) {

                    String message = res.getString("message");

                    JSONObject obj = res.getJSONObject("data");
                    String user_id = obj.getString("user_id");
                    String user_name = obj.getString("user_name");
                    String user_phone = obj.getString("user_phone");
                    String session_token = obj.getString("session_token");
                    String user_full_name = obj.getString("user_full_name");
                    String is_profile = obj.getString("is_profile");

                    String user_cnic = obj.getString("user_cnic");


                    PrefsManager.write(PrefsManager.USERID, user_id);
                    PrefsManager.write(PrefsManager.USERNAME, user_name);
                    PrefsManager.write(PrefsManager.USERPONENUMBER, user_phone);
                    PrefsManager.write(PrefsManager.USERTOKEN, session_token);
                    PrefsManager.write(PrefsManager.USERFULLNAME, user_full_name);
                    PrefsManager.write(PrefsManager.USERISPROFILE, is_profile);
                    PrefsManager.write(PrefsManager.USERCNIC, user_cnic);

                    PrefsManager.write(PrefsManager.IsLogin, "true");

                    SharedPreferences sharedPreferences
                            = getSharedPreferences("MySharedPref",
                            MODE_PRIVATE);
                    SharedPreferences.Editor myEdit
                            = sharedPreferences.edit();
                    myEdit.putString(
                            "password", code);
                    myEdit.commit();

                    if (user_full_name.equals("") || user_full_name.equals("null")) {
                        Utilss.showSuccessToast("Welcome");
                    } else {
                        Utilss.showSuccessToast("Welcome: " + user_full_name);
                    }


                    JSONArray ar1 = obj.getJSONArray("org_details");

                    for (int ia = 0; ia < ar1.length(); ia++) {

                        JSONObject jsa = ar1.getJSONObject(ia);

                        String mem_id = jsa.getString("mem_id");
                        String mem_org_id = jsa.getString("mem_org_id");
                        String mem_role_id = jsa.getString("mem_role_id");
                        String role_title = jsa.getString("role_title");
                        String org_id = jsa.getString("org_id");
                        String org_name = jsa.getString("org_name");
                        String org_image = jsa.getString("org_image");
                        String org_reg_id = jsa.getString("org_reg_id");

                        PrefsManager.write(PrefsManager.mem_id, mem_id);
                        PrefsManager.write(PrefsManager.mem_org_id, mem_org_id);
                        PrefsManager.write(PrefsManager.mem_role_id, mem_role_id);
                        PrefsManager.write(PrefsManager.role_title, role_title);
                        PrefsManager.write(PrefsManager.org_id, org_id);
                        PrefsManager.write(PrefsManager.org_name, org_name);
                        PrefsManager.write(PrefsManager.org_image, org_image);

                        PrefsManager.write(PrefsManager.org_reg_id, org_reg_id);


                    }


                    Intent mainIntent = new Intent(FirstActivity.this, MainActivity.class);
                    mainIntent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK | Intent.FLAG_ACTIVITY_CLEAR_TOP);
                    startActivity(mainIntent);
                    finish();

                } else {
                    dialog.dismiss();
                    String message = res.getString("message");
                    Utilss.showErrorDialog(FirstActivity.this, message);
                }
            } else if (process.equals("2")) {
                if (res.getString("rescode").equals("1")) {

                    String data = res.getString("data");

                    String message = res.getString("message");
                    Utilss.showSuccessToast(message);


                    String number = "+92" + numberET.getText().toString();

                    Intent loginVerifyIntent = new Intent(FirstActivity.this, LoginVerifyActivity.class);
                    loginVerifyIntent.putExtra("number", number);
                    startActivity(loginVerifyIntent);
                    finish();

                } else {
                    dialog.dismiss();
                    String message = res.getString("message");
                    Utilss.showErrorDialog(FirstActivity.this, message);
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
        Utilss.showErrorDialog(FirstActivity.this, msg);

    }

    public void showWaitingDialog() {

        BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(FirstActivity.this, R.style.BottomSheetDialogTheme);

        View bottomSheetView = LayoutInflater.from(FirstActivity.this).inflate(R.layout.layout_fingerprint_setting_bottom_sheet, null, false);

        GifImageView fingerPrintSettingIV = (GifImageView) bottomSheetView.findViewById(R.id.fingerPrintSettingIV);
        GifImageView fingerPrintWaitingIV = (GifImageView) bottomSheetView.findViewById(R.id.fingerPrintWaitingIV);
        GifImageView fingerPrintSubmitIV = (GifImageView) bottomSheetView.findViewById(R.id.fingerPrintSubmitIV);


        fingerPrintSettingIV.setVisibility(View.GONE);
        fingerPrintWaitingIV.setVisibility(View.VISIBLE);
        fingerPrintSubmitIV.setVisibility(View.GONE);

        TextView messageTV = (TextView) bottomSheetView.findViewById(R.id.messageTV);
        messageTV.setVisibility(View.VISIBLE);

        messageTV.setText("Place your Finger on Scanner to Access  app though your fingerprint");


        Button settingBtn = (Button) bottomSheetView.findViewById(R.id.settingBtn);
        settingBtn.setVisibility(View.GONE);
        settingBtn.setText("OK");
        settingBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                bottomSheetDialog.dismiss();


            }
        });


        bottomSheetView.findViewById(R.id.okBtn).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                bottomSheetDialog.dismiss();

            }
        });


        generateKey();

        if (cipherInit()) {

            bottomSheetDialog.dismiss();

            PrefsManager.write(PrefsManager.isFingerPrintActivity, "LoginActivity");

            FingerprintManager.CryptoObject cryptoObject = null;
            if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.M) {
                cryptoObject = new FingerprintManager.CryptoObject(cipher);
            }
            FingerprintHandler fingerprintHandler = new FingerprintHandler(FirstActivity.this);
            fingerprintHandler.startAuth(fingerprintManager, cryptoObject);


        }


        bottomSheetDialog.setContentView(bottomSheetView);
        bottomSheetDialog.setCancelable(false);
        bottomSheetDialog.show();

    }

    @TargetApi(Build.VERSION_CODES.M)
    private void generateKey() {

        try {

            keyStore = KeyStore.getInstance("AndroidKeyStore");
            KeyGenerator keyGenerator = KeyGenerator.getInstance(KeyProperties.KEY_ALGORITHM_AES, "AndroidKeyStore");

            keyStore.load(null);
            keyGenerator.init(new
                    KeyGenParameterSpec.Builder(KEY_NAME,
                    KeyProperties.PURPOSE_ENCRYPT |
                            KeyProperties.PURPOSE_DECRYPT)
                    .setBlockModes(KeyProperties.BLOCK_MODE_CBC)
                    .setUserAuthenticationRequired(true)
                    .setEncryptionPaddings(
                            KeyProperties.ENCRYPTION_PADDING_PKCS7)
                    .build());
            keyGenerator.generateKey();


        } catch (KeyStoreException | IOException | CertificateException
                | NoSuchAlgorithmException | InvalidAlgorithmParameterException
                | NoSuchProviderException e) {

            e.printStackTrace();

        }

    }

    @TargetApi(Build.VERSION_CODES.M)
    public boolean cipherInit() {
        try {
            cipher = Cipher.getInstance(KeyProperties.KEY_ALGORITHM_AES + "/" + KeyProperties.BLOCK_MODE_CBC + "/" + KeyProperties.ENCRYPTION_PADDING_PKCS7);
        } catch (NoSuchAlgorithmException | NoSuchPaddingException e) {
            throw new RuntimeException("Failed to get Cipher", e);
        }


        try {

            keyStore.load(null);

            SecretKey key = (SecretKey) keyStore.getKey(KEY_NAME,
                    null);

            cipher.init(Cipher.ENCRYPT_MODE, key);

            return true;

        } catch (KeyPermanentlyInvalidatedException e) {
            return false;
        } catch (KeyStoreException | CertificateException | UnrecoverableKeyException | IOException | NoSuchAlgorithmException | InvalidKeyException e) {
            throw new RuntimeException("Failed to init Cipher", e);
        }

    }


}

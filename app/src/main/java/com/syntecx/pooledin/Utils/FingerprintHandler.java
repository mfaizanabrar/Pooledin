package com.syntecx.pooledin.Utils;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.hardware.fingerprint.FingerprintManager;
import android.os.Build;
import android.os.CancellationSignal;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.core.content.ContextCompat;

import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.syntecx.pooledin.Activities.General.MainActivity;
import com.syntecx.pooledin.Network.NetworkManager;
import com.syntecx.pooledin.Network.ResponseListner;
import com.syntecx.pooledin.Pref.PrefsManager;
import com.syntecx.pooledin.R;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;

import es.dmoral.toasty.Toasty;
import pl.droidsonroids.gif.GifImageView;

import static android.content.Context.MODE_APPEND;
import static android.content.Context.MODE_PRIVATE;

@TargetApi(Build.VERSION_CODES.M)
public class FingerprintHandler extends FingerprintManager.AuthenticationCallback implements ResponseListner {

    private Context context;
    String fingerEmail, fingerPassword;
    private ProgressDialog dialog;

    TextView paraLabel;
    ImageView imageView;

    public FingerprintHandler(Context context) {

        this.context = context;

    }

    public void startAuth(FingerprintManager fingerprintManager, FingerprintManager.CryptoObject cryptoObject) {

        CancellationSignal cancellationSignal = new CancellationSignal();
        fingerprintManager.authenticate(cryptoObject, cancellationSignal, 0, this, null);

    }

    @Override
    public void onAuthenticationError(int errorCode, CharSequence errString) {

        this.update("There was an Auth Error. " + errString, false);

    }

    @Override
    public void onAuthenticationFailed() {

        this.update("Auth Failed. ", false);

    }

    @Override
    public void onAuthenticationHelp(int helpCode, CharSequence helpString) {

        this.update("Error: " + helpString, false);

    }

    @Override
    public void onAuthenticationSucceeded(FingerprintManager.AuthenticationResult result) {

        this.update("You can now access the app.", true);
    }

    private void update(String s, boolean b) {

        paraLabel = (TextView) ((Activity) context).findViewById(R.id.paraLabel);
        imageView = (ImageView) ((Activity) context).findViewById(R.id.fingerprintImage);

        paraLabel.setText(s);

        if (b == false) {

            paraLabel.setTextColor(ContextCompat.getColor(context, R.color.colorAccent));

        } else {


            String status = PrefsManager.read(PrefsManager.isFingerPrintActivity, "");
            if (status.equals("LoginActivity")) {

                dialog = new ProgressDialog(context, R.style.MyTheme2);
                dialog.setCancelable(false);
                dialog.setProgressStyle(android.R.style.Widget_ProgressBar_Small);


                @SuppressLint("WrongConstant") SharedPreferences sh
                        = context.getSharedPreferences("MySharedPref",
                        MODE_APPEND);

                fingerEmail = sh.getString("email", "");
                fingerPassword = sh.getString("password", "");

                Log.e("cred", fingerEmail + "" + fingerPassword);

                showSubmittedDialogForLogin();


                loginUserFingerPrint();
            } else {

                paraLabel.setTextColor(ContextCompat.getColor(context, R.color.colorPrimary));
                imageView.setImageResource(R.drawable.action_done);


                // Utilss.showSuccessToast("FingerPrint Enable SuccessFully");

                showSubmittedDialog();


                @SuppressLint("WrongConstant") SharedPreferences sh
                        = context.getSharedPreferences("MySharedPref",
                        MODE_APPEND);

                String password = sh.getString("password", "");

                SharedPreferences sharedPreferences
                        = context.getSharedPreferences("MySharedPref",
                        MODE_PRIVATE);

                SharedPreferences.Editor myEdit
                        = sharedPreferences.edit();

                myEdit.putString(
                        "email", PrefsManager.read(PrefsManager.USERPONENUMBER, ""));


                myEdit.putString(
                        "password", password);


                Log.e("credElse", PrefsManager.read(PrefsManager.USERPONENUMBER, "") + "" + password);


                myEdit.putString(
                        "isFingerPrintEnable", "true");


                myEdit.commit();


            }


        }

    }

    public void loginUserFingerPrint() {

        PrefsManager.write(PrefsManager.ISSLIDER, "true");

        if (Utilss.IsInternetAvailable(context)) {
            dialog.show();

            Map<String, String> item = new HashMap<>();
            // the POST parameters:
            item.put("process", "USER_LOGIN");
            item.put("user_msisdn", fingerEmail);
            item.put("user_password", fingerPassword);
            item.put("plattype", Constant.plattype);

            new NetworkManager((Activity) context, FingerprintHandler.this, "1", Constant.HomeUrl, item, "");

        } else {
            Utilss.showNoInternetDialog(context);
        }
    }


    @SuppressLint("ResourceAsColor")
    @Override
    public void onSuccess(JSONObject res, String process) {
        Log.e("LoginResponse", res.toString());

        try {
            if (process.equals("1")) {
                if (res.getString("rescode").equals("1")) {


                    JSONObject obj = res.getJSONObject("data");
                    String user_id = obj.getString("user_id");
                    String user_name = obj.getString("user_name");
                    String user_phone = obj.getString("user_phone");
                    String session_token = obj.getString("session_token");
                    String user_full_name = obj.getString("user_full_name");
                    String is_profile = obj.getString("is_profile");


                    PrefsManager.write(PrefsManager.USERID, user_id);
                    PrefsManager.write(PrefsManager.USERNAME, user_name);
                    PrefsManager.write(PrefsManager.USERPONENUMBER, user_phone);
                    PrefsManager.write(PrefsManager.USERTOKEN, session_token);
                    PrefsManager.write(PrefsManager.USERFULLNAME, user_full_name);
                    PrefsManager.write(PrefsManager.USERISPROFILE, is_profile);

                    PrefsManager.write(PrefsManager.IsLogin, "true");


                    @SuppressLint("WrongConstant") SharedPreferences sh
                            = context.getSharedPreferences("MySharedPref",
                            MODE_APPEND);

                    String password = sh.getString("password", "");


                    SharedPreferences sharedPreferences
                            = context.getSharedPreferences("MySharedPref",
                            MODE_PRIVATE);

                    SharedPreferences.Editor myEdit
                            = sharedPreferences.edit();


                    myEdit.putString(
                            "password", password);


                    myEdit.commit();


                    PrefsManager.write(PrefsManager.USERA, PrefsManager.read(PrefsManager.USERA, ""));


                    PrefsManager.write(PrefsManager.IsLogin, "true");

                    if (user_full_name.equals("") || user_full_name.equals("null")) {
                        Utilss.showSuccessToast("Welcome");
                    } else {
                        Utilss.showSuccessToast("Welcome: " + user_full_name);
                    }



                    paraLabel.setTextColor(ContextCompat.getColor(context, R.color.colorPrimary));
                    imageView.setImageResource(R.drawable.action_done);

                    dialog.dismiss();

                    Toasty.success(context, "Welcome: " + PrefsManager.read(PrefsManager.USERNAME, ""), Toasty.LENGTH_SHORT).show();
                    Intent homeIntent = new Intent(context, MainActivity.class);
                    context.startActivity(homeIntent);
                    ((Activity) context).finish();

                } else {
                    dialog.dismiss();
                    String message = res.getString("message");
                    Utilss.showErrorToast(message);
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
        Utilss.showErrorDialog(context, msg);

    }

    public void showSubmittedDialog() {
        BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(context, R.style.BottomSheetDialogTheme);

        View bottomSheetView = LayoutInflater.from(context).inflate(R.layout.layout_fingerprint_setting_bottom_sheet, null, false);

        GifImageView fingerPrintSettingIV = (GifImageView) bottomSheetView.findViewById(R.id.fingerPrintSettingIV);
        GifImageView fingerPrintWaitingIV = (GifImageView) bottomSheetView.findViewById(R.id.fingerPrintWaitingIV);
        GifImageView fingerPrintSubmitIV = (GifImageView) bottomSheetView.findViewById(R.id.fingerPrintSubmitIV);


        fingerPrintSettingIV.setVisibility(View.GONE);
        fingerPrintWaitingIV.setVisibility(View.GONE);
        fingerPrintSubmitIV.setVisibility(View.VISIBLE);

        TextView messageTV = (TextView) bottomSheetView.findViewById(R.id.messageTV);
        messageTV.setVisibility(View.VISIBLE);
        messageTV.setText("Now your can access app though your fingerprint");


        Button settingBtn = (Button) bottomSheetView.findViewById(R.id.settingBtn);
        settingBtn.setVisibility(View.VISIBLE);
        settingBtn.setText("OK");
        settingBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                bottomSheetDialog.dismiss();


                Intent main = new Intent(context, MainActivity.class);
                main.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK | Intent.FLAG_ACTIVITY_CLEAR_TOP);
                context.startActivity(main);
                ((Activity) context).finish();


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


    public void showSubmittedDialogForLogin() {
        BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(context, R.style.BottomSheetDialogTheme);

        View bottomSheetView = LayoutInflater.from(context).inflate(R.layout.layout_fingerprint_setting_bottom_sheet, null, false);

        GifImageView fingerPrintSettingIV = (GifImageView) bottomSheetView.findViewById(R.id.fingerPrintSettingIV);
        GifImageView fingerPrintWaitingIV = (GifImageView) bottomSheetView.findViewById(R.id.fingerPrintWaitingIV);
        GifImageView fingerPrintSubmitIV = (GifImageView) bottomSheetView.findViewById(R.id.fingerPrintSubmitIV);


        fingerPrintSettingIV.setVisibility(View.GONE);
        fingerPrintWaitingIV.setVisibility(View.GONE);
        fingerPrintSubmitIV.setVisibility(View.VISIBLE);

        TextView messageTV = (TextView) bottomSheetView.findViewById(R.id.messageTV);
        messageTV.setVisibility(View.VISIBLE);
        messageTV.setText("Now your can access app though your fingerprint");


        Button settingBtn = (Button) bottomSheetView.findViewById(R.id.settingBtn);
        settingBtn.setVisibility(View.GONE);
        settingBtn.setText("OK");
        settingBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                bottomSheetDialog.dismiss();


                Intent main = new Intent(context, MainActivity.class);
                main.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK | Intent.FLAG_ACTIVITY_CLEAR_TOP);
                context.startActivity(main);
                ((Activity) context).finish();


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

}

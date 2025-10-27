package com.syntecx.pooledin.Utils;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.database.Cursor;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.provider.MediaStore;
import android.provider.Settings;
import androidx.annotation.NonNull;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.snackbar.Snackbar;
import androidx.appcompat.app.AlertDialog;
import android.view.LayoutInflater;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;

import com.amulyakhare.textdrawable.TextDrawable;
import com.amulyakhare.textdrawable.util.ColorGenerator;
import com.syntecx.pooledin.Activities.General.MyApplication;
import com.syntecx.pooledin.R;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import es.dmoral.toasty.Toasty;
import pl.droidsonroids.gif.GifImageView;


public class Utilss {

    public static boolean IsInternetAvailable(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService(Context.CONNECTIVITY_SERVICE);

        NetworkInfo activeNetwork = connectivityManager.getActiveNetworkInfo();
        boolean isConnected = activeNetwork != null && activeNetwork.isConnectedOrConnecting();

        if (isConnected) {
            boolean isWiFi = activeNetwork.getType() == ConnectivityManager.TYPE_WIFI;
            boolean isWiMax = activeNetwork.getType() == ConnectivityManager.TYPE_WIMAX;
            boolean isMobile = activeNetwork.getType() == ConnectivityManager.TYPE_MOBILE;
            WifiManager wifiMgr = (WifiManager) context.getSystemService(Context.WIFI_SERVICE);
            WifiInfo wifiInfo = null;
            if (wifiMgr != null) {
                wifiInfo = wifiMgr.getConnectionInfo();
            }
            String name = "";
            if (wifiInfo != null) {
                name = wifiInfo.getSSID();
            }

            return true;
        } else {
            return false;
        }
    }

    public static void showDialog(@NonNull Context context, String message) {
        AlertDialog.Builder builder = new AlertDialog.Builder(context)
                .setTitle(message)
                .setCancelable(true)
                .setPositiveButton("OK", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {
                        dialogInterface.dismiss();
                    }
                });
        builder.show();
    }


    public static void showErrorDialog(Context context, String message) {
        if (message.equals("The server could not be found. Please try again after some time")) {
            BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(context, R.style.BottomSheetDialogTheme);

            View bottomSheetView = LayoutInflater.from(context).inflate(R.layout.layout_error_bottom_sheet, null, false);

            GifImageView errorImageView = (GifImageView) bottomSheetView.findViewById(R.id.errorImageView);
            GifImageView serverErrorImageView = (GifImageView) bottomSheetView.findViewById(R.id.serverErrorImageView);
            GifImageView parsingErrorImageView = (GifImageView) bottomSheetView.findViewById(R.id.parsingErrorImageView);

            errorImageView.setVisibility(View.GONE);
            serverErrorImageView.setVisibility(View.VISIBLE);
            parsingErrorImageView.setVisibility(View.GONE);

            TextView messageTV = (TextView) bottomSheetView.findViewById(R.id.messageTV);
            messageTV.setText(message);


            bottomSheetView.findViewById(R.id.settingBtn).setOnClickListener(new View.OnClickListener() {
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


            bottomSheetDialog.setContentView(bottomSheetView);
            bottomSheetDialog.setCancelable(false);

            bottomSheetDialog.show();
        } else if (message.equals("Parsing error. Please try again after some time")) {


            BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(context, R.style.BottomSheetDialogTheme);

            View bottomSheetView = LayoutInflater.from(context).inflate(R.layout.layout_error_bottom_sheet, null, false);

            GifImageView errorImageView = (GifImageView) bottomSheetView.findViewById(R.id.errorImageView);
            GifImageView serverErrorImageView = (GifImageView) bottomSheetView.findViewById(R.id.serverErrorImageView);
            GifImageView parsingErrorImageView = (GifImageView) bottomSheetView.findViewById(R.id.parsingErrorImageView);

            errorImageView.setVisibility(View.GONE);
            serverErrorImageView.setVisibility(View.GONE);
            parsingErrorImageView.setVisibility(View.VISIBLE);

            TextView messageTV = (TextView) bottomSheetView.findViewById(R.id.messageTV);
            messageTV.setText(message);


            bottomSheetView.findViewById(R.id.settingBtn).setOnClickListener(new View.OnClickListener() {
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


            bottomSheetDialog.setContentView(bottomSheetView);
            bottomSheetDialog.setCancelable(false);

            bottomSheetDialog.show();


        } else if (message.equals("No or poor internet connection")) {

            BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(context, R.style.BottomSheetDialogTheme);

            View bottomSheetView = LayoutInflater.from(context).inflate(R.layout.layout_internet_bottom_sheet, null, false);

            TextView messageTV = (TextView) bottomSheetView.findViewById(R.id.messageTV);
            messageTV.setText(message);

            bottomSheetView.findViewById(R.id.settingBtn).setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    Intent myIntent = new Intent(Settings.ACTION_WIFI_SETTINGS);
                    context.startActivity(myIntent);

                    bottomSheetDialog.dismiss();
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

        } else if (message.equals("Connection Timeout.No or poor internet connection")) {
            BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(context, R.style.BottomSheetDialogTheme);

            View bottomSheetView = LayoutInflater.from(context).inflate(R.layout.layout_internet_bottom_sheet, null, false);

            TextView messageTV = (TextView) bottomSheetView.findViewById(R.id.messageTV);
            messageTV.setText(message);

            bottomSheetView.findViewById(R.id.settingBtn).setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    Intent myIntent = new Intent(Settings.ACTION_WIFI_SETTINGS);
                    context.startActivity(myIntent);

                    bottomSheetDialog.dismiss();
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
        } else {
            BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(context, R.style.BottomSheetDialogTheme);

            View bottomSheetView = LayoutInflater.from(context).inflate(R.layout.layout_error_bottom_sheet, null, false);

            GifImageView errorImageView = (GifImageView) bottomSheetView.findViewById(R.id.errorImageView);
            errorImageView.setVisibility(View.VISIBLE);
            GifImageView serverErrorImageView = (GifImageView) bottomSheetView.findViewById(R.id.serverErrorImageView);
            serverErrorImageView.setVisibility(View.GONE);
            GifImageView parsingErrorImageView = (GifImageView) bottomSheetView.findViewById(R.id.parsingErrorImageView);
            parsingErrorImageView.setVisibility(View.GONE);


            TextView messageTV = (TextView) bottomSheetView.findViewById(R.id.messageTV);
            messageTV.setText(message);


            bottomSheetView.findViewById(R.id.settingBtn).setOnClickListener(new View.OnClickListener() {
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


            bottomSheetDialog.setContentView(bottomSheetView);
            bottomSheetDialog.setCancelable(false);

            bottomSheetDialog.show();
        }


    }

    public static void hideKeyboard(Activity activity) {
        View view = activity.getCurrentFocus();
        InputMethodManager methodManager = (InputMethodManager) activity.getSystemService(Context.INPUT_METHOD_SERVICE);
        assert methodManager != null && view != null;
        methodManager.hideSoftInputFromWindow(view.getWindowToken(), InputMethodManager.HIDE_NOT_ALWAYS);

    }


    public static void openKeyboard(Activity activity) {
        View view = activity.getCurrentFocus();
        InputMethodManager methodManager = (InputMethodManager) activity.getSystemService(Context.INPUT_METHOD_SERVICE);
        assert methodManager != null && view != null;
        methodManager.showSoftInput(view, InputMethodManager.SHOW_IMPLICIT);
    }


    public static boolean isValidEmailAddress(String emailAddress) {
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


    public static void showSuccessToast(String message) {
        Toasty.success(MyApplication.getInstance(), "" + message, Toasty.LENGTH_SHORT).show();
    }


    public static void showErrorToast(String message) {
        Toasty.error(MyApplication.getInstance(), "" + message, Toasty.LENGTH_SHORT).show();
    }


    public static void showNoInternetDialog(Context context) {

        BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(context, R.style.BottomSheetDialogTheme);

        View bottomSheetView = LayoutInflater.from(context).inflate(R.layout.layout_internet_bottom_sheet, null, false);


        bottomSheetView.findViewById(R.id.settingBtn).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent myIntent = new Intent(Settings.ACTION_WIFI_SETTINGS);
                context.startActivity(myIntent);

                bottomSheetDialog.dismiss();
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


    public static void openDialPad(Activity activity, String phoneNumber) {
        Intent intent = new Intent(Intent.ACTION_DIAL);
        intent.setData(Uri.parse("tel:" + phoneNumber));
        activity.startActivity(intent);
    }

}

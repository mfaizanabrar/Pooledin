package com.syntecx.pooledin.Fragments.Profile;

import android.app.Activity;
import android.app.Fragment;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import com.google.android.material.bottomsheet.BottomSheetDialog;

import android.util.Log;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import com.syntecx.pooledin.Activities.General.Register.LoginActivity;
import com.syntecx.pooledin.Activities.IntroSlider.IntroSliderActivity;
import com.syntecx.pooledin.Activities.Profile.ProfileActivity;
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

import pl.droidsonroids.gif.GifImageView;

public class ProfilePasswordFrag extends Fragment implements ResponseListner {

    EditText currentPasswordET, newPasswordET, confirmPasswordET;
    Button submitPasswordBtn;

    public ProgressDialog dialog;

    private Context mContext;


    @Override
    public void onAttach(Context context) {
        super.onAttach(context);
        mContext = context;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View v = inflater.inflate(R.layout.fragment_profile_password, container, false);

        ProfileActivity.toolbarTitle.setText("Change Password");


        ProfileActivity.textOther.setVisibility(View.VISIBLE);
        ProfileActivity.editImageView.setVisibility(View.GONE);

        dialog = new ProgressDialog(mContext, R.style.MyTheme2);
        dialog.setCancelable(false);
        dialog.setProgressStyle(android.R.style.Widget_ProgressBar_Small);


        currentPasswordET = (EditText) v.findViewById(R.id.currentPasswordET);
        newPasswordET = (EditText) v.findViewById(R.id.newPasswordET);
        confirmPasswordET = (EditText) v.findViewById(R.id.confirmPasswordET);

        submitPasswordBtn = (Button) v.findViewById(R.id.submitPasswordBtn);
        submitPasswordBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (currentPasswordET.getText().toString().equals("")) {
                    String msg = "Current password is *mandatory";
                    Tooltip tooltip = new Tooltip.Builder(currentPasswordET)
                            .setText(msg)
                            .setBackgroundColor(Color.parseColor("#E50027"))
                            .setTextColor(Color.parseColor("#FFFFFF"))
                            .setCornerRadius(8f)
                            .setDismissOnClick(true)
                            .setCancelable(true)
                            .setGravity(Gravity.BOTTOM)
                            .show();
                } else if (newPasswordET.getText().toString().equals("")) {
                    String msg = "Password is *mandatory";
                    Tooltip tooltip = new Tooltip.Builder(newPasswordET)
                            .setText(msg)
                            .setBackgroundColor(Color.parseColor("#E50027"))
                            .setTextColor(Color.parseColor("#FFFFFF"))
                            .setCornerRadius(8f)
                            .setDismissOnClick(true)
                            .setCancelable(true)
                            .setGravity(Gravity.BOTTOM)
                            .show();
                } else if (!newPasswordET.getText().toString().equals(confirmPasswordET.getText().toString())) {
                    String msg = "New & confirm password doesn't match";
                    Tooltip tooltip = new Tooltip.Builder(confirmPasswordET)
                            .setText(msg)
                            .setBackgroundColor(Color.parseColor("#E50027"))
                            .setTextColor(Color.parseColor("#FFFFFF"))
                            .setCornerRadius(8f)
                            .setDismissOnClick(true)
                            .setCancelable(true)
                            .setGravity(Gravity.BOTTOM)
                            .show();
                } else {

                    if (Utilss.IsInternetAvailable(mContext)) {
                        changePassword();
                    } else {
                        Utilss.showNoInternetDialog(mContext);
                    }

                }
            }
        });


//        currentPasswordET.addTextChangedListener(new TextWatcher() {
//
//            public void onTextChanged(CharSequence s, int start, int before, int count) {
//                // TODO Auto-generated method stub
//
//                String str = currentPasswordET.getText().toString();
//                if (str.equals("")) {
//
//                } else {
//
//
//                    if (currentPasswordET.getText().toString().length() >= 4) {
//                        String msg = "Please Enter Password in 4 digit";
//                        Tooltip tooltip = new Tooltip.Builder(currentPasswordET)
//                                .setText(msg)
//                                .setBackgroundColor(Color.parseColor("#E50027"))
//                                .setTextColor(Color.parseColor("#FFFFFF"))
//                                .setCornerRadius(8f)
//                                .setDismissOnClick(true)
//                                .setCancelable(true)
//                                .setGravity(Gravity.BOTTOM)
//                                .show();
//
//                    }
//
//
//                }
//
//            }
//
//            public void beforeTextChanged(CharSequence s, int start,
//                                          int count, int after) {
//                // TODO Auto-generated method stub
//
//            }
//
//            public void afterTextChanged(Editable s) {
//                // TODO Auto-generated method stub
//
//            }
//
//        });
//
//
//        newPasswordET.addTextChangedListener(new TextWatcher() {
//
//            public void onTextChanged(CharSequence s, int start, int before, int count) {
//                // TODO Auto-generated method stub
//
//                String str = newPasswordET.getText().toString();
//                if (str.equals("")) {
//
//                } else {
//
//                    if (newPasswordET.getText().toString().length() >= 4) {
//                        String msg = "Please Enter Password in 4 digit";
//                        Tooltip tooltip = new Tooltip.Builder(newPasswordET)
//                                .setText(msg)
//                                .setBackgroundColor(Color.parseColor("#E50027"))
//                                .setTextColor(Color.parseColor("#FFFFFF"))
//                                .setCornerRadius(8f)
//                                .setDismissOnClick(true)
//                                .setCancelable(true)
//                                .setGravity(Gravity.BOTTOM)
//                                .show();
//
//                    }
//                }
//
//            }
//
//            public void beforeTextChanged(CharSequence s, int start,
//                                          int count, int after) {
//                // TODO Auto-generated method stub
//
//            }
//
//            public void afterTextChanged(Editable s) {
//                // TODO Auto-generated method stub
//
//            }
//
//        });
//
//
//        confirmPasswordET.addTextChangedListener(new TextWatcher() {
//
//            public void onTextChanged(CharSequence s, int start, int before, int count) {
//                // TODO Auto-generated method stub
//
//                String str = confirmPasswordET.getText().toString();
//                if (str.equals("")) {
//
//                } else {
//
//                    if (confirmPasswordET.getText().toString().length() >= 4) {
//                        String msg = "Please Enter Password in 4 digit";
//                        Tooltip tooltip = new Tooltip.Builder(confirmPasswordET)
//                                .setText(msg)
//                                .setBackgroundColor(Color.parseColor("#E50027"))
//                                .setTextColor(Color.parseColor("#FFFFFF"))
//                                .setCornerRadius(8f)
//                                .setDismissOnClick(true)
//                                .setCancelable(true)
//                                .setGravity(Gravity.BOTTOM)
//                                .show();
//
//                    }
//                }
//
//            }
//
//            public void beforeTextChanged(CharSequence s, int start,
//                                          int count, int after) {
//                // TODO Auto-generated method stub
//
//            }
//
//            public void afterTextChanged(Editable s) {
//                // TODO Auto-generated method stub
//
//            }
//
//        });


        return v;
    }

    private void changePassword() {
        dialog.show();

        Map<String, String> item = new HashMap<>();
        // the POST parameters:
        item.put("process", "CHANGE_PASSWORD");
        item.put("old_password", currentPasswordET.getText().toString());
        item.put("new_password", newPasswordET.getText().toString());
        item.put("user_id", PrefsManager.read(PrefsManager.USERID, ""));
        item.put("plattype", Constant.plattype);
        item.put("user_msisdn", PrefsManager.read(PrefsManager.USERPONENUMBER, ""));

        new NetworkManager((Activity) mContext, ProfilePasswordFrag.this, "1", Constant.HomeUrl, item, PrefsManager.read(PrefsManager.USERTOKEN, ""));

    }


    @Override
    public void onSuccess(JSONObject res, String process) {
        Log.e("PasswordChangeRes", res.toString());
        dialog.dismiss();

        //Change Password
        if (process.equals("1")) {
            try {
                if (res.getString("rescode").equals("1")) {

                    final String message = res.getString("message");

                    BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(mContext, R.style.BottomSheetDialogTheme);

                    View bottomSheetView = LayoutInflater.from(mContext).inflate(R.layout.layout_error_bottom_sheet, null, false);

                    GifImageView errorImageView = (GifImageView) bottomSheetView.findViewById(R.id.errorImageView);
                    errorImageView.setVisibility(View.VISIBLE);
                    GifImageView serverErrorImageView = (GifImageView) bottomSheetView.findViewById(R.id.serverErrorImageView);
                    serverErrorImageView.setVisibility(View.GONE);
                    GifImageView parsingErrorImageView = (GifImageView) bottomSheetView.findViewById(R.id.parsingErrorImageView);
                    parsingErrorImageView.setVisibility(View.GONE);


                    TextView messageTV = (TextView) bottomSheetView.findViewById(R.id.messageTV);
                    messageTV.setText(message + "\nPlease Re-Login Again.");

                    Button settingBtn = (Button) bottomSheetView.findViewById(R.id.settingBtn);
                    settingBtn.setVisibility(View.VISIBLE);
                    settingBtn.setText("Logout");
                    settingBtn.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View view) {
                            bottomSheetDialog.dismiss();


                            PrefsManager.clear();


                            Intent homeIntent = new Intent(mContext, IntroSliderActivity.class);
                            homeIntent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK | Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
                            startActivity(homeIntent);
                            ((Activity) mContext).finish();

                        }
                    });


                    ImageView okBtn = (ImageView) bottomSheetView.findViewById(R.id.okBtn);
                    okBtn.setVisibility(View.GONE);


                    bottomSheetDialog.setContentView(bottomSheetView);
                    bottomSheetDialog.setCancelable(false);

                    bottomSheetDialog.show();


                } else {
                    String message = res.getString("message");
                    Utilss.showErrorDialog(mContext, message);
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
        Utilss.showErrorDialog(mContext, msg);

    }

}

package com.syntecx.pooledin.Fragments.Profile;

import android.Manifest;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Fragment;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.squareup.picasso.Picasso;
import com.syntecx.pooledin.Activities.Profile.ProfileActivity;
import com.syntecx.pooledin.Network.NetworkManager;
import com.syntecx.pooledin.Network.ResponseListner;
import com.syntecx.pooledin.Pref.PrefsManager;
import com.syntecx.pooledin.R;
import com.syntecx.pooledin.Utils.Constant;
import com.syntecx.pooledin.Utils.Utilss;
import com.theartofdev.edmodo.cropper.CropImage;
import com.theartofdev.edmodo.cropper.CropImageView;
import com.tooltip.Tooltip;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.RequestBody;
import pl.droidsonroids.gif.GifImageView;

import static android.app.Activity.RESULT_OK;


public class ProfileVerifyFrag extends Fragment implements ResponseListner {

    private Context mContext;

    //National Card
    LinearLayout nationalCardLayout;
    TextView nationalCardTV;
    String isNationalCard = "false";
    ImageView nationalCardFrontImageView, nationalCardBackImageView;
    ImageView addNationalCardFront, addNationalCardBack;

    //Income
    LinearLayout incomeLayout;
    TextView incomeTV;
    String isIncome = "false";
    ImageView incomeImageView;
    ImageView addIncome;


    //Address
    LinearLayout addressLayout;
    TextView addressTV;
    String isAddress = "false";
    ImageView addressImageView;
    ImageView addAddress;


    //Bank Card
    LinearLayout bankCardLayout;
    TextView bankCardTV;
    EditText bankNameET, accountTitleET, accountNumberET;
    Button submitBtn;


    Uri file_path;
    Uri cnic_front, cnic_back;
    Uri income_uri;
    Uri address_uri;

    String cameraPermission[];
    String storagePermission[];


    private ProgressDialog dialog;

    String nationalCardSide = "";

    String message = "";

    ImageView cnicStatus, incomeStatus, addressStatus, bankStatus;


    @Override
    public void onAttach(Context context) {
        super.onAttach(context);
        mContext = context;
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View v = inflater.inflate(R.layout.fragment_profile_verify, container, false);

        ProfileActivity.toolbarTitle.setText("Verifications");

        ProfileActivity.textOther.setVisibility(View.VISIBLE);
        ProfileActivity.editImageView.setVisibility(View.GONE);

        dialog = new ProgressDialog(mContext, R.style.MyTheme2);
        dialog.setCancelable(false);
        dialog.setProgressStyle(android.R.style.Widget_ProgressBar_Small);

        //camera permission
        cameraPermission = new String[]{Manifest.permission.CAMERA,
                Manifest.permission.WRITE_EXTERNAL_STORAGE};

        //storage permission
        storagePermission = new String[]{Manifest.permission.WRITE_EXTERNAL_STORAGE,
                Manifest.permission.WRITE_EXTERNAL_STORAGE};


        cnicStatus = (ImageView) v.findViewById(R.id.cnicStatus);
        incomeStatus = (ImageView) v.findViewById(R.id.incomeStatus);
        addressStatus = (ImageView) v.findViewById(R.id.addressStatus);
        bankStatus = (ImageView) v.findViewById(R.id.bankStatus);


        nationalCardLayout = (LinearLayout) v.findViewById(R.id.nationalCardLayout);
        nationalCardTV = (TextView) v.findViewById(R.id.nationalCardTV);
        LinearLayout NationalCardFirstLayout = (LinearLayout) v.findViewById(R.id.NationalCardFirstLayout);

        nationalCardFrontImageView = (ImageView) v.findViewById(R.id.nationalCardFrontImageView);
        nationalCardBackImageView = (ImageView) v.findViewById(R.id.nationalCardBackImageView);

        addNationalCardFront = (ImageView) v.findViewById(R.id.addNationalCardFront);
        addNationalCardFront.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                isNationalCard = "true";
                isIncome = "false";
                isAddress = "false";
                nationalCardSide = "back";
                Intent intent = CropImage.activity()
//                        .setAspectRatio(16,9)
                        .setGuidelines(CropImageView.Guidelines.ON) //enable image guideline
                        .getIntent(mContext);

                startActivityForResult(intent, CropImage.CROP_IMAGE_ACTIVITY_REQUEST_CODE);
            }
        });


        addNationalCardBack = (ImageView) v.findViewById(R.id.addNationalCardBack);
        addNationalCardBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                isNationalCard = "true";
                isIncome = "false";
                isAddress = "false";
                nationalCardSide = "back";
                Intent intent = CropImage.activity()
//                        .setAspectRatio(16,9)
                        .setGuidelines(CropImageView.Guidelines.ON) //enable image guideline
                        .getIntent(mContext);

                startActivityForResult(intent, CropImage.CROP_IMAGE_ACTIVITY_REQUEST_CODE);
            }
        });


        nationalCardTV.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if (NationalCardFirstLayout.getVisibility() == View.VISIBLE) {
                    NationalCardFirstLayout.setVisibility(View.GONE);
                    nationalCardTV.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.ic_keyboard_arrow_right_black_24dp, 0);
                    nationalCardLayout.setBackgroundResource(R.drawable.rectangular_expand_grey_shape);
                } else {
                    NationalCardFirstLayout.setVisibility(View.VISIBLE);
                    nationalCardTV.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.ic_arrow_down, 0);
                    nationalCardLayout.setBackgroundResource(R.drawable.expland);

                }


            }
        });


        incomeLayout = (LinearLayout) v.findViewById(R.id.incomeLayout);
        incomeTV = (TextView) v.findViewById(R.id.incomeTV);
        LinearLayout incomeFirstLayout = (LinearLayout) v.findViewById(R.id.incomeFirstLayout);

        incomeImageView = (ImageView) v.findViewById(R.id.incomeImageView);

        addIncome = (ImageView) v.findViewById(R.id.addIncome);
        addIncome.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                isNationalCard = "false";
                isIncome = "true";
                isAddress = "false";
                Intent intent = CropImage.activity()
//                        .setAspectRatio(16,9)
                        .setGuidelines(CropImageView.Guidelines.ON) //enable image guideline
                        .getIntent(mContext);

                startActivityForResult(intent, CropImage.CROP_IMAGE_ACTIVITY_REQUEST_CODE);
            }
        });


        incomeTV.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if (incomeFirstLayout.getVisibility() == View.VISIBLE) {
                    incomeFirstLayout.setVisibility(View.GONE);
                    incomeTV.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.ic_keyboard_arrow_right_black_24dp, 0);
                    incomeLayout.setBackgroundResource(R.drawable.rectangular_expand_grey_shape);
                } else {
                    incomeFirstLayout.setVisibility(View.VISIBLE);
                    incomeTV.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.ic_arrow_down, 0);
                    incomeLayout.setBackgroundResource(R.drawable.expland);

                }


            }
        });


        addressLayout = (LinearLayout) v.findViewById(R.id.addressLayout);
        addressTV = (TextView) v.findViewById(R.id.addressTV);
        LinearLayout addressFirstLayout = (LinearLayout) v.findViewById(R.id.addressFirstLayout);

        addressImageView = (ImageView) v.findViewById(R.id.addressImageView);

        addAddress = (ImageView) v.findViewById(R.id.addAddress);
        addAddress.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                isNationalCard = "false";
                isIncome = "false";
                isAddress = "true";
                Intent intent = CropImage.activity()
//                        .setAspectRatio(16,9)
                        .setGuidelines(CropImageView.Guidelines.ON) //enable image guideline
                        .getIntent(mContext);

                startActivityForResult(intent, CropImage.CROP_IMAGE_ACTIVITY_REQUEST_CODE);
            }
        });


        addressTV.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if (addressFirstLayout.getVisibility() == View.VISIBLE) {
                    addressFirstLayout.setVisibility(View.GONE);
                    addressTV.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.ic_keyboard_arrow_right_black_24dp, 0);
                    addressLayout.setBackgroundResource(R.drawable.rectangular_expand_grey_shape);
                } else {
                    addressFirstLayout.setVisibility(View.VISIBLE);
                    addressTV.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.ic_arrow_down, 0);
                    addressLayout.setBackgroundResource(R.drawable.expland);

                }


            }
        });


        LinearLayout BankCardFirstLayout = (LinearLayout) v.findViewById(R.id.BankCardFirstLayout);

        bankCardLayout = (LinearLayout) v.findViewById(R.id.bankCardLayout);
        bankCardTV = (TextView) v.findViewById(R.id.bankCardTV);


        bankCardTV.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if (BankCardFirstLayout.getVisibility() == View.VISIBLE) {
                    BankCardFirstLayout.setVisibility(View.GONE);
                    bankCardTV.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.ic_arrow_down, 0);
                    bankCardLayout.setBackgroundResource(R.drawable.rectangular_expand_grey_shape);
                } else {
                    BankCardFirstLayout.setVisibility(View.VISIBLE);
                    bankCardTV.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.ic_arrow_down, 0);
                    bankCardLayout.setBackgroundResource(R.drawable.expland);

                }

            }
        });

        bankNameET = (EditText) v.findViewById(R.id.bankNameET);
        accountTitleET = (EditText) v.findViewById(R.id.accountTitleET);
        accountNumberET = (EditText) v.findViewById(R.id.accountNumberET);

        submitBtn = (Button) v.findViewById(R.id.submitBtn);
        submitBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (bankNameET.getText().toString().equals("")) {
                    Tooltip tooltip = new Tooltip.Builder(bankNameET)
                            .setText("Bank Name is *mandatory.!")
                            .setBackgroundColor(Color.parseColor("#E50027"))
                            .setTextColor(Color.parseColor("#FFFFFF"))
                            .setCornerRadius(8f)
                            .setDismissOnClick(true)
                            .setCancelable(true)
                            .setGravity(Gravity.BOTTOM)
                            .show();
                } else if (accountTitleET.getText().toString().equals("")) {
                    Tooltip tooltip = new Tooltip.Builder(accountTitleET)
                            .setText("Account Title is *mandatory.!")
                            .setBackgroundColor(Color.parseColor("#E50027"))
                            .setTextColor(Color.parseColor("#FFFFFF"))
                            .setCornerRadius(8f)
                            .setDismissOnClick(true)
                            .setCancelable(true)
                            .setGravity(Gravity.BOTTOM)
                            .show();
                } else if (accountNumberET.getText().toString().equals("")) {
                    Tooltip tooltip = new Tooltip.Builder(accountNumberET)
                            .setText("Account Number is *mandatory.!")
                            .setBackgroundColor(Color.parseColor("#E50027"))
                            .setTextColor(Color.parseColor("#FFFFFF"))
                            .setCornerRadius(8f)
                            .setDismissOnClick(true)
                            .setCancelable(true)
                            .setGravity(Gravity.BOTTOM)
                            .show();
                } else {
                    if (Utilss.IsInternetAvailable(mContext)) {
                        uploadBankDetail();
                    } else {
                        Utilss.showNoInternetDialog(mContext);
                    }
                }
            }
        });


        String frontCnic = PrefsManager.read(PrefsManager.cnic_front, "");
        String backCnic = PrefsManager.read(PrefsManager.cnic_back, "");
        String income = PrefsManager.read(PrefsManager.income, "");
        String address = PrefsManager.read(PrefsManager.address, "");
        String bankAccount = PrefsManager.read(PrefsManager.IsAccount, "");


        if (frontCnic.equals("")) {

        } else {

            Picasso.with(mContext).load(frontCnic)
                    .placeholder(R.drawable.loading)
                    .error(R.drawable.loading)
                    .into(nationalCardFrontImageView);
        }

        if (backCnic.equals("")) {
        } else {
            Picasso.with(mContext).load(backCnic)
                    .placeholder(R.drawable.loading)
                    .error(R.drawable.loading)
                    .into(nationalCardBackImageView);
        }


        if (frontCnic.equals("")) {
            //cnicStatus.setImageResource(R.drawable.cancel_red);
            if (backCnic.equals("")) {
                cnicStatus.setImageResource(R.drawable.cancel_red);


            } else {
                cnicStatus.setImageResource(R.drawable.verify);
            }

        } else {
            if (backCnic.equals("")) {
                cnicStatus.setImageResource(R.drawable.cancel_red);


            } else {
                cnicStatus.setImageResource(R.drawable.verify);
            }
        }

        if (income.equals("")) {
            incomeStatus.setImageResource(R.drawable.cancel_red);
        } else {
            incomeStatus.setImageResource(R.drawable.verify);
            Picasso.with(mContext).load(income)
                    .placeholder(R.drawable.loading)
                    .error(R.drawable.loading)
                    .into(incomeImageView);
        }


        if (address.equals("")) {
            addressStatus.setImageResource(R.drawable.cancel_red);
        } else {
            addressStatus.setImageResource(R.drawable.verify);
            Picasso.with(mContext).load(address)
                    .placeholder(R.drawable.loading)
                    .error(R.drawable.loading)
                    .into(addressImageView);
        }


        if (bankAccount.equals("true")) {
            bankStatus.setImageResource(R.drawable.verify);
            accountTitleET.setText(PrefsManager.read(PrefsManager.ac_title, ""));
            bankNameET.setText(PrefsManager.read(PrefsManager.ac_bank_name, ""));
            accountNumberET.setText(PrefsManager.read(PrefsManager.ac_number, ""));

            accountNumberET.setEnabled(false);
            bankNameET.setEnabled(false);
            accountTitleET.setEnabled(false);
            submitBtn.setVisibility(View.GONE);

        } else {
            bankStatus.setImageResource(R.drawable.cancel_red);
        }

        return v;
    }


    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        //get cropped image

        if (requestCode == CropImage.CROP_IMAGE_ACTIVITY_REQUEST_CODE) {
            CropImage.ActivityResult result = CropImage.getActivityResult(data);
            if (resultCode == RESULT_OK) {

                if (data != null) {
                    Uri resultUri = result.getUri();  //get image uri
                    file_path = resultUri;    // set ImageUrl

                    if (isNationalCard.equals("true")) {

                        if (nationalCardSide.equals("front")) {
                            nationalCardFrontImageView.setImageURI(resultUri);
                            cnic_front = file_path;
                            uploadNationalCardFrontImage();
                        } else if (nationalCardSide.equals("back")) {
                            nationalCardBackImageView.setImageURI(resultUri);
                            cnic_back = file_path;
                            uploadNationalCardBackImage();
                        }


                    } else if (isIncome.equals("true")) {
                        incomeImageView.setVisibility(View.VISIBLE);
                        incomeImageView.setImageURI(resultUri);
                        income_uri = file_path;
                        uploadIncomeImage();
                    } else if (isAddress.equals("true")) {
                        addressImageView.setVisibility(View.VISIBLE);
                        addressImageView.setImageURI(resultUri);
                        address_uri = file_path;
                        uploadAddressImage();
                    }


                }
            } else if (requestCode == CropImage.CROP_IMAGE_ACTIVITY_RESULT_ERROR_CODE) {
                Exception error = result.getError();
                Toast.makeText(mContext, "" + error, Toast.LENGTH_SHORT).show();
            }
        }
    }


    private void uploadNationalCardFrontImage() {
        dialog.show();

        Thread t = new Thread(new Runnable() {
            @Override
            public void run() {

                File f = new File(cnic_front.getPath());
                String content_type = "multipart/mixed";

                String file_path = f.getAbsolutePath();
                OkHttpClient client = new OkHttpClient();
                OkHttpClient.Builder builder = new OkHttpClient.Builder();

                //protocols
                List<Protocol> protocols = new ArrayList<Protocol>();
                protocols.add(Protocol.HTTP_1_1);
                protocols.add(Protocol.HTTP_2);
                builder.protocols(protocols);


                builder.connectTimeout(100, TimeUnit.SECONDS);
                builder.readTimeout(100, TimeUnit.SECONDS);
                builder.writeTimeout(100, TimeUnit.SECONDS);
                client = builder.build();
                RequestBody file_body = RequestBody.create(MediaType.parse(content_type), f);


                RequestBody request_body = new MultipartBody.Builder()
                        .setType(MultipartBody.FORM)
                        .addFormDataPart("type", content_type)
                        .addFormDataPart("cnic_front", file_path.substring(file_path.lastIndexOf("/") + 1), file_body)
                        .addFormDataPart("cnic_back", "")
                        .addFormDataPart("income", "")
                        .addFormDataPart("process", "UPDATE_IDENTIFICATION")
                        .addFormDataPart("user_id", PrefsManager.read(PrefsManager.USERID, ""))
                        .addFormDataPart("user_msisdn", PrefsManager.read(PrefsManager.USERPONENUMBER, ""))
                        .addFormDataPart("plattype", Constant.plattype)
                        .addFormDataPart("user_cnic",PrefsManager.read(PrefsManager.USERCNIC,""))

                        .build();


                okhttp3.Request request = new okhttp3.Request.Builder()
                        .url(Constant.HomeUrl)
                        .post(request_body)
                        .header("User-Agent", "OkHttp Headers.java")
                        .addHeader("x-access-token", PrefsManager.read(PrefsManager.USERTOKEN, ""))

                        .build();

                try {
                    okhttp3.Response response = client.newCall(request).execute();
                    if (!response.isSuccessful()) {
                        throw new IOException("Error : " + response);

                    } else {
                        dialog.dismiss();
                        Log.e("response", response.message());

                        JSONObject jsonObject = null;
                        try {
                            jsonObject = new JSONObject(response.body().string());
                            String rescode = jsonObject.getString("rescode");

                            if (rescode.equals("1")) {

                                String msg = jsonObject.getString("message");
                                Log.e("Message", msg);


                                message = msg;


                                Intent profileIntent = new Intent(mContext, ProfileActivity.class);
                                startActivity(profileIntent);


                            } else {


                                String msg = jsonObject.getString("message");
                                Log.e("Message else", msg);

                                new Handler(Looper.getMainLooper()).post(new Runnable() {
                                    @Override
                                    public void run() {
                                        Log.e("Message else", msg);
                                        Utilss.showErrorDialog(mContext, msg);
                                    }
                                });
                            }


                        } catch (JSONException e) {
                            e.printStackTrace();
                        }


                    }
                } catch (IOException e) {
                    Log.e("Https", e.getMessage());
                    e.printStackTrace();
                    dialog.dismiss();
                }
            }
        });
        t.start();

    }


    public void showDialog() {

        BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(mContext, R.style.BottomSheetDialogTheme);

        View bottomSheetView = LayoutInflater.from(mContext).inflate(R.layout.layout_error_bottom_sheet, null, false);

        GifImageView errorImageView = (GifImageView) bottomSheetView.findViewById(R.id.errorImageView);
        errorImageView.setVisibility(View.VISIBLE);
        GifImageView serverErrorImageView = (GifImageView) bottomSheetView.findViewById(R.id.serverErrorImageView);
        serverErrorImageView.setVisibility(View.GONE);
        GifImageView parsingErrorImageView = (GifImageView) bottomSheetView.findViewById(R.id.parsingErrorImageView);
        parsingErrorImageView.setVisibility(View.GONE);


        TextView messageTV = (TextView) bottomSheetView.findViewById(R.id.messageTV);
        messageTV.setText(message);


        Button settingBtn = (Button) bottomSheetView.findViewById(R.id.settingBtn);
        settingBtn.setVisibility(View.VISIBLE);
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


        bottomSheetDialog.setContentView(bottomSheetView);
        bottomSheetDialog.setCancelable(false);

        bottomSheetDialog.show();

    }


    private void uploadNationalCardBackImage() {
        dialog.show();

        Thread t = new Thread(new Runnable() {
            @Override
            public void run() {

                File f = new File(cnic_back.getPath());
                String content_type = "multipart/mixed";

                String file_path = f.getAbsolutePath();
                OkHttpClient client = new OkHttpClient();
                OkHttpClient.Builder builder = new OkHttpClient.Builder();

                //protocols
                List<Protocol> protocols = new ArrayList<Protocol>();
                protocols.add(Protocol.HTTP_1_1);
                protocols.add(Protocol.HTTP_2);
                builder.protocols(protocols);


                builder.connectTimeout(100, TimeUnit.SECONDS);
                builder.readTimeout(100, TimeUnit.SECONDS);
                builder.writeTimeout(100, TimeUnit.SECONDS);
                client = builder.build();
                RequestBody file_body = RequestBody.create(MediaType.parse(content_type), f);


                RequestBody request_body = new MultipartBody.Builder()
                        .setType(MultipartBody.FORM)
                        .addFormDataPart("type", content_type)
                        .addFormDataPart("cnic_back", file_path.substring(file_path.lastIndexOf("/") + 1), file_body)
                        .addFormDataPart("cnic_front", "")
                        .addFormDataPart("income", "")
                        .addFormDataPart("process", "UPDATE_IDENTIFICATION")
                        .addFormDataPart("user_id", PrefsManager.read(PrefsManager.USERID, ""))
                        .addFormDataPart("user_msisdn", PrefsManager.read(PrefsManager.USERPONENUMBER, ""))
                        .addFormDataPart("plattype", Constant.plattype)
                        .addFormDataPart("user_cnic",PrefsManager.read(PrefsManager.USERCNIC,""))

                        .build();


                okhttp3.Request request = new okhttp3.Request.Builder()
                        .url(Constant.HomeUrl)
                        .post(request_body)
                        .header("User-Agent", "OkHttp Headers.java")
                        .addHeader("x-access-token", PrefsManager.read(PrefsManager.USERTOKEN, ""))

                        .build();

                try {
                    okhttp3.Response response = client.newCall(request).execute();
                    if (!response.isSuccessful()) {
                        throw new IOException("Error : " + response);

                    } else {
                        dialog.dismiss();
                        Log.e("response", response.message());

                        JSONObject jsonObject = null;
                        try {
                            jsonObject = new JSONObject(response.body().string());
                            String rescode = jsonObject.getString("rescode");

                            if (rescode.equals("1")) {

                                String msg = jsonObject.getString("message");
                                Log.e("Message", msg);


                                message = msg;

                                Intent profileIntent = new Intent(mContext, ProfileActivity.class);
                                startActivity(profileIntent);

                            } else {


                                String msg = jsonObject.getString("message");
                                Log.e("Message else", msg);

                                new Handler(Looper.getMainLooper()).post(new Runnable() {
                                    @Override
                                    public void run() {
                                        Log.e("Message else", msg);
                                        Utilss.showErrorDialog(mContext, msg);
                                    }
                                });
                            }


                        } catch (JSONException e) {
                            e.printStackTrace();
                        }


                    }
                } catch (IOException e) {
                    Log.e("Https", e.getMessage());
                    e.printStackTrace();
                    dialog.dismiss();
                }
            }
        });
        t.start();

    }


    private void uploadIncomeImage() {
        dialog.show();

        Thread t = new Thread(new Runnable() {
            @Override
            public void run() {

                File f = new File(income_uri.getPath());
                String content_type = "multipart/mixed";

                String file_path = f.getAbsolutePath();
                OkHttpClient client = new OkHttpClient();
                OkHttpClient.Builder builder = new OkHttpClient.Builder();

                //protocols
                List<Protocol> protocols = new ArrayList<Protocol>();
                protocols.add(Protocol.HTTP_1_1);
                protocols.add(Protocol.HTTP_2);
                builder.protocols(protocols);


                builder.connectTimeout(100, TimeUnit.SECONDS);
                builder.readTimeout(100, TimeUnit.SECONDS);
                builder.writeTimeout(100, TimeUnit.SECONDS);
                client = builder.build();
                RequestBody file_body = RequestBody.create(MediaType.parse(content_type), f);


                RequestBody request_body = new MultipartBody.Builder()
                        .setType(MultipartBody.FORM)
                        .addFormDataPart("type", content_type)
                        .addFormDataPart("income", file_path.substring(file_path.lastIndexOf("/") + 1), file_body)
                        .addFormDataPart("cnic_front", "")
                        .addFormDataPart("cnic_back", "")
                        .addFormDataPart("address", "")
                        .addFormDataPart("process", "UPDATE_IDENTIFICATION")
                        .addFormDataPart("user_id", PrefsManager.read(PrefsManager.USERID, ""))
                        .addFormDataPart("user_msisdn", PrefsManager.read(PrefsManager.USERPONENUMBER, ""))
                        .addFormDataPart("plattype", Constant.plattype)
                        .addFormDataPart("user_cnic",PrefsManager.read(PrefsManager.USERCNIC,""))

                        .build();


                okhttp3.Request request = new okhttp3.Request.Builder()
                        .url(Constant.HomeUrl)
                        .post(request_body)
                        .header("User-Agent", "OkHttp Headers.java")
                        .addHeader("x-access-token", PrefsManager.read(PrefsManager.USERTOKEN, ""))

                        .build();

                try {
                    okhttp3.Response response = client.newCall(request).execute();
                    if (!response.isSuccessful()) {
                        throw new IOException("Error : " + response);

                    } else {
                        dialog.dismiss();
                        Log.e("response", response.message());

                        JSONObject jsonObject = null;
                        try {
                            jsonObject = new JSONObject(response.body().string());
                            String rescode = jsonObject.getString("rescode");

                            if (rescode.equals("1")) {

                                String msg = jsonObject.getString("message");
                                Log.e("Message", msg);


                                message = msg;

                                Intent profileIntent = new Intent(mContext, ProfileActivity.class);
                                startActivity(profileIntent);


                            } else {


                                String msg = jsonObject.getString("message");
                                Log.e("Message else", msg);

                                new Handler(Looper.getMainLooper()).post(new Runnable() {
                                    @Override
                                    public void run() {
                                        Log.e("Message else", msg);
                                        Utilss.showDialog(mContext, msg);
                                    }
                                });
                            }


                        } catch (JSONException e) {
                            e.printStackTrace();
                        }


                    }
                } catch (IOException e) {
                    Log.e("Https", e.getMessage());
                    e.printStackTrace();
                    dialog.dismiss();
                }
            }
        });
        t.start();

    }


    private void uploadAddressImage() {
        dialog.show();

        Thread t = new Thread(new Runnable() {
            @Override
            public void run() {

                File f = new File(address_uri.getPath());
                String content_type = "multipart/mixed";

                String file_path = f.getAbsolutePath();
                OkHttpClient client = new OkHttpClient();
                OkHttpClient.Builder builder = new OkHttpClient.Builder();

                //protocols
                List<Protocol> protocols = new ArrayList<Protocol>();
                protocols.add(Protocol.HTTP_1_1);
                protocols.add(Protocol.HTTP_2);
                builder.protocols(protocols);


                builder.connectTimeout(100, TimeUnit.SECONDS);
                builder.readTimeout(100, TimeUnit.SECONDS);
                builder.writeTimeout(100, TimeUnit.SECONDS);
                client = builder.build();
                RequestBody file_body = RequestBody.create(MediaType.parse(content_type), f);


                RequestBody request_body = new MultipartBody.Builder()
                        .setType(MultipartBody.FORM)
                        .addFormDataPart("type", content_type)
                        .addFormDataPart("address", file_path.substring(file_path.lastIndexOf("/") + 1), file_body)
                        .addFormDataPart("cnic_front", "")
                        .addFormDataPart("cnic_back", "")
                        .addFormDataPart("process", "UPDATE_IDENTIFICATION")
                        .addFormDataPart("user_id", PrefsManager.read(PrefsManager.USERID, ""))
                        .addFormDataPart("user_msisdn", PrefsManager.read(PrefsManager.USERPONENUMBER, ""))
                        .addFormDataPart("plattype", Constant.plattype)
                        .addFormDataPart("user_cnic",PrefsManager.read(PrefsManager.USERCNIC,""))

                        .build();


                okhttp3.Request request = new okhttp3.Request.Builder()
                        .url(Constant.HomeUrl)
                        .post(request_body)
                        .header("User-Agent", "OkHttp Headers.java")
                        .addHeader("x-access-token", PrefsManager.read(PrefsManager.USERTOKEN, ""))

                        .build();

                try {
                    okhttp3.Response response = client.newCall(request).execute();
                    if (!response.isSuccessful()) {
                        throw new IOException("Error : " + response);

                    } else {
                        dialog.dismiss();
                        Log.e("response", response.message());

                        JSONObject jsonObject = null;
                        try {
                            jsonObject = new JSONObject(response.body().string());
                            String rescode = jsonObject.getString("rescode");

                            if (rescode.equals("1")) {

                                String msg = jsonObject.getString("message");
                                Log.e("Message", msg);


                                message = msg;

                                Intent profileIntent = new Intent(mContext, ProfileActivity.class);
                                startActivity(profileIntent);


                            } else {


                                String msg = jsonObject.getString("message");
                                Log.e("Message else", msg);

                                new Handler(Looper.getMainLooper()).post(new Runnable() {
                                    @Override
                                    public void run() {
                                        Log.e("Message else", msg);
                                        Utilss.showDialog(mContext, msg);
                                    }
                                });
                            }


                        } catch (JSONException e) {
                            e.printStackTrace();
                        }


                    }
                } catch (IOException e) {
                    Log.e("Https", e.getMessage());
                    e.printStackTrace();
                    dialog.dismiss();
                }
            }
        });
        t.start();

    }


    private void userProfile() {

        dialog.show();

        Map<String, String> item = new HashMap<>();
        // the POST parameters:
        item.put("process", "VIEW_USER_PROFILE");
        item.put("user_id", PrefsManager.read(PrefsManager.USERID, ""));
        item.put("plattype", Constant.plattype);


        new NetworkManager(((Activity) mContext), ProfileVerifyFrag.this, "1", Constant.HomeUrl, item, PrefsManager.read(PrefsManager.USERTOKEN, ""));

    }


    public void uploadBankDetail() {
        dialog.show();

        Map<String, String> item = new HashMap<>();
        // the POST parameters:
        item.put("process", "UPDATE_ACCOUNT");
        item.put("user_id", PrefsManager.read(PrefsManager.USERID, ""));
        item.put("plattype", Constant.plattype);
        item.put("user_msisdn", PrefsManager.read(PrefsManager.USERPONENUMBER, ""));
        item.put("bank_name", bankNameET.getText().toString());
        item.put("account_title", accountTitleET.getText().toString());
        item.put("account_number", accountNumberET.getText().toString());
        item.put("user_cnic", PrefsManager.read(PrefsManager.USERCNIC, ""));




        new NetworkManager(((Activity) mContext), ProfileVerifyFrag.this, "2", Constant.HomeUrl, item, PrefsManager.read(PrefsManager.USERTOKEN, ""));

    }


    @SuppressLint("ResourceAsColor")
    @Override
    public void onSuccess(JSONObject res, String process) {
        Log.e("UserProfileVerifyFrag", res.toString());
        dialog.dismiss();

        try {


            //UserProfile
            if (process.equals("1")) {
                if (res.getString("rescode").equals("1")) {

                    JSONArray ar = res.getJSONArray("data");

                    for (int i = 0; i < ar.length(); i++) {

                        JSONObject js = ar.getJSONObject(i);

                        String user_id = js.getString("user_id");
                        String prof_name = js.getString("prof_name");
                        String prof_dob = js.getString("prof_dob");
                        String prof_gender = js.getString("prof_gender");
                        String prof_occupation_id = js.getString("prof_occupation_id");
                        String prof_occupation_name = js.getString("prof_occupation_name");
                        String prof_cnic = js.getString("prof_cnic");
                        String prof_image = js.getString("prof_image");
                        String cnic_front = js.getString("cnic_front");
                        String cnic_back = js.getString("cnic_back");
                        String income = js.getString("income");

                        String salary = js.getString("salary");
                        String address = js.getString("address");
                        PrefsManager.write(PrefsManager.address, address);


                        PrefsManager.write(PrefsManager.prof_name, prof_name);
                        PrefsManager.write(PrefsManager.prof_dob, prof_dob);
                        PrefsManager.write(PrefsManager.prof_gender, prof_gender);
                        PrefsManager.write(PrefsManager.prof_occupation_id, prof_occupation_id);
                        PrefsManager.write(PrefsManager.prof_occupation_id, prof_occupation_id);
                        PrefsManager.write(PrefsManager.prof_occupation_name, prof_occupation_name);
                        PrefsManager.write(PrefsManager.prof_cnic, prof_cnic);
                        PrefsManager.write(PrefsManager.prof_image, prof_image);

                        PrefsManager.write(PrefsManager.cnic_front, cnic_front);
                        PrefsManager.write(PrefsManager.cnic_back, cnic_back);
                        PrefsManager.write(PrefsManager.income, income);
                        PrefsManager.write(PrefsManager.salary, salary);


                        JSONArray ar1 = js.getJSONArray("interests");

                        for (int ia = 0; ia < ar1.length(); ia++) {

                            JSONObject jsa = ar1.getJSONObject(ia);

                            String interest_id = jsa.getString("interest_id");
                            String interest_name = jsa.getString("interest_name");


                        }

                        JSONArray ar2 = js.getJSONArray("accounts");

                        for (int iaa = 0; iaa < ar2.length(); iaa++) {

                            PrefsManager.write(PrefsManager.IsAccount, "true");

                            JSONObject jsaa = ar2.getJSONObject(iaa);

                            String acc_id = jsaa.getString("acc_id");
                            String ac_bank_name = jsaa.getString("ac_bank_name");
                            String ac_bank_code = jsaa.getString("ac_bank_code");
                            String ac_title = jsaa.getString("ac_title");
                            String ac_number = jsaa.getString("ac_number");
                            String ac_status = jsaa.getString("ac_status");


                            bankNameET.setText(ac_bank_name);
                            accountNumberET.setText(ac_number);
                            accountTitleET.setText(ac_title);

                            PrefsManager.write(PrefsManager.ac_number, ac_number);
                            PrefsManager.write(PrefsManager.ac_bank_name, ac_bank_name);
                            PrefsManager.write(PrefsManager.ac_title, ac_title);


                        }


                        if (cnic_front.equals("")) {
                        } else {
                            Picasso.with(mContext).load(cnic_front)
                                    .placeholder(R.drawable.loading)
                                    .error(R.drawable.loading)
                                    .into(nationalCardFrontImageView);
                        }

                        if (cnic_back.equals("")) {
                        } else {
                            Picasso.with(mContext).load(cnic_back)
                                    .placeholder(R.drawable.loading)
                                    .error(R.drawable.loading)
                                    .into(nationalCardBackImageView);
                        }


                    }


                } else {
                    dialog.dismiss();
                    String message = res.getString("message");
                    Utilss.showErrorDialog(mContext, message);
                }
            }


            //Update Bank Detail
            else if (process.equals("2")) {
                if (res.getString("rescode").equals("1")) {


                    Intent profileIntent = new Intent(mContext, ProfileActivity.class);
                    startActivity(profileIntent);

                } else {
                    dialog.dismiss();
                    String message = res.getString("message");
                    Utilss.showErrorDialog(mContext, message);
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
        Utilss.showErrorDialog(mContext, msg);

    }


}

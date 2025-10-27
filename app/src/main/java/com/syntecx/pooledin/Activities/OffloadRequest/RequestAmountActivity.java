package com.syntecx.pooledin.Activities.OffloadRequest;

import android.annotation.SuppressLint;
import android.app.ProgressDialog;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.syntecx.pooledin.Network.NetworkManager;
import com.syntecx.pooledin.Network.ResponseListner;
import com.syntecx.pooledin.Pref.PrefsManager;
import com.syntecx.pooledin.R;
import com.syntecx.pooledin.Utils.Constant;
import com.syntecx.pooledin.Utils.Utilss;
import com.tooltip.Tooltip;

import org.json.JSONException;
import org.json.JSONObject;

import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.HashMap;
import java.util.Map;

import pl.droidsonroids.gif.GifImageView;

public class RequestAmountActivity extends AppCompatActivity implements ResponseListner {

    SeekBar postPaidMinSeekBar;

    int progadadVa;

    int maxValue;

    String asas = "false";

    private ProgressDialog dialog;

    TextView postPaidAvailableMinTV;
    TextView totalAmountTV, requestAmountTV, walletAmountTV;
    EditText use;
    String walletAmount;
    String requestedAmount;
    int totalAmount;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_request_amount);

        ImageView arrow = (ImageView) findViewById(R.id.arrow);
        arrow.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
                finish();
            }
        });

        TextView toolbarTitle = (TextView) findViewById(R.id.toolbarTitle);
        toolbarTitle.setText("Offload Request");


        dialog = new ProgressDialog(RequestAmountActivity.this, R.style.MyTheme2);
        dialog.setCancelable(false);
        dialog.setProgressStyle(android.R.style.Widget_ProgressBar_Small);

        postPaidMinSeekBar = (SeekBar) findViewById(R.id.postPaidMinSeekBar);

        postPaidAvailableMinTV = (TextView) findViewById(R.id.postPaidAvailableMinTV);

        totalAmountTV = (TextView) findViewById(R.id.totalAmountTV);


        use = (EditText) findViewById(R.id.use);
        TextView amountSelect = (TextView) findViewById(R.id.amountSelect);


        use.addTextChangedListener(new TextWatcher() {

            public void onTextChanged(CharSequence s, int start, int before, int count) {
                // TODO Auto-generated method stub


                String str = use.getText().toString();
                if (str.equals("")) {

                } else {


                    int total = maxValue;
                    int update = Integer.parseInt(use.getText().toString());


                    if (update > total) {
                        String msg = "Enter advance amount less than total amount ";
                        Tooltip tooltip = new Tooltip.Builder(use)
                                .setText(msg)
                                .setBackgroundColor(Color.parseColor("#E50027"))
                                .setTextColor(Color.parseColor("#FFFFFF"))
                                .setCornerRadius(8f)
                                .setDismissOnClick(true)
                                .setCancelable(true)
                                .setGravity(Gravity.BOTTOM)
                                .show();


                    }
                }


                if (use.getText().toString().length() >= 1) {

                    Integer enteredProgress = Integer.valueOf(s.toString());

                    NumberFormat formatter = new DecimalFormat("#,###");
                    double myNumber = enteredProgress;
                    String formattedNumber = formatter.format(myNumber);
                    amountSelect.setText("Rs. " + formattedNumber);

                    progadadVa = enteredProgress;

                    postPaidMinSeekBar.setProgress(enteredProgress);


                } else {
                    if (use.getText().toString().equals("0") || use.getHint().toString().equals("0")) {
                        amountSelect.setText("Rs. " + "0");
                        Utilss.hideKeyboard(RequestAmountActivity.this);


                    }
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


        postPaidMinSeekBar.setMax(maxValue);
        postPaidMinSeekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress,
                                          boolean fromUser) {


                String s = String.valueOf(progress);


                NumberFormat formatter = new DecimalFormat("#,###");
                double myNumber = Double.parseDouble(s);
                String formattedNumber = formatter.format(myNumber);
                amountSelect.setText("Rs. " + formattedNumber);

                int pos = use.getText().length();
                use.setSelection(pos);


                if (asas.equals("true")) {
                    use.setText(s);
                    // use.setHint(s);
                }


            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {
                // Toast.makeText(getApplicationContext(),"seekbar touch started!", Toast.LENGTH_SHORT).show();
                asas = "true";

            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {
                //Toast.makeText(getApplicationContext(),"seekbar touch stopped!", Toast.LENGTH_SHORT).show();
                asas = "false";
            }
        });

        Button requestBtn = (Button) findViewById(R.id.requestBtn);
        requestBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if (use.getText().toString().equals("0")) {

                    Utilss.showErrorDialog(RequestAmountActivity.this, "Please Select Amount to Advance for Request Pool Advance");

                } else {

                    BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(RequestAmountActivity.this, R.style.BottomSheetDialogTheme);

                    View bottomSheetView = LayoutInflater.from(RequestAmountActivity.this).inflate(R.layout.layout_error_bottom_sheet, null, false);

                    GifImageView errorImageView = (GifImageView) bottomSheetView.findViewById(R.id.errorImageView);
                    errorImageView.setVisibility(View.VISIBLE);
                    GifImageView serverErrorImageView = (GifImageView) bottomSheetView.findViewById(R.id.serverErrorImageView);
                    serverErrorImageView.setVisibility(View.GONE);
                    GifImageView parsingErrorImageView = (GifImageView) bottomSheetView.findViewById(R.id.parsingErrorImageView);
                    parsingErrorImageView.setVisibility(View.GONE);

                    String ass = amountSelect.getText().toString();

                    TextView messageTV = (TextView) bottomSheetView.findViewById(R.id.messageTV);
                    messageTV.setText("Are you sure to Offload Request Amount" + " [ " + ass + " ] ?");

                    Button settingBtn = (Button) bottomSheetView.findViewById(R.id.settingBtn);
                    settingBtn.setVisibility(View.VISIBLE);
                    settingBtn.setText("Request");
                    settingBtn.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View view) {
                            bottomSheetDialog.dismiss();





                            if (Utilss.IsInternetAvailable(RequestAmountActivity.this)) {
                                requestAmountSubmit();
                            } else {
                                Utilss.showNoInternetDialog(RequestAmountActivity.this);
                            }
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


        });


        if (Utilss.IsInternetAvailable(RequestAmountActivity.this)) {
            myWallet();
        } else {
            Utilss.showNoInternetDialog(RequestAmountActivity.this);
        }


    }

    private void myWallet() {


        dialog.show();

        Map<String, String> item = new HashMap<>();
        // the POST parameters:
        item.put("process", "MY_WALLET");
        item.put("user_id", PrefsManager.read(PrefsManager.USERID, ""));
        //item.put("user_msisdn", PrefsManager.read(PrefsManager.USERPONENUMBER, ""));
        item.put("plattype", Constant.plattype);

        new NetworkManager(RequestAmountActivity.this, RequestAmountActivity.this, "11", Constant.HomeUrl, item, PrefsManager.read(PrefsManager.USERTOKEN, ""));

    }


    public void requestAmountSubmit() {

        dialog.show();

        Map<String, String> item = new HashMap<>();
        // the POST parameters:
        item.put("process", "PAYMENT_OFFLOAD_REQ");
        item.put("user_id", PrefsManager.read(PrefsManager.USERID, ""));
        item.put("plattype", Constant.plattype);
        item.put("org_id", PrefsManager.read(PrefsManager.org_id, ""));
        item.put("req_amount", use.getText().toString());


        new NetworkManager(RequestAmountActivity.this, RequestAmountActivity.this, "1", Constant.HomeUrl, item, PrefsManager.read(PrefsManager.USERTOKEN, ""));

    }

    @SuppressLint("ResourceAsColor")
    @Override
    public void onSuccess(JSONObject res, String process) {
        Log.e("ReqtAmountResponse", res.toString());
        dialog.dismiss();

        try {

            if (process.equals("11")) {
                if (res.getString("rescode").equals("1")) {

                    JSONObject obj = res.getJSONObject("data");

                    String amount = obj.getString("amount");
                    if (amount.equals("") || amount.equals("null")) {
                        walletAmount = "0";
                    } else {
                        walletAmount = amount;
                    }

                    String requested_amount = obj.getString("requested_amount");

                    if (requested_amount.equals("") || requested_amount.equals("null")) {
                        requestedAmount = "0";
                    } else {
                        requestedAmount = requested_amount;
                    }


                    int a = Integer.parseInt(walletAmount);
                    int b = Integer.parseInt(requestedAmount);

                    totalAmount = a - b;
                    NumberFormat formattera = new DecimalFormat("#,###");
                    double myNumbera = totalAmount;
                    String formattedNumbera = formattera.format(myNumbera);
                    totalAmountTV.setText("Total Amount\n\nRs. " + formattedNumbera);
                    postPaidAvailableMinTV.setText("Rs. " + formattedNumbera);
                    maxValue = totalAmount;
                    postPaidMinSeekBar.setMax(maxValue);


                    NumberFormat formatteraaa = new DecimalFormat("#,###");
                    double myNumberaaaa = Double.parseDouble(requestedAmount);
                    String formattedNumbera1 = formatteraaa.format(myNumberaaaa);
                    requestAmountTV = (TextView) findViewById(R.id.requestAmountTV);
                    requestAmountTV.setText("Rs. " + formattedNumbera1);

                    walletAmountTV = (TextView) findViewById(R.id.walletAmountTV);
                    NumberFormat formatterawa = new DecimalFormat("#,###");
                    double myNumberawa = Double.parseDouble(walletAmount);
                    String formattedNumberaa = formatterawa.format(myNumberawa);
                    walletAmountTV.setText("Rs. " + formattedNumberaa);


                } else {
                    String message = res.getString("message");
                    Utilss.showErrorDialog(RequestAmountActivity.this, message);
                }
            }

            //Request Pool Advance
            if (process.equals("1")) {
                if (res.getString("rescode").equals("1")) {

                    String data = res.getString("data");

                    String message = res.getString("message");
                    Utilss.showSuccessToast(message);

                    Intent list = new Intent(RequestAmountActivity.this, RequestAmountLogsActivity.class);
                    startActivity(list);
                    finish();


                } else {
                    dialog.dismiss();
                    String message = res.getString("message");
                    Utilss.showErrorDialog(RequestAmountActivity.this, message);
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
        Utilss.showErrorDialog(RequestAmountActivity.this, msg);

    }
}

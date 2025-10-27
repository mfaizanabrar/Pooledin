package com.syntecx.pooledin.Fragments.DashBoard;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Fragment;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.SeekBar;
import android.widget.TextView;

import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.syntecx.pooledin.Activities.General.MainActivity;
import com.syntecx.pooledin.Activities.General.TermsServiceActivity;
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

import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.HashMap;
import java.util.Map;

import pl.droidsonroids.gif.GifImageView;


public class InfoMainFrag extends Fragment implements ResponseListner {


    private Context mContext;

    SeekBar postPaidMinSeekBar;
    EditText use;
    TextView postPaidAvailableMinTV, amountSelect;

    int maxValue = 0;

    Button bankTransferBtn;


    TextView totalSalaryTV, payDateTV;
    TextView percentageTV, dateTV;
    TextView earnedSalaryTV, asOnDateTV;
    TextView withDrawalLimitTV, perEarnedSalaryTV;
    TextView totalWithDrawalTV, forDateTV;

    private ProgressDialog dialog;

    String requestedAmount = "0";
    TextView ammountTV;

    String totalAmountForDialog;
    String totalAmountForDialogForApi = "0";


    String amountTransfer, transactionFee, totalWithdrawal, remainingSalary;

    ProgressBar progressBar;

    public static TextView acountNoTV;

    int progadadVa;

    String asas = "false";


    String tranasFee, withdrawa;

    int earane = 0;


    @Override
    public void onAttach(Context context) {
        super.onAttach(context);
        mContext = context;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View v = inflater.inflate(R.layout.fragment_info_main, container, false);

        dialog = new ProgressDialog(mContext, R.style.MyTheme2);
        dialog.setCancelable(false);
        dialog.setProgressStyle(android.R.style.Widget_ProgressBar_Small);

        acountNoTV = (TextView) v.findViewById(R.id.acountNoTV);


        ammountTV = (TextView) v.findViewById(R.id.ammountTV);


        postPaidMinSeekBar = (SeekBar) v.findViewById(R.id.postPaidMinSeekBar);
        use = (EditText) v.findViewById(R.id.use);
        postPaidAvailableMinTV = (TextView) v.findViewById(R.id.postPaidAvailableMinTV);
        amountSelect = (TextView) v.findViewById(R.id.amountSelect);


        totalSalaryTV = (TextView) v.findViewById(R.id.totalSalaryTV);
        payDateTV = (TextView) v.findViewById(R.id.payDateTV);

        percentageTV = (TextView) v.findViewById(R.id.percentageTV);
        dateTV = (TextView) v.findViewById(R.id.dateTV);

        earnedSalaryTV = (TextView) v.findViewById(R.id.earnedSalaryTV);
        asOnDateTV = (TextView) v.findViewById(R.id.asOnDateTV);

        withDrawalLimitTV = (TextView) v.findViewById(R.id.withDrawalLimitTV);
        perEarnedSalaryTV = (TextView) v.findViewById(R.id.perEarnedSalaryTV);

        totalWithDrawalTV = (TextView) v.findViewById(R.id.totalWithDrawalTV);
        forDateTV = (TextView) v.findViewById(R.id.forDateTV);


        NumberFormat formatter = new DecimalFormat("#,###");
        double myNumber = maxValue;
        String formattedNumberaaa = formatter.format(myNumber);
        postPaidAvailableMinTV.setText("PKR " + formattedNumberaaa);


        use.addTextChangedListener(new TextWatcher() {

            public void onTextChanged(CharSequence s, int start, int before, int count) {
                // TODO Auto-generated method stub


                String str = use.getText().toString();
                if (str.equals("")) {

                } else {


                    int total = maxValue;
                    int update = Integer.parseInt(use.getText().toString());


                    if (update > total) {
                        String msg = "Enter advance amount less than earned salary ";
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
                    amountSelect.setText("PKR " + formattedNumber);

                    progadadVa = enteredProgress;

                    postPaidMinSeekBar.setProgress(enteredProgress);


                } else {
                    if (use.getText().toString().equals("0") || use.getHint().toString().equals("0")) {
                        amountSelect.setText("PKR " + "0");
                        Utilss.hideKeyboard((Activity) mContext);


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
                requestedAmount = s;


                NumberFormat formatter = new DecimalFormat("#,###");
                double myNumber = Double.parseDouble(s);
                String formattedNumber = formatter.format(myNumber);
                // use.setText(formattedNumber);
                amountSelect.setText("PKR " + formattedNumber);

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


        bankTransferBtn = (Button) v.findViewById(R.id.bankTransferBtn);
        bankTransferBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                showBankTransferDialog();

            }
        });

        Button withDrawalBtn = (Button) v.findViewById(R.id.withDrawalBtn);
        withDrawalBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (requestedAmount.equals("") || requestedAmount.equals("0")) {
                    Utilss.showErrorDialog(mContext, "Please Select withdraw amount!");
                } else {

                    int a1 = Integer.parseInt(requestedAmount);
                    int a2 = Integer.parseInt(tranasFee);

                    int resdee = a1 - a2;
                    String sasasaasasas = String.valueOf(resdee);


                    NumberFormat foraaaaaaaaaamqq = new DecimalFormat("#,###");
                    double myNumbdddderaaaaaaaaaaaaaa = Double.parseDouble(sasasaasasas);
                    String formasaaaaaassttedNumberaaaaqwqwwqaaaaa = foraaaaaaaaaamqq.format(myNumbdddderaaaaaaaaaaaaaa);


                    int s1 = 0;
                    int s2 = 0;

                    if (withdrawa.contains(".")) {

                        String[] separated = withdrawa.split("\\.");

                        String first = separated[0];

                        s1 = Integer.parseInt(first);

                    } else {
                        s1 = Integer.parseInt(withdrawa);
                    }


                    if (requestedAmount.contains(".")) {

                        String[] separated = requestedAmount.split("\\.");

                        String first = separated[0];

                        s2 = Integer.parseInt(first);

                    } else {
                        s2 = Integer.parseInt(requestedAmount);
                    }

                    // int s1 = Integer.parseInt(withdrawa);
                    //  int s2 = Integer.parseInt(requestedAmount);

                    int sqswresult = s1 - s2;
                    String ssass = String.valueOf(sqswresult);
                    NumberFormat asas1111 = new DecimalFormat("#,###");
                    double aaa4567 = Double.parseDouble(ssass);
                    String sqwwqw = asas1111.format(aaa4567);

                    amountTransfer = "PKR " + formasaaaaaassttedNumberaaaaqwqwwqaaaaa;
                    remainingSalary = "PKR " + sqwwqw;


                    showWithdrawalDialog();
                }


            }
        });


        progressBar = (ProgressBar) v.findViewById(R.id.circularProgressBar);


        acountNoTV.setText("A/C " + PrefsManager.read(PrefsManager.ac_number, ""));
        withdrawal();


        return v;
    }

    private void showBankTransferDialog() {

        LayoutInflater li = LayoutInflater.from(mContext);
        View promptsView = li.inflate(R.layout.bank_transfer_dialog, null);

        final AlertDialog.Builder alertDialogBuilder = new AlertDialog.Builder(
                mContext);

        alertDialogBuilder.setView(promptsView);

        final AlertDialog alertDialog = alertDialogBuilder.create();

        TextView amountTV = (TextView) promptsView.findViewById(R.id.amountTV);
        amountTV.setText(totalAmountForDialog);

        TextView accontTv = (TextView) promptsView.findViewById(R.id.accontTv);
        accontTv.setText("A/C " + PrefsManager.read(PrefsManager.ac_number, ""));

        Button confirmBtn = (Button) promptsView.findViewById(R.id.confirmBtn);
        confirmBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String saaa = PrefsManager.read(PrefsManager.ac_number, "");

                if (totalAmountForDialogForApi.equals("") || totalAmountForDialogForApi.equals("0")) {
                    Utilss.showErrorDialog(mContext, "No Amount Available For Bank Transfer!");
                } else if (saaa.equals("") || saaa.equals("0")) {
                    Utilss.showErrorDialog(mContext, "No Account Found For Bank Transfer!");
                } else {

                    alertDialog.dismiss();

                    requestBankTransfer();
                }


            }
        });


        Button declineBtn = (Button) promptsView.findViewById(R.id.declineBtn);
        declineBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                alertDialog.dismiss();
            }
        });


        alertDialog.show();
    }

    private void showWithdrawalDialog() {
        LayoutInflater li = LayoutInflater.from(mContext);
        View promptsView = li.inflate(R.layout.with_drawal_dialog, null);

        final AlertDialog.Builder alertDialogBuilder = new AlertDialog.Builder(
                mContext);

        alertDialogBuilder.setView(promptsView);

        final AlertDialog alertDialog = alertDialogBuilder.create();

        TextView amountRequestedTV = (TextView) promptsView.findViewById(R.id.amountRequestedTV);
        amountRequestedTV.setText("PKR " + use.getText().toString());


        TextView amountTransferTV = (TextView) promptsView.findViewById(R.id.amountTransferTV);
        amountTransferTV.setText(amountTransfer);
        TextView transactionFeeTV = (TextView) promptsView.findViewById(R.id.transactionFeeTV);
        transactionFeeTV.setText(transactionFee);

        TextView totalWithdrawalTV = (TextView) promptsView.findViewById(R.id.totalWithdrawalTV);
        totalWithdrawalTV.setText(totalWithdrawal);
        TextView remainingSalaryTV = (TextView) promptsView.findViewById(R.id.remainingSalaryTV);
        remainingSalaryTV.setText(remainingSalary);

        CheckBox termsCheckBox = (CheckBox) promptsView.findViewById(R.id.termsCheckBox);


        TextView termsConditionTV = (TextView) promptsView.findViewById(R.id.termsConditionTV);
        termsConditionTV.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent termIntent = new Intent(mContext, TermsServiceActivity.class);
                startActivity(termIntent);
            }
        });

        Button confirmBtn = (Button) promptsView.findViewById(R.id.confirmBtn);
        confirmBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (termsCheckBox.isChecked()) {
                    alertDialog.dismiss();


                    if (Utilss.IsInternetAvailable(mContext)) {
                        requestWithdrawalSubmit();
                    } else {
                        Utilss.showNoInternetDialog(mContext);
                    }

                } else {
                    Utilss.showErrorToast("Check Terms and Conditions");
                }


            }
        });


        Button declineBtn = (Button) promptsView.findViewById(R.id.declineBtn);
        declineBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                alertDialog.dismiss();
            }
        });


        alertDialog.show();

    }


    public void showFeatureComingDialog() {

        BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(mContext, R.style.BottomSheetDialogTheme);

        View bottomSheetView = LayoutInflater.from(mContext).inflate(R.layout.layout_feature_coming_bottom_sheet, null, false);


        Button settingBtn = (Button) bottomSheetView.findViewById(R.id.settingBtn);
        settingBtn.setVisibility(View.VISIBLE);
        settingBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                bottomSheetDialog.dismiss();
            }
        });


        ImageView okBtn = (ImageView) bottomSheetView.findViewById(R.id.okBtn);
        okBtn.setVisibility(View.VISIBLE);
        okBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                bottomSheetDialog.dismiss();
            }
        });


        bottomSheetDialog.setContentView(bottomSheetView);
        bottomSheetDialog.setCancelable(false);
        bottomSheetDialog.show();
    }

    private void myWallet() {


        Map<String, String> item = new HashMap<>();
        // the POST parameters:
        item.put("process", "MY_WALLET");
        item.put("user_id", PrefsManager.read(PrefsManager.USERID, ""));
        //item.put("user_msisdn", PrefsManager.read(PrefsManager.USERPONENUMBER, ""));
        item.put("plattype", Constant.plattype);

        new NetworkManager((Activity) mContext, InfoMainFrag.this, "2", Constant.HomeUrl, item, PrefsManager.read(PrefsManager.USERTOKEN, ""));

    }


    @Override
    public void onSuccess(JSONObject res, String process) {

      try {
          dialog.dismiss();
      }catch (Exception e){}

        try {
            //Request Withdraw
            if (process.equals("1")) {
                Log.e("RequestWithDrawlRes", res.toString());

                if (res.getString("rescode").equals("1")) {


                    JSONObject obj = res.getJSONObject("data");
                    String supervisor_name = obj.getString("supervisor_name");
                    String request_date = obj.getString("request_date");
                    String request_time = obj.getString("request_time");


                    LayoutInflater li = LayoutInflater.from(mContext);
                    View promptsView = li.inflate(R.layout.confirmation_withdrawal_dialog, null);

                    final AlertDialog.Builder alertDialogBuilder = new AlertDialog.Builder(
                            mContext);

                    alertDialogBuilder.setView(promptsView);

                    final AlertDialog alertDialog = alertDialogBuilder.create();


                    TextView nameTV = (TextView) promptsView.findViewById(R.id.nameTV);
                    nameTV.setText(supervisor_name);
                    TextView dateTV = (TextView) promptsView.findViewById(R.id.dateTV);
                    dateTV.setText(request_date);
                    TextView timeTV = (TextView) promptsView.findViewById(R.id.timeTV);
                    timeTV.setText(request_time);


                    alertDialog.show();


                    new Handler().postDelayed(new Runnable() {
                        @Override
                        public void run() {
                            alertDialog.dismiss();
                            Intent verifyPinIntent = new Intent(mContext, MainActivity.class);
                            startActivity(verifyPinIntent);
                            ((Activity) mContext).finish();
                        }
                    }, 5000);


                } else {
                    dialog.dismiss();
                    String message = res.getString("message");
                    Utilss.showErrorDialog(mContext, message);
                }
            }
            //WithDrawl Detail
            else if (process.equals("11")) {
                Log.e("WithDrawlDetailRes", res.toString());
                if (res.getString("rescode").equals("1")) {

                    JSONArray ar = res.getJSONArray("data");

                    for (int i = 0; i < ar.length(); i++) {

                        JSONObject js = ar.getJSONObject(i);

                        String total_salary = js.getString("total_salary");
                        String transaction_fee = js.getString("transaction_fee");
                        String salary_bfr_policy = js.getString("salary_bfr_policy");
                        String salary_aft_policy = js.getString("salary_aft_policy");
                        String remaing_salary = js.getString("remaing_salary");
                        String total_withdrawl = js.getString("total_withdrawls");
                        String earned_salary = js.getString("earned_salary");
                        String earned_date = js.getString("earned_date");

                        String wallet_amount = js.getString("wallet_amount");
                        NumberFormat formatteraaaaaaa = new DecimalFormat("#,###");
                        double myNumberaaaaa = Double.parseDouble(wallet_amount);
                        String waletAMount = formatteraaaaaaa.format(myNumberaaaaa);

                        totalAmountForDialogForApi = wallet_amount;
                        totalAmountForDialog = "PKR " + waletAMount;
                        ammountTV.setText("PKR " + waletAMount);


                        String withdraw_limit = js.getString("percent_of_earned_sal");
                        NumberFormat formatteraaaaaaaaa = new DecimalFormat("#,###");
                        double myNumberaaaa2222a = Double.parseDouble(withdraw_limit);
                        String withDraws = formatteraaaaaaaaa.format(myNumberaaaa2222a);

                        withDrawalLimitTV.setText("PKR " + withDraws);

                        String withdraw_limit_percentage = js.getString("withdraw_limit_percentage");

                        perEarnedSalaryTV.setText(withdraw_limit_percentage + " of Earned Salary");


                        int totalValeu = Integer.parseInt(total_salary);


                        if (earned_salary.contains(".")) {

                            String[] separated = earned_salary.split("\\.");

                            String first = separated[0];

                            earane = Integer.parseInt(first);

                        } else {
                            earane = Integer.parseInt(earned_salary);
                        }


                        progressBar.setMax(totalValeu);

                        int a = totalValeu, b = earane;

                        float result = 0;
                        result = (b * 100) / a;

                        int per = (int) result;

                        progressBar.setProgress(earane);
                        percentageTV.setText(per + " %");
                        dateTV.setText(earned_date);

                        forDateTV.setText(earned_date);


                        JSONObject obj = js.getJSONObject("policy");
                        String name = obj.getString("name");
                        String desc = obj.getString("desc");
                        String percentage = obj.getString("percentage");


                        NumberFormat formatteraaa = new DecimalFormat("#,###");
                        double myNumberaaa = Double.parseDouble(earned_salary);
                        String earnedSal = formatteraaa.format(myNumberaaa);
                        earnedSalaryTV.setText("PKR " + earnedSal);
                        asOnDateTV.setText(earned_date);


                        NumberFormat formatter = new DecimalFormat("#,###");
                        double myNumber = Double.parseDouble(total_salary);
                        String formattedNumber = formatter.format(myNumber);

                        totalSalaryTV.setText("PKR " + formattedNumber);

                        postPaidAvailableMinTV.setText("PKR " + formattedNumber);

                        String pay_date = js.getString("pay_date");
                        payDateTV.setText(pay_date);


                        Float amt = Float.valueOf(salary_aft_policy);
                        DecimalFormat df = new DecimalFormat("#");

                        int aaa = Integer.parseInt(df.format(amt));


                        maxValue = aaa;
                        postPaidMinSeekBar.setMax(maxValue);

                        if (salary_aft_policy.equals("") || salary_aft_policy.equals("0")) {
                        } else {
                            use.setEnabled(true);
                        }


                        NumberFormat formatteraa = new DecimalFormat("#,###");
                        double myNumberaa = Double.parseDouble(salary_aft_policy);
                        String formattedNumberaa = formatteraa.format(myNumberaa);
                        postPaidAvailableMinTV.setText("PKR " + formattedNumberaa);


                        NumberFormat formattera = new DecimalFormat("#,###");
                        double myNumbera = Double.parseDouble(salary_bfr_policy);
                        String formattedNumbera = formattera.format(myNumbera);


                        NumberFormat formatteraaaaa = new DecimalFormat("#,###");
                        double myNumberaaaa = Double.parseDouble(total_withdrawl);
                        String formattedNumberaaaaaaaaa = formatteraaaaa.format(myNumberaaaa);


                        NumberFormat formatteraaaaaaaqqq = new DecimalFormat("#,###");
                        double myNumberaaaaaaaa = Double.parseDouble(transaction_fee);
                        String formattedNumberaaaaqwqwwqaaaaa = formatteraaaaaaaqqq.format(myNumberaaaaaaaa);


                        NumberFormat formqq = new DecimalFormat("#,###");
                        double myNumbdddderaaaaaaaa = Double.parseDouble(remaing_salary);
                        String formasssttedNumberaaaaqwqwwqaaaaa = formqq.format(myNumbdddderaaaaaaaa);


                        tranasFee = transaction_fee;
                        withdrawa = js.getString("percent_of_earned_sal");


                        transactionFee = "PKR " + formattedNumberaaaaqwqwwqaaaaa;
                        totalWithdrawal = "PKR " + formattedNumberaaaaaaaaa;


                        totalWithDrawalTV.setText(totalWithdrawal);


                        acountNoTV.setText("A/C " + PrefsManager.read(PrefsManager.ac_number, ""));


                    }


                } else {
                    dialog.dismiss();
                    String message = res.getString("message");
                    if (message.equals("Only 1 advance salary allowed!")) {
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
                    } else {
                        Utilss.showErrorDialog(mContext, message);
                    }

                }
            }


            //My Wallet
            else if (process.equals("2")) {
                Log.e("WalletRes", res.toString());
                if (res.getString("rescode").equals("1")) {


                    JSONObject obj = res.getJSONObject("data");
                    String amount = obj.getString("amount");
//                    if (amount.equals("") || amount.equals("0")) {
//                        requestBtn.setVisibility(View.GONE);
//                    } else {
//                        requestBtn.setVisibility(View.VISIBLE);
//                    }


                } else {
                    String message = res.getString("message");
                    Utilss.showErrorDialog(mContext, message);
                }
            }


            //Request Bank Transfer
            if (process.equals("12")) {
                if (res.getString("rescode").equals("1")) {

                    String data = res.getString("data");


                    LayoutInflater li = LayoutInflater.from(mContext);
                    View promptsView = li.inflate(R.layout.confirmation_image_dialog, null);

                    final AlertDialog.Builder alertDialogBuilder = new AlertDialog.Builder(
                            mContext);

                    alertDialogBuilder.setView(promptsView);

                    final AlertDialog alertDialog = alertDialogBuilder.create();

                    final ImageView messageImageView = (ImageView) promptsView.findViewById(R.id.messageImageView);
                    messageImageView.setImageResource(R.drawable.tick);


                    alertDialog.show();


                    new Handler().postDelayed(new Runnable() {
                        @Override
                        public void run() {
                            alertDialog.dismiss();
                            Intent verifyPinIntent = new Intent(mContext, MainActivity.class);
                            startActivity(verifyPinIntent);
                            ((Activity) mContext).finish();
                        }
                    }, 2000);


                } else {
                    dialog.dismiss();
                    String message = res.getString("message");
                    Utilss.showErrorDialog(mContext, message);
                }
            }


        } catch (JSONException e) {
            e.printStackTrace();
        }
    }


    @Override
    public void onFailure(String errorMessage, String process) {
        dialog.dismiss();
        String msg = errorMessage.toString();
        Utilss.showErrorDialog(mContext, msg);


    }


    public void withdrawal() {

        dialog.show();

        Map<String, String> item = new HashMap<>();
        // the POST parameters:
        item.put("process", "ADV_SAL_REQ");
        item.put("user_id", PrefsManager.read(PrefsManager.USERID, ""));
        item.put("plattype", Constant.plattype);
        item.put("org_id", PrefsManager.read(PrefsManager.org_id, ""));


        new NetworkManager((Activity) mContext, InfoMainFrag.this, "11", Constant.HomeUrl, item, PrefsManager.read(PrefsManager.USERTOKEN, ""));

    }


    public void requestWithdrawalSubmit() {

        dialog.show();

        Map<String, String> item = new HashMap<>();
        // the POST parameters:
        item.put("process", "ADV_SAL_REQ");
        item.put("user_id", PrefsManager.read(PrefsManager.USERID, ""));
        item.put("plattype", Constant.plattype);
        item.put("org_id", PrefsManager.read(PrefsManager.org_id, ""));
        item.put("user_concent", "1");
        item.put("req_amount", requestedAmount);


        new NetworkManager((Activity) mContext, InfoMainFrag.this, "1", Constant.HomeUrl, item, PrefsManager.read(PrefsManager.USERTOKEN, ""));

    }


    public void requestBankTransfer() {

        dialog.show();

        Map<String, String> item = new HashMap<>();
        // the POST parameters:
        item.put("process", "PAYMENT_OFFLOAD_REQ");
        item.put("user_id", PrefsManager.read(PrefsManager.USERID, ""));
        item.put("plattype", Constant.plattype);
        item.put("org_id", PrefsManager.read(PrefsManager.org_id, ""));
        item.put("req_amount", totalAmountForDialogForApi);


        new NetworkManager((Activity) mContext, InfoMainFrag.this, "12", Constant.HomeUrl, item, PrefsManager.read(PrefsManager.USERTOKEN, ""));

    }


}
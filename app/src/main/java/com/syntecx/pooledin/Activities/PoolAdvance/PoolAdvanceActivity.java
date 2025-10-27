package com.syntecx.pooledin.Activities.PoolAdvance;

import android.annotation.SuppressLint;
import android.app.ProgressDialog;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.text.Editable;
import android.text.Html;
import android.text.TextWatcher;
import android.util.Log;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.syntecx.pooledin.Activities.General.MainActivity;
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
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

import pl.droidsonroids.gif.GifImageView;

public class PoolAdvanceActivity extends AppCompatActivity implements ResponseListner {

    SeekBar postPaidMinSeekBar;

    int progadadVa;

    int maxValue;

    String asas = "false";

    private ProgressDialog dialog;

    TextView postPaidAvailableMinTV;
    TextView salaryTV;
    TextView earnedSalaryTV;

    String req_amount;
    EditText use;

    String policyPer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pool_advance);

        ImageView arrow = (ImageView) findViewById(R.id.arrow);
        arrow.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent mainIntent = new Intent(PoolAdvanceActivity.this, MainActivity.class);
                mainIntent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK | Intent.FLAG_ACTIVITY_CLEAR_TOP);

                startActivity(mainIntent);
                finish();
            }
        });

        TextView toolbarTitle = (TextView) findViewById(R.id.toolbarTitle);
        toolbarTitle.setText("Advance Salary");

        ImageView searchLayoutToolbar = (ImageView) findViewById(R.id.searchLayoutToolbar);
        searchLayoutToolbar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent list = new Intent(PoolAdvanceActivity.this, PoolAdvanceLogActivity.class);
                startActivity(list);
            }
        });

        dialog = new ProgressDialog(PoolAdvanceActivity.this, R.style.MyTheme2);
        dialog.setCancelable(false);
        dialog.setProgressStyle(android.R.style.Widget_ProgressBar_Small);

        postPaidMinSeekBar = (SeekBar) findViewById(R.id.postPaidMinSeekBar);

        postPaidAvailableMinTV = (TextView) findViewById(R.id.postPaidAvailableMinTV);

        earnedSalaryTV = (TextView) findViewById(R.id.earnedSalaryTV);
        salaryTV = (TextView) findViewById(R.id.salaryTV);


        TextView currentDateTV = (TextView) findViewById(R.id.currentDateTV);
        Date c = Calendar.getInstance().getTime();

        SimpleDateFormat df = new SimpleDateFormat("dd-MMM-yyyy", Locale.getDefault());
        String formattedDate = df.format(c);
        currentDateTV.setText(formattedDate);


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
                    amountSelect.setText("Rs. " + formattedNumber);

                    progadadVa = enteredProgress;

                    postPaidMinSeekBar.setProgress(enteredProgress);


                } else {
                    if (use.getText().toString().equals("0") || use.getHint().toString().equals("0")) {
                        amountSelect.setText("Rs. " + "0");
                        Utilss.hideKeyboard(PoolAdvanceActivity.this);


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

                    Utilss.showErrorDialog(PoolAdvanceActivity.this, "Please Select Amount to Advance for Request Pool Advance");

                } else {

                    BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(PoolAdvanceActivity.this, R.style.BottomSheetDialogTheme);

                    View bottomSheetView = LayoutInflater.from(PoolAdvanceActivity.this).inflate(R.layout.layout_pool_advance_bottom_sheet, null, false);


                    CheckBox firstCheckBox = (CheckBox) bottomSheetView.findViewById(R.id.firstCheckBox);
                    CheckBox thirdCheckBox = (CheckBox) bottomSheetView.findViewById(R.id.thirdCheckBox);


                    String text = "<font color=#000000>I understand and accept that Advance Salary is subject to a processing fee of </font>" +" "+"<font color=#E50027>5% of Earned Salary Amount</font>";
                    // secondCheckBox.setText(Html.fromHtml(text));


                    String texta = "<font color=#000000>I agree to all the </font> ";
                    String textab = "<font color=#1A237E>terms and condition</font> ";
                    String textaba = "<font color=#000000> of PooledIn and unconditionally accept the Advance Salary terms of use </font> ";
                    thirdCheckBox.append(Html.fromHtml(texta + textab + textaba));


                    Button continueBtn = (Button) bottomSheetView.findViewById(R.id.continueBtn);
                    continueBtn.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View view) {

                            if (firstCheckBox.isChecked()) {
                                if (thirdCheckBox.isChecked()) {
                                    bottomSheetDialog.dismiss();

                                    requestPoolAdvanceSubmit();

                                } else {

                                    Utilss.showErrorToast("Please select Terms and Conditions");
                                }
                            } else {

                                Utilss.showErrorToast("Please select Terms and Conditions");
                            }


                        }
                    });

                    Button cancelBtn = (Button) bottomSheetView.findViewById(R.id.cancelBtn);
                    cancelBtn.setOnClickListener(new View.OnClickListener() {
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


        });

        if (Utilss.IsInternetAvailable(PoolAdvanceActivity.this)) {
            requestPoolAdvance();
        } else {
            Utilss.showNoInternetDialog(PoolAdvanceActivity.this);
        }


    }

    public void requestPoolAdvance() {

        dialog.show();

        Map<String, String> item = new HashMap<>();
        // the POST parameters:
        item.put("process", "ADV_SAL_REQ");
        item.put("user_id", PrefsManager.read(PrefsManager.USERID, ""));
        item.put("plattype", Constant.plattype);
        item.put("org_id", PrefsManager.read(PrefsManager.org_id, ""));


        new NetworkManager(PoolAdvanceActivity.this, PoolAdvanceActivity.this, "2", Constant.HomeUrl, item, PrefsManager.read(PrefsManager.USERTOKEN, ""));

    }


    public void requestPoolAdvanceSubmit() {

        dialog.show();

        Map<String, String> item = new HashMap<>();
        // the POST parameters:
        item.put("process", "ADV_SAL_REQ");
        item.put("user_id", PrefsManager.read(PrefsManager.USERID, ""));
        item.put("plattype", Constant.plattype);
        item.put("org_id", PrefsManager.read(PrefsManager.org_id, ""));
        item.put("user_concent", "1");
        item.put("req_amount", use.getText().toString());


        new NetworkManager(PoolAdvanceActivity.this, PoolAdvanceActivity.this, "1", Constant.HomeUrl, item, PrefsManager.read(PrefsManager.USERTOKEN, ""));

    }

    @SuppressLint("ResourceAsColor")
    @Override
    public void onSuccess(JSONObject res, String process) {
        Log.e("PoolAdvanceResponse", res.toString());
        dialog.dismiss();

        try {
            //Request Pool Advance
            if (process.equals("1")) {
                if (res.getString("rescode").equals("1")) {

                    String data = res.getString("data");

                    String message = res.getString("message");
                    Utilss.showSuccessToast(message);

                    Intent list = new Intent(PoolAdvanceActivity.this, PoolAdvanceLogActivity.class);
                    startActivity(list);
                    finish();


                } else {
                    dialog.dismiss();
                    String message = res.getString("message");
                    Utilss.showErrorDialog(PoolAdvanceActivity.this, message);
                }
            } else if (process.equals("2")) {
                if (res.getString("rescode").equals("1")) {

                    JSONArray ar = res.getJSONArray("data");

                    for (int i = 0; i < ar.length(); i++) {

                        JSONObject js = ar.getJSONObject(i);

                        String total_salary = js.getString("total_salary");
                        String salary_bfr_policy = js.getString("salary_bfr_policy");
                        String salary_aft_policy = js.getString("salary_aft_policy");

                        JSONObject obj = js.getJSONObject("policy");

                        String name = obj.getString("name");
                        String desc = obj.getString("desc");
                        String percentage = obj.getString("percentage");

                        policyPer = percentage;


                        NumberFormat formatter = new DecimalFormat("#,###");
                        double myNumber = Double.parseDouble(total_salary);
                        String formattedNumber = formatter.format(myNumber);

                        salaryTV.setText("Rs. " + formattedNumber);
                        postPaidAvailableMinTV.setText("Rs. " + formattedNumber);


                        Float amt = Float.valueOf(salary_aft_policy);
                        DecimalFormat df = new DecimalFormat("#");

                        System.out.println(df.format(amt));

                        int aaa = Integer.parseInt(df.format(amt));

                        maxValue = aaa;
                        postPaidMinSeekBar.setMax(maxValue);


                        NumberFormat formatteraa = new DecimalFormat("#,###");
                        double myNumberaa = Double.parseDouble(salary_aft_policy);
                        String formattedNumberaa = formatteraa.format(myNumberaa);
                        postPaidAvailableMinTV.setText("Rs. " + formattedNumberaa);


                        NumberFormat formattera = new DecimalFormat("#,###");
                        double myNumbera = Double.parseDouble(salary_bfr_policy);
                        String formattedNumbera = formattera.format(myNumbera);

                        earnedSalaryTV.setText("Earned Salary\n\nRs. " + formattedNumbera);

                        TextView tipOneTV = (TextView) findViewById(R.id.tipOneTV);
                        if (percentage.equals("") || percentage.equals("null")) {
                            tipOneTV.setVisibility(View.GONE);
                        } else {
                            tipOneTV.setVisibility(View.VISIBLE);
                            tipOneTV.setText(percentage + "% is deducted from your Earned Salary");
                        }


                    }


                } else {
                    dialog.dismiss();
                    String message = res.getString("message");
                    if (message.equals("Only 1 advance salary allowed!")) {
                        BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(PoolAdvanceActivity.this, R.style.BottomSheetDialogTheme);

                        View bottomSheetView = LayoutInflater.from(PoolAdvanceActivity.this).inflate(R.layout.layout_error_bottom_sheet, null, false);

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
                                onBackPressed();
                            }
                        });


                        bottomSheetView.findViewById(R.id.okBtn).setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View view) {

                                bottomSheetDialog.dismiss();
                                onBackPressed();

                            }
                        });


                        bottomSheetDialog.setContentView(bottomSheetView);
                        bottomSheetDialog.setCancelable(false);

                        bottomSheetDialog.show();
                    } else {
                        Utilss.showErrorDialog(PoolAdvanceActivity.this, message);
                    }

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
        Utilss.showErrorDialog(PoolAdvanceActivity.this, msg);

    }

    @Override
    public void onBackPressed() {
        Intent mainIntent = new Intent(PoolAdvanceActivity.this, MainActivity.class);
        mainIntent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK | Intent.FLAG_ACTIVITY_CLEAR_TOP);

        startActivity(mainIntent);
        finish();
    }
}

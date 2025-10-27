package com.syntecx.pooledin.Activities.OffloadRequest;

import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.facebook.shimmer.ShimmerFrameLayout;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.syntecx.pooledin.Activities.General.MainActivity;
import com.syntecx.pooledin.Adapter.ReqAmountLogRecViewAdapter;
import com.syntecx.pooledin.Model.ReqAmountLogModel;
import com.syntecx.pooledin.Network.NetworkManager;
import com.syntecx.pooledin.Network.ResponseListner;
import com.syntecx.pooledin.Pref.PrefsManager;
import com.syntecx.pooledin.R;
import com.syntecx.pooledin.Utils.Constant;
import com.syntecx.pooledin.Utils.Utilss;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import pl.droidsonroids.gif.GifImageView;

public class RequestAmountLogsActivity extends AppCompatActivity implements ResponseListner {


    private RecyclerView contactlist;
    private LinearLayoutManager llm;
    private ReqAmountLogRecViewAdapter mAdapter;
    ArrayList<ReqAmountLogModel> List;


    LinearLayout addBtn;

    private ProgressDialog dialog;

    LinearLayout searchLayout;


    LinearLayout emptyLayout, recyclerLayout;

    int st = 0;


    ShimmerFrameLayout shimmer_view_container;

    TextView requestAmountTV, walletAmountTV;
    String walletAmount, requestedAmount = "0";


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_request_amount_logs);

        ImageView arrow = (ImageView) findViewById(R.id.arrow);
        arrow.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent mainIntent = new Intent(RequestAmountLogsActivity.this, MainActivity.class);
                mainIntent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK | Intent.FLAG_ACTIVITY_CLEAR_TOP);

                startActivity(mainIntent);
                finish();
            }
        });


        TextView toolbarTitle = (TextView) findViewById(R.id.toolbarTitle);
        toolbarTitle.setText("Offload Request Logs");


        dialog = new ProgressDialog(RequestAmountLogsActivity.this, R.style.MyThemeTrans);
        dialog.setCancelable(false);
        dialog.setProgressStyle(android.R.style.Widget_ProgressBar_Small);

        shimmer_view_container = (ShimmerFrameLayout) findViewById(R.id.shimmer_view_container);


        recyclerLayout = (LinearLayout) findViewById(R.id.recyclerLayout);
        emptyLayout = (LinearLayout) findViewById(R.id.emptyLayout);


        searchLayout = (LinearLayout) findViewById(R.id.searchLayout);


        contactlist = (RecyclerView) findViewById(R.id.contactlist);
        llm = new LinearLayoutManager(this);


        contactlist.setItemAnimator(new DefaultItemAnimator());
        contactlist.setLayoutManager(llm);

        addBtn = (LinearLayout) findViewById(R.id.addBtn);
        addBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (walletAmount.equals("0")) {

                    Utilss.showErrorDialog(RequestAmountLogsActivity.this, "Wallet Amount is Empty!");

                } else {

                    BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(RequestAmountLogsActivity.this, R.style.BottomSheetDialogTheme);

                    View bottomSheetView = LayoutInflater.from(RequestAmountLogsActivity.this).inflate(R.layout.layout_error_bottom_sheet, null, false);

                    GifImageView errorImageView = (GifImageView) bottomSheetView.findViewById(R.id.errorImageView);
                    errorImageView.setVisibility(View.VISIBLE);
                    GifImageView serverErrorImageView = (GifImageView) bottomSheetView.findViewById(R.id.serverErrorImageView);
                    serverErrorImageView.setVisibility(View.GONE);
                    GifImageView parsingErrorImageView = (GifImageView) bottomSheetView.findViewById(R.id.parsingErrorImageView);
                    parsingErrorImageView.setVisibility(View.GONE);

                    String ass = walletAmountTV.getText().toString();

                    TextView messageTV = (TextView) bottomSheetView.findViewById(R.id.messageTV);
                    messageTV.setText("Are you sure to Offload Request Amount" + " [ " + ass + " ] ?");

                    Button settingBtn = (Button) bottomSheetView.findViewById(R.id.settingBtn);
                    settingBtn.setVisibility(View.VISIBLE);
                    settingBtn.setText("Request");
                    settingBtn.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View view) {
                            bottomSheetDialog.dismiss();

                            if (Utilss.IsInternetAvailable(RequestAmountLogsActivity.this)) {
                                requestAmountSubmit();
                            } else {
                                Utilss.showNoInternetDialog(RequestAmountLogsActivity.this);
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

        if (Utilss.IsInternetAvailable(RequestAmountLogsActivity.this)) {

            getContactList();
            myWallet();
        } else {

            Utilss.showNoInternetDialog(RequestAmountLogsActivity.this);

        }


    }


    private void getContactList() {

        shimmer_view_container.startShimmerAnimation();

        dialog.show();

        Map<String, String> item = new HashMap<>();
        item.put("process", "PAYMENT_OFFLOAD_REQ_LIST");
        item.put("user_id", PrefsManager.read(PrefsManager.USERID, ""));
        item.put("plattype", Constant.plattype);


        new NetworkManager(RequestAmountLogsActivity.this, RequestAmountLogsActivity.this, "1", Constant.HomeUrl, item, PrefsManager.read(PrefsManager.USERTOKEN, ""));
    }


    @Override
    public void onSuccess(JSONObject res, String process) {
        Log.e("ReqtAmountListResponse", res.toString());

        shimmer_view_container.stopShimmerAnimation();
        dialog.dismiss();
        try {

            if (process.equals("1")) {
                if (res.getString("rescode").equals("1")) {
                    List = new ArrayList<ReqAmountLogModel>();

                    JSONArray ar = res.getJSONArray("data");

                    for (int i = 0; i < ar.length(); i++) {

                        ReqAmountLogModel n = new ReqAmountLogModel();

                        JSONObject js = (JSONObject) ar.get(i);

                        n.off_id = js.getString("off_id");
                        n.off_mem_id = js.getString("off_mem_id");
                        n.off_amount = js.getString("off_amount");
                        n.off_comment = js.getString("off_comment");
                        n.off_status = js.getString("off_status");
                        n.off_sdt = js.getString("off_sdt");
                        n.sal_amount = js.getString("sal_amount");
                        n.prof_name = js.getString("prof_name");
                        n.prof_image = js.getString("prof_image");


                        List.add(n);


                    }

                    mAdapter = new ReqAmountLogRecViewAdapter(RequestAmountLogsActivity.this, List);
                    contactlist.setAdapter(mAdapter);

                    emptyLayout.setVisibility(View.GONE);
                    shimmer_view_container.setVisibility(View.GONE);
                    recyclerLayout.setVisibility(View.VISIBLE);

                } else {


                    emptyLayout.setVisibility(View.VISIBLE);
                    shimmer_view_container.setVisibility(View.GONE);
                    recyclerLayout.setVisibility(View.GONE);

                    String message = res.getString("message");
                    if (message.equals(Constant.NoRecordFound)) {
                    } else {
                        Utilss.showErrorDialog(RequestAmountLogsActivity.this, message);
                    }
                }

            } else if (process.equals("11")) {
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

//                    int a = Integer.parseInt(walletAmount);
//                    int b = Integer.parseInt(requestedAmount);
//
//                    int total = a - b;
//
//                    NumberFormat formatteraaaaaa = new DecimalFormat("#,###");
//                    double myNumberaaaaaaaaa = total;
//                    String formattedNumberaTotal = formatteraaaaaa.format(myNumberaaaaaaaaa);
//                    totalAmount = "Rs. " + formattedNumberaTotal;


                    NumberFormat formatteraaa = new DecimalFormat("#,###");
                    double myNumberaaaa = Double.parseDouble(requestedAmount);
                    String formattedNumberaWallet = formatteraaa.format(myNumberaaaa);
                    requestAmountTV = (TextView) findViewById(R.id.requestAmountTV);
                    requestAmountTV.setText("Rs. " + formattedNumberaWallet);

                    walletAmountTV = (TextView) findViewById(R.id.walletAmountTV);
                    NumberFormat formatterawa = new DecimalFormat("#,###");
                    double myNumberawa = Double.parseDouble(walletAmount);
                    String formattedNumberaa = formatterawa.format(myNumberawa);
                    walletAmountTV.setText("Rs. " + formattedNumberaa);


                } else {
                    String message = res.getString("message");
                    Utilss.showErrorDialog(RequestAmountLogsActivity.this, message);
                }
            }

            //Request Pool Advance
            if (process.equals("12")) {
                if (res.getString("rescode").equals("1")) {

                    String data = res.getString("data");

                    String message = res.getString("message");
                    Utilss.showSuccessToast(message);

                    Intent list = new Intent(RequestAmountLogsActivity.this, RequestAmountLogsActivity.class);
                    startActivity(list);
                    finish();


                } else {
                    dialog.dismiss();
                    String message = res.getString("message");
                    Utilss.showErrorDialog(RequestAmountLogsActivity.this, message);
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
        Utilss.showErrorDialog(RequestAmountLogsActivity.this, msg);
        dialog.dismiss();
    }

    @Override
    public void onBackPressed() {
        Intent mainIntent = new Intent(RequestAmountLogsActivity.this, MainActivity.class);
        mainIntent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK | Intent.FLAG_ACTIVITY_CLEAR_TOP);

        startActivity(mainIntent);
        finish();
    }

    private void myWallet() {


        dialog.show();

        Map<String, String> item = new HashMap<>();
        // the POST parameters:
        item.put("process", "MY_WALLET");
        item.put("user_id", PrefsManager.read(PrefsManager.USERID, ""));
        //item.put("user_msisdn", PrefsManager.read(PrefsManager.USERPONENUMBER, ""));
        item.put("plattype", Constant.plattype);

        new NetworkManager(RequestAmountLogsActivity.this, RequestAmountLogsActivity.this, "11", Constant.HomeUrl, item, PrefsManager.read(PrefsManager.USERTOKEN, ""));

    }

    public void requestAmountSubmit() {

        dialog.show();

        Map<String, String> item = new HashMap<>();
        // the POST parameters:
        item.put("process", "PAYMENT_OFFLOAD_REQ");
        item.put("user_id", PrefsManager.read(PrefsManager.USERID, ""));
        item.put("plattype", Constant.plattype);
        item.put("org_id", PrefsManager.read(PrefsManager.org_id, ""));
        item.put("req_amount", walletAmount);


        new NetworkManager(RequestAmountLogsActivity.this, RequestAmountLogsActivity.this, "12", Constant.HomeUrl, item, PrefsManager.read(PrefsManager.USERTOKEN, ""));

    }

}

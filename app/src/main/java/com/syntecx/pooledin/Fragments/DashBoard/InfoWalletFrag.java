package com.syntecx.pooledin.Fragments.DashBoard;

import android.app.Activity;
import android.app.Fragment;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.syntecx.pooledin.Activities.OffloadRequest.RequestAmountActivity;
import com.syntecx.pooledin.Activities.OffloadRequest.RequestAmountLogsActivity;
import com.syntecx.pooledin.Adapter.WalletTransLogRecViewAdapter;
import com.syntecx.pooledin.Model.WalletTransLogModel;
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
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;


public class InfoWalletFrag extends Fragment implements ResponseListner {


    private Context mContext;

    public ProgressDialog dialog;

    TextView amountTV;

    private RecyclerView logslist;
    private LinearLayoutManager llm;
    private WalletTransLogRecViewAdapter mAdapter;
    ArrayList<WalletTransLogModel> List;

    LinearLayout emptyLayout;
    CardView recyclerLayout;

    ImageView requestBtn;
    String totalAmount;


    @Override
    public void onAttach(Context context) {
        super.onAttach(context);
        mContext = context;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View v = inflater.inflate(R.layout.fragment_info_wallet, container, false);

        dialog = new ProgressDialog(mContext, R.style.MyTheme2);
        dialog.setCancelable(false);
        dialog.setProgressStyle(android.R.style.Widget_ProgressBar_Small);

        requestBtn = (ImageView) v.findViewById(R.id.requestBtn);

        amountTV = (TextView) v.findViewById(R.id.amountTV);

        recyclerLayout = (CardView) v.findViewById(R.id.recyclerLayout);
        emptyLayout = (LinearLayout) v.findViewById(R.id.emptyLayout);


        logslist = (RecyclerView) v.findViewById(R.id.logslist);
        llm = new LinearLayoutManager(mContext);


        logslist.setItemAnimator(new DefaultItemAnimator());
        logslist.setLayoutManager(llm);

        TextView currentDateTV = (TextView) v.findViewById(R.id.currentDateTV);
        Date c = Calendar.getInstance().getTime();

        SimpleDateFormat df = new SimpleDateFormat("dd-MMM-yyyy", Locale.getDefault());
        String formattedDate = df.format(c);
        currentDateTV.setText(formattedDate);


        if (Utilss.IsInternetAvailable(mContext)) {
            myWallet();
            walletTranstionLogs();
        } else {
            Utilss.showNoInternetDialog(mContext);
        }

        requestBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent reqIntent = new Intent(mContext, RequestAmountActivity.class);
                reqIntent.putExtra("totalAmount", totalAmount);
                startActivity(reqIntent);
            }
        });

        return v;
    }


    private void myWallet() {


        dialog.show();

        Map<String, String> item = new HashMap<>();
        // the POST parameters:
        item.put("process", "MY_WALLET");
        item.put("user_id", PrefsManager.read(PrefsManager.USERID, ""));
        //item.put("user_msisdn", PrefsManager.read(PrefsManager.USERPONENUMBER, ""));
        item.put("plattype", Constant.plattype);

        new NetworkManager((Activity) mContext, InfoWalletFrag.this, "1", Constant.HomeUrl, item, PrefsManager.read(PrefsManager.USERTOKEN, ""));

    }


    private void walletTranstionLogs() {


        dialog.show();

        Map<String, String> item = new HashMap<>();
        // the POST parameters:
        item.put("process", "MY_LEDGER");
        item.put("user_id", PrefsManager.read(PrefsManager.USERID, ""));
        item.put("plattype", Constant.plattype);

        new NetworkManager((Activity) mContext, InfoWalletFrag.this, "2", Constant.HomeUrl, item, PrefsManager.read(PrefsManager.USERTOKEN, ""));

    }


    @Override
    public void onSuccess(JSONObject res, String process) {

        Log.e("walletResponse", res.toString());
        dialog.dismiss();

        try {
            if (process.equals("1")) {
                if (res.getString("rescode").equals("1")) {

                    JSONObject obj = res.getJSONObject("data");

                    String amount = obj.getString("amount");
//                    if (amount.equals("") || amount.equals("0")) {
//                        requestBtn.setVisibility(View.GONE);
//                    } else {
//                        requestBtn.setVisibility(View.VISIBLE);
//                    }

                    totalAmount = amount;


                    NumberFormat formatter = new DecimalFormat("#,###");
                    double myNumber = Double.parseDouble(amount);
                    String formattedNumber = formatter.format(myNumber);

                    amountTV.setText("Rs. " + formattedNumber);


                } else {
                    String message = res.getString("message");
                    Utilss.showErrorDialog(mContext, message);
                }
            } else if (process.equals("2")) {
                if (res.getString("rescode").equals("1")) {


                    List = new ArrayList<WalletTransLogModel>();

                    JSONArray ar = res.getJSONArray("data");

                    for (int i = 0; i < ar.length(); i++) {


                        WalletTransLogModel n = new WalletTransLogModel();

                        JSONObject js = ar.getJSONObject(i);

                        n.log_trans_type = js.getString("log_trans_type");
                        n.log_trans_amount = js.getString("log_trans_amount");
                        n.balance = js.getString("balance");
                        n.statement = js.getString("statement");
                        n.log_sdt = js.getString("log_sdt");
                        n.attachment = js.getString("attachment");

                        List.add(n);

                    }


                    dialog.dismiss();
                    mAdapter = new WalletTransLogRecViewAdapter(mContext, List);
                    logslist.setAdapter(mAdapter);

                    emptyLayout.setVisibility(View.GONE);
                    recyclerLayout.setVisibility(View.VISIBLE);


                } else {
                    dialog.dismiss();


                    String message = res.getString("message");
                    if (message.equals(Constant.NoRecordFound)) {
                    } else {
                        Utilss.showErrorDialog(mContext, message);
                    }

                    Utilss.showErrorDialog(mContext, message);


                    emptyLayout.setVisibility(View.VISIBLE);
                    recyclerLayout.setVisibility(View.GONE);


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

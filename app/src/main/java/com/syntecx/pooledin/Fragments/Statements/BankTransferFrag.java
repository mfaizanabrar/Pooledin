package com.syntecx.pooledin.Fragments.Statements;

import android.app.Activity;
import android.app.Fragment;
import android.app.ProgressDialog;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;

import com.facebook.shimmer.ShimmerFrameLayout;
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

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;


public class BankTransferFrag extends Fragment implements ResponseListner {

    private Context mContext;

    ProgressDialog dialog;


    private RecyclerView withDrawallist;
    private LinearLayoutManager llm;
    private ReqAmountLogRecViewAdapter mAdapter;
    ArrayList<ReqAmountLogModel> List;


    LinearLayout emptyLayout, recyclerLayout;


    ShimmerFrameLayout shimmer_view_container;


    @Override
    public void onAttach(Context context) {
        super.onAttach(context);
        mContext = context;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View v = inflater.inflate(R.layout.fragment_bank_transfer, container, false);

        dialog = new ProgressDialog(mContext, R.style.MyThemeTrans);
        dialog.setCancelable(false);
        dialog.setProgressStyle(android.R.style.Widget_ProgressBar_Small);


        shimmer_view_container = (ShimmerFrameLayout) v.findViewById(R.id.shimmer_view_container);


        recyclerLayout = (LinearLayout) v.findViewById(R.id.recyclerLayout);
        emptyLayout = (LinearLayout) v.findViewById(R.id.emptyLayout);


        withDrawallist = (RecyclerView) v.findViewById(R.id.withDrawallist);
        llm = new LinearLayoutManager(mContext);


        withDrawallist.setItemAnimator(new DefaultItemAnimator());
        withDrawallist.setLayoutManager(llm);


        if (Utilss.IsInternetAvailable(mContext)) {

            getwithDrawallist();
        } else {

            Utilss.showNoInternetDialog(mContext);

        }


        return v;
    }


    private void getwithDrawallist() {

        shimmer_view_container.startShimmerAnimation();

        dialog.show();

        Map<String, String> item = new HashMap<>();
        item.put("process", "PAYMENT_OFFLOAD_REQ_LIST");
        item.put("user_id", PrefsManager.read(PrefsManager.USERID, ""));
        item.put("plattype", Constant.plattype);


        new NetworkManager((Activity) mContext, BankTransferFrag.this, "1", Constant.HomeUrl, item, PrefsManager.read(PrefsManager.USERTOKEN, ""));
    }


    @Override
    public void onSuccess(JSONObject res, String process) {
        Log.e("BakTrabsferListResponse", res.toString());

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
                        n.attachments = js.getString("attachments");


                        List.add(n);


                    }

                    mAdapter = new ReqAmountLogRecViewAdapter(mContext, List);
                    withDrawallist.setAdapter(mAdapter);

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
                        Utilss.showErrorDialog(mContext, message);
                    }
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
        dialog.dismiss();
    }


}
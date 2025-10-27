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
import android.widget.TextView;

import com.facebook.shimmer.ShimmerFrameLayout;
import com.syntecx.pooledin.Adapter.PoolAdvanceLogRecViewAdapter;
import com.syntecx.pooledin.Adapter.WalletTransLogRecViewAdapter;
import com.syntecx.pooledin.Model.PoolAdvanceLogModel;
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

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class WithDrawalFrag extends Fragment implements ResponseListner {


    private Context mContext;

    public ProgressDialog dialog;


    private RecyclerView withDrawallist;
    private LinearLayoutManager llm;
    private PoolAdvanceLogRecViewAdapter mAdapter;
    ArrayList<PoolAdvanceLogModel> List;

    LinearLayout emptyLayout;
    LinearLayout recyclerLayout;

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
        View v = inflater.inflate(R.layout.fragment_with_drawal, container, false);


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
            walletTranstionLogs();
        } else {
            Utilss.showNoInternetDialog(mContext);
        }


        return v;
    }


    private void walletTranstionLogs() {

        shimmer_view_container.startShimmerAnimation();
        dialog.show();

        Map<String, String> item = new HashMap<>();
        // the POST parameters:
        item.put("process", "ADV_SAL_LIST");
        item.put("user_id", PrefsManager.read(PrefsManager.USERID, ""));
        item.put("plattype", Constant.plattype);
        item.put("org_id", PrefsManager.read(PrefsManager.org_id, ""));
        item.put("my_members", "0");

        new NetworkManager((Activity) mContext, WithDrawalFrag.this, "1", Constant.HomeUrl, item, PrefsManager.read(PrefsManager.USERTOKEN, ""));

    }


    @Override
    public void onSuccess(JSONObject res, String process) {

        Log.e("WithDrawalFragRes", res.toString());
        dialog.dismiss();
        shimmer_view_container.stopShimmerAnimation();

        try {
             if (process.equals("1")) {
                if (res.getString("rescode").equals("1")) {


                    List = new ArrayList<PoolAdvanceLogModel>();

                    JSONArray ar = res.getJSONArray("data");

                    for (int i = 0; i < ar.length(); i++) {


                        PoolAdvanceLogModel n = new PoolAdvanceLogModel();

                        JSONObject js = (JSONObject) ar.get(i);

                        n.as_id = js.getString("as_id");
                        n.as_mem_id = js.getString("as_mem_id");
                        n.as_amount = js.getString("as_amount");
                        n.as_comment = js.getString("as_comment");
                        n.as_status = js.getString("as_status");
                        n.as_sdt = js.getString("as_sdt");
                        n.sal_amount = js.getString("sal_amount");
                        n.prof_name = js.getString("prof_name");
                        n.prof_image = js.getString("prof_image");
                        n.as_trans_fee = js.getString("as_trans_fee");


                        List.add(n);

                    }


                    dialog.dismiss();
                    mAdapter = new PoolAdvanceLogRecViewAdapter (mContext, List);
                    withDrawallist.setAdapter(mAdapter);

                    shimmer_view_container.setVisibility(View.GONE);
                    emptyLayout.setVisibility(View.GONE);
                    recyclerLayout.setVisibility(View.VISIBLE);


                } else {
                    dialog.dismiss();


                    String message = res.getString("message");
                    if (message.equals(Constant.NoRecordFound)) {
                    } else {
                        Utilss.showErrorDialog(mContext, message);
                    }

                  //  Utilss.showErrorDialog(mContext, message);

                    shimmer_view_container.setVisibility(View.GONE);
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

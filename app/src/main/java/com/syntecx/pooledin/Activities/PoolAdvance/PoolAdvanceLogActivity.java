package com.syntecx.pooledin.Activities.PoolAdvance;

import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.facebook.shimmer.ShimmerFrameLayout;
import com.syntecx.pooledin.Activities.General.MainActivity;
import com.syntecx.pooledin.Activities.OffloadRequest.RequestAmountLogsActivity;
import com.syntecx.pooledin.Adapter.PoolAdvanceLogRecViewAdapter;
import com.syntecx.pooledin.Model.PoolAdvanceLogModel;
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

public class PoolAdvanceLogActivity extends AppCompatActivity implements ResponseListner {


    private RecyclerView contactlist;
    private LinearLayoutManager llm;
    private PoolAdvanceLogRecViewAdapter mAdapter;
    ArrayList<PoolAdvanceLogModel> List;


    LinearLayout addBtn;

    private ProgressDialog dialog;

    LinearLayout searchLayout;


    LinearLayout emptyLayout, recyclerLayout;

    int st = 0;


    ShimmerFrameLayout shimmer_view_container;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pool_advance_log);


        ImageView arrow = (ImageView) findViewById(R.id.arrow);
        arrow.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
              onBackPressed();
              finish();
            }
        });


        TextView toolbarTitle = (TextView) findViewById(R.id.toolbarTitle);
        toolbarTitle.setText("Advance Salary Logs");


        dialog = new ProgressDialog(PoolAdvanceLogActivity.this, R.style.MyThemeTrans);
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
                Intent addContentIntent = new Intent(PoolAdvanceLogActivity.this, PoolAdvanceActivity.class);
                startActivity(addContentIntent);

            }
        });

        if (Utilss.IsInternetAvailable(PoolAdvanceLogActivity.this)) {

            getContactList();
        } else {

            Utilss.showNoInternetDialog(PoolAdvanceLogActivity.this);

        }


    }


    private void getContactList() {

        shimmer_view_container.startShimmerAnimation();

        dialog.show();

        Map<String, String> item = new HashMap<>();
        item.put("process", "ADV_SAL_LIST");
        item.put("user_id", PrefsManager.read(PrefsManager.USERID, ""));
        item.put("plattype", Constant.plattype);
        item.put("org_id", PrefsManager.read(PrefsManager.org_id, ""));


        new NetworkManager(PoolAdvanceLogActivity.this, PoolAdvanceLogActivity.this, "1", Constant.HomeUrl, item, PrefsManager.read(PrefsManager.USERTOKEN, ""));
    }


    @Override
    public void onSuccess(JSONObject res, String process) {
        Log.e("ReqtAmountListResponse", res.toString());

        shimmer_view_container.stopShimmerAnimation();
        dialog.dismiss();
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


                        List.add(n);


                    }

                    mAdapter = new PoolAdvanceLogRecViewAdapter(PoolAdvanceLogActivity.this, List);
                    contactlist.setAdapter(mAdapter);

                    emptyLayout.setVisibility(View.GONE);
                    shimmer_view_container.setVisibility(View.GONE);
                    recyclerLayout.setVisibility(View.VISIBLE);

                } else {

                    String message = res.getString("message");
                    Utilss.showErrorDialog(PoolAdvanceLogActivity.this, message);

                    emptyLayout.setVisibility(View.VISIBLE);
                    shimmer_view_container.setVisibility(View.GONE);
                    recyclerLayout.setVisibility(View.GONE);
                }

            } else {

                String message = res.getString("message");
                if (message.equals(Constant.NoRecordFound)) {
                } else {
                    Utilss.showErrorDialog(PoolAdvanceLogActivity.this, message);
                }

                dialog.dismiss();

                emptyLayout.setVisibility(View.VISIBLE);
                shimmer_view_container.setVisibility(View.GONE);
                recyclerLayout.setVisibility(View.GONE);

            }

        } catch (JSONException e) {
            e.printStackTrace();
        }

    }

    @Override
    public void onFailure(String errorMessage, String process) {
        dialog.dismiss();
        String msg = errorMessage.toString();
        Utilss.showErrorDialog(PoolAdvanceLogActivity.this, msg);
        dialog.dismiss();
    }



}

package com.syntecx.pooledin.Activities.General;

import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SearchView;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import com.facebook.shimmer.ShimmerFrameLayout;
import com.syntecx.pooledin.Adapter.NotificationRecViewAdapter;
import com.syntecx.pooledin.Model.NotificationModel;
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

public class NotificationListActivity extends AppCompatActivity implements ResponseListner, SwipeRefreshLayout.OnRefreshListener {

    private RecyclerView notificationlist;
    private LinearLayoutManager llm;
    private NotificationRecViewAdapter mAdapter;
    ArrayList<NotificationModel> List;

    private ProgressDialog dialog;

    String[] notification_ids;

    int st = 0;

    public SwipeRefreshLayout swipe_Refresh;

    ShimmerFrameLayout shimmer_view_container;
    LinearLayout emptyLayout, recyclerLayout, searchLayout;
    SearchView sv;

    String isNotify = "0";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_notification_list);


        dialog = new ProgressDialog(NotificationListActivity.this, R.style.MyThemeTrans);
        dialog.setCancelable(false);
        dialog.setProgressStyle(android.R.style.Widget_ProgressBar_Small);

        ImageView arrow = (ImageView) findViewById(R.id.arrow);
        arrow.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if(isNotify.equals("0")){
                    onBackPressed();
                    finish();
                }else {

                    Intent mainIntent = new Intent(NotificationListActivity.this,MainActivity.class);
                    mainIntent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK | Intent.FLAG_ACTIVITY_CLEAR_TOP);

                    startActivity(mainIntent);
                    finish();
                }

            }
        });


        TextView toolbarTitle = (TextView) findViewById(R.id.toolbarTitle);
        toolbarTitle.setText("Notifications");


        swipe_Refresh = (SwipeRefreshLayout) findViewById(R.id.swipe_Refresh);
        swipe_Refresh.setColorSchemeResources(R.color.colorPrimaryDark);
        swipe_Refresh.setOnRefreshListener(this);

        recyclerLayout = (LinearLayout) findViewById(R.id.recyclerLayout);
        emptyLayout = (LinearLayout) findViewById(R.id.emptyLayout);


        searchLayout = (LinearLayout) findViewById(R.id.searchLayout);

        shimmer_view_container = (ShimmerFrameLayout) findViewById(R.id.shimmer_view_container);


        notificationlist = (RecyclerView) findViewById(R.id.notificationlist);
        llm = new LinearLayoutManager(this);


        notificationlist.setItemAnimator(new DefaultItemAnimator());
        notificationlist.setLayoutManager(llm);


        if (Utilss.IsInternetAvailable(NotificationListActivity.this)) {

            getNotificationList();

        } else {
            Utilss.showNoInternetDialog(NotificationListActivity.this);

        }


        sv = findViewById(R.id.mSearch);
        sv.setIconifiedByDefault(false);
        sv.setIconified(false);
        sv.clearFocus();


        //SEARCH
        sv.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                return false;
            }

            @Override
            public boolean onQueryTextChange(String query) {
                //FILTER AS YOU TYPE
                mAdapter.getFilter().filter(query);
                return false;
            }
        });


    }


    private void getNotificationList() {

        shimmer_view_container.setVisibility(View.VISIBLE);
        shimmer_view_container.startShimmerAnimation();

        dialog.show();

        Map<String, String> item = new HashMap<>();
        item.put("process", "LIST_NOTIFICATION");
        item.put("user_id", PrefsManager.read(PrefsManager.USERID, ""));
        item.put("plattype", Constant.plattype);
        item.put("org_id", PrefsManager.read(PrefsManager.org_id, ""));

        new NetworkManager(NotificationListActivity.this, NotificationListActivity.this, "1", Constant.HomeUrl, item, PrefsManager.read(PrefsManager.USERTOKEN, ""));
    }


    @Override
    public void onSuccess(JSONObject res, String process) {
        Log.e("NotificationListResp", res.toString());
        dialog.dismiss();
        shimmer_view_container.stopShimmerAnimation();

        if (process.equals("1")) {

            try {
                if (res.getString("rescode").equals("1")) {
                    dialog.dismiss();
                    List = new ArrayList<NotificationModel>();

                    JSONArray ar = res.getJSONArray("data");

                    for (int i = 0; i < ar.length(); i++) {

                        NotificationModel n = new NotificationModel();


                        JSONObject js = ar.getJSONObject(i);

                        n.notify_id = js.getString("notify_id");
                        n.notify_user_id = js.getString("notify_user_id");
                        n.notify_org_id = js.getString("notify_org_id");
                        n.notify_title = js.getString("notify_title");
                        n.notify_text = js.getString("notify_text");
                        n.notify_type = js.getString("notify_type");
                        n.notify_sdt = js.getString("notify_sdt");
                        n.prof_name = js.getString("prof_name");
                        n.prof_image = js.getString("prof_image");
                        n.notify_status = js.getString("notify_status");

                        List.add(n);

                        TextView textOther = (TextView) findViewById(R.id.textOther);
                        textOther.setVisibility(View.GONE);


                        ImageView searchLayoutToolbar = (ImageView) findViewById(R.id.searchLayoutToolbar);
                        searchLayoutToolbar.setVisibility(View.VISIBLE);
                        searchLayoutToolbar.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View view) {
                                if (st == 0) {
                                    sv.requestFocus();
                                    Utilss.openKeyboard(NotificationListActivity.this);
                                    searchLayout.setVisibility(View.VISIBLE);
                                    st = 1;
                                } else {
                                    Utilss.hideKeyboard(NotificationListActivity.this);

                                    searchLayout.setVisibility(View.GONE);
                                    st = 0;
                                }
                            }
                        });

                    }

                    notification_ids = new String[List.size()];
                    int j = 0;
                    for (int i = 0; i < List.size(); i++) {
                        if (List.get(i).notify_status.equals("4")) {
                            Log.e("status4", List.get(i).notify_id);
                            notification_ids[j] = List.get(i).notify_id;
                            j++;
                            isNotify = "1";
                        }
                    }

                    Map<String, String> params = new HashMap<>();
                    params.put("process", "READ_NOTIFICATION");
                    for (int k = 0; k < j; k++) {
                        params.put("notification_ids[" + k + "][notification_id]", notification_ids[k]);
                        params.put("notify_id", notification_ids[k]);

                    }
                    params.put("user_id", PrefsManager.read(PrefsManager.USERID,""));
                    params.put("plattype", Constant.plattype);


                    new NetworkManager(NotificationListActivity.this, NotificationListActivity.this, "11", Constant.HomeUrl, params, PrefsManager.read(PrefsManager.USERTOKEN,""));

                    dialog.dismiss();

                    // addNotificationInDB(List);
                    mAdapter = new NotificationRecViewAdapter(NotificationListActivity.this, List);
                    notificationlist.setAdapter(mAdapter);

                    emptyLayout.setVisibility(View.GONE);
                    recyclerLayout.setVisibility(View.VISIBLE);

                    shimmer_view_container.setVisibility(View.GONE);
                    shimmer_view_container.stopShimmerAnimation();

                    swipe_Refresh.setRefreshing(false);

                } else {
                    dialog.dismiss();
                    String message = res.getString("message");
                    if (message.equals(Constant.NoRecordFound)) {
                        emptyLayout.setVisibility(View.VISIBLE);
                        recyclerLayout.setVisibility(View.GONE);
                        shimmer_view_container.setVisibility(View.GONE);
                    } else {
                        Utilss.showErrorDialog(NotificationListActivity.this, message);
                        emptyLayout.setVisibility(View.VISIBLE);
                        recyclerLayout.setVisibility(View.GONE);
                        shimmer_view_container.setVisibility(View.GONE);
                    }


                }


            } catch (JSONException e) {
                e.printStackTrace();
            }


        } else if (process.equals("11")) {

        }


    }

    @Override
    public void onFailure(String errorMessage, String process) {
        String msg = errorMessage.toString();
        Utilss.showErrorDialog(NotificationListActivity.this, msg);
        dialog.dismiss();

        emptyLayout.setVisibility(View.VISIBLE);
        recyclerLayout.setVisibility(View.GONE);
        shimmer_view_container.setVisibility(View.GONE);
    }


    @Override
    public void onRefresh() {

        if (Utilss.IsInternetAvailable(NotificationListActivity.this)) {
            getNotificationList();
        } else {
            Utilss.showNoInternetDialog(NotificationListActivity.this);
            // getSitrepsFromDB();
        }

    }

    @Override
    public void onBackPressed() {
        if(isNotify.equals("0")){
            super.onBackPressed();
        }else {

            Intent mainIntent = new Intent(NotificationListActivity.this,MainActivity.class);
            mainIntent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK | Intent.FLAG_ACTIVITY_CLEAR_TOP);

            startActivity(mainIntent);
            finish();
        }

    }
}
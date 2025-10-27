package com.syntecx.pooledin.Fragments.ApprovalRequest;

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
import com.syntecx.pooledin.Adapter.MemListRecViewAdapter;
import com.syntecx.pooledin.Model.MemListModel;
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

import androidx.appcompat.widget.SearchView;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;


public class MemListFrag extends Fragment implements ResponseListner {

    private Context mContext;

    ProgressDialog dialog;


    private RecyclerView withDrawallist;
    private LinearLayoutManager llm;
    private MemListRecViewAdapter mAdapter;
    ArrayList<MemListModel> List;


    LinearLayout emptyLayout, recyclerLayout;


    ShimmerFrameLayout shimmer_view_container;

    SearchView sv;

    LinearLayout searchLayout;


    @Override
    public void onAttach(Context context) {
        super.onAttach(context);
        mContext = context;
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View v = inflater.inflate(R.layout.fragment_mem_list, container, false);


        dialog = new ProgressDialog(mContext, R.style.MyThemeTrans);
        dialog.setCancelable(false);
        dialog.setProgressStyle(android.R.style.Widget_ProgressBar_Small);


        shimmer_view_container = (ShimmerFrameLayout) v.findViewById(R.id.shimmer_view_container);


        recyclerLayout = (LinearLayout) v.findViewById(R.id.recyclerLayout);
        emptyLayout = (LinearLayout) v.findViewById(R.id.emptyLayout);
        searchLayout = (LinearLayout) v.findViewById(R.id.searchLayout);



        withDrawallist = (RecyclerView) v.findViewById(R.id.withDrawallist);
        llm = new LinearLayoutManager(mContext);


        withDrawallist.setItemAnimator(new DefaultItemAnimator());
        withDrawallist.setLayoutManager(llm);


        if (Utilss.IsInternetAvailable(mContext)) {

            getwithDrawallist();
        } else {

            Utilss.showNoInternetDialog(mContext);

        }


        sv = v.findViewById(R.id.mSearch);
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



        return v;
    }


    private void getwithDrawallist() {

        shimmer_view_container.startShimmerAnimation();

        dialog.show();

        Map<String, String> item = new HashMap<>();
        item.put("process", "USER_LIST");
        item.put("user_id", PrefsManager.read(PrefsManager.USERID, ""));
        item.put("plattype", Constant.plattype);
        item.put("org_id", PrefsManager.read(PrefsManager.org_id, ""));
        item.put("members", "FALSE");


        new NetworkManager((Activity) mContext, MemListFrag.this, "1", Constant.HomeUrl, item, PrefsManager.read(PrefsManager.USERTOKEN, ""));
    }


    @Override
    public void onSuccess(JSONObject res, String process) {
        Log.e("MemListResponse", res.toString());

        shimmer_view_container.stopShimmerAnimation();
        dialog.dismiss();
        try {

            if (process.equals("1")) {
                if (res.getString("rescode").equals("1")) {
                    List = new ArrayList<MemListModel>();

                    JSONArray ar = res.getJSONArray("data");

                    for (int i = 0; i < ar.length(); i++) {

                        MemListModel n = new MemListModel();

                        JSONObject js = (JSONObject) ar.get(i);

                        n.user_id = js.getString("user_id");
                        n.user_name = js.getString("user_name");
                        n.user_phone = js.getString("user_phone");
                        n.user_phone_2 = js.getString("user_phone_2");
                        n.prof_dob = js.getString("prof_dob");
                        n.prof_gender = js.getString("prof_gender");
                        n.prof_cnic = js.getString("prof_cnic");
                        n.supervisor_name = js.getString("supervisor_name");
                        n.supervisor_phone = js.getString("supervisor_phone");
                        n.user_image = js.getString("user_image");
                        n.salary = js.getString("salary");
                        n.designation = js.getString("designation");

                        n.sal_date = js.getString("sal_date");
                        n.join_date = js.getString("join_date");
                        n.emp_id = js.getString("emp_id");


                        List.add(n);


                    }



                    searchLayout.setVisibility(View.VISIBLE);

                    mAdapter = new MemListRecViewAdapter(mContext, List);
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

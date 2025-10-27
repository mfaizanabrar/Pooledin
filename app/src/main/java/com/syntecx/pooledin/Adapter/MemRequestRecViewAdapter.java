package com.syntecx.pooledin.Adapter;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.squareup.picasso.Picasso;
import com.syntecx.pooledin.Activities.ApprovalRequest.ApprovalRequestActivity;
import com.syntecx.pooledin.Activities.OffloadRequest.RequestAmountActivity;
import com.syntecx.pooledin.Activities.OffloadRequest.RequestAmountLogsActivity;
import com.syntecx.pooledin.Model.MemRequestModel;
import com.syntecx.pooledin.Network.NetworkManager;
import com.syntecx.pooledin.Network.ResponseListner;
import com.syntecx.pooledin.Pref.PrefsManager;
import com.syntecx.pooledin.R;
import com.syntecx.pooledin.Utils.Constant;
import com.syntecx.pooledin.Utils.Utilss;

import org.json.JSONException;
import org.json.JSONObject;

import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import androidx.recyclerview.widget.RecyclerView;
import de.hdodenhof.circleimageview.CircleImageView;
import pl.droidsonroids.gif.GifImageView;

/**
 * Created by Faizan.
 */

public class MemRequestRecViewAdapter extends RecyclerView.Adapter<MemRequestRecViewAdapter.ViewHolder> implements ResponseListner {
    private Context mContext;
    public ArrayList<MemRequestModel> mList;

    private ProgressDialog dialog;
    String req_id;
    String comment_text;


    public MemRequestRecViewAdapter(Context contexts, ArrayList<MemRequestModel> list) {
        this.mContext = contexts;
        this.mList = list;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(parent.getContext());
        View itemView = inflater.inflate(R.layout.mem_request_single_layout, parent, false);

        dialog = new ProgressDialog(mContext, R.style.MyTheme2);
        dialog.setCancelable(false);
        dialog.setProgressStyle(android.R.style.Widget_ProgressBar_Small);


        return new ViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, final int position) {

        MemRequestModel c = mList.get(position);


        NumberFormat formatteraaa = new DecimalFormat("#,###");
        double myNumberaaaa = Double.parseDouble(mList.get(position).sal_amount);
        String reqAmount = formatteraaa.format(myNumberaaaa);


        NumberFormat formatteraaaaaaa = new DecimalFormat("#,###");
        double myNumberaaaaaaa = Double.parseDouble(mList.get(position).as_amount);
        String asAmount = formatteraaaaaaa.format(myNumberaaaaaaa);


        NumberFormat formaaaaatteraaaaaaa = new DecimalFormat("#,###");
        double myNuaaamberaaaaaaa = Double.parseDouble(mList.get(position).as_trans_fee);
        String traFee = formaaaaatteraaaaaaa.format(myNuaaamberaaaaaaa);


        holder.memName.setText(mList.get(position).prof_name);
        holder.salaryTV.setText("PKR " + reqAmount);
        holder.requestedAmountTV.setText("PKR " + asAmount);

        holder.commentTV.setText(mList.get(position).as_comment);

        holder.trnsactionFeeTV.setText("PKR " + traFee);
        holder.date.setText(mList.get(position).as_sdt);

        if (mList.get(position).as_status.equals("4")) {
            holder.acceptIV.setVisibility(View.VISIBLE);
            holder.rejectIV.setVisibility(View.VISIBLE);
        } else {
            holder.acceptIV.setVisibility(View.GONE);
            holder.rejectIV.setVisibility(View.GONE);
        }


        String imageUri = c.prof_image;
        if (imageUri.equals("")) {
        } else {

            Picasso.with(mContext).load(imageUri)
                    .placeholder(R.drawable.loading)
                    .error(R.drawable.loading)
                    .into(holder.notification_user_profileImage);


            holder.notification_user_profileImage.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    LayoutInflater li = LayoutInflater.from(mContext);
                    View promptsView = li.inflate(R.layout.message_image, null);


                    final AlertDialog.Builder alertDialogBuilder = new AlertDialog.Builder(
                            mContext);

                    alertDialogBuilder.setView(promptsView);

                    final AlertDialog alertDialog = alertDialogBuilder.create();

                    final ImageView messageImageView = (ImageView) promptsView.findViewById(R.id.messageImageView);

                    Picasso.with(mContext).load(imageUri)
                            .placeholder(R.drawable.loading).into(messageImageView);


                    alertDialog.show();

                }
            });


            holder.acceptIV.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    req_id = mList.get(position).as_id;

                    showAcceptDialog();

                }
            });


            holder.rejectIV.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    req_id = mList.get(position).as_id;
                    showRejectDialog();
                }
            });


        }


    }

    private void showRejectDialog() {

        BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(mContext, R.style.BottomSheetDialogTheme);

        View bottomSheetView = LayoutInflater.from(mContext).inflate(R.layout.layout_mem_request_bottom_sheet, null, false);

        GifImageView acceptGIf = (GifImageView) bottomSheetView.findViewById(R.id.acceptGIf);
        GifImageView declineGIf = (GifImageView) bottomSheetView.findViewById(R.id.declineGIf);

        acceptGIf.setVisibility(View.GONE);
        declineGIf.setVisibility(View.VISIBLE);

        TextView textMessage = (TextView) bottomSheetView.findViewById(R.id.textMessage);
        textMessage.setText("Are you sure you reject request?");

        EditText commentET = (EditText) bottomSheetView.findViewById(R.id.commentET);


        Button settingBtn = (Button) bottomSheetView.findViewById(R.id.settingBtn);
        settingBtn.setText("Reject");
        settingBtn.setBackgroundResource(R.drawable.rounded_red_shape);
        settingBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                bottomSheetDialog.dismiss();

                comment_text = commentET.getText().toString();

                rejectRequest();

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

    private void showAcceptDialog() {

        BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(mContext, R.style.BottomSheetDialogTheme);

        View bottomSheetView = LayoutInflater.from(mContext).inflate(R.layout.layout_mem_request_bottom_sheet, null, false);

        GifImageView acceptGIf = (GifImageView) bottomSheetView.findViewById(R.id.acceptGIf);
        GifImageView declineGIf = (GifImageView) bottomSheetView.findViewById(R.id.declineGIf);

        acceptGIf.setVisibility(View.VISIBLE);
        declineGIf.setVisibility(View.GONE);

        TextView textMessage = (TextView) bottomSheetView.findViewById(R.id.textMessage);
        textMessage.setText("Are you sure you approve request?");

        EditText commentET = (EditText) bottomSheetView.findViewById(R.id.commentET);


        Button settingBtn = (Button) bottomSheetView.findViewById(R.id.settingBtn);
        settingBtn.setText("Approve");
        settingBtn.setBackgroundResource(R.drawable.rounded_green_shape);
        settingBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                bottomSheetDialog.dismiss();

                comment_text = commentET.getText().toString();

                acceptRequest();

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


    public void acceptRequest() {

        dialog.show();

        Map<String, String> item = new HashMap<>();
        // the POST parameters:
        item.put("process", "ADV_SAL_REQ_APPROVE");
        item.put("user_id", PrefsManager.read(PrefsManager.USERID, ""));
        item.put("plattype", Constant.plattype);
        item.put("org_id", PrefsManager.read(PrefsManager.org_id, ""));
        item.put("req_id", req_id);
        item.put("comment_text", comment_text);


        new NetworkManager((Activity) mContext, MemRequestRecViewAdapter.this, "1", Constant.HomeUrl, item, PrefsManager.read(PrefsManager.USERTOKEN, ""));

    }


    public void rejectRequest() {

        dialog.show();

        Map<String, String> item = new HashMap<>();
        // the POST parameters:
        item.put("process", "ADV_SAL_REQ_REJECT");
        item.put("user_id", PrefsManager.read(PrefsManager.USERID, ""));
        item.put("plattype", Constant.plattype);
        item.put("org_id", PrefsManager.read(PrefsManager.org_id, ""));
        item.put("req_id", req_id);
        item.put("comment_text", comment_text);


        new NetworkManager((Activity) mContext, MemRequestRecViewAdapter.this, "1", Constant.HomeUrl, item, PrefsManager.read(PrefsManager.USERTOKEN, ""));

    }


    @Override
    public int getItemCount() {
        return mList.size();
    }

    @SuppressLint("ResourceAsColor")
    @Override
    public void onSuccess(JSONObject res, String process) {
        Log.e("MemReqRecRes", res.toString());
        dialog.dismiss();

        try {

            //Approve Request
            if (process.equals("1")) {
                if (res.getString("rescode").equals("1")) {

                    String data = res.getString("data");

                    String message = res.getString("message");
                    Utilss.showSuccessToast(message);

                    Intent list = new Intent(mContext, ApprovalRequestActivity.class);
                    mContext.startActivity(list);
                    ((Activity) mContext).finish();


                } else {
                    dialog.dismiss();
                    String message = res.getString("message");
                    Utilss.showErrorDialog(mContext, message);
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


    public static class ViewHolder extends RecyclerView.ViewHolder {

        TextView memName, salaryTV, requestedAmountTV, trnsactionFeeTV, commentTV, date;
        ImageView acceptIV, rejectIV;


        CircleImageView notification_user_profileImage;


        public ViewHolder(View itemView) {
            super(itemView);

            notification_user_profileImage = (CircleImageView) itemView.findViewById(R.id.notification_user_profileImage);

            memName = (TextView) itemView.findViewById(R.id.memName);
            salaryTV = (TextView) itemView.findViewById(R.id.salaryTV);
            requestedAmountTV = (TextView) itemView.findViewById(R.id.requestedAmountTV);
            trnsactionFeeTV = (TextView) itemView.findViewById(R.id.trnsactionFeeTV);
            commentTV = (TextView) itemView.findViewById(R.id.commentTV);
            date = (TextView) itemView.findViewById(R.id.date);

            acceptIV = (ImageView) itemView.findViewById(R.id.acceptIV);
            rejectIV = (ImageView) itemView.findViewById(R.id.rejectIV);

            itemView.setTag(itemView);
        }
    }
}
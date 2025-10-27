package com.syntecx.pooledin.Adapter;

import android.Manifest;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.DownloadManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.net.Uri;
import android.os.Environment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import com.squareup.picasso.Picasso;
import com.syntecx.pooledin.Model.ReqAmountLogModel;
import com.syntecx.pooledin.R;
import com.syntecx.pooledin.Utils.Utilss;

import java.io.File;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.ArrayList;

import androidx.core.app.ActivityCompat;
import androidx.recyclerview.widget.RecyclerView;

/**
 * Created by Faizan.
 */

public class ReqAmountLogRecViewAdapter extends RecyclerView.Adapter<ReqAmountLogRecViewAdapter.ViewHolder> {
    private Context mContext;
    public ArrayList<ReqAmountLogModel> mList;

    String date, name;


    public ReqAmountLogRecViewAdapter(Context contexts, ArrayList<ReqAmountLogModel> list) {
        this.mContext = contexts;
        this.mList = list;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(parent.getContext());
        View itemView = inflater.inflate(R.layout.request_amount_log_single_layout, parent, false);


        return new ViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, final int position) {

        ReqAmountLogModel c = mList.get(position);

        date = mList.get(position).off_sdt;
        name = mList.get(position).prof_name;

        NumberFormat formatteraa = new DecimalFormat("#,###");
        double myNumberaa = Double.parseDouble(mList.get(position).sal_amount);
        String formattedNumberaa = formatteraa.format(myNumberaa);

        NumberFormat formatteraaa = new DecimalFormat("#,###");
        double myNumberaaaa = Double.parseDouble(mList.get(position).off_amount);
        String formattedNumberaaaaa = formatteraaa.format(myNumberaaaa);


        String[] splittime = mList.get(position).off_sdt.split("\\ ");
        String tt1 = splittime[1];
        String[] splittimeaaa = tt1.split("\\:");
        String t1 = splittimeaaa[1];
        String t2 = splittimeaaa[2];

        String time = t1 + ":" + t2;

        holder.dateTV.setText(splittime[0]);
        holder.offloadAmountTV.setText(formattedNumberaaaaa);


        String status = mList.get(position).off_status;
        if (status.equals("1")) {
            //Approved
            holder.statusTV.setText("Transferred");
            holder.statusTV.setTextColor(Color.parseColor("#4CAF50"));
            holder.offloadAmountTV.setTextColor(Color.parseColor("#4CAF50"));
            holder.dateTV.setText(splittime[0] + "    " + time);
            holder.attchemnet.setVisibility(View.VISIBLE);
        } else if (status.equals("4")) {
            //Pending
            holder.statusTV.setText("Pending");
            holder.statusTV.setTextColor(Color.parseColor("#FFC107"));
        } else if (status.equals("9")) {
            //Rejected
            holder.statusTV.setText("Rejected");
            holder.statusTV.setTextColor(Color.parseColor("#f44336"));
        } else if (status.equals("10")) {
            //InProcess
            holder.statusTV.setText("Processing..");
            holder.statusTV.setTextColor(Color.parseColor("#f44336"));
        }


        String imageUri = mList.get(position).attachments;

        holder.attchemnet.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if (imageUri.equals("") || imageUri.equals("null")) {
                    Utilss.showErrorDialog(mContext, "No Proof Attach");
                } else {
                    LayoutInflater li = LayoutInflater.from(mContext);
                    View promptsView = li.inflate(R.layout.image_dialog, null);

                    final AlertDialog.Builder alertDialogBuilder = new AlertDialog.Builder(
                            mContext);

                    alertDialogBuilder.setView(promptsView);

                    final AlertDialog alertDialog = alertDialogBuilder.create();

                    final ImageView messageImageView = (ImageView) promptsView.findViewById(R.id.messageImageView);

                    Picasso.with(mContext).load(imageUri)
                            .error(R.drawable.loading)
                            .placeholder(R.drawable.loading).into(messageImageView);


                    ImageView closeAtt = (ImageView) promptsView.findViewById(R.id.closeAtt);
                    closeAtt.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            alertDialog.dismiss();
                        }
                    });


                    ImageView imageDownload = (ImageView) promptsView.findViewById(R.id.imageDownload);
                    imageDownload.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View view) {

                            if (ActivityCompat.checkSelfPermission(mContext, Manifest.permission.WRITE_EXTERNAL_STORAGE) == PackageManager.PERMISSION_GRANTED) {

                                String filea = imageUri;

                                String filename = filea.substring(filea.lastIndexOf("/") + 1);

                                File file = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS), filename);

                                if (file.exists()) {//File Exists

                                    Utilss.showErrorDialog(mContext, "File Already Downloaded");

                                } else {
                                    alertDialog.dismiss();
                                    downloadFile(filea);
                                }
                            } else {

                                ActivityCompat.requestPermissions((Activity) mContext, new String[]{Manifest.permission.WRITE_EXTERNAL_STORAGE}, 44);

                            }

                        }
                    });


                    alertDialog.show();
                }


            }
        });


    }


    @Override
    public int getItemCount() {
        return mList.size();
    }


    public static class ViewHolder extends RecyclerView.ViewHolder {

        TextView dateTV, offloadAmountTV, statusTV;
        ImageView attchemnet;


        public ViewHolder(View itemView) {
            super(itemView);

            attchemnet = (ImageView) itemView.findViewById(R.id.attchemnet);


            dateTV = (TextView) itemView.findViewById(R.id.dateTV);
            offloadAmountTV = (TextView) itemView.findViewById(R.id.offloadAmountTV);
            statusTV = (TextView) itemView.findViewById(R.id.statusTV);


            itemView.setTag(itemView);
        }
    }

    public void downloadFile(String url) {

        Utilss.showSuccessToast("Downloading Started");

        DownloadManager.Request dmr = new DownloadManager.Request(Uri.parse(url));

        String fileName = name + "__" + date;

        // String fileName = URLUtil.guessFileName(url, null, MimeTypeMap.getFileExtensionFromUrl(url));

        dmr.setTitle(fileName);
        dmr.setDescription("Some descrition about file"); //optional
        dmr.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, fileName);
        dmr.setNotificationVisibility(DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED);
        dmr.setAllowedNetworkTypes(DownloadManager.Request.NETWORK_WIFI | DownloadManager.Request.NETWORK_MOBILE);
        DownloadManager manager = (DownloadManager) mContext.getSystemService(Context.DOWNLOAD_SERVICE);
        manager.enqueue(dmr);
    }
}
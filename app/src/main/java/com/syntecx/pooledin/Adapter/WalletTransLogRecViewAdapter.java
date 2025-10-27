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
import android.webkit.MimeTypeMap;
import android.webkit.URLUtil;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.core.app.ActivityCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.squareup.picasso.Picasso;
import com.syntecx.pooledin.Model.WalletTransLogModel;
import com.syntecx.pooledin.R;
import com.syntecx.pooledin.Utils.Utilss;

import java.io.File;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.ArrayList;

/**
 * Created by Faizan.
 */

public class WalletTransLogRecViewAdapter extends RecyclerView.Adapter<WalletTransLogRecViewAdapter.ViewHolder> {
    private Context mContext;
    public ArrayList<WalletTransLogModel> mList;

    int cou;


    public WalletTransLogRecViewAdapter(Context contexts, ArrayList<WalletTransLogModel> list) {
        this.mContext = contexts;
        this.mList = list;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(parent.getContext());
        View itemView = inflater.inflate(R.layout.wallet_trans_single_layout, parent, false);
        return new ViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, final int position) {

        final WalletTransLogModel c = mList.get(position);


        String repimg = c.attachment;
        if (repimg.equals("")) {
            holder.attachmentLayout.setVisibility(View.GONE);
        } else {
            holder.attachmentLayout.setVisibility(View.VISIBLE);

            holder.attachmentLayout.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    LayoutInflater li = LayoutInflater.from(mContext);
                    View promptsView = li.inflate(R.layout.image_dialog, null);

                    final AlertDialog.Builder alertDialogBuilder = new AlertDialog.Builder(
                            mContext);

                    alertDialogBuilder.setView(promptsView);

                    final AlertDialog alertDialog = alertDialogBuilder.create();

                    final ImageView messageImageView = (ImageView) promptsView.findViewById(R.id.messageImageView);

                    Picasso.with(mContext).load(repimg)
                            .error(R.drawable.loading)
                            .placeholder(R.drawable.loading).into(messageImageView);


                    ImageView imageDownload = (ImageView) promptsView.findViewById(R.id.imageDownload);
                    imageDownload.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View view) {

                            if (ActivityCompat.checkSelfPermission(mContext, Manifest.permission.WRITE_EXTERNAL_STORAGE) == PackageManager.PERMISSION_GRANTED) {

                                String filea = repimg;

                                String filename = filea.substring(filea.lastIndexOf("/") + 1);

                                File file = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS), filename);

                                if (file.exists()) {//File Exists

                                    Utilss.showErrorDialog(mContext, "File Already Downloaded");

                                } else {
                                    downloadFile(filea);
                                }
                            } else {

                                ActivityCompat.requestPermissions((Activity) mContext, new String[]{Manifest.permission.WRITE_EXTERNAL_STORAGE}, 44);

                            }

                        }
                    });


                    alertDialog.show();

                }
            });


        }


        String[] splittime = mList.get(position).log_sdt.split("\\ ");
        String tt1 = splittime[0];


        holder.time.setText(tt1);
        holder.statmentTV.setText(mList.get(position).statement);


        NumberFormat formattera = new DecimalFormat("#,###");
        double myNumbera = Double.parseDouble(mList.get(position).log_trans_amount);
        String amount = formattera.format(myNumbera);

        String status = mList.get(position).log_trans_type;

        if (status.equals("1")) {
            holder.amountTV.setTextColor(Color.parseColor("#d50000"));
            holder.amountTV.setText("Rs. " + amount + " Dr");
        } else {
            holder.amountTV.setTextColor(Color.parseColor("#000000"));
            holder.amountTV.setText("Rs. " + amount + " Cr");
        }


        String bav = mList.get(position).balance;
        if (bav.equals("") || bav.equals("null")) {

            holder.balanceTV.setText("Rs. " + "0");

        } else {
            NumberFormat formatteraa = new DecimalFormat("#,###");
            double myNumberaa = Double.parseDouble(mList.get(position).balance);
            String balance = formatteraa.format(myNumberaa);
            holder.balanceTV.setText("Rs. " + balance);
        }


    }


    @Override
    public int getItemCount() {
        return mList.size();
    }


    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView statmentTV, time;
        LinearLayout attachmentLayout;
        TextView amountTV, balanceTV;


        public ViewHolder(View itemView) {
            super(itemView);

            statmentTV = (TextView) itemView.findViewById(R.id.statmentTV);
            time = (TextView) itemView.findViewById(R.id.time);

            attachmentLayout = (LinearLayout) itemView.findViewById(R.id.attachmentLayout);

            amountTV = (TextView) itemView.findViewById(R.id.amountTV);
            balanceTV = (TextView) itemView.findViewById(R.id.balanceTV);


            itemView.setTag(itemView);
        }
    }


    public void downloadFile(String url) {

        Utilss.showSuccessToast("Downloading Started");

        DownloadManager.Request dmr = new DownloadManager.Request(Uri.parse(url));


        String fileName = URLUtil.guessFileName(url, null, MimeTypeMap.getFileExtensionFromUrl(url));

        dmr.setTitle(fileName);
        dmr.setDescription("Some descrition about file"); //optional
        dmr.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, fileName);
        dmr.setNotificationVisibility(DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED);
        dmr.setAllowedNetworkTypes(DownloadManager.Request.NETWORK_WIFI | DownloadManager.Request.NETWORK_MOBILE);
        DownloadManager manager = (DownloadManager) mContext.getSystemService(Context.DOWNLOAD_SERVICE);
        manager.enqueue(dmr);
    }

}
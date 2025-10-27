package com.syntecx.pooledin.Adapter;

import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.squareup.picasso.Picasso;
import com.syntecx.pooledin.Activities.General.MainActivity;
import com.syntecx.pooledin.Activities.OffloadRequest.RequestAmountLogsActivity;
import com.syntecx.pooledin.Activities.PoolAdvance.PoolAdvanceLogActivity;
import com.syntecx.pooledin.CustomFilter.NotificationCustomFilter;
import com.syntecx.pooledin.Model.NotificationModel;
import com.syntecx.pooledin.Pref.PrefsManager;
import com.syntecx.pooledin.R;

import java.util.ArrayList;

import androidx.recyclerview.widget.RecyclerView;
import de.hdodenhof.circleimageview.CircleImageView;

/**
 * Created by Faizan.
 */

public class NotificationRecViewAdapter extends RecyclerView.Adapter<NotificationRecViewAdapter.ViewHolder> implements Filterable {
    private Context mContext;
    public ArrayList<NotificationModel> mList;
    NotificationCustomFilter filter;


    public NotificationRecViewAdapter(Context contexts, ArrayList<NotificationModel> list) {
        this.mContext = contexts;
        this.mList = list;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(parent.getContext());
        View itemView = inflater.inflate(R.layout.notification_single_layout, parent, false);


        return new ViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, final int position) {

        NotificationModel c = mList.get(position);

        holder.notification_Head.setText(mList.get(position).notify_title);
        holder.notification_Text.setText(mList.get(position).notify_text);
        holder.notification_date.setText(mList.get(position).notify_sdt);


        if (mList.get(position).notify_type.equals("1")) {
            holder.arrow.setVisibility(View.VISIBLE);
            holder.arrow.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    Intent intent = new Intent(mContext, PoolAdvanceLogActivity.class);
                    mContext.startActivity(intent);
                }
            });

        }

        if (mList.get(position).notify_type.equals("2")) {
            holder.arrow.setVisibility(View.VISIBLE);
            holder.arrow.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    Intent intent = new Intent(mContext, RequestAmountLogsActivity.class);
                    mContext.startActivity(intent);
                }
            });

        }

        if (mList.get(position).notify_type.equals("3")) {
            holder.arrow.setVisibility(View.VISIBLE);
            holder.arrow.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    Intent intent = new Intent(mContext, RequestAmountLogsActivity.class);
                    mContext.startActivity(intent);
                }
            });

        }


        if (mList.get(position).notify_type.equals("4")) {
            holder.arrow.setVisibility(View.VISIBLE);
            holder.arrow.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {

                    PrefsManager.write(PrefsManager.isHomeNotification, "true");
                    Intent intent = new Intent(mContext, MainActivity.class);
                    intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK | Intent.FLAG_ACTIVITY_CLEAR_TOP);

                    mContext.startActivity(intent);

                }
            });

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


        }


    }

    //RETURN FILTER OBJ
    @Override
    public Filter getFilter() {
        if (filter == null) {
            filter = new NotificationCustomFilter(mList, this);
        }
        return filter;
    }


    @Override
    public int getItemCount() {
        return mList.size();
    }


    public static class ViewHolder extends RecyclerView.ViewHolder {

        TextView notification_Text, notification_date, notification_Head;

        CircleImageView notification_user_profileImage;
        LinearLayout detailLayout;
        ImageView arrow;


        public ViewHolder(View itemView) {
            super(itemView);

            notification_user_profileImage = (CircleImageView) itemView.findViewById(R.id.notification_user_profileImage);

            notification_Head = (TextView) itemView.findViewById(R.id.notification_Head);

            notification_Text = (TextView) itemView.findViewById(R.id.notification_Text);

            notification_date = (TextView) itemView.findViewById(R.id.notification_date);

            detailLayout = (LinearLayout) itemView.findViewById(R.id.detailLayout);
            arrow = (ImageView) itemView.findViewById(R.id.arrow);

            itemView.setTag(itemView);
        }
    }
}
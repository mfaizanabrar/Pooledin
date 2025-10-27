package com.syntecx.pooledin.Adapter;

import android.app.AlertDialog;
import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.squareup.picasso.Picasso;
import com.syntecx.pooledin.Model.PoolAdvanceLogModel;
import com.syntecx.pooledin.R;

import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.ArrayList;

import de.hdodenhof.circleimageview.CircleImageView;

/**
 * Created by Faizan.
 */

public class PoolAdvanceLogRecViewAdapter extends RecyclerView.Adapter<PoolAdvanceLogRecViewAdapter.ViewHolder> {
    private Context mContext;
    public ArrayList<PoolAdvanceLogModel> mList;


    public PoolAdvanceLogRecViewAdapter(Context contexts, ArrayList<PoolAdvanceLogModel> list) {
        this.mContext = contexts;
        this.mList = list;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(parent.getContext());
        View itemView = inflater.inflate(R.layout.pool_advance_log_single_layout, parent, false);


        return new ViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, final int position) {

        PoolAdvanceLogModel c = mList.get(position);

        NumberFormat formatteraa = new DecimalFormat("#,###");
        double myNumberaa = Double.parseDouble(mList.get(position).as_trans_fee);
        String formattedNumberaa = formatteraa.format(myNumberaa);

        NumberFormat formatteraaa = new DecimalFormat("#,###");
        double myNumberaaaa = Double.parseDouble(mList.get(position).as_amount);
        String formattedNumberaaaaa = formatteraaa.format(myNumberaaaa);

        String[] splittime = mList.get(position).as_sdt.split("\\ ");
        String tt1 = splittime[1];
        String[] splittimeaaa =tt1.split("\\:");
        String t1 = splittimeaaa[1];
        String t2 = splittimeaaa[2];

        String time = t1+":"+t2;





        holder.dateTV.setText(splittime[0]);
        holder.offloadAmountTV.setText(formattedNumberaaaaa);
        holder.trasactionAmountTV.setText(formattedNumberaa);


        String status = mList.get(position).as_status;
        if (status.equals("1")) {
            //Approved
            holder.statusTV.setText("Amount Withdrawn");
            holder.offloadAmountTV.setTextColor(Color.parseColor("#4CAF50"));
            holder.statusTV.setTextColor(Color.parseColor("#4CAF50"));

            holder.dateTV.setText(splittime[0]+"    "+time);
            holder.trasactionAmountTV.setTextColor(Color.parseColor("#f51b00"));


        } else if (status.equals("4")) {
            //Pending
            holder.statusTV.setText("Approval Pending");
            holder.statusTV.setTextColor(Color.parseColor("#f51b00"));
        } else if (status.equals("9")) {
            //Rejected
            holder.statusTV.setText("Rejected");
            holder.statusTV.setTextColor(Color.parseColor("#f44336"));
        } else if (status.equals("10")) {
            //InProcess
            holder.statusTV.setText("In Process");
            holder.statusTV.setTextColor(Color.parseColor("#F9A825"));
        }


    }


    @Override
    public int getItemCount() {
        return mList.size();
    }


    public static class ViewHolder extends RecyclerView.ViewHolder {

        TextView dateTV, offloadAmountTV, statusTV, trasactionAmountTV;


        public ViewHolder(View itemView) {
            super(itemView);

            dateTV = (TextView) itemView.findViewById(R.id.dateTV);
            offloadAmountTV = (TextView) itemView.findViewById(R.id.offloadAmountTV);
            statusTV = (TextView) itemView.findViewById(R.id.statusTV);
            trasactionAmountTV = (TextView) itemView.findViewById(R.id.trasactionAmountTV);

            itemView.setTag(itemView);
        }
    }
}
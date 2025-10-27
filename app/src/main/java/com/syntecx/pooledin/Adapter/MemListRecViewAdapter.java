package com.syntecx.pooledin.Adapter;

import android.app.AlertDialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.ImageView;
import android.widget.TextView;

import com.squareup.picasso.Picasso;
import com.syntecx.pooledin.CustomFilter.MemListCustomFilter;
import com.syntecx.pooledin.Model.MemListModel;
import com.syntecx.pooledin.R;

import java.util.ArrayList;

import androidx.recyclerview.widget.RecyclerView;
import de.hdodenhof.circleimageview.CircleImageView;

/**
 * Created by Faizan.
 */

public class MemListRecViewAdapter extends RecyclerView.Adapter<MemListRecViewAdapter.ViewHolder> implements Filterable {
    private Context mContext;
    public ArrayList<MemListModel> mList;
    MemListCustomFilter filter;


    public MemListRecViewAdapter(Context contexts, ArrayList<MemListModel> list) {
        this.mContext = contexts;
        this.mList = list;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(parent.getContext());
        View itemView = inflater.inflate(R.layout.mem_list_single_layout, parent, false);


        return new ViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, final int position) {

        MemListModel c = mList.get(position);


        holder.memName.setText(mList.get(position).user_name);

        holder.cnicTV.setText(mList.get(position).prof_cnic);
        holder.phoneTV.setText(mList.get(position).user_phone);

        if (mList.get(position).prof_gender.equals("1")) {
            holder.genderTV.setText("Male");
        } else if (mList.get(position).prof_gender.equals("2")) {
            holder.genderTV.setText("Female");
        } else {
            holder.genderTV.setText("Other");
        }

        holder.empIdTV.setText(mList.get(position).emp_id);

        holder.destinationTV.setText(mList.get(position).designation);
        holder.joinDateTV.setText(mList.get(position).join_date);
        holder.superviorNameTV.setText(mList.get(position).supervisor_name);
        holder.superviorPhoneTV.setText(mList.get(position).supervisor_phone);


        String imageUri = c.user_image;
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
            filter = new MemListCustomFilter(mList, this);
        }
        return filter;
    }


    @Override
    public int getItemCount() {
        return mList.size();
    }


    public static class ViewHolder extends RecyclerView.ViewHolder {

        TextView memName, cnicTV, phoneTV, genderTV, destinationTV, joinDateTV, superviorNameTV, superviorPhoneTV, empIdTV;

        CircleImageView notification_user_profileImage;


        public ViewHolder(View itemView) {
            super(itemView);

            notification_user_profileImage = (CircleImageView) itemView.findViewById(R.id.notification_user_profileImage);

            memName = (TextView) itemView.findViewById(R.id.memName);
            cnicTV = (TextView) itemView.findViewById(R.id.cnicTV);
            phoneTV = (TextView) itemView.findViewById(R.id.phoneTV);
            genderTV = (TextView) itemView.findViewById(R.id.genderTV);
            destinationTV = (TextView) itemView.findViewById(R.id.destinationTV);
            joinDateTV = (TextView) itemView.findViewById(R.id.joinDateTV);
            superviorNameTV = (TextView) itemView.findViewById(R.id.superviorNameTV);
            superviorPhoneTV = (TextView) itemView.findViewById(R.id.superviorPhoneTV);
            empIdTV = (TextView) itemView.findViewById(R.id.empIdTV);


            itemView.setTag(itemView);
        }
    }
}
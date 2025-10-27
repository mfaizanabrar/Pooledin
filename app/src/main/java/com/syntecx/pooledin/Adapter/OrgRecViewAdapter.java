package com.syntecx.pooledin.Adapter;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.syntecx.pooledin.Model.OrgModel;
import com.syntecx.pooledin.Pref.PrefsManager;
import com.syntecx.pooledin.R;

import java.util.ArrayList;

/**
 * Created by Faizan.
 */

public class OrgRecViewAdapter extends RecyclerView.Adapter<OrgRecViewAdapter.ViewHolder>  {
    private Context mContext;
    public ArrayList<OrgModel> mList;

    private static CheckBox lastChecked = null;
    private static int lastCheckedPos = 0;

    public OrgRecViewAdapter(Context contexts, ArrayList<OrgModel> list) {
        this.mContext = contexts;
        this.mList = list;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(parent.getContext());
        View itemView = inflater.inflate(R.layout.org_list_item, parent, false);
        return new ViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(final ViewHolder holder, final int position) {

        OrgModel c = mList.get(position);

        holder.org_name.setText(mList.get(position).org_name);

        holder.descTv.setVisibility(View.VISIBLE);

        String name = mList.get(position).org_name;
        String n= PrefsManager.read(PrefsManager.org_name,"" );

        if(name.equals(n)){
            holder.descTv.setChecked(true);
            holder.descTv.setVisibility(View.GONE);
        }


//        String imageUri = c.org_logo;
//        Picasso.with(mContext).load(imageUri)
//                .placeholder(R.drawable.loading)
//                .error(R.drawable.loading)
//                .into(holder.org_Image);


        //for default check in first item
        if (position == 0 && mList.get(0).isChecked() && holder.descTv.isChecked()) {
            lastChecked = holder.descTv;
            lastCheckedPos = 0;

        }



        holder.descTv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                CheckBox cb = holder.descTv;
                int clickedPos = position;

                if (cb.isChecked()) {
                    if (lastChecked != null) {
                        lastChecked.setChecked(false);
                        mList.get(lastCheckedPos).setChecked(false);

                    }

                    lastChecked = cb;
                    lastCheckedPos = clickedPos;
                } else
                    lastChecked = null;

                mList.get(clickedPos).setChecked(cb.isChecked());

              //  holder.singleOrgLayout.setBackgroundColor(Color.parseColor("#BDBDBD"));

                PrefsManager.write(PrefsManager.IsOrgSelect,"true");

                PrefsManager.write(PrefsManager.org_id,mList.get(position).org_id);
                PrefsManager.write(PrefsManager.org_name,mList.get(position).org_name);
                PrefsManager.write(PrefsManager.mem_id,mList.get(position).member_id);
//                PrefsManager.write(PrefsManager.org_description,mList.get(position).org_desc);
//                PrefsManager.write(PrefsManager.org_logo,mList.get(position).org_logo);

            }
        });


    }


    @Override
    public int getItemCount() {
        return mList.size();

    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView org_Image;
        TextView org_name;

        LinearLayout singleOrgLayout;

        CheckBox descTv;


        public ViewHolder(View itemView) {
            super(itemView);

            descTv = (CheckBox) itemView.findViewById(R.id.descTv);
            org_name = (TextView) itemView.findViewById(R.id.org_name);
            org_Image = (ImageView) itemView.findViewById(R.id.org_Image);
            singleOrgLayout = (LinearLayout) itemView.findViewById(R.id.singleOrgLayout);

            itemView.setTag(itemView);
        }
    }
}
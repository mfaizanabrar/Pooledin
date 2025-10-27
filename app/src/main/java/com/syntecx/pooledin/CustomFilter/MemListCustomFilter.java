package com.syntecx.pooledin.CustomFilter;

import android.widget.Filter;

import com.syntecx.pooledin.Adapter.MemListRecViewAdapter;
import com.syntecx.pooledin.Model.MemListModel;

import java.util.ArrayList;

/**
 * Created by Faizan.
 */

public class MemListCustomFilter extends Filter {

    MemListRecViewAdapter adapter;
    ArrayList<MemListModel> filterList;


    public MemListCustomFilter(ArrayList<MemListModel> filterList, MemListRecViewAdapter adapter) {
        this.adapter = adapter;
        this.filterList = filterList;
    }

    @Override
    protected FilterResults performFiltering(CharSequence constraint) {

        FilterResults results = new FilterResults();
        if (constraint != null && constraint.length() > 0) {
            //CHANGE TO UPPER
            constraint = constraint.toString().toUpperCase();
            //STORE OUR FILTERED PLAYERS
            ArrayList<MemListModel> filteredPlayers = new ArrayList<>();
            for (int i = 0; i < filterList.size(); i++) {
                //CHECK
                if (filterList.get(i).user_name.toUpperCase().contains(constraint)) {
                    //ADD PLAYER TO FILTERED PLAYERS
                    filteredPlayers.add(filterList.get(i));
                }
            }
            results.count = filteredPlayers.size();
            results.values = filteredPlayers;
        } else {
            results.count = filterList.size();
            results.values = filterList;
        }
        return results;
    }

    @Override
    protected void publishResults(CharSequence constraint, FilterResults results) {
        adapter.mList = (ArrayList<MemListModel>) results.values;
        adapter.notifyDataSetChanged();
    }
}
//package com.syntecx.pooledin.CustomFilter;
//
//import android.widget.Filter;
//
//import com.syntecx.pooledin.Adapter.ContactsRecViewAdapter;
//import com.syntecx.pooledin.Model.ContactModel;
//
//import java.util.ArrayList;
//
///**
// * Created by Faizan.
// */
//
//public class ContactsCustomFilter extends Filter {
//
//    ContactsRecViewAdapter adapter;
//    ArrayList<ContactModel> filterList;
//
//
//    public ContactsCustomFilter(ArrayList<ContactModel> filterList, ContactsRecViewAdapter adapter) {
//        this.adapter = adapter;
//        this.filterList = filterList;
//    }
//
//    @Override
//    protected FilterResults performFiltering(CharSequence constraint) {
//
//        FilterResults results = new FilterResults();
//        if (constraint != null && constraint.length() > 0) {
//            //CHANGE TO UPPER
//            constraint = constraint.toString().toUpperCase();
//            //STORE OUR FILTERED PLAYERS
//            ArrayList<ContactModel> filteredPlayers = new ArrayList<>();
//            for (int i = 0; i < filterList.size(); i++) {
//                String s = filterList.get(i).isGroup;
//                if (s.equals("1")) {
//                    //CHECK
//                    if (filterList.get(i).team_name.toUpperCase().contains(constraint)) {
//                        //ADD PLAYER TO FILTERED PLAYERS
//                        filteredPlayers.add(filterList.get(i));
//                    }
//                } else {
//                    //CHECK
//                    if (filterList.get(i).contact_name.toUpperCase().contains(constraint)) {
//                        //ADD PLAYER TO FILTERED PLAYERS
//                        filteredPlayers.add(filterList.get(i));
//                    }
//                }
//
//
//            }
//            results.count = filteredPlayers.size();
//            results.values = filteredPlayers;
//        } else {
//            results.count = filterList.size();
//            results.values = filterList;
//        }
//        return results;
//    }
//
//    @Override
//    protected void publishResults(CharSequence constraint, FilterResults results) {
//        adapter.mList = (ArrayList<ContactModel>) results.values;
//        adapter.notifyDataSetChanged();
//    }
//}
package com.syntecx.pooledin.Fragments.DashBoard;

import android.app.Fragment;
import android.app.FragmentManager;
import android.app.FragmentTransaction;
import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.syntecx.pooledin.Fragments.Statements.BankTransferFrag;
import com.syntecx.pooledin.Fragments.Statements.WithDrawalFrag;
import com.syntecx.pooledin.R;


public class StatementFrag extends Fragment {

    private Context mContext;

    LinearLayout withDrawalLayout, bankTransferLayout;
    TextView withDrawalTV, bankTransferTV;
    View withDrawalView, bankTransferView;


    @Override
    public void onAttach(Context context) {
        super.onAttach(context);
        mContext = context;
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View v = inflater.inflate(R.layout.fragment_statement, container, false);

        withDrawalView = (View) v.findViewById(R.id.withDrawalView);
        bankTransferView = (View) v.findViewById(R.id.bankTransferView);

        withDrawalTV = (TextView) v.findViewById(R.id.withDrawalTV);
        bankTransferTV = (TextView) v.findViewById(R.id.bankTransferTV);

        withDrawalLayout = (LinearLayout) v.findViewById(R.id.withDrawalLayout);
        bankTransferLayout = (LinearLayout) v.findViewById(R.id.bankTransferLayout);

        withDrawalLayout.setOnClickListener(new MyButtonListner());
        bankTransferLayout.setOnClickListener(new MyButtonListner());

        setFragment();


        return v;
    }


    private void setFragment() {

        // create a FragmentManager
        FragmentManager fm = getFragmentManager();
        // create a FragmentTransaction to begin the transaction and replace the Fragment
        FragmentTransaction fragmentTransaction = fm.beginTransaction();
        // replace the FrameLayout with new Fragment
        fragmentTransaction.replace(R.id.fragment_place_statement, new WithDrawalFrag());
        fragmentTransaction.commit(); // save the changes

        fragmentChange(1);
    }

    private void fragmentChange(Integer fragment) {

        if (fragment == 1) {

            withDrawalView.setVisibility(View.VISIBLE);
            bankTransferView.setVisibility(View.GONE);

            withDrawalTV.setTextColor(Color.parseColor("#ffa200"));
            bankTransferTV.setTextColor(Color.parseColor("#FFFFFF"));

        } else if (fragment == 2) {

            withDrawalView.setVisibility(View.GONE);
            bankTransferView.setVisibility(View.VISIBLE);

            withDrawalTV.setTextColor(Color.parseColor("#FFFFFF"));
            bankTransferTV.setTextColor(Color.parseColor("#ffa200"));


        }


    }

    private class MyButtonListner implements View.OnClickListener {

        @Override
        public void onClick(View view) {

            Fragment fragment;
            int id = view.getId();


            if (id == R.id.withDrawalLayout) {

                fragment = new WithDrawalFrag();
                // create a FragmentManager
                FragmentManager fm = getFragmentManager();
                // create a FragmentTransaction to begin the transaction and replace the Fragment
                FragmentTransaction fragmentTransaction = fm.beginTransaction();
                // replace the FrameLayout with new Fragment
                fragmentTransaction.replace(R.id.fragment_place_statement, fragment);
                fragmentTransaction.commit(); // save the changes

                fragmentChange(1);

            } else if (id == R.id.bankTransferLayout) {

                fragment = new BankTransferFrag();
                // create a FragmentManager
                FragmentManager fm = getFragmentManager();
                // create a FragmentTransaction to begin the transaction and replace the Fragment
                FragmentTransaction fragmentTransaction = fm.beginTransaction();
                // replace the FrameLayout with new Fragment
                fragmentTransaction.replace(R.id.fragment_place_statement, fragment);
                fragmentTransaction.commit(); // save the changes

                fragmentChange(2);

            }


        }
    }
}


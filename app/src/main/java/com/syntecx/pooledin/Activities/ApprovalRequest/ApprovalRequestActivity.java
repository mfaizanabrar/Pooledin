package com.syntecx.pooledin.Activities.ApprovalRequest;

import android.app.Fragment;
import android.app.FragmentManager;
import android.app.FragmentTransaction;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.syntecx.pooledin.Activities.General.MainActivity;
import com.syntecx.pooledin.Activities.General.NotificationListActivity;
import com.syntecx.pooledin.Fragments.ApprovalRequest.MemListFrag;
import com.syntecx.pooledin.Fragments.ApprovalRequest.MemRequestList;
import com.syntecx.pooledin.Fragments.DashBoard.StatementFrag;
import com.syntecx.pooledin.Fragments.Statements.BankTransferFrag;
import com.syntecx.pooledin.Fragments.Statements.WithDrawalFrag;
import com.syntecx.pooledin.R;

import androidx.appcompat.app.AppCompatActivity;

public class ApprovalRequestActivity extends AppCompatActivity {

    LinearLayout withDrawalLayout, bankTransferLayout;
    TextView withDrawalTV, bankTransferTV;
    View withDrawalView, bankTransferView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_approval_request);



        ImageView arrow = (ImageView) findViewById(R.id.arrow);
        arrow.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                onBackPressed();
                finish();

            }
        });


        TextView toolbarTitle = (TextView) findViewById(R.id.toolbarTitle);
        toolbarTitle.setText("Approval Request");


        withDrawalView = (View) findViewById(R.id.withDrawalView);
        bankTransferView = (View) findViewById(R.id.bankTransferView);

        withDrawalTV = (TextView) findViewById(R.id.withDrawalTV);
        bankTransferTV = (TextView) findViewById(R.id.bankTransferTV);

        withDrawalLayout = (LinearLayout) findViewById(R.id.withDrawalLayout);
        bankTransferLayout = (LinearLayout) findViewById(R.id.bankTransferLayout);

        withDrawalLayout.setOnClickListener(new MyButtonListner());
        bankTransferLayout.setOnClickListener(new MyButtonListner());

        setFragment();

    }

    private void setFragment() {

        // create a FragmentManager
        FragmentManager fm = getFragmentManager();
        // create a FragmentTransaction to begin the transaction and replace the Fragment
        FragmentTransaction fragmentTransaction = fm.beginTransaction();
        // replace the FrameLayout with new Fragment
        fragmentTransaction.replace(R.id.fragment_place_statement, new MemRequestList());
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

                fragment = new MemRequestList();
                // create a FragmentManager
                FragmentManager fm = getFragmentManager();
                // create a FragmentTransaction to begin the transaction and replace the Fragment
                FragmentTransaction fragmentTransaction = fm.beginTransaction();
                // replace the FrameLayout with new Fragment
                fragmentTransaction.replace(R.id.fragment_place_statement, fragment);
                fragmentTransaction.commit(); // save the changes

                fragmentChange(1);

            } else if (id == R.id.bankTransferLayout) {

                fragment = new MemListFrag();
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

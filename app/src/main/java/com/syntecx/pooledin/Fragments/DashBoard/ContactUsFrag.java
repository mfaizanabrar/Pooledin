package com.syntecx.pooledin.Fragments.DashBoard;

import android.app.Activity;
import android.app.Fragment;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;

import com.syntecx.pooledin.R;
import com.syntecx.pooledin.Utils.Utilss;


public class ContactUsFrag extends Fragment {

    LinearLayout directMessageLayout, phoneLayout, whatsAppLayout, mailLayout, facebookLayout, webLayout, twitterLayout, addressLayout;

    private Context mContext;


    @Override
    public void onAttach(Context context) {
        super.onAttach(context);
        mContext = context;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View v = inflater.inflate(R.layout.fragment_contact_us, container, false);

        directMessageLayout = (LinearLayout) v.findViewById(R.id.directMessageLayout);
        phoneLayout = (LinearLayout) v.findViewById(R.id.phoneLayout);
        whatsAppLayout = (LinearLayout) v.findViewById(R.id.whatsAppLayout);
        mailLayout = (LinearLayout) v.findViewById(R.id.mailLayout);
        facebookLayout = (LinearLayout) v.findViewById(R.id.facebookLayout);
        webLayout = (LinearLayout) v.findViewById(R.id.webLayout);
        twitterLayout = (LinearLayout) v.findViewById(R.id.twitterLayout);
        addressLayout = (LinearLayout) v.findViewById(R.id.addressLayout);

        directMessageLayout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Uri sms_uri = Uri.parse("smsto:+93211234567");
                Intent sms_intent = new Intent(Intent.ACTION_SENDTO, sms_uri);
                //sms_intent.putExtra("sms_body", "Good Morning ! how r U ?");
                startActivity(sms_intent);
            }
        });


        phoneLayout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String num = "+93211234567";
                Utilss.openDialPad((Activity) mContext, num);
            }
        });


        whatsAppLayout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent sendIntent = new Intent();
                sendIntent.setAction(Intent.ACTION_SEND);
                sendIntent.putExtra(Intent.EXTRA_TEXT, "This is my text to send.");
                sendIntent.setType("text/plain");
                sendIntent.setPackage("com.whatsapp");
                startActivity(Intent.createChooser(sendIntent, ""));
                startActivity(sendIntent);
            }
        });

        mailLayout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(Intent.ACTION_SEND);
                i.setType("message/rfc822");
                i.putExtra(Intent.EXTRA_EMAIL, new String[]{"info@pooledin.net"});
//                i.putExtra(Intent.EXTRA_SUBJECT, subjectET.getText().toString());
//                i.putExtra(Intent.EXTRA_TEXT, messageET.getText().toString());
                try {
                    startActivity(Intent.createChooser(i, "Send mail..."));
                } catch (android.content.ActivityNotFoundException ex) {
                    Utilss.showErrorDialog(mContext, "There are no email clients installed");
                }
            }
        });


        facebookLayout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent();
                intent.setAction(Intent.ACTION_VIEW);
                intent.addCategory(Intent.CATEGORY_BROWSABLE);
                intent.setData(Uri.parse("https://www.facebook.com/"));
                startActivity(intent);
            }
        });

        webLayout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent();
                intent.setAction(Intent.ACTION_VIEW);
                intent.addCategory(Intent.CATEGORY_BROWSABLE);
                intent.setData(Uri.parse("https://syntecx.net/"));
                startActivity(intent);
            }
        });

        twitterLayout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent();
                intent.setAction(Intent.ACTION_VIEW);
                intent.addCategory(Intent.CATEGORY_BROWSABLE);
                intent.setData(Uri.parse("https://twitter.com/"));
                startActivity(intent);
            }
        });

        addressLayout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

            }
        });

        return v;
    }

}

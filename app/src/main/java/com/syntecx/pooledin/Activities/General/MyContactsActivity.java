package com.syntecx.pooledin.Activities.General;

import android.Manifest;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.os.Bundle;
import android.provider.ContactsContract;
import androidx.core.app.ActivityCompat;
import androidx.appcompat.app.AppCompatActivity;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import com.syntecx.pooledin.R;

import java.util.ArrayList;

public class MyContactsActivity extends AppCompatActivity {

    ListView listView;
    ArrayList<String> StoreContacts;
    ArrayAdapter<String> arrayAdapter;
    Cursor cursor;
    String name, phonenumber;
    public static final int RequestPermissionCode = 1;

    TextView counterTV;
    int co = 0;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_contacts);

        ImageView arrow = (ImageView) findViewById(R.id.arrow);
        arrow.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
                finish();
            }
        });


        TextView toolbarTitle = (TextView) findViewById(R.id.toolbarTitle);
        toolbarTitle.setText("My Contacts");

        counterTV = (TextView) findViewById(R.id.counterTV);

        listView = (ListView) findViewById(R.id.listview1);


        StoreContacts = new ArrayList<String>();

        EnableRuntimePermission();


    }

    public void GetContactsIntoArrayList() {

        cursor = getContentResolver().query(ContactsContract.CommonDataKinds.Phone.CONTENT_URI, null, null, null, null);

        while (cursor.moveToNext()) {

            co = co + 1;

            name = cursor.getString(cursor.getColumnIndex(ContactsContract.CommonDataKinds.Phone.DISPLAY_NAME));
            phonenumber = cursor.getString(cursor.getColumnIndex(ContactsContract.CommonDataKinds.Phone.NUMBER));

            StoreContacts.add(name + " " + ":" + " " + phonenumber);

        }

        String sa = String.valueOf(co);
        counterTV.setText(sa);
        cursor.close();

    }


    public void EnableRuntimePermission() {

        if (ActivityCompat.shouldShowRequestPermissionRationale(
                MyContactsActivity.this,
                Manifest.permission.READ_CONTACTS)) {


            GetContactsIntoArrayList();

            arrayAdapter = new ArrayAdapter<String>(
                    MyContactsActivity.this,
                    R.layout.contact_items_listview,
                    R.id.textView, StoreContacts
            );

            listView.setAdapter(arrayAdapter);


        } else {

            ActivityCompat.requestPermissions(MyContactsActivity.this, new String[]{
                    Manifest.permission.READ_CONTACTS}, RequestPermissionCode);

        }
    }

    @Override
    public void onRequestPermissionsResult(int RC, String per[], int[] PResult) {

        switch (RC) {

            case RequestPermissionCode:

                if (PResult.length > 0 && PResult[0] == PackageManager.PERMISSION_GRANTED) {

                    GetContactsIntoArrayList();

                    arrayAdapter = new ArrayAdapter<String>(
                            MyContactsActivity.this,
                            R.layout.contact_items_listview,
                            R.id.textView, StoreContacts
                    );

                    listView.setAdapter(arrayAdapter);

                } else {

                    Toast.makeText(MyContactsActivity.this, "Permission Canceled, Now your application cannot access CONTACTS.", Toast.LENGTH_LONG).show();

                }
                break;
        }
    }
}

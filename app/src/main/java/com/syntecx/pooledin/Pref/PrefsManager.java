package com.syntecx.pooledin.Pref;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;


public class PrefsManager {


    private static SharedPreferences mSharedPref;

    public static final String IsLogin = "IsLogin";
    public static final String ISSLIDER = "ISSLIDER";

    public static final String FirebaseToken = "FirebaseToken";

    public static final String isFingerPrintActivity = "isFingerPrintActivity";

    public static final String first_time_welcome = "first_time_welcome";

    public static final String Is_Verify_Pin_Forgot = "Is_Verify_Pin_Forgot";

    public static final String isFingerPrintSettingActivity = "isFingerPrintSettingActivity";
    public static final String USERA = "USERA";


    public static final String isHomeNotification = "isHomeNotification";


    // Login
    public static final String USERID = "USERID";
    public static final String USERNAME = "USERNAME";
    public static final String USERPONENUMBER = "USERPONENUMBER";
    public static final String USERTOKEN = "USERTOKEN";
    public static final String USERFULLNAME = "USERFULLNAME";
    public static final String USERISPROFILE = "USERISPROFILE";
    public static final String USERCNIC = "USERCNIC";

    //Org
    public static final String org_id = "org_id";
    public static final String org_name = "org_name";
    public static final String mem_id = "member_id";
    public static final String mem_org_id = "mem_org_id";
    public static final String mem_role_id = "mem_role_id";
    public static final String role_title = "role_title";
    public static final String org_image = "org_image";
    public static final String IsOrgSelect = "IsOrgSelect";
    public static final String org_reg_id = "org_reg_id";


    //Profile
    public static final String prof_name = "prof_name";
    public static final String prof_dob = "prof_dob";
    public static final String prof_gender = "prof_gender";
    public static final String prof_occupation_id = "prof_occupation_id";
    public static final String prof_occupation_name = "prof_occupation_name";
    public static final String prof_cnic = "prof_cnic";
    public static final String prof_image = "prof_image";

    public static final String cnic_front = "cnic_front";
    public static final String cnic_back = "cnic_back";
    public static final String income = "income";
    public static final String salary = "salary";
    public static final String address = "address";

    public static final String IsAccount = "IsAccount";

    public static final String ac_bank_name = "ac_bank_name";
    public static final String ac_title = "ac_title";
    public static final String ac_number = "ac_number";


    public static final String approvalRequestCounter = "approvalRequestCounter";







    private PrefsManager() {
    }

    public static void init(Context context) {
        if (mSharedPref == null)
            mSharedPref = context.getSharedPreferences(context.getPackageName(), Activity.MODE_PRIVATE);
    }

    public static String read(String key, String defValue) {
        return mSharedPref.getString(key, defValue);
    }

    public static void write(String key, String value) {
        SharedPreferences.Editor prefsEditor = mSharedPref.edit();
        prefsEditor.putString(key, value);
        prefsEditor.commit();
    }

    public static boolean read(String key, boolean defValue) {
        return mSharedPref.getBoolean(key, defValue);
    }

    public static void write(String key, boolean value) {
        SharedPreferences.Editor prefsEditor = mSharedPref.edit();
        prefsEditor.putBoolean(key, value);
        prefsEditor.commit();
    }

    public static Integer read(String key, int defValue) {
        return mSharedPref.getInt(key, defValue);
    }

    public static void write(String key, Integer value) {
        SharedPreferences.Editor prefsEditor = mSharedPref.edit();
        prefsEditor.putInt(key, value).commit();
    }

    public static void clear() {
        SharedPreferences.Editor prefsEditor = mSharedPref.edit();
        prefsEditor.clear().commit();
    }


}
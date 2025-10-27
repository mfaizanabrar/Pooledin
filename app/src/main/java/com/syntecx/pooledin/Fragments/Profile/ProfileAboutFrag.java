package com.syntecx.pooledin.Fragments.Profile;

import android.Manifest;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.DatePickerDialog;
import android.app.Fragment;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TextView;

import com.squareup.picasso.Picasso;
import com.syntecx.pooledin.Activities.General.MainActivity;
import com.syntecx.pooledin.Activities.Profile.ProfileActivity;
import com.syntecx.pooledin.Network.NetworkManager;
import com.syntecx.pooledin.Network.ResponseListner;
import com.syntecx.pooledin.Pref.PrefsManager;
import com.syntecx.pooledin.R;
import com.syntecx.pooledin.Utils.Constant;
import com.syntecx.pooledin.Utils.Utilss;
import com.theartofdev.edmodo.cropper.CropImage;
import com.theartofdev.edmodo.cropper.CropImageView;
import com.tooltip.Tooltip;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.File;
import java.io.IOException;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

import es.dmoral.toasty.Toasty;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.RequestBody;

import static android.app.Activity.RESULT_OK;


public class ProfileAboutFrag extends Fragment implements ResponseListner {

    //New Design
    EditText personalDetailNameET, personalDetailCnicET, personalDetailBirthdayET;
    EditText contactDetailNumberET, contactDetailNumberOptionalET, contactDetailEmailET, contactDetailAddressET;
    EditText orgDetailNameET, orgDetailAddressET, orgDetailPooledinIdET, orgDetailFocalPersonET, orgDetailContactNumberET;
    EditText employeeDetailSalaryET, employeeDetailSalaryDateET, employeeDetailWithdrawalLimitET, employeeDetailDesginationET, employeeDetailJoinDateET, employeeDetailEmpStatusET, employeeDetailEmpIDET,
            employeeDetailSalaryAcET, employeeDetailBankNameET, employeeDetailSupervisiorNameET, employeeDetailSupervisiorNumberET;

    Spinner profileEditSelectSpinner;

    Spinner genderSpinner;
    String selectedGender;
    Button submitBtn;
    ImageView imageProfile;
    ImageView imageSelectFB;

    private Context mContext;

    private ProgressDialog dialog;


    String cameraPermission[];
    String storagePermission[];
    Uri file_path;

    int st = 0;


    @Override
    public void onAttach(Context context) {
        super.onAttach(context);
        mContext = context;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View v = inflater.inflate(R.layout.fragment_profile_about, container, false);

        ProfileActivity.toolbarTitle.setText("About Me");

        ProfileActivity.textOther.setVisibility(View.GONE);
        ProfileActivity.editImageView.setVisibility(View.VISIBLE);


        //camera permission
        cameraPermission = new String[]{Manifest.permission.CAMERA,
                Manifest.permission.WRITE_EXTERNAL_STORAGE};

        //storage permission
        storagePermission = new String[]{Manifest.permission.WRITE_EXTERNAL_STORAGE,
                Manifest.permission.WRITE_EXTERNAL_STORAGE};

        dialog = new ProgressDialog(mContext, R.style.MyTheme2);
        dialog.setCancelable(false);
        dialog.setProgressStyle(android.R.style.Widget_ProgressBar_Small);


        personalDetailNameET = (EditText) v.findViewById(R.id.personalDetailNameET);
        personalDetailCnicET = (EditText) v.findViewById(R.id.personalDetailCnicET);
        personalDetailBirthdayET = (EditText) v.findViewById(R.id.personalDetailBirthdayET);


        contactDetailNumberET = (EditText) v.findViewById(R.id.contactDetailNumberET);
        contactDetailNumberOptionalET = (EditText) v.findViewById(R.id.contactDetailNumberOptionalET);
        contactDetailEmailET = (EditText) v.findViewById(R.id.contactDetailEmailET);
        contactDetailAddressET = (EditText) v.findViewById(R.id.contactDetailAddressET);


        orgDetailNameET = (EditText) v.findViewById(R.id.orgDetailNameET);
        orgDetailAddressET = (EditText) v.findViewById(R.id.orgDetailAddressET);
        orgDetailPooledinIdET = (EditText) v.findViewById(R.id.orgDetailPooledinIdET);
        orgDetailFocalPersonET = (EditText) v.findViewById(R.id.orgDetailFocalPersonET);
        orgDetailContactNumberET = (EditText) v.findViewById(R.id.orgDetailContactNumberET);


        employeeDetailSalaryET = (EditText) v.findViewById(R.id.employeeDetailSalaryET);
        employeeDetailSalaryDateET = (EditText) v.findViewById(R.id.employeeDetailSalaryDateET);
        employeeDetailWithdrawalLimitET = (EditText) v.findViewById(R.id.employeeDetailWithdrawalLimitET);
        employeeDetailDesginationET = (EditText) v.findViewById(R.id.employeeDetailDesginationET);
        employeeDetailJoinDateET = (EditText) v.findViewById(R.id.employeeDetailJoinDateET);
        employeeDetailEmpStatusET = (EditText) v.findViewById(R.id.employeeDetailEmpStatusET);
        employeeDetailEmpIDET = (EditText) v.findViewById(R.id.employeeDetailEmpIDET);
        employeeDetailSalaryAcET = (EditText) v.findViewById(R.id.employeeDetailSalaryAcET);
        employeeDetailBankNameET = (EditText) v.findViewById(R.id.employeeDetailBankNameET);
        employeeDetailSupervisiorNameET = (EditText) v.findViewById(R.id.employeeDetailSupervisiorNameET);
        employeeDetailSupervisiorNumberET = (EditText) v.findViewById(R.id.employeeDetailSupervisiorNumberET);


        profileEditSelectSpinner = (Spinner) v.findViewById(R.id.profileEditSelectSpinner);


        String[] arraySpinner = new String[]{
                "Select Gender", "Male", "Female", "Other"
        };
        genderSpinner = (Spinner) v.findViewById(R.id.genderSpinner);
        ArrayAdapter<String> adapter = new ArrayAdapter<String>(mContext,
                android.R.layout.simple_spinner_item, arraySpinner);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        genderSpinner.setAdapter(adapter);

        genderSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {

                selectedGender = genderSpinner.getSelectedItem().toString();

                if (selectedGender.equals("Select Gender")) {
                    ((TextView) genderSpinner.getSelectedView()).setHintTextColor(getResources().getColor(R.color.darkGrey));
                } else {
                    ((TextView) genderSpinner.getSelectedView()).setTextColor(getResources().getColor(R.color.blackColor));
                }

            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {

            }
        });


        imageProfile = (ImageView) v.findViewById(R.id.imageProfile);
        imageSelectFB = (ImageView) v.findViewById(R.id.imageSelectFB);

        imageSelectFB.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = CropImage.activity()
//                        .setAspectRatio(16,9)
                        .setGuidelines(CropImageView.Guidelines.ON) //enable image guideline
                        .getIntent(mContext);

                startActivityForResult(intent, CropImage.CROP_IMAGE_ACTIVITY_REQUEST_CODE);
            }
        });


        submitBtn = (Button) v.findViewById(R.id.submitBtn);
        submitBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if (contactDetailNumberET.getText().toString().equals("")) {
                    Tooltip tooltip = new Tooltip.Builder(contactDetailNumberET)
                            .setText("Contact Number is *mandatory!")
                            .setBackgroundColor(Color.parseColor("#E50027"))
                            .setTextColor(Color.parseColor("#FFFFFF"))
                            .setCornerRadius(8f)
                            .setDismissOnClick(true)
                            .setCancelable(true)
                            .setGravity(Gravity.BOTTOM)
                            .show();
                } else {
                    if (Utilss.IsInternetAvailable(mContext)) {

                        String isImage = String.valueOf(file_path);
                        if (isImage.equals("") || isImage.equals("null")) {
                            updateProfile();
                        } else {
                            updateProfileWithImage();
                        }

                    } else {
                        Utilss.showNoInternetDialog(mContext);
                    }
                }


            }
        });


        personalDetailCnicET.addTextChangedListener(new TextWatcher() {
            int len = 0;

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                // TODO Auto-generated method stub

                String str = personalDetailCnicET.getText().toString();

                if ((str.length() == 5 && len < str.length()) || (str.length() == 13 && len < str.length())) {
                    //checking length  for backspace.
                    personalDetailCnicET.append("-");
                }
            }

            @Override
            public void afterTextChanged(Editable s) {

            }

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count,
                                          int after) {
                // TODO Auto-generated method stub
                String str = personalDetailCnicET.getText().toString();
                len = str.length();


            }

        });

        personalDetailBirthdayET.setFocusable(false);
        personalDetailBirthdayET.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                chooseDate();
            }
        });

        if (Utilss.IsInternetAvailable(mContext)) {
            userProfile();
        } else {
            Utilss.showNoInternetDialog(mContext);
        }


        ProfileActivity.editImageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (st == 0) {
                    enabledFields();
                } else {
                    disableFields();
                }
            }
        });

        disableFields();

        return v;
    }

    private void chooseDate() {
        final Calendar calendar = Calendar.getInstance();
        final int year = calendar.get(Calendar.YEAR);
        final int month = calendar.get(Calendar.MONTH);
        final int day = calendar.get(Calendar.DAY_OF_MONTH);
        DatePickerDialog datePicker =
                new DatePickerDialog(mContext, R.style.DatePickerDialogTheme, new DatePickerDialog.OnDateSetListener() {
                    @Override
                    public void onDateSet(final DatePicker view, final int year, final int month,
                                          final int dayOfMonth) {

                        @SuppressLint("SimpleDateFormat")
                        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                        calendar.set(year, month, dayOfMonth);
                        String dateString = sdf.format(calendar.getTime());
                        personalDetailBirthdayET.setText(dateString); // set the date
                    }
                }, year, month, day); // set date picker to current date

        datePicker.show();
        datePicker.getDatePicker().setMaxDate(System.currentTimeMillis());

        datePicker.setOnCancelListener(new DialogInterface.OnCancelListener() {
            @Override
            public void onCancel(final DialogInterface dialog) {
                dialog.dismiss();
            }
        });
    }


    private void userProfile() {

        dialog.show();

        Map<String, String> item = new HashMap<>();
        // the POST parameters:
        item.put("process", "VIEW_USER_PROFILE");
        item.put("user_id", PrefsManager.read(PrefsManager.USERID, ""));
        item.put("plattype", Constant.plattype);
        item.put("user_cnic", PrefsManager.read(PrefsManager.USERCNIC, ""));
        item.put("org_reg_id", PrefsManager.read(PrefsManager.org_reg_id, ""));
        item.put("org_id",PrefsManager.read(PrefsManager.org_id,""));


        new NetworkManager(((Activity) mContext), ProfileAboutFrag.this, "1", Constant.HomeUrl, item, PrefsManager.read(PrefsManager.USERTOKEN, ""));

    }


    private void updateProfile() {

        String selGender = "";

        if (selectedGender.equals("Male")) {
            selGender = "1";
        } else if (selectedGender.equals("Female")) {
            selGender = "2";
        } else {
            selGender = "3";
        }

        dialog.show();

        Map<String, String> item = new HashMap<>();
        // the POST parameters:
        item.put("process", "UPDATE_USER_PROFILE");
        item.put("user_id", PrefsManager.read(PrefsManager.USERID, ""));
        item.put("plattype", Constant.plattype);

        item.put("user_msisdn", PrefsManager.read(PrefsManager.USERPONENUMBER, ""));

        item.put("org_id", PrefsManager.read(PrefsManager.org_id, ""));

        item.put("user_fname", personalDetailNameET.getText().toString());
        item.put("user_dob", personalDetailBirthdayET.getText().toString());
        item.put("user_gender", selGender);
        item.put("user_cnic", personalDetailCnicET.getText().toString());

        item.put("org_reg_id", PrefsManager.read(PrefsManager.org_reg_id, ""));
        item.put("user_msisdn2", contactDetailNumberOptionalET.getText().toString());

        item.put("user_address", contactDetailAddressET.getText().toString());
        item.put("user_email",contactDetailEmailET.getText().toString());



        new NetworkManager(((Activity) mContext), ProfileAboutFrag.this, "2", Constant.HomeUrl, item, PrefsManager.read(PrefsManager.USERTOKEN, ""));

    }


    @SuppressLint("ResourceAsColor")
    @Override
    public void onSuccess(JSONObject res, String process) {
        Log.e("UserProfileAboutFrag", res.toString());
        dialog.dismiss();

        try {

            //UserProfile
            if (process.equals("1")) {
                if (res.getString("rescode").equals("1")) {

                    JSONArray ar = res.getJSONArray("data");

                    for (int i = 0; i < ar.length(); i++) {

                        JSONObject js = ar.getJSONObject(i);

                        String user_id = js.getString("user_id");
                        String prof_name = js.getString("prof_name");
                        String prof_dob = js.getString("prof_dob");
                        String prof_gender = js.getString("prof_gender");
                        String prof_occupation_id = js.getString("prof_occupation_id");
                        String prof_occupation_name = js.getString("prof_occupation_name");
                        String prof_cnic = js.getString("prof_cnic");
                        String prof_image = js.getString("prof_image");
                        String cnic_front = js.getString("cnic_front");
                        String cnic_back = js.getString("cnic_back");
                        String income = js.getString("income");


                        String address = js.getString("address");
                        PrefsManager.write(PrefsManager.address, address);


                        String user_phone = js.getString("user_phone");
                        String user_phone_2 = js.getString("user_phone_2");
                        String prof_email = js.getString("prof_email");
                        String prof_address = js.getString("prof_address");


                        PrefsManager.write(PrefsManager.prof_name, prof_name);
                        PrefsManager.write(PrefsManager.prof_dob, prof_dob);
                        PrefsManager.write(PrefsManager.prof_gender, prof_gender);
                        PrefsManager.write(PrefsManager.prof_occupation_id, prof_occupation_id);
                        PrefsManager.write(PrefsManager.prof_occupation_id, prof_occupation_id);
                        PrefsManager.write(PrefsManager.prof_occupation_name, prof_occupation_name);
                        PrefsManager.write(PrefsManager.prof_cnic, prof_cnic);
                        PrefsManager.write(PrefsManager.prof_image, prof_image);

                        PrefsManager.write(PrefsManager.cnic_front, cnic_front);
                        PrefsManager.write(PrefsManager.cnic_back, cnic_back);
                        PrefsManager.write(PrefsManager.income, income);


                        if (prof_gender.equals("1")) {
                            genderSpinner.setSelection(1);
                        } else if (prof_gender.equals("2")) {
                            genderSpinner.setSelection(2);
                        } else {
                            genderSpinner.setSelection(3);
                        }


                        if (prof_image.equals("")) {
                            Picasso.with(mContext).load(R.drawable.default_man)
                                    .placeholder(R.drawable.default_man)
                                    .error(R.drawable.default_man)
                                    .into(imageProfile);
                        } else {
                            Picasso.with(mContext).load(prof_image)
                                    .placeholder(R.drawable.loading)
                                    .error(R.drawable.loading)
                                    .into(imageProfile);
                        }


                        personalDetailNameET.setText(prof_name);
                        personalDetailCnicET.setText(prof_cnic);
                        personalDetailBirthdayET.setText(prof_dob);


                        //Contact Detail
                        contactDetailNumberET.setText(user_phone);
                        if (user_phone_2.equals("") || user_phone_2.equals("null")) {
                        } else {

                            contactDetailNumberOptionalET.setText(user_phone_2);
                        }
                        if (prof_email.equals("") || prof_email.equals("null")) {
                        } else {

                            contactDetailEmailET.setText(prof_email);
                        }

                        if (prof_address.equals("") || prof_address.equals("null")) {
                        } else {
                            contactDetailAddressET.setText(prof_address);
                        }


                        String org_name = js.getString("org_name");
                        String org_address = js.getString("org_address");
                        String org_reg_id = js.getString("org_reg_id");
                        String org_focal_name = js.getString("org_focal_name");
                        String org_focal_msisdn = js.getString("org_focal_msisdn");


                        if (org_name.equals("") || org_name.equals("null")) {
                        } else {
                            orgDetailNameET.setText(org_name);
                        }

                        if (org_address.equals("") || org_address.equals("null")) {
                        } else {
                            orgDetailAddressET.setText(org_address);
                        }

                        if (org_reg_id.equals("") || org_reg_id.equals("null")) {
                        } else {
                            orgDetailPooledinIdET.setText(org_reg_id);
                        }


                        if (org_focal_name.equals("") || org_focal_name.equals("null")) {
                        } else {
                            orgDetailFocalPersonET.setText(org_focal_name);
                        }

                        if (org_focal_msisdn.equals("") || org_focal_msisdn.equals("null")) {
                        } else {
                            orgDetailContactNumberET.setText(org_focal_msisdn);
                        }


                        //Organization Detail


                        JSONArray ar1aaa = js.getJSONArray("salary");

                        for (int ia = 0; ia < ar1aaa.length(); ia++) {

                            JSONObject jsa = ar1aaa.getJSONObject(ia);

                            String sal_amount = jsa.getString("sal_amount");

                            NumberFormat formatter = new DecimalFormat("#,###");
                            double myNumber = Double.parseDouble(sal_amount);
                            String formattedNumber = formatter.format(myNumber);
                            employeeDetailSalaryET.setText("PKR " + formattedNumber);


                        }


                        String supervisor_name = js.getString("supervisor_name");
                        String supervisor_phone = js.getString("supervisor_phone");


                        String mem_designation = js.getString("mem_designation");
                        String mem_sal_date = js.getString("mem_sal_date");
                        String mem_join_date = js.getString("mem_join_date");
                        String mem_salary_th = js.getString("mem_salary_th");
                        String mem_status = js.getString("mem_status");
                        String mem_emp_id = js.getString("mem_emp_id");


                        //Employement Detail

                        if (mem_sal_date.equals("") || mem_sal_date.equals("null")) {
                        } else {
                            employeeDetailSalaryDateET.setText(mem_sal_date);
                        }

                        if (mem_salary_th.equals("") || mem_salary_th.equals("null")) {
                        } else {
                            employeeDetailWithdrawalLimitET.setText(mem_salary_th);
                        }


                        if (mem_designation.equals("") || mem_designation.equals("null")) {
                        } else {
                            employeeDetailDesginationET.setText(mem_designation);
                        }

                        if (mem_join_date.equals("") || mem_join_date.equals("null")) {
                        } else {
                            employeeDetailJoinDateET.setText(mem_join_date);
                        }


                        if (mem_status.equals("") || mem_status.equals("null")) {
                        } else {
                            employeeDetailEmpStatusET.setText(mem_status);
                        }

                        if (mem_emp_id.equals("") || mem_emp_id.equals("null")) {
                        } else {
                            employeeDetailEmpIDET.setText(mem_emp_id);
                        }


                        if (supervisor_name.equals("") || supervisor_name.equals("null")) {
                        } else {
                            employeeDetailSupervisiorNameET.setText(supervisor_name);
                        }


                        if (supervisor_phone.equals("") || supervisor_phone.equals("null")) {
                        } else {
                            employeeDetailSupervisiorNumberET.setText(supervisor_phone);
                        }


                        JSONArray ar1 = js.getJSONArray("interests");

                        for (int ia = 0; ia < ar1.length(); ia++) {

                            JSONObject jsa = ar1.getJSONObject(ia);

                            String interest_id = jsa.getString("interest_id");
                            String interest_name = jsa.getString("interest_name");

//                            interestIdTV.setVisibility(View.GONE);
//                            interestTitleTV.setVisibility(View.VISIBLE);
//
//                            interestIdTV.append(interest_id + ",");
//                            interestTitleTV.append(interest_name + ",");

                        }


                        JSONArray ar2 = js.getJSONArray("accounts");

                        for (int iaa = 0; iaa < ar2.length(); iaa++) {

                            PrefsManager.write(PrefsManager.IsAccount, "true");

                            JSONObject jsaa = ar2.getJSONObject(iaa);

                            String acc_id = jsaa.getString("acc_id");
                            String ac_bank_name = jsaa.getString("ac_bank_name");
                            String ac_bank_code = jsaa.getString("ac_bank_code");
                            String ac_title = jsaa.getString("ac_title");
                            String ac_number = jsaa.getString("ac_number");
                            String ac_status = jsaa.getString("ac_status");


                            PrefsManager.write(PrefsManager.ac_number, ac_number);
                            PrefsManager.write(PrefsManager.ac_bank_name, ac_bank_name);
                            PrefsManager.write(PrefsManager.ac_title, ac_title);


                            employeeDetailSalaryAcET.setText("A/C " + ac_number);
                            employeeDetailBankNameET.setText(ac_bank_name);


                        }


                    }


                } else {
                    dialog.dismiss();
                    String message = res.getString("message");
                    Utilss.showErrorDialog(mContext, message);
                }
            } else if (process.equals("2")) {
                if (res.getString("rescode").equals("1")) {

                    String data = res.getString("data");

                    String message = res.getString("message");
                    Utilss.showSuccessToast(message);


                    userProfile();


                    Intent mainIntent = new Intent(mContext, MainActivity.class);
                    startActivity(mainIntent);
                    ((Activity)mContext).finish();


                } else {
                    String message = res.getString("message");
                    Utilss.showErrorDialog(mContext, message);
                }
            }

        } catch (JSONException e) {
            dialog.dismiss();
            e.printStackTrace();
        }
    }


    @Override
    public void onFailure(String errorMessage, String process) {
        dialog.dismiss();
        String msg = errorMessage.toString();
        Utilss.showErrorDialog(mContext, msg);

    }


    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        //get cropped image
        if (requestCode == CropImage.CROP_IMAGE_ACTIVITY_REQUEST_CODE) {
            CropImage.ActivityResult result = CropImage.getActivityResult(data);
            if (resultCode == RESULT_OK) {

                if (data != null) {
                    Uri resultUri = result.getUri();  //get image uri
                    //file_path = resultUri;    // set ImageUrl

                    imageProfile.setImageURI(resultUri);

                    file_path = resultUri;


                }
            } else if (requestCode == CropImage.CROP_IMAGE_ACTIVITY_RESULT_ERROR_CODE) {
                Exception error = result.getError();
                Toasty.error(mContext, "" + error, Toasty.LENGTH_SHORT).show();
            }
        }
    }

    private void updateProfileWithImage() {

        String selGender = "";

        if (selectedGender.equals("Male")) {
            selGender = "1";
        } else if (selectedGender.equals("Female")) {
            selGender = "2";
        } else {
            selGender = "3";
        }

        dialog.show();

        String finalSelGender = selGender;
        Thread t = new Thread(new Runnable() {
            @Override
            public void run() {

                File f = new File(file_path.getPath());
                String content_type = "multipart/mixed";

                String file_path = f.getAbsolutePath();
                OkHttpClient client = new OkHttpClient();
                OkHttpClient.Builder builder = new OkHttpClient.Builder();

                //protocols
                List<Protocol> protocols = new ArrayList<Protocol>();
                protocols.add(Protocol.HTTP_1_1);
                protocols.add(Protocol.HTTP_2);
                builder.protocols(protocols);


                builder.connectTimeout(100, TimeUnit.SECONDS);
                builder.readTimeout(100, TimeUnit.SECONDS);
                builder.writeTimeout(100, TimeUnit.SECONDS);
                client = builder.build();
                RequestBody file_body = RequestBody.create(MediaType.parse(content_type), f);

                RequestBody request_body = new MultipartBody.Builder()
                        .setType(MultipartBody.FORM)
                        .addFormDataPart("type", content_type)
                        .addFormDataPart("profile_image", file_path.substring(file_path.lastIndexOf("/") + 1), file_body)
                        .addFormDataPart("process", "UPDATE_USER_PROFILE")
                        .addFormDataPart("user_id", PrefsManager.read(PrefsManager.USERID, ""))
                        .addFormDataPart("plattype", Constant.plattype)
                        .addFormDataPart("user_msisdn", PrefsManager.read(PrefsManager.USERPONENUMBER, ""))
                        .addFormDataPart("user_gender", finalSelGender)
                        .addFormDataPart("org_id", PrefsManager.read(PrefsManager.org_id, ""))
                        .addFormDataPart("user_fname", personalDetailNameET.getText().toString())
                        .addFormDataPart("user_dob", personalDetailBirthdayET.getText().toString())
                        .addFormDataPart("user_cnic", personalDetailCnicET.getText().toString())

                        .addFormDataPart("org_reg_id", PrefsManager.read(PrefsManager.org_reg_id, ""))
                        .addFormDataPart("user_msisdn2", contactDetailNumberOptionalET.getText().toString())
                        .addFormDataPart("user_address",contactDetailAddressET.getText().toString())
                        .addFormDataPart("user_email",contactDetailEmailET.getText().toString())
                        .build();


                okhttp3.Request request = new okhttp3.Request.Builder()
                        .url(Constant.HomeUrl)
                        .post(request_body)
                        .header("User-Agent", "OkHttp Headers.java")
                        .addHeader("x-access-token", PrefsManager.read(PrefsManager.USERTOKEN, ""))

                        .build();

                try {
                    okhttp3.Response response = client.newCall(request).execute();
                    if (!response.isSuccessful()) {
                        throw new IOException("Error : " + response);

                    } else {
                        dialog.dismiss();
                        Log.e("response", response.message());

                        JSONObject jsonObject = null;
                        try {
                            jsonObject = new JSONObject(response.body().string());
                            String rescode = jsonObject.getString("rescode");

                            if (rescode.equals("1")) {

                                String msg = jsonObject.getString("message");
                                Log.e("Message", msg);


                                userProfile();

                                Intent mainIntent = new Intent(mContext, MainActivity.class);
                                startActivity(mainIntent);
                                ((Activity)mContext).finish();


                            } else {


                                String msg = jsonObject.getString("message");
                                Log.e("Message else", msg);

                                new Handler(Looper.getMainLooper()).post(new Runnable() {
                                    @Override
                                    public void run() {
                                        Log.e("Message else", msg);
                                        Utilss.showErrorDialog(mContext, msg);
                                    }
                                });
                            }


                        } catch (JSONException e) {
                            e.printStackTrace();
                        }


                    }
                } catch (IOException e) {
                    Log.e("Https", e.getMessage());
                    e.printStackTrace();
                    dialog.dismiss();
                }
            }
        });
        t.start();

    }

    public void disableFields() {

        st = 0;

        submitBtn.setVisibility(View.GONE);
        imageSelectFB.setVisibility(View.GONE);

        personalDetailNameET.setEnabled(false);
        personalDetailNameET.setBackgroundResource(R.drawable.edittext_grey_shape);

        personalDetailBirthdayET.setEnabled(false);
        personalDetailBirthdayET.setBackgroundResource(R.drawable.edittext_grey_shape);

        genderSpinner.setEnabled(false);
        genderSpinner.setBackgroundResource(R.drawable.edittext_grey_shape);


        contactDetailNumberET.setEnabled(false);
        contactDetailNumberET.setBackgroundResource(R.drawable.edittext_grey_shape);


        contactDetailNumberOptionalET.setEnabled(false);
        contactDetailNumberOptionalET.setBackgroundResource(R.drawable.edittext_grey_shape);


        contactDetailEmailET.setEnabled(false);
        contactDetailEmailET.setBackgroundResource(R.drawable.edittext_grey_shape);


        contactDetailAddressET.setEnabled(false);
        contactDetailAddressET.setBackgroundResource(R.drawable.edittext_grey_shape);


    }


    public void enabledFields() {
        st = 1;

        submitBtn.setVisibility(View.VISIBLE);
        imageSelectFB.setVisibility(View.VISIBLE);

        personalDetailNameET.setEnabled(true);
        personalDetailNameET.setBackgroundResource(R.drawable.edittext_green_shape);


        personalDetailBirthdayET.setEnabled(true);
        personalDetailBirthdayET.setBackgroundResource(R.drawable.edittext_green_shape);

        genderSpinner.setEnabled(true);
        genderSpinner.setBackgroundResource(R.drawable.edittext_green_shape);


        contactDetailNumberET.setEnabled(true);
        contactDetailNumberET.setBackgroundResource(R.drawable.edittext_green_shape);


        contactDetailNumberOptionalET.setEnabled(true);
        contactDetailNumberOptionalET.setBackgroundResource(R.drawable.edittext_green_shape);


        contactDetailEmailET.setEnabled(true);
        contactDetailEmailET.setBackgroundResource(R.drawable.edittext_green_shape);


        contactDetailAddressET.setEnabled(true);
        contactDetailAddressET.setBackgroundResource(R.drawable.edittext_green_shape);


    }


}

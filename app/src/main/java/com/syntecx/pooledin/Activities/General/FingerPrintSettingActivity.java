package com.syntecx.pooledin.Activities.General;

import android.Manifest;
import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.KeyguardManager;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.hardware.fingerprint.FingerprintManager;
import android.os.Build;
import android.os.Bundle;
import android.security.keystore.KeyGenParameterSpec;
import android.security.keystore.KeyPermanentlyInvalidatedException;
import android.security.keystore.KeyProperties;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.syntecx.pooledin.Pref.PrefsManager;
import com.syntecx.pooledin.R;
import com.syntecx.pooledin.Utils.FingerprintHandler;
import com.syntecx.pooledin.Utils.Utilss;

import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;

import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;

import pl.droidsonroids.gif.GifImageView;

public class FingerPrintSettingActivity extends AppCompatActivity {

    //FingerPrint
    LinearLayout fingerPrintLayout, emptyLayout;
    ImageView fingerprintImage;
    TextView paraLabel;
    String fingerEmail, fingerPassword;
    CheckBox disabledCheckBox;

    private FingerprintManager fingerprintManager;
    private KeyguardManager keyguardManager;

    private KeyStore keyStore;
    private Cipher cipher;
    private String KEY_NAME = "AndroidKey";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_finger_print_setting);

        ImageView arrow = (ImageView) findViewById(R.id.arrow);
        arrow.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
                finish();
            }
        });


        TextView toolbarTitle = (TextView) findViewById(R.id.toolbarTitle);
        toolbarTitle.setText("Finger Print Setting");


        fingerPrintLayout = (LinearLayout) findViewById(R.id.fingerPrintLayout);
        fingerprintImage = (ImageView) findViewById(R.id.fingerprintImage);
        paraLabel = (TextView) findViewById(R.id.paraLabel);
        disabledCheckBox = (CheckBox) findViewById(R.id.disabledCheckBox);
        emptyLayout = (LinearLayout) findViewById(R.id.emptyLayout);


        @SuppressLint("WrongConstant") SharedPreferences sh
                = getSharedPreferences("MySharedPref",
                MODE_APPEND);

        fingerEmail = sh.getString("email", "");
        fingerPassword = sh.getString("password", "");

        String isFingerPrintEnable = sh.getString("isFingerPrintEnable", "");
        if (isFingerPrintEnable.equals("true")) {
            fingerPrintLayout.setVisibility(View.GONE);
            emptyLayout.setVisibility(View.VISIBLE);
        } else {
            fingerPrintLayout.setVisibility(View.VISIBLE);
            emptyLayout.setVisibility(View.GONE);


            // Check 1: Android version should be greater or equal to Marshmallow
            // Check 2: Device has Fingerprint Scanner
            // Check 3: Have permission to use fingerprint scanner in the app
            // Check 4: Lock screen is secured with atleast 1 type of lock
            // Check 5: Atleast 1 Fingerprint is registered

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {

                fingerprintManager = (FingerprintManager) getSystemService(FINGERPRINT_SERVICE);
                keyguardManager = (KeyguardManager) getSystemService(KEYGUARD_SERVICE);

                if (!fingerprintManager.isHardwareDetected()) {

                    paraLabel.setText("Fingerprint Scanner not detected in Device");


                    Utilss.showErrorDialog(FingerPrintSettingActivity.this, "Fingerprint Scanner not detected in Device");


                } else if (ContextCompat.checkSelfPermission(FingerPrintSettingActivity.this, Manifest.permission.USE_FINGERPRINT) != PackageManager.PERMISSION_GRANTED) {

                    paraLabel.setText("Permission not granted to use Fingerprint Scanner");

                    paraLabel.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View view) {
                            startActivity(new Intent(android.provider.Settings.ACTION_SECURITY_SETTINGS));
                        }
                    });

                } else if (!keyguardManager.isKeyguardSecure()) {


                    BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(FingerPrintSettingActivity.this, R.style.BottomSheetDialogTheme);

                    View bottomSheetView = LayoutInflater.from(FingerPrintSettingActivity.this).inflate(R.layout.layout_fingerprint_setting_bottom_sheet, null, false);

                    GifImageView fingerPrintSettingIV = (GifImageView) bottomSheetView.findViewById(R.id.fingerPrintSettingIV);
                    GifImageView fingerPrintWaitingIV = (GifImageView) bottomSheetView.findViewById(R.id.fingerPrintWaitingIV);
                    GifImageView fingerPrintSubmitIV = (GifImageView) bottomSheetView.findViewById(R.id.fingerPrintSubmitIV);


                    fingerPrintSettingIV.setVisibility(View.VISIBLE);
                    fingerPrintWaitingIV.setVisibility(View.GONE);
                    fingerPrintSubmitIV.setVisibility(View.GONE);

                    TextView messageTV = (TextView) bottomSheetView.findViewById(R.id.messageTV);
                    messageTV.setVisibility(View.VISIBLE);
                    messageTV.setText("Add Lock to your Phone in Settings to access app though fingerprint");

                    Button settingBtn = (Button) bottomSheetView.findViewById(R.id.settingBtn);
                    settingBtn.setVisibility(View.VISIBLE);
                    settingBtn.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View view) {
                            startActivity(new Intent(android.provider.Settings.ACTION_SECURITY_SETTINGS));

                            bottomSheetDialog.dismiss();
                        }
                    });


                    bottomSheetView.findViewById(R.id.okBtn).setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View view) {

                            bottomSheetDialog.dismiss();

                        }
                    });


                    bottomSheetDialog.setContentView(bottomSheetView);
                    bottomSheetDialog.setCancelable(false);
                    bottomSheetDialog.show();


//


                } else if (!fingerprintManager.hasEnrolledFingerprints()) {

                    paraLabel.setText("You should add at least 1 Fingerprint to use this Feature");

                    Utilss.showErrorDialog(FingerPrintSettingActivity.this, "You should add at least 1 Fingerprint to use this Feature");


                } else {


                    paraLabel.setText("Place your Finger on Scanner to Access the App.");

                    showWaitingDialog();


                }

            }


        }

        disabledCheckBox.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {


                SharedPreferences sharedPreferences
                        = getSharedPreferences("MySharedPref",
                        MODE_PRIVATE);

                SharedPreferences.Editor myEdit
                        = sharedPreferences.edit();


                myEdit.putString(
                        "isFingerPrintEnable", "false");


                myEdit.commit();

                Utilss.showSuccessToast("FingerPrint Disable SuccessFully");

                fingerPrintLayout.setVisibility(View.VISIBLE);
                emptyLayout.setVisibility(View.GONE);


            }
        });


        fingerprintImage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // Check 1: Android version should be greater or equal to Marshmallow
                // Check 2: Device has Fingerprint Scanner
                // Check 3: Have permission to use fingerprint scanner in the app
                // Check 4: Lock screen is secured with atleast 1 type of lock
                // Check 5: Atleast 1 Fingerprint is registered

                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {

                    fingerprintManager = (FingerprintManager) getSystemService(FINGERPRINT_SERVICE);
                    keyguardManager = (KeyguardManager) getSystemService(KEYGUARD_SERVICE);

                    if (!fingerprintManager.isHardwareDetected()) {

                        paraLabel.setText("Fingerprint Scanner not detected in Device");


                        Utilss.showErrorDialog(FingerPrintSettingActivity.this, "Fingerprint Scanner not detected in Device");


                    } else if (ContextCompat.checkSelfPermission(FingerPrintSettingActivity.this, Manifest.permission.USE_FINGERPRINT) != PackageManager.PERMISSION_GRANTED) {

                        paraLabel.setText("Permission not granted to use Fingerprint Scanner");

                        paraLabel.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View view) {
                                startActivity(new Intent(android.provider.Settings.ACTION_SECURITY_SETTINGS));
                            }
                        });

                    } else if (!keyguardManager.isKeyguardSecure()) {


                        BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(FingerPrintSettingActivity.this, R.style.BottomSheetDialogTheme);

                        View bottomSheetView = LayoutInflater.from(FingerPrintSettingActivity.this).inflate(R.layout.layout_fingerprint_setting_bottom_sheet, null, false);

                        GifImageView fingerPrintSettingIV = (GifImageView) bottomSheetView.findViewById(R.id.fingerPrintSettingIV);
                        GifImageView fingerPrintWaitingIV = (GifImageView) bottomSheetView.findViewById(R.id.fingerPrintWaitingIV);
                        GifImageView fingerPrintSubmitIV = (GifImageView) bottomSheetView.findViewById(R.id.fingerPrintSubmitIV);


                        fingerPrintSettingIV.setVisibility(View.VISIBLE);
                        fingerPrintWaitingIV.setVisibility(View.GONE);
                        fingerPrintSubmitIV.setVisibility(View.GONE);

                        TextView messageTV = (TextView) bottomSheetView.findViewById(R.id.messageTV);
                        messageTV.setVisibility(View.VISIBLE);
                        messageTV.setText("Add Lock to your Phone in Settings to access app though fingerprint");

                        Button settingBtn = (Button) bottomSheetView.findViewById(R.id.settingBtn);
                        settingBtn.setVisibility(View.VISIBLE);
                        settingBtn.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View view) {
                                startActivity(new Intent(android.provider.Settings.ACTION_SECURITY_SETTINGS));

                                bottomSheetDialog.dismiss();
                            }
                        });


                        bottomSheetView.findViewById(R.id.okBtn).setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View view) {

                                bottomSheetDialog.dismiss();

                            }
                        });


                        bottomSheetDialog.setContentView(bottomSheetView);
                        bottomSheetDialog.setCancelable(false);
                        bottomSheetDialog.show();


                    } else if (!fingerprintManager.hasEnrolledFingerprints()) {

                        paraLabel.setText("You should add at least 1 Fingerprint to use this Feature");

                        Utilss.showErrorDialog(FingerPrintSettingActivity.this, "You should add at least 1 Fingerprint to use this Feature");


                    } else {


                        paraLabel.setText("Place your Finger on Scanner to Access the App.");

                        showWaitingDialog();


                    }

                }
            }
        });


    }


    @TargetApi(Build.VERSION_CODES.M)
    private void generateKey() {

        try {

            keyStore = KeyStore.getInstance("AndroidKeyStore");
            KeyGenerator keyGenerator = KeyGenerator.getInstance(KeyProperties.KEY_ALGORITHM_AES, "AndroidKeyStore");

            keyStore.load(null);
            keyGenerator.init(new
                    KeyGenParameterSpec.Builder(KEY_NAME,
                    KeyProperties.PURPOSE_ENCRYPT |
                            KeyProperties.PURPOSE_DECRYPT)
                    .setBlockModes(KeyProperties.BLOCK_MODE_CBC)
                    .setUserAuthenticationRequired(true)
                    .setEncryptionPaddings(
                            KeyProperties.ENCRYPTION_PADDING_PKCS7)
                    .build());
            keyGenerator.generateKey();


        } catch (KeyStoreException | IOException | CertificateException
                | NoSuchAlgorithmException | InvalidAlgorithmParameterException
                | NoSuchProviderException e) {

            e.printStackTrace();

        }

    }

    @TargetApi(Build.VERSION_CODES.M)
    public boolean cipherInit() {
        try {
            cipher = Cipher.getInstance(KeyProperties.KEY_ALGORITHM_AES + "/" + KeyProperties.BLOCK_MODE_CBC + "/" + KeyProperties.ENCRYPTION_PADDING_PKCS7);
        } catch (NoSuchAlgorithmException | NoSuchPaddingException e) {
            throw new RuntimeException("Failed to get Cipher", e);
        }


        try {

            keyStore.load(null);

            SecretKey key = (SecretKey) keyStore.getKey(KEY_NAME,
                    null);

            cipher.init(Cipher.ENCRYPT_MODE, key);

            return true;

        } catch (KeyPermanentlyInvalidatedException e) {
            return false;
        } catch (KeyStoreException | CertificateException | UnrecoverableKeyException | IOException | NoSuchAlgorithmException | InvalidKeyException e) {
            throw new RuntimeException("Failed to init Cipher", e);
        }

    }


    public void showWaitingDialog() {

        BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(FingerPrintSettingActivity.this, R.style.BottomSheetDialogTheme);

        View bottomSheetView = LayoutInflater.from(FingerPrintSettingActivity.this).inflate(R.layout.layout_fingerprint_setting_bottom_sheet, null, false);

        GifImageView fingerPrintSettingIV = (GifImageView) bottomSheetView.findViewById(R.id.fingerPrintSettingIV);
        GifImageView fingerPrintWaitingIV = (GifImageView) bottomSheetView.findViewById(R.id.fingerPrintWaitingIV);
        GifImageView fingerPrintSubmitIV = (GifImageView) bottomSheetView.findViewById(R.id.fingerPrintSubmitIV);


        fingerPrintSettingIV.setVisibility(View.GONE);
        fingerPrintWaitingIV.setVisibility(View.VISIBLE);
        fingerPrintSubmitIV.setVisibility(View.GONE);

        TextView messageTV = (TextView) bottomSheetView.findViewById(R.id.messageTV);
        messageTV.setVisibility(View.VISIBLE);

        messageTV.setText("Place your Finger on Scanner to Access  app though your fingerprint");


        Button settingBtn = (Button) bottomSheetView.findViewById(R.id.settingBtn);
        settingBtn.setVisibility(View.GONE);
        settingBtn.setText("OK");
        settingBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                bottomSheetDialog.dismiss();


            }
        });


        bottomSheetView.findViewById(R.id.okBtn).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                bottomSheetDialog.dismiss();

            }
        });


        generateKey();

        if (cipherInit()) {

            bottomSheetDialog.dismiss();

            PrefsManager.write(PrefsManager.isFingerPrintSettingActivity, "FingerPrintSettingActivity");

            FingerprintManager.CryptoObject cryptoObject = null;
            if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.M) {
                cryptoObject = new FingerprintManager.CryptoObject(cipher);
            }
            FingerprintHandler fingerprintHandler = new FingerprintHandler(FingerPrintSettingActivity.this);
            fingerprintHandler.startAuth(fingerprintManager, cryptoObject);


        }


        bottomSheetDialog.setContentView(bottomSheetView);
        bottomSheetDialog.setCancelable(false);
        bottomSheetDialog.show();

    }


}

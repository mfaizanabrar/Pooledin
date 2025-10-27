package com.syntecx.pooledin.Activities.General;

import android.app.Application;

import com.syntecx.pooledin.Pref.PrefsManager;

/**
 * Created by Faizan.
 */

public class MyApplication extends Application {

    private static MyApplication instance;

    @Override
    public void onCreate() {
        super.onCreate();

        PrefsManager.init(getApplicationContext());

        instance = this;

        // TypefaceUtil.overrideFont(getApplicationContext(), "serif", "fonts/sanspro_light.ttf");


//        FirebaseRemoteConfig remoteConfig = FirebaseRemoteConfig.getInstance();
//
//        Map<String, Object> defaultValue = new HashMap<>();
//        defaultValue.put(UpdateHelper.KEY_UPDATE_ENABLE, false);
//        defaultValue.put(UpdateHelper.KEY_UPDATE_VERSION, 1.0);
//        defaultValue.put(UpdateHelper.KEY_UPDATE_URL, "https://play.google.com/store/apps/details?id=com.syntecx.pooledin&hl=en");
//
//
//        remoteConfig.setDefaults(defaultValue);
//        remoteConfig.fetch(5)
//                .addOnCompleteListener(new OnCompleteListener<Void>() {
//                    @Override
//                    public void onComplete(@NonNull Task<Void> task) {
//                        if (task.isSuccessful()) {
//                            remoteConfig.activateFetched();
//                        }
//                    }
//                });


    }

    public static MyApplication getInstance() {
        return instance;
    }
}
package com.karunada.vanya;

import android.app.Application;
import com.google.firebase.FirebaseApp;
import com.google.firebase.database.FirebaseDatabase;
import timber.log.Timber;

public class KarunadaApp extends Application {

    @Override
    public void onCreate() {
        super.onCreate();

        // Initialize Firebase
        FirebaseApp.initializeApp(this);

        // Enable offline persistence for Realtime Database
        // This makes alerts available even without internet
        FirebaseDatabase.getInstance().setPersistenceEnabled(true);

        // Enable Timber logging in debug
        if (BuildConfig.DEBUG) {
            Timber.plant(new Timber.DebugTree());
        }

        Timber.d("KarunadaVanya App Started");
    }
}

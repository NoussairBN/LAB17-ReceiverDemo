package com.example.receiverdemo;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.widget.Toast;

/**
 * Receiver statique pour le démarrage du système.
 * Concept : Déclaré dans le Manifest, il réagit même si l'app est fermée.
 * Note : Inclut une action de test pour contourner les restrictions ADB sur BOOT_COMPLETED.
 */
public class BootReceiver extends BroadcastReceiver {
    private static final String TAG = "BootReceiver";
    public static final String ACTION_TEST_BOOT = "com.example.receiverdemo.TEST_BOOT";

    @Override
    public void onReceive(Context context, Intent intent) {
        String action = intent.getAction();
        
        if (Intent.ACTION_BOOT_COMPLETED.equals(action) || ACTION_TEST_BOOT.equals(action)) {
            Log.d(TAG, "Signal de démarrage (ou test) reçu");
            Toast.makeText(context, "SYSTEM DASHBOARD: Séquence de démarrage validée !", Toast.LENGTH_LONG).show();
        }
    }
}
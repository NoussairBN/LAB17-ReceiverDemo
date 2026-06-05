package com.example.receiverdemo;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.widget.Toast;

/**
 * Receiver pour les signaux personnalisés au sein de l'application.
 * Démontre comment l'application peut communiquer avec elle-même ou d'autres via des Intents.
 */
public class CustomEventReceiver extends BroadcastReceiver {
    public static final String ACTION_CUSTOM_SIGNAL = "com.example.receiverdemo.CUSTOM_SIGNAL";

    @Override
    public void onReceive(Context context, Intent intent) {
        if (ACTION_CUSTOM_SIGNAL.equals(intent.getAction())) {
            String payload = intent.getStringExtra("payload");
            Toast.makeText(context, "SIGNAL REÇU : " + payload, Toast.LENGTH_LONG).show();
        }
    }
}
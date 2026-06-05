package com.example.receiverdemo;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.widget.Toast;

/**
 * Receiver dynamique pour surveiller les changements d'état du mode avion.
 * Concept : Enregistrement via le code (Context-registered) pour une gestion fine du cycle de vie.
 */
public class AirplaneModeReceiver extends BroadcastReceiver {

    @Override
    public void onReceive(Context context, Intent intent) {
        if (Intent.ACTION_AIRPLANE_MODE_CHANGED.equals(intent.getAction())) {
            boolean isAirplaneOn = intent.getBooleanExtra("state", false);
            
            String status = isAirplaneOn ? "🔌 MODE AVION : ACTIVÉ" : "🌐 CONNEXION : RÉTABLIE";
            
            // Toast personnalisé ou feedback visuel
            Toast.makeText(context, status, Toast.LENGTH_SHORT).show();
        }
    }
}
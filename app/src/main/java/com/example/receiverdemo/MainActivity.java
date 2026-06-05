package com.example.receiverdemo;


import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;

/**
 * Dashboard principal de l'application ReceiverDemo.
 * Gère l'enregistrement dynamique des receivers et l'émission de signaux personnalisés.
 */
public class MainActivity extends AppCompatActivity {

    private AirplaneModeReceiver airplaneReceiver;
    private boolean isAirplaneReceiverRegistered = false;
    
    private MaterialButton btnToggleAirplane;
    private MaterialButton btnSendCustom;
    private TextView tvStatus;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialisation des composants UI
        initViews();
        
        // Initialisation du receiver dynamique
        airplaneReceiver = new AirplaneModeReceiver();

        // Listeners
        btnToggleAirplane.setOnClickListener(v -> toggleAirplaneMonitoring());
        btnSendCustom.setOnClickListener(v -> dispatchCustomSignal());
    }

    private void initViews() {
        tvStatus = findViewById(R.id.tvStatus);
        btnToggleAirplane = findViewById(R.id.btnToggleAirplane);
        btnSendCustom = findViewById(R.id.btnSendCustom);
    }

    /**
     * Gère l'enregistrement et le désenregistrement dynamique du receiver de mode avion.
     */
    private void toggleAirplaneMonitoring() {
        if (!isAirplaneReceiverRegistered) {
            IntentFilter filter = new IntentFilter(Intent.ACTION_AIRPLANE_MODE_CHANGED);
            
            // Note: Depuis Android 14, il est recommandé de spécifier RECEIVER_EXPORTED
            // pour les receivers dynamiques qui écoutent des actions système comme le mode avion.
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                registerReceiver(airplaneReceiver, filter, RECEIVER_EXPORTED);
            } else {
                registerReceiver(airplaneReceiver, filter);
            }
            
            isAirplaneReceiverRegistered = true;
            updateUI(true);
        } else {
            unregisterReceiver(airplaneReceiver);
            isAirplaneReceiverRegistered = false;
            updateUI(false);
        }
    }

    private void updateUI(boolean isActive) {
        if (isActive) {
            tvStatus.setText(getString(R.string.status_active));
            tvStatus.setTextColor(getResources().getColor(R.color.electric_blue));
            btnToggleAirplane.setText(getString(R.string.btn_deactivate));
        } else {
            tvStatus.setText(getString(R.string.status_inactive));
            tvStatus.setTextColor(getResources().getColor(R.color.text_primary));
            btnToggleAirplane.setText(getString(R.string.btn_activate));
        }
    }

    /**
     * Envoie un broadcast personnalisé à l'échelle de l'application.
     */
    private void dispatchCustomSignal() {
        Intent intent = new Intent(CustomEventReceiver.ACTION_CUSTOM_SIGNAL);
        intent.putExtra("payload", "Data-Packet-" + System.currentTimeMillis());
        
        // Pour plus de sécurité intra-app, on peut limiter le broadcast au package
        intent.setPackage(getPackageName());
        
        sendBroadcast(intent);
        Toast.makeText(this, getString(R.string.toast_signal_sent), Toast.LENGTH_SHORT).show();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        // Toujours nettoyer les receivers dynamiques pour éviter les fuites de mémoire
        if (isAirplaneReceiverRegistered) {
            unregisterReceiver(airplaneReceiver);
            isAirplaneReceiverRegistered = false;
        }
    }
}
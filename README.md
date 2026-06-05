# 🛡️ ReceiverDemo - System Dashboard

## Présentation du Projet
**ReceiverDemo** est une application Android éducative conçue pour démontrer la puissance et la flexibilité des `BroadcastReceiver`. L'application adopte une interface de type **"System Dashboard"** avec un design sombre (Dark Mode) et des accents **Bleu Électrique**, offrant une expérience utilisateur moderne et professionnelle.

Ce projet explore les mécanismes de communication inter-processus et système d'Android, en mettant l'accent sur les bonnes pratiques de sécurité et de gestion des ressources.

---

## Concepts Techniques Abordés

### 1. BroadcastReceiver Dynamique
- **Cible :** `ACTION_AIRPLANE_MODE_CHANGED`.
- **Implémentation :** Enregistré via le code (`registerReceiver`) dans `MainActivity`.
- **Avantage :** Gestion fine du cycle de vie. Le receiver n'écoute que lorsque l'application est active, économisant ainsi la batterie.
- **Sécurité :** Utilisation des flags de visibilité (`RECEIVER_EXPORTED`) conformément aux exigences d'Android 14+.

### 2. BroadcastReceiver Statique
- **Cible :** `ACTION_BOOT_COMPLETED`.
- **Implémentation :** Déclaré directement dans le `AndroidManifest.xml`.
- **Avantage :** Permet à l'application de réagir au démarrage du téléphone, même si elle n'est pas lancée par l'utilisateur.

### 3. Signaux Personnalisés (Custom Broadcasts)
- **Action :** `com.example.receiverdemo.CUSTOM_SIGNAL`.
- **Démonstration :** Envoi d'un Intent personnalisé avec des données ("payload") et réception via un composant interne.
- **Sécurité :** Utilisation de `setPackage()` pour restreindre la diffusion du signal au sein de l'application uniquement.

### 4. UI/UX Dashboard
- **Thème :** System Dashboard (Fond #121212, Accents #00E5FF).
- **Composants :** Material CardView, Material Buttons, et gestion dynamique des états de texte.

---

## Installation & Tests

1.  **Cloner le projet** et l'ouvrir dans Android Studio.
2.  **Lancer l'émulateur** ou un appareil physique (API 24+).
3.  **Tester le Mode Avion :** Activez la surveillance, puis basculez le mode avion dans les réglages rapides d'Android.
4.  **Tester le Signal Custom :** Cliquez sur "SEND INTERNAL SIGNAL" pour voir la réaction instantanée.
5.  **Tester le Boot :** Utilisez `adb shell am broadcast -a com.example.receiverdemo.TEST_BOOT` pour simuler le démarrage.

---

## Démonstration Vidéo

> [Lien vers la vidéo ici]

---

### Preuve de Test (ADB)
![Test de Broadcast ADB](adb_test_result.png)
*Validation du BootReceiver via ADB : Le signal personnalisé `TEST_BOOT` est envoyé avec succès (`result=0`), déclenchant immédiatement la réaction de l'application sans nécessiter de redémarrage complet.*

---

> *Ce lab a été développé dans le cadre du module Programmation Mobile : Android avec Java.*

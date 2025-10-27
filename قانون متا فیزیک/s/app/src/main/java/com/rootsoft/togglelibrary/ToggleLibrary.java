package com.rootsoft.togglelibrary;

import android.app.Application;
import android.bluetooth.BluetoothAdapter;
import android.content.Intent;
import android.location.LocationManager;
import android.media.AudioManager;
import android.net.ConnectivityManager;
import android.net.Uri;
import android.net.wifi.WifiManager;
import android.os.PowerManager;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import anywheresoftware.b4a.BA;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

@BA.Version(1.0f)
@BA.Author("XverhelstX")
@BA.ShortName("Toggle")
/* loaded from: classes.dex */
public class ToggleLibrary {
    public int RINGER_MODE_NORMAL;
    public int RINGER_MODE_SILENT;
    public int RINGER_MODE_VIBRATE;
    private BA ba;
    private boolean isEnabled;

    public void Initialize(BA ba) {
        this.ba = ba;
        this.RINGER_MODE_NORMAL = 2;
        this.RINGER_MODE_SILENT = 0;
        this.RINGER_MODE_VIBRATE = 1;
    }

    public void ToggleGPS() {
        Intent poke = new Intent();
        poke.setClassName("com.android.settings", "com.android.settings.widget.SettingsAppWidgetProvider");
        poke.addCategory("android.intent.category.ALTERNATIVE");
        poke.setData(Uri.parse("3"));
        this.ba.context.sendBroadcast(poke);
    }

    public void TurnGPSOn() {
        String provider = Settings.Secure.getString(this.ba.context.getContentResolver(), "location_providers_allowed");
        if (!provider.contains("gps")) {
            Intent poke = new Intent();
            poke.setClassName("com.android.settings", "com.android.settings.widget.SettingsAppWidgetProvider");
            poke.addCategory("android.intent.category.ALTERNATIVE");
            poke.setData(Uri.parse("3"));
            this.ba.context.sendBroadcast(poke);
        }
    }

    public void TurnGPSOff() {
        String provider = Settings.Secure.getString(this.ba.context.getContentResolver(), "location_providers_allowed");
        if (provider.contains("gps")) {
            Intent poke = new Intent();
            poke.setClassName("com.android.settings", "com.android.settings.widget.SettingsAppWidgetProvider");
            poke.addCategory("android.intent.category.ALTERNATIVE");
            poke.setData(Uri.parse("3"));
            this.ba.context.sendBroadcast(poke);
        }
    }

    public boolean getGPS() {
        Application application = BA.applicationContext;
        Application application2 = BA.applicationContext;
        LocationManager manager = (LocationManager) application.getSystemService("location");
        return manager.isProviderEnabled("gps");
    }

    public boolean getWiFi() {
        Application application = BA.applicationContext;
        Application application2 = BA.applicationContext;
        WifiManager wifiManager = (WifiManager) application.getSystemService("wifi");
        return wifiManager.isWifiEnabled();
    }

    public void ToggleWiFi() {
        Application application = BA.applicationContext;
        Application application2 = BA.applicationContext;
        WifiManager wifiManager = (WifiManager) application.getSystemService("wifi");
        if (wifiManager.isWifiEnabled()) {
            if (wifiManager.setWifiEnabled(false)) {
            }
        } else {
            if (wifiManager.setWifiEnabled(true)) {
            }
        }
    }

    public void TurnWiFiOn() {
        Application application = BA.applicationContext;
        Application application2 = BA.applicationContext;
        WifiManager wifiManager = (WifiManager) application.getSystemService("wifi");
        wifiManager.setWifiEnabled(true);
    }

    public void TurnWiFiOff() {
        Application application = BA.applicationContext;
        Application application2 = BA.applicationContext;
        WifiManager wifiManager = (WifiManager) application.getSystemService("wifi");
        wifiManager.setWifiEnabled(false);
    }

    public void TurnBluetoothOff() {
        BluetoothAdapter mBluetoothAdapter = BluetoothAdapter.getDefaultAdapter();
        mBluetoothAdapter.disable();
    }

    public void TurnBluetoothOn() {
        BluetoothAdapter mBluetoothAdapter = BluetoothAdapter.getDefaultAdapter();
        mBluetoothAdapter.enable();
    }

    public void ToggleBluetooth() {
        BluetoothAdapter mBluetoothAdapter = BluetoothAdapter.getDefaultAdapter();
        if (mBluetoothAdapter.isEnabled()) {
            mBluetoothAdapter.disable();
        } else {
            mBluetoothAdapter.enable();
        }
    }

    public boolean getBluetooth() {
        BluetoothAdapter mBluetoothAdapter = BluetoothAdapter.getDefaultAdapter();
        return mBluetoothAdapter.isEnabled();
    }

    public boolean getAirplaneMode() {
        return Settings.System.getInt(BA.applicationContext.getContentResolver(), "airplane_mode_on", 0) != 0;
    }

    public void TurnAirplaneModeOn() {
        Settings.System.putInt(BA.applicationContext.getContentResolver(), "airplane_mode_on", 1);
        Intent intent = new Intent("android.intent.action.AIRPLANE_MODE");
        intent.putExtra("state", 1);
        BA.applicationContext.sendBroadcast(intent);
    }

    public void TurnAirplaneModeOff() {
        Settings.System.putInt(BA.applicationContext.getContentResolver(), "airplane_mode_on", 0);
        Intent intent = new Intent("android.intent.action.AIRPLANE_MODE");
        intent.putExtra("state", 0);
        BA.applicationContext.sendBroadcast(intent);
    }

    public void ToggleAirplaneMode() {
        boolean isAirplaneModeOn = getAirplaneMode();
        if (isAirplaneModeOn) {
            Settings.System.putInt(BA.applicationContext.getContentResolver(), "airplane_mode_on", 0);
            Intent intent = new Intent("android.intent.action.AIRPLANE_MODE");
            intent.putExtra("state", 0);
            BA.applicationContext.sendBroadcast(intent);
            return;
        }
        Settings.System.putInt(BA.applicationContext.getContentResolver(), "airplane_mode_on", 1);
        Intent intent2 = new Intent("android.intent.action.AIRPLANE_MODE");
        intent2.putExtra("state", 1);
        BA.applicationContext.sendBroadcast(intent2);
    }

    public void ToggleDataConnection() {
        Application application = BA.applicationContext;
        Application application2 = BA.applicationContext;
        ConnectivityManager connService = (ConnectivityManager) application.getSystemService("connectivity");
        Boolean isDataConnectionOn = Boolean.valueOf(getDataConnection());
        if (isDataConnectionOn.booleanValue()) {
            try {
                Method setMobileDataEnabledMethod = connService.getClass().getDeclaredMethod("setMobileDataEnabled", Boolean.TYPE);
                if (setMobileDataEnabledMethod != null) {
                    setMobileDataEnabledMethod.invoke(connService, false);
                    return;
                }
                return;
            } catch (Exception e) {
                return;
            }
        }
        try {
            Method setMobileDataEnabledMethod2 = connService.getClass().getDeclaredMethod("setMobileDataEnabled", Boolean.TYPE);
            if (setMobileDataEnabledMethod2 != null) {
                setMobileDataEnabledMethod2.invoke(connService, true);
            }
        } catch (Exception e2) {
        }
    }

    public boolean getDataConnection() {
        Application application = BA.applicationContext;
        Application application2 = BA.applicationContext;
        TelephonyManager telephonyManager = (TelephonyManager) application.getSystemService("phone");
        return telephonyManager.getDataState() == 2;
    }

    public void TurnDataConnectionOn() {
        Application application = BA.applicationContext;
        Application application2 = BA.applicationContext;
        ConnectivityManager connService = (ConnectivityManager) application.getSystemService("connectivity");
        try {
            Method setMobileDataEnabledMethod = connService.getClass().getDeclaredMethod("setMobileDataEnabled", Boolean.TYPE);
            if (setMobileDataEnabledMethod != null) {
                setMobileDataEnabledMethod.invoke(connService, true);
            }
        } catch (Exception e) {
        }
    }

    public void TurnDataConnectionOff() throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Application application = BA.applicationContext;
        Application application2 = BA.applicationContext;
        ConnectivityManager connService = (ConnectivityManager) application.getSystemService("connectivity");
        try {
            Method setMobileDataEnabledMethod = connService.getClass().getDeclaredMethod("setMobileDataEnabled", Boolean.TYPE);
            if (setMobileDataEnabledMethod != null) {
                setMobileDataEnabledMethod.invoke(connService, false);
            }
        } catch (Exception e) {
        }
    }

    public void TurnRingerMode(int RingerMode) {
        Application application = BA.applicationContext;
        Application application2 = BA.applicationContext;
        AudioManager am = (AudioManager) application.getSystemService("audio");
        am.setRingerMode(RingerMode);
    }

    public void TurnRingerOn() {
        Application application = BA.applicationContext;
        Application application2 = BA.applicationContext;
        AudioManager am = (AudioManager) application.getSystemService("audio");
        am.setRingerMode(2);
    }

    public void TurnRingerOff() {
        Application application = BA.applicationContext;
        Application application2 = BA.applicationContext;
        AudioManager am = (AudioManager) application.getSystemService("audio");
        am.setRingerMode(0);
    }

    public int getRingerMode() {
        Application application = BA.applicationContext;
        Application application2 = BA.applicationContext;
        AudioManager am = (AudioManager) application.getSystemService("audio");
        return am.getRingerMode();
    }

    public void ToggleAudio() {
        Application application = BA.applicationContext;
        Application application2 = BA.applicationContext;
        AudioManager am = (AudioManager) application.getSystemService("audio");
        switch (am.getRingerMode()) {
            case 0:
                am.setRingerMode(1);
                break;
            case 1:
                am.setRingerMode(2);
                break;
            case 2:
                am.setRingerMode(0);
                break;
        }
    }

    public void TurnStreamVolume(int value) {
        Application application = BA.applicationContext;
        Application application2 = BA.applicationContext;
        AudioManager am = (AudioManager) application.getSystemService("audio");
        am.setStreamVolume(3, value, 2);
    }

    public void TurnStreamVolumeOn() {
        Application application = BA.applicationContext;
        Application application2 = BA.applicationContext;
        AudioManager am = (AudioManager) application.getSystemService("audio");
        am.setStreamVolume(3, am.getStreamMaxVolume(3), 2);
    }

    public void TurnStreamVolumeOff() {
        Application application = BA.applicationContext;
        Application application2 = BA.applicationContext;
        AudioManager am = (AudioManager) application.getSystemService("audio");
        am.setStreamVolume(3, 0, 8);
    }

    public void TurnBrightnessOff() {
        Settings.System.putInt(BA.applicationContext.getContentResolver(), "screen_brightness", 0);
    }

    public void TurnBrightnessOn() {
        Settings.System.putInt(BA.applicationContext.getContentResolver(), "screen_brightness", 255);
    }

    public void TurnBrightness(int value) {
        Settings.System.putInt(BA.applicationContext.getContentResolver(), "screen_brightness", value);
    }

    public void Reboot() {
        Application application = BA.applicationContext;
        Application application2 = BA.applicationContext;
        PowerManager pm = (PowerManager) application.getSystemService("audio");
        pm.reboot(null);
    }

    public boolean isScreenOn() {
        Application application = BA.applicationContext;
        Application application2 = BA.applicationContext;
        PowerManager pm = (PowerManager) application.getSystemService("power");
        return pm.isScreenOn();
    }

    public void goToSleep(long time) {
        Application application = BA.applicationContext;
        Application application2 = BA.applicationContext;
        PowerManager pm = (PowerManager) application.getSystemService("power");
        pm.goToSleep(time);
    }

    public void userActivity(long when, boolean noChangeLights) {
        Application application = BA.applicationContext;
        Application application2 = BA.applicationContext;
        PowerManager pm = (PowerManager) application.getSystemService("power");
        pm.userActivity(when, noChangeLights);
    }
}

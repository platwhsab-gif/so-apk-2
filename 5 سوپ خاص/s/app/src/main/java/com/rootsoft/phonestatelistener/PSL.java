package com.rootsoft.phonestatelistener;

import android.app.Application;
import android.telephony.CellLocation;
import android.telephony.PhoneStateListener;
import android.telephony.ServiceState;
import android.telephony.SignalStrength;
import android.telephony.TelephonyManager;
import android.util.Log;
import anywheresoftware.b4a.BA;

@BA.Version(1.3f)
@BA.Author("XverhelstX")
@BA.ShortName("PhoneStateListener")
/* loaded from: classes.dex */
public class PSL {
    private CellLocation CellLocation1;
    public int LISTEN_CALL_FORWARDING_INDICATOR;
    public int LISTEN_CALL_STATE;
    public int LISTEN_CELL_LOCATION;
    public int LISTEN_DATA_ACTIVITY;
    public int LISTEN_DATA_CONNECTION_STATE;
    public int LISTEN_MESSAGE_WAITING_INDICATOR;
    public int LISTEN_NONE;
    public int LISTEN_SERVICE_STATE;
    public int LISTEN_SIGNAL_STRENGTHS;
    private ServiceState ServiceState1;
    private SignalStrength SignalStrength1;
    private BA ba;
    private String eventName;
    private boolean enableLogging = true;
    private final PhoneStateListener phoneStateListener = new PhoneStateListener() { // from class: com.rootsoft.phonestatelistener.PSL.1
        @Override // android.telephony.PhoneStateListener
        public void onCallForwardingIndicatorChanged(boolean cfi) {
            if (PSL.this.enableLogging) {
                Log.i("B4A", "onCallForwardingIndicatorChanged " + cfi);
            }
            PSL.this.ba.raiseEvent(this, String.valueOf(PSL.this.eventName) + "_oncallforwardingindicatorchanged", Boolean.valueOf(cfi));
        }

        @Override // android.telephony.PhoneStateListener
        public void onCallStateChanged(int state, String incomingNumber) {
            if (PSL.this.enableLogging) {
                Log.i("B4A", "onCallStateChanged: " + state + " & " + incomingNumber);
            }
            PSL.this.ba.raiseEvent(this, String.valueOf(PSL.this.eventName) + "_oncallstatechanged", Integer.valueOf(state), incomingNumber);
        }

        @Override // android.telephony.PhoneStateListener
        public void onCellLocationChanged(CellLocation location) {
            PSL.this.CellLocation1 = location;
            String locationString = location.toString();
            if (PSL.this.enableLogging) {
                Log.i("B4A", "onCellLocationChanged " + locationString);
            }
            PSL.this.ba.raiseEvent(this, String.valueOf(PSL.this.eventName) + "_oncelllocationchanged", locationString);
        }

        @Override // android.telephony.PhoneStateListener
        public void onDataActivity(int direction) {
            String directionString;
            switch (direction) {
                case 0:
                    directionString = "NONE";
                    break;
                case 1:
                    directionString = "IN";
                    break;
                case 2:
                    directionString = "OUT";
                    break;
                case 3:
                    directionString = "INOUT";
                    break;
                default:
                    directionString = "UNKNOWN: " + direction;
                    break;
            }
            if (PSL.this.enableLogging) {
                Log.i("B4A", "onDataActivity " + directionString);
            }
            PSL.this.ba.raiseEvent(this, String.valueOf(PSL.this.eventName) + "_ondataactivity", Integer.valueOf(direction), directionString);
        }

        @Override // android.telephony.PhoneStateListener
        public void onDataConnectionStateChanged(int state) {
            String connectionState;
            switch (state) {
                case 0:
                    connectionState = "Disconnected";
                    break;
                case 1:
                    connectionState = "Connecting";
                    break;
                case 2:
                    connectionState = "Connected";
                    break;
                case 3:
                    connectionState = "Suspended";
                    break;
                default:
                    connectionState = "Unknown: " + state;
                    break;
            }
            if (PSL.this.enableLogging) {
                Log.i("B4A", "onDataConnectionStateChanged " + connectionState);
            }
            PSL.this.ba.raiseEvent(this, String.valueOf(PSL.this.eventName) + "_ondataconnectionstatechanged", Integer.valueOf(state), connectionState);
        }

        @Override // android.telephony.PhoneStateListener
        public void onMessageWaitingIndicatorChanged(boolean mwi) {
            if (PSL.this.enableLogging) {
                Log.i("B4A", "onMessageWaitingIndicatorChanged " + mwi);
            }
            PSL.this.ba.raiseEvent(this, String.valueOf(PSL.this.eventName) + "_onmessagewaitingindicatorchanged", Boolean.valueOf(mwi));
        }

        @Override // android.telephony.PhoneStateListener
        public void onServiceStateChanged(ServiceState serviceState) {
            String serviceStateString;
            PSL.this.ServiceState1 = serviceState;
            int getState = serviceState.getState();
            switch (serviceState.getState()) {
                case 0:
                    serviceStateString = "IN SERVICE";
                    break;
                case 1:
                    serviceStateString = "OUT OF SERVICE";
                    break;
                case 2:
                    serviceStateString = "EMERGENCY ONLY";
                    break;
                case 3:
                    serviceStateString = "POWER OFF";
                    break;
                default:
                    serviceStateString = "UNKNOWN";
                    break;
            }
            if (PSL.this.enableLogging) {
                Log.i("B4A", "onServiceStateChanged " + serviceStateString);
            }
            PSL.this.ba.raiseEvent(this, String.valueOf(PSL.this.eventName) + "_onservicestatechanged", Integer.valueOf(getState), serviceStateString);
        }

        @Override // android.telephony.PhoneStateListener
        public void onSignalStrengthsChanged(SignalStrength signalStrength) {
            if (PSL.this.enableLogging) {
                Log.i("B4A", "onSignalStrengthChanged " + signalStrength.toString());
            }
            PSL.this.SignalStrength1 = signalStrength;
            PSL.this.ba.raiseEvent(this, String.valueOf(PSL.this.eventName) + "_onsignalstrengthschanged", signalStrength.toString());
        }
    };
    private final PhoneStateListener phoneStateListenerForEvent = new PhoneStateListener() { // from class: com.rootsoft.phonestatelistener.PSL.2
        @Override // android.telephony.PhoneStateListener
        public void onCallForwardingIndicatorChanged(boolean cfi) {
            if (PSL.this.enableLogging) {
                Log.i("B4A", "onCallForwardingIndicatorChanged " + cfi);
            }
            PSL.this.ba.raiseEvent(this, String.valueOf(PSL.this.eventName) + "_oncallforwardingindicatorchanged", Boolean.valueOf(cfi));
        }

        @Override // android.telephony.PhoneStateListener
        public void onCallStateChanged(int state, String incomingNumber) {
            if (PSL.this.enableLogging) {
                Log.i("B4A", "onCallStateChanged: " + state + " & " + incomingNumber);
            }
            PSL.this.ba.raiseEvent(this, String.valueOf(PSL.this.eventName) + "_oncallstatechanged", Integer.valueOf(state), incomingNumber);
        }

        @Override // android.telephony.PhoneStateListener
        public void onCellLocationChanged(CellLocation location) {
            PSL.this.CellLocation1 = location;
            String locationString = location.toString();
            if (PSL.this.enableLogging) {
                Log.i("B4A", "onCellLocationChanged " + locationString);
            }
            PSL.this.ba.raiseEvent(this, String.valueOf(PSL.this.eventName) + "_oncelllocationchanged", locationString);
        }

        @Override // android.telephony.PhoneStateListener
        public void onDataActivity(int direction) {
            String directionString;
            switch (direction) {
                case 0:
                    directionString = "NONE";
                    break;
                case 1:
                    directionString = "IN";
                    break;
                case 2:
                    directionString = "OUT";
                    break;
                case 3:
                    directionString = "INOUT";
                    break;
                default:
                    directionString = "UNKNOWN: " + direction;
                    break;
            }
            if (PSL.this.enableLogging) {
                Log.i("B4A", "onDataActivity " + directionString);
            }
            PSL.this.ba.raiseEvent(this, String.valueOf(PSL.this.eventName) + "_ondataactivity", Integer.valueOf(direction), directionString);
        }

        @Override // android.telephony.PhoneStateListener
        public void onDataConnectionStateChanged(int state) {
            String connectionState;
            switch (state) {
                case 0:
                    connectionState = "Disconnected";
                    break;
                case 1:
                    connectionState = "Connecting";
                    break;
                case 2:
                    connectionState = "Connected";
                    break;
                case 3:
                    connectionState = "Suspended";
                    break;
                default:
                    connectionState = "Unknown: " + state;
                    break;
            }
            if (PSL.this.enableLogging) {
                Log.i("B4A", "onDataConnectionStateChanged " + connectionState);
            }
            PSL.this.ba.raiseEvent(this, String.valueOf(PSL.this.eventName) + "_ondataconnectionstatechanged", Integer.valueOf(state), connectionState);
        }

        @Override // android.telephony.PhoneStateListener
        public void onMessageWaitingIndicatorChanged(boolean mwi) {
            if (PSL.this.enableLogging) {
                Log.i("B4A", "onMessageWaitingIndicatorChanged " + mwi);
            }
            PSL.this.ba.raiseEvent(this, String.valueOf(PSL.this.eventName) + "_onmessagewaitingindicatorchanged", Boolean.valueOf(mwi));
        }

        @Override // android.telephony.PhoneStateListener
        public void onServiceStateChanged(ServiceState serviceState) {
            String serviceStateString;
            PSL.this.ServiceState1 = serviceState;
            int getState = serviceState.getState();
            switch (serviceState.getState()) {
                case 0:
                    serviceStateString = "IN SERVICE";
                    break;
                case 1:
                    serviceStateString = "OUT OF SERVICE";
                    break;
                case 2:
                    serviceStateString = "EMERGENCY ONLY";
                    break;
                case 3:
                    serviceStateString = "POWER OFF";
                    break;
                default:
                    serviceStateString = "UNKNOWN";
                    break;
            }
            if (PSL.this.enableLogging) {
                Log.i("B4A", "onServiceStateChanged " + serviceStateString);
            }
            PSL.this.ba.raiseEvent(this, String.valueOf(PSL.this.eventName) + "_onservicestatechanged", Integer.valueOf(getState), serviceStateString);
        }

        @Override // android.telephony.PhoneStateListener
        public void onSignalStrengthsChanged(SignalStrength signalStrength) {
            if (PSL.this.enableLogging) {
                Log.i("B4A", "onSignalStrengthChanged " + signalStrength.toString());
            }
            PSL.this.SignalStrength1 = signalStrength;
            PSL.this.ba.raiseEvent(this, String.valueOf(PSL.this.eventName) + "_onsignalstrengthschanged", signalStrength.toString());
        }
    };

    public void Initialize(BA ba, String EventName, boolean EnableLogging) {
        this.ba = ba;
        this.eventName = EventName.toLowerCase(BA.cul);
        Log.i("B4A", "PhoneStateListener has been initialized.");
        this.enableLogging = EnableLogging;
        this.LISTEN_SIGNAL_STRENGTHS = 256;
        this.LISTEN_DATA_ACTIVITY = 128;
        this.LISTEN_CELL_LOCATION = 16;
        this.LISTEN_CALL_STATE = 32;
        this.LISTEN_NONE = 0;
        this.LISTEN_CALL_FORWARDING_INDICATOR = 8;
        this.LISTEN_DATA_CONNECTION_STATE = 64;
        this.LISTEN_MESSAGE_WAITING_INDICATOR = 4;
        this.LISTEN_SERVICE_STATE = 1;
    }

    public void startListening() {
        Application application = BA.applicationContext;
        Application application2 = BA.applicationContext;
        TelephonyManager tm = (TelephonyManager) application.getSystemService("phone");
        tm.listen(this.phoneStateListener, 509);
    }

    public void stopListening() {
        Application application = BA.applicationContext;
        Application application2 = BA.applicationContext;
        TelephonyManager tm = (TelephonyManager) application.getSystemService("phone");
        tm.listen(this.phoneStateListener, 0);
    }

    public void stopListeningForEvent() {
        Application application = BA.applicationContext;
        Application application2 = BA.applicationContext;
        TelephonyManager tm = (TelephonyManager) application.getSystemService("phone");
        tm.listen(this.phoneStateListenerForEvent, 0);
    }

    public void startListeningForEvent(int Event) {
        Application application = BA.applicationContext;
        Application application2 = BA.applicationContext;
        TelephonyManager tm = (TelephonyManager) application.getSystemService("phone");
        tm.listen(this.phoneStateListenerForEvent, Event);
    }

    public int getCdmaDbm() {
        return this.SignalStrength1.getCdmaDbm();
    }

    public int getCdmaEcio() {
        return this.SignalStrength1.getCdmaEcio();
    }

    public int getEvdoDbm() {
        return this.SignalStrength1.getEvdoDbm();
    }

    public int getEvdoEcio() {
        return this.SignalStrength1.getEvdoEcio();
    }

    public int getEvdoSnr() {
        return this.SignalStrength1.getEvdoSnr();
    }

    public int getGsmBitErrorRate() {
        return this.SignalStrength1.getGsmBitErrorRate();
    }

    public int getGsmSignalStrength() {
        return this.SignalStrength1.getGsmSignalStrength();
    }

    public boolean isGSM() {
        return this.SignalStrength1.isGsm();
    }

    public String getCellLocation() {
        Application application = BA.applicationContext;
        Application application2 = BA.applicationContext;
        TelephonyManager tma = (TelephonyManager) application.getSystemService("phone");
        return tma.getCellLocation().toString();
    }

    public Object objServiceState() {
        return this.ServiceState1;
    }

    public Object objSignalStrength() {
        return this.SignalStrength1;
    }

    public Object objCellLocation() {
        return this.CellLocation1;
    }
}

package com.google.firebase.iid;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Parcelable;
import android.util.Base64;
import android.util.Log;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.util.PlatformVersion;

/* loaded from: classes.dex */
public final class FirebaseInstanceIdReceiver extends c0.a {

    /* renamed from: c, reason: collision with root package name */
    private static z2.w f10498c;

    /* renamed from: d, reason: collision with root package name */
    private static z2.w f10499d;

    @ShowFirstParty
    @SuppressLint({"InlinedApi"})
    public static int c(BroadcastReceiver broadcastReceiver, Context context, String str, Intent intent) {
        boolean z8 = PlatformVersion.l() && context.getApplicationInfo().targetSdkVersion >= 26;
        boolean z9 = (intent.getFlags() & 268435456) != 0;
        if (z8 && !z9) {
            return f(broadcastReceiver, context, str, intent);
        }
        int iE = i.c().e(context, str, intent);
        if (!PlatformVersion.l() || iE != 402) {
            return iE;
        }
        f(broadcastReceiver, context, str, intent);
        return 403;
    }

    private static synchronized z2.w d(Context context, String str) {
        if ("com.google.firebase.MESSAGING_EVENT".equals(str)) {
            if (f10499d == null) {
                f10499d = new z2.w(context, str);
            }
            return f10499d;
        }
        if (f10498c == null) {
            f10498c = new z2.w(context, str);
        }
        return f10498c;
    }

    private final void e(Context context, Intent intent, String str) {
        String str2 = null;
        intent.setComponent(null);
        intent.setPackage(context.getPackageName());
        if (Build.VERSION.SDK_INT <= 18) {
            intent.removeCategory(context.getPackageName());
        }
        String stringExtra = intent.getStringExtra("gcm.rawData64");
        if (stringExtra != null) {
            intent.putExtra("rawData", Base64.decode(stringExtra, 0));
            intent.removeExtra("gcm.rawData64");
        }
        if ("google.com/iid".equals(intent.getStringExtra("from")) || "com.google.firebase.INSTANCE_ID_EVENT".equals(str)) {
            str2 = "com.google.firebase.INSTANCE_ID_EVENT";
        } else if ("com.google.android.c2dm.intent.RECEIVE".equals(str) || "com.google.firebase.MESSAGING_EVENT".equals(str)) {
            str2 = "com.google.firebase.MESSAGING_EVENT";
        } else {
            Log.d("FirebaseInstanceId", "Unexpected intent");
        }
        int iC = str2 != null ? c(this, context, str2, intent) : -1;
        if (isOrderedBroadcast()) {
            setResultCode(iC);
        }
    }

    private static int f(BroadcastReceiver broadcastReceiver, Context context, String str, Intent intent) {
        if (Log.isLoggable("FirebaseInstanceId", 3)) {
            String strValueOf = String.valueOf(str);
            Log.d("FirebaseInstanceId", strValueOf.length() != 0 ? "Binding to service: ".concat(strValueOf) : new String("Binding to service: "));
        }
        if (broadcastReceiver.isOrderedBroadcast()) {
            broadcastReceiver.setResultCode(-1);
        }
        d(context, str).a(intent, broadcastReceiver.goAsync());
        return -1;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        Parcelable parcelableExtra = intent.getParcelableExtra("wrapped_intent");
        Intent intent2 = parcelableExtra instanceof Intent ? (Intent) parcelableExtra : null;
        if (intent2 != null) {
            e(context, intent2, intent.getAction());
        } else {
            e(context, intent, intent.getAction());
        }
    }
}

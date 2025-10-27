package com.google.firebase.iid;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.PowerManager;
import android.util.Log;
import com.google.android.gms.common.util.VisibleForTesting;
import java.io.IOException;

/* loaded from: classes.dex */
final class l implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    private final long f10536g;

    /* renamed from: h, reason: collision with root package name */
    private final PowerManager.WakeLock f10537h;

    /* renamed from: i, reason: collision with root package name */
    private final FirebaseInstanceId f10538i;

    /* renamed from: j, reason: collision with root package name */
    private final n f10539j;

    @VisibleForTesting
    l(FirebaseInstanceId firebaseInstanceId, z2.p pVar, n nVar, long j8) {
        this.f10538i = firebaseInstanceId;
        this.f10539j = nVar;
        this.f10536g = j8;
        PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) a().getSystemService("power")).newWakeLock(1, "fiid-sync");
        this.f10537h = wakeLockNewWakeLock;
        wakeLockNewWakeLock.setReferenceCounted(false);
    }

    @VisibleForTesting
    private final boolean b() {
        k kVarX = this.f10538i.x();
        if (!this.f10538i.D() && !this.f10538i.n(kVarX)) {
            return true;
        }
        try {
            String strY = this.f10538i.y();
            if (strY == null) {
                Log.e("FirebaseInstanceId", "Token retrieval failed: null");
                return false;
            }
            if (Log.isLoggable("FirebaseInstanceId", 3)) {
                Log.d("FirebaseInstanceId", "Token successfully retrieved");
            }
            if (kVarX == null || !strY.equals(kVarX.f10533a)) {
                Context contextA = a();
                Intent intent = new Intent("com.google.firebase.messaging.NEW_TOKEN");
                intent.putExtra("token", strY);
                i.g(contextA, intent);
                i.f(contextA, new Intent("com.google.firebase.iid.TOKEN_REFRESH"));
            }
            return true;
        } catch (IOException | SecurityException e8) {
            String strValueOf = String.valueOf(e8.getMessage());
            Log.e("FirebaseInstanceId", strValueOf.length() != 0 ? "Token retrieval failed: ".concat(strValueOf) : new String("Token retrieval failed: "));
            return false;
        }
    }

    final Context a() {
        return this.f10538i.v().b();
    }

    final boolean c() {
        ConnectivityManager connectivityManager = (ConnectivityManager) a().getSystemService("connectivity");
        NetworkInfo activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    @Override // java.lang.Runnable
    @SuppressLint({"Wakelock"})
    public final void run() {
        boolean zI;
        try {
            if (i.c().i(a())) {
                this.f10537h.acquire();
            }
            this.f10538i.m(true);
            if (!this.f10538i.B()) {
                this.f10538i.m(false);
                if (zI) {
                    return;
                } else {
                    return;
                }
            }
            if (i.c().j(a()) && !c()) {
                new m(this).a();
                if (i.c().i(a())) {
                    this.f10537h.release();
                    return;
                }
                return;
            }
            if (b() && this.f10539j.e(this.f10538i)) {
                this.f10538i.m(false);
            } else {
                this.f10538i.k(this.f10536g);
            }
            if (i.c().i(a())) {
                this.f10537h.release();
            }
        } finally {
            if (i.c().i(a())) {
                this.f10537h.release();
            }
        }
    }
}

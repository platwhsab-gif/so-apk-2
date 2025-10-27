package com.google.android.gms.common.api.internal;

import android.util.Log;
import android.util.SparseArray;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiClient;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* loaded from: classes.dex */
public final class zak extends zap {

    /* renamed from: l, reason: collision with root package name */
    private final SparseArray<k0> f5868l;

    private final k0 u(int i8) {
        if (this.f5868l.size() <= i8) {
            return null;
        }
        SparseArray<k0> sparseArray = this.f5868l;
        return sparseArray.get(sparseArray.keyAt(i8));
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        for (int i8 = 0; i8 < this.f5868l.size(); i8++) {
            k0 k0VarU = u(i8);
            if (k0VarU != null) {
                printWriter.append((CharSequence) str).append("GoogleApiClient #").print(k0VarU.f5707g);
                printWriter.println(":");
                k0VarU.f5708h.f(String.valueOf(str).concat("  "), fileDescriptor, printWriter, strArr);
            }
        }
    }

    @Override // com.google.android.gms.common.api.internal.zap, com.google.android.gms.common.api.internal.LifecycleCallback
    public final void j() {
        super.j();
        boolean z8 = this.f5874h;
        String strValueOf = String.valueOf(this.f5868l);
        StringBuilder sb = new StringBuilder(strValueOf.length() + 14);
        sb.append("onStart ");
        sb.append(z8);
        sb.append(" ");
        sb.append(strValueOf);
        Log.d("AutoManageHelper", sb.toString());
        if (this.f5875i.get() == null) {
            for (int i8 = 0; i8 < this.f5868l.size(); i8++) {
                k0 k0VarU = u(i8);
                if (k0VarU != null) {
                    k0VarU.f5708h.d();
                }
            }
        }
    }

    @Override // com.google.android.gms.common.api.internal.zap, com.google.android.gms.common.api.internal.LifecycleCallback
    public final void k() {
        super.k();
        for (int i8 = 0; i8 < this.f5868l.size(); i8++) {
            k0 k0VarU = u(i8);
            if (k0VarU != null) {
                k0VarU.f5708h.e();
            }
        }
    }

    @Override // com.google.android.gms.common.api.internal.zap
    protected final void m(ConnectionResult connectionResult, int i8) {
        Log.w("AutoManageHelper", "Unresolved error while connecting client. Stopping auto-manage.");
        if (i8 < 0) {
            Log.wtf("AutoManageHelper", "AutoManageLifecycleHelper received onErrorResolutionFailed callback but no failing client ID is set", new Exception());
            return;
        }
        k0 k0Var = this.f5868l.get(i8);
        if (k0Var != null) {
            t(i8);
            GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener = k0Var.f5709i;
            if (onConnectionFailedListener != null) {
                onConnectionFailedListener.O(connectionResult);
            }
        }
    }

    @Override // com.google.android.gms.common.api.internal.zap
    protected final void n() {
        for (int i8 = 0; i8 < this.f5868l.size(); i8++) {
            k0 k0VarU = u(i8);
            if (k0VarU != null) {
                k0VarU.f5708h.d();
            }
        }
    }

    public final void t(int i8) {
        k0 k0Var = this.f5868l.get(i8);
        this.f5868l.remove(i8);
        if (k0Var != null) {
            k0Var.f5708h.i(k0Var);
            k0Var.f5708h.e();
        }
    }
}

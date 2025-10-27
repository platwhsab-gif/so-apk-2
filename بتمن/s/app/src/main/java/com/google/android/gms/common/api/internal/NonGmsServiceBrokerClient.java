package com.google.android.gms.common.api.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.BaseGmsClient;
import com.google.android.gms.common.internal.GmsClientSupervisor;
import com.google.android.gms.common.internal.IAccountAccessor;
import com.google.android.gms.common.internal.Preconditions;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Collections;
import java.util.Set;

@KeepForSdk
/* loaded from: classes.dex */
public final class NonGmsServiceBrokerClient implements Api.Client, ServiceConnection {

    /* renamed from: l, reason: collision with root package name */
    private static final String f5627l = NonGmsServiceBrokerClient.class.getSimpleName();

    /* renamed from: a, reason: collision with root package name */
    private final String f5628a;

    /* renamed from: b, reason: collision with root package name */
    private final String f5629b;

    /* renamed from: c, reason: collision with root package name */
    private final ComponentName f5630c;

    /* renamed from: d, reason: collision with root package name */
    private final Context f5631d;

    /* renamed from: e, reason: collision with root package name */
    private final ConnectionCallbacks f5632e;

    /* renamed from: f, reason: collision with root package name */
    private final Handler f5633f;

    /* renamed from: g, reason: collision with root package name */
    private final OnConnectionFailedListener f5634g;

    /* renamed from: h, reason: collision with root package name */
    private IBinder f5635h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f5636i;

    /* renamed from: j, reason: collision with root package name */
    private String f5637j;

    /* renamed from: k, reason: collision with root package name */
    private String f5638k;

    private final void x() {
        if (Thread.currentThread() != this.f5633f.getLooper().getThread()) {
            throw new IllegalStateException("This method should only run on the NonGmsServiceBrokerClient's handler thread.");
        }
    }

    private final void y(String str) {
        String.valueOf(this.f5635h);
    }

    @Override // com.google.android.gms.common.api.Api.Client
    public final boolean a() {
        x();
        return this.f5635h != null;
    }

    @Override // com.google.android.gms.common.api.Api.Client
    public final boolean b() {
        return false;
    }

    @Override // com.google.android.gms.common.api.Api.Client
    public final Set<Scope> c() {
        return Collections.emptySet();
    }

    @Override // com.google.android.gms.common.api.Api.Client
    public final void d(IAccountAccessor iAccountAccessor, Set<Scope> set) {
    }

    @Override // com.google.android.gms.common.api.Api.Client
    public final void e() {
        x();
        y("Disconnect called.");
        try {
            this.f5631d.unbindService(this);
        } catch (IllegalArgumentException unused) {
        }
        this.f5636i = false;
        this.f5635h = null;
    }

    @Override // com.google.android.gms.common.api.Api.Client
    public final void f(String str) {
        x();
        this.f5637j = str;
        e();
    }

    @Override // com.google.android.gms.common.api.Api.Client
    public final boolean g() {
        x();
        return this.f5636i;
    }

    @Override // com.google.android.gms.common.api.Api.Client
    public final String h() {
        String str = this.f5628a;
        if (str != null) {
            return str;
        }
        Preconditions.k(this.f5630c);
        return this.f5630c.getPackageName();
    }

    @Override // com.google.android.gms.common.api.Api.Client
    public final void i(BaseGmsClient.ConnectionProgressReportCallbacks connectionProgressReportCallbacks) {
        x();
        y("Connect started.");
        if (a()) {
            try {
                f("connect() called when already connected");
            } catch (Exception unused) {
            }
        }
        try {
            Intent intent = new Intent();
            ComponentName componentName = this.f5630c;
            if (componentName != null) {
                intent.setComponent(componentName);
            } else {
                intent.setPackage(this.f5628a).setAction(this.f5629b);
            }
            boolean zBindService = this.f5631d.bindService(intent, this, GmsClientSupervisor.a());
            this.f5636i = zBindService;
            if (!zBindService) {
                this.f5635h = null;
                this.f5634g.O(new ConnectionResult(16));
            }
            y("Finished connect.");
        } catch (SecurityException e8) {
            this.f5636i = false;
            this.f5635h = null;
            throw e8;
        }
    }

    @Override // com.google.android.gms.common.api.Api.Client
    public final void j(BaseGmsClient.SignOutCallbacks signOutCallbacks) {
    }

    @Override // com.google.android.gms.common.api.Api.Client
    public final void k(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }

    @Override // com.google.android.gms.common.api.Api.Client
    public final boolean l() {
        return false;
    }

    @Override // com.google.android.gms.common.api.Api.Client
    public final int n() {
        return 0;
    }

    @Override // com.google.android.gms.common.api.Api.Client
    public final Feature[] o() {
        return new Feature[0];
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, final IBinder iBinder) {
        this.f5633f.post(new Runnable() { // from class: com.google.android.gms.common.api.internal.zacg
            @Override // java.lang.Runnable
            public final void run() {
                this.f5832g.v(iBinder);
            }
        });
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.f5633f.post(new Runnable() { // from class: com.google.android.gms.common.api.internal.zacf
            @Override // java.lang.Runnable
            public final void run() {
                this.f5831g.u();
            }
        });
    }

    @Override // com.google.android.gms.common.api.Api.Client
    public final String r() {
        return this.f5637j;
    }

    @Override // com.google.android.gms.common.api.Api.Client
    public final Intent s() {
        return new Intent();
    }

    @Override // com.google.android.gms.common.api.Api.Client
    public final boolean t() {
        return false;
    }

    final /* synthetic */ void u() {
        this.f5636i = false;
        this.f5635h = null;
        y("Disconnected.");
        this.f5632e.C(1);
    }

    final /* synthetic */ void v(IBinder iBinder) {
        this.f5636i = false;
        this.f5635h = iBinder;
        y("Connected.");
        this.f5632e.T(new Bundle());
    }

    public final void w(String str) {
        this.f5638k = str;
    }
}

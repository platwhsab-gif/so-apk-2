package com.google.android.gms.internal.ads;

import android.os.RemoteException;

/* loaded from: classes.dex */
public final class zzhz {

    /* renamed from: a, reason: collision with root package name */
    private final byte[] f9138a;

    /* renamed from: b, reason: collision with root package name */
    private int f9139b;

    /* renamed from: c, reason: collision with root package name */
    private int f9140c;

    /* renamed from: d, reason: collision with root package name */
    private final /* synthetic */ zzhx f9141d;

    private zzhz(zzhx zzhxVar, byte[] bArr) {
        this.f9141d = zzhxVar;
        this.f9138a = bArr;
    }

    public final synchronized void a() {
        try {
            zzhx zzhxVar = this.f9141d;
            if (zzhxVar.f9137b) {
                zzhxVar.f9136a.i1(this.f9138a);
                this.f9141d.f9136a.A6(this.f9139b);
                this.f9141d.f9136a.j7(this.f9140c);
                this.f9141d.f9136a.D3(null);
                this.f9141d.f9136a.m6();
            }
        } catch (RemoteException e8) {
            zzane.c("Clearcut log failed", e8);
        }
    }

    public final zzhz b(int i8) {
        this.f9139b = i8;
        return this;
    }

    public final zzhz c(int i8) {
        this.f9140c = i8;
        return this;
    }
}

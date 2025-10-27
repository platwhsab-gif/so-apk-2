package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.Parcelable;
import android.os.SystemClock;
import com.google.android.gms.ads.internal.zzbv;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

@zzadh
/* loaded from: classes.dex */
public final class zzajj {

    /* renamed from: a, reason: collision with root package name */
    private final zzajv f7966a;

    /* renamed from: b, reason: collision with root package name */
    private final LinkedList<h2> f7967b;

    /* renamed from: c, reason: collision with root package name */
    private final Object f7968c;

    /* renamed from: d, reason: collision with root package name */
    private final String f7969d;

    /* renamed from: e, reason: collision with root package name */
    private final String f7970e;

    /* renamed from: f, reason: collision with root package name */
    private long f7971f;

    /* renamed from: g, reason: collision with root package name */
    private long f7972g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f7973h;

    /* renamed from: i, reason: collision with root package name */
    private long f7974i;

    /* renamed from: j, reason: collision with root package name */
    private long f7975j;

    /* renamed from: k, reason: collision with root package name */
    private long f7976k;

    /* renamed from: l, reason: collision with root package name */
    private long f7977l;

    private zzajj(zzajv zzajvVar, String str, String str2) {
        this.f7968c = new Object();
        this.f7971f = -1L;
        this.f7972g = -1L;
        this.f7973h = false;
        this.f7974i = -1L;
        this.f7975j = 0L;
        this.f7976k = -1L;
        this.f7977l = -1L;
        this.f7966a = zzajvVar;
        this.f7969d = str;
        this.f7970e = str2;
        this.f7967b = new LinkedList<>();
    }

    public zzajj(String str, String str2) {
        this(zzbv.k(), str, str2);
    }

    public final Bundle a() {
        Bundle bundle;
        synchronized (this.f7968c) {
            bundle = new Bundle();
            bundle.putString("seq_num", this.f7969d);
            bundle.putString("slotid", this.f7970e);
            bundle.putBoolean("ismediation", this.f7973h);
            bundle.putLong("treq", this.f7976k);
            bundle.putLong("tresponse", this.f7977l);
            bundle.putLong("timp", this.f7972g);
            bundle.putLong("tload", this.f7974i);
            bundle.putLong("pcc", this.f7975j);
            bundle.putLong("tfetch", this.f7971f);
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
            Iterator<h2> it = this.f7967b.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().a());
            }
            bundle.putParcelableArrayList("tclick", arrayList);
        }
        return bundle;
    }

    public final void b(long j8) {
        synchronized (this.f7968c) {
            this.f7977l = j8;
            if (j8 != -1) {
                this.f7966a.c(this);
            }
        }
    }

    public final void c(long j8) {
        synchronized (this.f7968c) {
            if (this.f7977l != -1) {
                this.f7971f = j8;
                this.f7966a.c(this);
            }
        }
    }

    public final void d(zzjj zzjjVar) {
        synchronized (this.f7968c) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            this.f7976k = jElapsedRealtime;
            this.f7966a.e(zzjjVar, jElapsedRealtime);
        }
    }

    public final void e() {
        synchronized (this.f7968c) {
            if (this.f7977l != -1 && this.f7972g == -1) {
                this.f7972g = SystemClock.elapsedRealtime();
                this.f7966a.c(this);
            }
            this.f7966a.g();
        }
    }

    public final void f() {
        synchronized (this.f7968c) {
            if (this.f7977l != -1) {
                h2 h2Var = new h2();
                h2Var.d();
                this.f7967b.add(h2Var);
                this.f7975j++;
                this.f7966a.h();
                this.f7966a.c(this);
            }
        }
    }

    public final void g() {
        synchronized (this.f7968c) {
            if (this.f7977l != -1 && !this.f7967b.isEmpty()) {
                h2 last = this.f7967b.getLast();
                if (last.b() == -1) {
                    last.c();
                    this.f7966a.c(this);
                }
            }
        }
    }

    public final void h(boolean z8) {
        synchronized (this.f7968c) {
            if (this.f7977l != -1) {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                this.f7974i = jElapsedRealtime;
                if (!z8) {
                    this.f7972g = jElapsedRealtime;
                    this.f7966a.c(this);
                }
            }
        }
    }

    public final void i(boolean z8) {
        synchronized (this.f7968c) {
            if (this.f7977l != -1) {
                this.f7973h = z8;
                this.f7966a.c(this);
            }
        }
    }
}

package com.google.android.gms.internal.ads;

import android.os.Bundle;
import com.google.android.gms.ads.internal.zzbv;

@zzadh
/* loaded from: classes.dex */
public final class zzaju {

    /* renamed from: a, reason: collision with root package name */
    private final Object f8011a;

    /* renamed from: b, reason: collision with root package name */
    private int f8012b;

    /* renamed from: c, reason: collision with root package name */
    private int f8013c;

    /* renamed from: d, reason: collision with root package name */
    private final zzajv f8014d;

    /* renamed from: e, reason: collision with root package name */
    private final String f8015e;

    private zzaju(zzajv zzajvVar, String str) {
        this.f8011a = new Object();
        this.f8014d = zzajvVar;
        this.f8015e = str;
    }

    public zzaju(String str) {
        this(zzbv.k(), str);
    }

    public final Bundle a() {
        Bundle bundle;
        synchronized (this.f8011a) {
            bundle = new Bundle();
            bundle.putInt("pmnli", this.f8012b);
            bundle.putInt("pmnll", this.f8013c);
        }
        return bundle;
    }

    public final void b(int i8, int i9) {
        synchronized (this.f8011a) {
            this.f8012b = i8;
            this.f8013c = i9;
            this.f8014d.d(this);
        }
    }

    public final String c() {
        return this.f8015e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzaju.class == obj.getClass()) {
            String str = this.f8015e;
            String str2 = ((zzaju) obj).f8015e;
            if (str != null) {
                return str.equals(str2);
            }
            if (str2 == null) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f8015e;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }
}

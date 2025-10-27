package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import com.google.android.gms.ads.internal.zzbv;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

@zzadh
/* loaded from: classes.dex */
public final class zznx {

    /* renamed from: a, reason: collision with root package name */
    @VisibleForTesting
    private boolean f9619a;

    /* renamed from: b, reason: collision with root package name */
    private final List<zznv> f9620b = new LinkedList();

    /* renamed from: c, reason: collision with root package name */
    private final Map<String, String> f9621c;

    /* renamed from: d, reason: collision with root package name */
    private final Object f9622d;

    /* renamed from: e, reason: collision with root package name */
    private String f9623e;

    /* renamed from: f, reason: collision with root package name */
    private zznx f9624f;

    public zznx(boolean z8, String str, String str2) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.f9621c = linkedHashMap;
        this.f9622d = new Object();
        this.f9619a = z8;
        linkedHashMap.put("action", str);
        linkedHashMap.put("ad_format", str2);
    }

    public final boolean a(zznv zznvVar, long j8, String... strArr) {
        synchronized (this.f9622d) {
            for (String str : strArr) {
                this.f9620b.add(new zznv(j8, str, zznvVar));
            }
        }
        return true;
    }

    public final boolean b(zznv zznvVar, String... strArr) {
        if (!this.f9619a || zznvVar == null) {
            return false;
        }
        return a(zznvVar, zzbv.m().a(), strArr);
    }

    public final void c(String str) {
        if (this.f9619a) {
            synchronized (this.f9622d) {
                this.f9623e = str;
            }
        }
    }

    public final void d(zznx zznxVar) {
        synchronized (this.f9622d) {
            this.f9624f = zznxVar;
        }
    }

    public final zznv e(long j8) {
        if (this.f9619a) {
            return new zznv(j8, null, null);
        }
        return null;
    }

    public final void f(String str, String str2) {
        zznn zznnVarQ;
        if (!this.f9619a || TextUtils.isEmpty(str2) || (zznnVarQ = zzbv.j().q()) == null) {
            return;
        }
        synchronized (this.f9622d) {
            zznr zznrVarE = zznnVarQ.e(str);
            Map<String, String> map = this.f9621c;
            map.put(str, zznrVarE.a(map.get(str), str2));
        }
    }

    public final zznv g() {
        return e(zzbv.m().a());
    }

    public final String h() {
        String string;
        StringBuilder sb = new StringBuilder();
        synchronized (this.f9622d) {
            for (zznv zznvVar : this.f9620b) {
                long jA = zznvVar.a();
                String strB = zznvVar.b();
                zznv zznvVarC = zznvVar.c();
                if (zznvVarC != null && jA > 0) {
                    long jA2 = jA - zznvVarC.a();
                    sb.append(strB);
                    sb.append('.');
                    sb.append(jA2);
                    sb.append(',');
                }
            }
            this.f9620b.clear();
            if (!TextUtils.isEmpty(this.f9623e)) {
                sb.append(this.f9623e);
            } else if (sb.length() > 0) {
                sb.setLength(sb.length() - 1);
            }
            string = sb.toString();
        }
        return string;
    }

    @VisibleForTesting
    final Map<String, String> i() {
        zznx zznxVar;
        synchronized (this.f9622d) {
            zznn zznnVarQ = zzbv.j().q();
            if (zznnVarQ != null && (zznxVar = this.f9624f) != null) {
                return zznnVarQ.a(this.f9621c, zznxVar.i());
            }
            return this.f9621c;
        }
    }

    public final zznv j() {
        synchronized (this.f9622d) {
        }
        return null;
    }
}

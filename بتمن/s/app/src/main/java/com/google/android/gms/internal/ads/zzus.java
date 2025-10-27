package com.google.android.gms.internal.ads;

import android.net.Uri;
import com.google.android.gms.ads.internal.zzbv;
import com.google.android.gms.common.util.Predicate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

@zzadh
/* loaded from: classes.dex */
public abstract class zzus<ReferenceT> {

    /* renamed from: g, reason: collision with root package name */
    private final Map<String, CopyOnWriteArrayList<com.google.android.gms.ads.internal.gmsg.zzv<? super ReferenceT>>> f9855g = new HashMap();

    private final synchronized void I(String str, final Map<String, String> map) {
        if (zzane.b(2)) {
            String strValueOf = String.valueOf(str);
            zzakb.l(strValueOf.length() != 0 ? "Received GMSG: ".concat(strValueOf) : new String("Received GMSG: "));
            for (String str2 : map.keySet()) {
                String str3 = map.get(str2);
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 4 + String.valueOf(str3).length());
                sb.append("  ");
                sb.append(str2);
                sb.append(": ");
                sb.append(str3);
                zzakb.l(sb.toString());
            }
        }
        CopyOnWriteArrayList<com.google.android.gms.ads.internal.gmsg.zzv<? super ReferenceT>> copyOnWriteArrayList = this.f9855g.get(str);
        if (copyOnWriteArrayList != null) {
            Iterator<com.google.android.gms.ads.internal.gmsg.zzv<? super ReferenceT>> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                final com.google.android.gms.ads.internal.gmsg.zzv<? super ReferenceT> next = it.next();
                zzaoe.f8157a.execute(new Runnable(this, next, map) { // from class: com.google.android.gms.internal.ads.tj

                    /* renamed from: g, reason: collision with root package name */
                    private final zzus f7170g;

                    /* renamed from: h, reason: collision with root package name */
                    private final com.google.android.gms.ads.internal.gmsg.zzv f7171h;

                    /* renamed from: i, reason: collision with root package name */
                    private final Map f7172i;

                    {
                        this.f7170g = this;
                        this.f7171h = next;
                        this.f7172i = map;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        zzus zzusVar = this.f7170g;
                        this.f7171h.zza(zzusVar.G(), this.f7172i);
                    }
                });
            }
        }
    }

    public abstract ReferenceT G();

    public synchronized void H() {
        this.f9855g.clear();
    }

    public final boolean J(Uri uri) {
        if (!"gmsg".equalsIgnoreCase(uri.getScheme()) || !"mobileads.google.com".equalsIgnoreCase(uri.getHost())) {
            return false;
        }
        String path = uri.getPath();
        zzbv.f();
        I(path, zzakk.a0(uri));
        return true;
    }

    public final synchronized void O(String str, com.google.android.gms.ads.internal.gmsg.zzv<? super ReferenceT> zzvVar) {
        CopyOnWriteArrayList<com.google.android.gms.ads.internal.gmsg.zzv<? super ReferenceT>> copyOnWriteArrayList = this.f9855g.get(str);
        if (copyOnWriteArrayList == null) {
            return;
        }
        copyOnWriteArrayList.remove(zzvVar);
    }

    public final synchronized void Q1(String str, Predicate<com.google.android.gms.ads.internal.gmsg.zzv<? super ReferenceT>> predicate) {
        CopyOnWriteArrayList<com.google.android.gms.ads.internal.gmsg.zzv<? super ReferenceT>> copyOnWriteArrayList = this.f9855g.get(str);
        if (copyOnWriteArrayList == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            com.google.android.gms.ads.internal.gmsg.zzv<? super ReferenceT> zzvVar = (com.google.android.gms.ads.internal.gmsg.zzv) it.next();
            if (predicate.apply(zzvVar)) {
                arrayList.add(zzvVar);
            }
        }
        copyOnWriteArrayList.removeAll(arrayList);
    }

    public final synchronized void T(String str, com.google.android.gms.ads.internal.gmsg.zzv<? super ReferenceT> zzvVar) {
        CopyOnWriteArrayList<com.google.android.gms.ads.internal.gmsg.zzv<? super ReferenceT>> copyOnWriteArrayList = this.f9855g.get(str);
        if (copyOnWriteArrayList == null) {
            copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            this.f9855g.put(str, copyOnWriteArrayList);
        }
        copyOnWriteArrayList.add(zzvVar);
    }
}

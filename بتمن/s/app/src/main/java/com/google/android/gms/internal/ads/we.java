package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
final class we implements ji {

    /* renamed from: a, reason: collision with root package name */
    private final Map<String, List<zzr<?>>> f7297a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    private final zzd f7298b;

    we(zzd zzdVar) {
        this.f7298b = zzdVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized boolean d(zzr<?> zzrVar) {
        String strF = zzrVar.f();
        if (!this.f7297a.containsKey(strF)) {
            this.f7297a.put(strF, null);
            zzrVar.o(this);
            if (zzaf.f7672b) {
                zzaf.a("new request, sending to network %s", strF);
            }
            return false;
        }
        List<zzr<?>> arrayList = this.f7297a.get(strF);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        zzrVar.s("waiting-for-response");
        arrayList.add(zzrVar);
        this.f7297a.put(strF, arrayList);
        if (zzaf.f7672b) {
            zzaf.a("Request for cacheKey=%s is in flight, putting on hold.", strF);
        }
        return true;
    }

    @Override // com.google.android.gms.internal.ads.ji
    public final synchronized void a(zzr<?> zzrVar) {
        String strF = zzrVar.f();
        List<zzr<?>> listRemove = this.f7297a.remove(strF);
        if (listRemove != null && !listRemove.isEmpty()) {
            if (zzaf.f7672b) {
                zzaf.c("%d waiting requests for cacheKey=%s; resend to network", Integer.valueOf(listRemove.size()), strF);
            }
            zzr<?> zzrVarRemove = listRemove.remove(0);
            this.f7297a.put(strF, listRemove);
            zzrVarRemove.o(this);
            try {
                this.f7298b.f8893h.put(zzrVarRemove);
            } catch (InterruptedException e8) {
                zzaf.b("Couldn't add request to queue. %s", e8.toString());
                Thread.currentThread().interrupt();
                this.f7298b.b();
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.ji
    public final void b(zzr<?> zzrVar, zzx<?> zzxVar) {
        List<zzr<?>> listRemove;
        zzc zzcVar = zzxVar.f9939b;
        if (zzcVar == null || zzcVar.a()) {
            a(zzrVar);
            return;
        }
        String strF = zzrVar.f();
        synchronized (this) {
            listRemove = this.f7297a.remove(strF);
        }
        if (listRemove != null) {
            if (zzaf.f7672b) {
                zzaf.c("Releasing %d waiting requests for cacheKey=%s.", Integer.valueOf(listRemove.size()), strF);
            }
            Iterator<zzr<?>> it = listRemove.iterator();
            while (it.hasNext()) {
                this.f7298b.f8895j.b(it.next(), zzxVar);
            }
        }
    }
}

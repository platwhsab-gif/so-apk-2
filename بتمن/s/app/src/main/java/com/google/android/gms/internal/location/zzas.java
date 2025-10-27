package com.google.android.gms.internal.location;

import android.content.ContentProviderClient;
import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.common.api.internal.ListenerHolder;
import com.google.android.gms.location.LocationCallback;
import com.google.android.gms.location.LocationListener;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class zzas {

    /* renamed from: a, reason: collision with root package name */
    private final zzbj<zzao> f10142a;

    /* renamed from: b, reason: collision with root package name */
    private final Context f10143b;

    /* renamed from: c, reason: collision with root package name */
    private ContentProviderClient f10144c = null;

    /* renamed from: d, reason: collision with root package name */
    private boolean f10145d = false;

    /* renamed from: e, reason: collision with root package name */
    private final Map<ListenerHolder.ListenerKey<LocationListener>, e> f10146e = new HashMap();

    /* renamed from: f, reason: collision with root package name */
    private final Map<ListenerHolder.ListenerKey<Object>, d> f10147f = new HashMap();

    /* renamed from: g, reason: collision with root package name */
    private final Map<ListenerHolder.ListenerKey<LocationCallback>, a> f10148g = new HashMap();

    public zzas(Context context, zzbj<zzao> zzbjVar) {
        this.f10143b = context;
        this.f10142a = zzbjVar;
    }

    public final void a() throws RemoteException {
        synchronized (this.f10146e) {
            for (e eVar : this.f10146e.values()) {
                if (eVar != null) {
                    ((zzao) this.f10142a.b()).X5(zzbf.t(eVar, null));
                }
            }
            this.f10146e.clear();
        }
        synchronized (this.f10148g) {
            for (a aVar : this.f10148g.values()) {
                if (aVar != null) {
                    ((zzao) this.f10142a.b()).X5(zzbf.r(aVar, null));
                }
            }
            this.f10148g.clear();
        }
        synchronized (this.f10147f) {
            for (d dVar : this.f10147f.values()) {
                if (dVar != null) {
                    ((zzao) this.f10142a.b()).g4(new zzo(2, null, dVar.asBinder(), null));
                }
            }
            this.f10147f.clear();
        }
    }

    public final void b(boolean z8) throws RemoteException {
        this.f10142a.a();
        ((zzao) this.f10142a.b()).E5(z8);
        this.f10145d = z8;
    }

    public final void c() throws RemoteException {
        if (this.f10145d) {
            b(false);
        }
    }
}

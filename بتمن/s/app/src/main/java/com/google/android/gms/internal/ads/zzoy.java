package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.view.View;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

@zzadh
/* loaded from: classes.dex */
public final class zzoy extends zzpd {

    /* renamed from: o, reason: collision with root package name */
    private zzxz f9713o;

    /* renamed from: p, reason: collision with root package name */
    private zzyc f9714p;

    /* renamed from: q, reason: collision with root package name */
    private zzyf f9715q;

    /* renamed from: r, reason: collision with root package name */
    private final zzpa f9716r;

    /* renamed from: s, reason: collision with root package name */
    private zzoz f9717s;

    /* renamed from: t, reason: collision with root package name */
    private boolean f9718t;

    /* renamed from: u, reason: collision with root package name */
    private Object f9719u;

    private zzoy(Context context, zzpa zzpaVar, zzci zzciVar, zzpb zzpbVar) {
        super(context, zzpaVar, null, zzciVar, null, zzpbVar, null, null);
        this.f9718t = false;
        this.f9719u = new Object();
        this.f9716r = zzpaVar;
    }

    public zzoy(Context context, zzpa zzpaVar, zzci zzciVar, zzxz zzxzVar, zzpb zzpbVar) {
        this(context, zzpaVar, zzciVar, zzpbVar);
        this.f9713o = zzxzVar;
    }

    public zzoy(Context context, zzpa zzpaVar, zzci zzciVar, zzyc zzycVar, zzpb zzpbVar) {
        this(context, zzpaVar, zzciVar, zzpbVar);
        this.f9714p = zzycVar;
    }

    public zzoy(Context context, zzpa zzpaVar, zzci zzciVar, zzyf zzyfVar, zzpb zzpbVar) {
        this(context, zzpaVar, zzciVar, zzpbVar);
        this.f9715q = zzyfVar;
    }

    private static HashMap<String, View> u(Map<String, WeakReference<View>> map) {
        HashMap<String, View> map2 = new HashMap<>();
        if (map == null) {
            return map2;
        }
        synchronized (map) {
            for (Map.Entry<String, WeakReference<View>> entry : map.entrySet()) {
                View view = entry.getValue().get();
                if (view != null) {
                    map2.put(entry.getKey(), view);
                }
            }
        }
        return map2;
    }

    @Override // com.google.android.gms.internal.ads.zzpd, com.google.android.gms.internal.ads.zzoz
    public final void E0() {
        zzoz zzozVar = this.f9717s;
        if (zzozVar != null) {
            zzozVar.E0();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzpd, com.google.android.gms.internal.ads.zzoz
    public final void F0(View view, Map<String, WeakReference<View>> map, Bundle bundle, View view2) {
        zzpa zzpaVar;
        Preconditions.f("performClick must be called on the main UI thread.");
        synchronized (this.f9719u) {
            zzoz zzozVar = this.f9717s;
            if (zzozVar != null) {
                zzozVar.F0(view, map, bundle, view2);
                this.f9716r.i();
            } else {
                try {
                    zzyf zzyfVar = this.f9715q;
                    if (zzyfVar == null || zzyfVar.Y()) {
                        zzxz zzxzVar = this.f9713o;
                        if (zzxzVar == null || zzxzVar.Y()) {
                            zzyc zzycVar = this.f9714p;
                            if (zzycVar != null && !zzycVar.Y()) {
                                this.f9714p.R(ObjectWrapper.Z(view));
                                zzpaVar = this.f9716r;
                            }
                        } else {
                            this.f9713o.R(ObjectWrapper.Z(view));
                            zzpaVar = this.f9716r;
                        }
                    } else {
                        this.f9715q.R(ObjectWrapper.Z(view));
                        zzpaVar = this.f9716r;
                    }
                    zzpaVar.i();
                } catch (RemoteException e8) {
                    zzane.e("Failed to call performClick", e8);
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzpd, com.google.android.gms.internal.ads.zzoz
    public final void G0(View view, Map<String, WeakReference<View>> map) {
        synchronized (this.f9719u) {
            try {
                zzyf zzyfVar = this.f9715q;
                if (zzyfVar != null) {
                    zzyfVar.a0(ObjectWrapper.Z(view));
                } else {
                    zzxz zzxzVar = this.f9713o;
                    if (zzxzVar != null) {
                        zzxzVar.a0(ObjectWrapper.Z(view));
                    } else {
                        zzyc zzycVar = this.f9714p;
                        if (zzycVar != null) {
                            zzycVar.a0(ObjectWrapper.Z(view));
                        }
                    }
                }
            } catch (RemoteException e8) {
                zzane.e("Failed to call untrackView", e8);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzpd, com.google.android.gms.internal.ads.zzoz
    public final void H0(View view) {
        synchronized (this.f9719u) {
            zzoz zzozVar = this.f9717s;
            if (zzozVar != null) {
                zzozVar.H0(view);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzpd, com.google.android.gms.internal.ads.zzoz
    public final void I0(View view, Map<String, WeakReference<View>> map) {
        zzpa zzpaVar;
        Preconditions.f("recordImpression must be called on the main UI thread.");
        synchronized (this.f9719u) {
            this.f9735j = true;
            zzoz zzozVar = this.f9717s;
            if (zzozVar != null) {
                zzozVar.I0(view, map);
                this.f9716r.e();
            } else {
                try {
                    zzyf zzyfVar = this.f9715q;
                    if (zzyfVar == null || zzyfVar.G()) {
                        zzxz zzxzVar = this.f9713o;
                        if (zzxzVar == null || zzxzVar.G()) {
                            zzyc zzycVar = this.f9714p;
                            if (zzycVar != null && !zzycVar.G()) {
                                this.f9714p.e();
                                zzpaVar = this.f9716r;
                            }
                        } else {
                            this.f9713o.e();
                            zzpaVar = this.f9716r;
                        }
                    } else {
                        this.f9715q.e();
                        zzpaVar = this.f9716r;
                    }
                    zzpaVar.e();
                } catch (RemoteException e8) {
                    zzane.e("Failed to call recordImpression", e8);
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzpd, com.google.android.gms.internal.ads.zzoz
    public final boolean K0() {
        synchronized (this.f9719u) {
            zzoz zzozVar = this.f9717s;
            if (zzozVar != null) {
                return zzozVar.K0();
            }
            return this.f9716r.y1();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0030, code lost:
    
        r4 = null;
     */
    @Override // com.google.android.gms.internal.ads.zzpd, com.google.android.gms.internal.ads.zzoz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.view.View M0(android.view.View.OnClickListener r3, boolean r4) {
        /*
            r2 = this;
            java.lang.Object r0 = r2.f9719u
            monitor-enter(r0)
            com.google.android.gms.internal.ads.zzoz r1 = r2.f9717s     // Catch: java.lang.Throwable -> L3c
            if (r1 == 0) goto Ld
            android.view.View r3 = r1.M0(r3, r4)     // Catch: java.lang.Throwable -> L3c
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L3c
            return r3
        Ld:
            r3 = 0
            com.google.android.gms.internal.ads.zzyf r4 = r2.f9715q     // Catch: android.os.RemoteException -> L29 java.lang.Throwable -> L3c
            if (r4 == 0) goto L17
            com.google.android.gms.dynamic.IObjectWrapper r4 = r4.b0()     // Catch: android.os.RemoteException -> L29 java.lang.Throwable -> L3c
            goto L30
        L17:
            com.google.android.gms.internal.ads.zzxz r4 = r2.f9713o     // Catch: android.os.RemoteException -> L29 java.lang.Throwable -> L3c
            if (r4 == 0) goto L20
            com.google.android.gms.dynamic.IObjectWrapper r4 = r4.b0()     // Catch: android.os.RemoteException -> L29 java.lang.Throwable -> L3c
            goto L30
        L20:
            com.google.android.gms.internal.ads.zzyc r4 = r2.f9714p     // Catch: android.os.RemoteException -> L29 java.lang.Throwable -> L3c
            if (r4 == 0) goto L2f
            com.google.android.gms.dynamic.IObjectWrapper r4 = r4.b0()     // Catch: android.os.RemoteException -> L29 java.lang.Throwable -> L3c
            goto L30
        L29:
            r4 = move-exception
            java.lang.String r1 = "Failed to call getAdChoicesContent"
            com.google.android.gms.internal.ads.zzane.e(r1, r4)     // Catch: java.lang.Throwable -> L3c
        L2f:
            r4 = r3
        L30:
            if (r4 == 0) goto L3a
            java.lang.Object r3 = com.google.android.gms.dynamic.ObjectWrapper.T(r4)     // Catch: java.lang.Throwable -> L3c
            android.view.View r3 = (android.view.View) r3     // Catch: java.lang.Throwable -> L3c
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L3c
            return r3
        L3a:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L3c
            return r3
        L3c:
            r3 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L3c
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzoy.M0(android.view.View$OnClickListener, boolean):android.view.View");
    }

    @Override // com.google.android.gms.internal.ads.zzpd, com.google.android.gms.internal.ads.zzoz
    public final void P0() {
        Preconditions.f("recordDownloadedImpression must be called on main UI thread.");
        synchronized (this.f9719u) {
            this.f9736k = true;
            zzoz zzozVar = this.f9717s;
            if (zzozVar != null) {
                zzozVar.P0();
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzpd, com.google.android.gms.internal.ads.zzoz
    public final void R0() {
    }

    @Override // com.google.android.gms.internal.ads.zzpd, com.google.android.gms.internal.ads.zzoz
    public final boolean S0() {
        synchronized (this.f9719u) {
            zzoz zzozVar = this.f9717s;
            if (zzozVar != null) {
                return zzozVar.S0();
            }
            return this.f9716r.X3();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzpd, com.google.android.gms.internal.ads.zzoz
    public final void V0() {
    }

    @Override // com.google.android.gms.internal.ads.zzpd
    public final void b(View view, Map<String, WeakReference<View>> map, Map<String, WeakReference<View>> map2, View.OnTouchListener onTouchListener, View.OnClickListener onClickListener) {
        synchronized (this.f9719u) {
            this.f9718t = true;
            HashMap<String, View> mapU = u(map);
            HashMap<String, View> mapU2 = u(map2);
            try {
                zzyf zzyfVar = this.f9715q;
                if (zzyfVar != null) {
                    zzyfVar.V(ObjectWrapper.Z(view), ObjectWrapper.Z(mapU), ObjectWrapper.Z(mapU2));
                } else {
                    zzxz zzxzVar = this.f9713o;
                    if (zzxzVar != null) {
                        zzxzVar.V(ObjectWrapper.Z(view), ObjectWrapper.Z(mapU), ObjectWrapper.Z(mapU2));
                        this.f9713o.M(ObjectWrapper.Z(view));
                    } else {
                        zzyc zzycVar = this.f9714p;
                        if (zzycVar != null) {
                            zzycVar.V(ObjectWrapper.Z(view), ObjectWrapper.Z(mapU), ObjectWrapper.Z(mapU2));
                            this.f9714p.M(ObjectWrapper.Z(view));
                        }
                    }
                }
            } catch (RemoteException e8) {
                zzane.e("Failed to call prepareAd", e8);
            }
            this.f9718t = false;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzpd, com.google.android.gms.internal.ads.zzoz
    public final void d0() {
        synchronized (this.f9719u) {
            zzoz zzozVar = this.f9717s;
            if (zzozVar != null) {
                zzozVar.d0();
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzpd
    public final zzaqw k() {
        return null;
    }

    public final void v(zzoz zzozVar) {
        synchronized (this.f9719u) {
            this.f9717s = zzozVar;
        }
    }

    public final boolean w() {
        boolean z8;
        synchronized (this.f9719u) {
            z8 = this.f9718t;
        }
        return z8;
    }

    @Override // com.google.android.gms.internal.ads.zzpd, com.google.android.gms.internal.ads.zzoz
    public final void w0(zzro zzroVar) {
        synchronized (this.f9719u) {
            zzoz zzozVar = this.f9717s;
            if (zzozVar != null) {
                zzozVar.w0(zzroVar);
            }
        }
    }

    public final zzoz x() {
        zzoz zzozVar;
        synchronized (this.f9719u) {
            zzozVar = this.f9717s;
        }
        return zzozVar;
    }

    @Override // com.google.android.gms.internal.ads.zzpd, com.google.android.gms.internal.ads.zzoz
    public final void x0() {
        zzoz zzozVar = this.f9717s;
        if (zzozVar != null) {
            zzozVar.x0();
        }
    }
}

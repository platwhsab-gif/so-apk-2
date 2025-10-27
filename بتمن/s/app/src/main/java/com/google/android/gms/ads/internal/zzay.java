package com.google.android.gms.ads.internal;

import android.content.Context;
import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.ads.zzadh;
import com.google.android.gms.internal.ads.zzagr;
import com.google.android.gms.internal.ads.zzaib;
import com.google.android.gms.internal.ads.zzald;
import com.google.android.gms.internal.ads.zzane;
import com.google.android.gms.internal.ads.zzang;
import com.google.android.gms.internal.ads.zzaoe;
import com.google.android.gms.internal.ads.zzkb;
import com.google.android.gms.internal.ads.zzlk;
import com.google.android.gms.internal.ads.zzna;
import com.google.android.gms.internal.ads.zznk;
import com.google.android.gms.internal.ads.zzwx;
import com.google.android.gms.internal.ads.zzwy;
import com.google.android.gms.internal.ads.zzxq;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

@zzadh
/* loaded from: classes.dex */
public final class zzay extends zzlk {

    /* renamed from: k, reason: collision with root package name */
    private static final Object f5257k = new Object();

    /* renamed from: l, reason: collision with root package name */
    private static zzay f5258l;

    /* renamed from: g, reason: collision with root package name */
    private final Context f5259g;

    /* renamed from: h, reason: collision with root package name */
    private final Object f5260h = new Object();

    /* renamed from: i, reason: collision with root package name */
    private boolean f5261i = false;

    /* renamed from: j, reason: collision with root package name */
    private zzang f5262j;

    @VisibleForTesting
    private zzay(Context context, zzang zzangVar) {
        this.f5259g = context;
        this.f5262j = zzangVar;
    }

    public static zzay m7(Context context, zzang zzangVar) {
        zzay zzayVar;
        synchronized (f5257k) {
            if (f5258l == null) {
                f5258l = new zzay(context.getApplicationContext(), zzangVar);
            }
            zzayVar = f5258l;
        }
        return zzayVar;
    }

    @Override // com.google.android.gms.internal.ads.zzlj
    public final void H0() {
        synchronized (f5257k) {
            if (this.f5261i) {
                zzane.i("Mobile ads is initialized already.");
                return;
            }
            this.f5261i = true;
            zznk.a(this.f5259g);
            zzbv.j().o(this.f5259g, this.f5262j);
            zzbv.l().c(this.f5259g);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzlj
    public final void H2(boolean z8) {
        zzbv.E().a(z8);
    }

    @Override // com.google.android.gms.internal.ads.zzlj
    public final boolean J3() {
        return zzbv.E().e();
    }

    @Override // com.google.android.gms.internal.ads.zzlj
    public final float Q2() {
        return zzbv.E().d();
    }

    @Override // com.google.android.gms.internal.ads.zzlj
    public final void T5(float f8) {
        zzbv.E().b(f8);
    }

    @Override // com.google.android.gms.internal.ads.zzlj
    public final void d1(IObjectWrapper iObjectWrapper, String str) {
        if (iObjectWrapper == null) {
            zzane.a("Wrapped context is null. Failed to open debug menu.");
            return;
        }
        Context context = (Context) ObjectWrapper.T(iObjectWrapper);
        if (context == null) {
            zzane.a("Context is null. Failed to open debug menu.");
            return;
        }
        zzald zzaldVar = new zzald(context);
        zzaldVar.a(str);
        zzaldVar.h(this.f5262j.f8152g);
        zzaldVar.b();
    }

    @Override // com.google.android.gms.internal.ads.zzlj
    public final void j1(String str) {
        zznk.a(this.f5259g);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (((Boolean) zzkb.g().c(zznk.f9554s3)).booleanValue()) {
            zzbv.n().a(this.f5259g, this.f5262j, str, null);
        }
    }

    final /* synthetic */ void n7(Runnable runnable) {
        Context context = this.f5259g;
        Preconditions.f("Adapters must be initialized on the main thread.");
        Map<String, zzwy> mapE = zzbv.j().z().l0().e();
        if (mapE == null || mapE.isEmpty()) {
            return;
        }
        if (runnable != null) {
            try {
                runnable.run();
            } catch (Throwable th) {
                zzane.e("Could not initialize rewarded ads.", th);
                return;
            }
        }
        zzagr zzagrVarW7 = zzagr.W7();
        if (zzagrVarW7 != null) {
            Collection<zzwy> collectionValues = mapE.values();
            HashMap map = new HashMap();
            IObjectWrapper iObjectWrapperZ = ObjectWrapper.Z(context);
            Iterator<zzwy> it = collectionValues.iterator();
            while (it.hasNext()) {
                for (zzwx zzwxVar : it.next().f9918a) {
                    String str = zzwxVar.f9907k;
                    for (String str2 : zzwxVar.f9899c) {
                        if (!map.containsKey(str2)) {
                            map.put(str2, new ArrayList());
                        }
                        if (str != null) {
                            ((Collection) map.get(str2)).add(str);
                        }
                    }
                }
            }
            for (Map.Entry entry : map.entrySet()) {
                String str3 = (String) entry.getKey();
                try {
                    zzaib zzaibVarV7 = zzagrVarW7.V7(str3);
                    if (zzaibVarV7 != null) {
                        zzxq zzxqVarA = zzaibVarV7.a();
                        if (!zzxqVarA.isInitialized() && zzxqVarA.q1()) {
                            zzxqVarA.J4(iObjectWrapperZ, zzaibVarV7.b(), (List) entry.getValue());
                            String strValueOf = String.valueOf(str3);
                            zzane.f(strValueOf.length() != 0 ? "Initialized rewarded video mediation adapter ".concat(strValueOf) : new String("Initialized rewarded video mediation adapter "));
                        }
                    }
                } catch (Throwable th2) {
                    StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 56);
                    sb.append("Failed to initialize rewarded video mediation adapter \"");
                    sb.append(str3);
                    sb.append("\"");
                    zzane.e(sb.toString(), th2);
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzlj
    public final void q4(String str, IObjectWrapper iObjectWrapper) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        zznk.a(this.f5259g);
        boolean zBooleanValue = ((Boolean) zzkb.g().c(zznk.f9554s3)).booleanValue();
        zzna<Boolean> zznaVar = zznk.f9462d1;
        boolean zBooleanValue2 = zBooleanValue | ((Boolean) zzkb.g().c(zznaVar)).booleanValue();
        Runnable runnable = null;
        if (((Boolean) zzkb.g().c(zznaVar)).booleanValue()) {
            zBooleanValue2 = true;
            final Runnable runnable2 = (Runnable) ObjectWrapper.T(iObjectWrapper);
            runnable = new Runnable(this, runnable2) { // from class: com.google.android.gms.ads.internal.o

                /* renamed from: g, reason: collision with root package name */
                private final zzay f5075g;

                /* renamed from: h, reason: collision with root package name */
                private final Runnable f5076h;

                {
                    this.f5075g = this;
                    this.f5076h = runnable2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    final zzay zzayVar = this.f5075g;
                    final Runnable runnable3 = this.f5076h;
                    zzaoe.f8157a.execute(new Runnable(zzayVar, runnable3) { // from class: com.google.android.gms.ads.internal.q

                        /* renamed from: g, reason: collision with root package name */
                        private final zzay f5150g;

                        /* renamed from: h, reason: collision with root package name */
                        private final Runnable f5151h;

                        {
                            this.f5150g = zzayVar;
                            this.f5151h = runnable3;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f5150g.n7(this.f5151h);
                        }
                    });
                }
            };
        }
        if (zBooleanValue2) {
            zzbv.n().a(this.f5259g, this.f5262j, str, runnable);
        }
    }
}

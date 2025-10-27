package com.google.android.gms.internal.ads;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import com.google.android.gms.ads.internal.gmsg.zzf;
import com.google.android.gms.ads.internal.zzbv;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

@zzadh
/* loaded from: classes.dex */
public final class zzace {

    /* renamed from: b, reason: collision with root package name */
    private final Context f7520b;

    /* renamed from: c, reason: collision with root package name */
    private final zzci f7521c;

    /* renamed from: d, reason: collision with root package name */
    private final zzaji f7522d;

    /* renamed from: e, reason: collision with root package name */
    private final zznx f7523e;

    /* renamed from: f, reason: collision with root package name */
    private final com.google.android.gms.ads.internal.zzbc f7524f;

    /* renamed from: g, reason: collision with root package name */
    private ViewTreeObserver.OnGlobalLayoutListener f7525g;

    /* renamed from: h, reason: collision with root package name */
    private ViewTreeObserver.OnScrollChangedListener f7526h;

    /* renamed from: i, reason: collision with root package name */
    private final DisplayMetrics f7527i;

    /* renamed from: a, reason: collision with root package name */
    private final Object f7519a = new Object();

    /* renamed from: k, reason: collision with root package name */
    private int f7529k = -1;

    /* renamed from: l, reason: collision with root package name */
    private int f7530l = -1;

    /* renamed from: j, reason: collision with root package name */
    private zzamj f7528j = new zzamj(200);

    public zzace(Context context, zzci zzciVar, zzaji zzajiVar, zznx zznxVar, com.google.android.gms.ads.internal.zzbc zzbcVar) {
        this.f7520b = context;
        this.f7521c = zzciVar;
        this.f7522d = zzajiVar;
        this.f7523e = zznxVar;
        this.f7524f = zzbcVar;
        zzbv.f();
        this.f7527i = zzakk.b((WindowManager) context.getSystemService("window"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d(WeakReference<zzaqw> weakReference, boolean z8) {
        zzaqw zzaqwVar;
        if (weakReference == null || (zzaqwVar = weakReference.get()) == null || zzaqwVar.getView() == null) {
            return;
        }
        if (!z8 || this.f7528j.a()) {
            int[] iArr = new int[2];
            zzaqwVar.getView().getLocationOnScreen(iArr);
            zzkb.b();
            int iK = zzamu.k(this.f7527i, iArr[0]);
            zzkb.b();
            int iK2 = zzamu.k(this.f7527i, iArr[1]);
            synchronized (this.f7519a) {
                if (this.f7529k != iK || this.f7530l != iK2) {
                    this.f7529k = iK;
                    this.f7530l = iK2;
                    zzaqwVar.y4().v(this.f7529k, this.f7530l, z8 ? false : true);
                }
            }
        }
    }

    final /* synthetic */ void c(zzaoj zzaojVar, zzaqw zzaqwVar, boolean z8) {
        this.f7524f.k8();
        zzaojVar.b(zzaqwVar);
    }

    final /* synthetic */ void e(final JSONObject jSONObject, final zzaoj zzaojVar) {
        try {
            zzbv.g();
            final zzaqw zzaqwVarB = zzarc.b(this.f7520b, zzasi.d(), "native-video", false, false, this.f7521c, this.f7522d.f7956a.f7596q, this.f7523e, null, this.f7524f.u0(), this.f7522d.f7964i);
            zzaqwVarB.a1(zzasi.e());
            this.f7524f.m8(zzaqwVarB);
            WeakReference weakReference = new WeakReference(zzaqwVarB);
            zzasc zzascVarY4 = zzaqwVarB.y4();
            if (this.f7525g == null) {
                this.f7525g = new x(this, weakReference);
            }
            ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = this.f7525g;
            if (this.f7526h == null) {
                this.f7526h = new y(this, weakReference);
            }
            zzascVarY4.z(onGlobalLayoutListener, this.f7526h);
            zzaqwVarB.T("/video", zzf.f5041m);
            zzaqwVarB.T("/videoMeta", zzf.f5042n);
            zzaqwVarB.T("/precache", new zzaql());
            zzaqwVarB.T("/delayPageLoaded", zzf.f5045q);
            zzaqwVarB.T("/instrument", zzf.f5043o);
            zzaqwVarB.T("/log", zzf.f5036h);
            zzaqwVarB.T("/videoClicked", zzf.f5037i);
            zzaqwVarB.T("/trackActiveViewUnit", new v(this));
            zzaqwVarB.T("/untrackActiveViewUnit", new w(this));
            zzaqwVarB.y4().p(new zzase(zzaqwVarB, jSONObject) { // from class: com.google.android.gms.internal.ads.t

                /* renamed from: a, reason: collision with root package name */
                private final zzaqw f7132a;

                /* renamed from: b, reason: collision with root package name */
                private final JSONObject f7133b;

                {
                    this.f7132a = zzaqwVarB;
                    this.f7133b = jSONObject;
                }

                @Override // com.google.android.gms.internal.ads.zzase
                public final void a() {
                    this.f7132a.q("google.afma.nativeAds.renderVideo", this.f7133b);
                }
            });
            zzaqwVarB.y4().w(new zzasd(this, zzaojVar, zzaqwVarB) { // from class: com.google.android.gms.internal.ads.u

                /* renamed from: a, reason: collision with root package name */
                private final zzace f7174a;

                /* renamed from: b, reason: collision with root package name */
                private final zzaoj f7175b;

                /* renamed from: c, reason: collision with root package name */
                private final zzaqw f7176c;

                {
                    this.f7174a = this;
                    this.f7175b = zzaojVar;
                    this.f7176c = zzaqwVarB;
                }

                @Override // com.google.android.gms.internal.ads.zzasd
                public final void a(boolean z8) {
                    this.f7174a.c(this.f7175b, this.f7176c, z8);
                }
            });
            zzaqwVarB.loadUrl((String) zzkb.g().c(zznk.S2));
        } catch (Exception e8) {
            zzane.e("Exception occurred while getting video view", e8);
            zzaojVar.b(null);
        }
    }
}

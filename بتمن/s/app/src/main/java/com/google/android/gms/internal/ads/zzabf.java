package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.zzbv;
import com.google.android.gms.common.internal.Preconditions;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

@zzadh
/* loaded from: classes.dex */
public abstract class zzabf implements zzalc<Void>, zzasd {

    /* renamed from: a, reason: collision with root package name */
    private final zzabm f7470a;

    /* renamed from: b, reason: collision with root package name */
    protected final Context f7471b;

    /* renamed from: c, reason: collision with root package name */
    protected final zzaqw f7472c;

    /* renamed from: d, reason: collision with root package name */
    private final zzaji f7473d;

    /* renamed from: e, reason: collision with root package name */
    protected zzaej f7474e;

    /* renamed from: f, reason: collision with root package name */
    private Runnable f7475f;

    /* renamed from: g, reason: collision with root package name */
    private final Object f7476g = new Object();

    /* renamed from: h, reason: collision with root package name */
    private AtomicBoolean f7477h = new AtomicBoolean(true);

    protected zzabf(Context context, zzaji zzajiVar, zzaqw zzaqwVar, zzabm zzabmVar) {
        this.f7471b = context;
        this.f7473d = zzajiVar;
        this.f7474e = zzajiVar.f7957b;
        this.f7472c = zzaqwVar;
        this.f7470a = zzabmVar;
    }

    @Override // com.google.android.gms.internal.ads.zzasd
    public final void a(boolean z8) {
        zzane.f("WebView finished loading.");
        if (this.f7477h.getAndSet(false)) {
            e(z8 ? -2 : 0);
            zzakk.f8052h.removeCallbacks(this.f7475f);
        }
    }

    protected abstract void c();

    @Override // com.google.android.gms.internal.ads.zzalc
    public void cancel() {
        if (this.f7477h.getAndSet(false)) {
            this.f7472c.stopLoading();
            zzbv.h();
            zzakq.o(this.f7472c);
            e(-1);
            zzakk.f8052h.removeCallbacks(this.f7475f);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzalc
    public final /* synthetic */ Void d() {
        Preconditions.f("Webview render task needs to be called on UI thread.");
        f fVar = new f(this);
        this.f7475f = fVar;
        zzakk.f8052h.postDelayed(fVar, ((Long) zzkb.g().c(zznk.f9529o2)).longValue());
        c();
        return null;
    }

    protected void e(int i8) {
        if (i8 != -2) {
            this.f7474e = new zzaej(i8, this.f7474e.f7648r);
        }
        this.f7472c.Z6();
        zzabm zzabmVar = this.f7470a;
        zzaji zzajiVar = this.f7473d;
        zzaef zzaefVar = zzajiVar.f7956a;
        zzjj zzjjVar = zzaefVar.f7587i;
        zzaqw zzaqwVar = this.f7472c;
        zzaej zzaejVar = this.f7474e;
        List<String> list = zzaejVar.f7641k;
        List<String> list2 = zzaejVar.f7643m;
        List<String> list3 = zzaejVar.f7647q;
        int i9 = zzaejVar.f7649s;
        long j8 = zzaejVar.f7648r;
        String str = zzaefVar.f7594o;
        boolean z8 = zzaejVar.f7645o;
        long j9 = zzaejVar.f7646p;
        zzjn zzjnVar = zzajiVar.f7959d;
        long j10 = zzaejVar.f7644n;
        long j11 = zzajiVar.f7961f;
        long j12 = zzaejVar.f7651u;
        String str2 = zzaejVar.f7652v;
        JSONObject jSONObject = zzajiVar.f7963h;
        zzaig zzaigVar = zzaejVar.J;
        List<String> list4 = zzaejVar.K;
        List<String> list5 = zzaejVar.L;
        boolean z9 = zzaejVar.M;
        zzael zzaelVar = zzaejVar.N;
        List<String> list6 = zzaejVar.Q;
        String str3 = zzaejVar.U;
        zzhs zzhsVar = zzajiVar.f7964i;
        zzaej zzaejVar2 = zzajiVar.f7957b;
        zzabmVar.i6(new zzajh(zzjjVar, zzaqwVar, list, i8, list2, list3, i9, j8, str, z8, null, null, null, null, null, j9, zzjnVar, j10, j11, j12, str2, jSONObject, null, zzaigVar, list4, list5, z9, zzaelVar, null, list6, str3, zzhsVar, zzaejVar2.Y, zzajiVar.f7965j, zzaejVar2.f7633a0, zzaejVar.f7634b0, zzaejVar2.f7635c0, zzaejVar2.f7636d0));
    }
}

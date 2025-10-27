package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.json.JSONObject;

@zzadh
/* loaded from: classes.dex */
public final class zzabt extends zzajx {

    /* renamed from: d, reason: collision with root package name */
    private final zzabm f7498d;

    /* renamed from: e, reason: collision with root package name */
    private final zzaej f7499e;

    /* renamed from: f, reason: collision with root package name */
    private final zzaji f7500f;

    /* renamed from: g, reason: collision with root package name */
    private final zzabv f7501g;

    /* renamed from: h, reason: collision with root package name */
    private final Object f7502h;

    /* renamed from: i, reason: collision with root package name */
    private Future<zzajh> f7503i;

    public zzabt(Context context, com.google.android.gms.ads.internal.zzbc zzbcVar, zzaji zzajiVar, zzci zzciVar, zzabm zzabmVar, zznx zznxVar) {
        this(zzajiVar, zzabmVar, new zzabv(context, zzbcVar, new zzalt(context), zzciVar, zzajiVar, zznxVar));
    }

    private zzabt(zzaji zzajiVar, zzabm zzabmVar, zzabv zzabvVar) {
        this.f7502h = new Object();
        this.f7500f = zzajiVar;
        this.f7499e = zzajiVar.f7957b;
        this.f7498d = zzabmVar;
        this.f7501g = zzabvVar;
    }

    @Override // com.google.android.gms.internal.ads.zzajx
    public final void f() {
        synchronized (this.f7502h) {
            Future<zzajh> future = this.f7503i;
            if (future != null) {
                future.cancel(true);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.zzajx
    public final void h() {
        int i8;
        zzanz zzanzVarA;
        zzajh zzajhVar = null;
        try {
            try {
                synchronized (this.f7502h) {
                    zzanzVarA = zzaki.a(this.f7501g);
                    this.f7503i = zzanzVarA;
                }
                zzajhVar = (zzajh) zzanzVarA.get(60000L, TimeUnit.MILLISECONDS);
                i8 = -2;
            } catch (InterruptedException | CancellationException | ExecutionException unused) {
                i8 = 0;
            }
        } catch (TimeoutException unused2) {
            zzane.i("Timed out waiting for native ad.");
            this.f7503i.cancel(true);
            i8 = 2;
        }
        if (zzajhVar == null) {
            zzaji zzajiVar = this.f7500f;
            zzaef zzaefVar = zzajiVar.f7956a;
            zzjj zzjjVar = zzaefVar.f7587i;
            zzaej zzaejVar = this.f7499e;
            int i9 = zzaejVar.f7649s;
            long j8 = zzaejVar.f7648r;
            String str = zzaefVar.f7594o;
            long j9 = zzaejVar.f7646p;
            zzjn zzjnVar = zzajiVar.f7959d;
            long j10 = zzaejVar.f7644n;
            long j11 = zzajiVar.f7961f;
            long j12 = zzaejVar.f7651u;
            String str2 = zzaejVar.f7652v;
            JSONObject jSONObject = zzajiVar.f7963h;
            zzaej zzaejVar2 = zzajiVar.f7957b;
            zzajhVar = new zzajh(zzjjVar, null, null, i8, null, null, i9, j8, str, false, null, null, null, null, null, j9, zzjnVar, j10, j11, j12, str2, jSONObject, null, null, null, null, zzaejVar2.M, zzaejVar2.N, null, null, zzaejVar.U, zzajiVar.f7964i, zzaejVar2.Y, false, zzaejVar2.f7633a0, null, zzaejVar2.f7635c0, zzaejVar2.f7636d0);
        }
        zzakk.f8052h.post(new k(this, zzajhVar));
    }
}

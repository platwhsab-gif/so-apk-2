package x5;

import android.content.Context;
import ir.tapsell.sdk.models.requestModels.userExtraInfo.AdInfo;

/* loaded from: classes.dex */
public class b {

    class a implements Runnable {

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ Context f18741g;

        a(Context context) {
            this.f18741g = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                AdInfo adInfoA = x5.a.a(this.f18741g);
                if (adInfoA == null || adInfoA.getAdvertisingId() == null) {
                    return;
                }
                ir.tapsell.sdk.c.G().h(adInfoA.getAdvertisingId(), this.f18741g);
                ir.tapsell.sdk.c.G().v(adInfoA.getLimitAdTrackingEnabled().booleanValue(), this.f18741g);
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: x5.b$b, reason: collision with other inner class name */
    class RunnableC0226b implements Runnable {

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ Context f18742g;

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ ir.tapsell.sdk.c f18743h;

        RunnableC0226b(Context context, ir.tapsell.sdk.c cVar) {
            this.f18742g = context;
            this.f18743h = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                AdInfo adInfoB = x5.a.b(this.f18742g);
                if (adInfoB.getAppSetId() != null && !adInfoB.getAppSetId().isEmpty()) {
                    this.f18743h.i(adInfoB.getAppSetId(), adInfoB.getAppSetScope());
                }
            } catch (Exception unused) {
            }
        }
    }

    public static void a(Context context) {
        if (ir.tapsell.sdk.c.G().b() == null || ir.tapsell.sdk.c.G().b().isEmpty()) {
            new Thread(new a(context)).start();
        }
    }

    public static void b(Context context) {
        ir.tapsell.sdk.c cVarG = ir.tapsell.sdk.c.G();
        if (cVarG.q() == null || cVarG.q().isEmpty() || cVarG.w() == 0) {
            new Thread(new RunnableC0226b(context, cVarG)).start();
        }
    }
}

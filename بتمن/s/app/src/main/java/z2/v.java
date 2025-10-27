package z2;

import android.util.Log;

/* loaded from: classes.dex */
final class v implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    private final /* synthetic */ s f19391g;

    /* renamed from: h, reason: collision with root package name */
    private final /* synthetic */ u f19392h;

    v(u uVar, s sVar) {
        this.f19392h = uVar;
        this.f19391g = sVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (Log.isLoggable("EnhancedIntentService", 3)) {
            Log.d("EnhancedIntentService", "bg processing of the intent starting now");
        }
        this.f19392h.f19390g.e(this.f19391g.f19384a);
        this.f19391g.a();
    }
}

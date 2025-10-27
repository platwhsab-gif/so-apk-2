package z2;

import android.content.Intent;

/* loaded from: classes.dex */
final class r implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    private final /* synthetic */ Intent f19381g;

    /* renamed from: h, reason: collision with root package name */
    private final /* synthetic */ Intent f19382h;

    /* renamed from: i, reason: collision with root package name */
    private final /* synthetic */ q f19383i;

    r(q qVar, Intent intent, Intent intent2) {
        this.f19383i = qVar;
        this.f19381g = intent;
        this.f19382h = intent2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f19383i.e(this.f19381g);
        this.f19383i.a(this.f19382h);
    }
}

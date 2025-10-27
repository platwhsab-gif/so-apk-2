package u;

import android.graphics.Typeface;
import android.os.Handler;
import u.e;
import u.f;

/* loaded from: classes.dex */
class a {

    /* renamed from: a, reason: collision with root package name */
    private final f.c f16664a;

    /* renamed from: b, reason: collision with root package name */
    private final Handler f16665b;

    /* renamed from: u.a$a, reason: collision with other inner class name */
    class RunnableC0203a implements Runnable {

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ f.c f16666g;

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ Typeface f16667h;

        RunnableC0203a(f.c cVar, Typeface typeface) {
            this.f16666g = cVar;
            this.f16667h = typeface;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f16666g.b(this.f16667h);
        }
    }

    class b implements Runnable {

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ f.c f16669g;

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ int f16670h;

        b(f.c cVar, int i8) {
            this.f16669g = cVar;
            this.f16670h = i8;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f16669g.a(this.f16670h);
        }
    }

    a(f.c cVar, Handler handler) {
        this.f16664a = cVar;
        this.f16665b = handler;
    }

    private void a(int i8) {
        this.f16665b.post(new b(this.f16664a, i8));
    }

    private void c(Typeface typeface) {
        this.f16665b.post(new RunnableC0203a(this.f16664a, typeface));
    }

    void b(e.C0204e c0204e) {
        if (c0204e.a()) {
            c(c0204e.f16693a);
        } else {
            a(c0204e.f16694b);
        }
    }
}

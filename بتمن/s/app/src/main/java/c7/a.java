package c7;

import android.os.Handler;
import android.os.Looper;
import b7.t1;
import b7.x0;
import java.util.concurrent.CancellationException;
import k6.r;
import kotlin.jvm.internal.e;
import kotlin.jvm.internal.i;
import n6.g;

/* loaded from: classes.dex */
public final class a extends b {
    private volatile a _immediate;

    /* renamed from: h, reason: collision with root package name */
    private final Handler f3183h;

    /* renamed from: i, reason: collision with root package name */
    private final String f3184i;

    /* renamed from: j, reason: collision with root package name */
    private final boolean f3185j;

    /* renamed from: k, reason: collision with root package name */
    private final a f3186k;

    public a(Handler handler, String str) {
        this(handler, str, false);
    }

    public /* synthetic */ a(Handler handler, String str, int i8, e eVar) {
        this(handler, (i8 & 2) != 0 ? null : str);
    }

    private a(Handler handler, String str, boolean z8) {
        super(null);
        this.f3183h = handler;
        this.f3184i = str;
        this.f3185j = z8;
        this._immediate = z8 ? this : null;
        a aVar = this._immediate;
        if (aVar == null) {
            aVar = new a(handler, str, true);
            this._immediate = aVar;
            r rVar = r.f14034a;
        }
        this.f3186k = aVar;
    }

    private final void W(g gVar, Runnable runnable) {
        t1.c(gVar, new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed"));
        x0.b().M(gVar, runnable);
    }

    @Override // b7.g0
    public void M(g gVar, Runnable runnable) {
        if (this.f3183h.post(runnable)) {
            return;
        }
        W(gVar, runnable);
    }

    @Override // b7.g0
    public boolean N(g gVar) {
        return (this.f3185j && i.a(Looper.myLooper(), this.f3183h.getLooper())) ? false : true;
    }

    @Override // b7.z1
    /* renamed from: X, reason: merged with bridge method [inline-methods] */
    public a U() {
        return this.f3186k;
    }

    public boolean equals(Object obj) {
        return (obj instanceof a) && ((a) obj).f3183h == this.f3183h;
    }

    public int hashCode() {
        return System.identityHashCode(this.f3183h);
    }

    @Override // b7.z1, b7.g0
    public String toString() {
        String strV = V();
        if (strV != null) {
            return strV;
        }
        String string = this.f3184i;
        if (string == null) {
            string = this.f3183h.toString();
        }
        return this.f3185j ? i.k(string, ".immediate") : string;
    }
}

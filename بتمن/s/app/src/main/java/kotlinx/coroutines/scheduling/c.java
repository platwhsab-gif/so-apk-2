package kotlinx.coroutines.scheduling;

import b7.g1;
import b7.s0;
import java.util.concurrent.RejectedExecutionException;

/* loaded from: classes.dex */
public class c extends g1 {

    /* renamed from: i, reason: collision with root package name */
    private final int f14151i;

    /* renamed from: j, reason: collision with root package name */
    private final int f14152j;

    /* renamed from: k, reason: collision with root package name */
    private final long f14153k;

    /* renamed from: l, reason: collision with root package name */
    private final String f14154l;

    /* renamed from: m, reason: collision with root package name */
    private a f14155m;

    public c(int i8, int i9, long j8, String str) {
        this.f14151i = i8;
        this.f14152j = i9;
        this.f14153k = j8;
        this.f14154l = str;
        this.f14155m = U();
    }

    public c(int i8, int i9, String str) {
        this(i8, i9, l.f14172e, str);
    }

    public /* synthetic */ c(int i8, int i9, String str, int i10, kotlin.jvm.internal.e eVar) {
        this((i10 & 1) != 0 ? l.f14170c : i8, (i10 & 2) != 0 ? l.f14171d : i9, (i10 & 4) != 0 ? "DefaultDispatcher" : str);
    }

    private final a U() {
        return new a(this.f14151i, this.f14152j, this.f14153k, this.f14154l);
    }

    @Override // b7.g0
    public void M(n6.g gVar, Runnable runnable) {
        try {
            a.o(this.f14155m, runnable, null, false, 6, null);
        } catch (RejectedExecutionException unused) {
            s0.f3022m.M(gVar, runnable);
        }
    }

    public final void V(Runnable runnable, j jVar, boolean z8) {
        try {
            this.f14155m.h(runnable, jVar, z8);
        } catch (RejectedExecutionException unused) {
            s0.f3022m.j0(this.f14155m.e(runnable, jVar));
        }
    }
}

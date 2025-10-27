package x2;

import java.util.Map;

/* loaded from: classes.dex */
final /* synthetic */ class p implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    private final Map.Entry f18720g;

    /* renamed from: h, reason: collision with root package name */
    private final y2.a f18721h;

    private p(Map.Entry entry, y2.a aVar) {
        this.f18720g = entry;
        this.f18721h = aVar;
    }

    public static Runnable a(Map.Entry entry, y2.a aVar) {
        return new p(entry, aVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        ((y2.b) this.f18720g.getKey()).a(this.f18721h);
    }
}

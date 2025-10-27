package x7;

/* loaded from: classes.dex */
public class h extends RuntimeException {

    /* renamed from: g, reason: collision with root package name */
    private final int f18786g;

    /* renamed from: h, reason: collision with root package name */
    private final String f18787h;

    /* renamed from: i, reason: collision with root package name */
    private final transient r<?> f18788i;

    public h(r<?> rVar) {
        super(a(rVar));
        this.f18786g = rVar.b();
        this.f18787h = rVar.f();
        this.f18788i = rVar;
    }

    private static String a(r<?> rVar) {
        w.b(rVar, "response == null");
        return "HTTP " + rVar.b() + " " + rVar.f();
    }
}

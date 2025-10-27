package x2;

/* loaded from: classes.dex */
final /* synthetic */ class r implements b3.a {

    /* renamed from: a, reason: collision with root package name */
    private final c f18725a;

    /* renamed from: b, reason: collision with root package name */
    private final b f18726b;

    private r(c cVar, b bVar) {
        this.f18725a = cVar;
        this.f18726b = bVar;
    }

    public static b3.a a(c cVar, b bVar) {
        return new r(cVar, bVar);
    }

    @Override // b3.a
    public final Object get() {
        return this.f18725a.a(this.f18726b);
    }
}

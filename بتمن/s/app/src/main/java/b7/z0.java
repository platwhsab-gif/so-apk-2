package b7;

/* loaded from: classes.dex */
final class z0 implements k1 {

    /* renamed from: g, reason: collision with root package name */
    private final boolean f3062g;

    public z0(boolean z8) {
        this.f3062g = z8;
    }

    @Override // b7.k1
    public boolean b() {
        return this.f3062g;
    }

    @Override // b7.k1
    public a2 e() {
        return null;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Empty{");
        sb.append(b() ? "Active" : "New");
        sb.append('}');
        return sb.toString();
    }
}

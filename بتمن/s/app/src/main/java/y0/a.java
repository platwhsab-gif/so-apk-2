package y0;

/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: g, reason: collision with root package name */
    private int f18962g;

    public final void j(int i8) {
        this.f18962g = i8 | this.f18962g;
    }

    public void k() {
        this.f18962g = 0;
    }

    public final void m(int i8) {
        this.f18962g = (i8 ^ (-1)) & this.f18962g;
    }

    protected final boolean n(int i8) {
        return (this.f18962g & i8) == i8;
    }

    public final boolean o() {
        return n(268435456);
    }

    public final boolean p() {
        return n(Integer.MIN_VALUE);
    }

    public final boolean q() {
        return n(4);
    }

    public final boolean r() {
        return n(134217728);
    }

    public final boolean s() {
        return n(1);
    }

    public final void t(int i8) {
        this.f18962g = i8;
    }
}

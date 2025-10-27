package v0;

/* loaded from: classes.dex */
public final class p1 extends RuntimeException {

    /* renamed from: g, reason: collision with root package name */
    public final int f17506g;

    public p1(int i8) {
        super(a(i8));
        this.f17506g = i8;
    }

    private static String a(int i8) {
        return i8 != 1 ? i8 != 2 ? i8 != 3 ? "Undefined timeout." : "Detaching surface timed out." : "Setting foreground mode timed out." : "Player release timed out.";
    }
}

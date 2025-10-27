package o0;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: c, reason: collision with root package name */
    public static final a f15131c = new a(false, 1.0f);

    /* renamed from: a, reason: collision with root package name */
    private final boolean f15132a;

    /* renamed from: b, reason: collision with root package name */
    private final float f15133b;

    a(boolean z8, float f8) {
        this.f15132a = z8;
        this.f15133b = f8;
    }

    public boolean a() {
        return this.f15133b < 0.15f && !this.f15132a;
    }

    public boolean b() {
        return this.f15132a;
    }
}

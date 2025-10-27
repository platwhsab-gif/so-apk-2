package v0;

import java.io.IOException;

/* loaded from: classes.dex */
public class m2 extends IOException {

    /* renamed from: g, reason: collision with root package name */
    public final boolean f17421g;

    /* renamed from: h, reason: collision with root package name */
    public final int f17422h;

    protected m2(String str, Throwable th, boolean z8, int i8) {
        super(str, th);
        this.f17421g = z8;
        this.f17422h = i8;
    }

    public static m2 a(String str, Throwable th) {
        return new m2(str, th, true, 1);
    }

    public static m2 b(String str, Throwable th) {
        return new m2(str, th, true, 0);
    }

    public static m2 c(String str, Throwable th) {
        return new m2(str, th, true, 4);
    }

    public static m2 d(String str) {
        return new m2(str, null, false, 1);
    }
}

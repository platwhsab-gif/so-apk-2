package h6;

import java.io.File;

/* loaded from: classes.dex */
public class g extends e {

    /* renamed from: b, reason: collision with root package name */
    private final int f12027b;

    public g(int i8) {
        if (i8 <= 0) {
            throw new IllegalArgumentException("Max count must be positive number!");
        }
        this.f12027b = i8;
    }

    @Override // h6.e
    protected boolean d(File file, long j8, int i8) {
        return i8 <= this.f12027b;
    }
}

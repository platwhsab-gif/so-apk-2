package h6;

import java.io.File;

/* loaded from: classes.dex */
public class h extends e {

    /* renamed from: b, reason: collision with root package name */
    private final long f12028b;

    public h(long j8) {
        if (j8 <= 0) {
            throw new IllegalArgumentException("Max size must be positive number!");
        }
        this.f12028b = j8;
    }

    @Override // h6.e
    protected boolean d(File file, long j8, int i8) {
        return j8 <= this.f12028b;
    }
}

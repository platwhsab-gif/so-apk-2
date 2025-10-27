package n7;

import java.io.IOException;

/* loaded from: classes.dex */
public final class e extends RuntimeException {

    /* renamed from: g, reason: collision with root package name */
    private IOException f15072g;

    /* renamed from: h, reason: collision with root package name */
    private IOException f15073h;

    public e(IOException iOException) {
        super(iOException);
        this.f15072g = iOException;
        this.f15073h = iOException;
    }

    public void a(IOException iOException) {
        l7.c.a(this.f15072g, iOException);
        this.f15073h = iOException;
    }

    public IOException b() {
        return this.f15072g;
    }

    public IOException c() {
        return this.f15073h;
    }
}

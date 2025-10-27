package o2;

import java.io.FileNotFoundException;
import java.io.IOException;
import o2.h0;
import o2.i0;
import v0.m2;

/* loaded from: classes.dex */
public class y implements h0 {

    /* renamed from: a, reason: collision with root package name */
    private final int f15358a;

    public y() {
        this(-1);
    }

    public y(int i8) {
        this.f15358a = i8;
    }

    @Override // o2.h0
    public long a(h0.c cVar) {
        IOException iOException = cVar.f15186c;
        if ((iOException instanceof m2) || (iOException instanceof FileNotFoundException) || (iOException instanceof a0) || (iOException instanceof i0.h) || m.a(iOException)) {
            return -9223372036854775807L;
        }
        return Math.min((cVar.f15187d - 1) * 1000, 5000);
    }

    @Override // o2.h0
    public /* synthetic */ void b(long j8) {
        g0.a(this, j8);
    }

    @Override // o2.h0
    public int c(int i8) {
        int i9 = this.f15358a;
        return i9 == -1 ? i8 == 7 ? 6 : 3 : i9;
    }

    @Override // o2.h0
    public h0.b d(h0.a aVar, h0.c cVar) {
        if (!e(cVar.f15186c)) {
            return null;
        }
        if (aVar.a(1)) {
            return new h0.b(1, 300000L);
        }
        if (aVar.a(2)) {
            return new h0.b(2, 60000L);
        }
        return null;
    }

    protected boolean e(IOException iOException) {
        if (!(iOException instanceof d0)) {
            return false;
        }
        int i8 = ((d0) iOException).f15152j;
        return i8 == 403 || i8 == 404 || i8 == 410 || i8 == 416 || i8 == 500 || i8 == 503;
    }
}

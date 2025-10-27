package d2;

import java.util.List;

/* loaded from: classes.dex */
public abstract class m extends y0.h implements h {

    /* renamed from: j, reason: collision with root package name */
    private h f11180j;

    /* renamed from: k, reason: collision with root package name */
    private long f11181k;

    @Override // d2.h
    public int a(long j8) {
        return ((h) p2.a.e(this.f11180j)).a(j8 - this.f11181k);
    }

    @Override // d2.h
    public long c(int i8) {
        return ((h) p2.a.e(this.f11180j)).c(i8) + this.f11181k;
    }

    @Override // d2.h
    public List<b> f(long j8) {
        return ((h) p2.a.e(this.f11180j)).f(j8 - this.f11181k);
    }

    @Override // d2.h
    public int h() {
        return ((h) p2.a.e(this.f11180j)).h();
    }

    @Override // y0.a
    public void k() {
        super.k();
        this.f11180j = null;
    }

    public void v(long j8, h hVar, long j9) {
        this.f18996h = j8;
        this.f11180j = hVar;
        if (j9 != Long.MAX_VALUE) {
            j8 = j9;
        }
        this.f11181k = j8;
    }
}

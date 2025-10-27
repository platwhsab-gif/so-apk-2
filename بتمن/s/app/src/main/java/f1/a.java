package f1;

import a1.b0;
import a1.l;
import a1.m;
import a1.n;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.mp4.MotionPhotoMetadata;
import i1.k;
import java.io.IOException;
import p2.a0;
import v0.r1;

/* loaded from: classes.dex */
public final class a implements l {

    /* renamed from: b, reason: collision with root package name */
    private n f11472b;

    /* renamed from: c, reason: collision with root package name */
    private int f11473c;

    /* renamed from: d, reason: collision with root package name */
    private int f11474d;

    /* renamed from: e, reason: collision with root package name */
    private int f11475e;

    /* renamed from: g, reason: collision with root package name */
    private MotionPhotoMetadata f11477g;

    /* renamed from: h, reason: collision with root package name */
    private m f11478h;

    /* renamed from: i, reason: collision with root package name */
    private c f11479i;

    /* renamed from: j, reason: collision with root package name */
    private k f11480j;

    /* renamed from: a, reason: collision with root package name */
    private final a0 f11471a = new a0(6);

    /* renamed from: f, reason: collision with root package name */
    private long f11476f = -1;

    private void b(m mVar) throws IOException {
        this.f11471a.K(2);
        mVar.n(this.f11471a.d(), 0, 2);
        mVar.f(this.f11471a.I() - 2);
    }

    private void e() {
        i(new Metadata.Entry[0]);
        ((n) p2.a.e(this.f11472b)).o();
        this.f11472b.j(new b0.b(-9223372036854775807L));
        this.f11473c = 6;
    }

    private static MotionPhotoMetadata g(String str, long j8) throws IOException {
        b bVarA;
        if (j8 == -1 || (bVarA = e.a(str)) == null) {
            return null;
        }
        return bVarA.a(j8);
    }

    private void i(Metadata.Entry... entryArr) {
        ((n) p2.a.e(this.f11472b)).d(1024, 4).b(new r1.b().K("image/jpeg").X(new Metadata(entryArr)).E());
    }

    private int j(m mVar) throws IOException {
        this.f11471a.K(2);
        mVar.n(this.f11471a.d(), 0, 2);
        return this.f11471a.I();
    }

    private void k(m mVar) throws IOException {
        int i8;
        this.f11471a.K(2);
        mVar.readFully(this.f11471a.d(), 0, 2);
        int I = this.f11471a.I();
        this.f11474d = I;
        if (I == 65498) {
            if (this.f11476f == -1) {
                e();
                return;
            }
            i8 = 4;
        } else if ((I >= 65488 && I <= 65497) || I == 65281) {
            return;
        } else {
            i8 = 1;
        }
        this.f11473c = i8;
    }

    private void l(m mVar) throws IOException {
        String strW;
        if (this.f11474d == 65505) {
            a0 a0Var = new a0(this.f11475e);
            mVar.readFully(a0Var.d(), 0, this.f11475e);
            if (this.f11477g == null && "http://ns.adobe.com/xap/1.0/".equals(a0Var.w()) && (strW = a0Var.w()) != null) {
                MotionPhotoMetadata motionPhotoMetadataG = g(strW, mVar.a());
                this.f11477g = motionPhotoMetadataG;
                if (motionPhotoMetadataG != null) {
                    this.f11476f = motionPhotoMetadataG.f4625j;
                }
            }
        } else {
            mVar.l(this.f11475e);
        }
        this.f11473c = 0;
    }

    private void m(m mVar) throws IOException {
        this.f11471a.K(2);
        mVar.readFully(this.f11471a.d(), 0, 2);
        this.f11475e = this.f11471a.I() - 2;
        this.f11473c = 2;
    }

    private void n(m mVar) throws IOException {
        if (mVar.d(this.f11471a.d(), 0, 1, true)) {
            mVar.k();
            if (this.f11480j == null) {
                this.f11480j = new k();
            }
            c cVar = new c(mVar, this.f11476f);
            this.f11479i = cVar;
            if (this.f11480j.h(cVar)) {
                this.f11480j.d(new d(this.f11476f, (n) p2.a.e(this.f11472b)));
                o();
                return;
            }
        }
        e();
    }

    private void o() {
        i((Metadata.Entry) p2.a.e(this.f11477g));
        this.f11473c = 5;
    }

    @Override // a1.l
    public void a() {
        k kVar = this.f11480j;
        if (kVar != null) {
            kVar.a();
        }
    }

    @Override // a1.l
    public void c(long j8, long j9) {
        if (j8 == 0) {
            this.f11473c = 0;
            this.f11480j = null;
        } else if (this.f11473c == 5) {
            ((k) p2.a.e(this.f11480j)).c(j8, j9);
        }
    }

    @Override // a1.l
    public void d(n nVar) {
        this.f11472b = nVar;
    }

    @Override // a1.l
    public int f(m mVar, a1.a0 a0Var) throws IOException {
        int i8 = this.f11473c;
        if (i8 == 0) {
            k(mVar);
            return 0;
        }
        if (i8 == 1) {
            m(mVar);
            return 0;
        }
        if (i8 == 2) {
            l(mVar);
            return 0;
        }
        if (i8 == 4) {
            long position = mVar.getPosition();
            long j8 = this.f11476f;
            if (position != j8) {
                a0Var.f96a = j8;
                return 1;
            }
            n(mVar);
            return 0;
        }
        if (i8 != 5) {
            if (i8 == 6) {
                return -1;
            }
            throw new IllegalStateException();
        }
        if (this.f11479i == null || mVar != this.f11478h) {
            this.f11478h = mVar;
            this.f11479i = new c(mVar, this.f11476f);
        }
        int iF = ((k) p2.a.e(this.f11480j)).f(this.f11479i, a0Var);
        if (iF == 1) {
            a0Var.f96a += this.f11476f;
        }
        return iF;
    }

    @Override // a1.l
    public boolean h(m mVar) throws IOException {
        if (j(mVar) != 65496) {
            return false;
        }
        int iJ = j(mVar);
        this.f11474d = iJ;
        if (iJ == 65504) {
            b(mVar);
            this.f11474d = j(mVar);
        }
        if (this.f11474d != 65505) {
            return false;
        }
        mVar.f(2);
        this.f11471a.K(6);
        mVar.n(this.f11471a.d(), 0, 6);
        return this.f11471a.E() == 1165519206 && this.f11471a.I() == 0;
    }
}

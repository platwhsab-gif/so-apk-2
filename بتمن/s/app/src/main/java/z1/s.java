package z1;

import a1.b0;
import a1.e0;
import android.text.TextUtils;
import java.io.IOException;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p2.a0;
import p2.i0;
import v0.m2;
import v0.r1;

/* loaded from: classes.dex */
public final class s implements a1.l {

    /* renamed from: g, reason: collision with root package name */
    private static final Pattern f19340g = Pattern.compile("LOCAL:([^,]+)");

    /* renamed from: h, reason: collision with root package name */
    private static final Pattern f19341h = Pattern.compile("MPEGTS:(-?\\d+)");

    /* renamed from: a, reason: collision with root package name */
    private final String f19342a;

    /* renamed from: b, reason: collision with root package name */
    private final i0 f19343b;

    /* renamed from: d, reason: collision with root package name */
    private a1.n f19345d;

    /* renamed from: f, reason: collision with root package name */
    private int f19347f;

    /* renamed from: c, reason: collision with root package name */
    private final a0 f19344c = new a0();

    /* renamed from: e, reason: collision with root package name */
    private byte[] f19346e = new byte[1024];

    public s(String str, i0 i0Var) {
        this.f19342a = str;
        this.f19343b = i0Var;
    }

    private e0 b(long j8) {
        e0 e0VarD = this.f19345d.d(0, 3);
        e0VarD.b(new r1.b().e0("text/vtt").V(this.f19342a).i0(j8).E());
        this.f19345d.o();
        return e0VarD;
    }

    private void e() throws NumberFormatException, m2 {
        a0 a0Var = new a0(this.f19346e);
        m2.i.e(a0Var);
        long jF = 0;
        long jD = 0;
        for (String strO = a0Var.o(); !TextUtils.isEmpty(strO); strO = a0Var.o()) {
            if (strO.startsWith("X-TIMESTAMP-MAP")) {
                Matcher matcher = f19340g.matcher(strO);
                if (!matcher.find()) {
                    throw m2.a("X-TIMESTAMP-MAP doesn't contain local timestamp: " + strO, null);
                }
                Matcher matcher2 = f19341h.matcher(strO);
                if (!matcher2.find()) {
                    throw m2.a("X-TIMESTAMP-MAP doesn't contain media timestamp: " + strO, null);
                }
                jD = m2.i.d((String) p2.a.e(matcher.group(1)));
                jF = i0.f(Long.parseLong((String) p2.a.e(matcher2.group(1))));
            }
        }
        Matcher matcherA = m2.i.a(a0Var);
        if (matcherA == null) {
            b(0L);
            return;
        }
        long jD2 = m2.i.d((String) p2.a.e(matcherA.group(1)));
        long jB = this.f19343b.b(i0.j((jF + jD2) - jD));
        e0 e0VarB = b(jB - jD2);
        this.f19344c.M(this.f19346e, this.f19347f);
        e0VarB.d(this.f19344c, this.f19347f);
        e0VarB.f(jB, 1, this.f19347f, 0, null);
    }

    @Override // a1.l
    public void a() {
    }

    @Override // a1.l
    public void c(long j8, long j9) {
        throw new IllegalStateException();
    }

    @Override // a1.l
    public void d(a1.n nVar) {
        this.f19345d = nVar;
        nVar.j(new b0.b(-9223372036854775807L));
    }

    @Override // a1.l
    public int f(a1.m mVar, a1.a0 a0Var) throws IOException, NumberFormatException {
        p2.a.e(this.f19345d);
        int iA = (int) mVar.a();
        int i8 = this.f19347f;
        byte[] bArr = this.f19346e;
        if (i8 == bArr.length) {
            this.f19346e = Arrays.copyOf(bArr, ((iA != -1 ? iA : bArr.length) * 3) / 2);
        }
        byte[] bArr2 = this.f19346e;
        int i9 = this.f19347f;
        int i10 = mVar.read(bArr2, i9, bArr2.length - i9);
        if (i10 != -1) {
            int i11 = this.f19347f + i10;
            this.f19347f = i11;
            if (iA == -1 || i11 != iA) {
                return 0;
            }
        }
        e();
        return -1;
    }

    @Override // a1.l
    public boolean h(a1.m mVar) throws IOException {
        mVar.d(this.f19346e, 0, 6, false);
        this.f19344c.M(this.f19346e, 6);
        if (m2.i.b(this.f19344c)) {
            return true;
        }
        mVar.d(this.f19346e, 6, 3, false);
        this.f19344c.M(this.f19346e, 9);
        return m2.i.b(this.f19344c);
    }
}

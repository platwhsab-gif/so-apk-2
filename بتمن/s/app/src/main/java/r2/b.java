package r2;

import java.nio.ByteBuffer;
import p2.a0;
import p2.m0;
import v0.e3;
import v0.r;
import v0.r1;
import y0.g;

/* loaded from: classes.dex */
public final class b extends v0.f {

    /* renamed from: t, reason: collision with root package name */
    private final g f16329t;

    /* renamed from: u, reason: collision with root package name */
    private final a0 f16330u;

    /* renamed from: v, reason: collision with root package name */
    private long f16331v;

    /* renamed from: w, reason: collision with root package name */
    private a f16332w;

    /* renamed from: x, reason: collision with root package name */
    private long f16333x;

    public b() {
        super(6);
        this.f16329t = new g(1);
        this.f16330u = new a0();
    }

    private float[] S(ByteBuffer byteBuffer) {
        if (byteBuffer.remaining() != 16) {
            return null;
        }
        this.f16330u.M(byteBuffer.array(), byteBuffer.limit());
        this.f16330u.O(byteBuffer.arrayOffset() + 4);
        float[] fArr = new float[3];
        for (int i8 = 0; i8 < 3; i8++) {
            fArr[i8] = Float.intBitsToFloat(this.f16330u.p());
        }
        return fArr;
    }

    private void T() {
        a aVar = this.f16332w;
        if (aVar != null) {
            aVar.b();
        }
    }

    @Override // v0.d3
    public boolean F() {
        return true;
    }

    @Override // v0.f
    protected void I() {
        T();
    }

    @Override // v0.f
    protected void K(long j8, boolean z8) {
        this.f16333x = Long.MIN_VALUE;
        T();
    }

    @Override // v0.f
    protected void O(r1[] r1VarArr, long j8, long j9) {
        this.f16331v = j9;
    }

    @Override // v0.f3
    public int a(r1 r1Var) {
        return e3.a("application/x-camera-motion".equals(r1Var.f17538r) ? 4 : 0);
    }

    @Override // v0.d3
    public boolean d() {
        return j();
    }

    @Override // v0.d3, v0.f3
    public String e() {
        return "CameraMotionRenderer";
    }

    @Override // v0.d3
    public void q(long j8, long j9) {
        while (!j() && this.f16333x < 100000 + j8) {
            this.f16329t.k();
            if (P(C(), this.f16329t, 0) != -4 || this.f16329t.q()) {
                return;
            }
            g gVar = this.f16329t;
            this.f16333x = gVar.f18990k;
            if (this.f16332w != null && !gVar.p()) {
                this.f16329t.w();
                float[] fArrS = S((ByteBuffer) m0.j(this.f16329t.f18988i));
                if (fArrS != null) {
                    ((a) m0.j(this.f16332w)).a(this.f16333x - this.f16331v, fArrS);
                }
            }
        }
    }

    @Override // v0.f, v0.y2.b
    public void r(int i8, Object obj) throws r {
        if (i8 == 8) {
            this.f16332w = (a) obj;
        } else {
            super.r(i8, obj);
        }
    }
}

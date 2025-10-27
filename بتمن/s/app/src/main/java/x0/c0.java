package x0;

import java.nio.ByteBuffer;
import p2.m0;
import x0.g;

/* loaded from: classes.dex */
final class c0 extends x {

    /* renamed from: i, reason: collision with root package name */
    private static final int f18439i = Float.floatToIntBits(Float.NaN);

    c0() {
    }

    private static void n(int i8, ByteBuffer byteBuffer) {
        double d8 = i8;
        Double.isNaN(d8);
        int iFloatToIntBits = Float.floatToIntBits((float) (d8 * 4.656612875245797E-10d));
        if (iFloatToIntBits == f18439i) {
            iFloatToIntBits = Float.floatToIntBits(0.0f);
        }
        byteBuffer.putInt(iFloatToIntBits);
    }

    @Override // x0.g
    public void e(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferM;
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i8 = iLimit - iPosition;
        int i9 = this.f18613b.f18480c;
        if (i9 == 536870912) {
            byteBufferM = m((i8 / 3) * 4);
            while (iPosition < iLimit) {
                n(((byteBuffer.get(iPosition) & 255) << 8) | ((byteBuffer.get(iPosition + 1) & 255) << 16) | ((byteBuffer.get(iPosition + 2) & 255) << 24), byteBufferM);
                iPosition += 3;
            }
        } else {
            if (i9 != 805306368) {
                throw new IllegalStateException();
            }
            byteBufferM = m(i8);
            while (iPosition < iLimit) {
                n((byteBuffer.get(iPosition) & 255) | ((byteBuffer.get(iPosition + 1) & 255) << 8) | ((byteBuffer.get(iPosition + 2) & 255) << 16) | ((byteBuffer.get(iPosition + 3) & 255) << 24), byteBufferM);
                iPosition += 4;
            }
        }
        byteBuffer.position(byteBuffer.limit());
        byteBufferM.flip();
    }

    @Override // x0.x
    public g.a i(g.a aVar) throws g.b {
        int i8 = aVar.f18480c;
        if (m0.s0(i8)) {
            return i8 != 4 ? new g.a(aVar.f18478a, aVar.f18479b, 4) : g.a.f18477e;
        }
        throw new g.b(aVar);
    }
}

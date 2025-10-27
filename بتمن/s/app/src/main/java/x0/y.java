package x0;

import java.nio.ByteBuffer;
import x0.g;

/* loaded from: classes.dex */
final class y extends x {

    /* renamed from: i, reason: collision with root package name */
    private int[] f18620i;

    /* renamed from: j, reason: collision with root package name */
    private int[] f18621j;

    y() {
    }

    @Override // x0.g
    public void e(ByteBuffer byteBuffer) {
        int[] iArr = (int[]) p2.a.e(this.f18621j);
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        ByteBuffer byteBufferM = m(((iLimit - iPosition) / this.f18613b.f18481d) * this.f18614c.f18481d);
        while (iPosition < iLimit) {
            for (int i8 : iArr) {
                byteBufferM.putShort(byteBuffer.getShort((i8 * 2) + iPosition));
            }
            iPosition += this.f18613b.f18481d;
        }
        byteBuffer.position(iLimit);
        byteBufferM.flip();
    }

    @Override // x0.x
    public g.a i(g.a aVar) throws g.b {
        int[] iArr = this.f18620i;
        if (iArr == null) {
            return g.a.f18477e;
        }
        if (aVar.f18480c != 2) {
            throw new g.b(aVar);
        }
        boolean z8 = aVar.f18479b != iArr.length;
        int i8 = 0;
        while (i8 < iArr.length) {
            int i9 = iArr[i8];
            if (i9 >= aVar.f18479b) {
                throw new g.b(aVar);
            }
            z8 |= i9 != i8;
            i8++;
        }
        return z8 ? new g.a(aVar.f18478a, iArr.length, 2) : g.a.f18477e;
    }

    @Override // x0.x
    protected void j() {
        this.f18621j = this.f18620i;
    }

    @Override // x0.x
    protected void l() {
        this.f18621j = null;
        this.f18620i = null;
    }

    public void n(int[] iArr) {
        this.f18620i = iArr;
    }
}

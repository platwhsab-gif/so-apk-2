package x0;

import java.nio.ByteBuffer;
import p2.m0;
import x0.g;

/* loaded from: classes.dex */
final class g0 extends x {
    g0() {
    }

    @Override // x0.g
    public void e(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i8 = iLimit - iPosition;
        int i9 = this.f18613b.f18480c;
        if (i9 == 3) {
            i8 *= 2;
        } else if (i9 == 4) {
            i8 /= 2;
        } else if (i9 != 268435456) {
            if (i9 != 536870912) {
                if (i9 != 805306368) {
                    throw new IllegalStateException();
                }
                i8 /= 2;
            } else {
                i8 /= 3;
                i8 *= 2;
            }
        }
        ByteBuffer byteBufferM = m(i8);
        int i10 = this.f18613b.f18480c;
        if (i10 == 3) {
            while (iPosition < iLimit) {
                byteBufferM.put((byte) 0);
                byteBufferM.put((byte) ((byteBuffer.get(iPosition) & 255) - 128));
                iPosition++;
            }
        } else if (i10 == 4) {
            while (iPosition < iLimit) {
                short sP = (short) (m0.p(byteBuffer.getFloat(iPosition), -1.0f, 1.0f) * 32767.0f);
                byteBufferM.put((byte) (sP & 255));
                byteBufferM.put((byte) ((sP >> 8) & 255));
                iPosition += 4;
            }
        } else if (i10 == 268435456) {
            while (iPosition < iLimit) {
                byteBufferM.put(byteBuffer.get(iPosition + 1));
                byteBufferM.put(byteBuffer.get(iPosition));
                iPosition += 2;
            }
        } else if (i10 == 536870912) {
            while (iPosition < iLimit) {
                byteBufferM.put(byteBuffer.get(iPosition + 1));
                byteBufferM.put(byteBuffer.get(iPosition + 2));
                iPosition += 3;
            }
        } else {
            if (i10 != 805306368) {
                throw new IllegalStateException();
            }
            while (iPosition < iLimit) {
                byteBufferM.put(byteBuffer.get(iPosition + 2));
                byteBufferM.put(byteBuffer.get(iPosition + 3));
                iPosition += 4;
            }
        }
        byteBuffer.position(byteBuffer.limit());
        byteBufferM.flip();
    }

    @Override // x0.x
    public g.a i(g.a aVar) throws g.b {
        int i8 = aVar.f18480c;
        if (i8 == 3 || i8 == 2 || i8 == 268435456 || i8 == 536870912 || i8 == 805306368 || i8 == 4) {
            return i8 != 2 ? new g.a(aVar.f18478a, aVar.f18479b, 2) : g.a.f18477e;
        }
        throw new g.b(aVar);
    }
}

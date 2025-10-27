package i1;

import java.nio.ByteBuffer;
import java.util.UUID;
import p2.a0;

/* loaded from: classes.dex */
public final class l {

    private static class a {

        /* renamed from: a, reason: collision with root package name */
        private final UUID f12172a;

        /* renamed from: b, reason: collision with root package name */
        private final int f12173b;

        /* renamed from: c, reason: collision with root package name */
        private final byte[] f12174c;

        public a(UUID uuid, int i8, byte[] bArr) {
            this.f12172a = uuid;
            this.f12173b = i8;
            this.f12174c = bArr;
        }
    }

    public static byte[] a(UUID uuid, byte[] bArr) {
        return b(uuid, null, bArr);
    }

    public static byte[] b(UUID uuid, UUID[] uuidArr, byte[] bArr) {
        int length = (bArr != null ? bArr.length : 0) + 32;
        if (uuidArr != null) {
            length += (uuidArr.length * 16) + 4;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length);
        byteBufferAllocate.putInt(length);
        byteBufferAllocate.putInt(1886614376);
        byteBufferAllocate.putInt(uuidArr != null ? 16777216 : 0);
        byteBufferAllocate.putLong(uuid.getMostSignificantBits());
        byteBufferAllocate.putLong(uuid.getLeastSignificantBits());
        if (uuidArr != null) {
            byteBufferAllocate.putInt(uuidArr.length);
            for (UUID uuid2 : uuidArr) {
                byteBufferAllocate.putLong(uuid2.getMostSignificantBits());
                byteBufferAllocate.putLong(uuid2.getLeastSignificantBits());
            }
        }
        if (bArr != null && bArr.length != 0) {
            byteBufferAllocate.putInt(bArr.length);
            byteBufferAllocate.put(bArr);
        }
        return byteBufferAllocate.array();
    }

    public static boolean c(byte[] bArr) {
        return d(bArr) != null;
    }

    private static a d(byte[] bArr) {
        a0 a0Var = new a0(bArr);
        if (a0Var.f() < 32) {
            return null;
        }
        a0Var.O(0);
        if (a0Var.m() != a0Var.a() + 4 || a0Var.m() != 1886614376) {
            return null;
        }
        int iC = i1.a.c(a0Var.m());
        if (iC > 1) {
            p2.r.i("PsshAtomUtil", "Unsupported pssh version: " + iC);
            return null;
        }
        UUID uuid = new UUID(a0Var.v(), a0Var.v());
        if (iC == 1) {
            a0Var.P(a0Var.G() * 16);
        }
        int iG = a0Var.G();
        if (iG != a0Var.a()) {
            return null;
        }
        byte[] bArr2 = new byte[iG];
        a0Var.j(bArr2, 0, iG);
        return new a(uuid, iC, bArr2);
    }

    public static byte[] e(byte[] bArr, UUID uuid) {
        a aVarD = d(bArr);
        if (aVarD == null) {
            return null;
        }
        if (uuid.equals(aVarD.f12172a)) {
            return aVarD.f12174c;
        }
        p2.r.i("PsshAtomUtil", "UUID mismatch. Expected: " + uuid + ", got: " + aVarD.f12172a + ".");
        return null;
    }

    public static UUID f(byte[] bArr) {
        a aVarD = d(bArr);
        if (aVarD == null) {
            return null;
        }
        return aVarD.f12172a;
    }

    public static int g(byte[] bArr) {
        a aVarD = d(bArr);
        if (aVarD == null) {
            return -1;
        }
        return aVarD.f12173b;
    }
}

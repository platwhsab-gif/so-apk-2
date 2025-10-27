package a1;

import java.io.EOFException;
import java.io.IOException;
import v0.m2;

/* loaded from: classes.dex */
public final class o {
    public static void a(boolean z8, String str) throws m2 {
        if (!z8) {
            throw m2.a(str, null);
        }
    }

    public static boolean b(m mVar, byte[] bArr, int i8, int i9, boolean z8) throws IOException {
        try {
            return mVar.d(bArr, i8, i9, z8);
        } catch (EOFException e8) {
            if (z8) {
                return false;
            }
            throw e8;
        }
    }

    public static int c(m mVar, byte[] bArr, int i8, int i9) throws IOException {
        int i10 = 0;
        while (i10 < i9) {
            int iH = mVar.h(bArr, i8 + i10, i9 - i10);
            if (iH == -1) {
                break;
            }
            i10 += iH;
        }
        return i10;
    }

    public static boolean d(m mVar, byte[] bArr, int i8, int i9) throws IOException {
        try {
            mVar.readFully(bArr, i8, i9);
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }

    public static boolean e(m mVar, int i8) throws IOException {
        try {
            mVar.l(i8);
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }
}

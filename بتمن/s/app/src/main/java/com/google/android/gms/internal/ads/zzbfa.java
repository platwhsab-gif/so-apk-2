package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.nio.BufferOverflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ReadOnlyBufferException;

/* loaded from: classes.dex */
public final class zzbfa {

    /* renamed from: a, reason: collision with root package name */
    private final ByteBuffer f8630a;

    private zzbfa(ByteBuffer byteBuffer) {
        this.f8630a = byteBuffer;
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
    }

    private zzbfa(byte[] bArr, int i8, int i9) {
        this(ByteBuffer.wrap(bArr, i8, i9));
    }

    private final void B(long j8) throws IOException {
        while (((-128) & j8) != 0) {
            m((((int) j8) & 127) | 128);
            j8 >>>= 7;
        }
        m((int) j8);
    }

    public static int C(long j8) {
        if (((-128) & j8) == 0) {
            return 1;
        }
        if (((-16384) & j8) == 0) {
            return 2;
        }
        if (((-2097152) & j8) == 0) {
            return 3;
        }
        if (((-268435456) & j8) == 0) {
            return 4;
        }
        if (((-34359738368L) & j8) == 0) {
            return 5;
        }
        if (((-4398046511104L) & j8) == 0) {
            return 6;
        }
        if (((-562949953421312L) & j8) == 0) {
            return 7;
        }
        if (((-72057594037927936L) & j8) == 0) {
            return 8;
        }
        return (j8 & Long.MIN_VALUE) == 0 ? 9 : 10;
    }

    private static int a(CharSequence charSequence) {
        int length = charSequence.length();
        int i8 = 0;
        int i9 = 0;
        while (i9 < length && charSequence.charAt(i9) < 128) {
            i9++;
        }
        int i10 = length;
        while (true) {
            if (i9 >= length) {
                break;
            }
            char cCharAt = charSequence.charAt(i9);
            if (cCharAt < 2048) {
                i10 += (127 - cCharAt) >>> 31;
                i9++;
            } else {
                int length2 = charSequence.length();
                while (i9 < length2) {
                    char cCharAt2 = charSequence.charAt(i9);
                    if (cCharAt2 < 2048) {
                        i8 += (127 - cCharAt2) >>> 31;
                    } else {
                        i8 += 2;
                        if (55296 <= cCharAt2 && cCharAt2 <= 57343) {
                            if (Character.codePointAt(charSequence, i9) < 65536) {
                                StringBuilder sb = new StringBuilder(39);
                                sb.append("Unpaired surrogate at index ");
                                sb.append(i9);
                                throw new IllegalArgumentException(sb.toString());
                            }
                            i9++;
                        }
                    }
                    i9++;
                }
                i10 += i8;
            }
        }
        if (i10 >= length) {
            return i10;
        }
        long j8 = i10 + 4294967296L;
        StringBuilder sb2 = new StringBuilder(54);
        sb2.append("UTF-8 length does not fit in int: ");
        sb2.append(j8);
        throw new IllegalArgumentException(sb2.toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v26 */
    private static void e(CharSequence charSequence, ByteBuffer byteBuffer) {
        int i8;
        int i9;
        char cCharAt;
        int i10;
        if (byteBuffer.isReadOnly()) {
            throw new ReadOnlyBufferException();
        }
        int i11 = 0;
        if (!byteBuffer.hasArray()) {
            int length = charSequence.length();
            while (i11 < length) {
                char cCharAt2 = charSequence.charAt(i11);
                char c8 = cCharAt2;
                if (cCharAt2 >= 128) {
                    if (cCharAt2 < 2048) {
                        i10 = (cCharAt2 >>> 6) | 960;
                    } else {
                        if (cCharAt2 >= 55296 && 57343 >= cCharAt2) {
                            int i12 = i11 + 1;
                            if (i12 != charSequence.length()) {
                                char cCharAt3 = charSequence.charAt(i12);
                                if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                                    int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                                    byteBuffer.put((byte) ((codePoint >>> 18) | 240));
                                    byteBuffer.put((byte) (((codePoint >>> 12) & 63) | 128));
                                    byteBuffer.put((byte) (((codePoint >>> 6) & 63) | 128));
                                    byteBuffer.put((byte) ((codePoint & 63) | 128));
                                    i11 = i12;
                                } else {
                                    i11 = i12;
                                }
                            }
                            StringBuilder sb = new StringBuilder(39);
                            sb.append("Unpaired surrogate at index ");
                            sb.append(i11 - 1);
                            throw new IllegalArgumentException(sb.toString());
                        }
                        byteBuffer.put((byte) ((cCharAt2 >>> '\f') | 480));
                        i10 = ((cCharAt2 >>> 6) & 63) | 128;
                    }
                    byteBuffer.put((byte) i10);
                    c8 = (cCharAt2 & '?') | 128;
                    byteBuffer.put((byte) c8);
                } else {
                    byteBuffer.put((byte) c8);
                }
                i11++;
            }
            return;
        }
        try {
            byte[] bArrArray = byteBuffer.array();
            int iArrayOffset = byteBuffer.arrayOffset() + byteBuffer.position();
            int iRemaining = byteBuffer.remaining();
            int length2 = charSequence.length();
            int i13 = iRemaining + iArrayOffset;
            while (i11 < length2) {
                int i14 = i11 + iArrayOffset;
                if (i14 >= i13 || (cCharAt = charSequence.charAt(i11)) >= 128) {
                    break;
                }
                bArrArray[i14] = (byte) cCharAt;
                i11++;
            }
            if (i11 == length2) {
                i8 = iArrayOffset + length2;
            } else {
                i8 = iArrayOffset + i11;
                while (i11 < length2) {
                    char cCharAt4 = charSequence.charAt(i11);
                    if (cCharAt4 >= 128 || i8 >= i13) {
                        if (cCharAt4 < 2048 && i8 <= i13 - 2) {
                            int i15 = i8 + 1;
                            bArrArray[i8] = (byte) ((cCharAt4 >>> 6) | 960);
                            i8 = i15 + 1;
                            bArrArray[i15] = (byte) ((cCharAt4 & '?') | 128);
                        } else {
                            if ((cCharAt4 >= 55296 && 57343 >= cCharAt4) || i8 > i13 - 3) {
                                if (i8 > i13 - 4) {
                                    StringBuilder sb2 = new StringBuilder(37);
                                    sb2.append("Failed writing ");
                                    sb2.append(cCharAt4);
                                    sb2.append(" at index ");
                                    sb2.append(i8);
                                    throw new ArrayIndexOutOfBoundsException(sb2.toString());
                                }
                                int i16 = i11 + 1;
                                if (i16 != charSequence.length()) {
                                    char cCharAt5 = charSequence.charAt(i16);
                                    if (Character.isSurrogatePair(cCharAt4, cCharAt5)) {
                                        int codePoint2 = Character.toCodePoint(cCharAt4, cCharAt5);
                                        int i17 = i8 + 1;
                                        bArrArray[i8] = (byte) ((codePoint2 >>> 18) | 240);
                                        int i18 = i17 + 1;
                                        bArrArray[i17] = (byte) (((codePoint2 >>> 12) & 63) | 128);
                                        int i19 = i18 + 1;
                                        bArrArray[i18] = (byte) (((codePoint2 >>> 6) & 63) | 128);
                                        i8 = i19 + 1;
                                        bArrArray[i19] = (byte) ((codePoint2 & 63) | 128);
                                        i11 = i16;
                                    } else {
                                        i11 = i16;
                                    }
                                }
                                StringBuilder sb3 = new StringBuilder(39);
                                sb3.append("Unpaired surrogate at index ");
                                sb3.append(i11 - 1);
                                throw new IllegalArgumentException(sb3.toString());
                            }
                            int i20 = i8 + 1;
                            bArrArray[i8] = (byte) ((cCharAt4 >>> '\f') | 480);
                            int i21 = i20 + 1;
                            bArrArray[i20] = (byte) (((cCharAt4 >>> 6) & 63) | 128);
                            i9 = i21 + 1;
                            bArrArray[i21] = (byte) ((cCharAt4 & '?') | 128);
                        }
                        i11++;
                    } else {
                        i9 = i8 + 1;
                        bArrArray[i8] = (byte) cCharAt4;
                    }
                    i8 = i9;
                    i11++;
                }
            }
            byteBuffer.position(i8 - byteBuffer.arrayOffset());
        } catch (ArrayIndexOutOfBoundsException e8) {
            BufferOverflowException bufferOverflowException = new BufferOverflowException();
            bufferOverflowException.initCause(e8);
            throw bufferOverflowException;
        }
    }

    public static int g(int i8, zzbfi zzbfiVar) {
        int i9 = i(i8);
        int iE = zzbfiVar.e();
        return i9 + k(iE) + iE;
    }

    public static int h(int i8, byte[] bArr) {
        return i(i8) + z(bArr);
    }

    public static int i(int i8) {
        return k(i8 << 3);
    }

    public static int j(int i8) {
        if (i8 >= 0) {
            return k(i8);
        }
        return 10;
    }

    public static int k(int i8) {
        if ((i8 & (-128)) == 0) {
            return 1;
        }
        if ((i8 & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i8) == 0) {
            return 3;
        }
        return (i8 & (-268435456)) == 0 ? 4 : 5;
    }

    public static int l(int i8, long j8) {
        return i(i8) + C(j8);
    }

    private final void m(int i8) throws IOException {
        byte b8 = (byte) i8;
        if (!this.f8630a.hasRemaining()) {
            throw new zzbfb(this.f8630a.position(), this.f8630a.limit());
        }
        this.f8630a.put(b8);
    }

    public static int o(int i8, long j8) {
        return i(i8) + C(j8);
    }

    public static int p(String str) {
        int iA = a(str);
        return k(iA) + iA;
    }

    public static int s(int i8, String str) {
        return i(i8) + p(str);
    }

    public static zzbfa u(byte[] bArr, int i8, int i9) {
        return new zzbfa(bArr, 0, i9);
    }

    public static int x(int i8, int i9) {
        return i(i8) + j(i9);
    }

    public static zzbfa y(byte[] bArr) {
        return u(bArr, 0, bArr.length);
    }

    public static int z(byte[] bArr) {
        return k(bArr.length) + bArr.length;
    }

    public final void A(byte[] bArr) throws IOException {
        int length = bArr.length;
        if (this.f8630a.remaining() < length) {
            throw new zzbfb(this.f8630a.position(), this.f8630a.limit());
        }
        this.f8630a.put(bArr, 0, length);
    }

    public final void b(int i8, long j8) throws IOException {
        v(i8, 0);
        B(j8);
    }

    public final void c(int i8, zzbfi zzbfiVar) throws IOException {
        v(i8, 2);
        if (zzbfiVar.f8641a < 0) {
            zzbfiVar.e();
        }
        n(zzbfiVar.f8641a);
        zzbfiVar.d(this);
    }

    public final void d(int i8, byte[] bArr) throws IOException {
        v(i8, 2);
        n(bArr.length);
        A(bArr);
    }

    public final void f() {
        if (this.f8630a.remaining() != 0) {
            throw new IllegalStateException(String.format("Did not write as much data as expected, %s bytes remaining.", Integer.valueOf(this.f8630a.remaining())));
        }
    }

    public final void n(int i8) throws IOException {
        while ((i8 & (-128)) != 0) {
            m((i8 & 127) | 128);
            i8 >>>= 7;
        }
        m(i8);
    }

    public final void q(int i8, String str) throws IOException {
        v(i8, 2);
        try {
            int iK = k(str.length());
            if (iK != k(str.length() * 3)) {
                n(a(str));
                e(str, this.f8630a);
                return;
            }
            int iPosition = this.f8630a.position();
            if (this.f8630a.remaining() < iK) {
                throw new zzbfb(iPosition + iK, this.f8630a.limit());
            }
            this.f8630a.position(iPosition + iK);
            e(str, this.f8630a);
            int iPosition2 = this.f8630a.position();
            this.f8630a.position(iPosition);
            n((iPosition2 - iPosition) - iK);
            this.f8630a.position(iPosition2);
        } catch (BufferOverflowException e8) {
            zzbfb zzbfbVar = new zzbfb(this.f8630a.position(), this.f8630a.limit());
            zzbfbVar.initCause(e8);
            throw zzbfbVar;
        }
    }

    public final void r(int i8, boolean z8) throws IOException {
        v(i8, 0);
        byte b8 = z8 ? (byte) 1 : (byte) 0;
        if (!this.f8630a.hasRemaining()) {
            throw new zzbfb(this.f8630a.position(), this.f8630a.limit());
        }
        this.f8630a.put(b8);
    }

    public final void t(int i8, long j8) throws IOException {
        v(i8, 0);
        B(j8);
    }

    public final void v(int i8, int i9) throws IOException {
        n((i8 << 3) | i9);
    }

    public final void w(int i8, int i9) throws IOException {
        v(i8, 0);
        if (i9 >= 0) {
            n(i9);
        } else {
            B(i9);
        }
    }
}

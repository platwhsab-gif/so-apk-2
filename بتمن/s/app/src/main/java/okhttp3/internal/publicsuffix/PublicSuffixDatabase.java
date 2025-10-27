package okhttp3.internal.publicsuffix;

import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.IDN;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import l7.c;
import r7.g;
import v7.e;
import v7.j;
import v7.l;

/* loaded from: classes.dex */
public final class PublicSuffixDatabase {

    /* renamed from: e, reason: collision with root package name */
    private static final byte[] f15610e = {42};

    /* renamed from: f, reason: collision with root package name */
    private static final String[] f15611f = new String[0];

    /* renamed from: g, reason: collision with root package name */
    private static final String[] f15612g = {"*"};

    /* renamed from: h, reason: collision with root package name */
    private static final PublicSuffixDatabase f15613h = new PublicSuffixDatabase();

    /* renamed from: a, reason: collision with root package name */
    private final AtomicBoolean f15614a = new AtomicBoolean(false);

    /* renamed from: b, reason: collision with root package name */
    private final CountDownLatch f15615b = new CountDownLatch(1);

    /* renamed from: c, reason: collision with root package name */
    private byte[] f15616c;

    /* renamed from: d, reason: collision with root package name */
    private byte[] f15617d;

    private static String a(byte[] bArr, byte[][] bArr2, int i8) {
        int i9;
        boolean z8;
        int i10;
        int i11;
        int length = bArr.length;
        int i12 = 0;
        while (i12 < length) {
            int i13 = (i12 + length) / 2;
            while (i13 > -1 && bArr[i13] != 10) {
                i13--;
            }
            int i14 = i13 + 1;
            int i15 = 1;
            while (true) {
                i9 = i14 + i15;
                if (bArr[i9] == 10) {
                    break;
                }
                i15++;
            }
            int i16 = i9 - i14;
            int i17 = i8;
            boolean z9 = false;
            int i18 = 0;
            int i19 = 0;
            while (true) {
                if (z9) {
                    i10 = 46;
                    z8 = false;
                } else {
                    z8 = z9;
                    i10 = bArr2[i17][i18] & 255;
                }
                i11 = i10 - (bArr[i14 + i19] & 255);
                if (i11 == 0) {
                    i19++;
                    i18++;
                    if (i19 == i16) {
                        break;
                    }
                    if (bArr2[i17].length != i18) {
                        z9 = z8;
                    } else {
                        if (i17 == bArr2.length - 1) {
                            break;
                        }
                        i17++;
                        z9 = true;
                        i18 = -1;
                    }
                } else {
                    break;
                }
            }
            if (i11 >= 0) {
                if (i11 <= 0) {
                    int i20 = i16 - i19;
                    int length2 = bArr2[i17].length - i18;
                    while (true) {
                        i17++;
                        if (i17 >= bArr2.length) {
                            break;
                        }
                        length2 += bArr2[i17].length;
                    }
                    if (length2 >= i20) {
                        if (length2 <= i20) {
                            return new String(bArr, i14, i16, c.f14414j);
                        }
                    }
                }
                i12 = i9 + 1;
            }
            length = i14 - 1;
        }
        return null;
    }

    private String[] b(String[] strArr) {
        String str;
        String strA;
        String strA2;
        int i8 = 0;
        if (this.f15614a.get() || !this.f15614a.compareAndSet(false, true)) {
            try {
                this.f15615b.await();
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        } else {
            f();
        }
        synchronized (this) {
            if (this.f15616c == null) {
                throw new IllegalStateException("Unable to load publicsuffixes.gz resource from the classpath.");
            }
        }
        int length = strArr.length;
        byte[][] bArr = new byte[length][];
        for (int i9 = 0; i9 < strArr.length; i9++) {
            bArr[i9] = strArr[i9].getBytes(c.f14414j);
        }
        int i10 = 0;
        while (true) {
            str = null;
            if (i10 >= length) {
                strA = null;
                break;
            }
            strA = a(this.f15616c, bArr, i10);
            if (strA != null) {
                break;
            }
            i10++;
        }
        if (length > 1) {
            byte[][] bArr2 = (byte[][]) bArr.clone();
            for (int i11 = 0; i11 < bArr2.length - 1; i11++) {
                bArr2[i11] = f15610e;
                strA2 = a(this.f15616c, bArr2, i11);
                if (strA2 != null) {
                    break;
                }
            }
            strA2 = null;
        } else {
            strA2 = null;
        }
        if (strA2 != null) {
            while (true) {
                if (i8 >= length - 1) {
                    break;
                }
                String strA3 = a(this.f15617d, bArr, i8);
                if (strA3 != null) {
                    str = strA3;
                    break;
                }
                i8++;
            }
        }
        if (str != null) {
            return ("!" + str).split("\\.");
        }
        if (strA == null && strA2 == null) {
            return f15612g;
        }
        String[] strArrSplit = strA != null ? strA.split("\\.") : f15611f;
        String[] strArrSplit2 = strA2 != null ? strA2.split("\\.") : f15611f;
        return strArrSplit.length > strArrSplit2.length ? strArrSplit : strArrSplit2;
    }

    public static PublicSuffixDatabase c() {
        return f15613h;
    }

    private void e() throws IOException {
        InputStream resourceAsStream = PublicSuffixDatabase.class.getResourceAsStream("publicsuffixes.gz");
        if (resourceAsStream == null) {
            return;
        }
        e eVarB = l.b(new j(l.g(resourceAsStream)));
        try {
            byte[] bArr = new byte[eVarB.readInt()];
            eVarB.readFully(bArr);
            byte[] bArr2 = new byte[eVarB.readInt()];
            eVarB.readFully(bArr2);
            synchronized (this) {
                this.f15616c = bArr;
                this.f15617d = bArr2;
            }
            this.f15615b.countDown();
        } finally {
            c.f(eVarB);
        }
    }

    private void f() {
        boolean z8 = false;
        while (true) {
            try {
                try {
                    e();
                    break;
                } catch (InterruptedIOException unused) {
                    Thread.interrupted();
                    z8 = true;
                } catch (IOException e8) {
                    g.l().s(5, "Failed to read public suffix list", e8);
                    if (z8) {
                        Thread.currentThread().interrupt();
                        return;
                    }
                    return;
                }
            } catch (Throwable th) {
                if (z8) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z8) {
            Thread.currentThread().interrupt();
        }
    }

    public String d(String str) {
        if (str == null) {
            throw new NullPointerException("domain == null");
        }
        String[] strArrSplit = IDN.toUnicode(str).split("\\.");
        String[] strArrB = b(strArrSplit);
        if (strArrSplit.length == strArrB.length && strArrB[0].charAt(0) != '!') {
            return null;
        }
        char cCharAt = strArrB[0].charAt(0);
        int length = strArrSplit.length;
        int length2 = strArrB.length;
        if (cCharAt != '!') {
            length2++;
        }
        StringBuilder sb = new StringBuilder();
        String[] strArrSplit2 = str.split("\\.");
        for (int i8 = length - length2; i8 < strArrSplit2.length; i8++) {
            sb.append(strArrSplit2[i8]);
            sb.append('.');
        }
        sb.deleteCharAt(sb.length() - 1);
        return sb.toString();
    }
}

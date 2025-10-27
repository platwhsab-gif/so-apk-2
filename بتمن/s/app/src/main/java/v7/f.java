package v7;

import java.io.Serializable;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;

/* loaded from: classes.dex */
public class f implements Serializable, Comparable<f> {

    /* renamed from: j, reason: collision with root package name */
    static final char[] f17950j = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* renamed from: k, reason: collision with root package name */
    public static final f f17951k = p(new byte[0]);

    /* renamed from: g, reason: collision with root package name */
    final byte[] f17952g;

    /* renamed from: h, reason: collision with root package name */
    transient int f17953h;

    /* renamed from: i, reason: collision with root package name */
    transient String f17954i;

    f(byte[] bArr) {
        this.f17952g = bArr;
    }

    static int c(String str, int i8) {
        int length = str.length();
        int iCharCount = 0;
        int i9 = 0;
        while (iCharCount < length) {
            if (i9 == i8) {
                return iCharCount;
            }
            int iCodePointAt = str.codePointAt(iCharCount);
            if ((Character.isISOControl(iCodePointAt) && iCodePointAt != 10 && iCodePointAt != 13) || iCodePointAt == 65533) {
                return -1;
            }
            i9++;
            iCharCount += Character.charCount(iCodePointAt);
        }
        return str.length();
    }

    public static f h(String str) {
        if (str == null) {
            throw new IllegalArgumentException("hex == null");
        }
        if (str.length() % 2 != 0) {
            throw new IllegalArgumentException("Unexpected hex string: " + str);
        }
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i8 = 0; i8 < length; i8++) {
            int i9 = i8 * 2;
            bArr[i8] = (byte) ((j(str.charAt(i9)) << 4) + j(str.charAt(i9 + 1)));
        }
        return p(bArr);
    }

    private static int j(char c8) {
        if (c8 >= '0' && c8 <= '9') {
            return c8 - '0';
        }
        char c9 = 'a';
        if (c8 < 'a' || c8 > 'f') {
            c9 = 'A';
            if (c8 < 'A' || c8 > 'F') {
                throw new IllegalArgumentException("Unexpected hex digit: " + c8);
            }
        }
        return (c8 - c9) + 10;
    }

    private f k(String str) {
        try {
            return p(MessageDigest.getInstance(str).digest(this.f17952g));
        } catch (NoSuchAlgorithmException e8) {
            throw new AssertionError(e8);
        }
    }

    public static f m(String str) {
        if (str == null) {
            throw new IllegalArgumentException("s == null");
        }
        f fVar = new f(str.getBytes(u.f17995a));
        fVar.f17954i = str;
        return fVar;
    }

    public static f p(byte... bArr) {
        if (bArr != null) {
            return new f((byte[]) bArr.clone());
        }
        throw new IllegalArgumentException("data == null");
    }

    void A(c cVar) {
        byte[] bArr = this.f17952g;
        cVar.x(bArr, 0, bArr.length);
    }

    public String a() {
        return b.a(this.f17952g);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            int iU = fVar.u();
            byte[] bArr = this.f17952g;
            if (iU == bArr.length && fVar.r(0, bArr, 0, bArr.length)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.lang.Comparable
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public int compareTo(f fVar) {
        int iU = u();
        int iU2 = fVar.u();
        int iMin = Math.min(iU, iU2);
        for (int i8 = 0; i8 < iMin; i8++) {
            int iN = n(i8) & 255;
            int iN2 = fVar.n(i8) & 255;
            if (iN != iN2) {
                return iN < iN2 ? -1 : 1;
            }
        }
        if (iU == iU2) {
            return 0;
        }
        return iU < iU2 ? -1 : 1;
    }

    public int hashCode() {
        int i8 = this.f17953h;
        if (i8 != 0) {
            return i8;
        }
        int iHashCode = Arrays.hashCode(this.f17952g);
        this.f17953h = iHashCode;
        return iHashCode;
    }

    public byte n(int i8) {
        return this.f17952g[i8];
    }

    public String o() {
        byte[] bArr = this.f17952g;
        char[] cArr = new char[bArr.length * 2];
        int i8 = 0;
        for (byte b8 : bArr) {
            int i9 = i8 + 1;
            char[] cArr2 = f17950j;
            cArr[i8] = cArr2[(b8 >> 4) & 15];
            i8 = i9 + 1;
            cArr[i9] = cArr2[b8 & 15];
        }
        return new String(cArr);
    }

    public boolean q(int i8, f fVar, int i9, int i10) {
        return fVar.r(i9, this.f17952g, i8, i10);
    }

    public boolean r(int i8, byte[] bArr, int i9, int i10) {
        if (i8 >= 0) {
            byte[] bArr2 = this.f17952g;
            if (i8 <= bArr2.length - i10 && i9 >= 0 && i9 <= bArr.length - i10 && u.a(bArr2, i8, bArr, i9, i10)) {
                return true;
            }
        }
        return false;
    }

    public f s() {
        return k("SHA-1");
    }

    public f t() {
        return k("SHA-256");
    }

    public String toString() {
        StringBuilder sb;
        StringBuilder sb2;
        if (this.f17952g.length == 0) {
            return "[size=0]";
        }
        String strZ = z();
        int iC = c(strZ, 64);
        if (iC == -1) {
            if (this.f17952g.length <= 64) {
                sb2 = new StringBuilder();
                sb2.append("[hex=");
                sb2.append(o());
                sb2.append("]");
            } else {
                sb2 = new StringBuilder();
                sb2.append("[size=");
                sb2.append(this.f17952g.length);
                sb2.append(" hex=");
                sb2.append(w(0, 64).o());
                sb2.append("…]");
            }
            return sb2.toString();
        }
        String strReplace = strZ.substring(0, iC).replace("\\", "\\\\").replace("\n", "\\n").replace("\r", "\\r");
        if (iC < strZ.length()) {
            sb = new StringBuilder();
            sb.append("[size=");
            sb.append(this.f17952g.length);
            sb.append(" text=");
            sb.append(strReplace);
            sb.append("…]");
        } else {
            sb = new StringBuilder();
            sb.append("[text=");
            sb.append(strReplace);
            sb.append("]");
        }
        return sb.toString();
    }

    public int u() {
        return this.f17952g.length;
    }

    public final boolean v(f fVar) {
        return q(0, fVar, 0, fVar.u());
    }

    public f w(int i8, int i9) {
        if (i8 < 0) {
            throw new IllegalArgumentException("beginIndex < 0");
        }
        byte[] bArr = this.f17952g;
        if (i9 > bArr.length) {
            throw new IllegalArgumentException("endIndex > length(" + this.f17952g.length + ")");
        }
        int i10 = i9 - i8;
        if (i10 < 0) {
            throw new IllegalArgumentException("endIndex < beginIndex");
        }
        if (i8 == 0 && i9 == bArr.length) {
            return this;
        }
        byte[] bArr2 = new byte[i10];
        System.arraycopy(bArr, i8, bArr2, 0, i10);
        return new f(bArr2);
    }

    public f x() {
        int i8 = 0;
        while (true) {
            byte[] bArr = this.f17952g;
            if (i8 >= bArr.length) {
                return this;
            }
            byte b8 = bArr[i8];
            if (b8 >= 65 && b8 <= 90) {
                byte[] bArr2 = (byte[]) bArr.clone();
                bArr2[i8] = (byte) (b8 + 32);
                for (int i9 = i8 + 1; i9 < bArr2.length; i9++) {
                    byte b9 = bArr2[i9];
                    if (b9 >= 65 && b9 <= 90) {
                        bArr2[i9] = (byte) (b9 + 32);
                    }
                }
                return new f(bArr2);
            }
            i8++;
        }
    }

    public byte[] y() {
        return (byte[]) this.f17952g.clone();
    }

    public String z() {
        String str = this.f17954i;
        if (str != null) {
            return str;
        }
        String str2 = new String(this.f17952g, u.f17995a);
        this.f17954i = str2;
        return str2;
    }
}

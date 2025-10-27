package j3;

import f3.e;
import java.io.Closeable;
import java.io.IOException;
import java.io.Reader;
import java.util.Arrays;

/* loaded from: classes.dex */
public class a implements Closeable {

    /* renamed from: v, reason: collision with root package name */
    private static final char[] f13487v = ")]}'\n".toCharArray();

    /* renamed from: g, reason: collision with root package name */
    private final Reader f13488g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f13489h = false;

    /* renamed from: i, reason: collision with root package name */
    private final char[] f13490i = new char[1024];

    /* renamed from: j, reason: collision with root package name */
    private int f13491j = 0;

    /* renamed from: k, reason: collision with root package name */
    private int f13492k = 0;

    /* renamed from: l, reason: collision with root package name */
    private int f13493l = 0;

    /* renamed from: m, reason: collision with root package name */
    private int f13494m = 0;

    /* renamed from: n, reason: collision with root package name */
    int f13495n = 0;

    /* renamed from: o, reason: collision with root package name */
    private long f13496o;

    /* renamed from: p, reason: collision with root package name */
    private int f13497p;

    /* renamed from: q, reason: collision with root package name */
    private String f13498q;

    /* renamed from: r, reason: collision with root package name */
    private int[] f13499r;

    /* renamed from: s, reason: collision with root package name */
    private int f13500s;

    /* renamed from: t, reason: collision with root package name */
    private String[] f13501t;

    /* renamed from: u, reason: collision with root package name */
    private int[] f13502u;

    /* renamed from: j3.a$a, reason: collision with other inner class name */
    class C0160a extends e {
        C0160a() {
        }

        @Override // f3.e
        public void a(a aVar) throws IOException {
            int i8;
            if (aVar instanceof com.google.gson.internal.bind.a) {
                ((com.google.gson.internal.bind.a) aVar).p0();
                return;
            }
            int iH = aVar.f13495n;
            if (iH == 0) {
                iH = aVar.h();
            }
            if (iH == 13) {
                i8 = 9;
            } else if (iH == 12) {
                i8 = 8;
            } else {
                if (iH != 14) {
                    throw new IllegalStateException("Expected a name but was " + aVar.a0() + aVar.F());
                }
                i8 = 10;
            }
            aVar.f13495n = i8;
        }
    }

    static {
        e.f11586a = new C0160a();
    }

    public a(Reader reader) {
        int[] iArr = new int[32];
        this.f13499r = iArr;
        this.f13500s = 0;
        this.f13500s = 0 + 1;
        iArr[0] = 6;
        this.f13501t = new String[32];
        this.f13502u = new int[32];
        if (reader == null) {
            throw new NullPointerException("in == null");
        }
        this.f13488g = reader;
    }

    private boolean C(char c8) throws IOException {
        if (c8 == '\t' || c8 == '\n' || c8 == '\f' || c8 == '\r' || c8 == ' ') {
            return false;
        }
        if (c8 != '#') {
            if (c8 == ',') {
                return false;
            }
            if (c8 != '/' && c8 != '=') {
                if (c8 == '{' || c8 == '}' || c8 == ':') {
                    return false;
                }
                if (c8 != ';') {
                    switch (c8) {
                        case '[':
                        case ']':
                            return false;
                        case '\\':
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        e();
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0053, code lost:
    
        if (r1 != '/') goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0055, code lost:
    
        r7.f13491j = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0058, code lost:
    
        if (r4 != r2) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x005a, code lost:
    
        r7.f13491j = r4 - 1;
        r2 = r(2);
        r7.f13491j++;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0067, code lost:
    
        if (r2 != false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0069, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x006a, code lost:
    
        e();
        r2 = r7.f13491j;
        r3 = r0[r2];
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0073, code lost:
    
        if (r3 == '*') goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0075, code lost:
    
        if (r3 == '/') goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0077, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0078, code lost:
    
        r7.f13491j = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0080, code lost:
    
        r7.f13491j = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x008a, code lost:
    
        if (h0("*\/") == false) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0097, code lost:
    
        throw l0("Unterminated comment");
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0098, code lost:
    
        r7.f13491j = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x009c, code lost:
    
        if (r1 != '#') goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x009e, code lost:
    
        e();
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00a2, code lost:
    
        return r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int V(boolean r8) throws java.io.IOException {
        /*
            r7 = this;
            char[] r0 = r7.f13490i
        L2:
            int r1 = r7.f13491j
        L4:
            int r2 = r7.f13492k
        L6:
            r3 = 1
            if (r1 != r2) goto L34
            r7.f13491j = r1
            boolean r1 = r7.r(r3)
            if (r1 != 0) goto L30
            if (r8 != 0) goto L15
            r8 = -1
            return r8
        L15:
            java.io.EOFException r8 = new java.io.EOFException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "End of input"
            r0.append(r1)
            java.lang.String r1 = r7.F()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r8.<init>(r0)
            throw r8
        L30:
            int r1 = r7.f13491j
            int r2 = r7.f13492k
        L34:
            int r4 = r1 + 1
            char r1 = r0[r1]
            r5 = 10
            if (r1 != r5) goto L44
            int r1 = r7.f13493l
            int r1 = r1 + r3
            r7.f13493l = r1
            r7.f13494m = r4
            goto La3
        L44:
            r5 = 32
            if (r1 == r5) goto La3
            r5 = 13
            if (r1 == r5) goto La3
            r5 = 9
            if (r1 != r5) goto L51
            goto La3
        L51:
            r5 = 47
            if (r1 != r5) goto L98
            r7.f13491j = r4
            r6 = 2
            if (r4 != r2) goto L6a
            int r4 = r4 + (-1)
            r7.f13491j = r4
            boolean r2 = r7.r(r6)
            int r4 = r7.f13491j
            int r4 = r4 + r3
            r7.f13491j = r4
            if (r2 != 0) goto L6a
            return r1
        L6a:
            r7.e()
            int r2 = r7.f13491j
            char r3 = r0[r2]
            r4 = 42
            if (r3 == r4) goto L80
            if (r3 == r5) goto L78
            return r1
        L78:
            int r2 = r2 + 1
            r7.f13491j = r2
        L7c:
            r7.i0()
            goto L2
        L80:
            int r2 = r2 + 1
            r7.f13491j = r2
        */
        //  java.lang.String r1 = "*/"
        /*
            boolean r1 = r7.h0(r1)
            if (r1 == 0) goto L91
            int r1 = r7.f13491j
            int r1 = r1 + r6
            goto L4
        L91:
            java.lang.String r8 = "Unterminated comment"
            java.io.IOException r8 = r7.l0(r8)
            throw r8
        L98:
            r2 = 35
            r7.f13491j = r4
            if (r1 != r2) goto La2
            r7.e()
            goto L7c
        La2:
            return r1
        La3:
            r1 = r4
            goto L6
        */
        throw new UnsupportedOperationException("Method not decompiled: j3.a.V(boolean):int");
    }

    private String X(char c8) throws IOException {
        char[] cArr = this.f13490i;
        StringBuilder sb = null;
        while (true) {
            int i8 = this.f13491j;
            int i9 = this.f13492k;
            while (true) {
                if (i8 < i9) {
                    int i10 = i8 + 1;
                    char c9 = cArr[i8];
                    if (c9 == c8) {
                        this.f13491j = i10;
                        int i11 = (i10 - i8) - 1;
                        if (sb == null) {
                            return new String(cArr, i8, i11);
                        }
                        sb.append(cArr, i8, i11);
                        return sb.toString();
                    }
                    if (c9 == '\\') {
                        this.f13491j = i10;
                        int i12 = (i10 - i8) - 1;
                        if (sb == null) {
                            sb = new StringBuilder(Math.max((i12 + 1) * 2, 16));
                        }
                        sb.append(cArr, i8, i12);
                        sb.append(e0());
                    } else {
                        if (c9 == '\n') {
                            this.f13493l++;
                            this.f13494m = i10;
                        }
                        i8 = i10;
                    }
                } else {
                    if (sb == null) {
                        sb = new StringBuilder(Math.max((i8 - i8) * 2, 16));
                    }
                    sb.append(cArr, i8, i8 - i8);
                    this.f13491j = i8;
                    if (!r(1)) {
                        throw l0("Unterminated string");
                    }
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x004a, code lost:
    
        e();
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:32:0x0044. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.String Z() throws java.io.IOException {
        /*
            r6 = this;
            r0 = 0
            r1 = 0
        L2:
            r2 = 0
        L3:
            int r3 = r6.f13491j
            int r4 = r3 + r2
            int r5 = r6.f13492k
            if (r4 >= r5) goto L4e
            char[] r4 = r6.f13490i
            int r3 = r3 + r2
            char r3 = r4[r3]
            r4 = 9
            if (r3 == r4) goto L5c
            r4 = 10
            if (r3 == r4) goto L5c
            r4 = 12
            if (r3 == r4) goto L5c
            r4 = 13
            if (r3 == r4) goto L5c
            r4 = 32
            if (r3 == r4) goto L5c
            r4 = 35
            if (r3 == r4) goto L4a
            r4 = 44
            if (r3 == r4) goto L5c
            r4 = 47
            if (r3 == r4) goto L4a
            r4 = 61
            if (r3 == r4) goto L4a
            r4 = 123(0x7b, float:1.72E-43)
            if (r3 == r4) goto L5c
            r4 = 125(0x7d, float:1.75E-43)
            if (r3 == r4) goto L5c
            r4 = 58
            if (r3 == r4) goto L5c
            r4 = 59
            if (r3 == r4) goto L4a
            switch(r3) {
                case 91: goto L5c;
                case 92: goto L4a;
                case 93: goto L5c;
                default: goto L47;
            }
        L47:
            int r2 = r2 + 1
            goto L3
        L4a:
            r6.e()
            goto L5c
        L4e:
            char[] r3 = r6.f13490i
            int r3 = r3.length
            if (r2 >= r3) goto L5e
            int r3 = r2 + 1
            boolean r3 = r6.r(r3)
            if (r3 == 0) goto L5c
            goto L3
        L5c:
            r0 = r2
            goto L7e
        L5e:
            if (r1 != 0) goto L6b
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r3 = 16
            int r3 = java.lang.Math.max(r2, r3)
            r1.<init>(r3)
        L6b:
            char[] r3 = r6.f13490i
            int r4 = r6.f13491j
            r1.append(r3, r4, r2)
            int r3 = r6.f13491j
            int r3 = r3 + r2
            r6.f13491j = r3
            r2 = 1
            boolean r2 = r6.r(r2)
            if (r2 != 0) goto L2
        L7e:
            if (r1 != 0) goto L8a
            java.lang.String r1 = new java.lang.String
            char[] r2 = r6.f13490i
            int r3 = r6.f13491j
            r1.<init>(r2, r3, r0)
            goto L95
        L8a:
            char[] r2 = r6.f13490i
            int r3 = r6.f13491j
            r1.append(r2, r3, r0)
            java.lang.String r1 = r1.toString()
        L95:
            int r2 = r6.f13491j
            int r2 = r2 + r0
            r6.f13491j = r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: j3.a.Z():java.lang.String");
    }

    private int b0() throws IOException {
        int i8;
        String str;
        String str2;
        char c8 = this.f13490i[this.f13491j];
        if (c8 == 't' || c8 == 'T') {
            i8 = 5;
            str = "true";
            str2 = "TRUE";
        } else if (c8 == 'f' || c8 == 'F') {
            i8 = 6;
            str = "false";
            str2 = "FALSE";
        } else {
            if (c8 != 'n' && c8 != 'N') {
                return 0;
            }
            i8 = 7;
            str = "null";
            str2 = "NULL";
        }
        int length = str.length();
        for (int i9 = 1; i9 < length; i9++) {
            if (this.f13491j + i9 >= this.f13492k && !r(i9 + 1)) {
                return 0;
            }
            char c9 = this.f13490i[this.f13491j + i9];
            if (c9 != str.charAt(i9) && c9 != str2.charAt(i9)) {
                return 0;
            }
        }
        if ((this.f13491j + length < this.f13492k || r(length + 1)) && C(this.f13490i[this.f13491j + length])) {
            return 0;
        }
        this.f13491j += length;
        this.f13495n = i8;
        return i8;
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x0097, code lost:
    
        if (C(r14) != false) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0099, code lost:
    
        if (r9 != 2) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x009b, code lost:
    
        if (r10 == false) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00a1, code lost:
    
        if (r11 != Long.MIN_VALUE) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00a3, code lost:
    
        if (r13 == false) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00a9, code lost:
    
        if (r11 != 0) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00ab, code lost:
    
        if (r13 != false) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00ad, code lost:
    
        if (r13 == false) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00b0, code lost:
    
        r11 = -r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00b1, code lost:
    
        r18.f13496o = r11;
        r18.f13491j += r8;
        r1 = 15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00ba, code lost:
    
        r18.f13495n = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00bc, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x00bd, code lost:
    
        if (r9 == 2) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x00c0, code lost:
    
        if (r9 == 4) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x00c3, code lost:
    
        if (r9 != 7) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x00c6, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x00c8, code lost:
    
        r18.f13497p = r8;
        r1 = 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x00cd, code lost:
    
        return 0;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x00f0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int c0() throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 252
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: j3.a.c0():int");
    }

    private void d0(int i8) {
        int i9 = this.f13500s;
        int[] iArr = this.f13499r;
        if (i9 == iArr.length) {
            int i10 = i9 * 2;
            this.f13499r = Arrays.copyOf(iArr, i10);
            this.f13502u = Arrays.copyOf(this.f13502u, i10);
            this.f13501t = (String[]) Arrays.copyOf(this.f13501t, i10);
        }
        int[] iArr2 = this.f13499r;
        int i11 = this.f13500s;
        this.f13500s = i11 + 1;
        iArr2[i11] = i8;
    }

    private void e() throws IOException {
        if (!this.f13489h) {
            throw l0("Use JsonReader.setLenient(true) to accept malformed JSON");
        }
    }

    private char e0() throws IOException {
        int i8;
        int i9;
        if (this.f13491j == this.f13492k && !r(1)) {
            throw l0("Unterminated escape sequence");
        }
        char[] cArr = this.f13490i;
        int i10 = this.f13491j;
        int i11 = i10 + 1;
        this.f13491j = i11;
        char c8 = cArr[i10];
        if (c8 == '\n') {
            this.f13493l++;
            this.f13494m = i11;
        } else if (c8 != '\"' && c8 != '\'' && c8 != '/' && c8 != '\\') {
            if (c8 == 'b') {
                return '\b';
            }
            if (c8 == 'f') {
                return '\f';
            }
            if (c8 == 'n') {
                return '\n';
            }
            if (c8 == 'r') {
                return '\r';
            }
            if (c8 == 't') {
                return '\t';
            }
            if (c8 != 'u') {
                throw l0("Invalid escape sequence");
            }
            if (i11 + 4 > this.f13492k && !r(4)) {
                throw l0("Unterminated escape sequence");
            }
            char c9 = 0;
            int i12 = this.f13491j;
            int i13 = i12 + 4;
            while (i12 < i13) {
                char c10 = this.f13490i[i12];
                char c11 = (char) (c9 << 4);
                if (c10 < '0' || c10 > '9') {
                    if (c10 >= 'a' && c10 <= 'f') {
                        i8 = c10 - 'a';
                    } else {
                        if (c10 < 'A' || c10 > 'F') {
                            throw new NumberFormatException("\\u" + new String(this.f13490i, this.f13491j, 4));
                        }
                        i8 = c10 - 'A';
                    }
                    i9 = i8 + 10;
                } else {
                    i9 = c10 - '0';
                }
                c9 = (char) (c11 + i9);
                i12++;
            }
            this.f13491j += 4;
            return c9;
        }
        return c8;
    }

    private void f() throws IOException {
        V(true);
        int i8 = this.f13491j - 1;
        this.f13491j = i8;
        char[] cArr = f13487v;
        if (i8 + cArr.length > this.f13492k && !r(cArr.length)) {
            return;
        }
        int i9 = 0;
        while (true) {
            char[] cArr2 = f13487v;
            if (i9 >= cArr2.length) {
                this.f13491j += cArr2.length;
                return;
            } else if (this.f13490i[this.f13491j + i9] != cArr2[i9]) {
                return;
            } else {
                i9++;
            }
        }
    }

    private void g0(char c8) throws IOException {
        char[] cArr = this.f13490i;
        while (true) {
            int i8 = this.f13491j;
            int i9 = this.f13492k;
            while (true) {
                if (i8 < i9) {
                    int i10 = i8 + 1;
                    char c9 = cArr[i8];
                    if (c9 == c8) {
                        this.f13491j = i10;
                        return;
                    }
                    if (c9 == '\\') {
                        this.f13491j = i10;
                        e0();
                        break;
                    } else {
                        if (c9 == '\n') {
                            this.f13493l++;
                            this.f13494m = i10;
                        }
                        i8 = i10;
                    }
                } else {
                    this.f13491j = i8;
                    if (!r(1)) {
                        throw l0("Unterminated string");
                    }
                }
            }
        }
    }

    private boolean h0(String str) throws IOException {
        int length = str.length();
        while (true) {
            if (this.f13491j + length > this.f13492k && !r(length)) {
                return false;
            }
            char[] cArr = this.f13490i;
            int i8 = this.f13491j;
            if (cArr[i8] != '\n') {
                for (int i9 = 0; i9 < length; i9++) {
                    if (this.f13490i[this.f13491j + i9] != str.charAt(i9)) {
                        break;
                    }
                }
                return true;
            }
            this.f13493l++;
            this.f13494m = i8 + 1;
            this.f13491j++;
        }
    }

    private void i0() throws IOException {
        char c8;
        do {
            if (this.f13491j >= this.f13492k && !r(1)) {
                return;
            }
            char[] cArr = this.f13490i;
            int i8 = this.f13491j;
            int i9 = i8 + 1;
            this.f13491j = i9;
            c8 = cArr[i8];
            if (c8 == '\n') {
                this.f13493l++;
                this.f13494m = i9;
                return;
            }
        } while (c8 != '\r');
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0048, code lost:
    
        e();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void j0() throws java.io.IOException {
        /*
            r4 = this;
        L0:
            r0 = 0
        L1:
            int r1 = r4.f13491j
            int r2 = r1 + r0
            int r3 = r4.f13492k
            if (r2 >= r3) goto L51
            char[] r2 = r4.f13490i
            int r1 = r1 + r0
            char r1 = r2[r1]
            r2 = 9
            if (r1 == r2) goto L4b
            r2 = 10
            if (r1 == r2) goto L4b
            r2 = 12
            if (r1 == r2) goto L4b
            r2 = 13
            if (r1 == r2) goto L4b
            r2 = 32
            if (r1 == r2) goto L4b
            r2 = 35
            if (r1 == r2) goto L48
            r2 = 44
            if (r1 == r2) goto L4b
            r2 = 47
            if (r1 == r2) goto L48
            r2 = 61
            if (r1 == r2) goto L48
            r2 = 123(0x7b, float:1.72E-43)
            if (r1 == r2) goto L4b
            r2 = 125(0x7d, float:1.75E-43)
            if (r1 == r2) goto L4b
            r2 = 58
            if (r1 == r2) goto L4b
            r2 = 59
            if (r1 == r2) goto L48
            switch(r1) {
                case 91: goto L4b;
                case 92: goto L48;
                case 93: goto L4b;
                default: goto L45;
            }
        L45:
            int r0 = r0 + 1
            goto L1
        L48:
            r4.e()
        L4b:
            int r1 = r4.f13491j
            int r1 = r1 + r0
            r4.f13491j = r1
            return
        L51:
            int r1 = r1 + r0
            r4.f13491j = r1
            r0 = 1
            boolean r0 = r4.r(r0)
            if (r0 != 0) goto L0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: j3.a.j0():void");
    }

    private IOException l0(String str) throws IOException {
        throw new d(str + F());
    }

    private boolean r(int i8) throws IOException {
        int i9;
        int i10;
        char[] cArr = this.f13490i;
        int i11 = this.f13494m;
        int i12 = this.f13491j;
        this.f13494m = i11 - i12;
        int i13 = this.f13492k;
        if (i13 != i12) {
            int i14 = i13 - i12;
            this.f13492k = i14;
            System.arraycopy(cArr, i12, cArr, 0, i14);
        } else {
            this.f13492k = 0;
        }
        this.f13491j = 0;
        do {
            Reader reader = this.f13488g;
            int i15 = this.f13492k;
            int i16 = reader.read(cArr, i15, cArr.length - i15);
            if (i16 == -1) {
                return false;
            }
            i9 = this.f13492k + i16;
            this.f13492k = i9;
            if (this.f13493l == 0 && (i10 = this.f13494m) == 0 && i9 > 0 && cArr[0] == 65279) {
                this.f13491j++;
                this.f13494m = i10 + 1;
                i8++;
            }
        } while (i9 < i8);
        return true;
    }

    String F() {
        return " at line " + (this.f13493l + 1) + " column " + ((this.f13491j - this.f13494m) + 1) + " path " + t();
    }

    public boolean K() throws IOException {
        int iH = this.f13495n;
        if (iH == 0) {
            iH = h();
        }
        if (iH == 5) {
            this.f13495n = 0;
            int[] iArr = this.f13502u;
            int i8 = this.f13500s - 1;
            iArr[i8] = iArr[i8] + 1;
            return true;
        }
        if (iH == 6) {
            this.f13495n = 0;
            int[] iArr2 = this.f13502u;
            int i9 = this.f13500s - 1;
            iArr2[i9] = iArr2[i9] + 1;
            return false;
        }
        throw new IllegalStateException("Expected a boolean but was " + a0() + F());
    }

    public double L() throws IOException, NumberFormatException {
        String strX;
        int iH = this.f13495n;
        if (iH == 0) {
            iH = h();
        }
        if (iH == 15) {
            this.f13495n = 0;
            int[] iArr = this.f13502u;
            int i8 = this.f13500s - 1;
            iArr[i8] = iArr[i8] + 1;
            return this.f13496o;
        }
        if (iH == 16) {
            this.f13498q = new String(this.f13490i, this.f13491j, this.f13497p);
            this.f13491j += this.f13497p;
        } else {
            if (iH == 8 || iH == 9) {
                strX = X(iH == 8 ? '\'' : '\"');
            } else if (iH == 10) {
                strX = Z();
            } else if (iH != 11) {
                throw new IllegalStateException("Expected a double but was " + a0() + F());
            }
            this.f13498q = strX;
        }
        this.f13495n = 11;
        double d8 = Double.parseDouble(this.f13498q);
        if (!this.f13489h && (Double.isNaN(d8) || Double.isInfinite(d8))) {
            throw new d("JSON forbids NaN and infinities: " + d8 + F());
        }
        this.f13498q = null;
        this.f13495n = 0;
        int[] iArr2 = this.f13502u;
        int i9 = this.f13500s - 1;
        iArr2[i9] = iArr2[i9] + 1;
        return d8;
    }

    public int M() throws IOException, NumberFormatException {
        String strX;
        int iH = this.f13495n;
        if (iH == 0) {
            iH = h();
        }
        if (iH == 15) {
            long j8 = this.f13496o;
            int i8 = (int) j8;
            if (j8 == i8) {
                this.f13495n = 0;
                int[] iArr = this.f13502u;
                int i9 = this.f13500s - 1;
                iArr[i9] = iArr[i9] + 1;
                return i8;
            }
            throw new NumberFormatException("Expected an int but was " + this.f13496o + F());
        }
        if (iH == 16) {
            this.f13498q = new String(this.f13490i, this.f13491j, this.f13497p);
            this.f13491j += this.f13497p;
        } else {
            if (iH != 8 && iH != 9 && iH != 10) {
                throw new IllegalStateException("Expected an int but was " + a0() + F());
            }
            if (iH == 10) {
                strX = Z();
            } else {
                strX = X(iH == 8 ? '\'' : '\"');
            }
            this.f13498q = strX;
            try {
                int i10 = Integer.parseInt(this.f13498q);
                this.f13495n = 0;
                int[] iArr2 = this.f13502u;
                int i11 = this.f13500s - 1;
                iArr2[i11] = iArr2[i11] + 1;
                return i10;
            } catch (NumberFormatException unused) {
            }
        }
        this.f13495n = 11;
        double d8 = Double.parseDouble(this.f13498q);
        int i12 = (int) d8;
        if (i12 != d8) {
            throw new NumberFormatException("Expected an int but was " + this.f13498q + F());
        }
        this.f13498q = null;
        this.f13495n = 0;
        int[] iArr3 = this.f13502u;
        int i13 = this.f13500s - 1;
        iArr3[i13] = iArr3[i13] + 1;
        return i12;
    }

    public long N() throws IOException, NumberFormatException {
        String strX;
        int iH = this.f13495n;
        if (iH == 0) {
            iH = h();
        }
        if (iH == 15) {
            this.f13495n = 0;
            int[] iArr = this.f13502u;
            int i8 = this.f13500s - 1;
            iArr[i8] = iArr[i8] + 1;
            return this.f13496o;
        }
        if (iH == 16) {
            this.f13498q = new String(this.f13490i, this.f13491j, this.f13497p);
            this.f13491j += this.f13497p;
        } else {
            if (iH != 8 && iH != 9 && iH != 10) {
                throw new IllegalStateException("Expected a long but was " + a0() + F());
            }
            if (iH == 10) {
                strX = Z();
            } else {
                strX = X(iH == 8 ? '\'' : '\"');
            }
            this.f13498q = strX;
            try {
                long j8 = Long.parseLong(this.f13498q);
                this.f13495n = 0;
                int[] iArr2 = this.f13502u;
                int i9 = this.f13500s - 1;
                iArr2[i9] = iArr2[i9] + 1;
                return j8;
            } catch (NumberFormatException unused) {
            }
        }
        this.f13495n = 11;
        double d8 = Double.parseDouble(this.f13498q);
        long j9 = (long) d8;
        if (j9 != d8) {
            throw new NumberFormatException("Expected a long but was " + this.f13498q + F());
        }
        this.f13498q = null;
        this.f13495n = 0;
        int[] iArr3 = this.f13502u;
        int i10 = this.f13500s - 1;
        iArr3[i10] = iArr3[i10] + 1;
        return j9;
    }

    public String U() throws IOException {
        char c8;
        String strX;
        int iH = this.f13495n;
        if (iH == 0) {
            iH = h();
        }
        if (iH == 14) {
            strX = Z();
        } else {
            if (iH == 12) {
                c8 = '\'';
            } else {
                if (iH != 13) {
                    throw new IllegalStateException("Expected a name but was " + a0() + F());
                }
                c8 = '\"';
            }
            strX = X(c8);
        }
        this.f13495n = 0;
        this.f13501t[this.f13500s - 1] = strX;
        return strX;
    }

    public void W() throws IOException {
        int iH = this.f13495n;
        if (iH == 0) {
            iH = h();
        }
        if (iH == 7) {
            this.f13495n = 0;
            int[] iArr = this.f13502u;
            int i8 = this.f13500s - 1;
            iArr[i8] = iArr[i8] + 1;
            return;
        }
        throw new IllegalStateException("Expected null but was " + a0() + F());
    }

    public String Y() throws IOException {
        String str;
        char c8;
        int iH = this.f13495n;
        if (iH == 0) {
            iH = h();
        }
        if (iH == 10) {
            str = Z();
        } else {
            if (iH == 8) {
                c8 = '\'';
            } else if (iH == 9) {
                c8 = '\"';
            } else if (iH == 11) {
                str = this.f13498q;
                this.f13498q = null;
            } else if (iH == 15) {
                str = Long.toString(this.f13496o);
            } else {
                if (iH != 16) {
                    throw new IllegalStateException("Expected a string but was " + a0() + F());
                }
                str = new String(this.f13490i, this.f13491j, this.f13497p);
                this.f13491j += this.f13497p;
            }
            str = X(c8);
        }
        this.f13495n = 0;
        int[] iArr = this.f13502u;
        int i8 = this.f13500s - 1;
        iArr[i8] = iArr[i8] + 1;
        return str;
    }

    public void a() throws IOException {
        int iH = this.f13495n;
        if (iH == 0) {
            iH = h();
        }
        if (iH == 3) {
            d0(1);
            this.f13502u[this.f13500s - 1] = 0;
            this.f13495n = 0;
        } else {
            throw new IllegalStateException("Expected BEGIN_ARRAY but was " + a0() + F());
        }
    }

    public b a0() throws IOException {
        int iH = this.f13495n;
        if (iH == 0) {
            iH = h();
        }
        switch (iH) {
            case 1:
                return b.BEGIN_OBJECT;
            case 2:
                return b.END_OBJECT;
            case 3:
                return b.BEGIN_ARRAY;
            case 4:
                return b.END_ARRAY;
            case 5:
            case 6:
                return b.BOOLEAN;
            case 7:
                return b.NULL;
            case 8:
            case 9:
            case 10:
            case 11:
                return b.STRING;
            case 12:
            case 13:
            case 14:
                return b.NAME;
            case 15:
            case 16:
                return b.NUMBER;
            case 17:
                return b.END_DOCUMENT;
            default:
                throw new AssertionError();
        }
    }

    public void b() throws IOException {
        int iH = this.f13495n;
        if (iH == 0) {
            iH = h();
        }
        if (iH == 1) {
            d0(3);
            this.f13495n = 0;
        } else {
            throw new IllegalStateException("Expected BEGIN_OBJECT but was " + a0() + F());
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f13495n = 0;
        this.f13499r[0] = 8;
        this.f13500s = 1;
        this.f13488g.close();
    }

    public final void f0(boolean z8) {
        this.f13489h = z8;
    }

    int h() throws IOException {
        int i8;
        int iV;
        int[] iArr = this.f13499r;
        int i9 = this.f13500s;
        int i10 = iArr[i9 - 1];
        if (i10 == 1) {
            iArr[i9 - 1] = 2;
        } else {
            if (i10 != 2) {
                if (i10 == 3 || i10 == 5) {
                    iArr[i9 - 1] = 4;
                    if (i10 == 5 && (iV = V(true)) != 44) {
                        if (iV != 59) {
                            if (iV != 125) {
                                throw l0("Unterminated object");
                            }
                            this.f13495n = 2;
                            return 2;
                        }
                        e();
                    }
                    int iV2 = V(true);
                    if (iV2 == 34) {
                        i8 = 13;
                    } else if (iV2 == 39) {
                        e();
                        i8 = 12;
                    } else {
                        if (iV2 == 125) {
                            if (i10 == 5) {
                                throw l0("Expected name");
                            }
                            this.f13495n = 2;
                            return 2;
                        }
                        e();
                        this.f13491j--;
                        if (!C((char) iV2)) {
                            throw l0("Expected name");
                        }
                        i8 = 14;
                    }
                } else if (i10 == 4) {
                    iArr[i9 - 1] = 5;
                    int iV3 = V(true);
                    if (iV3 != 58) {
                        if (iV3 != 61) {
                            throw l0("Expected ':'");
                        }
                        e();
                        if (this.f13491j < this.f13492k || r(1)) {
                            char[] cArr = this.f13490i;
                            int i11 = this.f13491j;
                            if (cArr[i11] == '>') {
                                this.f13491j = i11 + 1;
                            }
                        }
                    }
                } else if (i10 == 6) {
                    if (this.f13489h) {
                        f();
                    }
                    this.f13499r[this.f13500s - 1] = 7;
                } else if (i10 == 7) {
                    if (V(false) == -1) {
                        i8 = 17;
                    } else {
                        e();
                        this.f13491j--;
                    }
                } else if (i10 == 8) {
                    throw new IllegalStateException("JsonReader is closed");
                }
                this.f13495n = i8;
                return i8;
            }
            int iV4 = V(true);
            if (iV4 != 44) {
                if (iV4 != 59) {
                    if (iV4 != 93) {
                        throw l0("Unterminated array");
                    }
                    this.f13495n = 4;
                    return 4;
                }
                e();
            }
        }
        int iV5 = V(true);
        if (iV5 != 34) {
            if (iV5 == 39) {
                e();
                this.f13495n = 8;
                return 8;
            }
            if (iV5 != 44 && iV5 != 59) {
                if (iV5 == 91) {
                    this.f13495n = 3;
                    return 3;
                }
                if (iV5 != 93) {
                    if (iV5 == 123) {
                        this.f13495n = 1;
                        return 1;
                    }
                    this.f13491j--;
                    int iB0 = b0();
                    if (iB0 != 0) {
                        return iB0;
                    }
                    int iC0 = c0();
                    if (iC0 != 0) {
                        return iC0;
                    }
                    if (!C(this.f13490i[this.f13491j])) {
                        throw l0("Expected value");
                    }
                    e();
                    i8 = 10;
                } else if (i10 == 1) {
                    this.f13495n = 4;
                    return 4;
                }
            }
            if (i10 != 1 && i10 != 2) {
                throw l0("Unexpected value");
            }
            e();
            this.f13491j--;
            this.f13495n = 7;
            return 7;
        }
        i8 = 9;
        this.f13495n = i8;
        return i8;
    }

    public void k0() throws IOException {
        char c8;
        int i8 = 0;
        do {
            int iH = this.f13495n;
            if (iH == 0) {
                iH = h();
            }
            if (iH == 3) {
                d0(1);
            } else if (iH == 1) {
                d0(3);
            } else {
                if (iH == 4 || iH == 2) {
                    this.f13500s--;
                    i8--;
                } else if (iH == 14 || iH == 10) {
                    j0();
                } else {
                    if (iH == 8 || iH == 12) {
                        c8 = '\'';
                    } else if (iH == 9 || iH == 13) {
                        c8 = '\"';
                    } else if (iH == 16) {
                        this.f13491j += this.f13497p;
                    }
                    g0(c8);
                }
                this.f13495n = 0;
            }
            i8++;
            this.f13495n = 0;
        } while (i8 != 0);
        int[] iArr = this.f13502u;
        int i9 = this.f13500s;
        int i10 = i9 - 1;
        iArr[i10] = iArr[i10] + 1;
        this.f13501t[i9 - 1] = "null";
    }

    public void l() throws IOException {
        int iH = this.f13495n;
        if (iH == 0) {
            iH = h();
        }
        if (iH != 4) {
            throw new IllegalStateException("Expected END_ARRAY but was " + a0() + F());
        }
        int i8 = this.f13500s - 1;
        this.f13500s = i8;
        int[] iArr = this.f13502u;
        int i9 = i8 - 1;
        iArr[i9] = iArr[i9] + 1;
        this.f13495n = 0;
    }

    public void o() throws IOException {
        int iH = this.f13495n;
        if (iH == 0) {
            iH = h();
        }
        if (iH != 2) {
            throw new IllegalStateException("Expected END_OBJECT but was " + a0() + F());
        }
        int i8 = this.f13500s - 1;
        this.f13500s = i8;
        this.f13501t[i8] = null;
        int[] iArr = this.f13502u;
        int i9 = i8 - 1;
        iArr[i9] = iArr[i9] + 1;
        this.f13495n = 0;
    }

    public String t() {
        StringBuilder sb = new StringBuilder();
        sb.append('$');
        int i8 = this.f13500s;
        for (int i9 = 0; i9 < i8; i9++) {
            int i10 = this.f13499r[i9];
            if (i10 == 1 || i10 == 2) {
                sb.append('[');
                sb.append(this.f13502u[i9]);
                sb.append(']');
            } else if (i10 == 3 || i10 == 4 || i10 == 5) {
                sb.append('.');
                String[] strArr = this.f13501t;
                if (strArr[i9] != null) {
                    sb.append(strArr[i9]);
                }
            }
        }
        return sb.toString();
    }

    public String toString() {
        return getClass().getSimpleName() + F();
    }

    public boolean u() throws IOException {
        int iH = this.f13495n;
        if (iH == 0) {
            iH = h();
        }
        return (iH == 2 || iH == 4) ? false : true;
    }

    public final boolean y() {
        return this.f13489h;
    }
}

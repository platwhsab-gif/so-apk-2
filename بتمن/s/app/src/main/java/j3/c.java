package j3;

import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;
import java.util.Arrays;

/* loaded from: classes.dex */
public class c implements Closeable, Flushable {

    /* renamed from: p, reason: collision with root package name */
    private static final String[] f13503p = new String[128];

    /* renamed from: q, reason: collision with root package name */
    private static final String[] f13504q;

    /* renamed from: g, reason: collision with root package name */
    private final Writer f13505g;

    /* renamed from: h, reason: collision with root package name */
    private int[] f13506h = new int[32];

    /* renamed from: i, reason: collision with root package name */
    private int f13507i = 0;

    /* renamed from: j, reason: collision with root package name */
    private String f13508j;

    /* renamed from: k, reason: collision with root package name */
    private String f13509k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f13510l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f13511m;

    /* renamed from: n, reason: collision with root package name */
    private String f13512n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f13513o;

    static {
        for (int i8 = 0; i8 <= 31; i8++) {
            f13503p[i8] = String.format("\\u%04x", Integer.valueOf(i8));
        }
        String[] strArr = f13503p;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        String[] strArr2 = (String[]) strArr.clone();
        f13504q = strArr2;
        strArr2[60] = "\\u003c";
        strArr2[62] = "\\u003e";
        strArr2[38] = "\\u0026";
        strArr2[61] = "\\u003d";
        strArr2[39] = "\\u0027";
    }

    public c(Writer writer) {
        M(6);
        this.f13509k = ":";
        this.f13513o = true;
        if (writer == null) {
            throw new NullPointerException("out == null");
        }
        this.f13505g = writer;
    }

    private void C() throws IOException {
        if (this.f13508j == null) {
            return;
        }
        this.f13505g.write(10);
        int i8 = this.f13507i;
        for (int i9 = 1; i9 < i8; i9++) {
            this.f13505g.write(this.f13508j);
        }
    }

    private c K(int i8, char c8) throws IOException {
        b();
        M(i8);
        this.f13505g.write(c8);
        return this;
    }

    private int L() {
        int i8 = this.f13507i;
        if (i8 != 0) {
            return this.f13506h[i8 - 1];
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    private void M(int i8) {
        int i9 = this.f13507i;
        int[] iArr = this.f13506h;
        if (i9 == iArr.length) {
            this.f13506h = Arrays.copyOf(iArr, i9 * 2);
        }
        int[] iArr2 = this.f13506h;
        int i10 = this.f13507i;
        this.f13507i = i10 + 1;
        iArr2[i10] = i8;
    }

    private void N(int i8) {
        this.f13506h[this.f13507i - 1] = i8;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void Y(java.lang.String r9) throws java.io.IOException {
        /*
            r8 = this;
            boolean r0 = r8.f13511m
            if (r0 == 0) goto L7
            java.lang.String[] r0 = j3.c.f13504q
            goto L9
        L7:
            java.lang.String[] r0 = j3.c.f13503p
        L9:
            java.io.Writer r1 = r8.f13505g
            r2 = 34
            r1.write(r2)
            int r1 = r9.length()
            r3 = 0
            r4 = 0
        L16:
            if (r3 >= r1) goto L45
            char r5 = r9.charAt(r3)
            r6 = 128(0x80, float:1.8E-43)
            if (r5 >= r6) goto L25
            r5 = r0[r5]
            if (r5 != 0) goto L32
            goto L42
        L25:
            r6 = 8232(0x2028, float:1.1535E-41)
            if (r5 != r6) goto L2c
            java.lang.String r5 = "\\u2028"
            goto L32
        L2c:
            r6 = 8233(0x2029, float:1.1537E-41)
            if (r5 != r6) goto L42
            java.lang.String r5 = "\\u2029"
        L32:
            if (r4 >= r3) goto L3b
            java.io.Writer r6 = r8.f13505g
            int r7 = r3 - r4
            r6.write(r9, r4, r7)
        L3b:
            java.io.Writer r4 = r8.f13505g
            r4.write(r5)
            int r4 = r3 + 1
        L42:
            int r3 = r3 + 1
            goto L16
        L45:
            if (r4 >= r1) goto L4d
            java.io.Writer r0 = r8.f13505g
            int r1 = r1 - r4
            r0.write(r9, r4, r1)
        L4d:
            java.io.Writer r9 = r8.f13505g
            r9.write(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: j3.c.Y(java.lang.String):void");
    }

    private void a() throws IOException {
        int iL = L();
        if (iL == 5) {
            this.f13505g.write(44);
        } else if (iL != 3) {
            throw new IllegalStateException("Nesting problem.");
        }
        C();
        N(4);
    }

    private void b() throws IOException {
        int iL = L();
        if (iL == 1) {
            N(2);
        } else {
            if (iL != 2) {
                if (iL == 4) {
                    this.f13505g.append((CharSequence) this.f13509k);
                    N(5);
                    return;
                }
                if (iL != 6) {
                    if (iL != 7) {
                        throw new IllegalStateException("Nesting problem.");
                    }
                    if (!this.f13510l) {
                        throw new IllegalStateException("JSON must have only one top-level value.");
                    }
                }
                N(7);
                return;
            }
            this.f13505g.append(',');
        }
        C();
    }

    private void e0() throws IOException {
        if (this.f13512n != null) {
            a();
            Y(this.f13512n);
            this.f13512n = null;
        }
    }

    private c h(int i8, int i9, char c8) throws IOException {
        int iL = L();
        if (iL != i9 && iL != i8) {
            throw new IllegalStateException("Nesting problem.");
        }
        if (this.f13512n != null) {
            throw new IllegalStateException("Dangling name: " + this.f13512n);
        }
        this.f13507i--;
        if (iL == i9) {
            C();
        }
        this.f13505g.write(c8);
        return this;
    }

    public c F() throws IOException {
        if (this.f13512n != null) {
            if (!this.f13513o) {
                this.f13512n = null;
                return this;
            }
            e0();
        }
        b();
        this.f13505g.write("null");
        return this;
    }

    public final void U(boolean z8) {
        this.f13511m = z8;
    }

    public final void V(String str) {
        String str2;
        if (str.length() == 0) {
            this.f13508j = null;
            str2 = ":";
        } else {
            this.f13508j = str;
            str2 = ": ";
        }
        this.f13509k = str2;
    }

    public final void W(boolean z8) {
        this.f13510l = z8;
    }

    public final void X(boolean z8) {
        this.f13513o = z8;
    }

    public c Z(long j8) throws IOException {
        e0();
        b();
        this.f13505g.write(Long.toString(j8));
        return this;
    }

    public c a0(Boolean bool) throws IOException {
        if (bool == null) {
            return F();
        }
        e0();
        b();
        this.f13505g.write(bool.booleanValue() ? "true" : "false");
        return this;
    }

    public c b0(Number number) throws IOException {
        if (number == null) {
            return F();
        }
        e0();
        String string = number.toString();
        if (this.f13510l || !(string.equals("-Infinity") || string.equals("Infinity") || string.equals("NaN"))) {
            b();
            this.f13505g.append((CharSequence) string);
            return this;
        }
        throw new IllegalArgumentException("Numeric values must be finite, but was " + number);
    }

    public c c0(String str) throws IOException {
        if (str == null) {
            return F();
        }
        e0();
        b();
        Y(str);
        return this;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f13505g.close();
        int i8 = this.f13507i;
        if (i8 > 1 || (i8 == 1 && this.f13506h[i8 - 1] != 7)) {
            throw new IOException("Incomplete document");
        }
        this.f13507i = 0;
    }

    public c d0(boolean z8) throws IOException {
        e0();
        b();
        this.f13505g.write(z8 ? "true" : "false");
        return this;
    }

    public c e() throws IOException {
        e0();
        return K(1, '[');
    }

    public c f() throws IOException {
        e0();
        return K(3, '{');
    }

    public void flush() throws IOException {
        if (this.f13507i == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.f13505g.flush();
    }

    public c l() throws IOException {
        return h(1, 2, ']');
    }

    public c o() throws IOException {
        return h(3, 5, '}');
    }

    public final boolean r() {
        return this.f13513o;
    }

    public final boolean t() {
        return this.f13511m;
    }

    public boolean u() {
        return this.f13510l;
    }

    public c y(String str) throws IOException {
        if (str == null) {
            throw new NullPointerException("name == null");
        }
        if (this.f13512n != null) {
            throw new IllegalStateException();
        }
        if (this.f13507i == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.f13512n = str;
        return this;
    }
}

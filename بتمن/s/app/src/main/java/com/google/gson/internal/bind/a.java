package com.google.gson.internal.bind;

import com.google.gson.i;
import com.google.gson.n;
import com.google.gson.o;
import com.google.gson.q;
import java.io.IOException;
import java.io.Reader;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
public final class a extends j3.a {
    private static final Reader A = new C0085a();
    private static final Object B = new Object();

    /* renamed from: w, reason: collision with root package name */
    private Object[] f10739w;

    /* renamed from: x, reason: collision with root package name */
    private int f10740x;

    /* renamed from: y, reason: collision with root package name */
    private String[] f10741y;

    /* renamed from: z, reason: collision with root package name */
    private int[] f10742z;

    /* renamed from: com.google.gson.internal.bind.a$a, reason: collision with other inner class name */
    class C0085a extends Reader {
        C0085a() {
        }

        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            throw new AssertionError();
        }

        @Override // java.io.Reader
        public int read(char[] cArr, int i8, int i9) throws IOException {
            throw new AssertionError();
        }
    }

    private String F() {
        return " at path " + t();
    }

    private void m0(j3.b bVar) throws IOException {
        if (a0() == bVar) {
            return;
        }
        throw new IllegalStateException("Expected " + bVar + " but was " + a0() + F());
    }

    private Object n0() {
        return this.f10739w[this.f10740x - 1];
    }

    private Object o0() {
        Object[] objArr = this.f10739w;
        int i8 = this.f10740x - 1;
        this.f10740x = i8;
        Object obj = objArr[i8];
        objArr[i8] = null;
        return obj;
    }

    private void q0(Object obj) {
        int i8 = this.f10740x;
        Object[] objArr = this.f10739w;
        if (i8 == objArr.length) {
            int i9 = i8 * 2;
            this.f10739w = Arrays.copyOf(objArr, i9);
            this.f10742z = Arrays.copyOf(this.f10742z, i9);
            this.f10741y = (String[]) Arrays.copyOf(this.f10741y, i9);
        }
        Object[] objArr2 = this.f10739w;
        int i10 = this.f10740x;
        this.f10740x = i10 + 1;
        objArr2[i10] = obj;
    }

    @Override // j3.a
    public boolean K() throws IOException {
        m0(j3.b.BOOLEAN);
        boolean zK = ((q) o0()).k();
        int i8 = this.f10740x;
        if (i8 > 0) {
            int[] iArr = this.f10742z;
            int i9 = i8 - 1;
            iArr[i9] = iArr[i9] + 1;
        }
        return zK;
    }

    @Override // j3.a
    public double L() throws IOException {
        j3.b bVarA0 = a0();
        j3.b bVar = j3.b.NUMBER;
        if (bVarA0 != bVar && bVarA0 != j3.b.STRING) {
            throw new IllegalStateException("Expected " + bVar + " but was " + bVarA0 + F());
        }
        double dL = ((q) n0()).l();
        if (!y() && (Double.isNaN(dL) || Double.isInfinite(dL))) {
            throw new NumberFormatException("JSON forbids NaN and infinities: " + dL);
        }
        o0();
        int i8 = this.f10740x;
        if (i8 > 0) {
            int[] iArr = this.f10742z;
            int i9 = i8 - 1;
            iArr[i9] = iArr[i9] + 1;
        }
        return dL;
    }

    @Override // j3.a
    public int M() throws IOException {
        j3.b bVarA0 = a0();
        j3.b bVar = j3.b.NUMBER;
        if (bVarA0 != bVar && bVarA0 != j3.b.STRING) {
            throw new IllegalStateException("Expected " + bVar + " but was " + bVarA0 + F());
        }
        int iM = ((q) n0()).m();
        o0();
        int i8 = this.f10740x;
        if (i8 > 0) {
            int[] iArr = this.f10742z;
            int i9 = i8 - 1;
            iArr[i9] = iArr[i9] + 1;
        }
        return iM;
    }

    @Override // j3.a
    public long N() throws IOException {
        j3.b bVarA0 = a0();
        j3.b bVar = j3.b.NUMBER;
        if (bVarA0 != bVar && bVarA0 != j3.b.STRING) {
            throw new IllegalStateException("Expected " + bVar + " but was " + bVarA0 + F());
        }
        long jN = ((q) n0()).n();
        o0();
        int i8 = this.f10740x;
        if (i8 > 0) {
            int[] iArr = this.f10742z;
            int i9 = i8 - 1;
            iArr[i9] = iArr[i9] + 1;
        }
        return jN;
    }

    @Override // j3.a
    public String U() throws IOException {
        m0(j3.b.NAME);
        Map.Entry entry = (Map.Entry) ((Iterator) n0()).next();
        String str = (String) entry.getKey();
        this.f10741y[this.f10740x - 1] = str;
        q0(entry.getValue());
        return str;
    }

    @Override // j3.a
    public void W() throws IOException {
        m0(j3.b.NULL);
        o0();
        int i8 = this.f10740x;
        if (i8 > 0) {
            int[] iArr = this.f10742z;
            int i9 = i8 - 1;
            iArr[i9] = iArr[i9] + 1;
        }
    }

    @Override // j3.a
    public String Y() throws IOException {
        j3.b bVarA0 = a0();
        j3.b bVar = j3.b.STRING;
        if (bVarA0 == bVar || bVarA0 == j3.b.NUMBER) {
            String strD = ((q) o0()).d();
            int i8 = this.f10740x;
            if (i8 > 0) {
                int[] iArr = this.f10742z;
                int i9 = i8 - 1;
                iArr[i9] = iArr[i9] + 1;
            }
            return strD;
        }
        throw new IllegalStateException("Expected " + bVar + " but was " + bVarA0 + F());
    }

    @Override // j3.a
    public void a() throws IOException {
        m0(j3.b.BEGIN_ARRAY);
        q0(((i) n0()).iterator());
        this.f10742z[this.f10740x - 1] = 0;
    }

    @Override // j3.a
    public j3.b a0() throws IOException {
        if (this.f10740x == 0) {
            return j3.b.END_DOCUMENT;
        }
        Object objN0 = n0();
        if (objN0 instanceof Iterator) {
            boolean z8 = this.f10739w[this.f10740x - 2] instanceof o;
            Iterator it = (Iterator) objN0;
            if (!it.hasNext()) {
                return z8 ? j3.b.END_OBJECT : j3.b.END_ARRAY;
            }
            if (z8) {
                return j3.b.NAME;
            }
            q0(it.next());
            return a0();
        }
        if (objN0 instanceof o) {
            return j3.b.BEGIN_OBJECT;
        }
        if (objN0 instanceof i) {
            return j3.b.BEGIN_ARRAY;
        }
        if (!(objN0 instanceof q)) {
            if (objN0 instanceof n) {
                return j3.b.NULL;
            }
            if (objN0 == B) {
                throw new IllegalStateException("JsonReader is closed");
            }
            throw new AssertionError();
        }
        q qVar = (q) objN0;
        if (qVar.s()) {
            return j3.b.STRING;
        }
        if (qVar.p()) {
            return j3.b.BOOLEAN;
        }
        if (qVar.r()) {
            return j3.b.NUMBER;
        }
        throw new AssertionError();
    }

    @Override // j3.a
    public void b() throws IOException {
        m0(j3.b.BEGIN_OBJECT);
        q0(((o) n0()).l().iterator());
    }

    @Override // j3.a, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f10739w = new Object[]{B};
        this.f10740x = 1;
    }

    @Override // j3.a
    public void k0() throws IOException {
        if (a0() == j3.b.NAME) {
            U();
            this.f10741y[this.f10740x - 2] = "null";
        } else {
            o0();
            int i8 = this.f10740x;
            if (i8 > 0) {
                this.f10741y[i8 - 1] = "null";
            }
        }
        int i9 = this.f10740x;
        if (i9 > 0) {
            int[] iArr = this.f10742z;
            int i10 = i9 - 1;
            iArr[i10] = iArr[i10] + 1;
        }
    }

    @Override // j3.a
    public void l() throws IOException {
        m0(j3.b.END_ARRAY);
        o0();
        o0();
        int i8 = this.f10740x;
        if (i8 > 0) {
            int[] iArr = this.f10742z;
            int i9 = i8 - 1;
            iArr[i9] = iArr[i9] + 1;
        }
    }

    @Override // j3.a
    public void o() throws IOException {
        m0(j3.b.END_OBJECT);
        o0();
        o0();
        int i8 = this.f10740x;
        if (i8 > 0) {
            int[] iArr = this.f10742z;
            int i9 = i8 - 1;
            iArr[i9] = iArr[i9] + 1;
        }
    }

    public void p0() throws IOException {
        m0(j3.b.NAME);
        Map.Entry entry = (Map.Entry) ((Iterator) n0()).next();
        q0(entry.getValue());
        q0(new q((String) entry.getKey()));
    }

    @Override // j3.a
    public String t() {
        StringBuilder sb = new StringBuilder();
        sb.append('$');
        int i8 = 0;
        while (i8 < this.f10740x) {
            Object[] objArr = this.f10739w;
            if (objArr[i8] instanceof i) {
                i8++;
                if (objArr[i8] instanceof Iterator) {
                    sb.append('[');
                    sb.append(this.f10742z[i8]);
                    sb.append(']');
                }
            } else if (objArr[i8] instanceof o) {
                i8++;
                if (objArr[i8] instanceof Iterator) {
                    sb.append('.');
                    String[] strArr = this.f10741y;
                    if (strArr[i8] != null) {
                        sb.append(strArr[i8]);
                    }
                }
            }
            i8++;
        }
        return sb.toString();
    }

    @Override // j3.a
    public String toString() {
        return a.class.getSimpleName();
    }

    @Override // j3.a
    public boolean u() throws IOException {
        j3.b bVarA0 = a0();
        return (bVarA0 == j3.b.END_OBJECT || bVarA0 == j3.b.END_ARRAY) ? false : true;
    }
}

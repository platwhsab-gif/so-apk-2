package m;

/* loaded from: classes.dex */
public class d<E> implements Cloneable {

    /* renamed from: k, reason: collision with root package name */
    private static final Object f14442k = new Object();

    /* renamed from: g, reason: collision with root package name */
    private boolean f14443g;

    /* renamed from: h, reason: collision with root package name */
    private long[] f14444h;

    /* renamed from: i, reason: collision with root package name */
    private Object[] f14445i;

    /* renamed from: j, reason: collision with root package name */
    private int f14446j;

    public d() {
        this(10);
    }

    public d(int i8) {
        this.f14443g = false;
        if (i8 == 0) {
            this.f14444h = c.f14440b;
            this.f14445i = c.f14441c;
        } else {
            int iF = c.f(i8);
            this.f14444h = new long[iF];
            this.f14445i = new Object[iF];
        }
    }

    private void g() {
        int i8 = this.f14446j;
        long[] jArr = this.f14444h;
        Object[] objArr = this.f14445i;
        int i9 = 0;
        for (int i10 = 0; i10 < i8; i10++) {
            Object obj = objArr[i10];
            if (obj != f14442k) {
                if (i10 != i9) {
                    jArr[i9] = jArr[i10];
                    objArr[i9] = obj;
                    objArr[i10] = null;
                }
                i9++;
            }
        }
        this.f14443g = false;
        this.f14446j = i9;
    }

    public void c(long j8, E e8) {
        int i8 = this.f14446j;
        if (i8 != 0 && j8 <= this.f14444h[i8 - 1]) {
            m(j8, e8);
            return;
        }
        if (this.f14443g && i8 >= this.f14444h.length) {
            g();
        }
        int i9 = this.f14446j;
        if (i9 >= this.f14444h.length) {
            int iF = c.f(i9 + 1);
            long[] jArr = new long[iF];
            Object[] objArr = new Object[iF];
            long[] jArr2 = this.f14444h;
            System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
            Object[] objArr2 = this.f14445i;
            System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
            this.f14444h = jArr;
            this.f14445i = objArr;
        }
        this.f14444h[i9] = j8;
        this.f14445i[i9] = e8;
        this.f14446j = i9 + 1;
    }

    public void d() {
        int i8 = this.f14446j;
        Object[] objArr = this.f14445i;
        for (int i9 = 0; i9 < i8; i9++) {
            objArr[i9] = null;
        }
        this.f14446j = 0;
        this.f14443g = false;
    }

    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public d<E> clone() {
        try {
            d<E> dVar = (d) super.clone();
            dVar.f14444h = (long[]) this.f14444h.clone();
            dVar.f14445i = (Object[]) this.f14445i.clone();
            return dVar;
        } catch (CloneNotSupportedException e8) {
            throw new AssertionError(e8);
        }
    }

    public E h(long j8) {
        return i(j8, null);
    }

    public E i(long j8, E e8) {
        int iB = c.b(this.f14444h, this.f14446j, j8);
        if (iB >= 0) {
            Object[] objArr = this.f14445i;
            if (objArr[iB] != f14442k) {
                return (E) objArr[iB];
            }
        }
        return e8;
    }

    public int j(long j8) {
        if (this.f14443g) {
            g();
        }
        return c.b(this.f14444h, this.f14446j, j8);
    }

    public long k(int i8) {
        if (this.f14443g) {
            g();
        }
        return this.f14444h[i8];
    }

    public void m(long j8, E e8) {
        int iB = c.b(this.f14444h, this.f14446j, j8);
        if (iB >= 0) {
            this.f14445i[iB] = e8;
            return;
        }
        int iB2 = iB ^ (-1);
        int i8 = this.f14446j;
        if (iB2 < i8) {
            Object[] objArr = this.f14445i;
            if (objArr[iB2] == f14442k) {
                this.f14444h[iB2] = j8;
                objArr[iB2] = e8;
                return;
            }
        }
        if (this.f14443g && i8 >= this.f14444h.length) {
            g();
            iB2 = c.b(this.f14444h, this.f14446j, j8) ^ (-1);
        }
        int i9 = this.f14446j;
        if (i9 >= this.f14444h.length) {
            int iF = c.f(i9 + 1);
            long[] jArr = new long[iF];
            Object[] objArr2 = new Object[iF];
            long[] jArr2 = this.f14444h;
            System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
            Object[] objArr3 = this.f14445i;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.f14444h = jArr;
            this.f14445i = objArr2;
        }
        int i10 = this.f14446j;
        if (i10 - iB2 != 0) {
            long[] jArr3 = this.f14444h;
            int i11 = iB2 + 1;
            System.arraycopy(jArr3, iB2, jArr3, i11, i10 - iB2);
            Object[] objArr4 = this.f14445i;
            System.arraycopy(objArr4, iB2, objArr4, i11, this.f14446j - iB2);
        }
        this.f14444h[iB2] = j8;
        this.f14445i[iB2] = e8;
        this.f14446j++;
    }

    public void n(long j8) {
        int iB = c.b(this.f14444h, this.f14446j, j8);
        if (iB >= 0) {
            Object[] objArr = this.f14445i;
            Object obj = objArr[iB];
            Object obj2 = f14442k;
            if (obj != obj2) {
                objArr[iB] = obj2;
                this.f14443g = true;
            }
        }
    }

    public int p() {
        if (this.f14443g) {
            g();
        }
        return this.f14446j;
    }

    public E q(int i8) {
        if (this.f14443g) {
            g();
        }
        return (E) this.f14445i[i8];
    }

    public String toString() {
        if (p() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f14446j * 28);
        sb.append('{');
        for (int i8 = 0; i8 < this.f14446j; i8++) {
            if (i8 > 0) {
                sb.append(", ");
            }
            sb.append(k(i8));
            sb.append('=');
            E eQ = q(i8);
            if (eQ != this) {
                sb.append(eQ);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}

package m;

/* loaded from: classes.dex */
public class h<E> implements Cloneable {

    /* renamed from: k, reason: collision with root package name */
    private static final Object f14477k = new Object();

    /* renamed from: g, reason: collision with root package name */
    private boolean f14478g;

    /* renamed from: h, reason: collision with root package name */
    private int[] f14479h;

    /* renamed from: i, reason: collision with root package name */
    private Object[] f14480i;

    /* renamed from: j, reason: collision with root package name */
    private int f14481j;

    public h() {
        this(10);
    }

    public h(int i8) {
        this.f14478g = false;
        if (i8 == 0) {
            this.f14479h = c.f14439a;
            this.f14480i = c.f14441c;
        } else {
            int iE = c.e(i8);
            this.f14479h = new int[iE];
            this.f14480i = new Object[iE];
        }
    }

    private void g() {
        int i8 = this.f14481j;
        int[] iArr = this.f14479h;
        Object[] objArr = this.f14480i;
        int i9 = 0;
        for (int i10 = 0; i10 < i8; i10++) {
            Object obj = objArr[i10];
            if (obj != f14477k) {
                if (i10 != i9) {
                    iArr[i9] = iArr[i10];
                    objArr[i9] = obj;
                    objArr[i10] = null;
                }
                i9++;
            }
        }
        this.f14478g = false;
        this.f14481j = i9;
    }

    public void c(int i8, E e8) {
        int i9 = this.f14481j;
        if (i9 != 0 && i8 <= this.f14479h[i9 - 1]) {
            k(i8, e8);
            return;
        }
        if (this.f14478g && i9 >= this.f14479h.length) {
            g();
        }
        int i10 = this.f14481j;
        if (i10 >= this.f14479h.length) {
            int iE = c.e(i10 + 1);
            int[] iArr = new int[iE];
            Object[] objArr = new Object[iE];
            int[] iArr2 = this.f14479h;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            Object[] objArr2 = this.f14480i;
            System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
            this.f14479h = iArr;
            this.f14480i = objArr;
        }
        this.f14479h[i10] = i8;
        this.f14480i[i10] = e8;
        this.f14481j = i10 + 1;
    }

    public void d() {
        int i8 = this.f14481j;
        Object[] objArr = this.f14480i;
        for (int i9 = 0; i9 < i8; i9++) {
            objArr[i9] = null;
        }
        this.f14481j = 0;
        this.f14478g = false;
    }

    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public h<E> clone() {
        try {
            h<E> hVar = (h) super.clone();
            hVar.f14479h = (int[]) this.f14479h.clone();
            hVar.f14480i = (Object[]) this.f14480i.clone();
            return hVar;
        } catch (CloneNotSupportedException e8) {
            throw new AssertionError(e8);
        }
    }

    public E h(int i8) {
        return i(i8, null);
    }

    public E i(int i8, E e8) {
        int iA = c.a(this.f14479h, this.f14481j, i8);
        if (iA >= 0) {
            Object[] objArr = this.f14480i;
            if (objArr[iA] != f14477k) {
                return (E) objArr[iA];
            }
        }
        return e8;
    }

    public int j(int i8) {
        if (this.f14478g) {
            g();
        }
        return this.f14479h[i8];
    }

    public void k(int i8, E e8) {
        int iA = c.a(this.f14479h, this.f14481j, i8);
        if (iA >= 0) {
            this.f14480i[iA] = e8;
            return;
        }
        int iA2 = iA ^ (-1);
        int i9 = this.f14481j;
        if (iA2 < i9) {
            Object[] objArr = this.f14480i;
            if (objArr[iA2] == f14477k) {
                this.f14479h[iA2] = i8;
                objArr[iA2] = e8;
                return;
            }
        }
        if (this.f14478g && i9 >= this.f14479h.length) {
            g();
            iA2 = c.a(this.f14479h, this.f14481j, i8) ^ (-1);
        }
        int i10 = this.f14481j;
        if (i10 >= this.f14479h.length) {
            int iE = c.e(i10 + 1);
            int[] iArr = new int[iE];
            Object[] objArr2 = new Object[iE];
            int[] iArr2 = this.f14479h;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            Object[] objArr3 = this.f14480i;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.f14479h = iArr;
            this.f14480i = objArr2;
        }
        int i11 = this.f14481j;
        if (i11 - iA2 != 0) {
            int[] iArr3 = this.f14479h;
            int i12 = iA2 + 1;
            System.arraycopy(iArr3, iA2, iArr3, i12, i11 - iA2);
            Object[] objArr4 = this.f14480i;
            System.arraycopy(objArr4, iA2, objArr4, i12, this.f14481j - iA2);
        }
        this.f14479h[iA2] = i8;
        this.f14480i[iA2] = e8;
        this.f14481j++;
    }

    public int m() {
        if (this.f14478g) {
            g();
        }
        return this.f14481j;
    }

    public E n(int i8) {
        if (this.f14478g) {
            g();
        }
        return (E) this.f14480i[i8];
    }

    public String toString() {
        if (m() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f14481j * 28);
        sb.append('{');
        for (int i8 = 0; i8 < this.f14481j; i8++) {
            if (i8 > 0) {
                sb.append(", ");
            }
            sb.append(j(i8));
            sb.append('=');
            E eN = n(i8);
            if (eN != this) {
                sb.append(eN);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}

package m;

import java.util.ConcurrentModificationException;
import java.util.Map;

/* loaded from: classes.dex */
public class g<K, V> {

    /* renamed from: j, reason: collision with root package name */
    static Object[] f14470j;

    /* renamed from: k, reason: collision with root package name */
    static int f14471k;

    /* renamed from: l, reason: collision with root package name */
    static Object[] f14472l;

    /* renamed from: m, reason: collision with root package name */
    static int f14473m;

    /* renamed from: g, reason: collision with root package name */
    int[] f14474g;

    /* renamed from: h, reason: collision with root package name */
    Object[] f14475h;

    /* renamed from: i, reason: collision with root package name */
    int f14476i;

    public g() {
        this.f14474g = c.f14439a;
        this.f14475h = c.f14441c;
        this.f14476i = 0;
    }

    public g(int i8) {
        if (i8 == 0) {
            this.f14474g = c.f14439a;
            this.f14475h = c.f14441c;
        } else {
            a(i8);
        }
        this.f14476i = 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public g(g<K, V> gVar) {
        this();
        if (gVar != 0) {
            j(gVar);
        }
    }

    private void a(int i8) {
        if (i8 == 8) {
            synchronized (g.class) {
                Object[] objArr = f14472l;
                if (objArr != null) {
                    this.f14475h = objArr;
                    f14472l = (Object[]) objArr[0];
                    this.f14474g = (int[]) objArr[1];
                    objArr[1] = null;
                    objArr[0] = null;
                    f14473m--;
                    return;
                }
            }
        } else if (i8 == 4) {
            synchronized (g.class) {
                Object[] objArr2 = f14470j;
                if (objArr2 != null) {
                    this.f14475h = objArr2;
                    f14470j = (Object[]) objArr2[0];
                    this.f14474g = (int[]) objArr2[1];
                    objArr2[1] = null;
                    objArr2[0] = null;
                    f14471k--;
                    return;
                }
            }
        }
        this.f14474g = new int[i8];
        this.f14475h = new Object[i8 << 1];
    }

    private static int b(int[] iArr, int i8, int i9) {
        try {
            return c.a(iArr, i8, i9);
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    private static void d(int[] iArr, Object[] objArr, int i8) {
        if (iArr.length == 8) {
            synchronized (g.class) {
                if (f14473m < 10) {
                    objArr[0] = f14472l;
                    objArr[1] = iArr;
                    for (int i9 = (i8 << 1) - 1; i9 >= 2; i9--) {
                        objArr[i9] = null;
                    }
                    f14472l = objArr;
                    f14473m++;
                }
            }
            return;
        }
        if (iArr.length == 4) {
            synchronized (g.class) {
                if (f14471k < 10) {
                    objArr[0] = f14470j;
                    objArr[1] = iArr;
                    for (int i10 = (i8 << 1) - 1; i10 >= 2; i10--) {
                        objArr[i10] = null;
                    }
                    f14470j = objArr;
                    f14471k++;
                }
            }
        }
    }

    public void c(int i8) {
        int i9 = this.f14476i;
        int[] iArr = this.f14474g;
        if (iArr.length < i8) {
            Object[] objArr = this.f14475h;
            a(i8);
            if (this.f14476i > 0) {
                System.arraycopy(iArr, 0, this.f14474g, 0, i9);
                System.arraycopy(objArr, 0, this.f14475h, 0, i9 << 1);
            }
            d(iArr, objArr, i9);
        }
        if (this.f14476i != i9) {
            throw new ConcurrentModificationException();
        }
    }

    public void clear() {
        int i8 = this.f14476i;
        if (i8 > 0) {
            int[] iArr = this.f14474g;
            Object[] objArr = this.f14475h;
            this.f14474g = c.f14439a;
            this.f14475h = c.f14441c;
            this.f14476i = 0;
            d(iArr, objArr, i8);
        }
        if (this.f14476i > 0) {
            throw new ConcurrentModificationException();
        }
    }

    public boolean containsKey(Object obj) {
        return f(obj) >= 0;
    }

    public boolean containsValue(Object obj) {
        return h(obj) >= 0;
    }

    int e(Object obj, int i8) {
        int i9 = this.f14476i;
        if (i9 == 0) {
            return -1;
        }
        int iB = b(this.f14474g, i9, i8);
        if (iB < 0 || obj.equals(this.f14475h[iB << 1])) {
            return iB;
        }
        int i10 = iB + 1;
        while (i10 < i9 && this.f14474g[i10] == i8) {
            if (obj.equals(this.f14475h[i10 << 1])) {
                return i10;
            }
            i10++;
        }
        for (int i11 = iB - 1; i11 >= 0 && this.f14474g[i11] == i8; i11--) {
            if (obj.equals(this.f14475h[i11 << 1])) {
                return i11;
            }
        }
        return i10 ^ (-1);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof g) {
            g gVar = (g) obj;
            if (size() != gVar.size()) {
                return false;
            }
            for (int i8 = 0; i8 < this.f14476i; i8++) {
                try {
                    K kI = i(i8);
                    V vM = m(i8);
                    Object obj2 = gVar.get(kI);
                    if (vM == null) {
                        if (obj2 != null || !gVar.containsKey(kI)) {
                            return false;
                        }
                    } else if (!vM.equals(obj2)) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused) {
                    return false;
                }
            }
            return true;
        }
        if (obj instanceof Map) {
            Map map = (Map) obj;
            if (size() != map.size()) {
                return false;
            }
            for (int i9 = 0; i9 < this.f14476i; i9++) {
                try {
                    K kI2 = i(i9);
                    V vM2 = m(i9);
                    Object obj3 = map.get(kI2);
                    if (vM2 == null) {
                        if (obj3 != null || !map.containsKey(kI2)) {
                            return false;
                        }
                    } else if (!vM2.equals(obj3)) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused2) {
                }
            }
            return true;
        }
        return false;
    }

    public int f(Object obj) {
        return obj == null ? g() : e(obj, obj.hashCode());
    }

    int g() {
        int i8 = this.f14476i;
        if (i8 == 0) {
            return -1;
        }
        int iB = b(this.f14474g, i8, 0);
        if (iB < 0 || this.f14475h[iB << 1] == null) {
            return iB;
        }
        int i9 = iB + 1;
        while (i9 < i8 && this.f14474g[i9] == 0) {
            if (this.f14475h[i9 << 1] == null) {
                return i9;
            }
            i9++;
        }
        for (int i10 = iB - 1; i10 >= 0 && this.f14474g[i10] == 0; i10--) {
            if (this.f14475h[i10 << 1] == null) {
                return i10;
            }
        }
        return i9 ^ (-1);
    }

    public V get(Object obj) {
        return getOrDefault(obj, null);
    }

    public V getOrDefault(Object obj, V v8) {
        int iF = f(obj);
        return iF >= 0 ? (V) this.f14475h[(iF << 1) + 1] : v8;
    }

    int h(Object obj) {
        int i8 = this.f14476i * 2;
        Object[] objArr = this.f14475h;
        if (obj == null) {
            for (int i9 = 1; i9 < i8; i9 += 2) {
                if (objArr[i9] == null) {
                    return i9 >> 1;
                }
            }
            return -1;
        }
        for (int i10 = 1; i10 < i8; i10 += 2) {
            if (obj.equals(objArr[i10])) {
                return i10 >> 1;
            }
        }
        return -1;
    }

    public int hashCode() {
        int[] iArr = this.f14474g;
        Object[] objArr = this.f14475h;
        int i8 = this.f14476i;
        int i9 = 1;
        int i10 = 0;
        int iHashCode = 0;
        while (i10 < i8) {
            Object obj = objArr[i9];
            iHashCode += (obj == null ? 0 : obj.hashCode()) ^ iArr[i10];
            i10++;
            i9 += 2;
        }
        return iHashCode;
    }

    public K i(int i8) {
        return (K) this.f14475h[i8 << 1];
    }

    public boolean isEmpty() {
        return this.f14476i <= 0;
    }

    public void j(g<? extends K, ? extends V> gVar) {
        int i8 = gVar.f14476i;
        c(this.f14476i + i8);
        if (this.f14476i != 0) {
            for (int i9 = 0; i9 < i8; i9++) {
                put(gVar.i(i9), gVar.m(i9));
            }
        } else if (i8 > 0) {
            System.arraycopy(gVar.f14474g, 0, this.f14474g, 0, i8);
            System.arraycopy(gVar.f14475h, 0, this.f14475h, 0, i8 << 1);
            this.f14476i = i8;
        }
    }

    public V k(int i8) {
        Object[] objArr = this.f14475h;
        int i9 = i8 << 1;
        V v8 = (V) objArr[i9 + 1];
        int i10 = this.f14476i;
        int i11 = 0;
        if (i10 <= 1) {
            d(this.f14474g, objArr, i10);
            this.f14474g = c.f14439a;
            this.f14475h = c.f14441c;
        } else {
            int i12 = i10 - 1;
            int[] iArr = this.f14474g;
            if (iArr.length <= 8 || i10 >= iArr.length / 3) {
                if (i8 < i12) {
                    int i13 = i8 + 1;
                    int i14 = i12 - i8;
                    System.arraycopy(iArr, i13, iArr, i8, i14);
                    Object[] objArr2 = this.f14475h;
                    System.arraycopy(objArr2, i13 << 1, objArr2, i9, i14 << 1);
                }
                Object[] objArr3 = this.f14475h;
                int i15 = i12 << 1;
                objArr3[i15] = null;
                objArr3[i15 + 1] = null;
            } else {
                a(i10 > 8 ? i10 + (i10 >> 1) : 8);
                if (i10 != this.f14476i) {
                    throw new ConcurrentModificationException();
                }
                if (i8 > 0) {
                    System.arraycopy(iArr, 0, this.f14474g, 0, i8);
                    System.arraycopy(objArr, 0, this.f14475h, 0, i9);
                }
                if (i8 < i12) {
                    int i16 = i8 + 1;
                    int i17 = i12 - i8;
                    System.arraycopy(iArr, i16, this.f14474g, i8, i17);
                    System.arraycopy(objArr, i16 << 1, this.f14475h, i9, i17 << 1);
                }
            }
            i11 = i12;
        }
        if (i10 != this.f14476i) {
            throw new ConcurrentModificationException();
        }
        this.f14476i = i11;
        return v8;
    }

    public V l(int i8, V v8) {
        int i9 = (i8 << 1) + 1;
        Object[] objArr = this.f14475h;
        V v9 = (V) objArr[i9];
        objArr[i9] = v8;
        return v9;
    }

    public V m(int i8) {
        return (V) this.f14475h[(i8 << 1) + 1];
    }

    public V put(K k8, V v8) {
        int i8;
        int iE;
        int i9 = this.f14476i;
        if (k8 == null) {
            iE = g();
            i8 = 0;
        } else {
            int iHashCode = k8.hashCode();
            i8 = iHashCode;
            iE = e(k8, iHashCode);
        }
        if (iE >= 0) {
            int i10 = (iE << 1) + 1;
            Object[] objArr = this.f14475h;
            V v9 = (V) objArr[i10];
            objArr[i10] = v8;
            return v9;
        }
        int i11 = iE ^ (-1);
        int[] iArr = this.f14474g;
        if (i9 >= iArr.length) {
            int i12 = 4;
            if (i9 >= 8) {
                i12 = (i9 >> 1) + i9;
            } else if (i9 >= 4) {
                i12 = 8;
            }
            Object[] objArr2 = this.f14475h;
            a(i12);
            if (i9 != this.f14476i) {
                throw new ConcurrentModificationException();
            }
            int[] iArr2 = this.f14474g;
            if (iArr2.length > 0) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                System.arraycopy(objArr2, 0, this.f14475h, 0, objArr2.length);
            }
            d(iArr, objArr2, i9);
        }
        if (i11 < i9) {
            int[] iArr3 = this.f14474g;
            int i13 = i11 + 1;
            System.arraycopy(iArr3, i11, iArr3, i13, i9 - i11);
            Object[] objArr3 = this.f14475h;
            System.arraycopy(objArr3, i11 << 1, objArr3, i13 << 1, (this.f14476i - i11) << 1);
        }
        int i14 = this.f14476i;
        if (i9 == i14) {
            int[] iArr4 = this.f14474g;
            if (i11 < iArr4.length) {
                iArr4[i11] = i8;
                Object[] objArr4 = this.f14475h;
                int i15 = i11 << 1;
                objArr4[i15] = k8;
                objArr4[i15 + 1] = v8;
                this.f14476i = i14 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    public V putIfAbsent(K k8, V v8) {
        V v9 = get(k8);
        return v9 == null ? put(k8, v8) : v9;
    }

    public V remove(Object obj) {
        int iF = f(obj);
        if (iF >= 0) {
            return k(iF);
        }
        return null;
    }

    public boolean remove(Object obj, Object obj2) {
        int iF = f(obj);
        if (iF < 0) {
            return false;
        }
        V vM = m(iF);
        if (obj2 != vM && (obj2 == null || !obj2.equals(vM))) {
            return false;
        }
        k(iF);
        return true;
    }

    public V replace(K k8, V v8) {
        int iF = f(k8);
        if (iF >= 0) {
            return l(iF, v8);
        }
        return null;
    }

    public boolean replace(K k8, V v8, V v9) {
        int iF = f(k8);
        if (iF < 0) {
            return false;
        }
        V vM = m(iF);
        if (vM != v8 && (v8 == null || !v8.equals(vM))) {
            return false;
        }
        l(iF, v9);
        return true;
    }

    public int size() {
        return this.f14476i;
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f14476i * 28);
        sb.append('{');
        for (int i8 = 0; i8 < this.f14476i; i8++) {
            if (i8 > 0) {
                sb.append(", ");
            }
            K kI = i(i8);
            if (kI != this) {
                sb.append(kI);
            } else {
                sb.append("(this Map)");
            }
            sb.append('=');
            V vM = m(i8);
            if (vM != this) {
                sb.append(vM);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}

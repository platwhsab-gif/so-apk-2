package m;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public final class b<E> implements Collection<E>, Set<E> {

    /* renamed from: k, reason: collision with root package name */
    private static final int[] f14428k = new int[0];

    /* renamed from: l, reason: collision with root package name */
    private static final Object[] f14429l = new Object[0];

    /* renamed from: m, reason: collision with root package name */
    private static Object[] f14430m;

    /* renamed from: n, reason: collision with root package name */
    private static int f14431n;

    /* renamed from: o, reason: collision with root package name */
    private static Object[] f14432o;

    /* renamed from: p, reason: collision with root package name */
    private static int f14433p;

    /* renamed from: g, reason: collision with root package name */
    private int[] f14434g;

    /* renamed from: h, reason: collision with root package name */
    Object[] f14435h;

    /* renamed from: i, reason: collision with root package name */
    int f14436i;

    /* renamed from: j, reason: collision with root package name */
    private f<E, E> f14437j;

    class a extends f<E, E> {
        a() {
        }

        @Override // m.f
        protected void a() {
            b.this.clear();
        }

        @Override // m.f
        protected Object b(int i8, int i9) {
            return b.this.f14435h[i8];
        }

        @Override // m.f
        protected Map<E, E> c() {
            throw new UnsupportedOperationException("not a map");
        }

        @Override // m.f
        protected int d() {
            return b.this.f14436i;
        }

        @Override // m.f
        protected int e(Object obj) {
            return b.this.indexOf(obj);
        }

        @Override // m.f
        protected int f(Object obj) {
            return b.this.indexOf(obj);
        }

        @Override // m.f
        protected void g(E e8, E e9) {
            b.this.add(e8);
        }

        @Override // m.f
        protected void h(int i8) {
            b.this.i(i8);
        }

        @Override // m.f
        protected E i(int i8, E e8) {
            throw new UnsupportedOperationException("not a map");
        }
    }

    public b() {
        this(0);
    }

    public b(int i8) {
        if (i8 == 0) {
            this.f14434g = f14428k;
            this.f14435h = f14429l;
        } else {
            a(i8);
        }
        this.f14436i = 0;
    }

    private void a(int i8) {
        if (i8 == 8) {
            synchronized (b.class) {
                Object[] objArr = f14432o;
                if (objArr != null) {
                    this.f14435h = objArr;
                    f14432o = (Object[]) objArr[0];
                    this.f14434g = (int[]) objArr[1];
                    objArr[1] = null;
                    objArr[0] = null;
                    f14433p--;
                    return;
                }
            }
        } else if (i8 == 4) {
            synchronized (b.class) {
                Object[] objArr2 = f14430m;
                if (objArr2 != null) {
                    this.f14435h = objArr2;
                    f14430m = (Object[]) objArr2[0];
                    this.f14434g = (int[]) objArr2[1];
                    objArr2[1] = null;
                    objArr2[0] = null;
                    f14431n--;
                    return;
                }
            }
        }
        this.f14434g = new int[i8];
        this.f14435h = new Object[i8];
    }

    private static void c(int[] iArr, Object[] objArr, int i8) {
        if (iArr.length == 8) {
            synchronized (b.class) {
                if (f14433p < 10) {
                    objArr[0] = f14432o;
                    objArr[1] = iArr;
                    for (int i9 = i8 - 1; i9 >= 2; i9--) {
                        objArr[i9] = null;
                    }
                    f14432o = objArr;
                    f14433p++;
                }
            }
            return;
        }
        if (iArr.length == 4) {
            synchronized (b.class) {
                if (f14431n < 10) {
                    objArr[0] = f14430m;
                    objArr[1] = iArr;
                    for (int i10 = i8 - 1; i10 >= 2; i10--) {
                        objArr[i10] = null;
                    }
                    f14430m = objArr;
                    f14431n++;
                }
            }
        }
    }

    private f<E, E> d() {
        if (this.f14437j == null) {
            this.f14437j = new a();
        }
        return this.f14437j;
    }

    private int e(Object obj, int i8) {
        int i9 = this.f14436i;
        if (i9 == 0) {
            return -1;
        }
        int iA = c.a(this.f14434g, i9, i8);
        if (iA < 0 || obj.equals(this.f14435h[iA])) {
            return iA;
        }
        int i10 = iA + 1;
        while (i10 < i9 && this.f14434g[i10] == i8) {
            if (obj.equals(this.f14435h[i10])) {
                return i10;
            }
            i10++;
        }
        for (int i11 = iA - 1; i11 >= 0 && this.f14434g[i11] == i8; i11--) {
            if (obj.equals(this.f14435h[i11])) {
                return i11;
            }
        }
        return i10 ^ (-1);
    }

    private int g() {
        int i8 = this.f14436i;
        if (i8 == 0) {
            return -1;
        }
        int iA = c.a(this.f14434g, i8, 0);
        if (iA < 0 || this.f14435h[iA] == null) {
            return iA;
        }
        int i9 = iA + 1;
        while (i9 < i8 && this.f14434g[i9] == 0) {
            if (this.f14435h[i9] == null) {
                return i9;
            }
            i9++;
        }
        for (int i10 = iA - 1; i10 >= 0 && this.f14434g[i10] == 0; i10--) {
            if (this.f14435h[i10] == null) {
                return i10;
            }
        }
        return i9 ^ (-1);
    }

    @Override // java.util.Collection, java.util.Set
    public boolean add(E e8) {
        int i8;
        int iE;
        if (e8 == null) {
            iE = g();
            i8 = 0;
        } else {
            int iHashCode = e8.hashCode();
            i8 = iHashCode;
            iE = e(e8, iHashCode);
        }
        if (iE >= 0) {
            return false;
        }
        int i9 = iE ^ (-1);
        int i10 = this.f14436i;
        int[] iArr = this.f14434g;
        if (i10 >= iArr.length) {
            int i11 = 4;
            if (i10 >= 8) {
                i11 = (i10 >> 1) + i10;
            } else if (i10 >= 4) {
                i11 = 8;
            }
            Object[] objArr = this.f14435h;
            a(i11);
            int[] iArr2 = this.f14434g;
            if (iArr2.length > 0) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                System.arraycopy(objArr, 0, this.f14435h, 0, objArr.length);
            }
            c(iArr, objArr, this.f14436i);
        }
        int i12 = this.f14436i;
        if (i9 < i12) {
            int[] iArr3 = this.f14434g;
            int i13 = i9 + 1;
            System.arraycopy(iArr3, i9, iArr3, i13, i12 - i9);
            Object[] objArr2 = this.f14435h;
            System.arraycopy(objArr2, i9, objArr2, i13, this.f14436i - i9);
        }
        this.f14434g[i9] = i8;
        this.f14435h[i9] = e8;
        this.f14436i++;
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean addAll(Collection<? extends E> collection) {
        b(this.f14436i + collection.size());
        Iterator<? extends E> it = collection.iterator();
        boolean zAdd = false;
        while (it.hasNext()) {
            zAdd |= add(it.next());
        }
        return zAdd;
    }

    public void b(int i8) {
        int[] iArr = this.f14434g;
        if (iArr.length < i8) {
            Object[] objArr = this.f14435h;
            a(i8);
            int i9 = this.f14436i;
            if (i9 > 0) {
                System.arraycopy(iArr, 0, this.f14434g, 0, i9);
                System.arraycopy(objArr, 0, this.f14435h, 0, this.f14436i);
            }
            c(iArr, objArr, this.f14436i);
        }
    }

    @Override // java.util.Collection, java.util.Set
    public void clear() {
        int i8 = this.f14436i;
        if (i8 != 0) {
            c(this.f14434g, this.f14435h, i8);
            this.f14434g = f14428k;
            this.f14435h = f14429l;
            this.f14436i = 0;
        }
    }

    @Override // java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean containsAll(Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            if (size() != set.size()) {
                return false;
            }
            for (int i8 = 0; i8 < this.f14436i; i8++) {
                try {
                    if (!set.contains(j(i8))) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        int[] iArr = this.f14434g;
        int i8 = this.f14436i;
        int i9 = 0;
        for (int i10 = 0; i10 < i8; i10++) {
            i9 += iArr[i10];
        }
        return i9;
    }

    public E i(int i8) {
        Object[] objArr = this.f14435h;
        E e8 = (E) objArr[i8];
        int i9 = this.f14436i;
        if (i9 <= 1) {
            c(this.f14434g, objArr, i9);
            this.f14434g = f14428k;
            this.f14435h = f14429l;
            this.f14436i = 0;
        } else {
            int[] iArr = this.f14434g;
            if (iArr.length <= 8 || i9 >= iArr.length / 3) {
                int i10 = i9 - 1;
                this.f14436i = i10;
                if (i8 < i10) {
                    int i11 = i8 + 1;
                    System.arraycopy(iArr, i11, iArr, i8, i10 - i8);
                    Object[] objArr2 = this.f14435h;
                    System.arraycopy(objArr2, i11, objArr2, i8, this.f14436i - i8);
                }
                this.f14435h[this.f14436i] = null;
            } else {
                a(i9 > 8 ? i9 + (i9 >> 1) : 8);
                this.f14436i--;
                if (i8 > 0) {
                    System.arraycopy(iArr, 0, this.f14434g, 0, i8);
                    System.arraycopy(objArr, 0, this.f14435h, 0, i8);
                }
                int i12 = this.f14436i;
                if (i8 < i12) {
                    int i13 = i8 + 1;
                    System.arraycopy(iArr, i13, this.f14434g, i8, i12 - i8);
                    System.arraycopy(objArr, i13, this.f14435h, i8, this.f14436i - i8);
                }
            }
        }
        return e8;
    }

    public int indexOf(Object obj) {
        return obj == null ? g() : e(obj, obj.hashCode());
    }

    @Override // java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return this.f14436i <= 0;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator<E> iterator() {
        return d().m().iterator();
    }

    public E j(int i8) {
        return (E) this.f14435h[i8];
    }

    @Override // java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf < 0) {
            return false;
        }
        i(iIndexOf);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean removeAll(Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= remove(it.next());
        }
        return zRemove;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean retainAll(Collection<?> collection) {
        boolean z8 = false;
        for (int i8 = this.f14436i - 1; i8 >= 0; i8--) {
            if (!collection.contains(this.f14435h[i8])) {
                i(i8);
                z8 = true;
            }
        }
        return z8;
    }

    @Override // java.util.Collection, java.util.Set
    public int size() {
        return this.f14436i;
    }

    @Override // java.util.Collection, java.util.Set
    public Object[] toArray() {
        int i8 = this.f14436i;
        Object[] objArr = new Object[i8];
        System.arraycopy(this.f14435h, 0, objArr, 0, i8);
        return objArr;
    }

    @Override // java.util.Collection, java.util.Set
    public <T> T[] toArray(T[] tArr) {
        if (tArr.length < this.f14436i) {
            tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), this.f14436i));
        }
        System.arraycopy(this.f14435h, 0, tArr, 0, this.f14436i);
        int length = tArr.length;
        int i8 = this.f14436i;
        if (length > i8) {
            tArr[i8] = null;
        }
        return tArr;
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f14436i * 14);
        sb.append('{');
        for (int i8 = 0; i8 < this.f14436i; i8++) {
            if (i8 > 0) {
                sb.append(", ");
            }
            E eJ = j(i8);
            if (eJ != this) {
                sb.append(eJ);
            } else {
                sb.append("(this Set)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}

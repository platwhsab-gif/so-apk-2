package u2;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;
import s2.j;

/* loaded from: classes.dex */
public final class d extends e {

    private static class a extends AbstractList<Integer> implements RandomAccess, Serializable {

        /* renamed from: g, reason: collision with root package name */
        final int[] f17040g;

        /* renamed from: h, reason: collision with root package name */
        final int f17041h;

        /* renamed from: i, reason: collision with root package name */
        final int f17042i;

        a(int[] iArr) {
            this(iArr, 0, iArr.length);
        }

        a(int[] iArr, int i8, int i9) {
            this.f17040g = iArr;
            this.f17041h = i8;
            this.f17042i = i9;
        }

        @Override // java.util.AbstractList, java.util.List
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer get(int i8) {
            j.g(i8, size());
            return Integer.valueOf(this.f17040g[this.f17041h + i8]);
        }

        @Override // java.util.AbstractList, java.util.List
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Integer set(int i8, Integer num) {
            j.g(i8, size());
            int[] iArr = this.f17040g;
            int i9 = this.f17041h;
            int i10 = iArr[i9 + i8];
            iArr[i9 + i8] = ((Integer) j.i(num)).intValue();
            return Integer.valueOf(i10);
        }

        int[] c() {
            return Arrays.copyOfRange(this.f17040g, this.f17041h, this.f17042i);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(Object obj) {
            return (obj instanceof Integer) && d.h(this.f17040g, ((Integer) obj).intValue(), this.f17041h, this.f17042i) != -1;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof a)) {
                return super.equals(obj);
            }
            a aVar = (a) obj;
            int size = size();
            if (aVar.size() != size) {
                return false;
            }
            for (int i8 = 0; i8 < size; i8++) {
                if (this.f17040g[this.f17041h + i8] != aVar.f17040g[aVar.f17041h + i8]) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public int hashCode() {
            int iF = 1;
            for (int i8 = this.f17041h; i8 < this.f17042i; i8++) {
                iF = (iF * 31) + d.f(this.f17040g[i8]);
            }
            return iF;
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(Object obj) {
            int iH;
            if (!(obj instanceof Integer) || (iH = d.h(this.f17040g, ((Integer) obj).intValue(), this.f17041h, this.f17042i)) < 0) {
                return -1;
            }
            return iH - this.f17041h;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return false;
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(Object obj) {
            int i8;
            if (!(obj instanceof Integer) || (i8 = d.i(this.f17040g, ((Integer) obj).intValue(), this.f17041h, this.f17042i)) < 0) {
                return -1;
            }
            return i8 - this.f17041h;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f17042i - this.f17041h;
        }

        @Override // java.util.AbstractList, java.util.List
        public List<Integer> subList(int i8, int i9) {
            j.m(i8, i9, size());
            if (i8 == i9) {
                return Collections.emptyList();
            }
            int[] iArr = this.f17040g;
            int i10 = this.f17041h;
            return new a(iArr, i8 + i10, i10 + i9);
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            StringBuilder sb = new StringBuilder(size() * 5);
            sb.append('[');
            sb.append(this.f17040g[this.f17041h]);
            int i8 = this.f17041h;
            while (true) {
                i8++;
                if (i8 >= this.f17042i) {
                    sb.append(']');
                    return sb.toString();
                }
                sb.append(", ");
                sb.append(this.f17040g[i8]);
            }
        }
    }

    public static List<Integer> c(int... iArr) {
        return iArr.length == 0 ? Collections.emptyList() : new a(iArr);
    }

    public static int d(long j8) {
        int i8 = (int) j8;
        j.f(((long) i8) == j8, "Out of range: %s", j8);
        return i8;
    }

    public static int e(int i8, int i9) {
        if (i8 < i9) {
            return -1;
        }
        return i8 > i9 ? 1 : 0;
    }

    public static int f(int i8) {
        return i8;
    }

    public static int g(int[] iArr, int i8) {
        return h(iArr, i8, 0, iArr.length);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int h(int[] iArr, int i8, int i9, int i10) {
        while (i9 < i10) {
            if (iArr[i9] == i8) {
                return i9;
            }
            i9++;
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int i(int[] iArr, int i8, int i9, int i10) {
        for (int i11 = i10 - 1; i11 >= i9; i11--) {
            if (iArr[i11] == i8) {
                return i11;
            }
        }
        return -1;
    }

    public static int j(long j8) {
        if (j8 > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        if (j8 < -2147483648L) {
            return Integer.MIN_VALUE;
        }
        return (int) j8;
    }

    public static int[] k(Collection<? extends Number> collection) {
        if (collection instanceof a) {
            return ((a) collection).c();
        }
        Object[] array = collection.toArray();
        int length = array.length;
        int[] iArr = new int[length];
        for (int i8 = 0; i8 < length; i8++) {
            iArr[i8] = ((Number) j.i(array[i8])).intValue();
        }
        return iArr;
    }
}

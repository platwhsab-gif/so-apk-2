package v1;

import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import p2.m0;
import v0.i;
import v1.c;

/* loaded from: classes.dex */
public final class c implements i {

    /* renamed from: m, reason: collision with root package name */
    public static final c f17848m = new c(null, new a[0], 0, -9223372036854775807L, 0);

    /* renamed from: n, reason: collision with root package name */
    private static final a f17849n = new a(0).j(0);

    /* renamed from: o, reason: collision with root package name */
    public static final i.a<c> f17850o = new i.a() { // from class: v1.a
        @Override // v0.i.a
        public final i a(Bundle bundle) {
            return c.b(bundle);
        }
    };

    /* renamed from: g, reason: collision with root package name */
    public final Object f17851g;

    /* renamed from: h, reason: collision with root package name */
    public final int f17852h;

    /* renamed from: i, reason: collision with root package name */
    public final long f17853i;

    /* renamed from: j, reason: collision with root package name */
    public final long f17854j;

    /* renamed from: k, reason: collision with root package name */
    public final int f17855k;

    /* renamed from: l, reason: collision with root package name */
    private final a[] f17856l;

    public static final class a implements i {

        /* renamed from: n, reason: collision with root package name */
        public static final i.a<a> f17857n = new i.a() { // from class: v1.b
            @Override // v0.i.a
            public final i a(Bundle bundle) {
                return c.a.d(bundle);
            }
        };

        /* renamed from: g, reason: collision with root package name */
        public final long f17858g;

        /* renamed from: h, reason: collision with root package name */
        public final int f17859h;

        /* renamed from: i, reason: collision with root package name */
        public final Uri[] f17860i;

        /* renamed from: j, reason: collision with root package name */
        public final int[] f17861j;

        /* renamed from: k, reason: collision with root package name */
        public final long[] f17862k;

        /* renamed from: l, reason: collision with root package name */
        public final long f17863l;

        /* renamed from: m, reason: collision with root package name */
        public final boolean f17864m;

        public a(long j8) {
            this(j8, -1, new int[0], new Uri[0], new long[0], 0L, false);
        }

        private a(long j8, int i8, int[] iArr, Uri[] uriArr, long[] jArr, long j9, boolean z8) {
            p2.a.a(iArr.length == uriArr.length);
            this.f17858g = j8;
            this.f17859h = i8;
            this.f17861j = iArr;
            this.f17860i = uriArr;
            this.f17862k = jArr;
            this.f17863l = j9;
            this.f17864m = z8;
        }

        private static long[] b(long[] jArr, int i8) {
            int length = jArr.length;
            int iMax = Math.max(i8, length);
            long[] jArrCopyOf = Arrays.copyOf(jArr, iMax);
            Arrays.fill(jArrCopyOf, length, iMax, -9223372036854775807L);
            return jArrCopyOf;
        }

        private static int[] c(int[] iArr, int i8) {
            int length = iArr.length;
            int iMax = Math.max(i8, length);
            int[] iArrCopyOf = Arrays.copyOf(iArr, iMax);
            Arrays.fill(iArrCopyOf, length, iMax, 0);
            return iArrCopyOf;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static a d(Bundle bundle) {
            long j8 = bundle.getLong(h(0));
            int i8 = bundle.getInt(h(1), -1);
            ArrayList parcelableArrayList = bundle.getParcelableArrayList(h(2));
            int[] intArray = bundle.getIntArray(h(3));
            long[] longArray = bundle.getLongArray(h(4));
            long j9 = bundle.getLong(h(5));
            boolean z8 = bundle.getBoolean(h(6));
            if (intArray == null) {
                intArray = new int[0];
            }
            return new a(j8, i8, intArray, parcelableArrayList == null ? new Uri[0] : (Uri[]) parcelableArrayList.toArray(new Uri[0]), longArray == null ? new long[0] : longArray, j9, z8);
        }

        private static String h(int i8) {
            return Integer.toString(i8, 36);
        }

        public int e() {
            return f(-1);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || a.class != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            return this.f17858g == aVar.f17858g && this.f17859h == aVar.f17859h && Arrays.equals(this.f17860i, aVar.f17860i) && Arrays.equals(this.f17861j, aVar.f17861j) && Arrays.equals(this.f17862k, aVar.f17862k) && this.f17863l == aVar.f17863l && this.f17864m == aVar.f17864m;
        }

        public int f(int i8) {
            int i9 = i8 + 1;
            while (true) {
                int[] iArr = this.f17861j;
                if (i9 >= iArr.length || this.f17864m || iArr[i9] == 0 || iArr[i9] == 1) {
                    break;
                }
                i9++;
            }
            return i9;
        }

        public boolean g() {
            if (this.f17859h == -1) {
                return true;
            }
            for (int i8 = 0; i8 < this.f17859h; i8++) {
                int[] iArr = this.f17861j;
                if (iArr[i8] == 0 || iArr[i8] == 1) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            int i8 = this.f17859h * 31;
            long j8 = this.f17858g;
            int iHashCode = (((((((i8 + ((int) (j8 ^ (j8 >>> 32)))) * 31) + Arrays.hashCode(this.f17860i)) * 31) + Arrays.hashCode(this.f17861j)) * 31) + Arrays.hashCode(this.f17862k)) * 31;
            long j9 = this.f17863l;
            return ((iHashCode + ((int) (j9 ^ (j9 >>> 32)))) * 31) + (this.f17864m ? 1 : 0);
        }

        public boolean i() {
            return this.f17859h == -1 || e() < this.f17859h;
        }

        public a j(int i8) {
            int[] iArrC = c(this.f17861j, i8);
            long[] jArrB = b(this.f17862k, i8);
            return new a(this.f17858g, i8, iArrC, (Uri[]) Arrays.copyOf(this.f17860i, i8), jArrB, this.f17863l, this.f17864m);
        }
    }

    private c(Object obj, a[] aVarArr, long j8, long j9, int i8) {
        this.f17851g = obj;
        this.f17853i = j8;
        this.f17854j = j9;
        this.f17852h = aVarArr.length + i8;
        this.f17856l = aVarArr;
        this.f17855k = i8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static c b(Bundle bundle) {
        a[] aVarArr;
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(g(1));
        if (parcelableArrayList == null) {
            aVarArr = new a[0];
        } else {
            a[] aVarArr2 = new a[parcelableArrayList.size()];
            for (int i8 = 0; i8 < parcelableArrayList.size(); i8++) {
                aVarArr2[i8] = (a) a.f17857n.a((Bundle) parcelableArrayList.get(i8));
            }
            aVarArr = aVarArr2;
        }
        return new c(null, aVarArr, bundle.getLong(g(2), 0L), bundle.getLong(g(3), -9223372036854775807L), bundle.getInt(g(4)));
    }

    private boolean f(long j8, long j9, int i8) {
        if (j8 == Long.MIN_VALUE) {
            return false;
        }
        long j10 = c(i8).f17858g;
        return j10 == Long.MIN_VALUE ? j9 == -9223372036854775807L || j8 < j9 : j8 < j10;
    }

    private static String g(int i8) {
        return Integer.toString(i8, 36);
    }

    public a c(int i8) {
        int i9 = this.f17855k;
        return i8 < i9 ? f17849n : this.f17856l[i8 - i9];
    }

    public int d(long j8, long j9) {
        if (j8 == Long.MIN_VALUE) {
            return -1;
        }
        if (j9 != -9223372036854775807L && j8 >= j9) {
            return -1;
        }
        int i8 = this.f17855k;
        while (i8 < this.f17852h && ((c(i8).f17858g != Long.MIN_VALUE && c(i8).f17858g <= j8) || !c(i8).i())) {
            i8++;
        }
        if (i8 < this.f17852h) {
            return i8;
        }
        return -1;
    }

    public int e(long j8, long j9) {
        int i8 = this.f17852h - 1;
        while (i8 >= 0 && f(j8, j9, i8)) {
            i8--;
        }
        if (i8 < 0 || !c(i8).g()) {
            return -1;
        }
        return i8;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || c.class != obj.getClass()) {
            return false;
        }
        c cVar = (c) obj;
        return m0.c(this.f17851g, cVar.f17851g) && this.f17852h == cVar.f17852h && this.f17853i == cVar.f17853i && this.f17854j == cVar.f17854j && this.f17855k == cVar.f17855k && Arrays.equals(this.f17856l, cVar.f17856l);
    }

    public int hashCode() {
        int i8 = this.f17852h * 31;
        Object obj = this.f17851g;
        return ((((((((i8 + (obj == null ? 0 : obj.hashCode())) * 31) + ((int) this.f17853i)) * 31) + ((int) this.f17854j)) * 31) + this.f17855k) * 31) + Arrays.hashCode(this.f17856l);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("AdPlaybackState(adsId=");
        sb.append(this.f17851g);
        sb.append(", adResumePositionUs=");
        sb.append(this.f17853i);
        sb.append(", adGroups=[");
        for (int i8 = 0; i8 < this.f17856l.length; i8++) {
            sb.append("adGroup(timeUs=");
            sb.append(this.f17856l[i8].f17858g);
            sb.append(", ads=[");
            for (int i9 = 0; i9 < this.f17856l[i8].f17861j.length; i9++) {
                sb.append("ad(state=");
                int i10 = this.f17856l[i8].f17861j[i9];
                sb.append(i10 != 0 ? i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? '?' : '!' : 'P' : 'S' : 'R' : '_');
                sb.append(", durationUs=");
                sb.append(this.f17856l[i8].f17862k[i9]);
                sb.append(')');
                if (i9 < this.f17856l[i8].f17861j.length - 1) {
                    sb.append(", ");
                }
            }
            sb.append("])");
            if (i8 < this.f17856l.length - 1) {
                sb.append(", ");
            }
        }
        sb.append("])");
        return sb.toString();
    }
}

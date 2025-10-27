package c2;

import android.net.Uri;
import com.google.android.exoplayer2.offline.StreamKey;
import i1.p;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import p2.k0;
import p2.m0;
import v0.r1;

/* loaded from: classes.dex */
public class a implements t1.a<a> {

    /* renamed from: a, reason: collision with root package name */
    public final int f3111a;

    /* renamed from: b, reason: collision with root package name */
    public final int f3112b;

    /* renamed from: c, reason: collision with root package name */
    public final int f3113c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f3114d;

    /* renamed from: e, reason: collision with root package name */
    public final C0052a f3115e;

    /* renamed from: f, reason: collision with root package name */
    public final b[] f3116f;

    /* renamed from: g, reason: collision with root package name */
    public final long f3117g;

    /* renamed from: h, reason: collision with root package name */
    public final long f3118h;

    /* renamed from: c2.a$a, reason: collision with other inner class name */
    public static class C0052a {

        /* renamed from: a, reason: collision with root package name */
        public final UUID f3119a;

        /* renamed from: b, reason: collision with root package name */
        public final byte[] f3120b;

        /* renamed from: c, reason: collision with root package name */
        public final p[] f3121c;

        public C0052a(UUID uuid, byte[] bArr, p[] pVarArr) {
            this.f3119a = uuid;
            this.f3120b = bArr;
            this.f3121c = pVarArr;
        }
    }

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        public final int f3122a;

        /* renamed from: b, reason: collision with root package name */
        public final String f3123b;

        /* renamed from: c, reason: collision with root package name */
        public final long f3124c;

        /* renamed from: d, reason: collision with root package name */
        public final String f3125d;

        /* renamed from: e, reason: collision with root package name */
        public final int f3126e;

        /* renamed from: f, reason: collision with root package name */
        public final int f3127f;

        /* renamed from: g, reason: collision with root package name */
        public final int f3128g;

        /* renamed from: h, reason: collision with root package name */
        public final int f3129h;

        /* renamed from: i, reason: collision with root package name */
        public final String f3130i;

        /* renamed from: j, reason: collision with root package name */
        public final r1[] f3131j;

        /* renamed from: k, reason: collision with root package name */
        public final int f3132k;

        /* renamed from: l, reason: collision with root package name */
        private final String f3133l;

        /* renamed from: m, reason: collision with root package name */
        private final String f3134m;

        /* renamed from: n, reason: collision with root package name */
        private final List<Long> f3135n;

        /* renamed from: o, reason: collision with root package name */
        private final long[] f3136o;

        /* renamed from: p, reason: collision with root package name */
        private final long f3137p;

        public b(String str, String str2, int i8, String str3, long j8, String str4, int i9, int i10, int i11, int i12, String str5, r1[] r1VarArr, List<Long> list, long j9) {
            this(str, str2, i8, str3, j8, str4, i9, i10, i11, i12, str5, r1VarArr, list, m0.O0(list, 1000000L, j8), m0.N0(j9, 1000000L, j8));
        }

        private b(String str, String str2, int i8, String str3, long j8, String str4, int i9, int i10, int i11, int i12, String str5, r1[] r1VarArr, List<Long> list, long[] jArr, long j9) {
            this.f3133l = str;
            this.f3134m = str2;
            this.f3122a = i8;
            this.f3123b = str3;
            this.f3124c = j8;
            this.f3125d = str4;
            this.f3126e = i9;
            this.f3127f = i10;
            this.f3128g = i11;
            this.f3129h = i12;
            this.f3130i = str5;
            this.f3131j = r1VarArr;
            this.f3135n = list;
            this.f3136o = jArr;
            this.f3137p = j9;
            this.f3132k = list.size();
        }

        public Uri a(int i8, int i9) {
            p2.a.f(this.f3131j != null);
            p2.a.f(this.f3135n != null);
            p2.a.f(i9 < this.f3135n.size());
            String string = Integer.toString(this.f3131j[i8].f17534n);
            String string2 = this.f3135n.get(i9).toString();
            return k0.e(this.f3133l, this.f3134m.replace("{bitrate}", string).replace("{Bitrate}", string).replace("{start time}", string2).replace("{start_time}", string2));
        }

        public b b(r1[] r1VarArr) {
            return new b(this.f3133l, this.f3134m, this.f3122a, this.f3123b, this.f3124c, this.f3125d, this.f3126e, this.f3127f, this.f3128g, this.f3129h, this.f3130i, r1VarArr, this.f3135n, this.f3136o, this.f3137p);
        }

        public long c(int i8) {
            if (i8 == this.f3132k - 1) {
                return this.f3137p;
            }
            long[] jArr = this.f3136o;
            return jArr[i8 + 1] - jArr[i8];
        }

        public int d(long j8) {
            return m0.i(this.f3136o, j8, true, true);
        }

        public long e(int i8) {
            return this.f3136o[i8];
        }
    }

    private a(int i8, int i9, long j8, long j9, int i10, boolean z8, C0052a c0052a, b[] bVarArr) {
        this.f3111a = i8;
        this.f3112b = i9;
        this.f3117g = j8;
        this.f3118h = j9;
        this.f3113c = i10;
        this.f3114d = z8;
        this.f3115e = c0052a;
        this.f3116f = bVarArr;
    }

    public a(int i8, int i9, long j8, long j9, long j10, int i10, boolean z8, C0052a c0052a, b[] bVarArr) {
        this(i8, i9, j9 == 0 ? -9223372036854775807L : m0.N0(j9, 1000000L, j8), j10 != 0 ? m0.N0(j10, 1000000L, j8) : -9223372036854775807L, i10, z8, c0052a, bVarArr);
    }

    @Override // t1.a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final a a(List<StreamKey> list) {
        ArrayList arrayList = new ArrayList(list);
        Collections.sort(arrayList);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        b bVar = null;
        int i8 = 0;
        while (i8 < arrayList.size()) {
            StreamKey streamKey = (StreamKey) arrayList.get(i8);
            b bVar2 = this.f3116f[streamKey.f4673h];
            if (bVar2 != bVar && bVar != null) {
                arrayList2.add(bVar.b((r1[]) arrayList3.toArray(new r1[0])));
                arrayList3.clear();
            }
            arrayList3.add(bVar2.f3131j[streamKey.f4674i]);
            i8++;
            bVar = bVar2;
        }
        if (bVar != null) {
            arrayList2.add(bVar.b((r1[]) arrayList3.toArray(new r1[0])));
        }
        return new a(this.f3111a, this.f3112b, this.f3117g, this.f3118h, this.f3113c, this.f3114d, this.f3115e, (b[]) arrayList2.toArray(new b[0]));
    }
}

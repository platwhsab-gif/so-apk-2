package k2;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.SpannableStringBuilder;
import android.util.Base64;
import android.util.Pair;
import d2.b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;

/* loaded from: classes.dex */
final class d {

    /* renamed from: a, reason: collision with root package name */
    public final String f13955a;

    /* renamed from: b, reason: collision with root package name */
    public final String f13956b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f13957c;

    /* renamed from: d, reason: collision with root package name */
    public final long f13958d;

    /* renamed from: e, reason: collision with root package name */
    public final long f13959e;

    /* renamed from: f, reason: collision with root package name */
    public final g f13960f;

    /* renamed from: g, reason: collision with root package name */
    private final String[] f13961g;

    /* renamed from: h, reason: collision with root package name */
    public final String f13962h;

    /* renamed from: i, reason: collision with root package name */
    public final String f13963i;

    /* renamed from: j, reason: collision with root package name */
    public final d f13964j;

    /* renamed from: k, reason: collision with root package name */
    private final HashMap<String, Integer> f13965k;

    /* renamed from: l, reason: collision with root package name */
    private final HashMap<String, Integer> f13966l;

    /* renamed from: m, reason: collision with root package name */
    private List<d> f13967m;

    private d(String str, String str2, long j8, long j9, g gVar, String[] strArr, String str3, String str4, d dVar) {
        this.f13955a = str;
        this.f13956b = str2;
        this.f13963i = str4;
        this.f13960f = gVar;
        this.f13961g = strArr;
        this.f13957c = str2 != null;
        this.f13958d = j8;
        this.f13959e = j9;
        this.f13962h = (String) p2.a.e(str3);
        this.f13964j = dVar;
        this.f13965k = new HashMap<>();
        this.f13966l = new HashMap<>();
    }

    private void b(Map<String, g> map, b.C0099b c0099b, int i8, int i9, int i10) {
        g gVarF = f.f(this.f13960f, this.f13961g, map);
        SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) c0099b.e();
        if (spannableStringBuilder == null) {
            spannableStringBuilder = new SpannableStringBuilder();
            c0099b.o(spannableStringBuilder);
        }
        SpannableStringBuilder spannableStringBuilder2 = spannableStringBuilder;
        if (gVarF != null) {
            f.a(spannableStringBuilder2, i8, i9, gVarF, this.f13964j, map, i10);
            if ("p".equals(this.f13955a)) {
                if (gVarF.k() != Float.MAX_VALUE) {
                    c0099b.m((gVarF.k() * (-90.0f)) / 100.0f);
                }
                if (gVarF.m() != null) {
                    c0099b.p(gVarF.m());
                }
                if (gVarF.h() != null) {
                    c0099b.j(gVarF.h());
                }
            }
        }
    }

    public static d c(String str, long j8, long j9, g gVar, String[] strArr, String str2, String str3, d dVar) {
        return new d(str, null, j8, j9, gVar, strArr, str2, str3, dVar);
    }

    public static d d(String str) {
        return new d(null, f.b(str), -9223372036854775807L, -9223372036854775807L, null, null, "", null, null);
    }

    private static void e(SpannableStringBuilder spannableStringBuilder) {
        for (a aVar : (a[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), a.class)) {
            spannableStringBuilder.replace(spannableStringBuilder.getSpanStart(aVar), spannableStringBuilder.getSpanEnd(aVar), "");
        }
        for (int i8 = 0; i8 < spannableStringBuilder.length(); i8++) {
            if (spannableStringBuilder.charAt(i8) == ' ') {
                int i9 = i8 + 1;
                int i10 = i9;
                while (i10 < spannableStringBuilder.length() && spannableStringBuilder.charAt(i10) == ' ') {
                    i10++;
                }
                int i11 = i10 - i9;
                if (i11 > 0) {
                    spannableStringBuilder.delete(i8, i11 + i8);
                }
            }
        }
        if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(0) == ' ') {
            spannableStringBuilder.delete(0, 1);
        }
        for (int i12 = 0; i12 < spannableStringBuilder.length() - 1; i12++) {
            if (spannableStringBuilder.charAt(i12) == '\n') {
                int i13 = i12 + 1;
                if (spannableStringBuilder.charAt(i13) == ' ') {
                    spannableStringBuilder.delete(i13, i12 + 2);
                }
            }
        }
        if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) == ' ') {
            spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
        }
        for (int i14 = 0; i14 < spannableStringBuilder.length() - 1; i14++) {
            if (spannableStringBuilder.charAt(i14) == ' ') {
                int i15 = i14 + 1;
                if (spannableStringBuilder.charAt(i15) == '\n') {
                    spannableStringBuilder.delete(i14, i15);
                }
            }
        }
        if (spannableStringBuilder.length() <= 0 || spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) != '\n') {
            return;
        }
        spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
    }

    private void i(TreeSet<Long> treeSet, boolean z8) {
        boolean zEquals = "p".equals(this.f13955a);
        boolean zEquals2 = "div".equals(this.f13955a);
        if (z8 || zEquals || (zEquals2 && this.f13963i != null)) {
            long j8 = this.f13958d;
            if (j8 != -9223372036854775807L) {
                treeSet.add(Long.valueOf(j8));
            }
            long j9 = this.f13959e;
            if (j9 != -9223372036854775807L) {
                treeSet.add(Long.valueOf(j9));
            }
        }
        if (this.f13967m == null) {
            return;
        }
        for (int i8 = 0; i8 < this.f13967m.size(); i8++) {
            this.f13967m.get(i8).i(treeSet, z8 || zEquals);
        }
    }

    private static SpannableStringBuilder k(String str, Map<String, b.C0099b> map) {
        if (!map.containsKey(str)) {
            b.C0099b c0099b = new b.C0099b();
            c0099b.o(new SpannableStringBuilder());
            map.put(str, c0099b);
        }
        return (SpannableStringBuilder) p2.a.e(map.get(str).e());
    }

    private void n(long j8, String str, List<Pair<String, String>> list) {
        if (!"".equals(this.f13962h)) {
            str = this.f13962h;
        }
        if (m(j8) && "div".equals(this.f13955a) && this.f13963i != null) {
            list.add(new Pair<>(str, this.f13963i));
            return;
        }
        for (int i8 = 0; i8 < g(); i8++) {
            f(i8).n(j8, str, list);
        }
    }

    private void o(long j8, Map<String, g> map, Map<String, e> map2, String str, Map<String, b.C0099b> map3) {
        int i8;
        if (m(j8)) {
            String str2 = "".equals(this.f13962h) ? str : this.f13962h;
            Iterator<Map.Entry<String, Integer>> it = this.f13966l.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry<String, Integer> next = it.next();
                String key = next.getKey();
                int iIntValue = this.f13965k.containsKey(key) ? this.f13965k.get(key).intValue() : 0;
                int iIntValue2 = next.getValue().intValue();
                if (iIntValue != iIntValue2) {
                    b(map, (b.C0099b) p2.a.e(map3.get(key)), iIntValue, iIntValue2, ((e) p2.a.e(map2.get(str2))).f13977j);
                }
            }
            for (i8 = 0; i8 < g(); i8++) {
                f(i8).o(j8, map, map2, str2, map3);
            }
        }
    }

    private void p(long j8, boolean z8, String str, Map<String, b.C0099b> map) {
        this.f13965k.clear();
        this.f13966l.clear();
        if ("metadata".equals(this.f13955a)) {
            return;
        }
        if (!"".equals(this.f13962h)) {
            str = this.f13962h;
        }
        if (this.f13957c && z8) {
            k(str, map).append((CharSequence) p2.a.e(this.f13956b));
            return;
        }
        if ("br".equals(this.f13955a) && z8) {
            k(str, map).append('\n');
            return;
        }
        if (m(j8)) {
            for (Map.Entry<String, b.C0099b> entry : map.entrySet()) {
                this.f13965k.put(entry.getKey(), Integer.valueOf(((CharSequence) p2.a.e(entry.getValue().e())).length()));
            }
            boolean zEquals = "p".equals(this.f13955a);
            for (int i8 = 0; i8 < g(); i8++) {
                f(i8).p(j8, z8 || zEquals, str, map);
            }
            if (zEquals) {
                f.c(k(str, map));
            }
            for (Map.Entry<String, b.C0099b> entry2 : map.entrySet()) {
                this.f13966l.put(entry2.getKey(), Integer.valueOf(((CharSequence) p2.a.e(entry2.getValue().e())).length()));
            }
        }
    }

    public void a(d dVar) {
        if (this.f13967m == null) {
            this.f13967m = new ArrayList();
        }
        this.f13967m.add(dVar);
    }

    public d f(int i8) {
        List<d> list = this.f13967m;
        if (list != null) {
            return list.get(i8);
        }
        throw new IndexOutOfBoundsException();
    }

    public int g() {
        List<d> list = this.f13967m;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public List<d2.b> h(long j8, Map<String, g> map, Map<String, e> map2, Map<String, String> map3) {
        List<Pair<String, String>> arrayList = new ArrayList<>();
        n(j8, this.f13962h, arrayList);
        TreeMap treeMap = new TreeMap();
        p(j8, false, this.f13962h, treeMap);
        o(j8, map, map2, this.f13962h, treeMap);
        ArrayList arrayList2 = new ArrayList();
        for (Pair<String, String> pair : arrayList) {
            String str = map3.get(pair.second);
            if (str != null) {
                byte[] bArrDecode = Base64.decode(str, 0);
                Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
                e eVar = (e) p2.a.e(map2.get(pair.first));
                arrayList2.add(new b.C0099b().f(bitmapDecodeByteArray).k(eVar.f13969b).l(0).h(eVar.f13970c, 0).i(eVar.f13972e).n(eVar.f13973f).g(eVar.f13974g).r(eVar.f13977j).a());
            }
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            e eVar2 = (e) p2.a.e(map2.get(entry.getKey()));
            b.C0099b c0099b = (b.C0099b) entry.getValue();
            e((SpannableStringBuilder) p2.a.e(c0099b.e()));
            c0099b.h(eVar2.f13970c, eVar2.f13971d);
            c0099b.i(eVar2.f13972e);
            c0099b.k(eVar2.f13969b);
            c0099b.n(eVar2.f13973f);
            c0099b.q(eVar2.f13976i, eVar2.f13975h);
            c0099b.r(eVar2.f13977j);
            arrayList2.add(c0099b.a());
        }
        return arrayList2;
    }

    public long[] j() {
        TreeSet<Long> treeSet = new TreeSet<>();
        int i8 = 0;
        i(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator<Long> it = treeSet.iterator();
        while (it.hasNext()) {
            jArr[i8] = it.next().longValue();
            i8++;
        }
        return jArr;
    }

    public String[] l() {
        return this.f13961g;
    }

    public boolean m(long j8) {
        long j9 = this.f13958d;
        return (j9 == -9223372036854775807L && this.f13959e == -9223372036854775807L) || (j9 <= j8 && this.f13959e == -9223372036854775807L) || ((j9 == -9223372036854775807L && j8 < this.f13959e) || (j9 <= j8 && j8 < this.f13959e));
    }
}

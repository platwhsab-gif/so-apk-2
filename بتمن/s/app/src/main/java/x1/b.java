package x1;

import android.os.SystemClock;
import android.util.Pair;
import com.google.common.collect.t;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;
import p2.m0;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    private final Map<String, Long> f18686a;

    /* renamed from: b, reason: collision with root package name */
    private final Map<Integer, Long> f18687b;

    /* renamed from: c, reason: collision with root package name */
    private final Map<List<Pair<String, Integer>>, y1.b> f18688c;

    /* renamed from: d, reason: collision with root package name */
    private final Random f18689d;

    public b() {
        this(new Random());
    }

    b(Random random) {
        this.f18688c = new HashMap();
        this.f18689d = random;
        this.f18686a = new HashMap();
        this.f18687b = new HashMap();
    }

    private static <T> void b(T t8, long j8, Map<T, Long> map) {
        if (map.containsKey(t8)) {
            j8 = Math.max(j8, ((Long) m0.j(map.get(t8))).longValue());
        }
        map.put(t8, Long.valueOf(j8));
    }

    private List<y1.b> c(List<y1.b> list) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        h(jElapsedRealtime, this.f18686a);
        h(jElapsedRealtime, this.f18687b);
        ArrayList arrayList = new ArrayList();
        for (int i8 = 0; i8 < list.size(); i8++) {
            y1.b bVar = list.get(i8);
            if (!this.f18686a.containsKey(bVar.f19024b) && !this.f18687b.containsKey(Integer.valueOf(bVar.f19025c))) {
                arrayList.add(bVar);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int d(y1.b bVar, y1.b bVar2) {
        int iA = e2.b.a(bVar.f19025c, bVar2.f19025c);
        return iA != 0 ? iA : bVar.f19024b.compareTo(bVar2.f19024b);
    }

    public static int f(List<y1.b> list) {
        HashSet hashSet = new HashSet();
        for (int i8 = 0; i8 < list.size(); i8++) {
            hashSet.add(Integer.valueOf(list.get(i8).f19025c));
        }
        return hashSet.size();
    }

    private static <T> void h(long j8, Map<T, Long> map) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<T, Long> entry : map.entrySet()) {
            if (entry.getValue().longValue() <= j8) {
                arrayList.add(entry.getKey());
            }
        }
        for (int i8 = 0; i8 < arrayList.size(); i8++) {
            map.remove(arrayList.get(i8));
        }
    }

    private y1.b k(List<y1.b> list) {
        int i8 = 0;
        for (int i9 = 0; i9 < list.size(); i9++) {
            i8 += list.get(i9).f19026d;
        }
        int iNextInt = this.f18689d.nextInt(i8);
        int i10 = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            y1.b bVar = list.get(i11);
            i10 += bVar.f19026d;
            if (iNextInt < i10) {
                return bVar;
            }
        }
        return (y1.b) t.c(list);
    }

    public void e(y1.b bVar, long j8) {
        long jElapsedRealtime = SystemClock.elapsedRealtime() + j8;
        b(bVar.f19024b, jElapsedRealtime, this.f18686a);
        int i8 = bVar.f19025c;
        if (i8 != Integer.MIN_VALUE) {
            b(Integer.valueOf(i8), jElapsedRealtime, this.f18687b);
        }
    }

    public int g(List<y1.b> list) {
        HashSet hashSet = new HashSet();
        List<y1.b> listC = c(list);
        for (int i8 = 0; i8 < listC.size(); i8++) {
            hashSet.add(Integer.valueOf(listC.get(i8).f19025c));
        }
        return hashSet.size();
    }

    public void i() {
        this.f18686a.clear();
        this.f18687b.clear();
        this.f18688c.clear();
    }

    public y1.b j(List<y1.b> list) {
        Object objB;
        List<y1.b> listC = c(list);
        if (listC.size() >= 2) {
            Collections.sort(listC, new Comparator() { // from class: x1.a
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return b.d((y1.b) obj, (y1.b) obj2);
                }
            });
            ArrayList arrayList = new ArrayList();
            int i8 = listC.get(0).f19025c;
            int i9 = 0;
            while (true) {
                if (i9 >= listC.size()) {
                    break;
                }
                y1.b bVar = listC.get(i9);
                if (i8 == bVar.f19025c) {
                    arrayList.add(new Pair(bVar.f19024b, Integer.valueOf(bVar.f19026d)));
                    i9++;
                } else if (arrayList.size() == 1) {
                    objB = listC.get(0);
                }
            }
            y1.b bVar2 = this.f18688c.get(arrayList);
            if (bVar2 != null) {
                return bVar2;
            }
            y1.b bVarK = k(listC.subList(0, arrayList.size()));
            this.f18688c.put(arrayList, bVarK);
            return bVarK;
        }
        objB = t.b(listC, null);
        return (y1.b) objB;
    }
}

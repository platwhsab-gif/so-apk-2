package m2;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import p2.m0;

/* loaded from: classes.dex */
final class k implements d2.h {

    /* renamed from: g, reason: collision with root package name */
    private final List<e> f14673g;

    /* renamed from: h, reason: collision with root package name */
    private final long[] f14674h;

    /* renamed from: i, reason: collision with root package name */
    private final long[] f14675i;

    public k(List<e> list) {
        this.f14673g = Collections.unmodifiableList(new ArrayList(list));
        this.f14674h = new long[list.size() * 2];
        for (int i8 = 0; i8 < list.size(); i8++) {
            e eVar = list.get(i8);
            int i9 = i8 * 2;
            long[] jArr = this.f14674h;
            jArr[i9] = eVar.f14642b;
            jArr[i9 + 1] = eVar.f14643c;
        }
        long[] jArr2 = this.f14674h;
        long[] jArrCopyOf = Arrays.copyOf(jArr2, jArr2.length);
        this.f14675i = jArrCopyOf;
        Arrays.sort(jArrCopyOf);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int d(e eVar, e eVar2) {
        return (eVar.f14642b > eVar2.f14642b ? 1 : (eVar.f14642b == eVar2.f14642b ? 0 : -1));
    }

    @Override // d2.h
    public int a(long j8) {
        int iE = m0.e(this.f14675i, j8, false, false);
        if (iE < this.f14675i.length) {
            return iE;
        }
        return -1;
    }

    @Override // d2.h
    public long c(int i8) {
        p2.a.a(i8 >= 0);
        p2.a.a(i8 < this.f14675i.length);
        return this.f14675i[i8];
    }

    @Override // d2.h
    public List<d2.b> f(long j8) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i8 = 0; i8 < this.f14673g.size(); i8++) {
            long[] jArr = this.f14674h;
            int i9 = i8 * 2;
            if (jArr[i9] <= j8 && j8 < jArr[i9 + 1]) {
                e eVar = this.f14673g.get(i8);
                d2.b bVar = eVar.f14641a;
                if (bVar.f11134k == -3.4028235E38f) {
                    arrayList2.add(eVar);
                } else {
                    arrayList.add(bVar);
                }
            }
        }
        Collections.sort(arrayList2, new Comparator() { // from class: m2.j
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return k.d((e) obj, (e) obj2);
            }
        });
        for (int i10 = 0; i10 < arrayList2.size(); i10++) {
            arrayList.add(((e) arrayList2.get(i10)).f14641a.b().h((-1) - i10, 1).a());
        }
        return arrayList;
    }

    @Override // d2.h
    public int h() {
        return this.f14675i.length;
    }
}

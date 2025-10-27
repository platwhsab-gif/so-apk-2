package o2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import o2.o0;

/* loaded from: classes.dex */
public class o0 {

    /* renamed from: h, reason: collision with root package name */
    private static final Comparator<b> f15234h = new Comparator() { // from class: o2.n0
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return o0.g((o0.b) obj, (o0.b) obj2);
        }
    };

    /* renamed from: i, reason: collision with root package name */
    private static final Comparator<b> f15235i = new Comparator() { // from class: o2.m0
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return o0.h((o0.b) obj, (o0.b) obj2);
        }
    };

    /* renamed from: a, reason: collision with root package name */
    private final int f15236a;

    /* renamed from: e, reason: collision with root package name */
    private int f15240e;

    /* renamed from: f, reason: collision with root package name */
    private int f15241f;

    /* renamed from: g, reason: collision with root package name */
    private int f15242g;

    /* renamed from: c, reason: collision with root package name */
    private final b[] f15238c = new b[5];

    /* renamed from: b, reason: collision with root package name */
    private final ArrayList<b> f15237b = new ArrayList<>();

    /* renamed from: d, reason: collision with root package name */
    private int f15239d = -1;

    /* JADX INFO: Access modifiers changed from: private */
    static class b {

        /* renamed from: a, reason: collision with root package name */
        public int f15243a;

        /* renamed from: b, reason: collision with root package name */
        public int f15244b;

        /* renamed from: c, reason: collision with root package name */
        public float f15245c;

        private b() {
        }
    }

    public o0(int i8) {
        this.f15236a = i8;
    }

    private void d() {
        if (this.f15239d != 1) {
            Collections.sort(this.f15237b, f15234h);
            this.f15239d = 1;
        }
    }

    private void e() {
        if (this.f15239d != 0) {
            Collections.sort(this.f15237b, f15235i);
            this.f15239d = 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int g(b bVar, b bVar2) {
        return bVar.f15243a - bVar2.f15243a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int h(b bVar, b bVar2) {
        return Float.compare(bVar.f15245c, bVar2.f15245c);
    }

    public void c(int i8, float f8) {
        b bVar;
        int i9;
        b bVar2;
        int i10;
        d();
        int i11 = this.f15242g;
        if (i11 > 0) {
            b[] bVarArr = this.f15238c;
            int i12 = i11 - 1;
            this.f15242g = i12;
            bVar = bVarArr[i12];
        } else {
            bVar = new b();
        }
        int i13 = this.f15240e;
        this.f15240e = i13 + 1;
        bVar.f15243a = i13;
        bVar.f15244b = i8;
        bVar.f15245c = f8;
        this.f15237b.add(bVar);
        int i14 = this.f15241f + i8;
        while (true) {
            this.f15241f = i14;
            while (true) {
                int i15 = this.f15241f;
                int i16 = this.f15236a;
                if (i15 <= i16) {
                    return;
                }
                i9 = i15 - i16;
                bVar2 = this.f15237b.get(0);
                i10 = bVar2.f15244b;
                if (i10 <= i9) {
                    this.f15241f -= i10;
                    this.f15237b.remove(0);
                    int i17 = this.f15242g;
                    if (i17 < 5) {
                        b[] bVarArr2 = this.f15238c;
                        this.f15242g = i17 + 1;
                        bVarArr2[i17] = bVar2;
                    }
                }
            }
            bVar2.f15244b = i10 - i9;
            i14 = this.f15241f - i9;
        }
    }

    public float f(float f8) {
        e();
        float f9 = f8 * this.f15241f;
        int i8 = 0;
        for (int i9 = 0; i9 < this.f15237b.size(); i9++) {
            b bVar = this.f15237b.get(i9);
            i8 += bVar.f15244b;
            if (i8 >= f9) {
                return bVar.f15245c;
            }
        }
        if (this.f15237b.isEmpty()) {
            return Float.NaN;
        }
        return this.f15237b.get(r5.size() - 1).f15245c;
    }

    public void i() {
        this.f15237b.clear();
        this.f15239d = -1;
        this.f15240e = 0;
        this.f15241f = 0;
    }
}

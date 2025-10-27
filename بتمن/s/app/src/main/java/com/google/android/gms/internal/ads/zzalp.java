package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.List;

@zzadh
/* loaded from: classes.dex */
public final class zzalp {

    /* renamed from: a, reason: collision with root package name */
    private final String[] f8085a;

    /* renamed from: b, reason: collision with root package name */
    private final double[] f8086b;

    /* renamed from: c, reason: collision with root package name */
    private final double[] f8087c;

    /* renamed from: d, reason: collision with root package name */
    private final int[] f8088d;

    /* renamed from: e, reason: collision with root package name */
    private int f8089e;

    private zzalp(zzals zzalsVar) {
        int size = zzalsVar.f8096b.size();
        this.f8085a = (String[]) zzalsVar.f8095a.toArray(new String[size]);
        this.f8086b = b(zzalsVar.f8096b);
        this.f8087c = b(zzalsVar.f8097c);
        this.f8088d = new int[size];
        this.f8089e = 0;
    }

    private static double[] b(List<Double> list) {
        int size = list.size();
        double[] dArr = new double[size];
        for (int i8 = 0; i8 < size; i8++) {
            dArr[i8] = list.get(i8).doubleValue();
        }
        return dArr;
    }

    public final void a(double d8) {
        this.f8089e++;
        int i8 = 0;
        while (true) {
            double[] dArr = this.f8087c;
            if (i8 >= dArr.length) {
                return;
            }
            if (dArr[i8] <= d8 && d8 < this.f8086b[i8]) {
                int[] iArr = this.f8088d;
                iArr[i8] = iArr[i8] + 1;
            }
            if (d8 < dArr[i8]) {
                return;
            } else {
                i8++;
            }
        }
    }

    public final List<zzalr> c() {
        ArrayList arrayList = new ArrayList(this.f8085a.length);
        int i8 = 0;
        while (true) {
            String[] strArr = this.f8085a;
            if (i8 >= strArr.length) {
                return arrayList;
            }
            String str = strArr[i8];
            double d8 = this.f8087c[i8];
            double d9 = this.f8086b[i8];
            int[] iArr = this.f8088d;
            double d10 = iArr[i8];
            double d11 = this.f8089e;
            Double.isNaN(d10);
            Double.isNaN(d11);
            arrayList.add(new zzalr(str, d8, d9, d10 / d11, iArr[i8]));
            i8++;
        }
    }
}

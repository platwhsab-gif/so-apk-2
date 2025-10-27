package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class zzals {

    /* renamed from: a, reason: collision with root package name */
    private final List<String> f8095a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    private final List<Double> f8096b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    private final List<Double> f8097c = new ArrayList();

    public final zzals a(String str, double d8, double d9) {
        int i8 = 0;
        while (i8 < this.f8095a.size()) {
            double dDoubleValue = this.f8097c.get(i8).doubleValue();
            double dDoubleValue2 = this.f8096b.get(i8).doubleValue();
            if (d8 < dDoubleValue || (dDoubleValue == d8 && d9 < dDoubleValue2)) {
                break;
            }
            i8++;
        }
        this.f8095a.add(i8, str);
        this.f8097c.add(i8, Double.valueOf(d8));
        this.f8096b.add(i8, Double.valueOf(d9));
        return this;
    }

    public final zzalp e() {
        return new zzalp(this);
    }
}

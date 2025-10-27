package com.google.android.gms.common.data;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import java.util.ArrayList;

@KeepForSdk
/* loaded from: classes.dex */
public abstract class EntityBuffer<T> extends AbstractDataBuffer<T> {

    /* renamed from: h, reason: collision with root package name */
    private boolean f5920h;

    /* renamed from: i, reason: collision with root package name */
    private ArrayList<Integer> f5921i;

    private final void r() {
        synchronized (this) {
            if (!this.f5920h) {
                int count = ((DataHolder) Preconditions.k(this.f5891g)).getCount();
                ArrayList<Integer> arrayList = new ArrayList<>();
                this.f5921i = arrayList;
                if (count > 0) {
                    arrayList.add(0);
                    String strL = l();
                    String strY = this.f5891g.y(strL, 0, this.f5891g.C(0));
                    for (int i8 = 1; i8 < count; i8++) {
                        int iC = this.f5891g.C(i8);
                        String strY2 = this.f5891g.y(strL, i8, iC);
                        if (strY2 == null) {
                            StringBuilder sb = new StringBuilder(String.valueOf(strL).length() + 78);
                            sb.append("Missing value for markerColumn: ");
                            sb.append(strL);
                            sb.append(", at row: ");
                            sb.append(i8);
                            sb.append(", for window: ");
                            sb.append(iC);
                            throw new NullPointerException(sb.toString());
                        }
                        if (!strY2.equals(strY)) {
                            this.f5921i.add(Integer.valueOf(i8));
                            strY = strY2;
                        }
                    }
                }
                this.f5920h = true;
            }
        }
    }

    @KeepForSdk
    protected String b() {
        return null;
    }

    @KeepForSdk
    protected abstract T e(int i8, int i9);

    @Override // com.google.android.gms.common.data.AbstractDataBuffer, com.google.android.gms.common.data.DataBuffer
    @KeepForSdk
    public final T get(int i8) {
        r();
        int iO = o(i8);
        int i9 = 0;
        if (i8 >= 0 && i8 != this.f5921i.size()) {
            int count = (i8 == this.f5921i.size() + (-1) ? ((DataHolder) Preconditions.k(this.f5891g)).getCount() : this.f5921i.get(i8 + 1).intValue()) - this.f5921i.get(i8).intValue();
            if (count == 1) {
                int iO2 = o(i8);
                int iC = ((DataHolder) Preconditions.k(this.f5891g)).C(iO2);
                String strB = b();
                if (strB == null || this.f5891g.y(strB, iO2, iC) != null) {
                    i9 = 1;
                }
            } else {
                i9 = count;
            }
        }
        return e(iO, i9);
    }

    @Override // com.google.android.gms.common.data.AbstractDataBuffer, com.google.android.gms.common.data.DataBuffer
    @KeepForSdk
    public int getCount() {
        r();
        return this.f5921i.size();
    }

    @KeepForSdk
    protected abstract String l();

    final int o(int i8) {
        if (i8 >= 0 && i8 < this.f5921i.size()) {
            return this.f5921i.get(i8).intValue();
        }
        StringBuilder sb = new StringBuilder(53);
        sb.append("Position ");
        sb.append(i8);
        sb.append(" is out of bounds for this buffer");
        throw new IllegalArgumentException(sb.toString());
    }
}

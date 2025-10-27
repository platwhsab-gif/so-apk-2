package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
final class ec extends dc {
    ec(int i8) {
        super(i8, null);
    }

    @Override // com.google.android.gms.internal.ads.dc
    public final void f() {
        if (!a()) {
            for (int i8 = 0; i8 < g(); i8++) {
                Map.Entry entryO = o(i8);
                if (((zzbbi) entryO.getKey()).b()) {
                    entryO.setValue(Collections.unmodifiableList((List) entryO.getValue()));
                }
            }
            for (Map.Entry entry : h()) {
                if (((zzbbi) entry.getKey()).b()) {
                    entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                }
            }
        }
        super.f();
    }
}

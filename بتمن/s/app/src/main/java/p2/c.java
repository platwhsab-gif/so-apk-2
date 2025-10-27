package p2;

import android.os.Bundle;
import android.util.SparseArray;
import com.google.common.collect.q;
import java.util.List;
import v0.i;

/* loaded from: classes.dex */
public final class c {
    private c() {
    }

    public static void a(Bundle bundle) {
        if (bundle != null) {
            bundle.setClassLoader((ClassLoader) m0.j(c.class.getClassLoader()));
        }
    }

    public static <T extends v0.i> com.google.common.collect.q<T> b(i.a<T> aVar, List<Bundle> list) {
        q.a aVarL = com.google.common.collect.q.l();
        for (int i8 = 0; i8 < list.size(); i8++) {
            aVarL.a(aVar.a((Bundle) a.e(list.get(i8))));
        }
        return aVarL.h();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T extends v0.i> SparseArray<T> c(i.a<T> aVar, SparseArray<Bundle> sparseArray) {
        SparseArray<T> sparseArray2 = (SparseArray<T>) new SparseArray(sparseArray.size());
        for (int i8 = 0; i8 < sparseArray.size(); i8++) {
            sparseArray2.put(sparseArray.keyAt(i8), aVar.a(sparseArray.valueAt(i8)));
        }
        return sparseArray2;
    }
}

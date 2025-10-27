package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzbbi;
import java.io.IOException;
import java.util.Map;

/* loaded from: classes.dex */
abstract class na<T extends zzbbi<T>> {
    na() {
    }

    abstract int a(Map.Entry<?, ?> entry);

    abstract Object b(zzbbb zzbbbVar, zzbcu zzbcuVar, int i8);

    abstract <UT, UB> UB c(zb zbVar, Object obj, zzbbb zzbbbVar, qa<T> qaVar, UB ub, rc<UT, UB> rcVar) throws IOException;

    abstract void d(zzbah zzbahVar, Object obj, zzbbb zzbbbVar, qa<T> qaVar) throws IOException;

    abstract void e(zb zbVar, Object obj, zzbbb zzbbbVar, qa<T> qaVar) throws IOException;

    abstract void f(hd hdVar, Map.Entry<?, ?> entry) throws IOException;

    abstract void g(Object obj, qa<T> qaVar);

    abstract boolean h(zzbcu zzbcuVar);

    abstract qa<T> i(Object obj);

    abstract qa<T> j(Object obj);

    abstract void k(Object obj);
}

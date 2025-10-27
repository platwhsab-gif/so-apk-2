package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;

/* loaded from: classes.dex */
public interface zzaod extends ExecutorService {
    zzanz<?> l(Runnable runnable);

    <T> zzanz<T> r(Callable<T> callable);
}

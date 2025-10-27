package com.google.android.gms.internal.firebase_messaging;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;

/* loaded from: classes.dex */
public interface zza {
    ScheduledExecutorService a(int i8, ThreadFactory threadFactory, int i9);

    ExecutorService b(ThreadFactory threadFactory, int i8);
}

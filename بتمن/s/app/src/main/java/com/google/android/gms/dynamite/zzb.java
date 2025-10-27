package com.google.android.gms.dynamite;

import android.os.Looper;
import android.util.Log;

/* loaded from: classes.dex */
public final class zzb {

    /* renamed from: a, reason: collision with root package name */
    private static volatile ClassLoader f6323a;

    /* renamed from: b, reason: collision with root package name */
    private static volatile Thread f6324b;

    public static synchronized ClassLoader a() {
        if (f6323a == null) {
            f6323a = b();
        }
        return f6323a;
    }

    private static synchronized ClassLoader b() {
        ClassLoader contextClassLoader = null;
        if (f6324b == null) {
            f6324b = c();
            if (f6324b == null) {
                return null;
            }
        }
        synchronized (f6324b) {
            try {
                contextClassLoader = f6324b.getContextClassLoader();
            } catch (SecurityException e8) {
                String strValueOf = String.valueOf(e8.getMessage());
                Log.w("DynamiteLoaderV2CL", strValueOf.length() != 0 ? "Failed to get thread context classloader ".concat(strValueOf) : new String("Failed to get thread context classloader "));
            }
        }
        return contextClassLoader;
    }

    private static synchronized Thread c() {
        SecurityException e8;
        Thread aVar;
        Thread thread;
        ThreadGroup threadGroup;
        ThreadGroup threadGroup2 = Looper.getMainLooper().getThread().getThreadGroup();
        if (threadGroup2 == null) {
            return null;
        }
        synchronized (Void.class) {
            try {
                int iActiveGroupCount = threadGroup2.activeGroupCount();
                ThreadGroup[] threadGroupArr = new ThreadGroup[iActiveGroupCount];
                threadGroup2.enumerate(threadGroupArr);
                int i8 = 0;
                int i9 = 0;
                while (true) {
                    if (i9 >= iActiveGroupCount) {
                        threadGroup = null;
                        break;
                    }
                    threadGroup = threadGroupArr[i9];
                    if ("dynamiteLoader".equals(threadGroup.getName())) {
                        break;
                    }
                    i9++;
                }
                if (threadGroup == null) {
                    threadGroup = new ThreadGroup(threadGroup2, "dynamiteLoader");
                }
                int iActiveCount = threadGroup.activeCount();
                Thread[] threadArr = new Thread[iActiveCount];
                threadGroup.enumerate(threadArr);
                while (true) {
                    if (i8 >= iActiveCount) {
                        thread = null;
                        break;
                    }
                    thread = threadArr[i8];
                    if ("GmsDynamite".equals(thread.getName())) {
                        break;
                    }
                    i8++;
                }
            } catch (SecurityException e9) {
                e8 = e9;
                aVar = null;
            }
            if (thread == null) {
                try {
                    aVar = new a(threadGroup, "GmsDynamite");
                } catch (SecurityException e10) {
                    e8 = e10;
                    aVar = thread;
                }
                try {
                    aVar.setContextClassLoader(null);
                    aVar.start();
                } catch (SecurityException e11) {
                    e8 = e11;
                    String strValueOf = String.valueOf(e8.getMessage());
                    Log.w("DynamiteLoaderV2CL", strValueOf.length() != 0 ? "Failed to enumerate thread/threadgroup ".concat(strValueOf) : new String("Failed to enumerate thread/threadgroup "));
                    thread = aVar;
                    return thread;
                }
                thread = aVar;
            }
        }
        return thread;
    }
}

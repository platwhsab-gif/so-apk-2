package com.google.android.gms.common.util;

import android.os.Process;
import android.os.WorkSource;
import android.util.Log;
import com.google.android.gms.common.annotation.KeepForSdk;
import java.lang.reflect.Method;

@KeepForSdk
/* loaded from: classes.dex */
public class WorkSourceUtil {

    /* renamed from: a, reason: collision with root package name */
    private static final int f6255a = Process.myUid();

    /* renamed from: b, reason: collision with root package name */
    private static final Method f6256b;

    /* renamed from: c, reason: collision with root package name */
    private static final Method f6257c;

    /* renamed from: d, reason: collision with root package name */
    private static final Method f6258d;

    /* renamed from: e, reason: collision with root package name */
    private static final Method f6259e;

    /* renamed from: f, reason: collision with root package name */
    private static final Method f6260f;

    /* renamed from: g, reason: collision with root package name */
    private static final Method f6261g;

    /* renamed from: h, reason: collision with root package name */
    private static final Method f6262h;

    /* renamed from: i, reason: collision with root package name */
    private static final Method f6263i;

    static {
        Method method;
        Method method2;
        Method method3;
        Method method4;
        Method method5;
        Method method6;
        Method method7;
        Method method8 = null;
        try {
            method = WorkSource.class.getMethod("add", Integer.TYPE);
        } catch (Exception unused) {
            method = null;
        }
        f6256b = method;
        if (PlatformVersion.f()) {
            try {
                method2 = WorkSource.class.getMethod("add", Integer.TYPE, String.class);
            } catch (Exception unused2) {
            }
        } else {
            method2 = null;
        }
        f6257c = method2;
        try {
            method3 = WorkSource.class.getMethod("size", new Class[0]);
        } catch (Exception unused3) {
            method3 = null;
        }
        f6258d = method3;
        try {
            method4 = WorkSource.class.getMethod("get", Integer.TYPE);
        } catch (Exception unused4) {
            method4 = null;
        }
        f6259e = method4;
        if (PlatformVersion.f()) {
            try {
                method5 = WorkSource.class.getMethod("getName", Integer.TYPE);
            } catch (Exception unused5) {
            }
        } else {
            method5 = null;
        }
        f6260f = method5;
        if (PlatformVersion.m()) {
            try {
                method6 = WorkSource.class.getMethod("createWorkChain", new Class[0]);
            } catch (Exception e8) {
                Log.w("WorkSourceUtil", "Missing WorkChain API createWorkChain", e8);
            }
        } else {
            method6 = null;
        }
        f6261g = method6;
        if (PlatformVersion.m()) {
            try {
                method7 = Class.forName("android.os.WorkSource$WorkChain").getMethod("addNode", Integer.TYPE, String.class);
            } catch (Exception e9) {
                Log.w("WorkSourceUtil", "Missing WorkChain class", e9);
            }
        } else {
            method7 = null;
        }
        f6262h = method7;
        if (PlatformVersion.m()) {
            try {
                method8 = WorkSource.class.getMethod("isEmpty", new Class[0]);
                method8.setAccessible(true);
            } catch (Exception unused6) {
            }
        }
        f6263i = method8;
    }

    private WorkSourceUtil() {
    }
}

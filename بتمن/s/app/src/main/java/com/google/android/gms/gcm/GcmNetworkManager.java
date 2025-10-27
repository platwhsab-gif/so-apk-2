package com.google.android.gms.gcm;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.CollectionUtils;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class GcmNetworkManager {

    /* renamed from: c, reason: collision with root package name */
    private static GcmNetworkManager f6325c;

    /* renamed from: a, reason: collision with root package name */
    private final Context f6326a;

    /* renamed from: b, reason: collision with root package name */
    private final Map<String, Map<String, Boolean>> f6327b = new m.a();

    private GcmNetworkManager(Context context) {
        this.f6326a = context;
    }

    public static GcmNetworkManager b(Context context) {
        GcmNetworkManager gcmNetworkManager;
        synchronized (GcmNetworkManager.class) {
            if (f6325c == null) {
                f6325c = new GcmNetworkManager(context.getApplicationContext());
            }
            gcmNetworkManager = f6325c;
        }
        return gcmNetworkManager;
    }

    private final h d() {
        if (GoogleCloudMessaging.e(this.f6326a) >= 5000000) {
            return new g(this.f6326a);
        }
        Log.e("GcmNetworkManager", "Google Play services is not available, dropping all GcmNetworkManager requests");
        return new i();
    }

    static void e(String str) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("Must provide a valid tag.");
        }
        if (100 < str.length()) {
            throw new IllegalArgumentException("Tag is larger than max permissible tag length (100)");
        }
    }

    private final boolean h(String str) {
        Intent intent;
        Intent className;
        List<ResolveInfo> listQueryIntentServices;
        Preconditions.l(str, "GcmTaskService must not be null.");
        PackageManager packageManager = this.f6326a.getPackageManager();
        if (packageManager == null) {
            listQueryIntentServices = Collections.emptyList();
        } else {
            if (str != null) {
                intent = new Intent("com.google.android.gms.gcm.ACTION_TASK_READY");
                className = intent.setClassName(this.f6326a, str);
            } else {
                intent = new Intent("com.google.android.gms.gcm.ACTION_TASK_READY");
                className = intent.setPackage(this.f6326a.getPackageName());
            }
            listQueryIntentServices = packageManager.queryIntentServices(className, 0);
        }
        if (CollectionUtils.a(listQueryIntentServices)) {
            Log.e("GcmNetworkManager", String.valueOf(str).concat(" is not available. This may cause the task to be lost."));
            return true;
        }
        Iterator<ResolveInfo> it = listQueryIntentServices.iterator();
        while (it.hasNext()) {
            ServiceInfo serviceInfo = it.next().serviceInfo;
            if (serviceInfo != null && serviceInfo.enabled) {
                return true;
            }
        }
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 118);
        sb.append("The GcmTaskService class you provided ");
        sb.append(str);
        sb.append(" does not seem to support receiving com.google.android.gms.gcm.ACTION_TASK_READY");
        throw new IllegalArgumentException(sb.toString());
    }

    public void a(String str, Class<? extends GcmTaskService> cls) {
        ComponentName componentName = new ComponentName(this.f6326a, cls);
        e(str);
        h(componentName.getClassName());
        d().a(componentName, str);
    }

    public synchronized void c(Task task) {
        Map<String, Boolean> map;
        h(task.a());
        if (d().b(task) && (map = this.f6327b.get(task.a())) != null && map.containsKey(task.b())) {
            map.put(task.b(), Boolean.TRUE);
        }
    }

    final synchronized boolean f(String str, String str2) {
        Map<String, Boolean> aVar;
        aVar = this.f6327b.get(str2);
        if (aVar == null) {
            aVar = new m.a<>();
            this.f6327b.put(str2, aVar);
        }
        return aVar.put(str, Boolean.FALSE) == null;
    }

    final synchronized void g(String str, String str2) {
        Map<String, Boolean> map = this.f6327b.get(str2);
        if (map != null) {
            if ((map.remove(str) != null) && map.isEmpty()) {
                this.f6327b.remove(str2);
            }
        }
    }

    final synchronized boolean i(String str) {
        return this.f6327b.containsKey(str);
    }

    final synchronized boolean j(String str, String str2) {
        Map<String, Boolean> map = this.f6327b.get(str2);
        if (map == null) {
            return false;
        }
        Boolean bool = map.get(str);
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }
}

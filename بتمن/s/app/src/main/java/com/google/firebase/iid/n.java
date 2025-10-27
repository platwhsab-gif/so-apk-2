package com.google.firebase.iid;

import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.IOException;
import java.util.Map;

/* loaded from: classes.dex */
final class n {

    /* renamed from: a, reason: collision with root package name */
    private int f10541a = 0;

    /* renamed from: b, reason: collision with root package name */
    private final Map<Integer, TaskCompletionSource<Void>> f10542b = new m.a();

    /* renamed from: c, reason: collision with root package name */
    private final j f10543c;

    n(j jVar) {
        this.f10543c = jVar;
    }

    private static boolean b(FirebaseInstanceId firebaseInstanceId, String str) {
        String str2;
        String[] strArrSplit = str.split("!");
        if (strArrSplit.length == 2) {
            String str3 = strArrSplit[0];
            String str4 = strArrSplit[1];
            char c8 = 65535;
            try {
                int iHashCode = str3.hashCode();
                if (iHashCode != 83) {
                    if (iHashCode == 85 && str3.equals("U")) {
                        c8 = 1;
                    }
                } else if (str3.equals("S")) {
                    c8 = 0;
                }
                if (c8 == 0) {
                    firebaseInstanceId.r(str4);
                    if (FirebaseInstanceId.z()) {
                        str2 = "subscribe operation succeeded";
                        Log.d("FirebaseInstanceId", str2);
                    }
                } else if (c8 == 1) {
                    firebaseInstanceId.s(str4);
                    if (FirebaseInstanceId.z()) {
                        str2 = "unsubscribe operation succeeded";
                        Log.d("FirebaseInstanceId", str2);
                    }
                }
            } catch (IOException e8) {
                String strValueOf = String.valueOf(e8.getMessage());
                Log.e("FirebaseInstanceId", strValueOf.length() != 0 ? "Topic sync failed: ".concat(strValueOf) : new String("Topic sync failed: "));
                return false;
            }
        }
        return true;
    }

    private final String d() {
        String strD;
        synchronized (this.f10543c) {
            strD = this.f10543c.d();
        }
        if (TextUtils.isEmpty(strD)) {
            return null;
        }
        String[] strArrSplit = strD.split(",");
        if (strArrSplit.length <= 1 || TextUtils.isEmpty(strArrSplit[1])) {
            return null;
        }
        return strArrSplit[1];
    }

    private final synchronized boolean f(String str) {
        synchronized (this.f10543c) {
            String strD = this.f10543c.d();
            String strValueOf = String.valueOf(str);
            if (!strD.startsWith(strValueOf.length() != 0 ? ",".concat(strValueOf) : new String(","))) {
                return false;
            }
            String strValueOf2 = String.valueOf(str);
            this.f10543c.h(strD.substring((strValueOf2.length() != 0 ? ",".concat(strValueOf2) : new String(",")).length()));
            return true;
        }
    }

    final synchronized Task<Void> a(String str) {
        String strD;
        TaskCompletionSource<Void> taskCompletionSource;
        synchronized (this.f10543c) {
            strD = this.f10543c.d();
            j jVar = this.f10543c;
            StringBuilder sb = new StringBuilder(String.valueOf(strD).length() + 1 + String.valueOf(str).length());
            sb.append(strD);
            sb.append(",");
            sb.append(str);
            jVar.h(sb.toString());
        }
        taskCompletionSource = new TaskCompletionSource<>();
        this.f10542b.put(Integer.valueOf(this.f10541a + (TextUtils.isEmpty(strD) ? 0 : strD.split(",").length - 1)), taskCompletionSource);
        return taskCompletionSource.a();
    }

    final synchronized boolean c() {
        return d() != null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x000c, code lost:
    
        if (com.google.firebase.iid.FirebaseInstanceId.z() == false) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x000e, code lost:
    
        android.util.Log.d("FirebaseInstanceId", "topic sync succeeded");
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0016, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final boolean e(com.google.firebase.iid.FirebaseInstanceId r5) {
        /*
            r4 = this;
        L0:
            monitor-enter(r4)
            java.lang.String r0 = r4.d()     // Catch: java.lang.Throwable -> L42
            r1 = 1
            if (r0 != 0) goto L17
            boolean r5 = com.google.firebase.iid.FirebaseInstanceId.z()     // Catch: java.lang.Throwable -> L42
            if (r5 == 0) goto L15
            java.lang.String r5 = "FirebaseInstanceId"
            java.lang.String r0 = "topic sync succeeded"
            android.util.Log.d(r5, r0)     // Catch: java.lang.Throwable -> L42
        L15:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L42
            return r1
        L17:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L42
            boolean r2 = b(r5, r0)
            if (r2 != 0) goto L20
            r5 = 0
            return r5
        L20:
            monitor-enter(r4)
            java.util.Map<java.lang.Integer, com.google.android.gms.tasks.TaskCompletionSource<java.lang.Void>> r2 = r4.f10542b     // Catch: java.lang.Throwable -> L3f
            int r3 = r4.f10541a     // Catch: java.lang.Throwable -> L3f
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch: java.lang.Throwable -> L3f
            java.lang.Object r2 = r2.remove(r3)     // Catch: java.lang.Throwable -> L3f
            com.google.android.gms.tasks.TaskCompletionSource r2 = (com.google.android.gms.tasks.TaskCompletionSource) r2     // Catch: java.lang.Throwable -> L3f
            r4.f(r0)     // Catch: java.lang.Throwable -> L3f
            int r0 = r4.f10541a     // Catch: java.lang.Throwable -> L3f
            int r0 = r0 + r1
            r4.f10541a = r0     // Catch: java.lang.Throwable -> L3f
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L3f
            if (r2 == 0) goto L0
            r0 = 0
            r2.c(r0)
            goto L0
        L3f:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L3f
            throw r5
        L42:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L42
            goto L46
        L45:
            throw r5
        L46:
            goto L45
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.iid.n.e(com.google.firebase.iid.FirebaseInstanceId):boolean");
    }
}

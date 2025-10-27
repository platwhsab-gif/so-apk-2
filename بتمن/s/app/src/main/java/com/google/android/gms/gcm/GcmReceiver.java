package com.google.android.gms.gcm;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.util.Base64;
import android.util.Log;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.iid.zzk;

@Deprecated
/* loaded from: classes.dex */
public class GcmReceiver extends c0.a {

    /* renamed from: c, reason: collision with root package name */
    private static zzk f6329c;

    /* renamed from: d, reason: collision with root package name */
    private static zzk f6330d;

    private final synchronized zzk c(Context context, String str) {
        if ("com.google.android.c2dm.intent.RECEIVE".equals(str)) {
            if (f6330d == null) {
                f6330d = new zzk(context, str);
            }
            return f6330d;
        }
        if (f6329c == null) {
            f6329c = new zzk(context, str);
        }
        return f6329c;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00b6 A[Catch: SecurityException -> 0x00e2, TryCatch #0 {SecurityException -> 0x00e2, blocks: (B:32:0x00ae, B:34:0x00b6, B:37:0x00c6, B:39:0x00d1, B:41:0x00d7, B:43:0x00dd, B:35:0x00bb), top: B:50:0x00ae }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00bb A[Catch: SecurityException -> 0x00e2, TryCatch #0 {SecurityException -> 0x00e2, blocks: (B:32:0x00ae, B:34:0x00b6, B:37:0x00c6, B:39:0x00d1, B:41:0x00d7, B:43:0x00dd, B:35:0x00bb), top: B:50:0x00ae }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00c6 A[Catch: SecurityException -> 0x00e2, TryCatch #0 {SecurityException -> 0x00e2, blocks: (B:32:0x00ae, B:34:0x00b6, B:37:0x00c6, B:39:0x00d1, B:41:0x00d7, B:43:0x00dd, B:35:0x00bb), top: B:50:0x00ae }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d7 A[Catch: SecurityException -> 0x00e2, TryCatch #0 {SecurityException -> 0x00e2, blocks: (B:32:0x00ae, B:34:0x00b6, B:37:0x00c6, B:39:0x00d1, B:41:0x00d7, B:43:0x00dd, B:35:0x00bb), top: B:50:0x00ae }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void d(android.content.Context r6, android.content.Intent r7) {
        /*
            r5 = this;
            boolean r0 = r5.isOrderedBroadcast()
            if (r0 == 0) goto Lb
            r0 = 500(0x1f4, float:7.0E-43)
            r5.setResultCode(r0)
        Lb:
            android.content.pm.PackageManager r0 = r6.getPackageManager()
            r1 = 0
            android.content.pm.ResolveInfo r0 = r0.resolveService(r7, r1)
            java.lang.String r1 = "GcmReceiver"
            if (r0 == 0) goto La9
            android.content.pm.ServiceInfo r0 = r0.serviceInfo
            if (r0 != 0) goto L1e
            goto La9
        L1e:
            java.lang.String r2 = r6.getPackageName()
            java.lang.String r3 = r0.packageName
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L78
            java.lang.String r2 = r0.name
            if (r2 != 0) goto L2f
            goto L78
        L2f:
            java.lang.String r0 = "."
            boolean r0 = r2.startsWith(r0)
            if (r0 == 0) goto L4f
            java.lang.String r0 = r6.getPackageName()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            int r3 = r2.length()
            if (r3 == 0) goto L4a
            java.lang.String r2 = r0.concat(r2)
            goto L4f
        L4a:
            java.lang.String r2 = new java.lang.String
            r2.<init>(r0)
        L4f:
            r0 = 3
            boolean r0 = android.util.Log.isLoggable(r1, r0)
            if (r0 == 0) goto L70
            java.lang.String r0 = "Restricting intent to a specific service: "
            java.lang.String r3 = java.lang.String.valueOf(r2)
            int r4 = r3.length()
            if (r4 == 0) goto L67
            java.lang.String r0 = r0.concat(r3)
            goto L6d
        L67:
            java.lang.String r3 = new java.lang.String
            r3.<init>(r0)
            r0 = r3
        L6d:
            android.util.Log.d(r1, r0)
        L70:
            java.lang.String r0 = r6.getPackageName()
            r7.setClassName(r0, r2)
            goto Lae
        L78:
            java.lang.String r2 = r0.packageName
            java.lang.String r0 = r0.name
            java.lang.String r3 = java.lang.String.valueOf(r2)
            int r3 = r3.length()
            int r3 = r3 + 94
            java.lang.String r4 = java.lang.String.valueOf(r0)
            int r4 = r4.length()
            int r3 = r3 + r4
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>(r3)
            java.lang.String r3 = "Error resolving target intent service, skipping classname enforcement. Resolved service was: "
            r4.append(r3)
            r4.append(r2)
            java.lang.String r2 = "/"
            r4.append(r2)
            r4.append(r0)
            java.lang.String r0 = r4.toString()
            goto Lab
        La9:
            java.lang.String r0 = "Failed to resolve target intent service, skipping classname enforcement"
        Lab:
            android.util.Log.e(r1, r0)
        Lae:
            java.lang.String r0 = "android.permission.WAKE_LOCK"
            int r0 = r6.checkCallingOrSelfPermission(r0)     // Catch: java.lang.SecurityException -> Le2
            if (r0 != 0) goto Lbb
            android.content.ComponentName r6 = c0.a.b(r6, r7)     // Catch: java.lang.SecurityException -> Le2
            goto Lc4
        Lbb:
            android.content.ComponentName r6 = r6.startService(r7)     // Catch: java.lang.SecurityException -> Le2
            java.lang.String r7 = "Missing wake lock permission, service start may be delayed"
            android.util.Log.d(r1, r7)     // Catch: java.lang.SecurityException -> Le2
        Lc4:
            if (r6 != 0) goto Ld7
            java.lang.String r6 = "Error while delivering the message: ServiceIntent not found."
            android.util.Log.e(r1, r6)     // Catch: java.lang.SecurityException -> Le2
            boolean r6 = r5.isOrderedBroadcast()     // Catch: java.lang.SecurityException -> Le2
            if (r6 == 0) goto Le1
            r6 = 404(0x194, float:5.66E-43)
            r5.setResultCode(r6)     // Catch: java.lang.SecurityException -> Le2
            return
        Ld7:
            boolean r6 = r5.isOrderedBroadcast()     // Catch: java.lang.SecurityException -> Le2
            if (r6 == 0) goto Le1
            r6 = -1
            r5.setResultCode(r6)     // Catch: java.lang.SecurityException -> Le2
        Le1:
            return
        Le2:
            r6 = move-exception
            java.lang.String r7 = "Error while delivering the message to the serviceIntent"
            android.util.Log.e(r1, r7, r6)
            boolean r6 = r5.isOrderedBroadcast()
            if (r6 == 0) goto Lf3
            r6 = 401(0x191, float:5.62E-43)
            r5.setResultCode(r6)
        Lf3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.gcm.GcmReceiver.d(android.content.Context, android.content.Intent):void");
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (Log.isLoggable("GcmReceiver", 3)) {
            Log.d("GcmReceiver", "received new intent");
        }
        intent.setComponent(null);
        intent.setPackage(context.getPackageName());
        if (Build.VERSION.SDK_INT <= 18) {
            intent.removeCategory(context.getPackageName());
        }
        if ("google.com/iid".equals(intent.getStringExtra("from"))) {
            intent.setAction("com.google.android.gms.iid.InstanceID");
        }
        String stringExtra = intent.getStringExtra("gcm.rawData64");
        boolean z8 = false;
        if (stringExtra != null) {
            intent.putExtra("rawData", Base64.decode(stringExtra, 0));
            intent.removeExtra("gcm.rawData64");
        }
        if (PlatformVersion.l() && context.getApplicationInfo().targetSdkVersion >= 26) {
            z8 = true;
        }
        if (z8) {
            if (isOrderedBroadcast()) {
                setResultCode(-1);
            }
            c(context, intent.getAction()).a(intent, goAsync());
        } else {
            "com.google.android.c2dm.intent.RECEIVE".equals(intent.getAction());
            d(context, intent);
            if (isOrderedBroadcast() && getResultCode() == 0) {
                setResultCode(-1);
            }
        }
    }
}

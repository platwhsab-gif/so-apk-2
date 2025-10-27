package com.google.firebase.iid;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import java.util.ArrayDeque;
import java.util.Queue;

/* loaded from: classes.dex */
public final class i {

    /* renamed from: f, reason: collision with root package name */
    private static i f10522f;

    /* renamed from: a, reason: collision with root package name */
    private final m.g<String, String> f10523a = new m.g<>();

    /* renamed from: b, reason: collision with root package name */
    private Boolean f10524b = null;

    /* renamed from: c, reason: collision with root package name */
    private Boolean f10525c = null;

    /* renamed from: d, reason: collision with root package name */
    final Queue<Intent> f10526d = new ArrayDeque();

    /* renamed from: e, reason: collision with root package name */
    private final Queue<Intent> f10527e = new ArrayDeque();

    private i() {
    }

    public static PendingIntent a(Context context, int i8, Intent intent, int i9) {
        return PendingIntent.getBroadcast(context, i8, b(context, "com.google.firebase.MESSAGING_EVENT", intent), 1073741824);
    }

    private static Intent b(Context context, String str, Intent intent) {
        Intent intent2 = new Intent(context, (Class<?>) FirebaseInstanceIdReceiver.class);
        intent2.setAction(str);
        intent2.putExtra("wrapped_intent", intent);
        return intent2;
    }

    public static synchronized i c() {
        if (f10522f == null) {
            f10522f = new i();
        }
        return f10522f;
    }

    public static void f(Context context, Intent intent) {
        context.sendBroadcast(b(context, "com.google.firebase.INSTANCE_ID_EVENT", intent));
    }

    public static void g(Context context, Intent intent) {
        context.sendBroadcast(b(context, "com.google.firebase.MESSAGING_EVENT", intent));
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00ad  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final int h(android.content.Context r6, android.content.Intent r7) {
        /*
            Method dump skipped, instructions count: 294
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.iid.i.h(android.content.Context, android.content.Intent):int");
    }

    public final Intent d() {
        return this.f10527e.poll();
    }

    public final int e(Context context, String str, Intent intent) {
        Queue<Intent> queue;
        if (Log.isLoggable("FirebaseInstanceId", 3)) {
            String strValueOf = String.valueOf(str);
            Log.d("FirebaseInstanceId", strValueOf.length() != 0 ? "Starting service: ".concat(strValueOf) : new String("Starting service: "));
        }
        str.hashCode();
        if (str.equals("com.google.firebase.INSTANCE_ID_EVENT")) {
            queue = this.f10526d;
        } else {
            if (!str.equals("com.google.firebase.MESSAGING_EVENT")) {
                Log.w("FirebaseInstanceId", str.length() != 0 ? "Unknown service action: ".concat(str) : new String("Unknown service action: "));
                return 500;
            }
            queue = this.f10527e;
        }
        queue.offer(intent);
        Intent intent2 = new Intent(str);
        intent2.setPackage(context.getPackageName());
        return h(context, intent2);
    }

    final boolean i(Context context) {
        if (this.f10524b == null) {
            this.f10524b = Boolean.valueOf(context.checkCallingOrSelfPermission("android.permission.WAKE_LOCK") == 0);
        }
        if (!this.f10524b.booleanValue() && Log.isLoggable("FirebaseInstanceId", 3)) {
            Log.d("FirebaseInstanceId", "Missing Permission: android.permission.WAKE_LOCK this should normally be included by the manifest merger, but may needed to be manually added to your manifest");
        }
        return this.f10524b.booleanValue();
    }

    final boolean j(Context context) {
        if (this.f10525c == null) {
            this.f10525c = Boolean.valueOf(context.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0);
        }
        if (!this.f10524b.booleanValue() && Log.isLoggable("FirebaseInstanceId", 3)) {
            Log.d("FirebaseInstanceId", "Missing Permission: android.permission.ACCESS_NETWORK_STATE this should normally be included by the manifest merger, but may needed to be manually added to your manifest");
        }
        return this.f10525c.booleanValue();
    }
}

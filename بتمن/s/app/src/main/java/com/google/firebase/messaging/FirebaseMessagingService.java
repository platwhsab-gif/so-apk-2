package com.google.firebase.messaging;

import android.app.PendingIntent;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import com.google.firebase.iid.i;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Queue;
import z2.q;

/* loaded from: classes.dex */
public class FirebaseMessagingService extends q {

    /* renamed from: l, reason: collision with root package name */
    private static final Queue<String> f10569l = new ArrayDeque(10);

    static void k(Bundle bundle) {
        Iterator<String> it = bundle.keySet().iterator();
        while (it.hasNext()) {
            String next = it.next();
            if (next != null && next.startsWith("google.c.")) {
                it.remove();
            }
        }
    }

    @Override // z2.q
    protected final Intent c(Intent intent) {
        return i.c().d();
    }

    @Override // z2.q
    public final boolean d(Intent intent) {
        if (!"com.google.firebase.messaging.NOTIFICATION_OPEN".equals(intent.getAction())) {
            return false;
        }
        PendingIntent pendingIntent = (PendingIntent) intent.getParcelableExtra("pending_intent");
        if (pendingIntent != null) {
            try {
                pendingIntent.send();
            } catch (PendingIntent.CanceledException unused) {
                Log.e("FirebaseMessaging", "Notification pending intent canceled");
            }
        }
        if (!d3.a.e(intent)) {
            return true;
        }
        d3.a.c(intent);
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00d4  */
    @Override // z2.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void e(android.content.Intent r12) {
        /*
            Method dump skipped, instructions count: 452
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.messaging.FirebaseMessagingService.e(android.content.Intent):void");
    }

    public void f() {
    }

    public void g(RemoteMessage remoteMessage) {
    }

    public void h(String str) {
    }

    public void i(String str) {
    }

    public void j(String str, Exception exc) {
    }
}

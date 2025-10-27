package com.google.firebase.iid;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Messenger;
import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

/* loaded from: classes.dex */
final class g {

    /* renamed from: g, reason: collision with root package name */
    private static int f10513g;

    /* renamed from: h, reason: collision with root package name */
    private static PendingIntent f10514h;

    /* renamed from: b, reason: collision with root package name */
    private final Context f10516b;

    /* renamed from: c, reason: collision with root package name */
    private final z2.p f10517c;

    /* renamed from: e, reason: collision with root package name */
    private Messenger f10519e;

    /* renamed from: f, reason: collision with root package name */
    private zzl f10520f;

    /* renamed from: a, reason: collision with root package name */
    private final m.g<String, TaskCompletionSource<Bundle>> f10515a = new m.g<>();

    /* renamed from: d, reason: collision with root package name */
    private Messenger f10518d = new Messenger(new h(this, Looper.getMainLooper()));

    public g(Context context, z2.p pVar) {
        this.f10516b = context;
        this.f10517c = pVar;
    }

    private static synchronized void a(Context context, Intent intent) {
        if (f10514h == null) {
            Intent intent2 = new Intent();
            intent2.setPackage("com.google.example.invalidpackage");
            f10514h = PendingIntent.getBroadcast(context, 0, intent2, 0);
        }
        intent.putExtra("app", f10514h);
    }

    private final void c(String str, Bundle bundle) {
        synchronized (this.f10515a) {
            TaskCompletionSource<Bundle> taskCompletionSourceRemove = this.f10515a.remove(str);
            if (taskCompletionSourceRemove != null) {
                taskCompletionSourceRemove.c(bundle);
            } else {
                String strValueOf = String.valueOf(str);
                Log.w("FirebaseInstanceId", strValueOf.length() != 0 ? "Missing callback for ".concat(strValueOf) : new String("Missing callback for "));
            }
        }
    }

    private static synchronized String d() {
        int i8;
        i8 = f10513g;
        f10513g = i8 + 1;
        return Integer.toString(i8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:76:0x017f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void e(android.os.Message r8) {
        /*
            Method dump skipped, instructions count: 391
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.iid.g.e(android.os.Message):void");
    }

    private final Bundle g(Bundle bundle) throws IOException {
        Bundle bundleH = h(bundle);
        if (bundleH == null || !bundleH.containsKey("google.messenger")) {
            return bundleH;
        }
        Bundle bundleH2 = h(bundle);
        if (bundleH2 == null || !bundleH2.containsKey("google.messenger")) {
            return bundleH2;
        }
        return null;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:8|(1:10)(1:11)|12|(1:14)|15|(5:(7:17|(0)(2:28|(1:30)(1:31))|61|32|33|e5|37)|61|32|33|e5)|19|64|20|(1:22)(1:23)) */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00b2, code lost:
    
        r1 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00b9, code lost:
    
        if (android.util.Log.isLoggable("FirebaseInstanceId", r3) != false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00bb, code lost:
    
        android.util.Log.d("FirebaseInstanceId", "Messenger failed, fallback to startService");
        r1 = r1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00e6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.google.android.gms.tasks.TaskCompletionSource, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v15, types: [java.util.concurrent.TimeUnit] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x00ca -> B:61:0x00d5). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x00d0 -> B:61:0x00d5). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final android.os.Bundle h(android.os.Bundle r9) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 288
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.iid.g.h(android.os.Bundle):android.os.Bundle");
    }

    final Bundle f(Bundle bundle) throws IOException {
        if (this.f10517c.f() < 12000000) {
            return g(bundle);
        }
        try {
            return (Bundle) Tasks.a(z2.d.f(this.f10516b).d(1, bundle));
        } catch (InterruptedException | ExecutionException e8) {
            if (Log.isLoggable("FirebaseInstanceId", 3)) {
                String strValueOf = String.valueOf(e8);
                StringBuilder sb = new StringBuilder(strValueOf.length() + 22);
                sb.append("Error making request: ");
                sb.append(strValueOf);
                Log.d("FirebaseInstanceId", sb.toString());
            }
            if ((e8.getCause() instanceof z2.n) && ((z2.n) e8.getCause()).a() == 4) {
                return g(bundle);
            }
            return null;
        }
    }
}

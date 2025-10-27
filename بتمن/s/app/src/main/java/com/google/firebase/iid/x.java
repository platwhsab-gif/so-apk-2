package com.google.firebase.iid;

import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.IOException;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
final class x implements z2.b {

    /* renamed from: a, reason: collision with root package name */
    private final v2.b f10560a;

    /* renamed from: b, reason: collision with root package name */
    private final z2.p f10561b;

    /* renamed from: c, reason: collision with root package name */
    private final g f10562c;

    /* renamed from: d, reason: collision with root package name */
    private final Executor f10563d;

    x(v2.b bVar, z2.p pVar, Executor executor) {
        this(bVar, pVar, executor, new g(bVar.b(), pVar));
    }

    private x(v2.b bVar, z2.p pVar, Executor executor, g gVar) {
        this.f10560a = bVar;
        this.f10561b = pVar;
        this.f10562c = gVar;
        this.f10563d = executor;
    }

    private final Task<Bundle> f(String str, String str2, String str3, final Bundle bundle) {
        bundle.putString("scope", str3);
        bundle.putString("sender", str2);
        bundle.putString("subtype", str2);
        bundle.putString("appid", str);
        bundle.putString("gmp_app_id", this.f10560a.e().b());
        bundle.putString("gmsv", Integer.toString(this.f10561b.f()));
        bundle.putString("osv", Integer.toString(Build.VERSION.SDK_INT));
        bundle.putString("app_ver", this.f10561b.d());
        bundle.putString("app_ver_name", this.f10561b.e());
        bundle.putString("cliv", "fiid-12451000");
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.f10563d.execute(new Runnable(this, bundle, taskCompletionSource) { // from class: com.google.firebase.iid.y

            /* renamed from: g, reason: collision with root package name */
            private final x f10564g;

            /* renamed from: h, reason: collision with root package name */
            private final Bundle f10565h;

            /* renamed from: i, reason: collision with root package name */
            private final TaskCompletionSource f10566i;

            {
                this.f10564g = this;
                this.f10565h = bundle;
                this.f10566i = taskCompletionSource;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.f10564g.i(this.f10565h, this.f10566i);
            }
        });
        return taskCompletionSource.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String g(Bundle bundle) throws IOException {
        if (bundle == null) {
            throw new IOException("SERVICE_NOT_AVAILABLE");
        }
        String string = bundle.getString("registration_id");
        if (string != null) {
            return string;
        }
        String string2 = bundle.getString("unregistered");
        if (string2 != null) {
            return string2;
        }
        String string3 = bundle.getString("error");
        if ("RST".equals(string3)) {
            throw new IOException("INSTANCE_ID_RESET");
        }
        if (string3 != null) {
            throw new IOException(string3);
        }
        String strValueOf = String.valueOf(bundle);
        StringBuilder sb = new StringBuilder(strValueOf.length() + 21);
        sb.append("Unexpected response: ");
        sb.append(strValueOf);
        Log.w("FirebaseInstanceId", sb.toString(), new Throwable());
        throw new IOException("SERVICE_NOT_AVAILABLE");
    }

    private final <T> Task<Void> j(Task<T> task) {
        return task.f(o.c(), new z(this));
    }

    private final Task<String> k(Task<Bundle> task) {
        return task.f(this.f10563d, new a0(this));
    }

    @Override // z2.b
    public final Task<Void> a(String str, String str2, String str3) {
        Bundle bundle = new Bundle();
        String strValueOf = String.valueOf(str3);
        bundle.putString("gcm.topic", strValueOf.length() != 0 ? "/topics/".concat(strValueOf) : new String("/topics/"));
        bundle.putString("delete", "1");
        String strValueOf2 = String.valueOf(str3);
        return j(k(f(str, str2, strValueOf2.length() != 0 ? "/topics/".concat(strValueOf2) : new String("/topics/"), bundle)));
    }

    @Override // z2.b
    public final Task<Void> b(String str, String str2, String str3) {
        Bundle bundle = new Bundle();
        String strValueOf = String.valueOf(str3);
        bundle.putString("gcm.topic", strValueOf.length() != 0 ? "/topics/".concat(strValueOf) : new String("/topics/"));
        String strValueOf2 = String.valueOf(str3);
        return j(k(f(str, str2, strValueOf2.length() != 0 ? "/topics/".concat(strValueOf2) : new String("/topics/"), bundle)));
    }

    @Override // z2.b
    public final Task<String> c(String str, String str2, String str3, String str4) {
        return k(f(str, str3, str4, new Bundle()));
    }

    @Override // z2.b
    public final boolean d() {
        return false;
    }

    @Override // z2.b
    public final boolean e() {
        return this.f10561b.c() != 0;
    }

    final /* synthetic */ void i(Bundle bundle, TaskCompletionSource taskCompletionSource) {
        try {
            taskCompletionSource.c(this.f10562c.f(bundle));
        } catch (IOException e8) {
            taskCompletionSource.b(e8);
        }
    }
}

package com.google.android.gms.internal.appset;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import com.google.android.gms.appset.AppSetIdClient;
import com.google.android.gms.appset.AppSetIdInfo;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.DefaultClock;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class zzl implements AppSetIdClient {

    /* renamed from: e, reason: collision with root package name */
    private static AppSetIdClient f10059e;

    /* renamed from: a, reason: collision with root package name */
    private final Context f10060a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f10061b;

    /* renamed from: c, reason: collision with root package name */
    private final ScheduledExecutorService f10062c;

    /* renamed from: d, reason: collision with root package name */
    private final ExecutorService f10063d;

    zzl(Context context) {
        this.f10061b = false;
        ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor();
        this.f10062c = scheduledExecutorServiceNewSingleThreadScheduledExecutor;
        this.f10063d = Executors.newSingleThreadExecutor();
        this.f10060a = context;
        if (this.f10061b) {
            return;
        }
        scheduledExecutorServiceNewSingleThreadScheduledExecutor.scheduleAtFixedRate(new a(this, null), 0L, 86400L, TimeUnit.SECONDS);
        this.f10061b = true;
    }

    static synchronized AppSetIdClient d(Context context) {
        Preconditions.l(context, "Context must not be null");
        if (f10059e == null) {
            f10059e = new zzl(context.getApplicationContext());
        }
        return f10059e;
    }

    protected static final void f(Context context) {
        if (!g(context).edit().remove("app_set_id").commit()) {
            String strValueOf = String.valueOf(context.getPackageName());
            Log.e("AppSet", strValueOf.length() != 0 ? "Failed to clear app set ID generated for App ".concat(strValueOf) : new String("Failed to clear app set ID generated for App "));
        }
        if (g(context).edit().remove("app_set_id_last_used_time").commit()) {
            return;
        }
        String strValueOf2 = String.valueOf(context.getPackageName());
        Log.e("AppSet", strValueOf2.length() != 0 ? "Failed to clear app set ID last used time for App ".concat(strValueOf2) : new String("Failed to clear app set ID last used time for App "));
    }

    private static final SharedPreferences g(Context context) {
        return context.getSharedPreferences("app_set_id_storage", 0);
    }

    private static final void h(Context context) throws b {
        if (g(context).edit().putLong("app_set_id_last_used_time", DefaultClock.d().b()).commit()) {
            return;
        }
        String strValueOf = String.valueOf(context.getPackageName());
        Log.e("AppSet", strValueOf.length() != 0 ? "Failed to store app set ID last used time for App ".concat(strValueOf) : new String("Failed to store app set ID last used time for App "));
        throw new b("Failed to store the app set ID last used time.");
    }

    @Override // com.google.android.gms.appset.AppSetIdClient
    public final Task<AppSetIdInfo> a() {
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.f10063d.execute(new Runnable() { // from class: com.google.android.gms.internal.appset.zzh
            @Override // java.lang.Runnable
            public final void run() {
                this.f10057g.e(taskCompletionSource);
            }
        });
        return taskCompletionSource.a();
    }

    protected final long b() {
        long j8 = g(this.f10060a).getLong("app_set_id_last_used_time", -1L);
        if (j8 != -1) {
            return j8 + 33696000000L;
        }
        return -1L;
    }

    final /* synthetic */ void e(TaskCompletionSource taskCompletionSource) {
        String string = g(this.f10060a).getString("app_set_id", null);
        long jB = b();
        if (string == null || DefaultClock.d().b() > jB) {
            string = UUID.randomUUID().toString();
            try {
                Context context = this.f10060a;
                if (!g(context).edit().putString("app_set_id", string).commit()) {
                    String strValueOf = String.valueOf(context.getPackageName());
                    Log.e("AppSet", strValueOf.length() != 0 ? "Failed to store app set ID generated for App ".concat(strValueOf) : new String("Failed to store app set ID generated for App "));
                    throw new b("Failed to store the app set ID.");
                }
                h(context);
                Context context2 = this.f10060a;
                if (!g(context2).edit().putLong("app_set_id_creation_time", DefaultClock.d().b()).commit()) {
                    String strValueOf2 = String.valueOf(context2.getPackageName());
                    Log.e("AppSet", strValueOf2.length() != 0 ? "Failed to store app set ID creation time for App ".concat(strValueOf2) : new String("Failed to store app set ID creation time for App "));
                    throw new b("Failed to store the app set ID creation time.");
                }
            } catch (b e8) {
                taskCompletionSource.b(e8);
                return;
            }
        } else {
            try {
                h(this.f10060a);
            } catch (b e9) {
                taskCompletionSource.b(e9);
                return;
            }
        }
        taskCompletionSource.c(new AppSetIdInfo(string, 1));
    }
}

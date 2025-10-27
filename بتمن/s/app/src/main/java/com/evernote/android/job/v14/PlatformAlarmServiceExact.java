package com.evernote.android.job.v14;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import com.evernote.android.job.j;
import java.util.HashSet;
import java.util.Set;
import o0.d;

/* loaded from: classes.dex */
public final class PlatformAlarmServiceExact extends Service {

    /* renamed from: j, reason: collision with root package name */
    private static final d f4386j = new d("PlatformAlarmServiceExact");

    /* renamed from: g, reason: collision with root package name */
    private final Object f4387g = new Object();

    /* renamed from: h, reason: collision with root package name */
    private volatile Set<Integer> f4388h;

    /* renamed from: i, reason: collision with root package name */
    private volatile int f4389i;

    class a implements Runnable {

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ Intent f4390g;

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ int f4391h;

        a(Intent intent, int i8) {
            this.f4390g = intent;
            this.f4391h = i8;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                PlatformAlarmService.j(this.f4390g, PlatformAlarmServiceExact.this, PlatformAlarmServiceExact.f4386j);
            } finally {
                j.a.f(this.f4390g);
                PlatformAlarmServiceExact.this.d(this.f4391h);
            }
        }
    }

    public static Intent c(Context context, int i8, Bundle bundle) {
        Intent intent = new Intent(context, (Class<?>) PlatformAlarmServiceExact.class);
        intent.putExtra("EXTRA_JOB_ID", i8);
        if (bundle != null) {
            intent.putExtra("EXTRA_TRANSIENT_EXTRAS", bundle);
        }
        return intent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(int i8) {
        synchronized (this.f4387g) {
            Set<Integer> set = this.f4388h;
            if (set != null) {
                set.remove(Integer.valueOf(i8));
                if (set.isEmpty()) {
                    stopSelfResult(this.f4389i);
                }
            }
        }
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        this.f4388h = new HashSet();
    }

    @Override // android.app.Service
    public void onDestroy() {
        synchronized (this.f4387g) {
            this.f4388h = null;
            this.f4389i = 0;
        }
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i8, int i9) {
        synchronized (this.f4387g) {
            this.f4388h.add(Integer.valueOf(i9));
            this.f4389i = i9;
        }
        com.evernote.android.job.d.b().execute(new a(intent, i9));
        return 2;
    }
}

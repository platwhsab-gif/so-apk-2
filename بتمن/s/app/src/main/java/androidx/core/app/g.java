package androidx.core.app;

import android.app.Service;
import android.app.job.JobInfo;
import android.app.job.JobParameters;
import android.app.job.JobScheduler;
import android.app.job.JobServiceEngine;
import android.app.job.JobWorkItem;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.AsyncTask;
import android.os.Build;
import android.os.IBinder;
import android.os.PowerManager;
import java.util.ArrayList;
import java.util.HashMap;

@Deprecated
/* loaded from: classes.dex */
public abstract class g extends Service {

    /* renamed from: n, reason: collision with root package name */
    static final Object f1640n = new Object();

    /* renamed from: o, reason: collision with root package name */
    static final HashMap<ComponentName, h> f1641o = new HashMap<>();

    /* renamed from: g, reason: collision with root package name */
    b f1642g;

    /* renamed from: h, reason: collision with root package name */
    h f1643h;

    /* renamed from: i, reason: collision with root package name */
    a f1644i;

    /* renamed from: j, reason: collision with root package name */
    boolean f1645j = false;

    /* renamed from: k, reason: collision with root package name */
    boolean f1646k = false;

    /* renamed from: l, reason: collision with root package name */
    boolean f1647l = false;

    /* renamed from: m, reason: collision with root package name */
    final ArrayList<d> f1648m;

    final class a extends AsyncTask<Void, Void, Void> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void doInBackground(Void... voidArr) {
            while (true) {
                e eVarA = g.this.a();
                if (eVarA == null) {
                    return null;
                }
                g.this.g(eVarA.getIntent());
                eVarA.a();
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onCancelled(Void r12) {
            g.this.i();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(Void r12) {
            g.this.i();
        }
    }

    interface b {
        IBinder a();

        e b();
    }

    static final class c extends h {

        /* renamed from: d, reason: collision with root package name */
        private final Context f1650d;

        /* renamed from: e, reason: collision with root package name */
        private final PowerManager.WakeLock f1651e;

        /* renamed from: f, reason: collision with root package name */
        private final PowerManager.WakeLock f1652f;

        /* renamed from: g, reason: collision with root package name */
        boolean f1653g;

        /* renamed from: h, reason: collision with root package name */
        boolean f1654h;

        c(Context context, ComponentName componentName) {
            super(componentName);
            this.f1650d = context.getApplicationContext();
            PowerManager powerManager = (PowerManager) context.getSystemService("power");
            PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(1, componentName.getClassName() + ":launch");
            this.f1651e = wakeLockNewWakeLock;
            wakeLockNewWakeLock.setReferenceCounted(false);
            PowerManager.WakeLock wakeLockNewWakeLock2 = powerManager.newWakeLock(1, componentName.getClassName() + ":run");
            this.f1652f = wakeLockNewWakeLock2;
            wakeLockNewWakeLock2.setReferenceCounted(false);
        }

        @Override // androidx.core.app.g.h
        void a(Intent intent) {
            Intent intent2 = new Intent(intent);
            intent2.setComponent(this.f1665a);
            if (this.f1650d.startService(intent2) != null) {
                synchronized (this) {
                    if (!this.f1653g) {
                        this.f1653g = true;
                        if (!this.f1654h) {
                            this.f1651e.acquire(60000L);
                        }
                    }
                }
            }
        }

        @Override // androidx.core.app.g.h
        public void c() {
            synchronized (this) {
                if (this.f1654h) {
                    if (this.f1653g) {
                        this.f1651e.acquire(60000L);
                    }
                    this.f1654h = false;
                    this.f1652f.release();
                }
            }
        }

        @Override // androidx.core.app.g.h
        public void d() {
            synchronized (this) {
                if (!this.f1654h) {
                    this.f1654h = true;
                    this.f1652f.acquire(600000L);
                    this.f1651e.release();
                }
            }
        }

        @Override // androidx.core.app.g.h
        public void e() {
            synchronized (this) {
                this.f1653g = false;
            }
        }
    }

    final class d implements e {

        /* renamed from: a, reason: collision with root package name */
        final Intent f1655a;

        /* renamed from: b, reason: collision with root package name */
        final int f1656b;

        d(Intent intent, int i8) {
            this.f1655a = intent;
            this.f1656b = i8;
        }

        @Override // androidx.core.app.g.e
        public void a() {
            g.this.stopSelf(this.f1656b);
        }

        @Override // androidx.core.app.g.e
        public Intent getIntent() {
            return this.f1655a;
        }
    }

    interface e {
        void a();

        Intent getIntent();
    }

    static final class f extends JobServiceEngine implements b {

        /* renamed from: a, reason: collision with root package name */
        final g f1658a;

        /* renamed from: b, reason: collision with root package name */
        final Object f1659b;

        /* renamed from: c, reason: collision with root package name */
        JobParameters f1660c;

        final class a implements e {

            /* renamed from: a, reason: collision with root package name */
            final JobWorkItem f1661a;

            a(JobWorkItem jobWorkItem) {
                this.f1661a = jobWorkItem;
            }

            @Override // androidx.core.app.g.e
            public void a() {
                synchronized (f.this.f1659b) {
                    JobParameters jobParameters = f.this.f1660c;
                    if (jobParameters != null) {
                        jobParameters.completeWork(this.f1661a);
                    }
                }
            }

            @Override // androidx.core.app.g.e
            public Intent getIntent() {
                return this.f1661a.getIntent();
            }
        }

        f(g gVar) {
            super(gVar);
            this.f1659b = new Object();
            this.f1658a = gVar;
        }

        @Override // androidx.core.app.g.b
        public IBinder a() {
            return getBinder();
        }

        @Override // androidx.core.app.g.b
        public e b() {
            synchronized (this.f1659b) {
                JobParameters jobParameters = this.f1660c;
                if (jobParameters == null) {
                    return null;
                }
                JobWorkItem jobWorkItemDequeueWork = jobParameters.dequeueWork();
                if (jobWorkItemDequeueWork == null) {
                    return null;
                }
                jobWorkItemDequeueWork.getIntent().setExtrasClassLoader(this.f1658a.getClassLoader());
                return new a(jobWorkItemDequeueWork);
            }
        }

        @Override // android.app.job.JobServiceEngine
        public boolean onStartJob(JobParameters jobParameters) {
            this.f1660c = jobParameters;
            this.f1658a.e(false);
            return true;
        }

        @Override // android.app.job.JobServiceEngine
        public boolean onStopJob(JobParameters jobParameters) {
            boolean zB = this.f1658a.b();
            synchronized (this.f1659b) {
                this.f1660c = null;
            }
            return zB;
        }
    }

    /* renamed from: androidx.core.app.g$g, reason: collision with other inner class name */
    static final class C0024g extends h {

        /* renamed from: d, reason: collision with root package name */
        private final JobInfo f1663d;

        /* renamed from: e, reason: collision with root package name */
        private final JobScheduler f1664e;

        C0024g(Context context, ComponentName componentName, int i8) {
            super(componentName);
            b(i8);
            this.f1663d = new JobInfo.Builder(i8, this.f1665a).setOverrideDeadline(0L).build();
            this.f1664e = (JobScheduler) context.getApplicationContext().getSystemService("jobscheduler");
        }

        @Override // androidx.core.app.g.h
        void a(Intent intent) {
            this.f1664e.enqueue(this.f1663d, new JobWorkItem(intent));
        }
    }

    static abstract class h {

        /* renamed from: a, reason: collision with root package name */
        final ComponentName f1665a;

        /* renamed from: b, reason: collision with root package name */
        boolean f1666b;

        /* renamed from: c, reason: collision with root package name */
        int f1667c;

        h(ComponentName componentName) {
            this.f1665a = componentName;
        }

        abstract void a(Intent intent);

        void b(int i8) {
            if (!this.f1666b) {
                this.f1666b = true;
                this.f1667c = i8;
            } else {
                if (this.f1667c == i8) {
                    return;
                }
                throw new IllegalArgumentException("Given job ID " + i8 + " is different than previous " + this.f1667c);
            }
        }

        public void c() {
        }

        public void d() {
        }

        public void e() {
        }
    }

    public g() {
        this.f1648m = Build.VERSION.SDK_INT >= 26 ? null : new ArrayList<>();
    }

    public static void c(Context context, ComponentName componentName, int i8, Intent intent) {
        if (intent == null) {
            throw new IllegalArgumentException("work must not be null");
        }
        synchronized (f1640n) {
            h hVarF = f(context, componentName, true, i8);
            hVarF.b(i8);
            hVarF.a(intent);
        }
    }

    public static void d(Context context, Class<?> cls, int i8, Intent intent) {
        c(context, new ComponentName(context, cls), i8, intent);
    }

    static h f(Context context, ComponentName componentName, boolean z8, int i8) {
        h cVar;
        HashMap<ComponentName, h> map = f1641o;
        h hVar = map.get(componentName);
        if (hVar != null) {
            return hVar;
        }
        if (Build.VERSION.SDK_INT < 26) {
            cVar = new c(context, componentName);
        } else {
            if (!z8) {
                throw new IllegalArgumentException("Can't be here without a job id");
            }
            cVar = new C0024g(context, componentName, i8);
        }
        h hVar2 = cVar;
        map.put(componentName, hVar2);
        return hVar2;
    }

    e a() {
        b bVar = this.f1642g;
        if (bVar != null) {
            return bVar.b();
        }
        synchronized (this.f1648m) {
            if (this.f1648m.size() <= 0) {
                return null;
            }
            return this.f1648m.remove(0);
        }
    }

    boolean b() {
        a aVar = this.f1644i;
        if (aVar != null) {
            aVar.cancel(this.f1645j);
        }
        this.f1646k = true;
        return h();
    }

    void e(boolean z8) {
        if (this.f1644i == null) {
            this.f1644i = new a();
            h hVar = this.f1643h;
            if (hVar != null && z8) {
                hVar.d();
            }
            this.f1644i.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
        }
    }

    protected abstract void g(Intent intent);

    public boolean h() {
        return true;
    }

    void i() {
        ArrayList<d> arrayList = this.f1648m;
        if (arrayList != null) {
            synchronized (arrayList) {
                this.f1644i = null;
                ArrayList<d> arrayList2 = this.f1648m;
                if (arrayList2 != null && arrayList2.size() > 0) {
                    e(false);
                } else if (!this.f1647l) {
                    this.f1643h.c();
                }
            }
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        b bVar = this.f1642g;
        if (bVar != null) {
            return bVar.a();
        }
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        if (Build.VERSION.SDK_INT >= 26) {
            this.f1642g = new f(this);
            this.f1643h = null;
        } else {
            this.f1642g = null;
            this.f1643h = f(this, new ComponentName(this, getClass()), false, 0);
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        ArrayList<d> arrayList = this.f1648m;
        if (arrayList != null) {
            synchronized (arrayList) {
                this.f1647l = true;
                this.f1643h.c();
            }
        }
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i8, int i9) {
        if (this.f1648m == null) {
            return 2;
        }
        this.f1643h.e();
        synchronized (this.f1648m) {
            ArrayList<d> arrayList = this.f1648m;
            if (intent == null) {
                intent = new Intent();
            }
            arrayList.add(new d(intent, i9));
            e(true);
        }
        return 3;
    }
}

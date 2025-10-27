package b4;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Log;
import c4.d;
import com.pushpole.sdk.Constants;
import com.pushpole.sdk.internal.log.f;
import com.pushpole.sdk.service.IntentTaskRunner;
import g4.j;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class e {

    /* renamed from: e, reason: collision with root package name */
    private static volatile e f2949e;

    /* renamed from: a, reason: collision with root package name */
    public Map<String, b4.b> f2950a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public d4.a f2951b;

    /* renamed from: c, reason: collision with root package name */
    public Context f2952c;

    /* renamed from: d, reason: collision with root package name */
    public Handler f2953d;

    final class a implements Runnable {

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ b4.b f2954g;

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ j f2955h = null;

        a(b4.b bVar) {
            this.f2954g = bVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                this.f2954g.a(e.this.f2952c, this.f2955h);
            } catch (Exception e8) {
                f.t("Error occurred while running async task", e8);
                Log.e("PushPole", "Failed to run PushPole task", e8);
            }
        }
    }

    public class b implements Runnable {

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ b4.b f2957g;

        public b(b4.b bVar) {
            this.f2957g = bVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                this.f2957g.a(e.this.f2952c, null);
            } catch (Exception e8) {
                f.t("Error occurred while running async task", e8);
                Log.e("PushPole", "Failed to run PushPole task", e8);
            }
        }
    }

    private e(Context context) {
        this.f2951b = new e4.b(context);
        HandlerThread handlerThread = new HandlerThread("pushpole-background", 10);
        handlerThread.start();
        this.f2953d = new Handler(handlerThread.getLooper());
    }

    private static int a(j jVar) {
        int i8;
        try {
            i8 = Integer.parseInt(jVar.h(Constants.a("\u0085x\u0087\u0085\u008crv\u0082\u0088\u0081\u0087"), "0"));
        } catch (NumberFormatException unused) {
            i8 = 0;
        }
        int i9 = i8 + 1;
        jVar.put(Constants.a("\u0085x\u0087\u0085\u008crv\u0082\u0088\u0081\u0087"), String.valueOf(i9));
        return i9;
    }

    public static e e(Context context) {
        if (f2949e == null) {
            synchronized (e.class) {
                if (f2949e == null) {
                    f2949e = new e(context);
                }
            }
        }
        f2949e.f2952c = context;
        return f2949e;
    }

    public static String f(Class<? extends c> cls, String str) {
        String name = cls.getName();
        if (str == null) {
            return name;
        }
        return name + "#" + str;
    }

    public static boolean i(Class<? extends c> cls) {
        return cls.getAnnotation(c4.c.class) != null;
    }

    private Class<? extends c> j(String str) {
        try {
            try {
                if (str.contains("#")) {
                    str = str.split("#")[0];
                }
            } catch (IllegalArgumentException unused) {
                return null;
            }
            try {
                return getClass().getClassLoader().loadClass(str).asSubclass(c.class);
            } catch (ClassNotFoundException unused2) {
                f.q("Task " + str + " not found", new Object[0]);
                return null;
            }
        } catch (ClassNotFoundException unused3) {
            str = null;
        }
    }

    public final int b(String str) {
        f.g("Running GCM Task", new com.pushpole.sdk.internal.log.c("Tag", str));
        Class<? extends c> clsJ = j(str);
        String str2 = str.contains("#") ? str.split("#")[1] : null;
        j jVarC = str2 == null ? null : y3.b.e(this.f2952c).c(str2);
        if (clsJ == null) {
            f.q("Invalid task type %s", str);
        } else {
            try {
                c cVarNewInstance = clsJ.newInstance();
                int iA = jVarC != null ? a(jVarC) : -1;
                int iA2 = cVarNewInstance.a(this.f2952c, jVarC);
                if (jVarC != null && iA2 != d.f2947i) {
                    y3.b.e(this.f2952c).h(str2);
                } else if (jVarC != null) {
                    y3.b.e(this.f2952c).f(str2, jVarC);
                }
                if (iA2 == d.f2947i && iA >= 0) {
                    if (((c4.a) clsJ.getAnnotation(c4.a.class)) != null && iA > 3) {
                        f.q("Task " + clsJ + " failed too many times, aborting", new Object[0]);
                        if (clsJ.getName().contains("NotificationBuildTask")) {
                            b4.a.b(this.f2952c, jVarC.h(Constants.a("\u0080x\u0086\u0086tzxr|w"), null), 2);
                        }
                        return d.f2946h;
                    }
                    f.q("Task " + clsJ + " attempt %d failed", Integer.valueOf(iA));
                }
                return iA2;
            } catch (IllegalAccessException e8) {
                f.t("Creating task instance %s failed", str, e8);
            } catch (InstantiationException e9) {
                f.t("Creating task instance %s failed", str, e9);
            }
        }
        return d.f2946h;
    }

    public final Intent d(Class<? extends c> cls, j jVar) {
        Intent intent = new Intent(this.f2952c, (Class<?>) IntentTaskRunner.class);
        intent.setAction(Constants.a("v\u0082A\u0085\u0082\u0081t\u0086{A\u0083\u0088\u0086{xAehargTf^"));
        intent.putExtra(Constants.a("\u0087t\u0086~r\u0087\u008c\u0083x"), cls.getName());
        intent.putExtra(Constants.a("\u0087t\u0086~rwt\u0087t"), jVar.i().toString());
        return intent;
    }

    public final void g(b4.b bVar) {
        try {
            this.f2953d.post(new a(bVar));
        } catch (Exception e8) {
            f.t("Error occurred while running task on async thread", e8);
            Log.e("PushPole", "Failed to run PushPole task on async thread", e8);
        }
    }

    public final void h(Class<? extends c> cls, j jVar, c4.d dVar) {
        d.a aVar = new d.a();
        if (dVar != null) {
            aVar.e(dVar);
        }
        if (i(cls)) {
            aVar.a(Boolean.TRUE);
        }
        if (((c4.a) cls.getAnnotation(c4.a.class)) == null) {
            new c4.b();
        }
        aVar.d();
        c4.d dVar2 = aVar.f3178a;
        String strB = null;
        if (i(cls)) {
            strB = cls.getSimpleName();
        } else if (jVar != null) {
            strB = g4.b.b(4);
        }
        if (jVar != null) {
            y3.b.e(this.f2952c).f(strB, jVar);
        }
        String strF = f(cls, strB);
        this.f2951b.c(this.f2952c, strF, dVar2);
        f.g("Scheduling GCM Task", new com.pushpole.sdk.internal.log.c("Type", cls.toString(), "Tag", strF));
    }
}

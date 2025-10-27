package com.pushpole.sdk.internal.log;

import android.content.Context;
import android.util.Log;
import com.pushpole.sdk.Constants;
import java.lang.Thread;
import java.util.Date;
import java.util.Random;

/* loaded from: classes.dex */
public class a implements Thread.UncaughtExceptionHandler {

    /* renamed from: c, reason: collision with root package name */
    private static volatile a f10863c;

    /* renamed from: a, reason: collision with root package name */
    private Context f10864a;

    /* renamed from: b, reason: collision with root package name */
    private Thread.UncaughtExceptionHandler f10865b;

    private a(Context context) {
        this.f10864a = context;
    }

    public static a a(Context context) {
        if (f10863c == null) {
            synchronized (a.class) {
                if (f10863c == null) {
                    f10863c = new a(context.getApplicationContext());
                }
            }
        }
        return f10863c;
    }

    private static b b(Throwable th) {
        String name;
        StackTraceElement stackTraceElementC = c(th.getStackTrace());
        String simpleName = th.getClass().getSimpleName();
        if (th.getStackTrace().length > 0) {
            simpleName = simpleName + String.format(": %s.%s", stackTraceElementC.getFileName(), Integer.valueOf(stackTraceElementC.getLineNumber()));
        }
        if (th.getMessage() != null) {
            name = th.getMessage();
            if (stackTraceElementC != null) {
                name = name + "\n" + String.format(": %s.%s:%s | ", stackTraceElementC.getClassName(), stackTraceElementC.getMethodName(), Integer.valueOf(stackTraceElementC.getLineNumber()));
            }
        } else {
            name = th.getClass().getName();
            if (stackTraceElementC != null) {
                name = name + "\n" + String.format(": %s.%s", stackTraceElementC.getClassName(), stackTraceElementC.getMethodName());
            }
        }
        b bVar = new b();
        bVar.f10868c = simpleName;
        bVar.f10869d = name + "\n -- PushPole ExceptionCatcher -- ";
        bVar.f10871f = th;
        bVar.f10872g = new Date().getTime();
        return bVar;
    }

    private static StackTraceElement c(StackTraceElement[] stackTraceElementArr) {
        for (int i8 = 0; i8 < stackTraceElementArr.length; i8++) {
            String className = stackTraceElementArr[i8].getClassName();
            if (!className.startsWith("android.") && !className.startsWith("java.") && !className.startsWith("dalvik.") && !className.startsWith("com.android.") && !className.startsWith("com.pushpole.sdk.internal.log.")) {
                return stackTraceElementArr[i8];
            }
        }
        if (stackTraceElementArr.length > 0) {
            return stackTraceElementArr[0];
        }
        return null;
    }

    public static void d(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        if (uncaughtExceptionHandler instanceof a) {
            return;
        }
        f10863c.f10865b = uncaughtExceptionHandler;
    }

    public static void f(Context context) {
        if (f10863c.f10865b == null) {
            a(context);
            d(Thread.getDefaultUncaughtExceptionHandler());
        }
        if (Thread.getDefaultUncaughtExceptionHandler() instanceof a) {
            return;
        }
        Thread.setDefaultUncaughtExceptionHandler(a(context));
    }

    private static boolean g(StackTraceElement[] stackTraceElementArr) {
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            String className = stackTraceElement.getClassName();
            if (className.startsWith("com.pushpole.sdk.") || className.startsWith("com.evernote.android.job.")) {
                return true;
            }
        }
        return false;
    }

    public final void e(Throwable th, boolean z8) {
        Log.d("PushPole", "Exception caught " + f.a().j().size());
        Log.wtf("PushPole", "Exception caught ", th);
        f.b(this.f10864a);
        b bVarB = b(th);
        bVarB.f10873h = z8;
        f.a().o(bVarB);
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        int iA = y3.b.e(this.f10864a).a(Constants.a("\u0088\u0086x\u0085r\u0086x\u0081\u0087\u0085\u008cr\u0085x\u0083\u0082\u0085\u0087r\u0083x\u0085vx\u0081\u0087"), 100);
        if (!((iA > 0 && iA != 100 && new Random(System.currentTimeMillis()).nextInt(100) <= iA) || iA == 100)) {
            f.h("Report rate is set to " + iA + " . This error log will not send to server.", new Object[0]);
            return;
        }
        if (g(th.getStackTrace())) {
            e(th, true);
            f.h("exception is related to pushpole, sending it with pushpole tag", new Object[0]);
        } else {
            e(th, false);
            f.h("exception is NOT related to pushpole.", new Object[0]);
            this.f10865b.uncaughtException(thread, th);
        }
    }
}

package x7;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;
import x7.c;
import x7.f;

/* loaded from: classes.dex */
class o {

    /* renamed from: a, reason: collision with root package name */
    private static final o f18872a = e();

    static class a extends o {

        /* renamed from: x7.o$a$a, reason: collision with other inner class name */
        static class ExecutorC0234a implements Executor {

            /* renamed from: g, reason: collision with root package name */
            private final Handler f18873g = new Handler(Looper.getMainLooper());

            ExecutorC0234a() {
            }

            @Override // java.util.concurrent.Executor
            public void execute(Runnable runnable) {
                this.f18873g.post(runnable);
            }
        }

        a() {
        }

        @Override // x7.o
        List<? extends c.a> a(Executor executor) {
            if (executor == null) {
                throw new AssertionError();
            }
            g gVar = new g(executor);
            return Build.VERSION.SDK_INT >= 24 ? Arrays.asList(e.f18763a, gVar) : Collections.singletonList(gVar);
        }

        @Override // x7.o
        public Executor b() {
            return new ExecutorC0234a();
        }

        @Override // x7.o
        List<? extends f.a> c() {
            return Build.VERSION.SDK_INT >= 24 ? Collections.singletonList(m.f18825a) : Collections.emptyList();
        }

        @Override // x7.o
        int d() {
            return Build.VERSION.SDK_INT >= 24 ? 1 : 0;
        }

        @Override // x7.o
        @IgnoreJRERequirement
        boolean h(Method method) {
            if (Build.VERSION.SDK_INT < 24) {
                return false;
            }
            return method.isDefault();
        }
    }

    @IgnoreJRERequirement
    static class b extends o {
        b() {
        }

        @Override // x7.o
        List<? extends c.a> a(Executor executor) {
            ArrayList arrayList = new ArrayList(2);
            arrayList.add(e.f18763a);
            arrayList.add(new g(executor));
            return Collections.unmodifiableList(arrayList);
        }

        @Override // x7.o
        List<? extends f.a> c() {
            return Collections.singletonList(m.f18825a);
        }

        @Override // x7.o
        int d() {
            return 1;
        }

        @Override // x7.o
        Object g(Method method, Class<?> cls, Object obj, Object... objArr) throws Throwable {
            Constructor declaredConstructor = MethodHandles.Lookup.class.getDeclaredConstructor(Class.class, Integer.TYPE);
            declaredConstructor.setAccessible(true);
            return ((MethodHandles.Lookup) declaredConstructor.newInstance(cls, -1)).unreflectSpecial(method, cls).bindTo(obj).invokeWithArguments(objArr);
        }

        @Override // x7.o
        boolean h(Method method) {
            return method.isDefault();
        }
    }

    o() {
    }

    private static o e() {
        try {
            Class.forName("android.os.Build");
            if (Build.VERSION.SDK_INT != 0) {
                return new a();
            }
        } catch (ClassNotFoundException unused) {
        }
        try {
            Class.forName("java.util.Optional");
            return new b();
        } catch (ClassNotFoundException unused2) {
            return new o();
        }
    }

    static o f() {
        return f18872a;
    }

    List<? extends c.a> a(Executor executor) {
        return Collections.singletonList(new g(executor));
    }

    Executor b() {
        return null;
    }

    List<? extends f.a> c() {
        return Collections.emptyList();
    }

    int d() {
        return 0;
    }

    Object g(Method method, Class<?> cls, Object obj, Object... objArr) throws Throwable {
        throw new UnsupportedOperationException();
    }

    boolean h(Method method) {
        return false;
    }
}

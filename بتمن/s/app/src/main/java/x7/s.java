package x7;

import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import okhttp3.a0;
import okhttp3.c0;
import okhttp3.d;
import x7.a;
import x7.c;
import x7.f;

/* loaded from: classes.dex */
public final class s {

    /* renamed from: a, reason: collision with root package name */
    private final Map<Method, t<?>> f18928a = new ConcurrentHashMap();

    /* renamed from: b, reason: collision with root package name */
    final d.a f18929b;

    /* renamed from: c, reason: collision with root package name */
    final okhttp3.s f18930c;

    /* renamed from: d, reason: collision with root package name */
    final List<f.a> f18931d;

    /* renamed from: e, reason: collision with root package name */
    final List<c.a> f18932e;

    /* renamed from: f, reason: collision with root package name */
    final Executor f18933f;

    /* renamed from: g, reason: collision with root package name */
    final boolean f18934g;

    class a implements InvocationHandler {

        /* renamed from: a, reason: collision with root package name */
        private final o f18935a = o.f();

        /* renamed from: b, reason: collision with root package name */
        private final Object[] f18936b = new Object[0];

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ Class f18937c;

        a(Class cls) {
            this.f18937c = cls;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            if (method.getDeclaringClass() == Object.class) {
                return method.invoke(this, objArr);
            }
            if (this.f18935a.h(method)) {
                return this.f18935a.g(method, this.f18937c, obj, objArr);
            }
            t<?> tVarD = s.this.d(method);
            if (objArr == null) {
                objArr = this.f18936b;
            }
            return tVarD.a(objArr);
        }
    }

    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        private final o f18939a;

        /* renamed from: b, reason: collision with root package name */
        private d.a f18940b;

        /* renamed from: c, reason: collision with root package name */
        private okhttp3.s f18941c;

        /* renamed from: d, reason: collision with root package name */
        private final List<f.a> f18942d;

        /* renamed from: e, reason: collision with root package name */
        private final List<c.a> f18943e;

        /* renamed from: f, reason: collision with root package name */
        private Executor f18944f;

        /* renamed from: g, reason: collision with root package name */
        private boolean f18945g;

        public b() {
            this(o.f());
        }

        b(o oVar) {
            this.f18942d = new ArrayList();
            this.f18943e = new ArrayList();
            this.f18939a = oVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public b a(f.a aVar) {
            this.f18942d.add(w.b(aVar, "factory == null"));
            return this;
        }

        public b b(String str) {
            w.b(str, "baseUrl == null");
            return c(okhttp3.s.l(str));
        }

        public b c(okhttp3.s sVar) {
            w.b(sVar, "baseUrl == null");
            if ("".equals(sVar.r().get(r0.size() - 1))) {
                this.f18941c = sVar;
                return this;
            }
            throw new IllegalArgumentException("baseUrl must end in /: " + sVar);
        }

        public s d() {
            if (this.f18941c == null) {
                throw new IllegalStateException("Base URL required.");
            }
            d.a wVar = this.f18940b;
            if (wVar == null) {
                wVar = new okhttp3.w();
            }
            d.a aVar = wVar;
            Executor executorB = this.f18944f;
            if (executorB == null) {
                executorB = this.f18939a.b();
            }
            Executor executor = executorB;
            ArrayList arrayList = new ArrayList(this.f18943e);
            arrayList.addAll(this.f18939a.a(executor));
            ArrayList arrayList2 = new ArrayList(this.f18942d.size() + 1 + this.f18939a.d());
            arrayList2.add(new x7.a());
            arrayList2.addAll(this.f18942d);
            arrayList2.addAll(this.f18939a.c());
            return new s(aVar, this.f18941c, Collections.unmodifiableList(arrayList2), Collections.unmodifiableList(arrayList), executor, this.f18945g);
        }

        public b e(d.a aVar) {
            this.f18940b = (d.a) w.b(aVar, "factory == null");
            return this;
        }

        public b f(Executor executor) {
            this.f18944f = (Executor) w.b(executor, "executor == null");
            return this;
        }

        public b g(okhttp3.w wVar) {
            return e((d.a) w.b(wVar, "client == null"));
        }
    }

    s(d.a aVar, okhttp3.s sVar, List<f.a> list, List<c.a> list2, Executor executor, boolean z8) {
        this.f18929b = aVar;
        this.f18930c = sVar;
        this.f18931d = list;
        this.f18932e = list2;
        this.f18933f = executor;
        this.f18934g = z8;
    }

    private void c(Class<?> cls) throws SecurityException {
        o oVarF = o.f();
        for (Method method : cls.getDeclaredMethods()) {
            if (!oVarF.h(method) && !Modifier.isStatic(method.getModifiers())) {
                d(method);
            }
        }
    }

    public c<?, ?> a(Type type, Annotation[] annotationArr) {
        return e(null, type, annotationArr);
    }

    public <T> T b(Class<T> cls) throws SecurityException {
        w.v(cls);
        if (this.f18934g) {
            c(cls);
        }
        return (T) Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new a(cls));
    }

    t<?> d(Method method) {
        t<?> tVarB;
        t<?> tVar = this.f18928a.get(method);
        if (tVar != null) {
            return tVar;
        }
        synchronized (this.f18928a) {
            tVarB = this.f18928a.get(method);
            if (tVarB == null) {
                tVarB = t.b(this, method);
                this.f18928a.put(method, tVarB);
            }
        }
        return tVarB;
    }

    public c<?, ?> e(c.a aVar, Type type, Annotation[] annotationArr) {
        w.b(type, "returnType == null");
        w.b(annotationArr, "annotations == null");
        int iIndexOf = this.f18932e.indexOf(aVar) + 1;
        int size = this.f18932e.size();
        for (int i8 = iIndexOf; i8 < size; i8++) {
            c<?, ?> cVarA = this.f18932e.get(i8).a(type, annotationArr, this);
            if (cVarA != null) {
                return cVarA;
            }
        }
        StringBuilder sb = new StringBuilder("Could not locate call adapter for ");
        sb.append(type);
        sb.append(".\n");
        if (aVar != null) {
            sb.append("  Skipped:");
            for (int i9 = 0; i9 < iIndexOf; i9++) {
                sb.append("\n   * ");
                sb.append(this.f18932e.get(i9).getClass().getName());
            }
            sb.append('\n');
        }
        sb.append("  Tried:");
        int size2 = this.f18932e.size();
        while (iIndexOf < size2) {
            sb.append("\n   * ");
            sb.append(this.f18932e.get(iIndexOf).getClass().getName());
            iIndexOf++;
        }
        throw new IllegalArgumentException(sb.toString());
    }

    public <T> f<T, a0> f(f.a aVar, Type type, Annotation[] annotationArr, Annotation[] annotationArr2) {
        w.b(type, "type == null");
        w.b(annotationArr, "parameterAnnotations == null");
        w.b(annotationArr2, "methodAnnotations == null");
        int iIndexOf = this.f18931d.indexOf(aVar) + 1;
        int size = this.f18931d.size();
        for (int i8 = iIndexOf; i8 < size; i8++) {
            f<T, a0> fVar = (f<T, a0>) this.f18931d.get(i8).c(type, annotationArr, annotationArr2, this);
            if (fVar != null) {
                return fVar;
            }
        }
        StringBuilder sb = new StringBuilder("Could not locate RequestBody converter for ");
        sb.append(type);
        sb.append(".\n");
        if (aVar != null) {
            sb.append("  Skipped:");
            for (int i9 = 0; i9 < iIndexOf; i9++) {
                sb.append("\n   * ");
                sb.append(this.f18931d.get(i9).getClass().getName());
            }
            sb.append('\n');
        }
        sb.append("  Tried:");
        int size2 = this.f18931d.size();
        while (iIndexOf < size2) {
            sb.append("\n   * ");
            sb.append(this.f18931d.get(iIndexOf).getClass().getName());
            iIndexOf++;
        }
        throw new IllegalArgumentException(sb.toString());
    }

    public <T> f<c0, T> g(f.a aVar, Type type, Annotation[] annotationArr) {
        w.b(type, "type == null");
        w.b(annotationArr, "annotations == null");
        int iIndexOf = this.f18931d.indexOf(aVar) + 1;
        int size = this.f18931d.size();
        for (int i8 = iIndexOf; i8 < size; i8++) {
            f<c0, T> fVar = (f<c0, T>) this.f18931d.get(i8).d(type, annotationArr, this);
            if (fVar != null) {
                return fVar;
            }
        }
        StringBuilder sb = new StringBuilder("Could not locate ResponseBody converter for ");
        sb.append(type);
        sb.append(".\n");
        if (aVar != null) {
            sb.append("  Skipped:");
            for (int i9 = 0; i9 < iIndexOf; i9++) {
                sb.append("\n   * ");
                sb.append(this.f18931d.get(i9).getClass().getName());
            }
            sb.append('\n');
        }
        sb.append("  Tried:");
        int size2 = this.f18931d.size();
        while (iIndexOf < size2) {
            sb.append("\n   * ");
            sb.append(this.f18931d.get(iIndexOf).getClass().getName());
            iIndexOf++;
        }
        throw new IllegalArgumentException(sb.toString());
    }

    public <T> f<T, a0> h(Type type, Annotation[] annotationArr, Annotation[] annotationArr2) {
        return f(null, type, annotationArr, annotationArr2);
    }

    public <T> f<c0, T> i(Type type, Annotation[] annotationArr) {
        return g(null, type, annotationArr);
    }

    public <T> f<T, String> j(Type type, Annotation[] annotationArr) {
        w.b(type, "type == null");
        w.b(annotationArr, "annotations == null");
        int size = this.f18931d.size();
        for (int i8 = 0; i8 < size; i8++) {
            f<T, String> fVar = (f<T, String>) this.f18931d.get(i8).e(type, annotationArr, this);
            if (fVar != null) {
                return fVar;
            }
        }
        return a.d.f18760a;
    }
}

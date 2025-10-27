package x7;

import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.Map;
import okhttp3.a0;
import okhttp3.v;

/* loaded from: classes.dex */
abstract class n<T> {

    class a extends n<Iterable<T>> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // x7.n
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void a(x7.p pVar, Iterable<T> iterable) throws IOException {
            if (iterable == null) {
                return;
            }
            Iterator<T> it = iterable.iterator();
            while (it.hasNext()) {
                n.this.a(pVar, it.next());
            }
        }
    }

    class b extends n<Object> {
        b() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // x7.n
        void a(x7.p pVar, Object obj) throws IOException {
            if (obj == null) {
                return;
            }
            int length = Array.getLength(obj);
            for (int i8 = 0; i8 < length; i8++) {
                n.this.a(pVar, Array.get(obj, i8));
            }
        }
    }

    static final class c<T> extends n<T> {

        /* renamed from: a, reason: collision with root package name */
        private final Method f18829a;

        /* renamed from: b, reason: collision with root package name */
        private final int f18830b;

        /* renamed from: c, reason: collision with root package name */
        private final x7.f<T, a0> f18831c;

        c(Method method, int i8, x7.f<T, a0> fVar) {
            this.f18829a = method;
            this.f18830b = i8;
            this.f18831c = fVar;
        }

        @Override // x7.n
        void a(x7.p pVar, T t8) {
            if (t8 == null) {
                throw w.p(this.f18829a, this.f18830b, "Body parameter value must not be null.", new Object[0]);
            }
            try {
                pVar.l(this.f18831c.a(t8));
            } catch (IOException e8) {
                throw w.q(this.f18829a, e8, this.f18830b, "Unable to convert " + t8 + " to RequestBody", new Object[0]);
            }
        }
    }

    static final class d<T> extends n<T> {

        /* renamed from: a, reason: collision with root package name */
        private final String f18832a;

        /* renamed from: b, reason: collision with root package name */
        private final x7.f<T, String> f18833b;

        /* renamed from: c, reason: collision with root package name */
        private final boolean f18834c;

        d(String str, x7.f<T, String> fVar, boolean z8) {
            this.f18832a = (String) w.b(str, "name == null");
            this.f18833b = fVar;
            this.f18834c = z8;
        }

        @Override // x7.n
        void a(x7.p pVar, T t8) throws IOException {
            String strA;
            if (t8 == null || (strA = this.f18833b.a(t8)) == null) {
                return;
            }
            pVar.a(this.f18832a, strA, this.f18834c);
        }
    }

    static final class e<T> extends n<Map<String, T>> {

        /* renamed from: a, reason: collision with root package name */
        private final Method f18835a;

        /* renamed from: b, reason: collision with root package name */
        private final int f18836b;

        /* renamed from: c, reason: collision with root package name */
        private final x7.f<T, String> f18837c;

        /* renamed from: d, reason: collision with root package name */
        private final boolean f18838d;

        e(Method method, int i8, x7.f<T, String> fVar, boolean z8) {
            this.f18835a = method;
            this.f18836b = i8;
            this.f18837c = fVar;
            this.f18838d = z8;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // x7.n
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void a(x7.p pVar, Map<String, T> map) throws IOException {
            if (map == null) {
                throw w.p(this.f18835a, this.f18836b, "Field map was null.", new Object[0]);
            }
            for (Map.Entry<String, T> entry : map.entrySet()) {
                String key = entry.getKey();
                if (key == null) {
                    throw w.p(this.f18835a, this.f18836b, "Field map contained null key.", new Object[0]);
                }
                T value = entry.getValue();
                if (value == null) {
                    throw w.p(this.f18835a, this.f18836b, "Field map contained null value for key '" + key + "'.", new Object[0]);
                }
                String strA = this.f18837c.a(value);
                if (strA == null) {
                    throw w.p(this.f18835a, this.f18836b, "Field map value '" + value + "' converted to null by " + this.f18837c.getClass().getName() + " for key '" + key + "'.", new Object[0]);
                }
                pVar.a(key, strA, this.f18838d);
            }
        }
    }

    static final class f<T> extends n<T> {

        /* renamed from: a, reason: collision with root package name */
        private final String f18839a;

        /* renamed from: b, reason: collision with root package name */
        private final x7.f<T, String> f18840b;

        f(String str, x7.f<T, String> fVar) {
            this.f18839a = (String) w.b(str, "name == null");
            this.f18840b = fVar;
        }

        @Override // x7.n
        void a(x7.p pVar, T t8) throws IOException {
            String strA;
            if (t8 == null || (strA = this.f18840b.a(t8)) == null) {
                return;
            }
            pVar.b(this.f18839a, strA);
        }
    }

    static final class g<T> extends n<Map<String, T>> {

        /* renamed from: a, reason: collision with root package name */
        private final Method f18841a;

        /* renamed from: b, reason: collision with root package name */
        private final int f18842b;

        /* renamed from: c, reason: collision with root package name */
        private final x7.f<T, String> f18843c;

        g(Method method, int i8, x7.f<T, String> fVar) {
            this.f18841a = method;
            this.f18842b = i8;
            this.f18843c = fVar;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // x7.n
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void a(x7.p pVar, Map<String, T> map) throws IOException {
            if (map == null) {
                throw w.p(this.f18841a, this.f18842b, "Header map was null.", new Object[0]);
            }
            for (Map.Entry<String, T> entry : map.entrySet()) {
                String key = entry.getKey();
                if (key == null) {
                    throw w.p(this.f18841a, this.f18842b, "Header map contained null key.", new Object[0]);
                }
                T value = entry.getValue();
                if (value == null) {
                    throw w.p(this.f18841a, this.f18842b, "Header map contained null value for key '" + key + "'.", new Object[0]);
                }
                pVar.b(key, this.f18843c.a(value));
            }
        }
    }

    static final class h extends n<okhttp3.r> {

        /* renamed from: a, reason: collision with root package name */
        private final Method f18844a;

        /* renamed from: b, reason: collision with root package name */
        private final int f18845b;

        h(Method method, int i8) {
            this.f18844a = method;
            this.f18845b = i8;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // x7.n
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void a(x7.p pVar, okhttp3.r rVar) {
            if (rVar == null) {
                throw w.p(this.f18844a, this.f18845b, "Headers parameter must not be null.", new Object[0]);
            }
            pVar.c(rVar);
        }
    }

    static final class i<T> extends n<T> {

        /* renamed from: a, reason: collision with root package name */
        private final Method f18846a;

        /* renamed from: b, reason: collision with root package name */
        private final int f18847b;

        /* renamed from: c, reason: collision with root package name */
        private final okhttp3.r f18848c;

        /* renamed from: d, reason: collision with root package name */
        private final x7.f<T, a0> f18849d;

        i(Method method, int i8, okhttp3.r rVar, x7.f<T, a0> fVar) {
            this.f18846a = method;
            this.f18847b = i8;
            this.f18848c = rVar;
            this.f18849d = fVar;
        }

        @Override // x7.n
        void a(x7.p pVar, T t8) {
            if (t8 == null) {
                return;
            }
            try {
                pVar.d(this.f18848c, this.f18849d.a(t8));
            } catch (IOException e8) {
                throw w.p(this.f18846a, this.f18847b, "Unable to convert " + t8 + " to RequestBody", e8);
            }
        }
    }

    static final class j<T> extends n<Map<String, T>> {

        /* renamed from: a, reason: collision with root package name */
        private final Method f18850a;

        /* renamed from: b, reason: collision with root package name */
        private final int f18851b;

        /* renamed from: c, reason: collision with root package name */
        private final x7.f<T, a0> f18852c;

        /* renamed from: d, reason: collision with root package name */
        private final String f18853d;

        j(Method method, int i8, x7.f<T, a0> fVar, String str) {
            this.f18850a = method;
            this.f18851b = i8;
            this.f18852c = fVar;
            this.f18853d = str;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // x7.n
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void a(x7.p pVar, Map<String, T> map) throws IOException {
            if (map == null) {
                throw w.p(this.f18850a, this.f18851b, "Part map was null.", new Object[0]);
            }
            for (Map.Entry<String, T> entry : map.entrySet()) {
                String key = entry.getKey();
                if (key == null) {
                    throw w.p(this.f18850a, this.f18851b, "Part map contained null key.", new Object[0]);
                }
                T value = entry.getValue();
                if (value == null) {
                    throw w.p(this.f18850a, this.f18851b, "Part map contained null value for key '" + key + "'.", new Object[0]);
                }
                pVar.d(okhttp3.r.g("Content-Disposition", "form-data; name=\"" + key + "\"", "Content-Transfer-Encoding", this.f18853d), this.f18852c.a(value));
            }
        }
    }

    static final class k<T> extends n<T> {

        /* renamed from: a, reason: collision with root package name */
        private final Method f18854a;

        /* renamed from: b, reason: collision with root package name */
        private final int f18855b;

        /* renamed from: c, reason: collision with root package name */
        private final String f18856c;

        /* renamed from: d, reason: collision with root package name */
        private final x7.f<T, String> f18857d;

        /* renamed from: e, reason: collision with root package name */
        private final boolean f18858e;

        k(Method method, int i8, String str, x7.f<T, String> fVar, boolean z8) {
            this.f18854a = method;
            this.f18855b = i8;
            this.f18856c = (String) w.b(str, "name == null");
            this.f18857d = fVar;
            this.f18858e = z8;
        }

        @Override // x7.n
        void a(x7.p pVar, T t8) throws IOException {
            if (t8 != null) {
                pVar.f(this.f18856c, this.f18857d.a(t8), this.f18858e);
                return;
            }
            throw w.p(this.f18854a, this.f18855b, "Path parameter \"" + this.f18856c + "\" value must not be null.", new Object[0]);
        }
    }

    static final class l<T> extends n<T> {

        /* renamed from: a, reason: collision with root package name */
        private final String f18859a;

        /* renamed from: b, reason: collision with root package name */
        private final x7.f<T, String> f18860b;

        /* renamed from: c, reason: collision with root package name */
        private final boolean f18861c;

        l(String str, x7.f<T, String> fVar, boolean z8) {
            this.f18859a = (String) w.b(str, "name == null");
            this.f18860b = fVar;
            this.f18861c = z8;
        }

        @Override // x7.n
        void a(x7.p pVar, T t8) throws IOException {
            String strA;
            if (t8 == null || (strA = this.f18860b.a(t8)) == null) {
                return;
            }
            pVar.g(this.f18859a, strA, this.f18861c);
        }
    }

    static final class m<T> extends n<Map<String, T>> {

        /* renamed from: a, reason: collision with root package name */
        private final Method f18862a;

        /* renamed from: b, reason: collision with root package name */
        private final int f18863b;

        /* renamed from: c, reason: collision with root package name */
        private final x7.f<T, String> f18864c;

        /* renamed from: d, reason: collision with root package name */
        private final boolean f18865d;

        m(Method method, int i8, x7.f<T, String> fVar, boolean z8) {
            this.f18862a = method;
            this.f18863b = i8;
            this.f18864c = fVar;
            this.f18865d = z8;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // x7.n
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void a(x7.p pVar, Map<String, T> map) throws IOException {
            if (map == null) {
                throw w.p(this.f18862a, this.f18863b, "Query map was null", new Object[0]);
            }
            for (Map.Entry<String, T> entry : map.entrySet()) {
                String key = entry.getKey();
                if (key == null) {
                    throw w.p(this.f18862a, this.f18863b, "Query map contained null key.", new Object[0]);
                }
                T value = entry.getValue();
                if (value == null) {
                    throw w.p(this.f18862a, this.f18863b, "Query map contained null value for key '" + key + "'.", new Object[0]);
                }
                String strA = this.f18864c.a(value);
                if (strA == null) {
                    throw w.p(this.f18862a, this.f18863b, "Query map value '" + value + "' converted to null by " + this.f18864c.getClass().getName() + " for key '" + key + "'.", new Object[0]);
                }
                pVar.g(key, strA, this.f18865d);
            }
        }
    }

    /* renamed from: x7.n$n, reason: collision with other inner class name */
    static final class C0233n<T> extends n<T> {

        /* renamed from: a, reason: collision with root package name */
        private final x7.f<T, String> f18866a;

        /* renamed from: b, reason: collision with root package name */
        private final boolean f18867b;

        C0233n(x7.f<T, String> fVar, boolean z8) {
            this.f18866a = fVar;
            this.f18867b = z8;
        }

        @Override // x7.n
        void a(x7.p pVar, T t8) throws IOException {
            if (t8 == null) {
                return;
            }
            pVar.g(this.f18866a.a(t8), null, this.f18867b);
        }
    }

    static final class o extends n<v.b> {

        /* renamed from: a, reason: collision with root package name */
        static final o f18868a = new o();

        private o() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // x7.n
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void a(x7.p pVar, v.b bVar) {
            if (bVar != null) {
                pVar.e(bVar);
            }
        }
    }

    static final class p extends n<Object> {

        /* renamed from: a, reason: collision with root package name */
        private final Method f18869a;

        /* renamed from: b, reason: collision with root package name */
        private final int f18870b;

        p(Method method, int i8) {
            this.f18869a = method;
            this.f18870b = i8;
        }

        @Override // x7.n
        void a(x7.p pVar, Object obj) {
            if (obj == null) {
                throw w.p(this.f18869a, this.f18870b, "@Url parameter is null.", new Object[0]);
            }
            pVar.m(obj);
        }
    }

    static final class q<T> extends n<T> {

        /* renamed from: a, reason: collision with root package name */
        final Class<T> f18871a;

        q(Class<T> cls) {
            this.f18871a = cls;
        }

        @Override // x7.n
        void a(x7.p pVar, T t8) {
            pVar.h(this.f18871a, t8);
        }
    }

    n() {
    }

    abstract void a(x7.p pVar, T t8) throws IOException;

    final n<Object> b() {
        return new b();
    }

    final n<Iterable<T>> c() {
        return new a();
    }
}

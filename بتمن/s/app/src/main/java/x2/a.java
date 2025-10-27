package x2;

import android.content.Context;
import android.util.Log;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@KeepForSdk
/* loaded from: classes.dex */
public final class a<T> {

    /* renamed from: a, reason: collision with root package name */
    private final Set<Class<? super T>> f18694a;

    /* renamed from: b, reason: collision with root package name */
    private final Set<e> f18695b;

    /* renamed from: c, reason: collision with root package name */
    private final int f18696c;

    /* renamed from: d, reason: collision with root package name */
    private final c<T> f18697d;

    /* renamed from: e, reason: collision with root package name */
    private final Set<Class<?>> f18698e;

    /* renamed from: x2.a$a, reason: collision with other inner class name */
    public static /* synthetic */ class C0224a<T> {

        /* renamed from: a, reason: collision with root package name */
        private final T f18699a;

        /* renamed from: b, reason: collision with root package name */
        private final l<T> f18700b;

        private C0224a(T t8, l<T> lVar) {
            this.f18699a = t8;
            this.f18700b = lVar;
        }

        static List<a<?>> b(List<a<?>> list) {
            n nVar;
            HashMap map = new HashMap(list.size());
            for (a<?> aVar : list) {
                n nVar2 = new n(aVar);
                for (Class<? super Object> cls : aVar.e()) {
                    if (map.put(cls, nVar2) != null) {
                        throw new IllegalArgumentException(String.format("Multiple components provide %s.", cls));
                    }
                }
            }
            for (n nVar3 : map.values()) {
                for (e eVar : nVar3.c().f()) {
                    if (eVar.d() && (nVar = (n) map.get(eVar.b())) != null) {
                        nVar3.b(nVar);
                        nVar.d(nVar3);
                    }
                }
            }
            HashSet<n> hashSet = new HashSet(map.values());
            Set<n> setC = c(hashSet);
            ArrayList arrayList = new ArrayList();
            while (!setC.isEmpty()) {
                n next = setC.iterator().next();
                setC.remove(next);
                arrayList.add(next.c());
                for (n nVar4 : next.a()) {
                    nVar4.e(next);
                    if (nVar4.f()) {
                        setC.add(nVar4);
                    }
                }
            }
            if (arrayList.size() == list.size()) {
                Collections.reverse(arrayList);
                return arrayList;
            }
            ArrayList arrayList2 = new ArrayList();
            for (n nVar5 : hashSet) {
                if (!nVar5.f() && !nVar5.g()) {
                    arrayList2.add(nVar5.c());
                }
            }
            throw new f(arrayList2);
        }

        private static Set<n> c(Set<n> set) {
            HashSet hashSet = new HashSet();
            for (n nVar : set) {
                if (nVar.f()) {
                    hashSet.add(nVar);
                }
            }
            return hashSet;
        }

        public static C0224a<Context> d(Context context) {
            return new C0224a<>(context, new k((byte) 0));
        }

        private static List<d> e(List<String> list) {
            String str;
            ArrayList arrayList = new ArrayList();
            for (String str2 : list) {
                try {
                    Class<?> cls = Class.forName(str2);
                    if (d.class.isAssignableFrom(cls)) {
                        arrayList.add((d) cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]));
                    } else {
                        Log.w("ComponentDiscovery", String.format("Class %s is not an instance of %s", str2, "com.google.firebase.components.ComponentRegistrar"));
                    }
                } catch (ClassNotFoundException e8) {
                    e = e8;
                    str = String.format("Class %s is not an found.", str2);
                    Log.w("ComponentDiscovery", str, e);
                } catch (IllegalAccessException e9) {
                    e = e9;
                    str = String.format("Could not instantiate %s.", str2);
                    Log.w("ComponentDiscovery", str, e);
                } catch (InstantiationException e10) {
                    e = e10;
                    str = String.format("Could not instantiate %s.", str2);
                    Log.w("ComponentDiscovery", str, e);
                } catch (NoSuchMethodException e11) {
                    e = e11;
                    str = String.format("Could not instantiate %s", str2);
                    Log.w("ComponentDiscovery", str, e);
                } catch (InvocationTargetException e12) {
                    e = e12;
                    str = String.format("Could not instantiate %s", str2);
                    Log.w("ComponentDiscovery", str, e);
                }
            }
            return arrayList;
        }

        public List<d> a() {
            return e(this.f18700b.a(this.f18699a));
        }
    }

    @KeepForSdk
    public static class b<T> {

        /* renamed from: a, reason: collision with root package name */
        private final Set<Class<? super T>> f18701a;

        /* renamed from: b, reason: collision with root package name */
        private final Set<e> f18702b;

        /* renamed from: c, reason: collision with root package name */
        private int f18703c;

        /* renamed from: d, reason: collision with root package name */
        private c<T> f18704d;

        /* renamed from: e, reason: collision with root package name */
        private Set<Class<?>> f18705e;

        private b(Class<T> cls, Class<? super T>... clsArr) {
            HashSet hashSet = new HashSet();
            this.f18701a = hashSet;
            this.f18702b = new HashSet();
            this.f18703c = 0;
            this.f18705e = new HashSet();
            Preconditions.l(cls, "Null interface");
            hashSet.add(cls);
            for (Class<? super T> cls2 : clsArr) {
                Preconditions.l(cls2, "Null interface");
            }
            Collections.addAll(this.f18701a, clsArr);
        }

        /* synthetic */ b(Class cls, Class[] clsArr, byte b8) {
            this(cls, clsArr);
        }

        private b<T> e(int i8) {
            Preconditions.n(this.f18703c == 0, "Instantiation type has already been set.");
            this.f18703c = i8;
            return this;
        }

        @KeepForSdk
        public b<T> a(e eVar) {
            Preconditions.l(eVar, "Null dependency");
            Preconditions.b(!this.f18701a.contains(eVar.b()), "Components are not allowed to depend on interfaces they themselves provide.");
            this.f18702b.add(eVar);
            return this;
        }

        @KeepForSdk
        public b<T> b() {
            return e(1);
        }

        @KeepForSdk
        public a<T> c() {
            Preconditions.n(this.f18704d != null, "Missing required property: factory.");
            return new a<>(new HashSet(this.f18701a), new HashSet(this.f18702b), this.f18703c, this.f18704d, this.f18705e, (byte) 0);
        }

        @KeepForSdk
        public b<T> d(c<T> cVar) {
            this.f18704d = (c) Preconditions.l(cVar, "Null factory");
            return this;
        }
    }

    private a(Set<Class<? super T>> set, Set<e> set2, int i8, c<T> cVar, Set<Class<?>> set3) {
        this.f18694a = Collections.unmodifiableSet(set);
        this.f18695b = Collections.unmodifiableSet(set2);
        this.f18696c = i8;
        this.f18697d = cVar;
        this.f18698e = Collections.unmodifiableSet(set3);
    }

    /* synthetic */ a(Set set, Set set2, int i8, c cVar, Set set3, byte b8) {
        this(set, set2, i8, cVar, set3);
    }

    @KeepForSdk
    public static <T> b<T> a(Class<T> cls) {
        return new b<>(cls, new Class[0], (byte) 0);
    }

    @KeepForSdk
    public static <T> b<T> b(Class<T> cls, Class<? super T>... clsArr) {
        return new b<>(cls, clsArr, (byte) 0);
    }

    @SafeVarargs
    @KeepForSdk
    public static <T> a<T> c(T t8, Class<T> cls, Class<? super T>... clsArr) {
        return b(cls, clsArr).d(j.b(t8)).c();
    }

    static /* synthetic */ Object d(Object obj) {
        return obj;
    }

    public final Set<Class<? super T>> e() {
        return this.f18694a;
    }

    public final Set<e> f() {
        return this.f18695b;
    }

    public final c<T> g() {
        return this.f18697d;
    }

    public final Set<Class<?>> h() {
        return this.f18698e;
    }

    public final boolean i() {
        return this.f18696c == 1;
    }

    public final boolean j() {
        return this.f18696c == 2;
    }

    public final String toString() {
        return "Component<" + Arrays.toString(this.f18694a.toArray()) + ">{" + this.f18696c + ", deps=" + Arrays.toString(this.f18695b.toArray()) + "}";
    }
}

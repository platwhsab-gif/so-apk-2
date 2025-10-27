package kotlin.jvm.internal;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import l6.y;
import l6.z;
import u6.o;
import u6.p;
import u6.q;
import u6.r;
import u6.s;
import u6.t;
import u6.u;
import u6.v;
import u6.w;

/* loaded from: classes.dex */
public final class c implements y6.c<Object>, b {

    /* renamed from: h, reason: collision with root package name */
    public static final a f14044h = new a(null);

    /* renamed from: i, reason: collision with root package name */
    private static final Map<Class<? extends k6.c<?>>, Integer> f14045i;

    /* renamed from: j, reason: collision with root package name */
    private static final HashMap<String, String> f14046j;

    /* renamed from: k, reason: collision with root package name */
    private static final HashMap<String, String> f14047k;

    /* renamed from: l, reason: collision with root package name */
    private static final HashMap<String, String> f14048l;

    /* renamed from: m, reason: collision with root package name */
    private static final Map<String, String> f14049m;

    /* renamed from: g, reason: collision with root package name */
    private final Class<?> f14050g;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(e eVar) {
            this();
        }

        public final String a(Class<?> jClass) {
            String str;
            i.e(jClass, "jClass");
            String str2 = null;
            if (!jClass.isAnonymousClass()) {
                if (jClass.isLocalClass()) {
                    String name = jClass.getSimpleName();
                    Method enclosingMethod = jClass.getEnclosingMethod();
                    if (enclosingMethod != null) {
                        i.d(name, "name");
                        String strT = a7.n.T(name, enclosingMethod.getName() + '$', null, 2, null);
                        if (strT != null) {
                            return strT;
                        }
                    }
                    Constructor<?> enclosingConstructor = jClass.getEnclosingConstructor();
                    i.d(name, "name");
                    if (enclosingConstructor == null) {
                        return a7.n.S(name, '$', null, 2, null);
                    }
                    return a7.n.T(name, enclosingConstructor.getName() + '$', null, 2, null);
                }
                if (!jClass.isArray()) {
                    String str3 = (String) c.f14049m.get(jClass.getName());
                    return str3 == null ? jClass.getSimpleName() : str3;
                }
                Class<?> componentType = jClass.getComponentType();
                if (componentType.isPrimitive() && (str = (String) c.f14049m.get(componentType.getName())) != null) {
                    str2 = str + "Array";
                }
                if (str2 == null) {
                    return "Array";
                }
            }
            return str2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        int i8 = 0;
        List listD = l6.i.d(u6.a.class, u6.l.class, p.class, q.class, r.class, s.class, t.class, u.class, v.class, w.class, u6.b.class, u6.c.class, u6.d.class, u6.e.class, u6.f.class, u6.g.class, u6.h.class, u6.i.class, u6.j.class, u6.k.class, u6.m.class, u6.n.class, o.class);
        ArrayList arrayList = new ArrayList(l6.j.g(listD, 10));
        for (Object obj : listD) {
            int i9 = i8 + 1;
            if (i8 < 0) {
                l6.i.f();
            }
            arrayList.add(k6.o.a((Class) obj, Integer.valueOf(i8)));
            i8 = i9;
        }
        f14045i = z.g(arrayList);
        HashMap<String, String> map = new HashMap<>();
        map.put("boolean", "kotlin.Boolean");
        map.put("char", "kotlin.Char");
        map.put("byte", "kotlin.Byte");
        map.put("short", "kotlin.Short");
        map.put("int", "kotlin.Int");
        map.put("float", "kotlin.Float");
        map.put("long", "kotlin.Long");
        map.put("double", "kotlin.Double");
        f14046j = map;
        HashMap<String, String> map2 = new HashMap<>();
        map2.put("java.lang.Boolean", "kotlin.Boolean");
        map2.put("java.lang.Character", "kotlin.Char");
        map2.put("java.lang.Byte", "kotlin.Byte");
        map2.put("java.lang.Short", "kotlin.Short");
        map2.put("java.lang.Integer", "kotlin.Int");
        map2.put("java.lang.Float", "kotlin.Float");
        map2.put("java.lang.Long", "kotlin.Long");
        map2.put("java.lang.Double", "kotlin.Double");
        f14047k = map2;
        HashMap<String, String> map3 = new HashMap<>();
        map3.put("java.lang.Object", "kotlin.Any");
        map3.put("java.lang.String", "kotlin.String");
        map3.put("java.lang.CharSequence", "kotlin.CharSequence");
        map3.put("java.lang.Throwable", "kotlin.Throwable");
        map3.put("java.lang.Cloneable", "kotlin.Cloneable");
        map3.put("java.lang.Number", "kotlin.Number");
        map3.put("java.lang.Comparable", "kotlin.Comparable");
        map3.put("java.lang.Enum", "kotlin.Enum");
        map3.put("java.lang.annotation.Annotation", "kotlin.Annotation");
        map3.put("java.lang.Iterable", "kotlin.collections.Iterable");
        map3.put("java.util.Iterator", "kotlin.collections.Iterator");
        map3.put("java.util.Collection", "kotlin.collections.Collection");
        map3.put("java.util.List", "kotlin.collections.List");
        map3.put("java.util.Set", "kotlin.collections.Set");
        map3.put("java.util.ListIterator", "kotlin.collections.ListIterator");
        map3.put("java.util.Map", "kotlin.collections.Map");
        map3.put("java.util.Map$Entry", "kotlin.collections.Map.Entry");
        map3.put("kotlin.jvm.internal.StringCompanionObject", "kotlin.String.Companion");
        map3.put("kotlin.jvm.internal.EnumCompanionObject", "kotlin.Enum.Companion");
        map3.putAll(map);
        map3.putAll(map2);
        Collection<String> collectionValues = map.values();
        i.d(collectionValues, "primitiveFqNames.values");
        for (String kotlinName : collectionValues) {
            StringBuilder sb = new StringBuilder();
            sb.append("kotlin.jvm.internal.");
            i.d(kotlinName, "kotlinName");
            sb.append(a7.n.V(kotlinName, '.', null, 2, null));
            sb.append("CompanionObject");
            k6.k kVarA = k6.o.a(sb.toString(), kotlinName + ".Companion");
            map3.put(kVarA.c(), kVarA.d());
        }
        for (Map.Entry<Class<? extends k6.c<?>>, Integer> entry : f14045i.entrySet()) {
            map3.put(entry.getKey().getName(), "kotlin.Function" + entry.getValue().intValue());
        }
        f14048l = map3;
        LinkedHashMap linkedHashMap = new LinkedHashMap(y.a(map3.size()));
        for (Map.Entry entry2 : map3.entrySet()) {
            linkedHashMap.put(entry2.getKey(), a7.n.V((String) entry2.getValue(), '.', null, 2, null));
        }
        f14049m = linkedHashMap;
    }

    public c(Class<?> jClass) {
        i.e(jClass, "jClass");
        this.f14050g = jClass;
    }

    @Override // y6.c
    public String a() {
        return f14044h.a(b());
    }

    @Override // kotlin.jvm.internal.b
    public Class<?> b() {
        return this.f14050g;
    }

    public boolean equals(Object obj) {
        return (obj instanceof c) && i.a(t6.a.a(this), t6.a.a((y6.c) obj));
    }

    public int hashCode() {
        return t6.a.a(this).hashCode();
    }

    public String toString() {
        return b().toString() + " (Kotlin reflection is not available)";
    }
}

package x7;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.net.URI;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import okhttp3.r;
import okhttp3.v;
import okhttp3.z;
import x7.n;
import z7.x;
import z7.y;

/* loaded from: classes.dex */
final class q {

    /* renamed from: a, reason: collision with root package name */
    private final Method f18889a;

    /* renamed from: b, reason: collision with root package name */
    private final okhttp3.s f18890b;

    /* renamed from: c, reason: collision with root package name */
    final String f18891c;

    /* renamed from: d, reason: collision with root package name */
    private final String f18892d;

    /* renamed from: e, reason: collision with root package name */
    private final okhttp3.r f18893e;

    /* renamed from: f, reason: collision with root package name */
    private final okhttp3.u f18894f;

    /* renamed from: g, reason: collision with root package name */
    private final boolean f18895g;

    /* renamed from: h, reason: collision with root package name */
    private final boolean f18896h;

    /* renamed from: i, reason: collision with root package name */
    private final boolean f18897i;

    /* renamed from: j, reason: collision with root package name */
    private final n<?>[] f18898j;

    /* renamed from: k, reason: collision with root package name */
    final boolean f18899k;

    static final class a {

        /* renamed from: x, reason: collision with root package name */
        private static final Pattern f18900x = Pattern.compile("\\{([a-zA-Z][a-zA-Z0-9_-]*)\\}");

        /* renamed from: y, reason: collision with root package name */
        private static final Pattern f18901y = Pattern.compile("[a-zA-Z][a-zA-Z0-9_-]*");

        /* renamed from: a, reason: collision with root package name */
        final s f18902a;

        /* renamed from: b, reason: collision with root package name */
        final Method f18903b;

        /* renamed from: c, reason: collision with root package name */
        final Annotation[] f18904c;

        /* renamed from: d, reason: collision with root package name */
        final Annotation[][] f18905d;

        /* renamed from: e, reason: collision with root package name */
        final Type[] f18906e;

        /* renamed from: f, reason: collision with root package name */
        boolean f18907f;

        /* renamed from: g, reason: collision with root package name */
        boolean f18908g;

        /* renamed from: h, reason: collision with root package name */
        boolean f18909h;

        /* renamed from: i, reason: collision with root package name */
        boolean f18910i;

        /* renamed from: j, reason: collision with root package name */
        boolean f18911j;

        /* renamed from: k, reason: collision with root package name */
        boolean f18912k;

        /* renamed from: l, reason: collision with root package name */
        boolean f18913l;

        /* renamed from: m, reason: collision with root package name */
        boolean f18914m;

        /* renamed from: n, reason: collision with root package name */
        String f18915n;

        /* renamed from: o, reason: collision with root package name */
        boolean f18916o;

        /* renamed from: p, reason: collision with root package name */
        boolean f18917p;

        /* renamed from: q, reason: collision with root package name */
        boolean f18918q;

        /* renamed from: r, reason: collision with root package name */
        String f18919r;

        /* renamed from: s, reason: collision with root package name */
        okhttp3.r f18920s;

        /* renamed from: t, reason: collision with root package name */
        okhttp3.u f18921t;

        /* renamed from: u, reason: collision with root package name */
        Set<String> f18922u;

        /* renamed from: v, reason: collision with root package name */
        n<?>[] f18923v;

        /* renamed from: w, reason: collision with root package name */
        boolean f18924w;

        a(s sVar, Method method) {
            this.f18902a = sVar;
            this.f18903b = method;
            this.f18904c = method.getAnnotations();
            this.f18906e = method.getGenericParameterTypes();
            this.f18905d = method.getParameterAnnotations();
        }

        private static Class<?> a(Class<?> cls) {
            return Boolean.TYPE == cls ? Boolean.class : Byte.TYPE == cls ? Byte.class : Character.TYPE == cls ? Character.class : Double.TYPE == cls ? Double.class : Float.TYPE == cls ? Float.class : Integer.TYPE == cls ? Integer.class : Long.TYPE == cls ? Long.class : Short.TYPE == cls ? Short.class : cls;
        }

        private okhttp3.r c(String[] strArr) {
            r.a aVar = new r.a();
            for (String str : strArr) {
                int iIndexOf = str.indexOf(58);
                if (iIndexOf == -1 || iIndexOf == 0 || iIndexOf == str.length() - 1) {
                    throw w.n(this.f18903b, "@Headers value must be in the form \"Name: Value\". Found: \"%s\"", str);
                }
                String strSubstring = str.substring(0, iIndexOf);
                String strTrim = str.substring(iIndexOf + 1).trim();
                if ("Content-Type".equalsIgnoreCase(strSubstring)) {
                    try {
                        this.f18921t = okhttp3.u.b(strTrim);
                    } catch (IllegalArgumentException e8) {
                        throw w.o(this.f18903b, e8, "Malformed content type: %s", strTrim);
                    }
                } else {
                    aVar.a(strSubstring, strTrim);
                }
            }
            return aVar.e();
        }

        private void d(String str, String str2, boolean z8) {
            String str3 = this.f18915n;
            if (str3 != null) {
                throw w.n(this.f18903b, "Only one HTTP method is allowed. Found: %s and %s.", str3, str);
            }
            this.f18915n = str;
            this.f18916o = z8;
            if (str2.isEmpty()) {
                return;
            }
            int iIndexOf = str2.indexOf(63);
            if (iIndexOf != -1 && iIndexOf < str2.length() - 1) {
                String strSubstring = str2.substring(iIndexOf + 1);
                if (f18900x.matcher(strSubstring).find()) {
                    throw w.n(this.f18903b, "URL query string \"%s\" must not have replace block. For dynamic query parameters use @Query.", strSubstring);
                }
            }
            this.f18919r = str2;
            this.f18922u = h(str2);
        }

        private void e(Annotation annotation) {
            String strValue;
            String str;
            String strValue2;
            String str2;
            if (annotation instanceof z7.b) {
                strValue = ((z7.b) annotation).value();
                str = "DELETE";
            } else if (annotation instanceof z7.f) {
                strValue = ((z7.f) annotation).value();
                str = "GET";
            } else {
                if (!(annotation instanceof z7.g)) {
                    if (annotation instanceof z7.n) {
                        strValue2 = ((z7.n) annotation).value();
                        str2 = "PATCH";
                    } else if (annotation instanceof z7.o) {
                        strValue2 = ((z7.o) annotation).value();
                        str2 = "POST";
                    } else if (annotation instanceof z7.p) {
                        strValue2 = ((z7.p) annotation).value();
                        str2 = "PUT";
                    } else {
                        if (!(annotation instanceof z7.m)) {
                            if (annotation instanceof z7.h) {
                                z7.h hVar = (z7.h) annotation;
                                d(hVar.method(), hVar.path(), hVar.hasBody());
                                return;
                            }
                            if (annotation instanceof z7.k) {
                                String[] strArrValue = ((z7.k) annotation).value();
                                if (strArrValue.length == 0) {
                                    throw w.n(this.f18903b, "@Headers annotation is empty.", new Object[0]);
                                }
                                this.f18920s = c(strArrValue);
                                return;
                            }
                            if (annotation instanceof z7.l) {
                                if (this.f18917p) {
                                    throw w.n(this.f18903b, "Only one encoding annotation is allowed.", new Object[0]);
                                }
                                this.f18918q = true;
                                return;
                            } else {
                                if (annotation instanceof z7.e) {
                                    if (this.f18918q) {
                                        throw w.n(this.f18903b, "Only one encoding annotation is allowed.", new Object[0]);
                                    }
                                    this.f18917p = true;
                                    return;
                                }
                                return;
                            }
                        }
                        strValue = ((z7.m) annotation).value();
                        str = "OPTIONS";
                    }
                    d(str2, strValue2, true);
                    return;
                }
                strValue = ((z7.g) annotation).value();
                str = "HEAD";
            }
            d(str, strValue, false);
        }

        private n<?> f(int i8, Type type, Annotation[] annotationArr, boolean z8) {
            n<?> nVar;
            if (annotationArr != null) {
                nVar = null;
                for (Annotation annotation : annotationArr) {
                    n<?> nVarG = g(i8, type, annotationArr, annotation);
                    if (nVarG != null) {
                        if (nVar != null) {
                            throw w.p(this.f18903b, i8, "Multiple Retrofit annotations found, only one allowed.", new Object[0]);
                        }
                        nVar = nVarG;
                    }
                }
            } else {
                nVar = null;
            }
            if (nVar != null) {
                return nVar;
            }
            if (z8) {
                try {
                    if (w.i(type) == n6.d.class) {
                        this.f18924w = true;
                        return null;
                    }
                } catch (NoClassDefFoundError unused) {
                }
            }
            throw w.p(this.f18903b, i8, "No Retrofit annotation found.", new Object[0]);
        }

        private n<?> g(int i8, Type type, Annotation[] annotationArr, Annotation annotation) {
            if (annotation instanceof y) {
                j(i8, type);
                if (this.f18914m) {
                    throw w.p(this.f18903b, i8, "Multiple @Url method annotations found.", new Object[0]);
                }
                if (this.f18910i) {
                    throw w.p(this.f18903b, i8, "@Path parameters may not be used with @Url.", new Object[0]);
                }
                if (this.f18911j) {
                    throw w.p(this.f18903b, i8, "A @Url parameter must not come after a @Query.", new Object[0]);
                }
                if (this.f18912k) {
                    throw w.p(this.f18903b, i8, "A @Url parameter must not come after a @QueryName.", new Object[0]);
                }
                if (this.f18913l) {
                    throw w.p(this.f18903b, i8, "A @Url parameter must not come after a @QueryMap.", new Object[0]);
                }
                if (this.f18919r != null) {
                    throw w.p(this.f18903b, i8, "@Url cannot be used with @%s URL", this.f18915n);
                }
                this.f18914m = true;
                if (type == okhttp3.s.class || type == String.class || type == URI.class || ((type instanceof Class) && "android.net.Uri".equals(((Class) type).getName()))) {
                    return new n.p(this.f18903b, i8);
                }
                throw w.p(this.f18903b, i8, "@Url must be okhttp3.HttpUrl, String, java.net.URI, or android.net.Uri type.", new Object[0]);
            }
            if (annotation instanceof z7.s) {
                j(i8, type);
                if (this.f18911j) {
                    throw w.p(this.f18903b, i8, "A @Path parameter must not come after a @Query.", new Object[0]);
                }
                if (this.f18912k) {
                    throw w.p(this.f18903b, i8, "A @Path parameter must not come after a @QueryName.", new Object[0]);
                }
                if (this.f18913l) {
                    throw w.p(this.f18903b, i8, "A @Path parameter must not come after a @QueryMap.", new Object[0]);
                }
                if (this.f18914m) {
                    throw w.p(this.f18903b, i8, "@Path parameters may not be used with @Url.", new Object[0]);
                }
                if (this.f18919r == null) {
                    throw w.p(this.f18903b, i8, "@Path can only be used with relative url on @%s", this.f18915n);
                }
                this.f18910i = true;
                z7.s sVar = (z7.s) annotation;
                String strValue = sVar.value();
                i(i8, strValue);
                return new n.k(this.f18903b, i8, strValue, this.f18902a.j(type, annotationArr), sVar.encoded());
            }
            if (annotation instanceof z7.t) {
                j(i8, type);
                z7.t tVar = (z7.t) annotation;
                String strValue2 = tVar.value();
                boolean zEncoded = tVar.encoded();
                Class<?> clsI = w.i(type);
                this.f18911j = true;
                if (!Iterable.class.isAssignableFrom(clsI)) {
                    return clsI.isArray() ? new n.l(strValue2, this.f18902a.j(a(clsI.getComponentType()), annotationArr), zEncoded).b() : new n.l(strValue2, this.f18902a.j(type, annotationArr), zEncoded);
                }
                if (type instanceof ParameterizedType) {
                    return new n.l(strValue2, this.f18902a.j(w.h(0, (ParameterizedType) type), annotationArr), zEncoded).c();
                }
                throw w.p(this.f18903b, i8, clsI.getSimpleName() + " must include generic type (e.g., " + clsI.getSimpleName() + "<String>)", new Object[0]);
            }
            if (annotation instanceof z7.v) {
                j(i8, type);
                boolean zEncoded2 = ((z7.v) annotation).encoded();
                Class<?> clsI2 = w.i(type);
                this.f18912k = true;
                if (!Iterable.class.isAssignableFrom(clsI2)) {
                    return clsI2.isArray() ? new n.C0233n(this.f18902a.j(a(clsI2.getComponentType()), annotationArr), zEncoded2).b() : new n.C0233n(this.f18902a.j(type, annotationArr), zEncoded2);
                }
                if (type instanceof ParameterizedType) {
                    return new n.C0233n(this.f18902a.j(w.h(0, (ParameterizedType) type), annotationArr), zEncoded2).c();
                }
                throw w.p(this.f18903b, i8, clsI2.getSimpleName() + " must include generic type (e.g., " + clsI2.getSimpleName() + "<String>)", new Object[0]);
            }
            if (annotation instanceof z7.u) {
                j(i8, type);
                Class<?> clsI3 = w.i(type);
                this.f18913l = true;
                if (!Map.class.isAssignableFrom(clsI3)) {
                    throw w.p(this.f18903b, i8, "@QueryMap parameter type must be Map.", new Object[0]);
                }
                Type typeJ = w.j(type, clsI3, Map.class);
                if (!(typeJ instanceof ParameterizedType)) {
                    throw w.p(this.f18903b, i8, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                }
                ParameterizedType parameterizedType = (ParameterizedType) typeJ;
                Type typeH = w.h(0, parameterizedType);
                if (String.class == typeH) {
                    return new n.m(this.f18903b, i8, this.f18902a.j(w.h(1, parameterizedType), annotationArr), ((z7.u) annotation).encoded());
                }
                throw w.p(this.f18903b, i8, "@QueryMap keys must be of type String: " + typeH, new Object[0]);
            }
            if (annotation instanceof z7.i) {
                j(i8, type);
                String strValue3 = ((z7.i) annotation).value();
                Class<?> clsI4 = w.i(type);
                if (!Iterable.class.isAssignableFrom(clsI4)) {
                    return clsI4.isArray() ? new n.f(strValue3, this.f18902a.j(a(clsI4.getComponentType()), annotationArr)).b() : new n.f(strValue3, this.f18902a.j(type, annotationArr));
                }
                if (type instanceof ParameterizedType) {
                    return new n.f(strValue3, this.f18902a.j(w.h(0, (ParameterizedType) type), annotationArr)).c();
                }
                throw w.p(this.f18903b, i8, clsI4.getSimpleName() + " must include generic type (e.g., " + clsI4.getSimpleName() + "<String>)", new Object[0]);
            }
            if (annotation instanceof z7.j) {
                if (type == okhttp3.r.class) {
                    return new n.h(this.f18903b, i8);
                }
                j(i8, type);
                Class<?> clsI5 = w.i(type);
                if (!Map.class.isAssignableFrom(clsI5)) {
                    throw w.p(this.f18903b, i8, "@HeaderMap parameter type must be Map.", new Object[0]);
                }
                Type typeJ2 = w.j(type, clsI5, Map.class);
                if (!(typeJ2 instanceof ParameterizedType)) {
                    throw w.p(this.f18903b, i8, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                }
                ParameterizedType parameterizedType2 = (ParameterizedType) typeJ2;
                Type typeH2 = w.h(0, parameterizedType2);
                if (String.class == typeH2) {
                    return new n.g(this.f18903b, i8, this.f18902a.j(w.h(1, parameterizedType2), annotationArr));
                }
                throw w.p(this.f18903b, i8, "@HeaderMap keys must be of type String: " + typeH2, new Object[0]);
            }
            if (annotation instanceof z7.c) {
                j(i8, type);
                if (!this.f18917p) {
                    throw w.p(this.f18903b, i8, "@Field parameters can only be used with form encoding.", new Object[0]);
                }
                z7.c cVar = (z7.c) annotation;
                String strValue4 = cVar.value();
                boolean zEncoded3 = cVar.encoded();
                this.f18907f = true;
                Class<?> clsI6 = w.i(type);
                if (!Iterable.class.isAssignableFrom(clsI6)) {
                    return clsI6.isArray() ? new n.d(strValue4, this.f18902a.j(a(clsI6.getComponentType()), annotationArr), zEncoded3).b() : new n.d(strValue4, this.f18902a.j(type, annotationArr), zEncoded3);
                }
                if (type instanceof ParameterizedType) {
                    return new n.d(strValue4, this.f18902a.j(w.h(0, (ParameterizedType) type), annotationArr), zEncoded3).c();
                }
                throw w.p(this.f18903b, i8, clsI6.getSimpleName() + " must include generic type (e.g., " + clsI6.getSimpleName() + "<String>)", new Object[0]);
            }
            if (annotation instanceof z7.d) {
                j(i8, type);
                if (!this.f18917p) {
                    throw w.p(this.f18903b, i8, "@FieldMap parameters can only be used with form encoding.", new Object[0]);
                }
                Class<?> clsI7 = w.i(type);
                if (!Map.class.isAssignableFrom(clsI7)) {
                    throw w.p(this.f18903b, i8, "@FieldMap parameter type must be Map.", new Object[0]);
                }
                Type typeJ3 = w.j(type, clsI7, Map.class);
                if (!(typeJ3 instanceof ParameterizedType)) {
                    throw w.p(this.f18903b, i8, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                }
                ParameterizedType parameterizedType3 = (ParameterizedType) typeJ3;
                Type typeH3 = w.h(0, parameterizedType3);
                if (String.class == typeH3) {
                    f fVarJ = this.f18902a.j(w.h(1, parameterizedType3), annotationArr);
                    this.f18907f = true;
                    return new n.e(this.f18903b, i8, fVarJ, ((z7.d) annotation).encoded());
                }
                throw w.p(this.f18903b, i8, "@FieldMap keys must be of type String: " + typeH3, new Object[0]);
            }
            if (annotation instanceof z7.q) {
                j(i8, type);
                if (!this.f18918q) {
                    throw w.p(this.f18903b, i8, "@Part parameters can only be used with multipart encoding.", new Object[0]);
                }
                z7.q qVar = (z7.q) annotation;
                this.f18908g = true;
                String strValue5 = qVar.value();
                Class<?> clsI8 = w.i(type);
                if (strValue5.isEmpty()) {
                    if (!Iterable.class.isAssignableFrom(clsI8)) {
                        if (clsI8.isArray()) {
                            if (v.b.class.isAssignableFrom(clsI8.getComponentType())) {
                                return n.o.f18868a.b();
                            }
                            throw w.p(this.f18903b, i8, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                        }
                        if (v.b.class.isAssignableFrom(clsI8)) {
                            return n.o.f18868a;
                        }
                        throw w.p(this.f18903b, i8, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                    }
                    if (type instanceof ParameterizedType) {
                        if (v.b.class.isAssignableFrom(w.i(w.h(0, (ParameterizedType) type)))) {
                            return n.o.f18868a.c();
                        }
                        throw w.p(this.f18903b, i8, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                    }
                    throw w.p(this.f18903b, i8, clsI8.getSimpleName() + " must include generic type (e.g., " + clsI8.getSimpleName() + "<String>)", new Object[0]);
                }
                okhttp3.r rVarG = okhttp3.r.g("Content-Disposition", "form-data; name=\"" + strValue5 + "\"", "Content-Transfer-Encoding", qVar.encoding());
                if (!Iterable.class.isAssignableFrom(clsI8)) {
                    if (!clsI8.isArray()) {
                        if (v.b.class.isAssignableFrom(clsI8)) {
                            throw w.p(this.f18903b, i8, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                        }
                        return new n.i(this.f18903b, i8, rVarG, this.f18902a.h(type, annotationArr, this.f18904c));
                    }
                    Class<?> clsA = a(clsI8.getComponentType());
                    if (v.b.class.isAssignableFrom(clsA)) {
                        throw w.p(this.f18903b, i8, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                    }
                    return new n.i(this.f18903b, i8, rVarG, this.f18902a.h(clsA, annotationArr, this.f18904c)).b();
                }
                if (type instanceof ParameterizedType) {
                    Type typeH4 = w.h(0, (ParameterizedType) type);
                    if (v.b.class.isAssignableFrom(w.i(typeH4))) {
                        throw w.p(this.f18903b, i8, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                    }
                    return new n.i(this.f18903b, i8, rVarG, this.f18902a.h(typeH4, annotationArr, this.f18904c)).c();
                }
                throw w.p(this.f18903b, i8, clsI8.getSimpleName() + " must include generic type (e.g., " + clsI8.getSimpleName() + "<String>)", new Object[0]);
            }
            if (annotation instanceof z7.r) {
                j(i8, type);
                if (!this.f18918q) {
                    throw w.p(this.f18903b, i8, "@PartMap parameters can only be used with multipart encoding.", new Object[0]);
                }
                this.f18908g = true;
                Class<?> clsI9 = w.i(type);
                if (!Map.class.isAssignableFrom(clsI9)) {
                    throw w.p(this.f18903b, i8, "@PartMap parameter type must be Map.", new Object[0]);
                }
                Type typeJ4 = w.j(type, clsI9, Map.class);
                if (!(typeJ4 instanceof ParameterizedType)) {
                    throw w.p(this.f18903b, i8, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                }
                ParameterizedType parameterizedType4 = (ParameterizedType) typeJ4;
                Type typeH5 = w.h(0, parameterizedType4);
                if (String.class == typeH5) {
                    Type typeH6 = w.h(1, parameterizedType4);
                    if (v.b.class.isAssignableFrom(w.i(typeH6))) {
                        throw w.p(this.f18903b, i8, "@PartMap values cannot be MultipartBody.Part. Use @Part List<Part> or a different value type instead.", new Object[0]);
                    }
                    return new n.j(this.f18903b, i8, this.f18902a.h(typeH6, annotationArr, this.f18904c), ((z7.r) annotation).encoding());
                }
                throw w.p(this.f18903b, i8, "@PartMap keys must be of type String: " + typeH5, new Object[0]);
            }
            if (annotation instanceof z7.a) {
                j(i8, type);
                if (this.f18917p || this.f18918q) {
                    throw w.p(this.f18903b, i8, "@Body parameters cannot be used with form or multi-part encoding.", new Object[0]);
                }
                if (this.f18909h) {
                    throw w.p(this.f18903b, i8, "Multiple @Body method annotations found.", new Object[0]);
                }
                try {
                    f fVarH = this.f18902a.h(type, annotationArr, this.f18904c);
                    this.f18909h = true;
                    return new n.c(this.f18903b, i8, fVarH);
                } catch (RuntimeException e8) {
                    throw w.q(this.f18903b, e8, i8, "Unable to create @Body converter for %s", type);
                }
            }
            if (!(annotation instanceof x)) {
                return null;
            }
            j(i8, type);
            Class<?> clsI10 = w.i(type);
            for (int i9 = i8 - 1; i9 >= 0; i9--) {
                n<?> nVar = this.f18923v[i9];
                if ((nVar instanceof n.q) && ((n.q) nVar).f18871a.equals(clsI10)) {
                    throw w.p(this.f18903b, i8, "@Tag type " + clsI10.getName() + " is duplicate of parameter #" + (i9 + 1) + " and would always overwrite its value.", new Object[0]);
                }
            }
            return new n.q(clsI10);
        }

        static Set<String> h(String str) {
            Matcher matcher = f18900x.matcher(str);
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            while (matcher.find()) {
                linkedHashSet.add(matcher.group(1));
            }
            return linkedHashSet;
        }

        private void i(int i8, String str) {
            if (!f18901y.matcher(str).matches()) {
                throw w.p(this.f18903b, i8, "@Path parameter name must match %s. Found: %s", f18900x.pattern(), str);
            }
            if (!this.f18922u.contains(str)) {
                throw w.p(this.f18903b, i8, "URL \"%s\" does not contain \"{%s}\".", this.f18919r, str);
            }
        }

        private void j(int i8, Type type) {
            if (w.k(type)) {
                throw w.p(this.f18903b, i8, "Parameter type must not include a type variable or wildcard: %s", type);
            }
        }

        q b() {
            for (Annotation annotation : this.f18904c) {
                e(annotation);
            }
            if (this.f18915n == null) {
                throw w.n(this.f18903b, "HTTP method annotation is required (e.g., @GET, @POST, etc.).", new Object[0]);
            }
            if (!this.f18916o) {
                if (this.f18918q) {
                    throw w.n(this.f18903b, "Multipart can only be specified on HTTP methods with request body (e.g., @POST).", new Object[0]);
                }
                if (this.f18917p) {
                    throw w.n(this.f18903b, "FormUrlEncoded can only be specified on HTTP methods with request body (e.g., @POST).", new Object[0]);
                }
            }
            int length = this.f18905d.length;
            this.f18923v = new n[length];
            int i8 = length - 1;
            int i9 = 0;
            while (true) {
                boolean z8 = true;
                if (i9 >= length) {
                    break;
                }
                n<?>[] nVarArr = this.f18923v;
                Type type = this.f18906e[i9];
                Annotation[] annotationArr = this.f18905d[i9];
                if (i9 != i8) {
                    z8 = false;
                }
                nVarArr[i9] = f(i9, type, annotationArr, z8);
                i9++;
            }
            if (this.f18919r == null && !this.f18914m) {
                throw w.n(this.f18903b, "Missing either @%s URL or @Url parameter.", this.f18915n);
            }
            boolean z9 = this.f18917p;
            if (!z9 && !this.f18918q && !this.f18916o && this.f18909h) {
                throw w.n(this.f18903b, "Non-body HTTP method cannot contain @Body.", new Object[0]);
            }
            if (z9 && !this.f18907f) {
                throw w.n(this.f18903b, "Form-encoded method must contain at least one @Field.", new Object[0]);
            }
            if (!this.f18918q || this.f18908g) {
                return new q(this);
            }
            throw w.n(this.f18903b, "Multipart method must contain at least one @Part.", new Object[0]);
        }
    }

    q(a aVar) {
        this.f18889a = aVar.f18903b;
        this.f18890b = aVar.f18902a.f18930c;
        this.f18891c = aVar.f18915n;
        this.f18892d = aVar.f18919r;
        this.f18893e = aVar.f18920s;
        this.f18894f = aVar.f18921t;
        this.f18895g = aVar.f18916o;
        this.f18896h = aVar.f18917p;
        this.f18897i = aVar.f18918q;
        this.f18898j = aVar.f18923v;
        this.f18899k = aVar.f18924w;
    }

    static q b(s sVar, Method method) {
        return new a(sVar, method).b();
    }

    z a(Object[] objArr) throws IOException {
        n<?>[] nVarArr = this.f18898j;
        int length = objArr.length;
        if (length != nVarArr.length) {
            throw new IllegalArgumentException("Argument count (" + length + ") doesn't match expected count (" + nVarArr.length + ")");
        }
        p pVar = new p(this.f18891c, this.f18890b, this.f18892d, this.f18893e, this.f18894f, this.f18895g, this.f18896h, this.f18897i);
        if (this.f18899k) {
            length--;
        }
        ArrayList arrayList = new ArrayList(length);
        for (int i8 = 0; i8 < length; i8++) {
            arrayList.add(objArr[i8]);
            nVarArr[i8].a(pVar, objArr[i8]);
        }
        return pVar.k().g(j.class, new j(this.f18889a, arrayList)).b();
    }
}

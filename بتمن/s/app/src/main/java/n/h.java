package n;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import java.lang.reflect.Method;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    private static final ThreadLocal<TypedValue> f14806a = new ThreadLocal<>();

    /* renamed from: b, reason: collision with root package name */
    private static final WeakHashMap<c, SparseArray<b>> f14807b = new WeakHashMap<>(0);

    /* renamed from: c, reason: collision with root package name */
    private static final Object f14808c = new Object();

    static class a {
        static ColorStateList a(Resources resources, int i8, Resources.Theme theme) {
            return resources.getColorStateList(i8, theme);
        }
    }

    private static class b {

        /* renamed from: a, reason: collision with root package name */
        final ColorStateList f14809a;

        /* renamed from: b, reason: collision with root package name */
        final Configuration f14810b;

        b(ColorStateList colorStateList, Configuration configuration) {
            this.f14809a = colorStateList;
            this.f14810b = configuration;
        }
    }

    private static final class c {

        /* renamed from: a, reason: collision with root package name */
        final Resources f14811a;

        /* renamed from: b, reason: collision with root package name */
        final Resources.Theme f14812b;

        c(Resources resources, Resources.Theme theme) {
            this.f14811a = resources;
            this.f14812b = theme;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || c.class != obj.getClass()) {
                return false;
            }
            c cVar = (c) obj;
            return this.f14811a.equals(cVar.f14811a) && w.c.a(this.f14812b, cVar.f14812b);
        }

        public int hashCode() {
            return w.c.b(this.f14811a, this.f14812b);
        }
    }

    public static abstract class d {

        class a implements Runnable {

            /* renamed from: g, reason: collision with root package name */
            final /* synthetic */ Typeface f14813g;

            a(Typeface typeface) {
                this.f14813g = typeface;
            }

            @Override // java.lang.Runnable
            public void run() {
                d.this.e(this.f14813g);
            }
        }

        class b implements Runnable {

            /* renamed from: g, reason: collision with root package name */
            final /* synthetic */ int f14815g;

            b(int i8) {
                this.f14815g = i8;
            }

            @Override // java.lang.Runnable
            public void run() {
                d.this.d(this.f14815g);
            }
        }

        public static Handler c(Handler handler) {
            return handler == null ? new Handler(Looper.getMainLooper()) : handler;
        }

        public final void a(int i8, Handler handler) {
            c(handler).post(new b(i8));
        }

        public final void b(Typeface typeface, Handler handler) {
            c(handler).post(new a(typeface));
        }

        public abstract void d(int i8);

        public abstract void e(Typeface typeface);
    }

    public static final class e {

        static class a {

            /* renamed from: a, reason: collision with root package name */
            private static final Object f14817a = new Object();

            /* renamed from: b, reason: collision with root package name */
            private static Method f14818b;

            /* renamed from: c, reason: collision with root package name */
            private static boolean f14819c;

            /* JADX WARN: Removed duplicated region for block: B:30:0x0027 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            static void a(android.content.res.Resources.Theme r6) {
                /*
                    java.lang.Object r0 = n.h.e.a.f14817a
                    monitor-enter(r0)
                    boolean r1 = n.h.e.a.f14819c     // Catch: java.lang.Throwable -> L3c
                    r2 = 0
                    if (r1 != 0) goto L23
                    r1 = 1
                    java.lang.Class<android.content.res.Resources$Theme> r3 = android.content.res.Resources.Theme.class
                    java.lang.String r4 = "rebase"
                    java.lang.Class[] r5 = new java.lang.Class[r2]     // Catch: java.lang.NoSuchMethodException -> L19 java.lang.Throwable -> L3c
                    java.lang.reflect.Method r3 = r3.getDeclaredMethod(r4, r5)     // Catch: java.lang.NoSuchMethodException -> L19 java.lang.Throwable -> L3c
                    n.h.e.a.f14818b = r3     // Catch: java.lang.NoSuchMethodException -> L19 java.lang.Throwable -> L3c
                    r3.setAccessible(r1)     // Catch: java.lang.NoSuchMethodException -> L19 java.lang.Throwable -> L3c
                    goto L21
                L19:
                    r3 = move-exception
                    java.lang.String r4 = "ResourcesCompat"
                    java.lang.String r5 = "Failed to retrieve rebase() method"
                    android.util.Log.i(r4, r5, r3)     // Catch: java.lang.Throwable -> L3c
                L21:
                    n.h.e.a.f14819c = r1     // Catch: java.lang.Throwable -> L3c
                L23:
                    java.lang.reflect.Method r1 = n.h.e.a.f14818b     // Catch: java.lang.Throwable -> L3c
                    if (r1 == 0) goto L3a
                    java.lang.Object[] r2 = new java.lang.Object[r2]     // Catch: java.lang.reflect.InvocationTargetException -> L2d java.lang.IllegalAccessException -> L2f java.lang.Throwable -> L3c
                    r1.invoke(r6, r2)     // Catch: java.lang.reflect.InvocationTargetException -> L2d java.lang.IllegalAccessException -> L2f java.lang.Throwable -> L3c
                    goto L3a
                L2d:
                    r6 = move-exception
                    goto L30
                L2f:
                    r6 = move-exception
                L30:
                    java.lang.String r1 = "ResourcesCompat"
                    java.lang.String r2 = "Failed to invoke rebase() method via reflection"
                    android.util.Log.i(r1, r2, r6)     // Catch: java.lang.Throwable -> L3c
                    r6 = 0
                    n.h.e.a.f14818b = r6     // Catch: java.lang.Throwable -> L3c
                L3a:
                    monitor-exit(r0)     // Catch: java.lang.Throwable -> L3c
                    return
                L3c:
                    r6 = move-exception
                    monitor-exit(r0)     // Catch: java.lang.Throwable -> L3c
                    throw r6
                */
                throw new UnsupportedOperationException("Method not decompiled: n.h.e.a.a(android.content.res.Resources$Theme):void");
            }
        }

        static class b {
            static void a(Resources.Theme theme) {
                theme.rebase();
            }
        }

        public static void a(Resources.Theme theme) {
            int i8 = Build.VERSION.SDK_INT;
            if (i8 >= 29) {
                b.a(theme);
            } else if (i8 >= 23) {
                a.a(theme);
            }
        }
    }

    private static void a(c cVar, int i8, ColorStateList colorStateList) {
        synchronized (f14808c) {
            WeakHashMap<c, SparseArray<b>> weakHashMap = f14807b;
            SparseArray<b> sparseArray = weakHashMap.get(cVar);
            if (sparseArray == null) {
                sparseArray = new SparseArray<>();
                weakHashMap.put(cVar, sparseArray);
            }
            sparseArray.append(i8, new b(colorStateList, cVar.f14811a.getConfiguration()));
        }
    }

    private static ColorStateList b(c cVar, int i8) {
        b bVar;
        synchronized (f14808c) {
            SparseArray<b> sparseArray = f14807b.get(cVar);
            if (sparseArray != null && sparseArray.size() > 0 && (bVar = sparseArray.get(i8)) != null) {
                if (bVar.f14810b.equals(cVar.f14811a.getConfiguration())) {
                    return bVar.f14809a;
                }
                sparseArray.remove(i8);
            }
            return null;
        }
    }

    public static ColorStateList c(Resources resources, int i8, Resources.Theme theme) throws Resources.NotFoundException {
        c cVar = new c(resources, theme);
        ColorStateList colorStateListB = b(cVar, i8);
        if (colorStateListB != null) {
            return colorStateListB;
        }
        ColorStateList colorStateListG = g(resources, i8, theme);
        if (colorStateListG == null) {
            return Build.VERSION.SDK_INT >= 23 ? a.a(resources, i8, theme) : resources.getColorStateList(i8);
        }
        a(cVar, i8, colorStateListG);
        return colorStateListG;
    }

    public static Drawable d(Resources resources, int i8, Resources.Theme theme) throws Resources.NotFoundException {
        return Build.VERSION.SDK_INT >= 21 ? resources.getDrawable(i8, theme) : resources.getDrawable(i8);
    }

    public static Typeface e(Context context, int i8, TypedValue typedValue, int i9, d dVar) throws Resources.NotFoundException {
        if (context.isRestricted()) {
            return null;
        }
        return i(context, i8, typedValue, i9, dVar, null, true, false);
    }

    private static TypedValue f() {
        ThreadLocal<TypedValue> threadLocal = f14806a;
        TypedValue typedValue = threadLocal.get();
        if (typedValue != null) {
            return typedValue;
        }
        TypedValue typedValue2 = new TypedValue();
        threadLocal.set(typedValue2);
        return typedValue2;
    }

    private static ColorStateList g(Resources resources, int i8, Resources.Theme theme) {
        if (h(resources, i8)) {
            return null;
        }
        try {
            return n.c.a(resources, resources.getXml(i8), theme);
        } catch (Exception e8) {
            Log.w("ResourcesCompat", "Failed to inflate ColorStateList, leaving it to the framework", e8);
            return null;
        }
    }

    private static boolean h(Resources resources, int i8) throws Resources.NotFoundException {
        TypedValue typedValueF = f();
        resources.getValue(i8, typedValueF, true);
        int i9 = typedValueF.type;
        return i9 >= 28 && i9 <= 31;
    }

    private static Typeface i(Context context, int i8, TypedValue typedValue, int i9, d dVar, Handler handler, boolean z8, boolean z9) throws Resources.NotFoundException {
        Resources resources = context.getResources();
        resources.getValue(i8, typedValue, true);
        Typeface typefaceJ = j(context, resources, typedValue, i8, i9, dVar, handler, z8, z9);
        if (typefaceJ != null || dVar != null || z9) {
            return typefaceJ;
        }
        throw new Resources.NotFoundException("Font resource ID #0x" + Integer.toHexString(i8) + " could not be retrieved.");
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0099  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static android.graphics.Typeface j(android.content.Context r15, android.content.res.Resources r16, android.util.TypedValue r17, int r18, int r19, n.h.d r20, android.os.Handler r21, boolean r22, boolean r23) {
        /*
            r0 = r16
            r1 = r17
            r4 = r18
            r5 = r19
            r9 = r20
            r10 = r21
            java.lang.String r11 = "ResourcesCompat"
            java.lang.CharSequence r2 = r1.string
            if (r2 == 0) goto L9d
            java.lang.String r12 = r2.toString()
            java.lang.String r1 = "res/"
            boolean r1 = r12.startsWith(r1)
            r13 = -3
            r14 = 0
            if (r1 != 0) goto L26
            if (r9 == 0) goto L25
            r9.a(r13, r10)
        L25:
            return r14
        L26:
            android.graphics.Typeface r1 = o.d.f(r0, r4, r5)
            if (r1 == 0) goto L32
            if (r9 == 0) goto L31
            r9.b(r1, r10)
        L31:
            return r1
        L32:
            if (r23 == 0) goto L35
            return r14
        L35:
            java.lang.String r1 = r12.toLowerCase()     // Catch: java.io.IOException -> L79 org.xmlpull.v1.XmlPullParserException -> L82
            java.lang.String r2 = ".xml"
            boolean r1 = r1.endsWith(r2)     // Catch: java.io.IOException -> L79 org.xmlpull.v1.XmlPullParserException -> L82
            if (r1 == 0) goto L68
            android.content.res.XmlResourceParser r1 = r0.getXml(r4)     // Catch: java.io.IOException -> L79 org.xmlpull.v1.XmlPullParserException -> L82
            n.e$a r2 = n.e.b(r1, r0)     // Catch: java.io.IOException -> L79 org.xmlpull.v1.XmlPullParserException -> L82
            if (r2 != 0) goto L56
            java.lang.String r0 = "Failed to find font-family tag"
            android.util.Log.e(r11, r0)     // Catch: java.io.IOException -> L79 org.xmlpull.v1.XmlPullParserException -> L82
            if (r9 == 0) goto L55
            r9.a(r13, r10)     // Catch: java.io.IOException -> L79 org.xmlpull.v1.XmlPullParserException -> L82
        L55:
            return r14
        L56:
            r1 = r15
            r3 = r16
            r4 = r18
            r5 = r19
            r6 = r20
            r7 = r21
            r8 = r22
            android.graphics.Typeface r0 = o.d.c(r1, r2, r3, r4, r5, r6, r7, r8)     // Catch: java.io.IOException -> L79 org.xmlpull.v1.XmlPullParserException -> L82
            return r0
        L68:
            r1 = r15
            android.graphics.Typeface r0 = o.d.d(r15, r0, r4, r12, r5)     // Catch: java.io.IOException -> L79 org.xmlpull.v1.XmlPullParserException -> L82
            if (r9 == 0) goto L78
            if (r0 == 0) goto L75
            r9.b(r0, r10)     // Catch: java.io.IOException -> L79 org.xmlpull.v1.XmlPullParserException -> L82
            goto L78
        L75:
            r9.a(r13, r10)     // Catch: java.io.IOException -> L79 org.xmlpull.v1.XmlPullParserException -> L82
        L78:
            return r0
        L79:
            r0 = move-exception
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Failed to read xml resource "
            goto L8a
        L82:
            r0 = move-exception
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Failed to parse xml resource "
        L8a:
            r1.append(r2)
            r1.append(r12)
            java.lang.String r1 = r1.toString()
            android.util.Log.e(r11, r1, r0)
            if (r9 == 0) goto L9c
            r9.a(r13, r10)
        L9c:
            return r14
        L9d:
            android.content.res.Resources$NotFoundException r2 = new android.content.res.Resources$NotFoundException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r5 = "Resource \""
            r3.append(r5)
            java.lang.String r0 = r0.getResourceName(r4)
            r3.append(r0)
            java.lang.String r0 = "\" ("
            r3.append(r0)
            java.lang.String r0 = java.lang.Integer.toHexString(r18)
            r3.append(r0)
            java.lang.String r0 = ") is not a Font: "
            r3.append(r0)
            r3.append(r1)
            java.lang.String r0 = r3.toString()
            r2.<init>(r0)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: n.h.j(android.content.Context, android.content.res.Resources, android.util.TypedValue, int, int, n.h$d, android.os.Handler, boolean, boolean):android.graphics.Typeface");
    }
}

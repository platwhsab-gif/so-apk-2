package u;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import u.f;

/* loaded from: classes.dex */
class e {

    /* renamed from: a, reason: collision with root package name */
    static final m.e<String, Typeface> f16679a = new m.e<>(16);

    /* renamed from: b, reason: collision with root package name */
    private static final ExecutorService f16680b = g.a("fonts-androidx", 10, 10000);

    /* renamed from: c, reason: collision with root package name */
    static final Object f16681c = new Object();

    /* renamed from: d, reason: collision with root package name */
    static final m.g<String, ArrayList<w.a<C0204e>>> f16682d = new m.g<>();

    class a implements Callable<C0204e> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f16683a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f16684b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ u.d f16685c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f16686d;

        a(String str, Context context, u.d dVar, int i8) {
            this.f16683a = str;
            this.f16684b = context;
            this.f16685c = dVar;
            this.f16686d = i8;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public C0204e call() {
            return e.c(this.f16683a, this.f16684b, this.f16685c, this.f16686d);
        }
    }

    class b implements w.a<C0204e> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ u.a f16687a;

        b(u.a aVar) {
            this.f16687a = aVar;
        }

        @Override // w.a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(C0204e c0204e) {
            if (c0204e == null) {
                c0204e = new C0204e(-3);
            }
            this.f16687a.b(c0204e);
        }
    }

    class c implements Callable<C0204e> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f16688a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f16689b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ u.d f16690c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f16691d;

        c(String str, Context context, u.d dVar, int i8) {
            this.f16688a = str;
            this.f16689b = context;
            this.f16690c = dVar;
            this.f16691d = i8;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public C0204e call() {
            try {
                return e.c(this.f16688a, this.f16689b, this.f16690c, this.f16691d);
            } catch (Throwable unused) {
                return new C0204e(-3);
            }
        }
    }

    class d implements w.a<C0204e> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f16692a;

        d(String str) {
            this.f16692a = str;
        }

        @Override // w.a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(C0204e c0204e) {
            synchronized (e.f16681c) {
                m.g<String, ArrayList<w.a<C0204e>>> gVar = e.f16682d;
                ArrayList<w.a<C0204e>> arrayList = gVar.get(this.f16692a);
                if (arrayList == null) {
                    return;
                }
                gVar.remove(this.f16692a);
                for (int i8 = 0; i8 < arrayList.size(); i8++) {
                    arrayList.get(i8).accept(c0204e);
                }
            }
        }
    }

    /* renamed from: u.e$e, reason: collision with other inner class name */
    static final class C0204e {

        /* renamed from: a, reason: collision with root package name */
        final Typeface f16693a;

        /* renamed from: b, reason: collision with root package name */
        final int f16694b;

        C0204e(int i8) {
            this.f16693a = null;
            this.f16694b = i8;
        }

        @SuppressLint({"WrongConstant"})
        C0204e(Typeface typeface) {
            this.f16693a = typeface;
            this.f16694b = 0;
        }

        @SuppressLint({"WrongConstant"})
        boolean a() {
            return this.f16694b == 0;
        }
    }

    private static String a(u.d dVar, int i8) {
        return dVar.d() + "-" + i8;
    }

    @SuppressLint({"WrongConstant"})
    private static int b(f.a aVar) {
        int i8 = 1;
        if (aVar.c() != 0) {
            return aVar.c() != 1 ? -3 : -2;
        }
        f.b[] bVarArrB = aVar.b();
        if (bVarArrB != null && bVarArrB.length != 0) {
            i8 = 0;
            for (f.b bVar : bVarArrB) {
                int iB = bVar.b();
                if (iB != 0) {
                    if (iB < 0) {
                        return -3;
                    }
                    return iB;
                }
            }
        }
        return i8;
    }

    static C0204e c(String str, Context context, u.d dVar, int i8) {
        m.e<String, Typeface> eVar = f16679a;
        Typeface typefaceD = eVar.d(str);
        if (typefaceD != null) {
            return new C0204e(typefaceD);
        }
        try {
            f.a aVarD = u.c.d(context, dVar, null);
            int iB = b(aVarD);
            if (iB != 0) {
                return new C0204e(iB);
            }
            Typeface typefaceB = o.d.b(context, null, aVarD.b(), i8);
            if (typefaceB == null) {
                return new C0204e(-3);
            }
            eVar.e(str, typefaceB);
            return new C0204e(typefaceB);
        } catch (PackageManager.NameNotFoundException unused) {
            return new C0204e(-1);
        }
    }

    static Typeface d(Context context, u.d dVar, int i8, Executor executor, u.a aVar) {
        String strA = a(dVar, i8);
        Typeface typefaceD = f16679a.d(strA);
        if (typefaceD != null) {
            aVar.b(new C0204e(typefaceD));
            return typefaceD;
        }
        b bVar = new b(aVar);
        synchronized (f16681c) {
            m.g<String, ArrayList<w.a<C0204e>>> gVar = f16682d;
            ArrayList<w.a<C0204e>> arrayList = gVar.get(strA);
            if (arrayList != null) {
                arrayList.add(bVar);
                return null;
            }
            ArrayList<w.a<C0204e>> arrayList2 = new ArrayList<>();
            arrayList2.add(bVar);
            gVar.put(strA, arrayList2);
            c cVar = new c(strA, context, dVar, i8);
            if (executor == null) {
                executor = f16680b;
            }
            g.b(executor, cVar, new d(strA));
            return null;
        }
    }

    static Typeface e(Context context, u.d dVar, u.a aVar, int i8, int i9) {
        String strA = a(dVar, i8);
        Typeface typefaceD = f16679a.d(strA);
        if (typefaceD != null) {
            aVar.b(new C0204e(typefaceD));
            return typefaceD;
        }
        if (i9 == -1) {
            C0204e c0204eC = c(strA, context, dVar, i8);
            aVar.b(c0204eC);
            return c0204eC.f16693a;
        }
        try {
            C0204e c0204e = (C0204e) g.c(f16680b, new a(strA, context, dVar, i8), i9);
            aVar.b(c0204e);
            return c0204e.f16693a;
        } catch (InterruptedException unused) {
            aVar.b(new C0204e(-3));
            return null;
        }
    }
}

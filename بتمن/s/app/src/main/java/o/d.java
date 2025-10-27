package o;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Build;
import android.os.CancellationSignal;
import android.os.Handler;
import n.e;
import n.h;
import u.f;

/* loaded from: classes.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    private static final j f15109a;

    /* renamed from: b, reason: collision with root package name */
    private static final m.e<String, Typeface> f15110b;

    public static class a extends f.c {

        /* renamed from: a, reason: collision with root package name */
        private h.d f15111a;

        public a(h.d dVar) {
            this.f15111a = dVar;
        }

        @Override // u.f.c
        public void a(int i8) {
            h.d dVar = this.f15111a;
            if (dVar != null) {
                dVar.d(i8);
            }
        }

        @Override // u.f.c
        public void b(Typeface typeface) {
            h.d dVar = this.f15111a;
            if (dVar != null) {
                dVar.e(typeface);
            }
        }
    }

    static {
        int i8 = Build.VERSION.SDK_INT;
        f15109a = i8 >= 29 ? new i() : i8 >= 28 ? new h() : i8 >= 26 ? new g() : (i8 < 24 || !f.m()) ? i8 >= 21 ? new e() : new j() : new f();
        f15110b = new m.e<>(16);
    }

    public static Typeface a(Context context, Typeface typeface, int i8) {
        Typeface typefaceG;
        if (context != null) {
            return (Build.VERSION.SDK_INT >= 21 || (typefaceG = g(context, typeface, i8)) == null) ? Typeface.create(typeface, i8) : typefaceG;
        }
        throw new IllegalArgumentException("Context cannot be null");
    }

    public static Typeface b(Context context, CancellationSignal cancellationSignal, f.b[] bVarArr, int i8) {
        return f15109a.c(context, cancellationSignal, bVarArr, i8);
    }

    public static Typeface c(Context context, e.a aVar, Resources resources, int i8, int i9, h.d dVar, Handler handler, boolean z8) {
        Typeface typefaceB;
        if (aVar instanceof e.d) {
            e.d dVar2 = (e.d) aVar;
            Typeface typefaceH = h(dVar2.c());
            if (typefaceH != null) {
                if (dVar != null) {
                    dVar.b(typefaceH, handler);
                }
                return typefaceH;
            }
            typefaceB = u.f.a(context, dVar2.b(), i9, !z8 ? dVar != null : dVar2.a() != 0, z8 ? dVar2.d() : -1, h.d.c(handler), new a(dVar));
        } else {
            typefaceB = f15109a.b(context, (e.b) aVar, resources, i9);
            if (dVar != null) {
                if (typefaceB != null) {
                    dVar.b(typefaceB, handler);
                } else {
                    dVar.a(-3, handler);
                }
            }
        }
        if (typefaceB != null) {
            f15110b.e(e(resources, i8, i9), typefaceB);
        }
        return typefaceB;
    }

    public static Typeface d(Context context, Resources resources, int i8, String str, int i9) {
        Typeface typefaceE = f15109a.e(context, resources, i8, str, i9);
        if (typefaceE != null) {
            f15110b.e(e(resources, i8, i9), typefaceE);
        }
        return typefaceE;
    }

    private static String e(Resources resources, int i8, int i9) {
        return resources.getResourcePackageName(i8) + "-" + i8 + "-" + i9;
    }

    public static Typeface f(Resources resources, int i8, int i9) {
        return f15110b.d(e(resources, i8, i9));
    }

    private static Typeface g(Context context, Typeface typeface, int i8) {
        j jVar = f15109a;
        e.b bVarI = jVar.i(typeface);
        if (bVarI == null) {
            return null;
        }
        return jVar.b(context, bVarI, context.getResources(), i8);
    }

    private static Typeface h(String str) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        Typeface typefaceCreate = Typeface.create(str, 0);
        Typeface typefaceCreate2 = Typeface.create(Typeface.DEFAULT, 0);
        if (typefaceCreate == null || typefaceCreate.equals(typefaceCreate2)) {
            return null;
        }
        return typefaceCreate;
    }
}

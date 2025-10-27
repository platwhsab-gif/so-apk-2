package o;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.CancellationSignal;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.util.concurrent.ConcurrentHashMap;
import n.e;
import u.f;

/* loaded from: classes.dex */
class j {

    /* renamed from: a, reason: collision with root package name */
    @SuppressLint({"BanConcurrentHashMap"})
    private ConcurrentHashMap<Long, e.b> f15128a = new ConcurrentHashMap<>();

    class a implements c<f.b> {
        a() {
        }

        @Override // o.j.c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public int a(f.b bVar) {
            return bVar.e();
        }

        @Override // o.j.c
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean b(f.b bVar) {
            return bVar.f();
        }
    }

    class b implements c<e.c> {
        b() {
        }

        @Override // o.j.c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public int a(e.c cVar) {
            return cVar.e();
        }

        @Override // o.j.c
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean b(e.c cVar) {
            return cVar.f();
        }
    }

    private interface c<T> {
        int a(T t8);

        boolean b(T t8);
    }

    j() {
    }

    private void a(Typeface typeface, e.b bVar) {
        long j8 = j(typeface);
        if (j8 != 0) {
            this.f15128a.put(Long.valueOf(j8), bVar);
        }
    }

    private e.c f(e.b bVar, int i8) {
        return (e.c) g(bVar.a(), i8, new b());
    }

    private static <T> T g(T[] tArr, int i8, c<T> cVar) {
        int i9 = (i8 & 1) == 0 ? 400 : 700;
        boolean z8 = (i8 & 2) != 0;
        T t8 = null;
        int i10 = Integer.MAX_VALUE;
        for (T t9 : tArr) {
            int iAbs = (Math.abs(cVar.a(t9) - i9) * 2) + (cVar.b(t9) == z8 ? 0 : 1);
            if (t8 == null || i10 > iAbs) {
                t8 = t9;
                i10 = iAbs;
            }
        }
        return t8;
    }

    private static long j(Typeface typeface) {
        if (typeface == null) {
            return 0L;
        }
        try {
            Field declaredField = Typeface.class.getDeclaredField("native_instance");
            declaredField.setAccessible(true);
            return ((Number) declaredField.get(typeface)).longValue();
        } catch (IllegalAccessException e8) {
            Log.e("TypefaceCompatBaseImpl", "Could not retrieve font from family.", e8);
            return 0L;
        } catch (NoSuchFieldException e9) {
            Log.e("TypefaceCompatBaseImpl", "Could not retrieve font from family.", e9);
            return 0L;
        }
    }

    public Typeface b(Context context, e.b bVar, Resources resources, int i8) {
        e.c cVarF = f(bVar, i8);
        if (cVarF == null) {
            return null;
        }
        Typeface typefaceD = d.d(context, resources, cVarF.b(), cVarF.a(), i8);
        a(typefaceD, bVar);
        return typefaceD;
    }

    public Typeface c(Context context, CancellationSignal cancellationSignal, f.b[] bVarArr, int i8) throws Throwable {
        InputStream inputStreamOpenInputStream;
        InputStream inputStream = null;
        if (bVarArr.length < 1) {
            return null;
        }
        try {
            inputStreamOpenInputStream = context.getContentResolver().openInputStream(h(bVarArr, i8).d());
            try {
                Typeface typefaceD = d(context, inputStreamOpenInputStream);
                k.a(inputStreamOpenInputStream);
                return typefaceD;
            } catch (IOException unused) {
                k.a(inputStreamOpenInputStream);
                return null;
            } catch (Throwable th) {
                th = th;
                inputStream = inputStreamOpenInputStream;
                k.a(inputStream);
                throw th;
            }
        } catch (IOException unused2) {
            inputStreamOpenInputStream = null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    protected Typeface d(Context context, InputStream inputStream) {
        File fileE = k.e(context);
        if (fileE == null) {
            return null;
        }
        try {
            if (k.d(fileE, inputStream)) {
                return Typeface.createFromFile(fileE.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            fileE.delete();
        }
    }

    public Typeface e(Context context, Resources resources, int i8, String str, int i9) {
        File fileE = k.e(context);
        if (fileE == null) {
            return null;
        }
        try {
            if (k.c(fileE, resources, i8)) {
                return Typeface.createFromFile(fileE.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            fileE.delete();
        }
    }

    protected f.b h(f.b[] bVarArr, int i8) {
        return (f.b) g(bVarArr, i8, new a());
    }

    e.b i(Typeface typeface) {
        long j8 = j(typeface);
        if (j8 == 0) {
            return null;
        }
        return this.f15128a.get(Long.valueOf(j8));
    }
}

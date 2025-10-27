package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import androidx.appcompat.resources.R;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes.dex */
public final class m0 {

    /* renamed from: i, reason: collision with root package name */
    private static m0 f1438i;

    /* renamed from: a, reason: collision with root package name */
    private WeakHashMap<Context, m.h<ColorStateList>> f1440a;

    /* renamed from: b, reason: collision with root package name */
    private m.g<String, e> f1441b;

    /* renamed from: c, reason: collision with root package name */
    private m.h<String> f1442c;

    /* renamed from: d, reason: collision with root package name */
    private final WeakHashMap<Context, m.d<WeakReference<Drawable.ConstantState>>> f1443d = new WeakHashMap<>(0);

    /* renamed from: e, reason: collision with root package name */
    private TypedValue f1444e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f1445f;

    /* renamed from: g, reason: collision with root package name */
    private f f1446g;

    /* renamed from: h, reason: collision with root package name */
    private static final PorterDuff.Mode f1437h = PorterDuff.Mode.SRC_IN;

    /* renamed from: j, reason: collision with root package name */
    private static final c f1439j = new c(6);

    static class a implements e {
        a() {
        }

        @Override // androidx.appcompat.widget.m0.e
        public Drawable a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
            try {
                return f.a.m(context, context.getResources(), xmlPullParser, attributeSet, theme);
            } catch (Exception e8) {
                Log.e("AsldcInflateDelegate", "Exception while inflating <animated-selector>", e8);
                return null;
            }
        }
    }

    private static class b implements e {
        b() {
        }

        @Override // androidx.appcompat.widget.m0.e
        public Drawable a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
            try {
                return androidx.vectordrawable.graphics.drawable.c.a(context, context.getResources(), xmlPullParser, attributeSet, theme);
            } catch (Exception e8) {
                Log.e("AvdcInflateDelegate", "Exception while inflating <animated-vector>", e8);
                return null;
            }
        }
    }

    private static class c extends m.e<Integer, PorterDuffColorFilter> {
        public c(int i8) {
            super(i8);
        }

        private static int j(int i8, PorterDuff.Mode mode) {
            return ((i8 + 31) * 31) + mode.hashCode();
        }

        PorterDuffColorFilter k(int i8, PorterDuff.Mode mode) {
            return d(Integer.valueOf(j(i8, mode)));
        }

        PorterDuffColorFilter l(int i8, PorterDuff.Mode mode, PorterDuffColorFilter porterDuffColorFilter) {
            return e(Integer.valueOf(j(i8, mode)), porterDuffColorFilter);
        }
    }

    static class d implements e {
        d() {
        }

        @Override // androidx.appcompat.widget.m0.e
        public Drawable a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
            String classAttribute = attributeSet.getClassAttribute();
            if (classAttribute != null) {
                try {
                    Drawable drawable = (Drawable) d.class.getClassLoader().loadClass(classAttribute).asSubclass(Drawable.class).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                    if (Build.VERSION.SDK_INT >= 21) {
                        drawable.inflate(context.getResources(), xmlPullParser, attributeSet, theme);
                    } else {
                        drawable.inflate(context.getResources(), xmlPullParser, attributeSet);
                    }
                    return drawable;
                } catch (Exception e8) {
                    Log.e("DrawableDelegate", "Exception while inflating <drawable>", e8);
                }
            }
            return null;
        }
    }

    private interface e {
        Drawable a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme);
    }

    public interface f {
        boolean a(Context context, int i8, Drawable drawable);

        PorterDuff.Mode b(int i8);

        Drawable c(m0 m0Var, Context context, int i8);

        ColorStateList d(Context context, int i8);

        boolean e(Context context, int i8, Drawable drawable);
    }

    private static class g implements e {
        g() {
        }

        @Override // androidx.appcompat.widget.m0.e
        public Drawable a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
            try {
                return androidx.vectordrawable.graphics.drawable.i.c(context.getResources(), xmlPullParser, attributeSet, theme);
            } catch (Exception e8) {
                Log.e("VdcInflateDelegate", "Exception while inflating <vector>", e8);
                return null;
            }
        }
    }

    private void a(String str, e eVar) {
        if (this.f1441b == null) {
            this.f1441b = new m.g<>();
        }
        this.f1441b.put(str, eVar);
    }

    private synchronized boolean b(Context context, long j8, Drawable drawable) {
        boolean z8;
        Drawable.ConstantState constantState = drawable.getConstantState();
        if (constantState != null) {
            m.d<WeakReference<Drawable.ConstantState>> dVar = this.f1443d.get(context);
            if (dVar == null) {
                dVar = new m.d<>();
                this.f1443d.put(context, dVar);
            }
            dVar.m(j8, new WeakReference<>(constantState));
            z8 = true;
        } else {
            z8 = false;
        }
        return z8;
    }

    private void c(Context context, int i8, ColorStateList colorStateList) {
        if (this.f1440a == null) {
            this.f1440a = new WeakHashMap<>();
        }
        m.h<ColorStateList> hVar = this.f1440a.get(context);
        if (hVar == null) {
            hVar = new m.h<>();
            this.f1440a.put(context, hVar);
        }
        hVar.c(i8, colorStateList);
    }

    private void d(Context context) {
        if (this.f1445f) {
            return;
        }
        this.f1445f = true;
        Drawable drawableJ = j(context, R.drawable.abc_vector_test);
        if (drawableJ == null || !q(drawableJ)) {
            this.f1445f = false;
            throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
        }
    }

    private static long e(TypedValue typedValue) {
        return (typedValue.assetCookie << 32) | typedValue.data;
    }

    private Drawable f(Context context, int i8) throws Resources.NotFoundException {
        if (this.f1444e == null) {
            this.f1444e = new TypedValue();
        }
        TypedValue typedValue = this.f1444e;
        context.getResources().getValue(i8, typedValue, true);
        long jE = e(typedValue);
        Drawable drawableI = i(context, jE);
        if (drawableI != null) {
            return drawableI;
        }
        f fVar = this.f1446g;
        Drawable drawableC = fVar == null ? null : fVar.c(this, context, i8);
        if (drawableC != null) {
            drawableC.setChangingConfigurations(typedValue.changingConfigurations);
            b(context, jE, drawableC);
        }
        return drawableC;
    }

    private static PorterDuffColorFilter g(ColorStateList colorStateList, PorterDuff.Mode mode, int[] iArr) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return l(colorStateList.getColorForState(iArr, 0), mode);
    }

    public static synchronized m0 h() {
        if (f1438i == null) {
            m0 m0Var = new m0();
            f1438i = m0Var;
            p(m0Var);
        }
        return f1438i;
    }

    private synchronized Drawable i(Context context, long j8) {
        m.d<WeakReference<Drawable.ConstantState>> dVar = this.f1443d.get(context);
        if (dVar == null) {
            return null;
        }
        WeakReference<Drawable.ConstantState> weakReferenceH = dVar.h(j8);
        if (weakReferenceH != null) {
            Drawable.ConstantState constantState = weakReferenceH.get();
            if (constantState != null) {
                return constantState.newDrawable(context.getResources());
            }
            dVar.n(j8);
        }
        return null;
    }

    public static synchronized PorterDuffColorFilter l(int i8, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilterK;
        c cVar = f1439j;
        porterDuffColorFilterK = cVar.k(i8, mode);
        if (porterDuffColorFilterK == null) {
            porterDuffColorFilterK = new PorterDuffColorFilter(i8, mode);
            cVar.l(i8, mode, porterDuffColorFilterK);
        }
        return porterDuffColorFilterK;
    }

    private ColorStateList n(Context context, int i8) {
        m.h<ColorStateList> hVar;
        WeakHashMap<Context, m.h<ColorStateList>> weakHashMap = this.f1440a;
        if (weakHashMap == null || (hVar = weakHashMap.get(context)) == null) {
            return null;
        }
        return hVar.h(i8);
    }

    private static void p(m0 m0Var) {
        if (Build.VERSION.SDK_INT < 24) {
            m0Var.a("vector", new g());
            m0Var.a("animated-vector", new b());
            m0Var.a("animated-selector", new a());
            m0Var.a("drawable", new d());
        }
    }

    private static boolean q(Drawable drawable) {
        return (drawable instanceof androidx.vectordrawable.graphics.drawable.i) || "android.graphics.drawable.VectorDrawable".equals(drawable.getClass().getName());
    }

    private Drawable r(Context context, int i8) throws Resources.NotFoundException {
        int next;
        m.g<String, e> gVar = this.f1441b;
        if (gVar == null || gVar.isEmpty()) {
            return null;
        }
        m.h<String> hVar = this.f1442c;
        if (hVar != null) {
            String strH = hVar.h(i8);
            if ("appcompat_skip_skip".equals(strH) || (strH != null && this.f1441b.get(strH) == null)) {
                return null;
            }
        } else {
            this.f1442c = new m.h<>();
        }
        if (this.f1444e == null) {
            this.f1444e = new TypedValue();
        }
        TypedValue typedValue = this.f1444e;
        Resources resources = context.getResources();
        resources.getValue(i8, typedValue, true);
        long jE = e(typedValue);
        Drawable drawableI = i(context, jE);
        if (drawableI != null) {
            return drawableI;
        }
        CharSequence charSequence = typedValue.string;
        if (charSequence != null && charSequence.toString().endsWith(".xml")) {
            try {
                XmlResourceParser xml = resources.getXml(i8);
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
                do {
                    next = xml.next();
                    if (next == 2) {
                        break;
                    }
                } while (next != 1);
                if (next != 2) {
                    throw new XmlPullParserException("No start tag found");
                }
                String name = xml.getName();
                this.f1442c.c(i8, name);
                e eVar = this.f1441b.get(name);
                if (eVar != null) {
                    drawableI = eVar.a(context, xml, attributeSetAsAttributeSet, context.getTheme());
                }
                if (drawableI != null) {
                    drawableI.setChangingConfigurations(typedValue.changingConfigurations);
                    b(context, jE, drawableI);
                }
            } catch (Exception e8) {
                Log.e("ResourceManagerInternal", "Exception while inflating drawable", e8);
            }
        }
        if (drawableI == null) {
            this.f1442c.c(i8, "appcompat_skip_skip");
        }
        return drawableI;
    }

    private Drawable v(Context context, int i8, boolean z8, Drawable drawable) {
        ColorStateList colorStateListM = m(context, i8);
        if (colorStateListM == null) {
            f fVar = this.f1446g;
            if ((fVar == null || !fVar.e(context, i8, drawable)) && !x(context, i8, drawable) && z8) {
                return null;
            }
            return drawable;
        }
        if (e0.a(drawable)) {
            drawable = drawable.mutate();
        }
        Drawable drawableP = p.a.p(drawable);
        p.a.n(drawableP, colorStateListM);
        PorterDuff.Mode modeO = o(i8);
        if (modeO == null) {
            return drawableP;
        }
        p.a.o(drawableP, modeO);
        return drawableP;
    }

    static void w(Drawable drawable, u0 u0Var, int[] iArr) {
        if (e0.a(drawable) && drawable.mutate() != drawable) {
            Log.d("ResourceManagerInternal", "Mutated drawable is not the same instance as the input.");
            return;
        }
        boolean z8 = u0Var.f1526d;
        if (z8 || u0Var.f1525c) {
            drawable.setColorFilter(g(z8 ? u0Var.f1523a : null, u0Var.f1525c ? u0Var.f1524b : f1437h, iArr));
        } else {
            drawable.clearColorFilter();
        }
        if (Build.VERSION.SDK_INT <= 23) {
            drawable.invalidateSelf();
        }
    }

    public synchronized Drawable j(Context context, int i8) {
        return k(context, i8, false);
    }

    synchronized Drawable k(Context context, int i8, boolean z8) {
        Drawable drawableR;
        d(context);
        drawableR = r(context, i8);
        if (drawableR == null) {
            drawableR = f(context, i8);
        }
        if (drawableR == null) {
            drawableR = androidx.core.content.a.e(context, i8);
        }
        if (drawableR != null) {
            drawableR = v(context, i8, z8, drawableR);
        }
        if (drawableR != null) {
            e0.b(drawableR);
        }
        return drawableR;
    }

    synchronized ColorStateList m(Context context, int i8) {
        ColorStateList colorStateListN;
        colorStateListN = n(context, i8);
        if (colorStateListN == null) {
            f fVar = this.f1446g;
            colorStateListN = fVar == null ? null : fVar.d(context, i8);
            if (colorStateListN != null) {
                c(context, i8, colorStateListN);
            }
        }
        return colorStateListN;
    }

    PorterDuff.Mode o(int i8) {
        f fVar = this.f1446g;
        if (fVar == null) {
            return null;
        }
        return fVar.b(i8);
    }

    public synchronized void s(Context context) {
        m.d<WeakReference<Drawable.ConstantState>> dVar = this.f1443d.get(context);
        if (dVar != null) {
            dVar.d();
        }
    }

    synchronized Drawable t(Context context, b1 b1Var, int i8) {
        Drawable drawableR = r(context, i8);
        if (drawableR == null) {
            drawableR = b1Var.d(i8);
        }
        if (drawableR == null) {
            return null;
        }
        return v(context, i8, false, drawableR);
    }

    public synchronized void u(f fVar) {
        this.f1446g = fVar;
    }

    boolean x(Context context, int i8, Drawable drawable) {
        f fVar = this.f1446g;
        return fVar != null && fVar.a(context, i8, drawable);
    }
}

package androidx.vectordrawable.graphics.drawable;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import o.c;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes.dex */
public class i extends androidx.vectordrawable.graphics.drawable.h {

    /* renamed from: q, reason: collision with root package name */
    static final PorterDuff.Mode f2818q = PorterDuff.Mode.SRC_IN;

    /* renamed from: h, reason: collision with root package name */
    private h f2819h;

    /* renamed from: i, reason: collision with root package name */
    private PorterDuffColorFilter f2820i;

    /* renamed from: j, reason: collision with root package name */
    private ColorFilter f2821j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f2822k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f2823l;

    /* renamed from: m, reason: collision with root package name */
    private Drawable.ConstantState f2824m;

    /* renamed from: n, reason: collision with root package name */
    private final float[] f2825n;

    /* renamed from: o, reason: collision with root package name */
    private final Matrix f2826o;

    /* renamed from: p, reason: collision with root package name */
    private final Rect f2827p;

    private static class b extends f {
        b() {
        }

        b(b bVar) {
            super(bVar);
        }

        private void f(TypedArray typedArray, XmlPullParser xmlPullParser) {
            String string = typedArray.getString(0);
            if (string != null) {
                this.f2854b = string;
            }
            String string2 = typedArray.getString(1);
            if (string2 != null) {
                this.f2853a = o.c.d(string2);
            }
            this.f2855c = n.i.g(typedArray, xmlPullParser, "fillType", 2, 0);
        }

        @Override // androidx.vectordrawable.graphics.drawable.i.f
        public boolean c() {
            return true;
        }

        public void e(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            if (n.i.j(xmlPullParser, "pathData")) {
                TypedArray typedArrayK = n.i.k(resources, theme, attributeSet, androidx.vectordrawable.graphics.drawable.a.f2791d);
                f(typedArrayK, xmlPullParser);
                typedArrayK.recycle();
            }
        }
    }

    private static class c extends f {

        /* renamed from: e, reason: collision with root package name */
        private int[] f2828e;

        /* renamed from: f, reason: collision with root package name */
        n.d f2829f;

        /* renamed from: g, reason: collision with root package name */
        float f2830g;

        /* renamed from: h, reason: collision with root package name */
        n.d f2831h;

        /* renamed from: i, reason: collision with root package name */
        float f2832i;

        /* renamed from: j, reason: collision with root package name */
        float f2833j;

        /* renamed from: k, reason: collision with root package name */
        float f2834k;

        /* renamed from: l, reason: collision with root package name */
        float f2835l;

        /* renamed from: m, reason: collision with root package name */
        float f2836m;

        /* renamed from: n, reason: collision with root package name */
        Paint.Cap f2837n;

        /* renamed from: o, reason: collision with root package name */
        Paint.Join f2838o;

        /* renamed from: p, reason: collision with root package name */
        float f2839p;

        c() {
            this.f2830g = 0.0f;
            this.f2832i = 1.0f;
            this.f2833j = 1.0f;
            this.f2834k = 0.0f;
            this.f2835l = 1.0f;
            this.f2836m = 0.0f;
            this.f2837n = Paint.Cap.BUTT;
            this.f2838o = Paint.Join.MITER;
            this.f2839p = 4.0f;
        }

        c(c cVar) {
            super(cVar);
            this.f2830g = 0.0f;
            this.f2832i = 1.0f;
            this.f2833j = 1.0f;
            this.f2834k = 0.0f;
            this.f2835l = 1.0f;
            this.f2836m = 0.0f;
            this.f2837n = Paint.Cap.BUTT;
            this.f2838o = Paint.Join.MITER;
            this.f2839p = 4.0f;
            this.f2828e = cVar.f2828e;
            this.f2829f = cVar.f2829f;
            this.f2830g = cVar.f2830g;
            this.f2832i = cVar.f2832i;
            this.f2831h = cVar.f2831h;
            this.f2855c = cVar.f2855c;
            this.f2833j = cVar.f2833j;
            this.f2834k = cVar.f2834k;
            this.f2835l = cVar.f2835l;
            this.f2836m = cVar.f2836m;
            this.f2837n = cVar.f2837n;
            this.f2838o = cVar.f2838o;
            this.f2839p = cVar.f2839p;
        }

        private Paint.Cap e(int i8, Paint.Cap cap) {
            return i8 != 0 ? i8 != 1 ? i8 != 2 ? cap : Paint.Cap.SQUARE : Paint.Cap.ROUND : Paint.Cap.BUTT;
        }

        private Paint.Join f(int i8, Paint.Join join) {
            return i8 != 0 ? i8 != 1 ? i8 != 2 ? join : Paint.Join.BEVEL : Paint.Join.ROUND : Paint.Join.MITER;
        }

        private void h(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme) {
            this.f2828e = null;
            if (n.i.j(xmlPullParser, "pathData")) {
                String string = typedArray.getString(0);
                if (string != null) {
                    this.f2854b = string;
                }
                String string2 = typedArray.getString(2);
                if (string2 != null) {
                    this.f2853a = o.c.d(string2);
                }
                this.f2831h = n.i.e(typedArray, xmlPullParser, theme, "fillColor", 1, 0);
                this.f2833j = n.i.f(typedArray, xmlPullParser, "fillAlpha", 12, this.f2833j);
                this.f2837n = e(n.i.g(typedArray, xmlPullParser, "strokeLineCap", 8, -1), this.f2837n);
                this.f2838o = f(n.i.g(typedArray, xmlPullParser, "strokeLineJoin", 9, -1), this.f2838o);
                this.f2839p = n.i.f(typedArray, xmlPullParser, "strokeMiterLimit", 10, this.f2839p);
                this.f2829f = n.i.e(typedArray, xmlPullParser, theme, "strokeColor", 3, 0);
                this.f2832i = n.i.f(typedArray, xmlPullParser, "strokeAlpha", 11, this.f2832i);
                this.f2830g = n.i.f(typedArray, xmlPullParser, "strokeWidth", 4, this.f2830g);
                this.f2835l = n.i.f(typedArray, xmlPullParser, "trimPathEnd", 6, this.f2835l);
                this.f2836m = n.i.f(typedArray, xmlPullParser, "trimPathOffset", 7, this.f2836m);
                this.f2834k = n.i.f(typedArray, xmlPullParser, "trimPathStart", 5, this.f2834k);
                this.f2855c = n.i.g(typedArray, xmlPullParser, "fillType", 13, this.f2855c);
            }
        }

        @Override // androidx.vectordrawable.graphics.drawable.i.e
        public boolean a() {
            return this.f2831h.i() || this.f2829f.i();
        }

        @Override // androidx.vectordrawable.graphics.drawable.i.e
        public boolean b(int[] iArr) {
            return this.f2829f.j(iArr) | this.f2831h.j(iArr);
        }

        public void g(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            TypedArray typedArrayK = n.i.k(resources, theme, attributeSet, androidx.vectordrawable.graphics.drawable.a.f2790c);
            h(typedArrayK, xmlPullParser, theme);
            typedArrayK.recycle();
        }

        float getFillAlpha() {
            return this.f2833j;
        }

        int getFillColor() {
            return this.f2831h.e();
        }

        float getStrokeAlpha() {
            return this.f2832i;
        }

        int getStrokeColor() {
            return this.f2829f.e();
        }

        float getStrokeWidth() {
            return this.f2830g;
        }

        float getTrimPathEnd() {
            return this.f2835l;
        }

        float getTrimPathOffset() {
            return this.f2836m;
        }

        float getTrimPathStart() {
            return this.f2834k;
        }

        void setFillAlpha(float f8) {
            this.f2833j = f8;
        }

        void setFillColor(int i8) {
            this.f2831h.k(i8);
        }

        void setStrokeAlpha(float f8) {
            this.f2832i = f8;
        }

        void setStrokeColor(int i8) {
            this.f2829f.k(i8);
        }

        void setStrokeWidth(float f8) {
            this.f2830g = f8;
        }

        void setTrimPathEnd(float f8) {
            this.f2835l = f8;
        }

        void setTrimPathOffset(float f8) {
            this.f2836m = f8;
        }

        void setTrimPathStart(float f8) {
            this.f2834k = f8;
        }
    }

    private static class d extends e {

        /* renamed from: a, reason: collision with root package name */
        final Matrix f2840a;

        /* renamed from: b, reason: collision with root package name */
        final ArrayList<e> f2841b;

        /* renamed from: c, reason: collision with root package name */
        float f2842c;

        /* renamed from: d, reason: collision with root package name */
        private float f2843d;

        /* renamed from: e, reason: collision with root package name */
        private float f2844e;

        /* renamed from: f, reason: collision with root package name */
        private float f2845f;

        /* renamed from: g, reason: collision with root package name */
        private float f2846g;

        /* renamed from: h, reason: collision with root package name */
        private float f2847h;

        /* renamed from: i, reason: collision with root package name */
        private float f2848i;

        /* renamed from: j, reason: collision with root package name */
        final Matrix f2849j;

        /* renamed from: k, reason: collision with root package name */
        int f2850k;

        /* renamed from: l, reason: collision with root package name */
        private int[] f2851l;

        /* renamed from: m, reason: collision with root package name */
        private String f2852m;

        public d() {
            super();
            this.f2840a = new Matrix();
            this.f2841b = new ArrayList<>();
            this.f2842c = 0.0f;
            this.f2843d = 0.0f;
            this.f2844e = 0.0f;
            this.f2845f = 1.0f;
            this.f2846g = 1.0f;
            this.f2847h = 0.0f;
            this.f2848i = 0.0f;
            this.f2849j = new Matrix();
            this.f2852m = null;
        }

        public d(d dVar, m.a<String, Object> aVar) {
            f bVar;
            super();
            this.f2840a = new Matrix();
            this.f2841b = new ArrayList<>();
            this.f2842c = 0.0f;
            this.f2843d = 0.0f;
            this.f2844e = 0.0f;
            this.f2845f = 1.0f;
            this.f2846g = 1.0f;
            this.f2847h = 0.0f;
            this.f2848i = 0.0f;
            Matrix matrix = new Matrix();
            this.f2849j = matrix;
            this.f2852m = null;
            this.f2842c = dVar.f2842c;
            this.f2843d = dVar.f2843d;
            this.f2844e = dVar.f2844e;
            this.f2845f = dVar.f2845f;
            this.f2846g = dVar.f2846g;
            this.f2847h = dVar.f2847h;
            this.f2848i = dVar.f2848i;
            this.f2851l = dVar.f2851l;
            String str = dVar.f2852m;
            this.f2852m = str;
            this.f2850k = dVar.f2850k;
            if (str != null) {
                aVar.put(str, this);
            }
            matrix.set(dVar.f2849j);
            ArrayList<e> arrayList = dVar.f2841b;
            for (int i8 = 0; i8 < arrayList.size(); i8++) {
                e eVar = arrayList.get(i8);
                if (eVar instanceof d) {
                    this.f2841b.add(new d((d) eVar, aVar));
                } else {
                    if (eVar instanceof c) {
                        bVar = new c((c) eVar);
                    } else {
                        if (!(eVar instanceof b)) {
                            throw new IllegalStateException("Unknown object in the tree!");
                        }
                        bVar = new b((b) eVar);
                    }
                    this.f2841b.add(bVar);
                    String str2 = bVar.f2854b;
                    if (str2 != null) {
                        aVar.put(str2, bVar);
                    }
                }
            }
        }

        private void d() {
            this.f2849j.reset();
            this.f2849j.postTranslate(-this.f2843d, -this.f2844e);
            this.f2849j.postScale(this.f2845f, this.f2846g);
            this.f2849j.postRotate(this.f2842c, 0.0f, 0.0f);
            this.f2849j.postTranslate(this.f2847h + this.f2843d, this.f2848i + this.f2844e);
        }

        private void e(TypedArray typedArray, XmlPullParser xmlPullParser) {
            this.f2851l = null;
            this.f2842c = n.i.f(typedArray, xmlPullParser, "rotation", 5, this.f2842c);
            this.f2843d = typedArray.getFloat(1, this.f2843d);
            this.f2844e = typedArray.getFloat(2, this.f2844e);
            this.f2845f = n.i.f(typedArray, xmlPullParser, "scaleX", 3, this.f2845f);
            this.f2846g = n.i.f(typedArray, xmlPullParser, "scaleY", 4, this.f2846g);
            this.f2847h = n.i.f(typedArray, xmlPullParser, "translateX", 6, this.f2847h);
            this.f2848i = n.i.f(typedArray, xmlPullParser, "translateY", 7, this.f2848i);
            String string = typedArray.getString(0);
            if (string != null) {
                this.f2852m = string;
            }
            d();
        }

        @Override // androidx.vectordrawable.graphics.drawable.i.e
        public boolean a() {
            for (int i8 = 0; i8 < this.f2841b.size(); i8++) {
                if (this.f2841b.get(i8).a()) {
                    return true;
                }
            }
            return false;
        }

        @Override // androidx.vectordrawable.graphics.drawable.i.e
        public boolean b(int[] iArr) {
            boolean zB = false;
            for (int i8 = 0; i8 < this.f2841b.size(); i8++) {
                zB |= this.f2841b.get(i8).b(iArr);
            }
            return zB;
        }

        public void c(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            TypedArray typedArrayK = n.i.k(resources, theme, attributeSet, androidx.vectordrawable.graphics.drawable.a.f2789b);
            e(typedArrayK, xmlPullParser);
            typedArrayK.recycle();
        }

        public String getGroupName() {
            return this.f2852m;
        }

        public Matrix getLocalMatrix() {
            return this.f2849j;
        }

        public float getPivotX() {
            return this.f2843d;
        }

        public float getPivotY() {
            return this.f2844e;
        }

        public float getRotation() {
            return this.f2842c;
        }

        public float getScaleX() {
            return this.f2845f;
        }

        public float getScaleY() {
            return this.f2846g;
        }

        public float getTranslateX() {
            return this.f2847h;
        }

        public float getTranslateY() {
            return this.f2848i;
        }

        public void setPivotX(float f8) {
            if (f8 != this.f2843d) {
                this.f2843d = f8;
                d();
            }
        }

        public void setPivotY(float f8) {
            if (f8 != this.f2844e) {
                this.f2844e = f8;
                d();
            }
        }

        public void setRotation(float f8) {
            if (f8 != this.f2842c) {
                this.f2842c = f8;
                d();
            }
        }

        public void setScaleX(float f8) {
            if (f8 != this.f2845f) {
                this.f2845f = f8;
                d();
            }
        }

        public void setScaleY(float f8) {
            if (f8 != this.f2846g) {
                this.f2846g = f8;
                d();
            }
        }

        public void setTranslateX(float f8) {
            if (f8 != this.f2847h) {
                this.f2847h = f8;
                d();
            }
        }

        public void setTranslateY(float f8) {
            if (f8 != this.f2848i) {
                this.f2848i = f8;
                d();
            }
        }
    }

    private static abstract class e {
        private e() {
        }

        public boolean a() {
            return false;
        }

        public boolean b(int[] iArr) {
            return false;
        }
    }

    private static abstract class f extends e {

        /* renamed from: a, reason: collision with root package name */
        protected c.b[] f2853a;

        /* renamed from: b, reason: collision with root package name */
        String f2854b;

        /* renamed from: c, reason: collision with root package name */
        int f2855c;

        /* renamed from: d, reason: collision with root package name */
        int f2856d;

        public f() {
            super();
            this.f2853a = null;
            this.f2855c = 0;
        }

        public f(f fVar) {
            super();
            this.f2853a = null;
            this.f2855c = 0;
            this.f2854b = fVar.f2854b;
            this.f2856d = fVar.f2856d;
            this.f2853a = o.c.f(fVar.f2853a);
        }

        public boolean c() {
            return false;
        }

        public void d(Path path) {
            path.reset();
            c.b[] bVarArr = this.f2853a;
            if (bVarArr != null) {
                c.b.e(bVarArr, path);
            }
        }

        public c.b[] getPathData() {
            return this.f2853a;
        }

        public String getPathName() {
            return this.f2854b;
        }

        public void setPathData(c.b[] bVarArr) {
            if (o.c.b(this.f2853a, bVarArr)) {
                o.c.j(this.f2853a, bVarArr);
            } else {
                this.f2853a = o.c.f(bVarArr);
            }
        }
    }

    private static class g {

        /* renamed from: q, reason: collision with root package name */
        private static final Matrix f2857q = new Matrix();

        /* renamed from: a, reason: collision with root package name */
        private final Path f2858a;

        /* renamed from: b, reason: collision with root package name */
        private final Path f2859b;

        /* renamed from: c, reason: collision with root package name */
        private final Matrix f2860c;

        /* renamed from: d, reason: collision with root package name */
        Paint f2861d;

        /* renamed from: e, reason: collision with root package name */
        Paint f2862e;

        /* renamed from: f, reason: collision with root package name */
        private PathMeasure f2863f;

        /* renamed from: g, reason: collision with root package name */
        private int f2864g;

        /* renamed from: h, reason: collision with root package name */
        final d f2865h;

        /* renamed from: i, reason: collision with root package name */
        float f2866i;

        /* renamed from: j, reason: collision with root package name */
        float f2867j;

        /* renamed from: k, reason: collision with root package name */
        float f2868k;

        /* renamed from: l, reason: collision with root package name */
        float f2869l;

        /* renamed from: m, reason: collision with root package name */
        int f2870m;

        /* renamed from: n, reason: collision with root package name */
        String f2871n;

        /* renamed from: o, reason: collision with root package name */
        Boolean f2872o;

        /* renamed from: p, reason: collision with root package name */
        final m.a<String, Object> f2873p;

        public g() {
            this.f2860c = new Matrix();
            this.f2866i = 0.0f;
            this.f2867j = 0.0f;
            this.f2868k = 0.0f;
            this.f2869l = 0.0f;
            this.f2870m = 255;
            this.f2871n = null;
            this.f2872o = null;
            this.f2873p = new m.a<>();
            this.f2865h = new d();
            this.f2858a = new Path();
            this.f2859b = new Path();
        }

        public g(g gVar) {
            this.f2860c = new Matrix();
            this.f2866i = 0.0f;
            this.f2867j = 0.0f;
            this.f2868k = 0.0f;
            this.f2869l = 0.0f;
            this.f2870m = 255;
            this.f2871n = null;
            this.f2872o = null;
            m.a<String, Object> aVar = new m.a<>();
            this.f2873p = aVar;
            this.f2865h = new d(gVar.f2865h, aVar);
            this.f2858a = new Path(gVar.f2858a);
            this.f2859b = new Path(gVar.f2859b);
            this.f2866i = gVar.f2866i;
            this.f2867j = gVar.f2867j;
            this.f2868k = gVar.f2868k;
            this.f2869l = gVar.f2869l;
            this.f2864g = gVar.f2864g;
            this.f2870m = gVar.f2870m;
            this.f2871n = gVar.f2871n;
            String str = gVar.f2871n;
            if (str != null) {
                aVar.put(str, this);
            }
            this.f2872o = gVar.f2872o;
        }

        private static float a(float f8, float f9, float f10, float f11) {
            return (f8 * f11) - (f9 * f10);
        }

        private void c(d dVar, Matrix matrix, Canvas canvas, int i8, int i9, ColorFilter colorFilter) {
            dVar.f2840a.set(matrix);
            dVar.f2840a.preConcat(dVar.f2849j);
            canvas.save();
            for (int i10 = 0; i10 < dVar.f2841b.size(); i10++) {
                e eVar = dVar.f2841b.get(i10);
                if (eVar instanceof d) {
                    c((d) eVar, dVar.f2840a, canvas, i8, i9, colorFilter);
                } else if (eVar instanceof f) {
                    d(dVar, (f) eVar, canvas, i8, i9, colorFilter);
                }
            }
            canvas.restore();
        }

        private void d(d dVar, f fVar, Canvas canvas, int i8, int i9, ColorFilter colorFilter) {
            float f8 = i8 / this.f2868k;
            float f9 = i9 / this.f2869l;
            float fMin = Math.min(f8, f9);
            Matrix matrix = dVar.f2840a;
            this.f2860c.set(matrix);
            this.f2860c.postScale(f8, f9);
            float fE = e(matrix);
            if (fE == 0.0f) {
                return;
            }
            fVar.d(this.f2858a);
            Path path = this.f2858a;
            this.f2859b.reset();
            if (fVar.c()) {
                this.f2859b.setFillType(fVar.f2855c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                this.f2859b.addPath(path, this.f2860c);
                canvas.clipPath(this.f2859b);
                return;
            }
            c cVar = (c) fVar;
            float f10 = cVar.f2834k;
            if (f10 != 0.0f || cVar.f2835l != 1.0f) {
                float f11 = cVar.f2836m;
                float f12 = (f10 + f11) % 1.0f;
                float f13 = (cVar.f2835l + f11) % 1.0f;
                if (this.f2863f == null) {
                    this.f2863f = new PathMeasure();
                }
                this.f2863f.setPath(this.f2858a, false);
                float length = this.f2863f.getLength();
                float f14 = f12 * length;
                float f15 = f13 * length;
                path.reset();
                if (f14 > f15) {
                    this.f2863f.getSegment(f14, length, path, true);
                    this.f2863f.getSegment(0.0f, f15, path, true);
                } else {
                    this.f2863f.getSegment(f14, f15, path, true);
                }
                path.rLineTo(0.0f, 0.0f);
            }
            this.f2859b.addPath(path, this.f2860c);
            if (cVar.f2831h.l()) {
                n.d dVar2 = cVar.f2831h;
                if (this.f2862e == null) {
                    Paint paint = new Paint(1);
                    this.f2862e = paint;
                    paint.setStyle(Paint.Style.FILL);
                }
                Paint paint2 = this.f2862e;
                if (dVar2.h()) {
                    Shader shaderF = dVar2.f();
                    shaderF.setLocalMatrix(this.f2860c);
                    paint2.setShader(shaderF);
                    paint2.setAlpha(Math.round(cVar.f2833j * 255.0f));
                } else {
                    paint2.setShader(null);
                    paint2.setAlpha(255);
                    paint2.setColor(i.a(dVar2.e(), cVar.f2833j));
                }
                paint2.setColorFilter(colorFilter);
                this.f2859b.setFillType(cVar.f2855c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                canvas.drawPath(this.f2859b, paint2);
            }
            if (cVar.f2829f.l()) {
                n.d dVar3 = cVar.f2829f;
                if (this.f2861d == null) {
                    Paint paint3 = new Paint(1);
                    this.f2861d = paint3;
                    paint3.setStyle(Paint.Style.STROKE);
                }
                Paint paint4 = this.f2861d;
                Paint.Join join = cVar.f2838o;
                if (join != null) {
                    paint4.setStrokeJoin(join);
                }
                Paint.Cap cap = cVar.f2837n;
                if (cap != null) {
                    paint4.setStrokeCap(cap);
                }
                paint4.setStrokeMiter(cVar.f2839p);
                if (dVar3.h()) {
                    Shader shaderF2 = dVar3.f();
                    shaderF2.setLocalMatrix(this.f2860c);
                    paint4.setShader(shaderF2);
                    paint4.setAlpha(Math.round(cVar.f2832i * 255.0f));
                } else {
                    paint4.setShader(null);
                    paint4.setAlpha(255);
                    paint4.setColor(i.a(dVar3.e(), cVar.f2832i));
                }
                paint4.setColorFilter(colorFilter);
                paint4.setStrokeWidth(cVar.f2830g * fMin * fE);
                canvas.drawPath(this.f2859b, paint4);
            }
        }

        private float e(Matrix matrix) {
            float[] fArr = {0.0f, 1.0f, 1.0f, 0.0f};
            matrix.mapVectors(fArr);
            float fHypot = (float) Math.hypot(fArr[0], fArr[1]);
            float fHypot2 = (float) Math.hypot(fArr[2], fArr[3]);
            float fA = a(fArr[0], fArr[1], fArr[2], fArr[3]);
            float fMax = Math.max(fHypot, fHypot2);
            if (fMax > 0.0f) {
                return Math.abs(fA) / fMax;
            }
            return 0.0f;
        }

        public void b(Canvas canvas, int i8, int i9, ColorFilter colorFilter) {
            c(this.f2865h, f2857q, canvas, i8, i9, colorFilter);
        }

        public boolean f() {
            if (this.f2872o == null) {
                this.f2872o = Boolean.valueOf(this.f2865h.a());
            }
            return this.f2872o.booleanValue();
        }

        public boolean g(int[] iArr) {
            return this.f2865h.b(iArr);
        }

        public float getAlpha() {
            return getRootAlpha() / 255.0f;
        }

        public int getRootAlpha() {
            return this.f2870m;
        }

        public void setAlpha(float f8) {
            setRootAlpha((int) (f8 * 255.0f));
        }

        public void setRootAlpha(int i8) {
            this.f2870m = i8;
        }
    }

    private static class h extends Drawable.ConstantState {

        /* renamed from: a, reason: collision with root package name */
        int f2874a;

        /* renamed from: b, reason: collision with root package name */
        g f2875b;

        /* renamed from: c, reason: collision with root package name */
        ColorStateList f2876c;

        /* renamed from: d, reason: collision with root package name */
        PorterDuff.Mode f2877d;

        /* renamed from: e, reason: collision with root package name */
        boolean f2878e;

        /* renamed from: f, reason: collision with root package name */
        Bitmap f2879f;

        /* renamed from: g, reason: collision with root package name */
        ColorStateList f2880g;

        /* renamed from: h, reason: collision with root package name */
        PorterDuff.Mode f2881h;

        /* renamed from: i, reason: collision with root package name */
        int f2882i;

        /* renamed from: j, reason: collision with root package name */
        boolean f2883j;

        /* renamed from: k, reason: collision with root package name */
        boolean f2884k;

        /* renamed from: l, reason: collision with root package name */
        Paint f2885l;

        public h() {
            this.f2876c = null;
            this.f2877d = i.f2818q;
            this.f2875b = new g();
        }

        public h(h hVar) {
            this.f2876c = null;
            this.f2877d = i.f2818q;
            if (hVar != null) {
                this.f2874a = hVar.f2874a;
                g gVar = new g(hVar.f2875b);
                this.f2875b = gVar;
                if (hVar.f2875b.f2862e != null) {
                    gVar.f2862e = new Paint(hVar.f2875b.f2862e);
                }
                if (hVar.f2875b.f2861d != null) {
                    this.f2875b.f2861d = new Paint(hVar.f2875b.f2861d);
                }
                this.f2876c = hVar.f2876c;
                this.f2877d = hVar.f2877d;
                this.f2878e = hVar.f2878e;
            }
        }

        public boolean a(int i8, int i9) {
            return i8 == this.f2879f.getWidth() && i9 == this.f2879f.getHeight();
        }

        public boolean b() {
            return !this.f2884k && this.f2880g == this.f2876c && this.f2881h == this.f2877d && this.f2883j == this.f2878e && this.f2882i == this.f2875b.getRootAlpha();
        }

        public void c(int i8, int i9) {
            if (this.f2879f == null || !a(i8, i9)) {
                this.f2879f = Bitmap.createBitmap(i8, i9, Bitmap.Config.ARGB_8888);
                this.f2884k = true;
            }
        }

        public void d(Canvas canvas, ColorFilter colorFilter, Rect rect) {
            canvas.drawBitmap(this.f2879f, (Rect) null, rect, e(colorFilter));
        }

        public Paint e(ColorFilter colorFilter) {
            if (!f() && colorFilter == null) {
                return null;
            }
            if (this.f2885l == null) {
                Paint paint = new Paint();
                this.f2885l = paint;
                paint.setFilterBitmap(true);
            }
            this.f2885l.setAlpha(this.f2875b.getRootAlpha());
            this.f2885l.setColorFilter(colorFilter);
            return this.f2885l;
        }

        public boolean f() {
            return this.f2875b.getRootAlpha() < 255;
        }

        public boolean g() {
            return this.f2875b.f();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f2874a;
        }

        public boolean h(int[] iArr) {
            boolean zG = this.f2875b.g(iArr);
            this.f2884k |= zG;
            return zG;
        }

        public void i() {
            this.f2880g = this.f2876c;
            this.f2881h = this.f2877d;
            this.f2882i = this.f2875b.getRootAlpha();
            this.f2883j = this.f2878e;
            this.f2884k = false;
        }

        public void j(int i8, int i9) {
            this.f2879f.eraseColor(0);
            this.f2875b.b(new Canvas(this.f2879f), i8, i9, null);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new i(this);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return new i(this);
        }
    }

    /* renamed from: androidx.vectordrawable.graphics.drawable.i$i, reason: collision with other inner class name */
    private static class C0046i extends Drawable.ConstantState {

        /* renamed from: a, reason: collision with root package name */
        private final Drawable.ConstantState f2886a;

        public C0046i(Drawable.ConstantState constantState) {
            this.f2886a = constantState;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            return this.f2886a.canApplyTheme();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f2886a.getChangingConfigurations();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            i iVar = new i();
            iVar.f2817g = (VectorDrawable) this.f2886a.newDrawable();
            return iVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            i iVar = new i();
            iVar.f2817g = (VectorDrawable) this.f2886a.newDrawable(resources);
            return iVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources, Resources.Theme theme) {
            i iVar = new i();
            iVar.f2817g = (VectorDrawable) this.f2886a.newDrawable(resources, theme);
            return iVar;
        }
    }

    i() {
        this.f2823l = true;
        this.f2825n = new float[9];
        this.f2826o = new Matrix();
        this.f2827p = new Rect();
        this.f2819h = new h();
    }

    i(h hVar) {
        this.f2823l = true;
        this.f2825n = new float[9];
        this.f2826o = new Matrix();
        this.f2827p = new Rect();
        this.f2819h = hVar;
        this.f2820i = j(this.f2820i, hVar.f2876c, hVar.f2877d);
    }

    static int a(int i8, float f8) {
        return (i8 & 16777215) | (((int) (Color.alpha(i8) * f8)) << 24);
    }

    public static i b(Resources resources, int i8, Resources.Theme theme) {
        int next;
        if (Build.VERSION.SDK_INT >= 24) {
            i iVar = new i();
            iVar.f2817g = n.h.d(resources, i8, theme);
            iVar.f2824m = new C0046i(iVar.f2817g.getConstantState());
            return iVar;
        }
        try {
            XmlResourceParser xml = resources.getXml(i8);
            AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
            do {
                next = xml.next();
                if (next == 2) {
                    break;
                }
            } while (next != 1);
            if (next == 2) {
                return c(resources, xml, attributeSetAsAttributeSet, theme);
            }
            throw new XmlPullParserException("No start tag found");
        } catch (IOException | XmlPullParserException e8) {
            Log.e("VectorDrawableCompat", "parser error", e8);
            return null;
        }
    }

    public static i c(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        i iVar = new i();
        iVar.inflate(resources, xmlPullParser, attributeSet, theme);
        return iVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void e(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int i8;
        int i9;
        b bVar;
        h hVar = this.f2819h;
        g gVar = hVar.f2875b;
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(gVar.f2865h);
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        boolean z8 = true;
        while (eventType != 1 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                d dVar = (d) arrayDeque.peek();
                if ("path".equals(name)) {
                    c cVar = new c();
                    cVar.g(resources, attributeSet, theme, xmlPullParser);
                    dVar.f2841b.add(cVar);
                    if (cVar.getPathName() != null) {
                        gVar.f2873p.put(cVar.getPathName(), cVar);
                    }
                    z8 = false;
                    bVar = cVar;
                } else if ("clip-path".equals(name)) {
                    b bVar2 = new b();
                    bVar2.e(resources, attributeSet, theme, xmlPullParser);
                    dVar.f2841b.add(bVar2);
                    String pathName = bVar2.getPathName();
                    bVar = bVar2;
                    if (pathName != null) {
                        gVar.f2873p.put(bVar2.getPathName(), bVar2);
                        bVar = bVar2;
                    }
                } else if ("group".equals(name)) {
                    d dVar2 = new d();
                    dVar2.c(resources, attributeSet, theme, xmlPullParser);
                    dVar.f2841b.add(dVar2);
                    arrayDeque.push(dVar2);
                    if (dVar2.getGroupName() != null) {
                        gVar.f2873p.put(dVar2.getGroupName(), dVar2);
                    }
                    i8 = hVar.f2874a;
                    i9 = dVar2.f2850k;
                    hVar.f2874a = i9 | i8;
                }
                i8 = hVar.f2874a;
                i9 = bVar.f2856d;
                hVar.f2874a = i9 | i8;
            } else if (eventType == 3 && "group".equals(xmlPullParser.getName())) {
                arrayDeque.pop();
            }
            eventType = xmlPullParser.next();
        }
        if (z8) {
            throw new XmlPullParserException("no path defined");
        }
    }

    private boolean f() {
        return Build.VERSION.SDK_INT >= 17 && isAutoMirrored() && p.a.e(this) == 1;
    }

    private static PorterDuff.Mode g(int i8, PorterDuff.Mode mode) {
        if (i8 == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i8 == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i8 == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i8) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }

    private void i(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme) throws XmlPullParserException {
        h hVar = this.f2819h;
        g gVar = hVar.f2875b;
        hVar.f2877d = g(n.i.g(typedArray, xmlPullParser, "tintMode", 6, -1), PorterDuff.Mode.SRC_IN);
        ColorStateList colorStateListC = n.i.c(typedArray, xmlPullParser, theme, "tint", 1);
        if (colorStateListC != null) {
            hVar.f2876c = colorStateListC;
        }
        hVar.f2878e = n.i.a(typedArray, xmlPullParser, "autoMirrored", 5, hVar.f2878e);
        gVar.f2868k = n.i.f(typedArray, xmlPullParser, "viewportWidth", 7, gVar.f2868k);
        float f8 = n.i.f(typedArray, xmlPullParser, "viewportHeight", 8, gVar.f2869l);
        gVar.f2869l = f8;
        if (gVar.f2868k <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        }
        if (f8 <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
        }
        gVar.f2866i = typedArray.getDimension(3, gVar.f2866i);
        float dimension = typedArray.getDimension(2, gVar.f2867j);
        gVar.f2867j = dimension;
        if (gVar.f2866i <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires width > 0");
        }
        if (dimension <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires height > 0");
        }
        gVar.setAlpha(n.i.f(typedArray, xmlPullParser, "alpha", 4, gVar.getAlpha()));
        String string = typedArray.getString(0);
        if (string != null) {
            gVar.f2871n = string;
            gVar.f2873p.put(string, gVar);
        }
    }

    @Override // androidx.vectordrawable.graphics.drawable.h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void applyTheme(Resources.Theme theme) {
        super.applyTheme(theme);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        Drawable drawable = this.f2817g;
        if (drawable == null) {
            return false;
        }
        p.a.b(drawable);
        return false;
    }

    @Override // androidx.vectordrawable.graphics.drawable.h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void clearColorFilter() {
        super.clearColorFilter();
    }

    Object d(String str) {
        return this.f2819h.f2875b.f2873p.get(str);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable drawable = this.f2817g;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        copyBounds(this.f2827p);
        if (this.f2827p.width() <= 0 || this.f2827p.height() <= 0) {
            return;
        }
        ColorFilter colorFilter = this.f2821j;
        if (colorFilter == null) {
            colorFilter = this.f2820i;
        }
        canvas.getMatrix(this.f2826o);
        this.f2826o.getValues(this.f2825n);
        float fAbs = Math.abs(this.f2825n[0]);
        float fAbs2 = Math.abs(this.f2825n[4]);
        float fAbs3 = Math.abs(this.f2825n[1]);
        float fAbs4 = Math.abs(this.f2825n[3]);
        if (fAbs3 != 0.0f || fAbs4 != 0.0f) {
            fAbs = 1.0f;
            fAbs2 = 1.0f;
        }
        int iMin = Math.min(2048, (int) (this.f2827p.width() * fAbs));
        int iMin2 = Math.min(2048, (int) (this.f2827p.height() * fAbs2));
        if (iMin <= 0 || iMin2 <= 0) {
            return;
        }
        int iSave = canvas.save();
        Rect rect = this.f2827p;
        canvas.translate(rect.left, rect.top);
        if (f()) {
            canvas.translate(this.f2827p.width(), 0.0f);
            canvas.scale(-1.0f, 1.0f);
        }
        this.f2827p.offsetTo(0, 0);
        this.f2819h.c(iMin, iMin2);
        if (!this.f2823l) {
            this.f2819h.j(iMin, iMin2);
        } else if (!this.f2819h.b()) {
            this.f2819h.j(iMin, iMin2);
            this.f2819h.i();
        }
        this.f2819h.d(canvas, colorFilter, this.f2827p);
        canvas.restoreToCount(iSave);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        Drawable drawable = this.f2817g;
        return drawable != null ? p.a.c(drawable) : this.f2819h.f2875b.getRootAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        Drawable drawable = this.f2817g;
        return drawable != null ? drawable.getChangingConfigurations() : super.getChangingConfigurations() | this.f2819h.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        Drawable drawable = this.f2817g;
        return drawable != null ? p.a.d(drawable) : this.f2821j;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        if (this.f2817g != null && Build.VERSION.SDK_INT >= 24) {
            return new C0046i(this.f2817g.getConstantState());
        }
        this.f2819h.f2874a = getChangingConfigurations();
        return this.f2819h;
    }

    @Override // androidx.vectordrawable.graphics.drawable.h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Drawable getCurrent() {
        return super.getCurrent();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        Drawable drawable = this.f2817g;
        return drawable != null ? drawable.getIntrinsicHeight() : (int) this.f2819h.f2875b.f2867j;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        Drawable drawable = this.f2817g;
        return drawable != null ? drawable.getIntrinsicWidth() : (int) this.f2819h.f2875b.f2866i;
    }

    @Override // androidx.vectordrawable.graphics.drawable.h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumHeight() {
        return super.getMinimumHeight();
    }

    @Override // androidx.vectordrawable.graphics.drawable.h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumWidth() {
        return super.getMinimumWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.f2817g;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return -3;
    }

    @Override // androidx.vectordrawable.graphics.drawable.h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean getPadding(Rect rect) {
        return super.getPadding(rect);
    }

    @Override // androidx.vectordrawable.graphics.drawable.h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int[] getState() {
        return super.getState();
    }

    @Override // androidx.vectordrawable.graphics.drawable.h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Region getTransparentRegion() {
        return super.getTransparentRegion();
    }

    void h(boolean z8) {
        this.f2823l = z8;
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        Drawable drawable = this.f2817g;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        Drawable drawable = this.f2817g;
        if (drawable != null) {
            p.a.f(drawable, resources, xmlPullParser, attributeSet, theme);
            return;
        }
        h hVar = this.f2819h;
        hVar.f2875b = new g();
        TypedArray typedArrayK = n.i.k(resources, theme, attributeSet, androidx.vectordrawable.graphics.drawable.a.f2788a);
        i(typedArrayK, xmlPullParser, theme);
        typedArrayK.recycle();
        hVar.f2874a = getChangingConfigurations();
        hVar.f2884k = true;
        e(resources, xmlPullParser, attributeSet, theme);
        this.f2820i = j(this.f2820i, hVar.f2876c, hVar.f2877d);
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        Drawable drawable = this.f2817g;
        if (drawable != null) {
            drawable.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        Drawable drawable = this.f2817g;
        return drawable != null ? p.a.g(drawable) : this.f2819h.f2878e;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        h hVar;
        ColorStateList colorStateList;
        Drawable drawable = this.f2817g;
        return drawable != null ? drawable.isStateful() : super.isStateful() || ((hVar = this.f2819h) != null && (hVar.g() || ((colorStateList = this.f2819h.f2876c) != null && colorStateList.isStateful())));
    }

    PorterDuffColorFilter j(PorterDuffColorFilter porterDuffColorFilter, ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    @Override // androidx.vectordrawable.graphics.drawable.h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void jumpToCurrentState() {
        super.jumpToCurrentState();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        Drawable drawable = this.f2817g;
        if (drawable != null) {
            drawable.mutate();
            return this;
        }
        if (!this.f2822k && super.mutate() == this) {
            this.f2819h = new h(this.f2819h);
            this.f2822k = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        Drawable drawable = this.f2817g;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        PorterDuff.Mode mode;
        Drawable drawable = this.f2817g;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        boolean z8 = false;
        h hVar = this.f2819h;
        ColorStateList colorStateList = hVar.f2876c;
        if (colorStateList != null && (mode = hVar.f2877d) != null) {
            this.f2820i = j(this.f2820i, colorStateList, mode);
            invalidateSelf();
            z8 = true;
        }
        if (!hVar.g() || !hVar.h(iArr)) {
            return z8;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void scheduleSelf(Runnable runnable, long j8) {
        Drawable drawable = this.f2817g;
        if (drawable != null) {
            drawable.scheduleSelf(runnable, j8);
        } else {
            super.scheduleSelf(runnable, j8);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i8) {
        Drawable drawable = this.f2817g;
        if (drawable != null) {
            drawable.setAlpha(i8);
        } else if (this.f2819h.f2875b.getRootAlpha() != i8) {
            this.f2819h.f2875b.setRootAlpha(i8);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z8) {
        Drawable drawable = this.f2817g;
        if (drawable != null) {
            p.a.i(drawable, z8);
        } else {
            this.f2819h.f2878e = z8;
        }
    }

    @Override // androidx.vectordrawable.graphics.drawable.h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setChangingConfigurations(int i8) {
        super.setChangingConfigurations(i8);
    }

    @Override // androidx.vectordrawable.graphics.drawable.h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(int i8, PorterDuff.Mode mode) {
        super.setColorFilter(i8, mode);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f2817g;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.f2821j = colorFilter;
            invalidateSelf();
        }
    }

    @Override // androidx.vectordrawable.graphics.drawable.h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setFilterBitmap(boolean z8) {
        super.setFilterBitmap(z8);
    }

    @Override // androidx.vectordrawable.graphics.drawable.h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspot(float f8, float f9) {
        super.setHotspot(f8, f9);
    }

    @Override // androidx.vectordrawable.graphics.drawable.h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspotBounds(int i8, int i9, int i10, int i11) {
        super.setHotspotBounds(i8, i9, i10, i11);
    }

    @Override // androidx.vectordrawable.graphics.drawable.h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean setState(int[] iArr) {
        return super.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable, p.b
    public void setTint(int i8) {
        Drawable drawable = this.f2817g;
        if (drawable != null) {
            p.a.m(drawable, i8);
        } else {
            setTintList(ColorStateList.valueOf(i8));
        }
    }

    @Override // android.graphics.drawable.Drawable, p.b
    public void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f2817g;
        if (drawable != null) {
            p.a.n(drawable, colorStateList);
            return;
        }
        h hVar = this.f2819h;
        if (hVar.f2876c != colorStateList) {
            hVar.f2876c = colorStateList;
            this.f2820i = j(this.f2820i, colorStateList, hVar.f2877d);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable, p.b
    public void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f2817g;
        if (drawable != null) {
            p.a.o(drawable, mode);
            return;
        }
        h hVar = this.f2819h;
        if (hVar.f2877d != mode) {
            hVar.f2877d = mode;
            this.f2820i = j(this.f2820i, hVar.f2876c, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z8, boolean z9) {
        Drawable drawable = this.f2817g;
        return drawable != null ? drawable.setVisible(z8, z9) : super.setVisible(z8, z9);
    }

    @Override // android.graphics.drawable.Drawable
    public void unscheduleSelf(Runnable runnable) {
        Drawable drawable = this.f2817g;
        if (drawable != null) {
            drawable.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }
}

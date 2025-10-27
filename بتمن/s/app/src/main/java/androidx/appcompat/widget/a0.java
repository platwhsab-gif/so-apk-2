package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.TypedValue;
import android.widget.TextView;
import androidx.appcompat.R;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
class a0 {

    /* renamed from: l, reason: collision with root package name */
    private static final RectF f1277l = new RectF();

    /* renamed from: m, reason: collision with root package name */
    @SuppressLint({"BanConcurrentHashMap"})
    private static ConcurrentHashMap<String, Method> f1278m = new ConcurrentHashMap<>();

    /* renamed from: n, reason: collision with root package name */
    @SuppressLint({"BanConcurrentHashMap"})
    private static ConcurrentHashMap<String, Field> f1279n = new ConcurrentHashMap<>();

    /* renamed from: a, reason: collision with root package name */
    private int f1280a = 0;

    /* renamed from: b, reason: collision with root package name */
    private boolean f1281b = false;

    /* renamed from: c, reason: collision with root package name */
    private float f1282c = -1.0f;

    /* renamed from: d, reason: collision with root package name */
    private float f1283d = -1.0f;

    /* renamed from: e, reason: collision with root package name */
    private float f1284e = -1.0f;

    /* renamed from: f, reason: collision with root package name */
    private int[] f1285f = new int[0];

    /* renamed from: g, reason: collision with root package name */
    private boolean f1286g = false;

    /* renamed from: h, reason: collision with root package name */
    private TextPaint f1287h;

    /* renamed from: i, reason: collision with root package name */
    private final TextView f1288i;

    /* renamed from: j, reason: collision with root package name */
    private final Context f1289j;

    /* renamed from: k, reason: collision with root package name */
    private final c f1290k;

    private static class a extends c {
        a() {
        }

        @Override // androidx.appcompat.widget.a0.c
        void a(StaticLayout.Builder builder, TextView textView) {
            builder.setTextDirection((TextDirectionHeuristic) a0.r(textView, "getTextDirectionHeuristic", TextDirectionHeuristics.FIRSTSTRONG_LTR));
        }
    }

    private static class b extends a {
        b() {
        }

        @Override // androidx.appcompat.widget.a0.a, androidx.appcompat.widget.a0.c
        void a(StaticLayout.Builder builder, TextView textView) {
            builder.setTextDirection(textView.getTextDirectionHeuristic());
        }

        @Override // androidx.appcompat.widget.a0.c
        boolean b(TextView textView) {
            return textView.isHorizontallyScrollable();
        }
    }

    private static class c {
        c() {
        }

        void a(StaticLayout.Builder builder, TextView textView) {
        }

        boolean b(TextView textView) {
            return ((Boolean) a0.r(textView, "getHorizontallyScrolling", Boolean.FALSE)).booleanValue();
        }
    }

    a0(TextView textView) {
        this.f1288i = textView;
        this.f1289j = textView.getContext();
        int i8 = Build.VERSION.SDK_INT;
        this.f1290k = i8 >= 29 ? new b() : i8 >= 23 ? new a() : new c();
    }

    private void A(TypedArray typedArray) {
        int length = typedArray.length();
        int[] iArr = new int[length];
        if (length > 0) {
            for (int i8 = 0; i8 < length; i8++) {
                iArr[i8] = typedArray.getDimensionPixelSize(i8, -1);
            }
            this.f1285f = c(iArr);
            B();
        }
    }

    private boolean B() {
        boolean z8 = this.f1285f.length > 0;
        this.f1286g = z8;
        if (z8) {
            this.f1280a = 1;
            this.f1283d = r0[0];
            this.f1284e = r0[r1 - 1];
            this.f1282c = -1.0f;
        }
        return z8;
    }

    private boolean C(int i8, RectF rectF) {
        CharSequence transformation;
        CharSequence text = this.f1288i.getText();
        TransformationMethod transformationMethod = this.f1288i.getTransformationMethod();
        if (transformationMethod != null && (transformation = transformationMethod.getTransformation(text, this.f1288i)) != null) {
            text = transformation;
        }
        int maxLines = Build.VERSION.SDK_INT >= 16 ? this.f1288i.getMaxLines() : -1;
        q(i8);
        StaticLayout staticLayoutE = e(text, (Layout.Alignment) r(this.f1288i, "getLayoutAlignment", Layout.Alignment.ALIGN_NORMAL), Math.round(rectF.right), maxLines);
        return (maxLines == -1 || (staticLayoutE.getLineCount() <= maxLines && staticLayoutE.getLineEnd(staticLayoutE.getLineCount() - 1) == text.length())) && ((float) staticLayoutE.getHeight()) <= rectF.bottom;
    }

    private boolean D() {
        return !(this.f1288i instanceof k);
    }

    private void E(float f8, float f9, float f10) throws IllegalArgumentException {
        if (f8 <= 0.0f) {
            throw new IllegalArgumentException("Minimum auto-size text size (" + f8 + "px) is less or equal to (0px)");
        }
        if (f9 <= f8) {
            throw new IllegalArgumentException("Maximum auto-size text size (" + f9 + "px) is less or equal to minimum auto-size text size (" + f8 + "px)");
        }
        if (f10 <= 0.0f) {
            throw new IllegalArgumentException("The auto-size step granularity (" + f10 + "px) is less or equal to (0px)");
        }
        this.f1280a = 1;
        this.f1283d = f8;
        this.f1284e = f9;
        this.f1282c = f10;
        this.f1286g = false;
    }

    private static <T> T a(Object obj, String str, T t8) {
        try {
            Field fieldO = o(str);
            return fieldO == null ? t8 : (T) fieldO.get(obj);
        } catch (IllegalAccessException e8) {
            Log.w("ACTVAutoSizeHelper", "Failed to access TextView#" + str + " member", e8);
            return t8;
        }
    }

    private int[] c(int[] iArr) {
        int length = iArr.length;
        if (length == 0) {
            return iArr;
        }
        Arrays.sort(iArr);
        ArrayList arrayList = new ArrayList();
        for (int i8 : iArr) {
            if (i8 > 0 && Collections.binarySearch(arrayList, Integer.valueOf(i8)) < 0) {
                arrayList.add(Integer.valueOf(i8));
            }
        }
        if (length == arrayList.size()) {
            return iArr;
        }
        int size = arrayList.size();
        int[] iArr2 = new int[size];
        for (int i9 = 0; i9 < size; i9++) {
            iArr2[i9] = ((Integer) arrayList.get(i9)).intValue();
        }
        return iArr2;
    }

    private void d() {
        this.f1280a = 0;
        this.f1283d = -1.0f;
        this.f1284e = -1.0f;
        this.f1282c = -1.0f;
        this.f1285f = new int[0];
        this.f1281b = false;
    }

    private StaticLayout f(CharSequence charSequence, Layout.Alignment alignment, int i8, int i9) {
        StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), this.f1287h, i8);
        StaticLayout.Builder hyphenationFrequency = builderObtain.setAlignment(alignment).setLineSpacing(this.f1288i.getLineSpacingExtra(), this.f1288i.getLineSpacingMultiplier()).setIncludePad(this.f1288i.getIncludeFontPadding()).setBreakStrategy(this.f1288i.getBreakStrategy()).setHyphenationFrequency(this.f1288i.getHyphenationFrequency());
        if (i9 == -1) {
            i9 = Integer.MAX_VALUE;
        }
        hyphenationFrequency.setMaxLines(i9);
        try {
            this.f1290k.a(builderObtain, this.f1288i);
        } catch (ClassCastException unused) {
            Log.w("ACTVAutoSizeHelper", "Failed to obtain TextDirectionHeuristic, auto size may be incorrect");
        }
        return builderObtain.build();
    }

    private StaticLayout g(CharSequence charSequence, Layout.Alignment alignment, int i8) {
        return new StaticLayout(charSequence, this.f1287h, i8, alignment, ((Float) a(this.f1288i, "mSpacingMult", Float.valueOf(1.0f))).floatValue(), ((Float) a(this.f1288i, "mSpacingAdd", Float.valueOf(0.0f))).floatValue(), ((Boolean) a(this.f1288i, "mIncludePad", Boolean.TRUE)).booleanValue());
    }

    private StaticLayout h(CharSequence charSequence, Layout.Alignment alignment, int i8) {
        return new StaticLayout(charSequence, this.f1287h, i8, alignment, this.f1288i.getLineSpacingMultiplier(), this.f1288i.getLineSpacingExtra(), this.f1288i.getIncludeFontPadding());
    }

    private int i(RectF rectF) {
        int length = this.f1285f.length;
        if (length == 0) {
            throw new IllegalStateException("No available text sizes to choose from.");
        }
        int i8 = length - 1;
        int i9 = 1;
        int i10 = 0;
        while (i9 <= i8) {
            int i11 = (i9 + i8) / 2;
            if (C(this.f1285f[i11], rectF)) {
                int i12 = i11 + 1;
                i10 = i9;
                i9 = i12;
            } else {
                i10 = i11 - 1;
                i8 = i10;
            }
        }
        return this.f1285f[i10];
    }

    private static Field o(String str) {
        try {
            Field declaredField = f1279n.get(str);
            if (declaredField == null && (declaredField = TextView.class.getDeclaredField(str)) != null) {
                declaredField.setAccessible(true);
                f1279n.put(str, declaredField);
            }
            return declaredField;
        } catch (NoSuchFieldException e8) {
            Log.w("ACTVAutoSizeHelper", "Failed to access TextView#" + str + " member", e8);
            return null;
        }
    }

    private static Method p(String str) {
        try {
            Method declaredMethod = f1278m.get(str);
            if (declaredMethod == null && (declaredMethod = TextView.class.getDeclaredMethod(str, new Class[0])) != null) {
                declaredMethod.setAccessible(true);
                f1278m.put(str, declaredMethod);
            }
            return declaredMethod;
        } catch (Exception e8) {
            Log.w("ACTVAutoSizeHelper", "Failed to retrieve TextView#" + str + "() method", e8);
            return null;
        }
    }

    static <T> T r(Object obj, String str, T t8) {
        try {
            return (T) p(str).invoke(obj, new Object[0]);
        } catch (Exception e8) {
            Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#" + str + "() method", e8);
            return t8;
        }
    }

    private void x(float f8) {
        if (f8 != this.f1288i.getPaint().getTextSize()) {
            this.f1288i.getPaint().setTextSize(f8);
            boolean zIsInLayout = Build.VERSION.SDK_INT >= 18 ? this.f1288i.isInLayout() : false;
            if (this.f1288i.getLayout() != null) {
                this.f1281b = false;
                try {
                    Method methodP = p("nullLayouts");
                    if (methodP != null) {
                        methodP.invoke(this.f1288i, new Object[0]);
                    }
                } catch (Exception e8) {
                    Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#nullLayouts() method", e8);
                }
                if (zIsInLayout) {
                    this.f1288i.forceLayout();
                } else {
                    this.f1288i.requestLayout();
                }
                this.f1288i.invalidate();
            }
        }
    }

    private boolean z() {
        if (D() && this.f1280a == 1) {
            if (!this.f1286g || this.f1285f.length == 0) {
                int iFloor = ((int) Math.floor((this.f1284e - this.f1283d) / this.f1282c)) + 1;
                int[] iArr = new int[iFloor];
                for (int i8 = 0; i8 < iFloor; i8++) {
                    iArr[i8] = Math.round(this.f1283d + (i8 * this.f1282c));
                }
                this.f1285f = c(iArr);
            }
            this.f1281b = true;
        } else {
            this.f1281b = false;
        }
        return this.f1281b;
    }

    void b() {
        if (s()) {
            if (this.f1281b) {
                if (this.f1288i.getMeasuredHeight() <= 0 || this.f1288i.getMeasuredWidth() <= 0) {
                    return;
                }
                int measuredWidth = this.f1290k.b(this.f1288i) ? 1048576 : (this.f1288i.getMeasuredWidth() - this.f1288i.getTotalPaddingLeft()) - this.f1288i.getTotalPaddingRight();
                int height = (this.f1288i.getHeight() - this.f1288i.getCompoundPaddingBottom()) - this.f1288i.getCompoundPaddingTop();
                if (measuredWidth <= 0 || height <= 0) {
                    return;
                }
                RectF rectF = f1277l;
                synchronized (rectF) {
                    rectF.setEmpty();
                    rectF.right = measuredWidth;
                    rectF.bottom = height;
                    float fI = i(rectF);
                    if (fI != this.f1288i.getTextSize()) {
                        y(0, fI);
                    }
                }
            }
            this.f1281b = true;
        }
    }

    StaticLayout e(CharSequence charSequence, Layout.Alignment alignment, int i8, int i9) {
        int i10 = Build.VERSION.SDK_INT;
        return i10 >= 23 ? f(charSequence, alignment, i8, i9) : i10 >= 16 ? h(charSequence, alignment, i8) : g(charSequence, alignment, i8);
    }

    int j() {
        return Math.round(this.f1284e);
    }

    int k() {
        return Math.round(this.f1283d);
    }

    int l() {
        return Math.round(this.f1282c);
    }

    int[] m() {
        return this.f1285f;
    }

    int n() {
        return this.f1280a;
    }

    void q(int i8) {
        TextPaint textPaint = this.f1287h;
        if (textPaint == null) {
            this.f1287h = new TextPaint();
        } else {
            textPaint.reset();
        }
        this.f1287h.set(this.f1288i.getPaint());
        this.f1287h.setTextSize(i8);
    }

    boolean s() {
        return D() && this.f1280a != 0;
    }

    void t(AttributeSet attributeSet, int i8) {
        int resourceId;
        Context context = this.f1289j;
        int[] iArr = R.styleable.AppCompatTextView;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i8, 0);
        TextView textView = this.f1288i;
        androidx.core.view.v.R(textView, textView.getContext(), iArr, attributeSet, typedArrayObtainStyledAttributes, i8, 0);
        int i9 = R.styleable.AppCompatTextView_autoSizeTextType;
        if (typedArrayObtainStyledAttributes.hasValue(i9)) {
            this.f1280a = typedArrayObtainStyledAttributes.getInt(i9, 0);
        }
        int i10 = R.styleable.AppCompatTextView_autoSizeStepGranularity;
        float dimension = typedArrayObtainStyledAttributes.hasValue(i10) ? typedArrayObtainStyledAttributes.getDimension(i10, -1.0f) : -1.0f;
        int i11 = R.styleable.AppCompatTextView_autoSizeMinTextSize;
        float dimension2 = typedArrayObtainStyledAttributes.hasValue(i11) ? typedArrayObtainStyledAttributes.getDimension(i11, -1.0f) : -1.0f;
        int i12 = R.styleable.AppCompatTextView_autoSizeMaxTextSize;
        float dimension3 = typedArrayObtainStyledAttributes.hasValue(i12) ? typedArrayObtainStyledAttributes.getDimension(i12, -1.0f) : -1.0f;
        int i13 = R.styleable.AppCompatTextView_autoSizePresetSizes;
        if (typedArrayObtainStyledAttributes.hasValue(i13) && (resourceId = typedArrayObtainStyledAttributes.getResourceId(i13, 0)) > 0) {
            TypedArray typedArrayObtainTypedArray = typedArrayObtainStyledAttributes.getResources().obtainTypedArray(resourceId);
            A(typedArrayObtainTypedArray);
            typedArrayObtainTypedArray.recycle();
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!D()) {
            this.f1280a = 0;
            return;
        }
        if (this.f1280a == 1) {
            if (!this.f1286g) {
                DisplayMetrics displayMetrics = this.f1289j.getResources().getDisplayMetrics();
                if (dimension2 == -1.0f) {
                    dimension2 = TypedValue.applyDimension(2, 12.0f, displayMetrics);
                }
                if (dimension3 == -1.0f) {
                    dimension3 = TypedValue.applyDimension(2, 112.0f, displayMetrics);
                }
                if (dimension == -1.0f) {
                    dimension = 1.0f;
                }
                E(dimension2, dimension3, dimension);
            }
            z();
        }
    }

    void u(int i8, int i9, int i10, int i11) throws IllegalArgumentException {
        if (D()) {
            DisplayMetrics displayMetrics = this.f1289j.getResources().getDisplayMetrics();
            E(TypedValue.applyDimension(i11, i8, displayMetrics), TypedValue.applyDimension(i11, i9, displayMetrics), TypedValue.applyDimension(i11, i10, displayMetrics));
            if (z()) {
                b();
            }
        }
    }

    void v(int[] iArr, int i8) throws IllegalArgumentException {
        if (D()) {
            int length = iArr.length;
            if (length > 0) {
                int[] iArrCopyOf = new int[length];
                if (i8 == 0) {
                    iArrCopyOf = Arrays.copyOf(iArr, length);
                } else {
                    DisplayMetrics displayMetrics = this.f1289j.getResources().getDisplayMetrics();
                    for (int i9 = 0; i9 < length; i9++) {
                        iArrCopyOf[i9] = Math.round(TypedValue.applyDimension(i8, iArr[i9], displayMetrics));
                    }
                }
                this.f1285f = c(iArrCopyOf);
                if (!B()) {
                    throw new IllegalArgumentException("None of the preset sizes is valid: " + Arrays.toString(iArr));
                }
            } else {
                this.f1286g = false;
            }
            if (z()) {
                b();
            }
        }
    }

    void w(int i8) {
        if (D()) {
            if (i8 == 0) {
                d();
                return;
            }
            if (i8 != 1) {
                throw new IllegalArgumentException("Unknown auto-size text type: " + i8);
            }
            DisplayMetrics displayMetrics = this.f1289j.getResources().getDisplayMetrics();
            E(TypedValue.applyDimension(2, 12.0f, displayMetrics), TypedValue.applyDimension(2, 112.0f, displayMetrics), 1.0f);
            if (z()) {
                b();
            }
        }
    }

    void y(int i8, float f8) {
        Context context = this.f1289j;
        x(TypedValue.applyDimension(i8, f8, (context == null ? Resources.getSystem() : context.getResources()).getDisplayMetrics()));
    }
}

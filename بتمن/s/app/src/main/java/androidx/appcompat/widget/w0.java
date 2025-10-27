package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import n.h;

/* loaded from: classes.dex */
public class w0 {

    /* renamed from: a, reason: collision with root package name */
    private final Context f1535a;

    /* renamed from: b, reason: collision with root package name */
    private final TypedArray f1536b;

    /* renamed from: c, reason: collision with root package name */
    private TypedValue f1537c;

    private w0(Context context, TypedArray typedArray) {
        this.f1535a = context;
        this.f1536b = typedArray;
    }

    public static w0 s(Context context, int i8, int[] iArr) {
        return new w0(context, context.obtainStyledAttributes(i8, iArr));
    }

    public static w0 t(Context context, AttributeSet attributeSet, int[] iArr) {
        return new w0(context, context.obtainStyledAttributes(attributeSet, iArr));
    }

    public static w0 u(Context context, AttributeSet attributeSet, int[] iArr, int i8, int i9) {
        return new w0(context, context.obtainStyledAttributes(attributeSet, iArr, i8, i9));
    }

    public boolean a(int i8, boolean z8) {
        return this.f1536b.getBoolean(i8, z8);
    }

    public int b(int i8, int i9) {
        return this.f1536b.getColor(i8, i9);
    }

    public ColorStateList c(int i8) {
        int resourceId;
        ColorStateList colorStateListC;
        return (!this.f1536b.hasValue(i8) || (resourceId = this.f1536b.getResourceId(i8, 0)) == 0 || (colorStateListC = e.a.c(this.f1535a, resourceId)) == null) ? this.f1536b.getColorStateList(i8) : colorStateListC;
    }

    public int d(int i8, int i9) {
        return this.f1536b.getDimensionPixelOffset(i8, i9);
    }

    public int e(int i8, int i9) {
        return this.f1536b.getDimensionPixelSize(i8, i9);
    }

    public Drawable f(int i8) {
        int resourceId;
        return (!this.f1536b.hasValue(i8) || (resourceId = this.f1536b.getResourceId(i8, 0)) == 0) ? this.f1536b.getDrawable(i8) : e.a.d(this.f1535a, resourceId);
    }

    public Drawable g(int i8) {
        int resourceId;
        if (!this.f1536b.hasValue(i8) || (resourceId = this.f1536b.getResourceId(i8, 0)) == 0) {
            return null;
        }
        return j.b().d(this.f1535a, resourceId, true);
    }

    public float h(int i8, float f8) {
        return this.f1536b.getFloat(i8, f8);
    }

    public Typeface i(int i8, int i9, h.d dVar) {
        int resourceId = this.f1536b.getResourceId(i8, 0);
        if (resourceId == 0) {
            return null;
        }
        if (this.f1537c == null) {
            this.f1537c = new TypedValue();
        }
        return n.h.e(this.f1535a, resourceId, this.f1537c, i9, dVar);
    }

    public int j(int i8, int i9) {
        return this.f1536b.getInt(i8, i9);
    }

    public int k(int i8, int i9) {
        return this.f1536b.getInteger(i8, i9);
    }

    public int l(int i8, int i9) {
        return this.f1536b.getLayoutDimension(i8, i9);
    }

    public int m(int i8, int i9) {
        return this.f1536b.getResourceId(i8, i9);
    }

    public String n(int i8) {
        return this.f1536b.getString(i8);
    }

    public CharSequence o(int i8) {
        return this.f1536b.getText(i8);
    }

    public CharSequence[] p(int i8) {
        return this.f1536b.getTextArray(i8);
    }

    public TypedArray q() {
        return this.f1536b;
    }

    public boolean r(int i8) {
        return this.f1536b.hasValue(i8);
    }

    public void v() {
        this.f1536b.recycle();
    }
}

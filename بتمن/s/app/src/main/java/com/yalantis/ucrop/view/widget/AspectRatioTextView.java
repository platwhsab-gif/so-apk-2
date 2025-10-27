package com.yalantis.ucrop.view.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import androidx.appcompat.widget.z;
import androidx.core.content.a;
import com.yalantis.ucrop.R;
import com.yalantis.ucrop.model.AspectRatio;
import java.util.Locale;

/* loaded from: classes.dex */
public class AspectRatioTextView extends z {

    /* renamed from: l, reason: collision with root package name */
    private final float f11085l;

    /* renamed from: m, reason: collision with root package name */
    private final Rect f11086m;

    /* renamed from: n, reason: collision with root package name */
    private Paint f11087n;

    /* renamed from: o, reason: collision with root package name */
    private int f11088o;

    /* renamed from: p, reason: collision with root package name */
    private float f11089p;

    /* renamed from: q, reason: collision with root package name */
    private String f11090q;

    /* renamed from: r, reason: collision with root package name */
    private float f11091r;

    /* renamed from: s, reason: collision with root package name */
    private float f11092s;

    public AspectRatioTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AspectRatioTextView(Context context, AttributeSet attributeSet, int i8) {
        super(context, attributeSet, i8);
        this.f11085l = 1.5f;
        this.f11086m = new Rect();
        h(context.obtainStyledAttributes(attributeSet, R.styleable.ucrop_AspectRatioTextView));
    }

    private void f(int i8) {
        Paint paint = this.f11087n;
        if (paint != null) {
            paint.setColor(i8);
        }
        setTextColor(new ColorStateList(new int[][]{new int[]{android.R.attr.state_selected}, new int[]{0}}, new int[]{i8, a.c(getContext(), R.color.ucrop_color_widget)}));
    }

    private void h(TypedArray typedArray) {
        setGravity(1);
        this.f11090q = typedArray.getString(R.styleable.ucrop_AspectRatioTextView_ucrop_artv_ratio_title);
        this.f11091r = typedArray.getFloat(R.styleable.ucrop_AspectRatioTextView_ucrop_artv_ratio_x, 0.0f);
        float f8 = typedArray.getFloat(R.styleable.ucrop_AspectRatioTextView_ucrop_artv_ratio_y, 0.0f);
        this.f11092s = f8;
        float f9 = this.f11091r;
        if (f9 == 0.0f || f8 == 0.0f) {
            this.f11089p = 0.0f;
        } else {
            this.f11089p = f9 / f8;
        }
        this.f11088o = getContext().getResources().getDimensionPixelSize(R.dimen.ucrop_size_dot_scale_text_view);
        Paint paint = new Paint(1);
        this.f11087n = paint;
        paint.setStyle(Paint.Style.FILL);
        i();
        f(getResources().getColor(R.color.ucrop_color_widget_active));
        typedArray.recycle();
    }

    private void i() {
        setText(!TextUtils.isEmpty(this.f11090q) ? this.f11090q : String.format(Locale.US, "%d:%d", Integer.valueOf((int) this.f11091r), Integer.valueOf((int) this.f11092s)));
    }

    private void j() {
        if (this.f11089p != 0.0f) {
            float f8 = this.f11091r;
            float f9 = this.f11092s;
            this.f11091r = f9;
            this.f11092s = f8;
            this.f11089p = f9 / f8;
        }
    }

    public float g(boolean z8) {
        if (z8) {
            j();
            i();
        }
        return this.f11089p;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (isSelected()) {
            canvas.getClipBounds(this.f11086m);
            Rect rect = this.f11086m;
            float f8 = (rect.right - rect.left) / 2.0f;
            float f9 = rect.bottom - (rect.top / 2.0f);
            int i8 = this.f11088o;
            canvas.drawCircle(f8, f9 - (i8 * 1.5f), i8 / 2.0f, this.f11087n);
        }
    }

    public void setActiveColor(int i8) {
        f(i8);
        invalidate();
    }

    public void setAspectRatio(AspectRatio aspectRatio) {
        this.f11090q = aspectRatio.a();
        this.f11091r = aspectRatio.b();
        float fC = aspectRatio.c();
        this.f11092s = fC;
        float f8 = this.f11091r;
        if (f8 == 0.0f || fC == 0.0f) {
            this.f11089p = 0.0f;
        } else {
            this.f11089p = f8 / fC;
        }
        i();
    }
}

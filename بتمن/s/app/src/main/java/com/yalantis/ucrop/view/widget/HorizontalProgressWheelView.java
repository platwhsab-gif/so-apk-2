package com.yalantis.ucrop.view.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.yalantis.ucrop.R;

/* loaded from: classes.dex */
public class HorizontalProgressWheelView extends View {

    /* renamed from: g, reason: collision with root package name */
    private final Rect f11093g;

    /* renamed from: h, reason: collision with root package name */
    private a f11094h;

    /* renamed from: i, reason: collision with root package name */
    private float f11095i;

    /* renamed from: j, reason: collision with root package name */
    private Paint f11096j;

    /* renamed from: k, reason: collision with root package name */
    private Paint f11097k;

    /* renamed from: l, reason: collision with root package name */
    private int f11098l;

    /* renamed from: m, reason: collision with root package name */
    private int f11099m;

    /* renamed from: n, reason: collision with root package name */
    private int f11100n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f11101o;

    /* renamed from: p, reason: collision with root package name */
    private float f11102p;

    /* renamed from: q, reason: collision with root package name */
    private int f11103q;

    public interface a {
        void a();

        void b(float f8, float f9);

        void c();
    }

    public HorizontalProgressWheelView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public HorizontalProgressWheelView(Context context, AttributeSet attributeSet, int i8) {
        super(context, attributeSet, i8);
        this.f11093g = new Rect();
        a();
    }

    private void a() {
        this.f11103q = androidx.core.content.a.c(getContext(), R.color.ucrop_color_widget_rotate_mid_line);
        this.f11098l = getContext().getResources().getDimensionPixelSize(R.dimen.ucrop_width_horizontal_wheel_progress_line);
        this.f11099m = getContext().getResources().getDimensionPixelSize(R.dimen.ucrop_height_horizontal_wheel_progress_line);
        this.f11100n = getContext().getResources().getDimensionPixelSize(R.dimen.ucrop_margin_horizontal_wheel_progress_line);
        Paint paint = new Paint(1);
        this.f11096j = paint;
        paint.setStyle(Paint.Style.STROKE);
        this.f11096j.setStrokeWidth(this.f11098l);
        this.f11096j.setColor(getResources().getColor(R.color.ucrop_color_progress_wheel_line));
        Paint paint2 = new Paint(this.f11096j);
        this.f11097k = paint2;
        paint2.setColor(this.f11103q);
        this.f11097k.setStrokeCap(Paint.Cap.ROUND);
        this.f11097k.setStrokeWidth(getContext().getResources().getDimensionPixelSize(R.dimen.ucrop_width_middle_wheel_progress_line));
    }

    private void b(MotionEvent motionEvent, float f8) {
        this.f11102p -= f8;
        postInvalidate();
        this.f11095i = motionEvent.getX();
        a aVar = this.f11094h;
        if (aVar != null) {
            aVar.b(-f8, this.f11102p);
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        Paint paint;
        float f8;
        super.onDraw(canvas);
        canvas.getClipBounds(this.f11093g);
        int iWidth = this.f11093g.width() / (this.f11098l + this.f11100n);
        float f9 = this.f11102p % (r2 + r1);
        for (int i8 = 0; i8 < iWidth; i8++) {
            int i9 = iWidth / 4;
            if (i8 < i9) {
                paint = this.f11096j;
                f8 = i8;
            } else if (i8 > (iWidth * 3) / 4) {
                paint = this.f11096j;
                f8 = iWidth - i8;
            } else {
                this.f11096j.setAlpha(255);
                float f10 = -f9;
                Rect rect = this.f11093g;
                float f11 = rect.left + f10 + ((this.f11098l + this.f11100n) * i8);
                float fCenterY = rect.centerY() - (this.f11099m / 4.0f);
                Rect rect2 = this.f11093g;
                canvas.drawLine(f11, fCenterY, f10 + rect2.left + ((this.f11098l + this.f11100n) * i8), rect2.centerY() + (this.f11099m / 4.0f), this.f11096j);
            }
            paint.setAlpha((int) ((f8 / i9) * 255.0f));
            float f102 = -f9;
            Rect rect3 = this.f11093g;
            float f112 = rect3.left + f102 + ((this.f11098l + this.f11100n) * i8);
            float fCenterY2 = rect3.centerY() - (this.f11099m / 4.0f);
            Rect rect22 = this.f11093g;
            canvas.drawLine(f112, fCenterY2, f102 + rect22.left + ((this.f11098l + this.f11100n) * i8), rect22.centerY() + (this.f11099m / 4.0f), this.f11096j);
        }
        canvas.drawLine(this.f11093g.centerX(), this.f11093g.centerY() - (this.f11099m / 2.0f), this.f11093g.centerX(), (this.f11099m / 2.0f) + this.f11093g.centerY(), this.f11097k);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f11095i = motionEvent.getX();
        } else if (action == 1) {
            a aVar = this.f11094h;
            if (aVar != null) {
                this.f11101o = false;
                aVar.a();
            }
        } else if (action == 2) {
            float x8 = motionEvent.getX() - this.f11095i;
            if (x8 != 0.0f) {
                if (!this.f11101o) {
                    this.f11101o = true;
                    a aVar2 = this.f11094h;
                    if (aVar2 != null) {
                        aVar2.c();
                    }
                }
                b(motionEvent, x8);
            }
        }
        return true;
    }

    public void setMiddleLineColor(int i8) {
        this.f11103q = i8;
        this.f11097k.setColor(i8);
        invalidate();
    }

    public void setScrollingListener(a aVar) {
        this.f11094h = aVar;
    }
}

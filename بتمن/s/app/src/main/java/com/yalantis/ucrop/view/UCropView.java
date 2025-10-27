package com.yalantis.ucrop.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.yalantis.ucrop.R;
import p4.c;
import p4.d;

/* loaded from: classes.dex */
public class UCropView extends FrameLayout {

    /* renamed from: g, reason: collision with root package name */
    private GestureCropImageView f11045g;

    /* renamed from: h, reason: collision with root package name */
    private final OverlayView f11046h;

    class a implements c {
        a() {
        }

        @Override // p4.c
        public void a(float f8) {
            UCropView.this.f11046h.setTargetAspectRatio(f8);
        }
    }

    class b implements d {
        b() {
        }

        @Override // p4.d
        public void a(RectF rectF) {
            UCropView.this.f11045g.setCropRect(rectF);
        }
    }

    public UCropView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public UCropView(Context context, AttributeSet attributeSet, int i8) {
        super(context, attributeSet, i8);
        LayoutInflater.from(context).inflate(R.layout.ucrop_view, (ViewGroup) this, true);
        this.f11045g = (GestureCropImageView) findViewById(R.id.image_view_crop);
        OverlayView overlayView = (OverlayView) findViewById(R.id.view_overlay);
        this.f11046h = overlayView;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ucrop_UCropView);
        overlayView.g(typedArrayObtainStyledAttributes);
        this.f11045g.A(typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
        c();
    }

    private void c() {
        this.f11045g.setCropBoundsChangeListener(new a());
        this.f11046h.setOverlayViewChangeListener(new b());
    }

    public GestureCropImageView getCropImageView() {
        return this.f11045g;
    }

    public OverlayView getOverlayView() {
        return this.f11046h;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }
}

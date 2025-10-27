package com.yalantis.ucrop.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import s4.h;

/* loaded from: classes.dex */
public class GestureCropImageView extends com.yalantis.ucrop.view.a {
    private ScaleGestureDetector L;
    private h M;
    private GestureDetector N;
    private float O;
    private float P;
    private boolean Q;
    private boolean R;
    private int S;

    private class b extends GestureDetector.SimpleOnGestureListener {
        private b() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            GestureCropImageView gestureCropImageView = GestureCropImageView.this;
            gestureCropImageView.D(gestureCropImageView.getDoubleTapTargetScale(), motionEvent.getX(), motionEvent.getY(), 200L);
            return super.onDoubleTap(motionEvent);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f8, float f9) {
            GestureCropImageView.this.o(-f8, -f9);
            return true;
        }
    }

    private class c extends h.b {
        private c() {
        }

        @Override // s4.h.a
        public boolean a(h hVar) {
            GestureCropImageView.this.m(hVar.c(), GestureCropImageView.this.O, GestureCropImageView.this.P);
            return true;
        }
    }

    private class d extends ScaleGestureDetector.SimpleOnScaleGestureListener {
        private d() {
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
            GestureCropImageView.this.n(scaleGestureDetector.getScaleFactor(), GestureCropImageView.this.O, GestureCropImageView.this.P);
            return true;
        }
    }

    public GestureCropImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public GestureCropImageView(Context context, AttributeSet attributeSet, int i8) {
        super(context, attributeSet, i8);
        this.Q = true;
        this.R = true;
        this.S = 5;
    }

    private void K() {
        this.N = new GestureDetector(getContext(), new b(), null, true);
        this.L = new ScaleGestureDetector(getContext(), new d());
        this.M = new h(new c());
    }

    public int getDoubleTapScaleSteps() {
        return this.S;
    }

    protected float getDoubleTapTargetScale() {
        return getCurrentScale() * ((float) Math.pow(getMaxScale() / getMinScale(), 1.0f / this.S));
    }

    @Override // com.yalantis.ucrop.view.b
    protected void k() {
        super.k();
        K();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if ((motionEvent.getAction() & 255) == 0) {
            v();
        }
        if (motionEvent.getPointerCount() > 1) {
            this.O = (motionEvent.getX(0) + motionEvent.getX(1)) / 2.0f;
            this.P = (motionEvent.getY(0) + motionEvent.getY(1)) / 2.0f;
        }
        this.N.onTouchEvent(motionEvent);
        if (this.R) {
            this.L.onTouchEvent(motionEvent);
        }
        if (this.Q) {
            this.M.d(motionEvent);
        }
        if ((motionEvent.getAction() & 255) == 1) {
            B();
        }
        return true;
    }

    public void setDoubleTapScaleSteps(int i8) {
        this.S = i8;
    }

    public void setRotateEnabled(boolean z8) {
        this.Q = z8;
    }

    public void setScaleEnabled(boolean z8) {
        this.R = z8;
    }
}

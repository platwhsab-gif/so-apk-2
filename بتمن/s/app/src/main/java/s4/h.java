package s4;

import android.view.MotionEvent;

/* loaded from: classes.dex */
public class h {

    /* renamed from: a, reason: collision with root package name */
    private float f16464a;

    /* renamed from: b, reason: collision with root package name */
    private float f16465b;

    /* renamed from: c, reason: collision with root package name */
    private float f16466c;

    /* renamed from: d, reason: collision with root package name */
    private float f16467d;

    /* renamed from: e, reason: collision with root package name */
    private int f16468e = -1;

    /* renamed from: f, reason: collision with root package name */
    private int f16469f = -1;

    /* renamed from: g, reason: collision with root package name */
    private float f16470g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f16471h;

    /* renamed from: i, reason: collision with root package name */
    private a f16472i;

    public interface a {
        boolean a(h hVar);
    }

    public static class b implements a {
    }

    public h(a aVar) {
        this.f16472i = aVar;
    }

    private float a(float f8, float f9, float f10, float f11, float f12, float f13, float f14, float f15) {
        return b((float) Math.toDegrees((float) Math.atan2(f9 - f11, f8 - f10)), (float) Math.toDegrees((float) Math.atan2(f13 - f15, f12 - f14)));
    }

    private float b(float f8, float f9) {
        float f10;
        float f11 = (f9 % 360.0f) - (f8 % 360.0f);
        this.f16470g = f11;
        if (f11 >= -180.0f) {
            if (f11 > 180.0f) {
                f10 = f11 - 360.0f;
            }
            return this.f16470g;
        }
        f10 = f11 + 360.0f;
        this.f16470g = f10;
        return this.f16470g;
    }

    public float c() {
        return this.f16470g;
    }

    public boolean d(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                this.f16468e = -1;
            } else if (actionMasked != 2) {
                if (actionMasked == 5) {
                    this.f16464a = motionEvent.getX();
                    this.f16465b = motionEvent.getY();
                    this.f16469f = motionEvent.findPointerIndex(motionEvent.getPointerId(motionEvent.getActionIndex()));
                } else if (actionMasked == 6) {
                    this.f16469f = -1;
                }
            } else if (this.f16468e != -1 && this.f16469f != -1 && motionEvent.getPointerCount() > this.f16469f) {
                float x8 = motionEvent.getX(this.f16468e);
                float y8 = motionEvent.getY(this.f16468e);
                float x9 = motionEvent.getX(this.f16469f);
                float y9 = motionEvent.getY(this.f16469f);
                if (this.f16471h) {
                    this.f16470g = 0.0f;
                    this.f16471h = false;
                } else {
                    a(this.f16464a, this.f16465b, this.f16466c, this.f16467d, x9, y9, x8, y8);
                }
                a aVar = this.f16472i;
                if (aVar != null) {
                    aVar.a(this);
                }
                this.f16464a = x9;
                this.f16465b = y9;
                this.f16466c = x8;
                this.f16467d = y8;
            }
            return true;
        }
        this.f16466c = motionEvent.getX();
        this.f16467d = motionEvent.getY();
        this.f16468e = motionEvent.findPointerIndex(motionEvent.getPointerId(0));
        this.f16470g = 0.0f;
        this.f16471h = true;
        return true;
    }
}

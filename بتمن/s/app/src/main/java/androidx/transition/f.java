package androidx.transition;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.util.Property;

/* loaded from: classes.dex */
class f<T> extends Property<T, Float> {

    /* renamed from: a, reason: collision with root package name */
    private final Property<T, PointF> f2691a;

    /* renamed from: b, reason: collision with root package name */
    private final PathMeasure f2692b;

    /* renamed from: c, reason: collision with root package name */
    private final float f2693c;

    /* renamed from: d, reason: collision with root package name */
    private final float[] f2694d;

    /* renamed from: e, reason: collision with root package name */
    private final PointF f2695e;

    /* renamed from: f, reason: collision with root package name */
    private float f2696f;

    f(Property<T, PointF> property, Path path) {
        super(Float.class, property.getName());
        this.f2694d = new float[2];
        this.f2695e = new PointF();
        this.f2691a = property;
        PathMeasure pathMeasure = new PathMeasure(path, false);
        this.f2692b = pathMeasure;
        this.f2693c = pathMeasure.getLength();
    }

    @Override // android.util.Property
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Float get(T t8) {
        return Float.valueOf(this.f2696f);
    }

    @Override // android.util.Property
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void set(T t8, Float f8) {
        this.f2696f = f8.floatValue();
        this.f2692b.getPosTan(this.f2693c * f8.floatValue(), this.f2694d, null);
        PointF pointF = this.f2695e;
        float[] fArr = this.f2694d;
        pointF.x = fArr[0];
        pointF.y = fArr[1];
        this.f2691a.set(t8, pointF);
    }
}

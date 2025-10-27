package ir.tapsell.sdk.advertiser.views;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import ir.tapsell.sdk.NoProguard;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public class DilatingDotsProgressBar extends View implements NoProguard {
    private static final int MIN_DELAY = 500;
    private static final int MIN_SHOW_TIME = 500;
    public static final double START_DELAY_FACTOR = 0.35d;
    public static final String TAG = DilatingDotsProgressBar.class.getSimpleName();
    private boolean animateColors;
    private int animationDuration;
    private final List<Animator> animations;
    private final Runnable delayedHide;
    private final Runnable delayedShow;
    private boolean dismissed;
    private int dotColor;
    private int dotEndColor;
    private float dotMaxRadius;
    private float dotRadius;
    private float dotScaleMultiplier;
    private ArrayList<DilatingDotDrawable> drawables;
    private float horizontalSpacing;
    private boolean isRunning;
    private int numberDots;
    private boolean shouldAnimate;
    private long startTime;
    private int widthBetweenDotCenters;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (DilatingDotsProgressBar.this.dismissed) {
                return;
            }
            DilatingDotsProgressBar.this.startTime = System.currentTimeMillis();
            DilatingDotsProgressBar.this.setVisibility(0);
            DilatingDotsProgressBar.this.startAnimations();
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            DilatingDotsProgressBar.this.startTime = -1L;
            DilatingDotsProgressBar.this.isRunning = false;
            DilatingDotsProgressBar.this.setVisibility(8);
            DilatingDotsProgressBar.this.stopAnimations();
        }
    }

    class c extends AnimatorListenerAdapter {
        c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (DilatingDotsProgressBar.this.shouldAnimate()) {
                DilatingDotsProgressBar.this.startAnimations();
            }
        }
    }

    class d implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ DilatingDotDrawable f13093a;

        d(DilatingDotDrawable dilatingDotDrawable) {
            this.f13093a = dilatingDotDrawable;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            this.f13093a.setColor(((Integer) valueAnimator.getAnimatedValue()).intValue());
        }
    }

    class e extends AnimatorListenerAdapter {
        e() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (DilatingDotsProgressBar.this.shouldAnimate()) {
                DilatingDotsProgressBar.this.startAnimations();
            }
        }
    }

    public static class f {

        /* renamed from: u, reason: collision with root package name */
        private static final Boolean f13096u;

        /* renamed from: v, reason: collision with root package name */
        private static final Boolean f13097v;

        /* renamed from: w, reason: collision with root package name */
        private static final Boolean f13098w;

        /* renamed from: x, reason: collision with root package name */
        private static final Boolean f13099x;

        /* renamed from: a, reason: collision with root package name */
        private final int f13100a;

        /* renamed from: b, reason: collision with root package name */
        private final float f13101b;

        /* renamed from: c, reason: collision with root package name */
        private final float f13102c;

        /* renamed from: d, reason: collision with root package name */
        private final float f13103d;

        /* renamed from: e, reason: collision with root package name */
        private final float f13104e;

        /* renamed from: f, reason: collision with root package name */
        private final long f13105f;

        /* renamed from: g, reason: collision with root package name */
        public Integer f13106g;

        /* renamed from: h, reason: collision with root package name */
        public Integer f13107h;

        /* renamed from: i, reason: collision with root package name */
        public Integer f13108i;

        /* renamed from: j, reason: collision with root package name */
        public Integer f13109j;

        /* renamed from: k, reason: collision with root package name */
        public Integer f13110k;

        /* renamed from: l, reason: collision with root package name */
        public Float f13111l;

        /* renamed from: m, reason: collision with root package name */
        public Float f13112m;

        /* renamed from: n, reason: collision with root package name */
        public Float f13113n;

        /* renamed from: o, reason: collision with root package name */
        public Float f13114o;

        /* renamed from: p, reason: collision with root package name */
        public Long f13115p;

        /* renamed from: q, reason: collision with root package name */
        public Boolean f13116q;

        /* renamed from: r, reason: collision with root package name */
        public Boolean f13117r;

        /* renamed from: s, reason: collision with root package name */
        public Boolean f13118s;

        /* renamed from: t, reason: collision with root package name */
        public Boolean f13119t;

        static {
            Boolean bool = Boolean.TRUE;
            f13096u = bool;
            Boolean bool2 = Boolean.FALSE;
            f13097v = bool2;
            f13098w = bool2;
            f13099x = bool;
        }

        public f() {
            this.f13100a = 3;
            this.f13101b = 12.0f;
            this.f13102c = 1.4f;
            this.f13103d = 3.0f;
            this.f13104e = 6.0f;
            this.f13105f = -1L;
            this.f13106g = 587202559;
            this.f13107h = -1;
            this.f13108i = 800;
            this.f13109j = 3;
            this.f13110k = 3;
            this.f13111l = Float.valueOf(12.0f);
            this.f13112m = Float.valueOf(1.4f);
            this.f13113n = Float.valueOf(3.0f);
            this.f13114o = Float.valueOf(6.0f);
            this.f13115p = -1L;
            this.f13116q = f13096u;
            this.f13117r = f13097v;
            this.f13118s = f13098w;
            this.f13119t = f13099x;
        }

        public f(Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Float f8, Float f9, Float f10, Float f11, Long l8, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4) {
            Integer num6;
            Integer num7 = num;
            this.f13100a = 3;
            this.f13101b = 12.0f;
            this.f13102c = 1.4f;
            this.f13103d = 3.0f;
            this.f13104e = 6.0f;
            this.f13105f = -1L;
            this.f13106g = num7 == null ? 587202559 : num7;
            if (num2 != null) {
                this.f13107h = num2;
            } else {
                this.f13107h = -1;
            }
            if (num3 != null) {
                this.f13108i = num3;
            } else {
                this.f13108i = 800;
            }
            if (num4 != null) {
                this.f13109j = num4;
                num6 = 3;
            } else {
                num6 = 3;
                this.f13109j = 3;
            }
            if (num5 != null) {
                this.f13110k = num5;
            } else {
                this.f13110k = num6;
            }
            if (f8 != null) {
                this.f13111l = f8;
            } else {
                this.f13111l = Float.valueOf(12.0f);
            }
            if (f9 != null) {
                this.f13112m = f9;
            } else {
                this.f13112m = Float.valueOf(1.4f);
            }
            if (f10 != null) {
                this.f13113n = f10;
            } else {
                this.f13113n = Float.valueOf(3.0f);
            }
            if (f11 != null) {
                this.f13114o = f11;
            } else {
                this.f13114o = Float.valueOf(6.0f);
            }
            if (l8 != null) {
                this.f13115p = l8;
            } else {
                this.f13115p = -1L;
            }
            if (bool != null) {
                this.f13116q = bool;
            } else {
                this.f13116q = f13096u;
            }
            if (bool2 != null) {
                this.f13117r = bool2;
            } else {
                this.f13117r = f13097v;
            }
            if (bool3 != null) {
                this.f13118s = bool3;
            } else {
                this.f13118s = f13098w;
            }
            this.f13119t = l8 != null ? bool4 : f13099x;
        }
    }

    public DilatingDotsProgressBar(Context context) {
        this(context, null);
    }

    public DilatingDotsProgressBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, null);
    }

    public DilatingDotsProgressBar(Context context, AttributeSet attributeSet, int i8, f fVar) {
        super(context, attributeSet, i8);
        this.animations = new ArrayList();
        this.delayedShow = new a();
        this.delayedHide = new b();
        this.drawables = new ArrayList<>();
        init(fVar);
    }

    private void calculateMaxRadius() {
        this.dotMaxRadius = this.dotRadius * this.dotScaleMultiplier;
    }

    private void calculateWidthBetweenDotCenters() {
        this.widthBetweenDotCenters = ((int) (this.dotRadius * 2.0f)) + ((int) this.horizontalSpacing);
    }

    private float computeMaxHeight() {
        return this.dotMaxRadius * 2.0f;
    }

    private float computeMaxWidth() {
        return computeWidth() + ((this.dotMaxRadius - this.dotRadius) * 2.0f);
    }

    private float computeWidth() {
        return (((this.dotRadius * 2.0f) + this.horizontalSpacing) * this.drawables.size()) - this.horizontalSpacing;
    }

    private void init(f fVar) {
        if (fVar == null) {
            fVar = new f();
        }
        this.dotColor = fVar.f13106g.intValue();
        this.dotEndColor = fVar.f13107h.intValue();
        this.animationDuration = fVar.f13108i.intValue();
        this.widthBetweenDotCenters = fVar.f13109j.intValue();
        this.numberDots = fVar.f13110k.intValue();
        this.dotRadius = fVar.f13111l.floatValue();
        this.dotScaleMultiplier = fVar.f13112m.floatValue();
        this.dotMaxRadius = fVar.f13113n.floatValue();
        this.horizontalSpacing = fVar.f13114o.floatValue();
        this.startTime = fVar.f13115p.longValue();
        this.shouldAnimate = fVar.f13116q.booleanValue();
        this.dismissed = fVar.f13117r.booleanValue();
        this.isRunning = fVar.f13118s.booleanValue();
        this.animateColors = fVar.f13119t.booleanValue();
        calculateMaxRadius();
        calculateWidthBetweenDotCenters();
        initDots();
        updateDots();
    }

    private void initDots() {
        this.drawables.clear();
        this.animations.clear();
        for (int i8 = 1; i8 <= this.numberDots; i8++) {
            DilatingDotDrawable dilatingDotDrawable = new DilatingDotDrawable(this.dotColor, this.dotRadius, this.dotMaxRadius);
            dilatingDotDrawable.setCallback(this);
            this.drawables.add(dilatingDotDrawable);
            double d8 = this.animationDuration;
            Double.isNaN(d8);
            long j8 = (i8 - 1) * ((int) (d8 * 0.35d));
            float f8 = this.dotRadius;
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(dilatingDotDrawable, "radius", f8, this.dotMaxRadius, f8);
            objectAnimatorOfFloat.setDuration(this.animationDuration);
            objectAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
            if (i8 == this.numberDots) {
                objectAnimatorOfFloat.addListener(new c());
            }
            objectAnimatorOfFloat.setStartDelay(j8);
            this.animations.add(objectAnimatorOfFloat);
            if (this.animateColors) {
                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.dotEndColor, this.dotColor);
                valueAnimatorOfInt.setDuration(this.animationDuration);
                valueAnimatorOfInt.setEvaluator(new ArgbEvaluator());
                valueAnimatorOfInt.addUpdateListener(new d(dilatingDotDrawable));
                if (i8 == this.numberDots) {
                    valueAnimatorOfInt.addListener(new e());
                }
                valueAnimatorOfInt.setStartDelay(j8);
                this.animations.add(valueAnimatorOfInt);
            }
        }
    }

    private void removeCallbacks() {
        removeCallbacks(this.delayedHide);
        removeCallbacks(this.delayedShow);
    }

    private void setupDots() {
        initDots();
        updateDots();
        showNow();
    }

    private void updateDots() {
        if (this.dotRadius <= 0.0f) {
            this.dotRadius = (getHeight() / 2) / this.dotScaleMultiplier;
        }
        float f8 = this.dotMaxRadius;
        float f9 = this.dotRadius;
        int i8 = (int) (f8 - f9);
        int i9 = ((int) (i8 + (f9 * 2.0f))) + 2;
        int i10 = ((int) (f8 * 2.0f)) + 2;
        for (int i11 = 0; i11 < this.drawables.size(); i11++) {
            DilatingDotDrawable dilatingDotDrawable = this.drawables.get(i11);
            dilatingDotDrawable.setRadius(this.dotRadius);
            dilatingDotDrawable.setBounds(i8, 0, i9, i10);
            ValueAnimator valueAnimator = (ValueAnimator) this.animations.get(i11);
            float f10 = this.dotRadius;
            valueAnimator.setFloatValues(f10, this.dotScaleMultiplier * f10, f10);
            int i12 = this.widthBetweenDotCenters;
            i8 += i12;
            i9 += i12;
        }
    }

    public int getDotGrowthSpeed() {
        return this.animationDuration;
    }

    public float getDotRadius() {
        return this.dotRadius;
    }

    public float getDotScaleMultiplier() {
        return this.dotScaleMultiplier;
    }

    public float getHorizontalSpacing() {
        return this.horizontalSpacing;
    }

    public int getNumberOfDots() {
        return this.numberDots;
    }

    public void hide() {
        hide(500);
    }

    public void hide(int i8) {
        this.dismissed = true;
        removeCallbacks(this.delayedShow);
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j8 = this.startTime;
        long j9 = jCurrentTimeMillis - j8;
        long j10 = i8;
        if (j9 < j10 && j8 != -1) {
            long j11 = j10 - j9;
            if (j11 > 0) {
                postDelayed(this.delayedHide, j11);
                return;
            }
        }
        this.delayedHide.run();
    }

    public void hideNow() {
        hide(0);
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        if (shouldAnimate()) {
            Iterator<DilatingDotDrawable> it = this.drawables.iterator();
            while (it.hasNext()) {
                it.next().draw(canvas);
            }
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i8, int i9) {
        setMeasuredDimension((int) computeMaxWidth(), (int) computeMaxHeight());
    }

    @Override // android.view.View
    protected void onSizeChanged(int i8, int i9, int i10, int i11) {
        super.onSizeChanged(i8, i9, i10, i11);
        if (computeMaxHeight() == i9 && i8 == computeMaxWidth()) {
            return;
        }
        updateDots();
    }

    public void reset() {
        hideNow();
    }

    public void setDotColor(int i8) {
        if (i8 != this.dotColor) {
            if (!this.animateColors) {
                this.dotColor = i8;
                Iterator<DilatingDotDrawable> it = this.drawables.iterator();
                while (it.hasNext()) {
                    it.next().setColor(this.dotColor);
                }
                return;
            }
            reset();
            this.dotColor = i8;
            this.dotEndColor = i8;
            this.animateColors = false;
            setupDots();
        }
    }

    public void setDotColors(int i8, int i9) {
        if (this.dotColor == i8 && this.dotEndColor == i9) {
            return;
        }
        if (this.animateColors) {
            reset();
        }
        this.dotColor = i8;
        this.dotEndColor = i9;
        this.animateColors = i8 != i9;
        setupDots();
    }

    public void setDotRadius(float f8) {
        reset();
        this.dotRadius = f8;
        calculateMaxRadius();
        calculateWidthBetweenDotCenters();
        setupDots();
    }

    public void setDotScaleMultiplier(float f8) {
        reset();
        this.dotScaleMultiplier = f8;
        calculateMaxRadius();
        setupDots();
    }

    public void setDotSpacing(float f8) {
        reset();
        this.horizontalSpacing = f8;
        calculateWidthBetweenDotCenters();
        setupDots();
    }

    public void setGrowthSpeed(int i8) {
        reset();
        this.animationDuration = i8;
        setupDots();
    }

    public void setNumberOfDots(int i8) {
        reset();
        this.numberDots = i8;
        setupDots();
    }

    protected boolean shouldAnimate() {
        return this.shouldAnimate;
    }

    public void show() {
        show(500);
    }

    public void show(int i8) {
        if (this.isRunning) {
            return;
        }
        this.isRunning = true;
        this.startTime = -1L;
        this.dismissed = false;
        removeCallbacks(this.delayedHide);
        if (i8 == 0) {
            this.delayedShow.run();
        } else {
            postDelayed(this.delayedShow, i8);
        }
    }

    public void showNow() {
        show(0);
    }

    protected void startAnimations() {
        this.shouldAnimate = true;
        Iterator<Animator> it = this.animations.iterator();
        while (it.hasNext()) {
            it.next().start();
        }
    }

    protected void stopAnimations() {
        this.shouldAnimate = false;
        removeCallbacks();
        Iterator<Animator> it = this.animations.iterator();
        while (it.hasNext()) {
            it.next().cancel();
        }
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        try {
            return shouldAnimate() ? this.drawables.contains(drawable) : super.verifyDrawable(drawable);
        } catch (Exception unused) {
            return false;
        }
    }
}

package anywheresoftware.b4a.objects;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import anywheresoftware.b4a.AbsObjectWrapper;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.BALayout;
import anywheresoftware.b4a.keywords.LayoutBuilder;
import anywheresoftware.b4a.objects.drawable.BitmapDrawable;
import anywheresoftware.b4a.objects.drawable.ColorDrawable;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;

@BA.Hide
/* loaded from: classes.dex */
public class ViewWrapper<T extends View> extends AbsObjectWrapper<T> implements BA.B4aDebuggable {

    @BA.Hide
    public static final int defaultColor = -984833;
    protected BA ba;

    @BA.Hide
    public static int lastId = 0;

    @BA.Hide
    public static int animationDuration = 400;

    public void Initialize(BA ba, String EventName) {
        innerInitialize(ba, EventName.toLowerCase(BA.cul), false);
    }

    @BA.Hide
    public void innerInitialize(final BA ba, final String eventName, boolean keepOldObject) {
        this.ba = ba;
        T object = getObject();
        int i = lastId + 1;
        lastId = i;
        object.setId(i);
        if (ba.subExists(String.valueOf(eventName) + "_click")) {
            getObject().setOnClickListener(new View.OnClickListener() { // from class: anywheresoftware.b4a.objects.ViewWrapper.1
                @Override // android.view.View.OnClickListener
                public void onClick(View v) {
                    ba.raiseEvent(v, String.valueOf(eventName) + "_click", new Object[0]);
                }
            });
        }
        if (ba.subExists(String.valueOf(eventName) + "_longclick")) {
            getObject().setOnLongClickListener(new View.OnLongClickListener() { // from class: anywheresoftware.b4a.objects.ViewWrapper.2
                @Override // android.view.View.OnLongClickListener
                public boolean onLongClick(View v) {
                    ba.raiseEvent(v, String.valueOf(eventName) + "_longclick", new Object[0]);
                    return true;
                }
            });
        }
    }

    public Drawable getBackground() {
        return getObject().getBackground();
    }

    public void setBackground(Drawable drawable) {
        getObject().setBackgroundDrawable(drawable);
    }

    @BA.DesignerName("SetBackgroundImage")
    public BitmapDrawable SetBackgroundImageNew(Bitmap Bitmap) {
        BitmapDrawable bd = new BitmapDrawable();
        bd.Initialize(Bitmap);
        getObject().setBackgroundDrawable(bd.getObject());
        return bd;
    }

    public void SetBackgroundImage(Bitmap Bitmap) {
        SetBackgroundImageNew(Bitmap);
    }

    public void Invalidate() {
        getObject().invalidate();
    }

    public void Invalidate2(Rect Rect) {
        getObject().invalidate(Rect);
    }

    public void Invalidate3(int Left, int Top, int Right, int Bottom) {
        getObject().invalidate(Left, Top, Right, Bottom);
    }

    public void setWidth(@BA.Pixel int width) {
        ViewGroup.LayoutParams lp = getLayoutParams();
        lp.width = width;
        requestLayout();
    }

    public int getWidth() {
        return getLayoutParams().width;
    }

    public int getHeight() {
        return getLayoutParams().height;
    }

    public int getLeft() {
        BALayout.LayoutParams lp = (BALayout.LayoutParams) getLayoutParams();
        return lp.left;
    }

    public int getTop() {
        BALayout.LayoutParams lp = (BALayout.LayoutParams) getLayoutParams();
        return lp.top;
    }

    public void setHeight(@BA.Pixel int height) {
        ViewGroup.LayoutParams lp = getLayoutParams();
        lp.height = height;
        requestLayout();
    }

    public void setLeft(@BA.Pixel int left) {
        BALayout.LayoutParams lp = (BALayout.LayoutParams) getLayoutParams();
        lp.left = left;
        requestLayout();
    }

    public void setTop(@BA.Pixel int top) {
        BALayout.LayoutParams lp = (BALayout.LayoutParams) getLayoutParams();
        lp.top = top;
        requestLayout();
    }

    private void requestLayout() {
        ViewParent parent = getObject().getParent();
        if (parent != null) {
            parent.requestLayout();
        }
    }

    public void setPadding(int[] p) {
        getObject().setPadding(p[0], p[1], p[2], p[3]);
    }

    public int[] getPadding() {
        return new int[]{getObject().getPaddingLeft(), getObject().getPaddingTop(), getObject().getPaddingRight(), getObject().getPaddingBottom()};
    }

    public void setColor(int color) {
        Drawable d = getObject().getBackground();
        if (d != null && (d instanceof GradientDrawable)) {
            if ((d instanceof ColorDrawable.GradientDrawableWithCorners) && ((ColorDrawable.GradientDrawableWithCorners) d).borderWidth != 0) {
                ((ColorDrawable.GradientDrawableWithCorners) d).setColor(color);
                getObject().invalidate();
                getObject().requestLayout();
                return;
            } else {
                ColorDrawable cd = new ColorDrawable();
                cd.Initialize(color, (int) findRadius());
                getObject().setBackgroundDrawable(cd.getObject());
                return;
            }
        }
        getObject().setBackgroundColor(color);
    }

    private float findRadius() {
        Drawable d = getObject().getBackground();
        if (d == null || !(d instanceof GradientDrawable)) {
            return 0.0f;
        }
        if (d instanceof ColorDrawable.GradientDrawableWithCorners) {
            float radius = ((ColorDrawable.GradientDrawableWithCorners) d).cornerRadius;
            return radius;
        }
        GradientDrawable g = (GradientDrawable) getObject().getBackground();
        try {
            Field state = g.getClass().getDeclaredField("mGradientState");
            state.setAccessible(true);
            Object gstate = state.get(g);
            Field radiusF = gstate.getClass().getDeclaredField("mRadius");
            float radius2 = ((Float) radiusF.get(gstate)).floatValue();
            return radius2;
        } catch (Exception e) {
            e.printStackTrace();
            return 0.0f;
        }
    }

    public void setTag(Object tag) {
        getObject().setTag(tag);
    }

    public Object getTag() {
        return getObject().getTag();
    }

    public Object getParent() {
        return getObject().getParent();
    }

    public void setVisible(boolean Visible) {
        getObject().setVisibility(Visible ? 0 : 8);
    }

    public boolean getVisible() {
        return getObject().getVisibility() == 0;
    }

    public void setEnabled(boolean Enabled) {
        getObject().setEnabled(Enabled);
    }

    public boolean getEnabled() {
        return getObject().isEnabled();
    }

    public void BringToFront() {
        if (getObject().getParent() instanceof ViewGroup) {
            ViewGroup vg = (ViewGroup) getObject().getParent();
            vg.removeView(getObject());
            vg.addView(getObject());
        }
    }

    public void SendToBack() {
        if (getObject().getParent() instanceof ViewGroup) {
            ViewGroup vg = (ViewGroup) getObject().getParent();
            vg.removeView(getObject());
            vg.addView(getObject(), 0);
        }
    }

    public void RemoveView() {
        if (getObject().getParent() instanceof ViewGroup) {
            ViewGroup vg = (ViewGroup) getObject().getParent();
            vg.removeView(getObject());
        }
    }

    public void SetLayout(@BA.Pixel int Left, @BA.Pixel int Top, @BA.Pixel int Width, @BA.Pixel int Height) {
        BALayout.LayoutParams lp = (BALayout.LayoutParams) getLayoutParams();
        lp.left = Left;
        lp.top = Top;
        lp.width = Width;
        lp.height = Height;
        if (getObject().getParent() != null) {
            getObject().getParent().requestLayout();
        }
    }

    private ViewGroup.LayoutParams getLayoutParams() {
        ViewGroup.LayoutParams lp = getObject().getLayoutParams();
        if (lp == null) {
            ViewGroup.LayoutParams lp2 = new BALayout.LayoutParams(0, 0, 0, 0);
            getObject().setLayoutParams(lp2);
            return lp2;
        }
        return lp;
    }

    public void SetLayoutAnimated(int Duration, @BA.Pixel int Left, @BA.Pixel int Top, @BA.Pixel int Width, @BA.Pixel int Height) {
        BALayout.LayoutParams lp = (BALayout.LayoutParams) getObject().getLayoutParams();
        if (lp == null) {
            SetLayout(Left, Top, Width, Height);
            return;
        }
        int pLeft = lp.left;
        int pTop = lp.top;
        int pWidth = lp.width;
        int pHeight = lp.height;
        SetLayout(Left, Top, Width, Height);
        AnimateFrom(getObject(), Duration, pLeft, pTop, pWidth, pHeight);
    }

    public void SetColorAnimated(int Duration, int FromColor, int ToColor) {
        final ColorDrawable.GradientDrawableWithCorners gdc;
        if (Build.VERSION.SDK_INT >= 11 && Duration > 0) {
            final View target = getObject();
            if (target.getBackground() instanceof ColorDrawable.GradientDrawableWithCorners) {
                gdc = (ColorDrawable.GradientDrawableWithCorners) target.getBackground();
            } else {
                gdc = new ColorDrawable.GradientDrawableWithCorners();
            }
            gdc.setColor(FromColor);
            target.setBackgroundDrawable(gdc);
            final float[] from = new float[3];
            final float[] to = new float[3];
            Color.colorToHSV(FromColor, from);
            Color.colorToHSV(ToColor, to);
            ValueAnimator anim = ValueAnimator.ofFloat(0.0f, 1.0f);
            anim.setDuration(Duration);
            final float[] hsv = new float[3];
            final int fromAlpha = Color.alpha(FromColor);
            final int toAlpha = Color.alpha(ToColor);
            anim.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: anywheresoftware.b4a.objects.ViewWrapper.3
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator animation) {
                    hsv[0] = from[0] + ((to[0] - from[0]) * animation.getAnimatedFraction());
                    hsv[1] = from[1] + ((to[1] - from[1]) * animation.getAnimatedFraction());
                    hsv[2] = from[2] + ((to[2] - from[2]) * animation.getAnimatedFraction());
                    int alpha = (int) (fromAlpha + ((toAlpha - fromAlpha) * animation.getAnimatedFraction()));
                    gdc.setColor(Color.HSVToColor(alpha, hsv));
                    target.invalidate();
                }
            });
            anim.start();
            return;
        }
        setColor(ToColor);
    }

    public void SetVisibleAnimated(int Duration, final boolean Visible) {
        ObjectAnimator oa;
        if (Visible != getVisible()) {
            if (Build.VERSION.SDK_INT >= 11 && Duration > 0) {
                final View target = getObject();
                if (Visible) {
                    oa = ObjectAnimator.ofFloat(target, "alpha", 0.0f, 1.0f);
                } else {
                    oa = ObjectAnimator.ofFloat(target, "alpha", 1.0f, 0.0f);
                }
                oa.addListener(new Animator.AnimatorListener() { // from class: anywheresoftware.b4a.objects.ViewWrapper.4
                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationCancel(Animator animation) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animation) {
                        if (!Visible) {
                            target.setVisibility(8);
                        }
                        target.setAlpha(1.0f);
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationRepeat(Animator animation) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationStart(Animator animation) {
                    }
                });
                oa.setDuration(Duration).start();
                if (Visible) {
                    target.setVisibility(0);
                    return;
                }
                return;
            }
            setVisible(Visible);
        }
    }

    @BA.Hide
    public static void AnimateFrom(View target, int Duration, int pLeft, int pTop, int pWidth, int pHeight) {
        BALayout.LayoutParams lp = (BALayout.LayoutParams) target.getLayoutParams();
        if (Build.VERSION.SDK_INT >= 11 && Duration > 0 && pWidth >= 0 && pHeight >= 0) {
            target.setPivotX(0.0f);
            target.setPivotY(0.0f);
            WeakReference<AnimatorSet> wr = (WeakReference) AbsObjectWrapper.getExtraTags(target).get("prevSet");
            AnimatorSet prevSet = wr != null ? wr.get() : null;
            if (prevSet != null && prevSet.isRunning()) {
                prevSet.end();
            }
            AnimatorSet set = new AnimatorSet();
            AbsObjectWrapper.getExtraTags(target).put("prevSet", new WeakReference(set));
            set.playTogether(ObjectAnimator.ofFloat(target, "translationX", pLeft - lp.left, 0.0f), ObjectAnimator.ofFloat(target, "translationY", pTop - lp.top, 0.0f), ObjectAnimator.ofFloat(target, "scaleX", pWidth / lp.width, 1.0f), ObjectAnimator.ofFloat(target, "scaleY", pHeight / lp.height, 1.0f));
            set.setDuration(Duration);
            set.start();
        }
    }

    public boolean RequestFocus() {
        return getObject().requestFocus();
    }

    @Override // anywheresoftware.b4a.AbsObjectWrapper
    @BA.Hide
    public String toString() {
        String s;
        String s2 = baseToString();
        if (IsInitialized()) {
            String s3 = String.valueOf(s2) + ": ";
            if (!getEnabled()) {
                s3 = String.valueOf(s3) + "Enabled=false, ";
            }
            if (!getVisible()) {
                s3 = String.valueOf(s3) + "Visible=false, ";
            }
            if (getObject().getLayoutParams() == null || !(getObject().getLayoutParams() instanceof BALayout.LayoutParams)) {
                s = String.valueOf(s3) + "Layout not available";
            } else {
                s = String.valueOf(s3) + "Left=" + getLeft() + ", Top=" + getTop() + ", Width=" + getWidth() + ", Height=" + getHeight();
            }
            if (getTag() != null) {
                return String.valueOf(s) + ", Tag=" + getTag().toString();
            }
            return s;
        }
        return s2;
    }

    @BA.Hide
    public static View build(Object prev, Map<String, Object> props, boolean designer) throws Exception {
        View v = (View) prev;
        if (v.getTag() == null && designer) {
            HashMap<String, Object> defaults = new HashMap<>();
            defaults.put("background", v.getBackground());
            defaults.put("padding", new int[]{v.getPaddingLeft(), v.getPaddingTop(), v.getPaddingRight(), v.getPaddingBottom()});
            v.setTag(defaults);
        }
        BALayout.LayoutParams lp = (BALayout.LayoutParams) v.getLayoutParams();
        if (lp == null) {
            lp = new BALayout.LayoutParams();
            v.setLayoutParams(lp);
        }
        lp.setFromUserPlane(((Integer) props.get("left")).intValue(), ((Integer) props.get("top")).intValue(), ((Integer) props.get("width")).intValue(), ((Integer) props.get("height")).intValue());
        v.setEnabled(((Boolean) props.get("enabled")).booleanValue());
        if (!designer) {
            int visible = 0;
            if (!((Boolean) props.get("visible")).booleanValue()) {
                visible = 8;
            }
            v.setVisibility(visible);
            v.setTag(props.get("tag"));
        }
        int[] padding = (int[]) props.get("padding");
        if (padding != null) {
            v.setPadding(Math.round(BALayout.getDeviceScale() * padding[0]), Math.round(BALayout.getDeviceScale() * padding[1]), Math.round(BALayout.getDeviceScale() * padding[2]), Math.round(BALayout.getDeviceScale() * padding[3]));
        } else if (designer) {
            int[] defaultPadding = (int[]) getDefault(v, "padding", null);
            v.setPadding(defaultPadding[0], defaultPadding[1], defaultPadding[2], defaultPadding[3]);
        }
        return v;
    }

    @BA.Hide
    public static void fixAnchor(int pw, int ph, LayoutBuilder.ViewWrapperAndAnchor vwa) {
        if (vwa.hanchor == LayoutBuilder.ViewWrapperAndAnchor.RIGHT) {
            vwa.right = vwa.vw.getLeft();
            vwa.vw.setLeft((pw - vwa.right) - vwa.vw.getWidth());
        } else if (vwa.hanchor == LayoutBuilder.ViewWrapperAndAnchor.BOTH) {
            vwa.right = vwa.vw.getWidth();
            vwa.vw.setWidth((pw - vwa.right) - vwa.vw.getLeft());
        }
        if (vwa.vanchor == LayoutBuilder.ViewWrapperAndAnchor.BOTTOM) {
            vwa.bottom = vwa.vw.getTop();
            vwa.vw.setTop((ph - vwa.bottom) - vwa.vw.getHeight());
        } else if (vwa.vanchor == LayoutBuilder.ViewWrapperAndAnchor.BOTH) {
            vwa.bottom = vwa.vw.getHeight();
            vwa.vw.setHeight((ph - vwa.bottom) - vwa.vw.getTop());
        }
    }

    @Override // anywheresoftware.b4a.BA.B4aDebuggable
    @BA.Hide
    public Object[] debug(int limit, boolean[] outShouldAddReflectionFields) {
        Object[] res = {"ToString", toString()};
        outShouldAddReflectionFields[0] = true;
        return res;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0035  */
    @anywheresoftware.b4a.BA.Hide
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static <T> T buildNativeView(android.content.Context r8, java.lang.Class<T> r9, java.util.HashMap<java.lang.String, java.lang.Object> r10, boolean r11) throws java.lang.IllegalAccessException, java.lang.NoSuchMethodException, java.lang.InstantiationException, java.lang.SecurityException, java.lang.ClassNotFoundException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            r7 = 1
            r6 = 0
            java.lang.String r4 = "nativeClass"
            java.lang.Object r3 = r10.get(r4)
            java.lang.String r3 = (java.lang.String) r3
            if (r3 == 0) goto L2b
            java.lang.String r4 = "."
            boolean r4 = r3.startsWith(r4)
            if (r4 == 0) goto L2b
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            android.app.Application r5 = anywheresoftware.b4a.BA.applicationContext
            java.lang.String r5 = r5.getPackageName()
            java.lang.String r5 = java.lang.String.valueOf(r5)
            r4.<init>(r5)
            java.lang.StringBuilder r4 = r4.append(r3)
            java.lang.String r3 = r4.toString()
        L2b:
            if (r11 != 0) goto L35
            if (r3 == 0) goto L35
            int r4 = r3.length()     // Catch: java.lang.ClassNotFoundException -> L4e
            if (r4 != 0) goto L49
        L35:
            r0 = r9
        L36:
            java.lang.Class[] r4 = new java.lang.Class[r7]
            java.lang.Class<android.content.Context> r5 = android.content.Context.class
            r4[r6] = r5
            java.lang.reflect.Constructor r4 = r0.getConstructor(r4)
            java.lang.Object[] r5 = new java.lang.Object[r7]
            r5[r6] = r8
            java.lang.Object r4 = r4.newInstance(r5)
            return r4
        L49:
            java.lang.Class r0 = java.lang.Class.forName(r3)     // Catch: java.lang.ClassNotFoundException -> L4e
            goto L36
        L4e:
            r1 = move-exception
            java.lang.String r4 = "."
            int r2 = r3.lastIndexOf(r4)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = r3.substring(r6, r2)
            java.lang.String r5 = java.lang.String.valueOf(r5)
            r4.<init>(r5)
            java.lang.String r5 = "$"
            java.lang.StringBuilder r4 = r4.append(r5)
            int r5 = r2 + 1
            java.lang.String r5 = r3.substring(r5)
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.String r4 = r4.toString()
            java.lang.Class r0 = java.lang.Class.forName(r4)
            goto L36
        */
        throw new UnsupportedOperationException("Method not decompiled: anywheresoftware.b4a.objects.ViewWrapper.buildNativeView(android.content.Context, java.lang.Class, java.util.HashMap, boolean):java.lang.Object");
    }

    @BA.Hide
    public static Object getDefault(View v, String key, Object defaultValue) {
        HashMap<String, Object> map = (HashMap) v.getTag();
        if (map.containsKey(key)) {
            return map.get(key);
        }
        map.put(key, defaultValue);
        return defaultValue;
    }
}

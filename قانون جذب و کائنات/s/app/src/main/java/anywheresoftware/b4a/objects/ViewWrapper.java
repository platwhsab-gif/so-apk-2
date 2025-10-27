package anywheresoftware.b4a.objects;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import anywheresoftware.b4a.AbsObjectWrapper;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.BALayout;
import anywheresoftware.b4a.keywords.Common;
import anywheresoftware.b4a.keywords.LayoutBuilder;
import anywheresoftware.b4a.objects.drawable.BitmapDrawable;
import anywheresoftware.b4a.objects.drawable.ColorDrawable;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;

@BA.Hide
/* loaded from: classes.dex */
public class ViewWrapper<T extends View> extends AbsObjectWrapper<T> implements BA.B4aDebuggable {

    @BA.Hide
    public static final int defaultColor = -984833;

    @BA.Hide
    public static int lastId = 0;
    protected BA ba;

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

    public void SetBackgroundImage(Bitmap Bitmap) {
        BitmapDrawable bd = new BitmapDrawable();
        bd.Initialize(Bitmap);
        getObject().setBackgroundDrawable(bd.getObject());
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
        ViewGroup.LayoutParams lp = getObject().getLayoutParams();
        lp.width = width;
        getObject().getParent().requestLayout();
    }

    public int getWidth() {
        return getObject().getLayoutParams().width;
    }

    public int getHeight() {
        return getObject().getLayoutParams().height;
    }

    public int getLeft() {
        BALayout.LayoutParams lp = (BALayout.LayoutParams) getObject().getLayoutParams();
        return lp.left;
    }

    public int getTop() {
        BALayout.LayoutParams lp = (BALayout.LayoutParams) getObject().getLayoutParams();
        return lp.top;
    }

    public void setHeight(@BA.Pixel int height) {
        ViewGroup.LayoutParams lp = getObject().getLayoutParams();
        lp.height = height;
        getObject().getParent().requestLayout();
    }

    public void setLeft(@BA.Pixel int left) {
        BALayout.LayoutParams lp = (BALayout.LayoutParams) getObject().getLayoutParams();
        lp.left = left;
        getObject().getParent().requestLayout();
    }

    public void setTop(@BA.Pixel int top) {
        BALayout.LayoutParams lp = (BALayout.LayoutParams) getObject().getLayoutParams();
        lp.top = top;
        getObject().getParent().requestLayout();
    }

    public void setColor(int color) {
        Drawable d = getObject().getBackground();
        if (d != null && (d instanceof GradientDrawable)) {
            float radius = 0.0f;
            if (d instanceof ColorDrawable.GradientDrawableWithCorners) {
                radius = ((ColorDrawable.GradientDrawableWithCorners) d).cornerRadius;
            } else {
                GradientDrawable g = (GradientDrawable) getObject().getBackground();
                try {
                    Field state = g.getClass().getDeclaredField("mGradientState");
                    state.setAccessible(true);
                    Object gstate = state.get(g);
                    Field radiusF = gstate.getClass().getDeclaredField("mRadius");
                    radius = ((Float) radiusF.get(gstate)).floatValue();
                } catch (Exception e) {
                    Common.Log(e.toString());
                }
            }
            ColorDrawable cd = new ColorDrawable();
            cd.Initialize(color, (int) radius);
            getObject().setBackgroundDrawable(cd.getObject());
            return;
        }
        getObject().setBackgroundColor(color);
    }

    public void setTag(Object tag) {
        getObject().setTag(tag);
    }

    public Object getTag() {
        return getObject().getTag();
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
        BALayout.LayoutParams lp = (BALayout.LayoutParams) getObject().getLayoutParams();
        lp.left = Left;
        lp.top = Top;
        lp.width = Width;
        lp.height = Height;
        getObject().getParent().requestLayout();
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

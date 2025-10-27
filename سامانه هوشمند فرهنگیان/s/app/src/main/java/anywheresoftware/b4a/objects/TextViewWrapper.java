package anywheresoftware.b4a.objects;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Build;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.keywords.LayoutBuilder;
import anywheresoftware.b4a.keywords.constants.Colors;
import anywheresoftware.b4a.keywords.constants.TypefaceWrapper;
import anywheresoftware.b4a.objects.streams.File;
import java.util.HashMap;
import java.util.Map;

@BA.Hide
/* loaded from: classes.dex */
public class TextViewWrapper<T extends TextView> extends ViewWrapper<T> implements LayoutBuilder.DesignerTextSizeMethod {
    private static final HashMap<String, Typeface> cachedTypefaces = new HashMap<>();

    @BA.Hide
    public static String fontAwesomeFile = "b4x_fontawesome.otf";

    @BA.Hide
    public static String materialIconsFile = "b4x_materialicons.ttf";

    public String getText() {
        return getObject().getText().toString();
    }

    public void setText(CharSequence Text) {
        getObject().setText(Text);
    }

    @BA.Hide
    public void setText(Object Text) {
        setText(BA.ObjectToCharSequence(Text));
    }

    public void setTextColor(int Color) {
        getObject().setTextColor(Color);
    }

    public int getTextColor() {
        return getObject().getTextColors().getDefaultColor();
    }

    public void setEllipsize(String e) {
        getObject().setEllipsize(e.equals("NONE") ? null : TextUtils.TruncateAt.valueOf(e));
    }

    public String getEllipsize() {
        TextUtils.TruncateAt t = getObject().getEllipsize();
        return t == null ? "NONE" : t.toString();
    }

    public void setSingleLine(boolean singleLine) {
        getObject().setSingleLine(singleLine);
    }

    public void SetTextColorAnimated(int Duration, int ToColor) {
        if (Build.VERSION.SDK_INT >= 11 && Duration > 0) {
            final TextView target = getObject();
            final float[] from = new float[3];
            final float[] to = new float[3];
            int FromColor = getTextColor();
            Color.colorToHSV(FromColor, from);
            Color.colorToHSV(ToColor, to);
            ValueAnimator anim = ValueAnimator.ofFloat(0.0f, 1.0f);
            anim.setDuration(Duration);
            final float[] hsv = new float[3];
            final int fromAlpha = Color.alpha(FromColor);
            final int toAlpha = Color.alpha(ToColor);
            anim.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: anywheresoftware.b4a.objects.TextViewWrapper.1
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator animation) {
                    hsv[0] = from[0] + ((to[0] - from[0]) * animation.getAnimatedFraction());
                    hsv[1] = from[1] + ((to[1] - from[1]) * animation.getAnimatedFraction());
                    hsv[2] = from[2] + ((to[2] - from[2]) * animation.getAnimatedFraction());
                    int alpha = (int) (fromAlpha + ((toAlpha - fromAlpha) * animation.getAnimatedFraction()));
                    target.setTextColor(Color.HSVToColor(alpha, hsv));
                }
            });
            anim.start();
            return;
        }
        setTextColor(ToColor);
    }

    public void SetTextSizeAnimated(int Duration, float TextSize) {
        if (Build.VERSION.SDK_INT >= 11 && Duration > 0) {
            TextView target = getObject();
            ObjectAnimator.ofFloat(target, "TextSize", getTextSize(), TextSize).setDuration(Duration).start();
        } else {
            setTextSize(TextSize);
        }
    }

    @Override // anywheresoftware.b4a.keywords.LayoutBuilder.DesignerTextSizeMethod
    public void setTextSize(float TextSize) {
        getObject().setTextSize(TextSize);
    }

    @Override // anywheresoftware.b4a.keywords.LayoutBuilder.DesignerTextSizeMethod
    public float getTextSize() {
        float pixels = getObject().getTextSize();
        return pixels / getObject().getContext().getResources().getDisplayMetrics().scaledDensity;
    }

    public void setGravity(int Gravity) {
        getObject().setGravity(Gravity);
    }

    public int getGravity() {
        return getObject().getGravity();
    }

    public void setTypeface(Typeface Typeface) {
        getObject().setTypeface(Typeface);
    }

    public Typeface getTypeface() {
        return getObject().getTypeface();
    }

    @Override // anywheresoftware.b4a.objects.ViewWrapper, anywheresoftware.b4a.AbsObjectWrapper
    @BA.Hide
    public String toString() {
        String s = super.toString();
        return IsInitialized() ? String.valueOf(s) + ", Text=" + getText() : s;
    }

    @BA.Hide
    public static Typeface getTypeface(String name) {
        Typeface tf = cachedTypefaces.get(name);
        if (tf == null) {
            Typeface tf2 = Typeface.createFromAsset(BA.applicationContext.getAssets(), name);
            cachedTypefaces.put(name, tf2);
            return tf2;
        }
        return tf;
    }

    @BA.Hide
    public static View build(Object prev, Map<String, Object> props, boolean designer) throws Exception {
        Typeface tf;
        TextView v = (TextView) ViewWrapper.build(prev, props, designer);
        ColorStateList defaultTextColor = null;
        if (designer) {
            defaultTextColor = (ColorStateList) ViewWrapper.getDefault(v, "textColor", v.getTextColors());
        }
        String typeFace = (String) props.get("typeface");
        if (typeFace.contains(".")) {
            if (designer) {
                tf = Typeface.createFromFile(File.Combine(File.getDirInternal(), typeFace.toLowerCase(BA.cul)));
            } else {
                tf = TypefaceWrapper.LoadFromAssets(typeFace);
            }
        } else if (typeFace.equals("FontAwesome")) {
            tf = getTypeface(fontAwesomeFile);
            props.put("text", props.get("fontAwesome"));
        } else if (typeFace.equals("Material Icons")) {
            tf = getTypeface(materialIconsFile);
            props.put("text", props.get("materialIcons"));
        } else {
            tf = (Typeface) Typeface.class.getField(typeFace).get(null);
        }
        v.setText((CharSequence) props.get("text"));
        int style = ((Integer) Typeface.class.getField((String) props.get("style")).get(null)).intValue();
        v.setTextSize(((Float) props.get("fontsize")).floatValue());
        v.setTypeface(tf, style);
        int vAlign = ((Integer) Gravity.class.getField((String) props.get("vAlignment")).get(null)).intValue();
        int hAlign = ((Integer) Gravity.class.getField((String) props.get("hAlignment")).get(null)).intValue();
        v.setGravity(vAlign | hAlign);
        int textColor = ((Integer) props.get("textColor")).intValue();
        if (textColor != -984833) {
            v.setTextColor(textColor);
        }
        if (designer && textColor == -984833) {
            v.setTextColor(defaultTextColor);
        }
        if (designer) {
            setHint(v, (String) props.get("name"));
        }
        boolean singleLine = ((Boolean) BA.gm(props, "singleLine", false)).booleanValue();
        v.setSingleLine(singleLine);
        String ellipsizeMode = (String) BA.gm(props, "ellipsize", "NONE");
        if (!ellipsizeMode.equals("NONE")) {
            v.setEllipsize(TextUtils.TruncateAt.valueOf(ellipsizeMode));
        } else if (designer) {
            v.setEllipsize(null);
        }
        return v;
    }

    @BA.Hide
    public static void setHint(TextView v, String name) {
        if (v.getText().length() == 0 && !(v instanceof EditText)) {
            v.setText(name);
            v.setTextColor(Colors.Gray);
        }
    }
}

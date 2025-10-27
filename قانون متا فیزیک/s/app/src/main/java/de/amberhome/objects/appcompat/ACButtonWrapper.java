package de.amberhome.objects.appcompat;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Rect;
import android.os.Build;
import android.support.v4.graphics.ColorUtils;
import android.support.v4.view.TintableBackgroundView;
import android.support.v4.view.ViewCompat;
import android.support.v7.view.ContextThemeWrapper;
import android.support.v7.widget.AppCompatButton;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.widget.Button;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.keywords.Common;
import anywheresoftware.b4a.objects.ButtonWrapper;
import anywheresoftware.b4a.objects.CustomViewWrapper;
import anywheresoftware.b4a.objects.LabelWrapper;
import anywheresoftware.b4a.objects.PanelWrapper;
import anywheresoftware.b4a.objects.R;
import anywheresoftware.b4a.objects.collections.Map;
import anywheresoftware.b4a.objects.drawable.StateListDrawable;

@BA.ActivityObject
@BA.ShortName("ACButton")
/* loaded from: classes.dex */
public class ACButtonWrapper extends ButtonWrapper implements Common.DesignerCustomView {
    private static final int[] DISABLED_STATE_SET = {StateListDrawable.State_Disabled};
    private static final int[] PRESSED_STATE_SET = {16842919};
    private static final int[] FOCUSED_STATE_SET = {16842908};
    private static final int[] EMPTY_STATE_SET = new int[0];

    @Override // anywheresoftware.b4a.objects.ButtonWrapper, anywheresoftware.b4a.objects.ViewWrapper
    @BA.Hide
    public void innerInitialize(BA ba, String eventName, boolean keepOldObject) {
        if (!keepOldObject) {
            ContextThemeWrapper wrapper = new ContextThemeWrapper(ba.context, R.style.Widget_AppCompat_Button_Colored);
            setObject(new AppCompatButton(wrapper));
        }
        super.innerInitialize(ba, eventName, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // anywheresoftware.b4a.keywords.Common.DesignerCustomView
    public void DesignerCreateView(PanelWrapper base, LabelWrapper label, Map props) {
        setText((CharSequence) label.getText());
        setTypeface(label.getTypeface());
        setTextSize(label.getTextSize());
        setTextColor(label.getTextColor());
        setGravity(label.getGravity());
        setVisible(base.getVisible());
        ((AppCompatButton) getObject()).setEnabled(base.getEnabled());
        if (props.Get("ButtonColor") != null && ((Integer) props.Get("ButtonColor")).intValue() != -984833) {
            setButtonColor(((Integer) props.Get("ButtonColor")).intValue());
        }
        CustomViewWrapper.replaceBaseWithView2(base, (View) getObject());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setButtonColor(int Color) {
        int[] states = ((Button) getObject()).getDrawableState();
        Common.Log("-Start-");
        for (int i : states) {
            Common.Log("State: " + i);
        }
        Common.Log("-End-");
        if (((AppCompatButton) getObject()) instanceof TintableBackgroundView) {
            Common.Log("Yeah, it is!");
        } else {
            Common.Log("Oh no, thats bad");
        }
        ((AppCompatButton) getObject()).setSupportBackgroundTintList(getColorStateList(Color));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void SetButtonColors(int PressedColor, int EnabledColor, int DisabledColor) {
        int[] states = ((Button) getObject()).getDrawableState();
        Common.Log("-Start XXX-");
        for (int i : states) {
            Common.Log("State: " + i);
        }
        Common.Log("-End XXX-");
        if (((AppCompatButton) getObject()) instanceof TintableBackgroundView) {
            Common.Log("Yeah, it is!");
        } else {
            Common.Log("Oh no, thats bad");
        }
        ((AppCompatButton) getObject()).setSupportBackgroundTintList(new ColorStateList(new int[][]{new int[]{StateListDrawable.State_Disabled}, new int[]{16842919}, new int[]{16842908}, new int[]{0}}, new int[]{DisabledColor, PressedColor, EnabledColor, EnabledColor}));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private ColorStateList getColorStateList(int backgroundColor) {
        int numStates = Build.VERSION.SDK_INT < 21 ? 4 : 2;
        int[][] states = new int[numStates][];
        int[] colors = new int[numStates];
        states[0] = DISABLED_STATE_SET;
        colors[0] = getDisabledButtonBackgroundColor(((Button) getObject()).getContext());
        int i = 0 + 1;
        if (Build.VERSION.SDK_INT < 21) {
            int highlightedBackgroundColor = getHighlightedBackgroundColor(((Button) getObject()).getContext(), backgroundColor);
            states[i] = PRESSED_STATE_SET;
            colors[i] = highlightedBackgroundColor;
            int i2 = i + 1;
            states[i2] = FOCUSED_STATE_SET;
            colors[i2] = highlightedBackgroundColor;
            i = i2 + 1;
        }
        states[i] = EMPTY_STATE_SET;
        colors[i] = backgroundColor;
        return new ColorStateList(states, colors);
    }

    private static int getDisabledButtonBackgroundColor(Context context) {
        TypedValue tv = new TypedValue();
        context.getTheme().resolveAttribute(android.R.attr.disabledAlpha, tv, true);
        float disabledAlpha = tv.getFloat();
        int colorButtonNormal = getThemeAttrColor(context, R.attr.colorButtonNormal);
        int originalAlpha = Color.alpha(colorButtonNormal);
        return ColorUtils.setAlphaComponent(colorButtonNormal, Math.round(originalAlpha * disabledAlpha));
    }

    private static int getHighlightedBackgroundColor(Context context, int backgroundColor) {
        int colorControlHighlight = getThemeAttrColor(context, R.attr.colorControlHighlight);
        return ColorUtils.compositeColors(colorControlHighlight, backgroundColor);
    }

    private static int getThemeAttrColor(Context context, int attr) {
        TypedArray array = context.obtainStyledAttributes((AttributeSet) null, new int[]{attr});
        try {
            return array.getColor(0, 0);
        } finally {
            array.recycle();
        }
    }

    private static ColorStateList getButtonColorStateList(int accentColor) {
        float[] colorHSV = new float[3];
        Color.colorToHSV(accentColor, colorHSV);
        colorHSV[2] = colorHSV[2] * 0.9f;
        int darkerAccent = Color.HSVToColor(colorHSV);
        int disabledColor = Color.rgb(221, 221, 221);
        return new ColorStateList(new int[][]{new int[]{StateListDrawable.State_Disabled}, new int[]{StateListDrawable.State_Disabled}, new int[]{16842910}}, new int[]{darkerAccent, disabledColor, accentColor});
    }

    private static void setBackgroundTintAppCompat(View button, ColorStateList colorStateList) {
        button.getBackground();
        if (Build.VERSION.SDK_INT >= 21) {
            if (button instanceof AppCompatButton) {
                ViewCompat.setBackgroundTintList((AppCompatButton) button, colorStateList);
                return;
            } else {
                ViewCompat.setBackgroundTintList((AppCompatButton) button, colorStateList);
                return;
            }
        }
        ViewCompat.setBackgroundTintList((AppCompatButton) button, colorStateList);
    }

    @Override // anywheresoftware.b4a.keywords.Common.DesignerCustomView
    @BA.Hide
    public void _initialize(BA ba, Object activityClass, String EventName) {
        Initialize(ba, EventName);
    }

    @Override // anywheresoftware.b4a.objects.ViewWrapper
    public void Invalidate2(Rect Rect) {
        super.Invalidate2(Rect);
    }

    @Override // anywheresoftware.b4a.objects.ViewWrapper
    public void Invalidate3(int Left, int Top, int Right, int Bottom) {
        super.Invalidate3(Left, Top, Right, Bottom);
    }

    @Override // anywheresoftware.b4a.objects.ViewWrapper
    public void SetColorAnimated(int Duration, int FromColor, int ToColor) {
        super.SetColorAnimated(Duration, FromColor, ToColor);
    }

    @Override // anywheresoftware.b4a.objects.ViewWrapper
    public void SetVisibleAnimated(int Duration, boolean Visible) {
        super.SetVisibleAnimated(Duration, Visible);
    }

    @Override // anywheresoftware.b4a.objects.ViewWrapper
    public void SetLayoutAnimated(int Duration, int Left, int Top, int Width, int Height) {
        super.SetLayoutAnimated(Duration, Left, Top, Width, Height);
    }

    @Override // anywheresoftware.b4a.objects.ViewWrapper
    public void SetLayout(int Left, int Top, int Width, int Height) {
        super.SetLayout(Left, Top, Width, Height);
    }

    @Override // anywheresoftware.b4a.objects.ViewWrapper
    public void setLeft(int Left) {
        super.setLeft(Left);
    }

    @Override // anywheresoftware.b4a.objects.ViewWrapper
    public int getLeft() {
        return super.getLeft();
    }

    @Override // anywheresoftware.b4a.objects.ViewWrapper
    public void setTop(int Top) {
        super.setTop(Top);
    }

    @Override // anywheresoftware.b4a.objects.ViewWrapper
    public int getTop() {
        return super.getTop();
    }

    @Override // anywheresoftware.b4a.objects.ViewWrapper
    public void setWidth(int Width) {
        super.setWidth(Width);
    }

    @Override // anywheresoftware.b4a.objects.ViewWrapper
    public int getWidth() {
        return super.getWidth();
    }

    @Override // anywheresoftware.b4a.objects.ViewWrapper
    public void setHeight(int Height) {
        super.setHeight(Height);
    }

    @Override // anywheresoftware.b4a.objects.ViewWrapper
    public int getHeight() {
        return super.getHeight();
    }
}

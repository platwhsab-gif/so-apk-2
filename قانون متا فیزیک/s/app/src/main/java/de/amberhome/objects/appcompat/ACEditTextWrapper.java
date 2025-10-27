package de.amberhome.objects.appcompat;

import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.support.v4.graphics.drawable.DrawableCompat;
import android.support.v7.widget.AppCompatEditText;
import android.view.View;
import android.widget.EditText;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.keywords.Common;
import anywheresoftware.b4a.objects.CustomViewWrapper;
import anywheresoftware.b4a.objects.EditTextWrapper;
import anywheresoftware.b4a.objects.LabelWrapper;
import anywheresoftware.b4a.objects.PanelWrapper;
import anywheresoftware.b4a.objects.collections.Map;
import anywheresoftware.b4a.objects.drawable.StateListDrawable;

@BA.ActivityObject
@BA.ShortName("ACEditText")
/* loaded from: classes.dex */
public class ACEditTextWrapper extends EditTextWrapper implements Common.DesignerCustomView {
    @Override // anywheresoftware.b4a.objects.EditTextWrapper, anywheresoftware.b4a.objects.ViewWrapper
    @BA.Hide
    public void innerInitialize(BA ba, String eventName, boolean keepOldObject) {
        if (!keepOldObject) {
            setObject(new AppCompatEditText(ba.context));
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
        setEnabled(base.getEnabled());
        if (props.Get("InputType") != null) {
            if (((String) props.Get("InputType")) == "DECIMAL") {
                ((EditText) getObject()).setInputType(12290);
            } else if (((String) props.Get("InputType")) == "NONE") {
                ((EditText) getObject()).setInputType(0);
            } else if (((String) props.Get("InputType")) == "NUMBERS") {
                ((EditText) getObject()).setInputType(2);
            } else if (((String) props.Get("InputType")) == "PHONE") {
                ((EditText) getObject()).setInputType(3);
            } else {
                ((EditText) getObject()).setInputType(1);
            }
        }
        if (props.Get("HintColor") != null && ((Integer) props.Get("HintColor")).intValue() != -984833) {
            ((AppCompatEditText) getObject()).setHintTextColor(((Integer) props.Get("HintColor")).intValue());
        }
        if (props.Get("Hint") != null) {
            setHint((String) props.Get("Hint"));
        }
        if (props.Get("ForceDoneButton") != null) {
            setForceDoneButton(((Boolean) props.Get("ForceDoneButton")).booleanValue());
        }
        if (props.Get("WordWrap") != null) {
            setWrap(((Boolean) props.Get("WordWrap")).booleanValue());
        }
        if (props.Get("SingleLine") != null) {
            setSingleLine(((Boolean) props.Get("SingleLine")).booleanValue());
        }
        if (props.Get("PasswordMode") != null) {
            setPasswordMode(((Boolean) props.Get("PasswordMode")).booleanValue());
        }
        CustomViewWrapper.replaceBaseWithView2(base, (View) getObject());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setTintColor(int DefaultColor, int FocusedColor, int DisabledColor) {
        setBackgroundTintAppCompat((AppCompatEditText) getObject(), createColorStateList(DefaultColor, FocusedColor, DisabledColor));
    }

    private ColorStateList createColorStateList(int DefaultColor, int FocusedColor, int DisabledColor) {
        int[][] states = {new int[]{16842908}, new int[]{StateListDrawable.State_Disabled}, new int[0]};
        int[] colors = {FocusedColor, DisabledColor, DefaultColor};
        return new ColorStateList(states, colors);
    }

    private static void setBackgroundTintAppCompat(EditText editText, ColorStateList colorStateList) {
        if (editText instanceof AppCompatEditText) {
            ((AppCompatEditText) editText).setSupportBackgroundTintList(colorStateList);
        } else {
            if (Build.VERSION.SDK_INT >= 21) {
                editText.setBackgroundTintList(colorStateList);
                return;
            }
            Drawable d = DrawableCompat.wrap(editText.getBackground());
            DrawableCompat.setTintList(d, colorStateList);
            editText.setBackgroundDrawable(d);
        }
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

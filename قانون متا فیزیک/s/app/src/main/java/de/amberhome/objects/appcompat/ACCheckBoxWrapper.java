package de.amberhome.objects.appcompat;

import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.support.v4.widget.CompoundButtonCompat;
import android.support.v7.widget.AppCompatCheckBox;
import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.keywords.Common;
import anywheresoftware.b4a.objects.CompoundButtonWrapper;
import anywheresoftware.b4a.objects.CustomViewWrapper;
import anywheresoftware.b4a.objects.LabelWrapper;
import anywheresoftware.b4a.objects.PanelWrapper;
import anywheresoftware.b4a.objects.collections.Map;
import anywheresoftware.b4a.objects.drawable.StateListDrawable;

@BA.ActivityObject
@BA.ShortName("ACCheckBox")
/* loaded from: classes.dex */
public class ACCheckBoxWrapper extends CompoundButtonWrapper.CheckBoxWrapper implements Common.DesignerCustomView {
    @Override // anywheresoftware.b4a.objects.ViewWrapper
    public void Initialize(BA ba, String EventName) {
        super.Initialize(ba, EventName);
    }

    @Override // anywheresoftware.b4a.objects.CompoundButtonWrapper.CheckBoxWrapper, anywheresoftware.b4a.objects.CompoundButtonWrapper, anywheresoftware.b4a.objects.ViewWrapper
    @BA.Hide
    public void innerInitialize(BA ba, String eventName, boolean keepOldObject) {
        if (!keepOldObject) {
            setObject(new AppCompatCheckBox(ba.context));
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
        if (props.Get("Checked") != null) {
            ((CheckBox) getObject()).setChecked(((Boolean) props.Get("Checked")).booleanValue());
        }
        CustomViewWrapper.replaceBaseWithView2(base, (View) getObject());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void SetCheckBoxColors(int EnabledColor, int CheckedColor, int DisabledColor) {
        CompoundButtonCompat.setButtonTintList((CompoundButton) getObject(), getCheckBoxTintList(EnabledColor, CheckedColor, DisabledColor));
    }

    private ColorStateList getCheckBoxTintList(int EnabledColor, int CheckedColor, int DisabledColor) {
        ColorStateList colorStateList = new ColorStateList(new int[][]{new int[]{StateListDrawable.State_Disabled}, new int[]{16842912}, new int[]{16842910}}, new int[]{DisabledColor, CheckedColor, EnabledColor});
        return colorStateList;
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

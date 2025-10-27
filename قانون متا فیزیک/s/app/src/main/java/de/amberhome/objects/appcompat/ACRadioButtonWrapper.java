package de.amberhome.objects.appcompat;

import android.graphics.Rect;
import android.support.v7.widget.AppCompatRadioButton;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.CompoundButton;
import android.widget.RadioButton;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.keywords.Common;
import anywheresoftware.b4a.objects.CompoundButtonWrapper;
import anywheresoftware.b4a.objects.CustomViewWrapper;
import anywheresoftware.b4a.objects.LabelWrapper;
import anywheresoftware.b4a.objects.PanelWrapper;
import anywheresoftware.b4a.objects.collections.Map;

@BA.ActivityObject
@BA.ShortName("ACRadioButton")
/* loaded from: classes.dex */
public class ACRadioButtonWrapper extends CompoundButtonWrapper.RadioButtonWrapper implements Common.DesignerCustomView {
    @Override // anywheresoftware.b4a.objects.ViewWrapper
    public void Initialize(BA ba, String EventName) {
        super.Initialize(ba, EventName);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // anywheresoftware.b4a.objects.CompoundButtonWrapper.RadioButtonWrapper, anywheresoftware.b4a.objects.CompoundButtonWrapper, anywheresoftware.b4a.objects.ViewWrapper
    @BA.Hide
    public void innerInitialize(BA ba, String eventName, boolean keepOldObject) {
        if (!keepOldObject) {
            setObject(new AppCompatRadioButton(ba.context));
        }
        super.innerInitialize(ba, eventName, true);
        ((RadioButton) getObject()).setOnCheckedChangeListener(new RadioButtonListener(eventName, ba, (RadioButton) getObject()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // anywheresoftware.b4a.keywords.Common.DesignerCustomView
    public void DesignerCreateView(PanelWrapper base, LabelWrapper label, Map props) {
        setText((CharSequence) label.getText());
        setTypeface(label.getTypeface());
        setTextSize(label.getTextSize());
        setTextColor(label.getTextColor());
        setGravity(label.getGravity());
        setTag(base.getTag());
        setVisible(base.getVisible());
        setEnabled(base.getEnabled());
        if (props.Get("Checked") != null) {
            ((RadioButton) getObject()).setChecked(((Boolean) props.Get("Checked")).booleanValue());
        }
        CustomViewWrapper.replaceBaseWithView(base, (View) getObject());
    }

    private static class RadioButtonListener implements CompoundButton.OnCheckedChangeListener {
        private BA ba;
        private RadioButton current;
        private String eventName;

        public RadioButtonListener(String eventName, BA ba, RadioButton current) {
            this.eventName = eventName;
            this.ba = ba;
            this.current = current;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            if (isChecked) {
                ViewParent vp = this.current.getParent();
                if (vp instanceof ViewGroup) {
                    ViewGroup vg = (ViewGroup) vp;
                    for (int i = 0; i < vg.getChildCount(); i++) {
                        View v = vg.getChildAt(i);
                        if ((v instanceof RadioButton) && v != this.current) {
                            RadioButton rb = (RadioButton) v;
                            if (rb.isChecked()) {
                                rb.setChecked(false);
                            }
                        }
                    }
                }
                if (this.eventName.length() > 0) {
                    this.ba.raiseEvent2(this.current, false, this.eventName + "_checkedchange", false, Boolean.valueOf(isChecked));
                }
            }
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

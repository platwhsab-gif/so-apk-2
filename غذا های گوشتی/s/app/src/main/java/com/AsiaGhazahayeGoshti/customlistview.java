package com.AsiaGhazahayeGoshti;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import anywheresoftware.b4a.AbsObjectWrapper;
import anywheresoftware.b4a.B4AClass;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.agraham.reflection.Reflection;
import anywheresoftware.b4a.keywords.Bit;
import anywheresoftware.b4a.keywords.Common;
import anywheresoftware.b4a.keywords.constants.Colors;
import anywheresoftware.b4a.keywords.constants.Gravity;
import anywheresoftware.b4a.objects.ConcreteViewWrapper;
import anywheresoftware.b4a.objects.LabelWrapper;
import anywheresoftware.b4a.objects.PanelWrapper;
import anywheresoftware.b4a.objects.ScrollViewWrapper;
import anywheresoftware.b4a.objects.StringUtils;
import anywheresoftware.b4a.objects.collections.List;
import anywheresoftware.b4a.objects.drawable.ColorDrawable;
import anywheresoftware.b4a.objects.drawable.StateListDrawable;
import b4a.example.dateutils;
import java.lang.reflect.Method;
import java.util.HashMap;

/* loaded from: classes.dex */
public class customlistview extends B4AClass.ImplB4AClass implements BA.SubDelegator {
    private static HashMap<String, Method> htSubs;
    public Common __c = null;
    public ScrollViewWrapper _vvvvvvvvvvv7 = null;
    public List _vvvvvvvvvvv0 = null;
    public List _vvvvvvvvvvvv1 = null;
    public float _vvvvvvvvvvvv2 = 0.0f;
    public Object _vvvvvvvvvvvv3 = null;
    public String _vvvvvvvvvvvv4 = "";
    public Object _vvvvvvvvvvvv5 = null;
    public StringUtils _vvvvvvvvvvvv6 = null;
    public int _vvvvvvvvvvvv7 = 0;
    public int _vvvvvvvvvvvv0 = 0;
    public int _vvvvvvvvvvvvv1 = 0;
    public dateutils _vvvvvvvvv5 = null;
    public main _vvvvvvvvv6 = null;
    public content _vvvvvvvvv7 = null;
    public info _vvvvvvvvv0 = null;
    public reference _vvvvvvvvvv1 = null;
    public set_font _set_font = null;
    public splash _vvvvvvvvvv2 = null;

    private void innerInitialize(BA ba) throws Exception {
        if (this.ba == null) {
            this.ba = new BA(ba, this, htSubs, "com.AsiaGhazahayeGoshti.customlistview");
            if (htSubs == null) {
                this.ba.loadHtSubs(getClass());
                htSubs = this.ba.htSubs;
            }
            if (BA.isShellModeRuntimeCheck(this.ba)) {
                this.ba.raiseEvent2(null, true, "CREATE", true, "com.AsiaGhazahayeGoshti.customlistview", this.ba);
                return;
            }
        }
        this.ba.raiseEvent2(null, true, "class_globals", false, new Object[0]);
    }

    public String _vvvvvvvvvv3(PanelWrapper panelWrapper, int i, Object obj) throws Exception {
        _vvvvvvvvvvv3(this._vvvvvvvvvvv0.getSize(), panelWrapper, i, obj);
        return "";
    }

    public String _vvvvvvvvvv4(String str, Object obj) throws Exception {
        _vvvvvvvvvvv4(this._vvvvvvvvvvv0.getSize(), str, obj);
        return "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ConcreteViewWrapper _vvvvvvvvvv5() throws Exception {
        return (ConcreteViewWrapper) AbsObjectWrapper.ConvertToWrapper(new ConcreteViewWrapper(), (View) this._vvvvvvvvvvv7.getObject());
    }

    public String _class_globals() throws Exception {
        this._vvvvvvvvvvv7 = new ScrollViewWrapper();
        this._vvvvvvvvvvv0 = new List();
        this._vvvvvvvvvvvv1 = new List();
        this._vvvvvvvvvvvv2 = 0.0f;
        this._vvvvvvvvvvvv3 = new Object();
        this._vvvvvvvvvvvv4 = "";
        this._vvvvvvvvvvvv5 = new Object();
        this._vvvvvvvvvvvv6 = new StringUtils();
        this._vvvvvvvvvvvv7 = 0;
        this._vvvvvvvvvvvv0 = 0;
        this._vvvvvvvvvvvvv1 = 0;
        return "";
    }

    public String _vvvvvvvvvv6() throws Exception {
        this._vvvvvvvvvvv0.Clear();
        this._vvvvvvvvvvvv1.Clear();
        this._vvvvvvvvvvv7.getPanel().setHeight(0);
        for (int numberOfViews = this._vvvvvvvvvvv7.getPanel().getNumberOfViews() - 1; numberOfViews >= 0; numberOfViews = (numberOfViews + 0) - 1) {
            this._vvvvvvvvvvv7.getPanel().RemoveViewAt(numberOfViews);
        }
        return "";
    }

    public String _vvvvvvvvvv7(ConcreteViewWrapper concreteViewWrapper) throws Exception {
        Reflection reflection = new Reflection();
        new Object();
        Object obj = new Object();
        Object object = concreteViewWrapper.getObject();
        while (true) {
            boolean z = object instanceof ViewGroup;
            Common common = this.__c;
            if (!z || !this._vvvvvvvvvvv7.getPanel().equals((ViewGroup) object)) {
                reflection.Target = object;
                obj = object;
                object = reflection.RunMethod("getParent");
            } else {
                concreteViewWrapper.setObject((View) obj);
                return BA.ObjectToString(concreteViewWrapper.getTag());
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PanelWrapper _vvvvvvvvvv0(int i) throws Exception {
        PanelWrapper panelWrapper = new PanelWrapper();
        panelWrapper.setObject((ViewGroup) this._vvvvvvvvvvvv1.Get(i));
        return (PanelWrapper) AbsObjectWrapper.ConvertToWrapper(new PanelWrapper(), (ViewGroup) panelWrapper.GetView(0).getObject());
    }

    public int _vvvvvvvvvvv1() throws Exception {
        return this._vvvvvvvvvvv0.getSize();
    }

    public Object _vvvvvvvvvvv2(int i) throws Exception {
        return this._vvvvvvvvvvv0.Get(i);
    }

    public String _initialize(BA ba, Object obj, String str) throws Exception {
        innerInitialize(ba);
        this._vvvvvvvvvvv7.Initialize2(this.ba, 0, "sv");
        this._vvvvvvvvvvv0.Initialize();
        this._vvvvvvvvvvvv1.Initialize();
        Common common = this.__c;
        this._vvvvvvvvvvvv2 = Common.DipToCurrent(2);
        this._vvvvvvvvvvvv4 = str;
        this._vvvvvvvvvvvv5 = obj;
        this._vvvvvvvvvvv7.setColor(-2500642);
        Reflection reflection = new Reflection();
        int iObjectToNumber = (int) BA.ObjectToNumber(reflection.GetStaticField("android.R$drawable", "list_selector_background"));
        reflection.Target = reflection.GetContext(this.ba);
        reflection.Target = reflection.RunMethod("getResources");
        this._vvvvvvvvvvvv3 = reflection.RunMethod2("getDrawable", BA.NumberToString(iObjectToNumber), "java.lang.int");
        Common common2 = this.__c;
        Colors colors = Common.Colors;
        this._vvvvvvvvvvvv0 = -1;
        this._vvvvvvvvvvvv7 = 16;
        Common common3 = this.__c;
        Colors colors2 = Common.Colors;
        this._vvvvvvvvvvvvv1 = -16777216;
        return "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String _vvvvvvvvvvv3(int i, PanelWrapper panelWrapper, int i2, Object obj) throws Exception {
        int top;
        int height;
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.Initialize();
        stateListDrawable.AddState(16842919, (Drawable) this._vvvvvvvvvvvv3);
        stateListDrawable.AddCatchAllState(panelWrapper.getBackground());
        PanelWrapper panelWrapper2 = new PanelWrapper();
        panelWrapper2.Initialize(this.ba, "panel");
        panelWrapper2.setBackground(stateListDrawable.getObject());
        ColorDrawable colorDrawable = new ColorDrawable();
        Common common = this.__c;
        Colors colors = Common.Colors;
        colorDrawable.Initialize(0, 0);
        panelWrapper.setBackground(colorDrawable.getObject());
        panelWrapper2.AddView((View) panelWrapper.getObject(), 0, 0, this._vvvvvvvvvvv7.getWidth(), i2);
        panelWrapper2.setTag(Integer.valueOf(i));
        if (i == this._vvvvvvvvvvv0.getSize()) {
            this._vvvvvvvvvvv0.Add(obj);
            this._vvvvvvvvvvvv1.Add(panelWrapper2.getObject());
            if (i == 0) {
                height = (int) this._vvvvvvvvvvvv2;
            } else {
                height = this._vvvvvvvvvvv7.getPanel().getHeight();
            }
            this._vvvvvvvvvvv7.getPanel().AddView((View) panelWrapper2.getObject(), 0, height, this._vvvvvvvvvvv7.getWidth(), i2);
        } else {
            if (i == 0) {
                top = (int) this._vvvvvvvvvvvv2;
            } else {
                new PanelWrapper().setObject((ViewGroup) this._vvvvvvvvvvvv1.Get(i - 1));
                top = (int) (r3.getTop() + r3.getHeight() + this._vvvvvvvvvvvv2);
            }
            PanelWrapper panelWrapper3 = new PanelWrapper();
            int size = this._vvvvvvvvvvvv1.getSize() - 1;
            for (int i3 = i; i3 <= size; i3 = i3 + 0 + 1) {
                panelWrapper3.setObject((ViewGroup) this._vvvvvvvvvvvv1.Get(i3));
                panelWrapper3.setTop((int) (panelWrapper3.getTop() + i2 + this._vvvvvvvvvvvv2));
                panelWrapper3.setTag(Integer.valueOf(i3 + 1));
            }
            this._vvvvvvvvvvv0.InsertAt(i, obj);
            this._vvvvvvvvvvvv1.InsertAt(i, panelWrapper2.getObject());
            this._vvvvvvvvvvv7.getPanel().AddView((View) panelWrapper2.getObject(), 0, top, this._vvvvvvvvvvv7.getWidth(), i2);
        }
        this._vvvvvvvvvvv7.getPanel().setHeight((int) (this._vvvvvvvvvvv7.getPanel().getHeight() + i2 + this._vvvvvvvvvvvv2));
        if (this._vvvvvvvvvvv0.getSize() == 1) {
            this._vvvvvvvvvvv7.getPanel().setHeight((int) (this._vvvvvvvvvvv7.getPanel().getHeight() + this._vvvvvvvvvvvv2));
            return "";
        }
        return "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String _vvvvvvvvvvv4(int i, String str, Object obj) throws Exception {
        PanelWrapper panelWrapper = new PanelWrapper();
        panelWrapper.Initialize(this.ba, "");
        LabelWrapper labelWrapper = new LabelWrapper();
        labelWrapper.Initialize(this.ba, "");
        Common common = this.__c;
        Bit bit = Common.Bit;
        Common common2 = this.__c;
        Gravity gravity = Common.Gravity;
        Common common3 = this.__c;
        Gravity gravity2 = Common.Gravity;
        labelWrapper.setGravity(Bit.Or(16, 3));
        View view = (View) labelWrapper.getObject();
        Common common4 = this.__c;
        int iDipToCurrent = Common.DipToCurrent(5);
        Common common5 = this.__c;
        int iDipToCurrent2 = Common.DipToCurrent(2);
        int width = this._vvvvvvvvvvv7.getWidth();
        Common common6 = this.__c;
        int iDipToCurrent3 = width - Common.DipToCurrent(5);
        Common common7 = this.__c;
        panelWrapper.AddView(view, iDipToCurrent, iDipToCurrent2, iDipToCurrent3, Common.DipToCurrent(20));
        labelWrapper.setText(str);
        labelWrapper.setTextSize(this._vvvvvvvvvvvv7);
        labelWrapper.setTextColor(this._vvvvvvvvvvvv0);
        panelWrapper.setColor(this._vvvvvvvvvvvvv1);
        int iMeasureMultilineTextHeight = this._vvvvvvvvvvvv6.MeasureMultilineTextHeight((TextView) labelWrapper.getObject(), str);
        Common common8 = this.__c;
        Common common9 = this.__c;
        labelWrapper.setHeight((int) Common.Max(Common.DipToCurrent(50), iMeasureMultilineTextHeight));
        int height = labelWrapper.getHeight();
        Common common10 = this.__c;
        _vvvvvvvvvvv3(i, panelWrapper, height + Common.DipToCurrent(2), obj);
        return "";
    }

    public String _vvvvvvvvvvv5(int i) throws Exception {
        PanelWrapper panelWrapper = new PanelWrapper();
        Common common = this.__c;
        int iMin = (int) Common.Min(i - 1, this._vvvvvvvvvvv0.getSize() - 1);
        int height = 0;
        for (int i2 = 0; i2 <= iMin; i2 = i2 + 0 + 1) {
            panelWrapper.setObject((ViewGroup) this._vvvvvvvvvvvv1.Get(i2));
            height = (int) (panelWrapper.getHeight() + height + this._vvvvvvvvvvvv2);
        }
        this._vvvvvvvvvvv7.setScrollPosition(height);
        Common common2 = this.__c;
        Common.DoEvents();
        this._vvvvvvvvvvv7.setScrollPosition(height);
        Common common3 = this.__c;
        Common.DoEvents();
        return "";
    }

    public String _panel_click() throws Exception {
        Common common = this.__c;
        if (Common.SubExists(this.ba, this._vvvvvvvvvvvv5, this._vvvvvvvvvvvv4 + "_ItemClick")) {
            ConcreteViewWrapper concreteViewWrapper = new ConcreteViewWrapper();
            Common common2 = this.__c;
            concreteViewWrapper.setObject((View) Common.Sender(this.ba));
            Common common3 = this.__c;
            Common.CallSubNew3(this.ba, this._vvvvvvvvvvvv5, this._vvvvvvvvvvvv4 + "_ItemClick", concreteViewWrapper.getTag(), this._vvvvvvvvvvv0.Get((int) BA.ObjectToNumber(concreteViewWrapper.getTag())));
            return "";
        }
        return "";
    }

    public String _vvvvvvvvvvv6(int i) throws Exception {
        PanelWrapper panelWrapper = new PanelWrapper();
        PanelWrapper panelWrapper2 = new PanelWrapper();
        panelWrapper.setObject((ViewGroup) this._vvvvvvvvvvvv1.Get(i));
        int size = this._vvvvvvvvvvv0.getSize() - 1;
        for (int i2 = i + 1; i2 <= size; i2 = i2 + 0 + 1) {
            panelWrapper2.setObject((ViewGroup) this._vvvvvvvvvvvv1.Get(i2));
            panelWrapper2.setTag(Integer.valueOf(i2 - 1));
            panelWrapper2.setTop((int) ((panelWrapper2.getTop() - panelWrapper.getHeight()) - this._vvvvvvvvvvvv2));
        }
        this._vvvvvvvvvvv7.getPanel().setHeight((int) ((this._vvvvvvvvvvv7.getPanel().getHeight() - panelWrapper.getHeight()) - this._vvvvvvvvvvvv2));
        this._vvvvvvvvvvv0.RemoveAt(i);
        this._vvvvvvvvvvvv1.RemoveAt(i);
        panelWrapper.RemoveView();
        return "";
    }

    @Override // anywheresoftware.b4a.BA.SubDelegator
    public Object callSub(String str, Object obj, Object[] objArr) throws Exception {
        BA.senderHolder.set(obj);
        return BA.SubDelegator.SubNotFound;
    }
}

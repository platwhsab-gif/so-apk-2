package com.AsiaDastanEnsanhayeMovafagh;

import android.view.View;
import android.view.ViewGroup;
import anywheresoftware.b4a.B4AClass;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.agraham.reflection.Reflection;
import anywheresoftware.b4a.keywords.Common;
import anywheresoftware.b4a.keywords.DateTime;
import anywheresoftware.b4a.objects.ConcreteViewWrapper;
import anywheresoftware.b4a.objects.PanelWrapper;
import b4a.example.dateutils;
import java.lang.reflect.Method;
import java.util.HashMap;

/* loaded from: classes.dex */
public class clsslidingsidebar extends B4AClass.ImplB4AClass implements BA.SubDelegator {
    private static HashMap<String, Method> htSubs;
    public Common __c = null;
    public PanelWrapper _vvvvv0 = null;
    public PanelWrapper _vvvvvv1 = null;
    public PanelWrapper _vvvvvv2 = null;
    public PanelWrapper _vvvvvv3 = null;
    public byte _vvvvvv4 = 0;
    public byte _vvvvvv5 = 0;
    public float _vvvvvv6 = 0.0f;
    public byte _vvvvvv7 = 0;
    public boolean _vvvvvv0 = false;
    public int _vvvvvvv1 = 0;
    public int _vvvvvvv2 = 0;
    public boolean _vvvvvvv3 = false;
    public boolean _vvvvvvv4 = false;
    public int _vvvvvvv5 = 0;
    public int _vvvvvvv6 = 0;
    public int _vvvvvvv7 = 0;
    public int _vvvvvvv0 = 0;
    public int _vvvvvvvv1 = 0;
    public int _vvvvvvvv2 = 0;
    public ConcreteViewWrapper _vvvvvvvv3 = null;
    public byte _vvvvvvvv4 = 0;
    public String _vvvvvvvv5 = "";
    public String _vvvvvvvv6 = "";
    public String _vvvvvvvv7 = "";
    public Object _vvvvvvvv0 = null;
    public boolean _from_open = false;
    public boolean _from_close = false;
    public boolean _open_anim = false;
    public boolean _close_anim = false;
    public byte _vvvvvvvvv1 = 0;
    public byte _vvvvvvvvv2 = 0;
    public dateutils _vvvvvvvvv3 = null;
    public main _vvvvvvvvv4 = null;
    public content _vvvvvvvvv5 = null;
    public info _vvvvvvvvv6 = null;
    public reference _vvvvvvvvv7 = null;
    public set_font _set_font = null;
    public splash _vvvvvvvvv0 = null;

    private void innerInitialize(BA ba) throws Exception {
        if (this.ba == null) {
            this.ba = new BA(ba, this, htSubs, "com.AsiaDastanEnsanhayeMovafagh.clsslidingsidebar");
            if (htSubs == null) {
                this.ba.loadHtSubs(getClass());
                htSubs = this.ba.htSubs;
            }
            if (BA.isShellModeRuntimeCheck(this.ba)) {
                this.ba.raiseEvent2(null, true, "CREATE", true, "com.AsiaDastanEnsanhayeMovafagh.clsslidingsidebar", this.ba);
                return;
            }
        }
        this.ba.raiseEvent2(null, true, "class_globals", false, new Object[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String _vvv0(ConcreteViewWrapper concreteViewWrapper, int i, int i2, int i3, byte b) throws Exception {
        if (concreteViewWrapper == null) {
            return "";
        }
        this._vvvvvvvv3 = concreteViewWrapper;
        switch (BA.switchObjectToInt(Byte.valueOf(this._vvvvvv4), (byte) 0, (byte) 1, (byte) 2, (byte) 3)) {
            case 0:
                this._vvvvvv3.AddView((View) concreteViewWrapper.getObject(), this._vvvvv0.getLeft(), i, i2, i3);
                break;
            case 1:
                this._vvvvvv3.AddView((View) concreteViewWrapper.getObject(), (this._vvvvv0.getLeft() + this._vvvvv0.getWidth()) - i2, i, i2, i3);
                break;
            case 2:
                this._vvvvvv3.AddView((View) concreteViewWrapper.getObject(), i, this._vvvvv0.getTop(), i2, i3);
                break;
            case 3:
                this._vvvvvv3.AddView((View) concreteViewWrapper.getObject(), i, (this._vvvvv0.getTop() + this._vvvvv0.getHeight()) - i3, i2, i3);
                break;
        }
        this._vvvvvvvv4 = b;
        Reflection reflection = new Reflection();
        reflection.Target = concreteViewWrapper.getObject();
        reflection.SetOnTouchListener(this.ba, "Gesture_onTouch");
        return "";
    }

    public String _vvvv1(int i) throws Exception {
        switch (BA.switchObjectToInt(Byte.valueOf(this._vvvvvv4), (byte) 0, (byte) 1, (byte) 2, (byte) 3)) {
            case 0:
                if (this._vvvvvv5 > 0) {
                    this._vvvvvv1.setLeft(this._vvvvvvv7 + i);
                }
                if (this._vvvvvv5 < 2) {
                    this._vvvvv0.setLeft(this._vvvvvvvv1 + i);
                }
                if (this._vvvvvv5 == 2) {
                    if (this._vvvvvvvv3.IsInitialized()) {
                        this._vvvvvvvv3.setLeft(this._vvvvvv1.getLeft() + this._vvvvvv1.getWidth());
                    }
                    if (this._vvvvvv2.IsInitialized()) {
                        this._vvvvvv2.setLeft((int) ((this._vvvvvv1.getLeft() + this._vvvvvv1.getWidth()) - (this._vvvvvv2.getWidth() / 2.0d)));
                        break;
                    }
                } else {
                    if (this._vvvvvvvv3.IsInitialized()) {
                        this._vvvvvvvv3.setLeft(this._vvvvv0.getLeft());
                    }
                    if (this._vvvvvv2.IsInitialized()) {
                        this._vvvvvv2.setLeft((int) (this._vvvvv0.getLeft() - (this._vvvvvv2.getWidth() / 2.0d)));
                        break;
                    }
                }
                break;
            case 1:
                if (this._vvvvvv5 > 0) {
                    this._vvvvvv1.setLeft(this._vvvvvvv7 + i);
                }
                if (this._vvvvvv5 < 2) {
                    this._vvvvv0.setLeft(this._vvvvvvvv1 + i);
                }
                if (this._vvvvvv5 == 2) {
                    if (this._vvvvvvvv3.IsInitialized()) {
                        this._vvvvvvvv3.setLeft(this._vvvvvv1.getLeft() - this._vvvvvvvv3.getWidth());
                    }
                    if (this._vvvvvv2.IsInitialized()) {
                        this._vvvvvv2.setLeft((int) (this._vvvvvv1.getLeft() - (this._vvvvvv2.getWidth() / 2.0d)));
                        break;
                    }
                } else {
                    if (this._vvvvvvvv3.IsInitialized()) {
                        this._vvvvvvvv3.setLeft((this._vvvvv0.getLeft() + this._vvvvv0.getWidth()) - this._vvvvvvvv3.getWidth());
                    }
                    if (this._vvvvvv2.IsInitialized()) {
                        this._vvvvvv2.setLeft((int) ((this._vvvvv0.getLeft() + this._vvvvv0.getWidth()) - (this._vvvvvv2.getWidth() / 2.0d)));
                        break;
                    }
                }
                break;
            case 2:
                if (this._vvvvvv5 > 0) {
                    this._vvvvvv1.setTop(this._vvvvvvv0 + i);
                }
                if (this._vvvvvv5 < 2) {
                    this._vvvvv0.setTop(this._vvvvvvvv2 + i);
                }
                if (this._vvvvvv5 == 2) {
                    if (this._vvvvvvvv3.IsInitialized()) {
                        this._vvvvvvvv3.setTop(this._vvvvvv1.getTop() + this._vvvvvv1.getHeight());
                    }
                    if (this._vvvvvv2.IsInitialized()) {
                        this._vvvvvv2.setTop((int) ((this._vvvvvv1.getTop() + this._vvvvvv1.getHeight()) - (this._vvvvvv2.getHeight() / 2.0d)));
                        break;
                    }
                } else {
                    if (this._vvvvvvvv3.IsInitialized()) {
                        this._vvvvvvvv3.setTop(this._vvvvv0.getTop());
                    }
                    if (this._vvvvvv2.IsInitialized()) {
                        this._vvvvvv2.setTop((int) (this._vvvvv0.getTop() - (this._vvvvvv2.getHeight() / 2.0d)));
                        break;
                    }
                }
                break;
            case 3:
                if (this._vvvvvv5 > 0) {
                    this._vvvvvv1.setTop(this._vvvvvvv0 + i);
                }
                if (this._vvvvvv5 < 2) {
                    this._vvvvv0.setTop(this._vvvvvvvv2 + i);
                }
                if (this._vvvvvv5 == 2) {
                    if (this._vvvvvvvv3.IsInitialized()) {
                        this._vvvvvvvv3.setTop(this._vvvvvv1.getTop() - this._vvvvvvvv3.getHeight());
                    }
                    if (this._vvvvvv2.IsInitialized()) {
                        this._vvvvvv2.setTop((int) (this._vvvvvv1.getTop() - (this._vvvvvv2.getHeight() / 2.0d)));
                        break;
                    }
                } else {
                    if (this._vvvvvvvv3.IsInitialized()) {
                        this._vvvvvvvv3.setTop((this._vvvvv0.getTop() + this._vvvvv0.getHeight()) - this._vvvvvvvv3.getHeight());
                    }
                    if (this._vvvvvv2.IsInitialized()) {
                        this._vvvvvv2.setTop((int) ((this._vvvvv0.getTop() + this._vvvvv0.getHeight()) - (this._vvvvvv2.getHeight() / 2.0d)));
                        break;
                    }
                }
                break;
        }
        this._vvvvvvv3 = _vvvv2(this._from_close) != 0;
        return "";
    }

    public String _animatesidebar(boolean z) throws Exception {
        int iAbs;
        int i;
        if (z) {
            int i_vvvv2 = _vvvv2(this._from_close);
            Common common = this.__c;
            this._vvvvvv7 = this._vvvvvvvvv2;
            iAbs = (int) (((float) (Common.Abs(i_vvvv2) / this._vvvvvv1.getWidth())) * this._vvvvvvv2);
            i = i_vvvv2;
        } else {
            int i_vvvv22 = _vvvv2(this._from_open);
            Common common2 = this.__c;
            this._vvvvvv7 = this._vvvvvvvvv1;
            iAbs = (int) (((float) (Common.Abs(i_vvvv22) / this._vvvvvv1.getWidth())) * this._vvvvvvv1);
            i = i_vvvv22;
        }
        if (i == 0) {
            this._vvvvvv7 = (byte) 0;
            _vvvvv7();
            return "";
        }
        this._vvvvvvv7 = this._vvvvvv1.getLeft();
        this._vvvvvvv0 = this._vvvvvv1.getTop();
        this._vvvvvvvv1 = this._vvvvv0.getLeft();
        this._vvvvvvvv2 = this._vvvvv0.getTop();
        Common common3 = this.__c;
        this._vvvvvv0 = false;
        long now = 0;
        Common common4 = this.__c;
        DateTime dateTime = Common.DateTime;
        long now2 = DateTime.getNow() + iAbs;
        while (true) {
            Common common5 = this.__c;
            DateTime dateTime2 = Common.DateTime;
            if (DateTime.getNow() >= now2) {
                break;
            }
            Common common6 = this.__c;
            DateTime dateTime3 = Common.DateTime;
            now = now2 - DateTime.getNow();
            Common common7 = this.__c;
            _vvvv1((int) (Common.Power(1.0d - (now / iAbs), this._vvvvvv6) * i));
            Common common8 = this.__c;
            if (Common.SubExists(this.ba, this._vvvvvvvv0, this._vvvvvvvv7)) {
                Common common9 = this.__c;
                BA ba = this.ba;
                Object obj = this._vvvvvvvv0;
                String str = this._vvvvvvvv7;
                Common common10 = this.__c;
                Common.CallSubNew2(ba, obj, str, Boolean.valueOf(Common.Not(z)));
            }
            Common common11 = this.__c;
            Common.DoEvents();
            if (this._vvvvvv0) {
                now = 0;
                break;
            }
        }
        if (now != 0) {
            _vvvv1(i);
        }
        this._vvvvvv7 = (byte) 0;
        _vvvvv7();
        return "";
    }

    public String _block_touch(int i, float f, float f2) throws Exception {
        return "";
    }

    public String _btn_click(Object obj) throws Exception {
        if (_vvvv0()) {
            if (this._vvvvvv7 == this._vvvvvvvvv2) {
                _vvvvv2();
                return "";
            }
            _vvvv3();
            return "";
        }
        _vvvvv2();
        return "";
    }

    public int _vvvv2(boolean z) throws Exception {
        switch (BA.switchObjectToInt(Byte.valueOf(this._vvvvvv4), (byte) 0, (byte) 1, (byte) 2, (byte) 3)) {
            case 0:
                if (this._vvvvvv5 == 2) {
                    if (z) {
                        return -this._vvvvvv1.getLeft();
                    }
                    return (-this._vvvvvv1.getLeft()) - this._vvvvvv1.getWidth();
                }
                if (z) {
                    return this._vvvvvv1.getWidth() - this._vvvvv0.getLeft();
                }
                return -this._vvvvv0.getLeft();
            case 1:
                if (this._vvvvvv5 == 2) {
                    if (z) {
                        return ((-this._vvvvvv1.getLeft()) + this._vvvvv0.getWidth()) - this._vvvvvv1.getWidth();
                    }
                    return (-this._vvvvvv1.getLeft()) + this._vvvvv0.getWidth();
                }
                if (z) {
                    return (-this._vvvvvv1.getWidth()) - this._vvvvv0.getLeft();
                }
                return -this._vvvvv0.getLeft();
            case 2:
                if (this._vvvvvv5 == 2) {
                    if (z) {
                        return -this._vvvvvv1.getTop();
                    }
                    return (-this._vvvvvv1.getTop()) - this._vvvvvv1.getHeight();
                }
                if (z) {
                    return this._vvvvvv1.getHeight() - this._vvvvv0.getTop();
                }
                return -this._vvvvv0.getTop();
            case 3:
                if (this._vvvvvv5 == 2) {
                    if (z) {
                        return ((-this._vvvvvv1.getTop()) + this._vvvvv0.getHeight()) - this._vvvvvv1.getHeight();
                    }
                    return (-this._vvvvvv1.getTop()) + this._vvvvv0.getHeight();
                }
                if (z) {
                    return (-this._vvvvvv1.getHeight()) - this._vvvvv0.getTop();
                }
                return -this._vvvvv0.getTop();
            default:
                return 0;
        }
    }

    public String _class_globals() throws Exception {
        this._vvvvv0 = new PanelWrapper();
        this._vvvvvv1 = new PanelWrapper();
        this._vvvvvv2 = new PanelWrapper();
        this._vvvvvv3 = new PanelWrapper();
        this._vvvvvv4 = (byte) 0;
        this._vvvvvv5 = (byte) 0;
        this._vvvvvv6 = 0.0f;
        this._vvvvvv7 = (byte) 0;
        this._vvvvvv0 = false;
        this._vvvvvvv1 = 0;
        this._vvvvvvv2 = 0;
        this._vvvvvvv3 = false;
        this._vvvvvvv4 = false;
        this._vvvvvvv5 = 0;
        this._vvvvvvv6 = 0;
        this._vvvvvvv7 = 0;
        this._vvvvvvv0 = 0;
        this._vvvvvvvv1 = 0;
        this._vvvvvvvv2 = 0;
        this._vvvvvvvv3 = new ConcreteViewWrapper();
        this._vvvvvvvv4 = (byte) 0;
        this._vvvvvvvv5 = "";
        this._vvvvvvvv6 = "";
        this._vvvvvvvv7 = "";
        this._vvvvvvvv0 = new Object();
        this._from_open = false;
        Common common = this.__c;
        this._from_open = true;
        this._from_close = false;
        Common common2 = this.__c;
        this._from_close = false;
        this._open_anim = false;
        Common common3 = this.__c;
        this._open_anim = false;
        this._close_anim = false;
        Common common4 = this.__c;
        this._close_anim = true;
        this._vvvvvvvvv1 = (byte) 0;
        this._vvvvvvvvv1 = (byte) 1;
        this._vvvvvvvvv2 = (byte) 0;
        this._vvvvvvvvv2 = (byte) 2;
        return "";
    }

    public String _vvvv3() throws Exception {
        if (this._vvvvvv7 == this._vvvvvvvvv1) {
            Common common = this.__c;
            this._vvvvvv0 = true;
            Common common2 = this.__c;
            Common.CallSubDelayed2(this.ba, this, "AnimateSidebar", Boolean.valueOf(this._close_anim));
            return "";
        }
        if (this._vvvvvv7 == 0) {
            _animatesidebar(this._close_anim);
            return "";
        }
        return "";
    }

    public PanelWrapper _vvvv4() throws Exception {
        return this._vvvvv0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String _vvvv5(boolean z, int i, byte b) throws Exception {
        Common common = this.__c;
        if (Common.Not(z)) {
            if (this._vvvvvv2.IsInitialized()) {
                this._vvvvvv2.RemoveView();
            }
            PanelWrapper panelWrapper = this._vvvvvv2;
            Common common2 = this.__c;
            panelWrapper.setObject((ViewGroup) Common.Null);
            return "";
        }
        if (this._vvvvvv2.IsInitialized()) {
            switch (BA.switchObjectToInt(Byte.valueOf(this._vvvvvv4), (byte) 0, (byte) 1, (byte) 2, (byte) 3)) {
                case 0:
                    this._vvvvvv2.SetLayout((int) (this._vvvvv0.getLeft() - (i / 2.0d)), 0, i, _vvvv6());
                    break;
                case 1:
                    this._vvvvvv2.SetLayout((int) ((this._vvvvv0.getLeft() + this._vvvvv0.getWidth()) - (i / 2.0d)), 0, i, _vvvv6());
                    break;
                case 2:
                    this._vvvvvv2.SetLayout(0, (int) (this._vvvvv0.getTop() - (i / 2.0d)), _vvvv7(), i);
                    break;
                case 3:
                    this._vvvvvv2.SetLayout(0, (int) ((this._vvvvv0.getTop() + this._vvvvv0.getHeight()) - (i / 2.0d)), _vvvv7(), i);
                    break;
            }
        } else {
            this._vvvvvv2.Initialize(this.ba, "");
            switch (BA.switchObjectToInt(Byte.valueOf(this._vvvvvv4), (byte) 0, (byte) 1, (byte) 2, (byte) 3)) {
                case 0:
                    this._vvvvvv3.AddView((View) this._vvvvvv2.getObject(), (int) (this._vvvvv0.getLeft() - (i / 2.0d)), 0, i, _vvvv6());
                    break;
                case 1:
                    this._vvvvvv3.AddView((View) this._vvvvvv2.getObject(), (int) ((this._vvvvv0.getLeft() + this._vvvvv0.getWidth()) - (i / 2.0d)), 0, i, _vvvv6());
                    break;
                case 2:
                    this._vvvvvv3.AddView((View) this._vvvvvv2.getObject(), 0, (int) (this._vvvvv0.getTop() - (i / 2.0d)), _vvvv7(), i);
                    break;
                case 3:
                    this._vvvvvv3.AddView((View) this._vvvvvv2.getObject(), 0, (int) ((this._vvvvv0.getTop() + this._vvvvv0.getHeight()) - (i / 2.0d)), _vvvv7(), i);
                    break;
            }
            Reflection reflection = new Reflection();
            reflection.Target = this._vvvvvv2.getObject();
            reflection.SetOnTouchListener(this.ba, "Gesture_onTouch");
        }
        this._vvvvvvvv4 = b;
        return "";
    }

    public boolean _gesture_ontouch(Object obj, int i, float f, float f2, Object obj2) throws Exception {
        if (i == 0) {
            Common common = this.__c;
            this._vvvvvv0 = true;
            this._vvvvvvv5 = (int) f;
            this._vvvvvvv6 = (int) f2;
        } else if (i == 2) {
            switch (BA.switchObjectToInt(Byte.valueOf(this._vvvvvv4), (byte) 0, (byte) 1, (byte) 2, (byte) 3)) {
                case 0:
                    if (this._vvvvvv5 == 2) {
                        int left = this._vvvvvv1.getLeft();
                        PanelWrapper panelWrapper = this._vvvvvv1;
                        Common common2 = this.__c;
                        double d = -this._vvvvvv1.getWidth();
                        Common common3 = this.__c;
                        panelWrapper.setLeft((int) Common.Max(d, Common.Min((this._vvvvvv1.getLeft() + f) - this._vvvvvvv5, 0.0d)));
                        if (this._vvvvvvvv3.IsInitialized()) {
                            this._vvvvvvvv3.setLeft((this._vvvvvvvv3.getLeft() - left) + this._vvvvvv1.getLeft());
                        }
                        if (this._vvvvvv2.IsInitialized()) {
                            this._vvvvvv2.setLeft((this._vvvvvv2.getLeft() - left) + this._vvvvvv1.getLeft());
                        }
                    } else {
                        int left2 = this._vvvvv0.getLeft();
                        PanelWrapper panelWrapper2 = this._vvvvv0;
                        Common common4 = this.__c;
                        Common common5 = this.__c;
                        panelWrapper2.setLeft((int) Common.Max(0.0d, Common.Min((this._vvvvv0.getLeft() + f) - this._vvvvvvv5, this._vvvvvv1.getWidth())));
                        if (this._vvvvvv5 == 1) {
                            this._vvvvvv1.setLeft(this._vvvvv0.getLeft() - this._vvvvvv1.getWidth());
                        }
                        if (this._vvvvvvvv3.IsInitialized()) {
                            this._vvvvvvvv3.setLeft((this._vvvvvvvv3.getLeft() - left2) + this._vvvvv0.getLeft());
                        }
                        if (this._vvvvvv2.IsInitialized()) {
                            this._vvvvvv2.setLeft((this._vvvvvv2.getLeft() - left2) + this._vvvvv0.getLeft());
                        }
                    }
                    this._vvvvvvv4 = f > ((float) this._vvvvvvv5);
                    break;
                case 1:
                    if (this._vvvvvv5 == 2) {
                        int left3 = this._vvvvvv1.getLeft();
                        PanelWrapper panelWrapper3 = this._vvvvvv1;
                        Common common6 = this.__c;
                        double width = this._vvvvv0.getWidth() - this._vvvvvv1.getWidth();
                        Common common7 = this.__c;
                        panelWrapper3.setLeft((int) Common.Max(width, Common.Min((this._vvvvvv1.getLeft() + f) - this._vvvvvvv5, this._vvvvv0.getWidth())));
                        if (this._vvvvvvvv3.IsInitialized()) {
                            this._vvvvvvvv3.setLeft((this._vvvvvvvv3.getLeft() - left3) + this._vvvvvv1.getLeft());
                        }
                        if (this._vvvvvv2.IsInitialized()) {
                            this._vvvvvv2.setLeft((this._vvvvvv2.getLeft() - left3) + this._vvvvvv1.getLeft());
                        }
                    } else {
                        int left4 = this._vvvvv0.getLeft();
                        PanelWrapper panelWrapper4 = this._vvvvv0;
                        Common common8 = this.__c;
                        double d2 = -this._vvvvvv1.getWidth();
                        Common common9 = this.__c;
                        panelWrapper4.setLeft((int) Common.Max(d2, Common.Min((this._vvvvv0.getLeft() + f) - this._vvvvvvv5, 0.0d)));
                        if (this._vvvvvv5 == 1) {
                            this._vvvvvv1.setLeft(this._vvvvv0.getLeft() + this._vvvvv0.getWidth());
                        }
                        if (this._vvvvvvvv3.IsInitialized()) {
                            this._vvvvvvvv3.setLeft((this._vvvvvvvv3.getLeft() - left4) + this._vvvvv0.getLeft());
                        }
                        if (this._vvvvvv2.IsInitialized()) {
                            this._vvvvvv2.setLeft((this._vvvvvv2.getLeft() - left4) + this._vvvvv0.getLeft());
                        }
                    }
                    this._vvvvvvv4 = f < ((float) this._vvvvvvv5);
                    break;
                case 2:
                    if (this._vvvvvv5 == 2) {
                        int top = this._vvvvvv1.getTop();
                        PanelWrapper panelWrapper5 = this._vvvvvv1;
                        Common common10 = this.__c;
                        double d3 = -this._vvvvvv1.getHeight();
                        Common common11 = this.__c;
                        panelWrapper5.setTop((int) Common.Max(d3, Common.Min((this._vvvvvv1.getTop() + f2) - this._vvvvvvv6, 0.0d)));
                        if (this._vvvvvvvv3.IsInitialized()) {
                            this._vvvvvvvv3.setTop((this._vvvvvvvv3.getTop() - top) + this._vvvvvv1.getTop());
                        }
                        if (this._vvvvvv2.IsInitialized()) {
                            this._vvvvvv2.setTop((this._vvvvvv2.getTop() - top) + this._vvvvvv1.getTop());
                        }
                    } else {
                        int top2 = this._vvvvv0.getTop();
                        PanelWrapper panelWrapper6 = this._vvvvv0;
                        Common common12 = this.__c;
                        Common common13 = this.__c;
                        panelWrapper6.setTop((int) Common.Max(0.0d, Common.Min((this._vvvvv0.getTop() + f2) - this._vvvvvvv6, this._vvvvvv1.getHeight())));
                        if (this._vvvvvv5 == 1) {
                            this._vvvvvv1.setTop(this._vvvvv0.getTop() - this._vvvvvv1.getHeight());
                        }
                        if (this._vvvvvvvv3.IsInitialized()) {
                            this._vvvvvvvv3.setTop((this._vvvvvvvv3.getTop() - top2) + this._vvvvv0.getTop());
                        }
                        if (this._vvvvvv2.IsInitialized()) {
                            this._vvvvvv2.setTop((this._vvvvvv2.getTop() - top2) + this._vvvvv0.getTop());
                        }
                    }
                    this._vvvvvvv4 = f2 > ((float) this._vvvvvvv6);
                    break;
                case 3:
                    if (this._vvvvvv5 == 2) {
                        int top3 = this._vvvvvv1.getTop();
                        PanelWrapper panelWrapper7 = this._vvvvvv1;
                        Common common14 = this.__c;
                        double height = this._vvvvv0.getHeight() - this._vvvvvv1.getHeight();
                        Common common15 = this.__c;
                        panelWrapper7.setTop((int) Common.Max(height, Common.Min((this._vvvvvv1.getTop() + f2) - this._vvvvvvv6, this._vvvvv0.getHeight())));
                        if (this._vvvvvvvv3.IsInitialized()) {
                            this._vvvvvvvv3.setTop((this._vvvvvvvv3.getTop() - top3) + this._vvvvvv1.getTop());
                        }
                        if (this._vvvvvv2.IsInitialized()) {
                            this._vvvvvv2.setTop((this._vvvvvv2.getTop() - top3) + this._vvvvvv1.getTop());
                        }
                    } else {
                        int top4 = this._vvvvv0.getTop();
                        PanelWrapper panelWrapper8 = this._vvvvv0;
                        Common common16 = this.__c;
                        double d4 = -this._vvvvvv1.getHeight();
                        Common common17 = this.__c;
                        panelWrapper8.setTop((int) Common.Max(d4, Common.Min((this._vvvvv0.getTop() + f2) - this._vvvvvvv6, 0.0d)));
                        if (this._vvvvvv5 == 1) {
                            this._vvvvvv1.setTop(this._vvvvv0.getTop() + this._vvvvv0.getHeight());
                        }
                        if (this._vvvvvvvv3.IsInitialized()) {
                            this._vvvvvvvv3.setTop((this._vvvvvvvv3.getTop() - top4) + this._vvvvv0.getTop());
                        }
                        if (this._vvvvvv2.IsInitialized()) {
                            this._vvvvvv2.setTop((this._vvvvvv2.getTop() - top4) + this._vvvvv0.getTop());
                        }
                    }
                    this._vvvvvvv4 = f2 < ((float) this._vvvvvvv6);
                    break;
            }
            this._vvvvvvv3 = _vvvv2(this._from_close) != 0;
            Common common18 = this.__c;
            if (Common.SubExists(this.ba, this._vvvvvvvv0, this._vvvvvvvv7)) {
                if (this._vvvvvvv4) {
                    Common common19 = this.__c;
                    BA ba = this.ba;
                    Object obj3 = this._vvvvvvvv0;
                    String str = this._vvvvvvvv7;
                    Common common20 = this.__c;
                    Common.CallSubNew2(ba, obj3, str, true);
                } else {
                    Common common21 = this.__c;
                    BA ba2 = this.ba;
                    Object obj4 = this._vvvvvvvv0;
                    String str2 = this._vvvvvvvv7;
                    Common common22 = this.__c;
                    Common.CallSubNew2(ba2, obj4, str2, false);
                }
            }
        } else if (i == 1) {
            if (this._vvvvvvvv4 > 0 && this._vvvvvvv3) {
                if (this._vvvvvvvv4 == 2) {
                    Common common23 = this.__c;
                    int iAbs = Common.Abs(_vvvv2(this._from_close));
                    Common common24 = this.__c;
                    this._vvvvvvv4 = iAbs >= Common.Abs(_vvvv2(this._from_open));
                }
                if (this._vvvvvvv4) {
                    Common common25 = this.__c;
                    Common.CallSubDelayed2(this.ba, this, "AnimateSidebar", Boolean.valueOf(this._open_anim));
                } else {
                    Common common26 = this.__c;
                    Common.CallSubDelayed2(this.ba, this, "AnimateSidebar", Boolean.valueOf(this._close_anim));
                }
            } else {
                _vvvvv7();
            }
        }
        Common common27 = this.__c;
        return true;
    }

    public int _vvvv6() throws Exception {
        if (this._vvvvvv3.getHeight() >= 0) {
            return this._vvvvvv3.getHeight();
        }
        Reflection reflection = new Reflection();
        reflection.Target = this._vvvvvv3.getObject();
        int iObjectToNumber = (int) BA.ObjectToNumber(reflection.RunMethod("getHeight"));
        if (iObjectToNumber == 0) {
            Common common = this.__c;
            Common.DoEvents();
            return (int) BA.ObjectToNumber(reflection.RunMethod("getHeight"));
        }
        return iObjectToNumber;
    }

    public int _vvvv7() throws Exception {
        if (this._vvvvvv3.getWidth() >= 0) {
            return this._vvvvvv3.getWidth();
        }
        Reflection reflection = new Reflection();
        reflection.Target = this._vvvvvv3.getObject();
        int iObjectToNumber = (int) BA.ObjectToNumber(reflection.RunMethod("getWidth"));
        if (iObjectToNumber == 0) {
            Common common = this.__c;
            Common.DoEvents();
            return (int) BA.ObjectToNumber(reflection.RunMethod("getWidth"));
        }
        return iObjectToNumber;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String _initialize(BA ba, PanelWrapper panelWrapper, int i, byte b, byte b2, int i2, int i3) throws Exception {
        innerInitialize(ba);
        this._vvvvvv3 = panelWrapper;
        this._vvvvv0.Initialize(this.ba, "Block");
        panelWrapper.AddView((View) this._vvvvv0.getObject(), 0, 0, _vvvv7(), _vvvv6());
        this._vvvvvv1.Initialize(this.ba, "Block");
        switch (BA.switchObjectToInt(Byte.valueOf(b), (byte) 0, (byte) 1, (byte) 2, (byte) 3)) {
            case 0:
                if (b2 == 0) {
                    panelWrapper.AddView((View) this._vvvvvv1.getObject(), 0, 0, i, _vvvv6());
                    break;
                } else {
                    panelWrapper.AddView((View) this._vvvvvv1.getObject(), -i, 0, i, _vvvv6());
                    break;
                }
            case 1:
                if (b2 == 0) {
                    panelWrapper.AddView((View) this._vvvvvv1.getObject(), _vvvv7() - i, 0, i, _vvvv6());
                    break;
                } else {
                    panelWrapper.AddView((View) this._vvvvvv1.getObject(), _vvvv7(), 0, i, _vvvv6());
                    break;
                }
            case 2:
                if (b2 == 0) {
                    panelWrapper.AddView((View) this._vvvvvv1.getObject(), 0, 0, _vvvv7(), i);
                    break;
                } else {
                    panelWrapper.AddView((View) this._vvvvvv1.getObject(), 0, -i, _vvvv7(), i);
                    break;
                }
            case 3:
                if (b2 == 0) {
                    panelWrapper.AddView((View) this._vvvvvv1.getObject(), 0, _vvvv6() - i, _vvvv7(), i);
                    break;
                } else {
                    panelWrapper.AddView((View) this._vvvvvv1.getObject(), 0, _vvvv6(), _vvvv7(), i);
                    break;
                }
        }
        if (b2 == 0) {
            this._vvvvvv1.SendToBack();
        }
        this._vvvvvv4 = b;
        this._vvvvvv5 = b2;
        this._vvvvvv6 = 0.7f;
        this._vvvvvvv1 = i2;
        this._vvvvvvv2 = i3;
        Common common = this.__c;
        this._vvvvvvv3 = false;
        return "";
    }

    public boolean _vvvv0() throws Exception {
        return this._vvvvvvv3;
    }

    public Object _vvvvv1(String str) throws Exception {
        Reflection reflection = new Reflection();
        reflection.Target = reflection.GetContext(this.ba);
        reflection.Target = reflection.RunMethod("getResources");
        reflection.Target = reflection.RunMethod("getSystem");
        int iObjectToNumber = (int) BA.ObjectToNumber(reflection.RunMethod4("getIdentifier", new Object[]{str, "drawable", "android"}, new String[]{"java.lang.String", "java.lang.String", "java.lang.String"}));
        reflection.Target = reflection.GetContext(this.ba);
        reflection.Target = reflection.RunMethod("getResources");
        return reflection.RunMethod2("getDrawable", BA.NumberToString(iObjectToNumber), "java.lang.int");
    }

    public String _vvvvv2() throws Exception {
        if (this._vvvvvv7 == this._vvvvvvvvv2) {
            Common common = this.__c;
            this._vvvvvv0 = true;
            Common common2 = this.__c;
            Common.CallSubDelayed2(this.ba, this, "AnimateSidebar", Boolean.valueOf(this._open_anim));
            return "";
        }
        if (this._vvvvvv7 == 0) {
            _animatesidebar(this._open_anim);
            return "";
        }
        return "";
    }

    public String _vvvvv3(float f) throws Exception {
        this._vvvvvv6 = f;
        return "";
    }

    public String _vvvvv4(Object obj, String str, String str2, String str3) throws Exception {
        this._vvvvvvvv0 = obj;
        this._vvvvvvvv5 = str;
        this._vvvvvvvv6 = str2;
        this._vvvvvvvv7 = str3;
        return "";
    }

    public String _vvvvv5(ConcreteViewWrapper concreteViewWrapper) throws Exception {
        if (concreteViewWrapper == null) {
            return "";
        }
        Reflection reflection = new Reflection();
        reflection.Target = concreteViewWrapper.getObject();
        reflection.SetOnClickListener(this.ba, "Btn_Click");
        return "";
    }

    public PanelWrapper _vvvvv6() throws Exception {
        return this._vvvvvv1;
    }

    public String _vvvvv7() throws Exception {
        if (_vvvv2(this._from_open) == 0) {
            Common common = this.__c;
            if (Common.SubExists(this.ba, this._vvvvvvvv0, this._vvvvvvvv5)) {
                Common common2 = this.__c;
                Common.CallSubNew(this.ba, this._vvvvvvvv0, this._vvvvvvvv5);
                return "";
            }
        }
        if (_vvvv2(this._from_close) != 0) {
            return "";
        }
        Common common3 = this.__c;
        if (Common.SubExists(this.ba, this._vvvvvvvv0, this._vvvvvvvv6)) {
            Common common4 = this.__c;
            Common.CallSubNew(this.ba, this._vvvvvvvv0, this._vvvvvvvv6);
            return "";
        }
        return "";
    }

    @Override // anywheresoftware.b4a.BA.SubDelegator
    public Object callSub(String str, Object obj, Object[] objArr) throws Exception {
        BA.senderHolder.set(obj);
        return BA.fastSubCompare(str, "ANIMATESIDEBAR") ? _animatesidebar(((Boolean) objArr[0]).booleanValue()) : BA.SubDelegator.SubNotFound;
    }
}

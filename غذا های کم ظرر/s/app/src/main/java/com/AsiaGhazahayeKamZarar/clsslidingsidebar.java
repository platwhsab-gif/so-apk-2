package com.AsiaGhazahayeKamZarar;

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
    public PanelWrapper _vvvvvv4 = null;
    public PanelWrapper _vvvvvv5 = null;
    public PanelWrapper _vvvvvv6 = null;
    public PanelWrapper _vvvvvv7 = null;
    public byte _vvvvvv0 = 0;
    public byte _vvvvvvv1 = 0;
    public float _vvvvvvv2 = 0.0f;
    public byte _vvvvvvv3 = 0;
    public boolean _vvvvvvv4 = false;
    public int _vvvvvvv5 = 0;
    public int _vvvvvvv6 = 0;
    public boolean _vvvvvvv7 = false;
    public boolean _vvvvvvv0 = false;
    public int _vvvvvvvv1 = 0;
    public int _vvvvvvvv2 = 0;
    public int _vvvvvvvv3 = 0;
    public int _vvvvvvvv4 = 0;
    public int _vvvvvvvv5 = 0;
    public int _vvvvvvvv6 = 0;
    public ConcreteViewWrapper _vvvvvvvv7 = null;
    public byte _vvvvvvvv0 = 0;
    public String _vvvvvvvvv1 = "";
    public String _vvvvvvvvv2 = "";
    public String _vvvvvvvvv3 = "";
    public Object _vvvvvvvvv4 = null;
    public boolean _from_open = false;
    public boolean _from_close = false;
    public boolean _open_anim = false;
    public boolean _close_anim = false;
    public byte _vvvvvvvvv5 = 0;
    public byte _vvvvvvvvv6 = 0;
    public dateutils _vvvvvvvvv7 = null;
    public main _vvvvvvvvv0 = null;
    public content _vvvvvvvvvv1 = null;
    public info _vvvvvvvvvv2 = null;
    public reference _vvvvvvvvvv3 = null;
    public set_font _set_font = null;
    public splash _vvvvvvvvvv4 = null;
    public notification _vvvvvvvvvv5 = null;

    private void innerInitialize(BA ba) throws Exception {
        if (this.ba == null) {
            this.ba = new BA(ba, this, htSubs, "com.AsiaGhazahayeKamZarar.clsslidingsidebar");
            if (htSubs == null) {
                this.ba.loadHtSubs(getClass());
                htSubs = this.ba.htSubs;
            }
            if (BA.isShellModeRuntimeCheck(this.ba)) {
                this.ba.raiseEvent2(null, true, "CREATE", true, "com.AsiaGhazahayeKamZarar.clsslidingsidebar", this.ba);
                return;
            }
        }
        this.ba.raiseEvent2(null, true, "class_globals", false, new Object[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String _vvvv4(ConcreteViewWrapper concreteViewWrapper, int i, int i2, int i3, byte b) throws Exception {
        if (concreteViewWrapper == null) {
            return "";
        }
        this._vvvvvvvv7 = concreteViewWrapper;
        switch (BA.switchObjectToInt(Byte.valueOf(this._vvvvvv0), (byte) 0, (byte) 1, (byte) 2, (byte) 3)) {
            case 0:
                this._vvvvvv7.AddView((View) concreteViewWrapper.getObject(), this._vvvvvv4.getLeft(), i, i2, i3);
                break;
            case 1:
                this._vvvvvv7.AddView((View) concreteViewWrapper.getObject(), (this._vvvvvv4.getLeft() + this._vvvvvv4.getWidth()) - i2, i, i2, i3);
                break;
            case 2:
                this._vvvvvv7.AddView((View) concreteViewWrapper.getObject(), i, this._vvvvvv4.getTop(), i2, i3);
                break;
            case 3:
                this._vvvvvv7.AddView((View) concreteViewWrapper.getObject(), i, (this._vvvvvv4.getTop() + this._vvvvvv4.getHeight()) - i3, i2, i3);
                break;
        }
        this._vvvvvvvv0 = b;
        Reflection reflection = new Reflection();
        reflection.Target = concreteViewWrapper.getObject();
        reflection.SetOnTouchListener(this.ba, "Gesture_onTouch");
        return "";
    }

    public String _vvvv5(int i) throws Exception {
        switch (BA.switchObjectToInt(Byte.valueOf(this._vvvvvv0), (byte) 0, (byte) 1, (byte) 2, (byte) 3)) {
            case 0:
                if (this._vvvvvvv1 > 0) {
                    this._vvvvvv5.setLeft(this._vvvvvvvv3 + i);
                }
                if (this._vvvvvvv1 < 2) {
                    this._vvvvvv4.setLeft(this._vvvvvvvv5 + i);
                }
                if (this._vvvvvvv1 == 2) {
                    if (this._vvvvvvvv7.IsInitialized()) {
                        this._vvvvvvvv7.setLeft(this._vvvvvv5.getLeft() + this._vvvvvv5.getWidth());
                    }
                    if (this._vvvvvv6.IsInitialized()) {
                        this._vvvvvv6.setLeft((int) ((this._vvvvvv5.getLeft() + this._vvvvvv5.getWidth()) - (this._vvvvvv6.getWidth() / 2.0d)));
                        break;
                    }
                } else {
                    if (this._vvvvvvvv7.IsInitialized()) {
                        this._vvvvvvvv7.setLeft(this._vvvvvv4.getLeft());
                    }
                    if (this._vvvvvv6.IsInitialized()) {
                        this._vvvvvv6.setLeft((int) (this._vvvvvv4.getLeft() - (this._vvvvvv6.getWidth() / 2.0d)));
                        break;
                    }
                }
                break;
            case 1:
                if (this._vvvvvvv1 > 0) {
                    this._vvvvvv5.setLeft(this._vvvvvvvv3 + i);
                }
                if (this._vvvvvvv1 < 2) {
                    this._vvvvvv4.setLeft(this._vvvvvvvv5 + i);
                }
                if (this._vvvvvvv1 == 2) {
                    if (this._vvvvvvvv7.IsInitialized()) {
                        this._vvvvvvvv7.setLeft(this._vvvvvv5.getLeft() - this._vvvvvvvv7.getWidth());
                    }
                    if (this._vvvvvv6.IsInitialized()) {
                        this._vvvvvv6.setLeft((int) (this._vvvvvv5.getLeft() - (this._vvvvvv6.getWidth() / 2.0d)));
                        break;
                    }
                } else {
                    if (this._vvvvvvvv7.IsInitialized()) {
                        this._vvvvvvvv7.setLeft((this._vvvvvv4.getLeft() + this._vvvvvv4.getWidth()) - this._vvvvvvvv7.getWidth());
                    }
                    if (this._vvvvvv6.IsInitialized()) {
                        this._vvvvvv6.setLeft((int) ((this._vvvvvv4.getLeft() + this._vvvvvv4.getWidth()) - (this._vvvvvv6.getWidth() / 2.0d)));
                        break;
                    }
                }
                break;
            case 2:
                if (this._vvvvvvv1 > 0) {
                    this._vvvvvv5.setTop(this._vvvvvvvv4 + i);
                }
                if (this._vvvvvvv1 < 2) {
                    this._vvvvvv4.setTop(this._vvvvvvvv6 + i);
                }
                if (this._vvvvvvv1 == 2) {
                    if (this._vvvvvvvv7.IsInitialized()) {
                        this._vvvvvvvv7.setTop(this._vvvvvv5.getTop() + this._vvvvvv5.getHeight());
                    }
                    if (this._vvvvvv6.IsInitialized()) {
                        this._vvvvvv6.setTop((int) ((this._vvvvvv5.getTop() + this._vvvvvv5.getHeight()) - (this._vvvvvv6.getHeight() / 2.0d)));
                        break;
                    }
                } else {
                    if (this._vvvvvvvv7.IsInitialized()) {
                        this._vvvvvvvv7.setTop(this._vvvvvv4.getTop());
                    }
                    if (this._vvvvvv6.IsInitialized()) {
                        this._vvvvvv6.setTop((int) (this._vvvvvv4.getTop() - (this._vvvvvv6.getHeight() / 2.0d)));
                        break;
                    }
                }
                break;
            case 3:
                if (this._vvvvvvv1 > 0) {
                    this._vvvvvv5.setTop(this._vvvvvvvv4 + i);
                }
                if (this._vvvvvvv1 < 2) {
                    this._vvvvvv4.setTop(this._vvvvvvvv6 + i);
                }
                if (this._vvvvvvv1 == 2) {
                    if (this._vvvvvvvv7.IsInitialized()) {
                        this._vvvvvvvv7.setTop(this._vvvvvv5.getTop() - this._vvvvvvvv7.getHeight());
                    }
                    if (this._vvvvvv6.IsInitialized()) {
                        this._vvvvvv6.setTop((int) (this._vvvvvv5.getTop() - (this._vvvvvv6.getHeight() / 2.0d)));
                        break;
                    }
                } else {
                    if (this._vvvvvvvv7.IsInitialized()) {
                        this._vvvvvvvv7.setTop((this._vvvvvv4.getTop() + this._vvvvvv4.getHeight()) - this._vvvvvvvv7.getHeight());
                    }
                    if (this._vvvvvv6.IsInitialized()) {
                        this._vvvvvv6.setTop((int) ((this._vvvvvv4.getTop() + this._vvvvvv4.getHeight()) - (this._vvvvvv6.getHeight() / 2.0d)));
                        break;
                    }
                }
                break;
        }
        this._vvvvvvv7 = _vvvv6(this._from_close) != 0;
        return "";
    }

    public String _animatesidebar(boolean z) throws Exception {
        int iAbs;
        int i;
        if (z) {
            int i_vvvv6 = _vvvv6(this._from_close);
            Common common = this.__c;
            this._vvvvvvv3 = this._vvvvvvvvv6;
            iAbs = (int) (((float) (Common.Abs(i_vvvv6) / this._vvvvvv5.getWidth())) * this._vvvvvvv6);
            i = i_vvvv6;
        } else {
            int i_vvvv62 = _vvvv6(this._from_open);
            Common common2 = this.__c;
            this._vvvvvvv3 = this._vvvvvvvvv5;
            iAbs = (int) (((float) (Common.Abs(i_vvvv62) / this._vvvvvv5.getWidth())) * this._vvvvvvv5);
            i = i_vvvv62;
        }
        if (i == 0) {
            this._vvvvvvv3 = (byte) 0;
            _vvvvvv3();
            return "";
        }
        this._vvvvvvvv3 = this._vvvvvv5.getLeft();
        this._vvvvvvvv4 = this._vvvvvv5.getTop();
        this._vvvvvvvv5 = this._vvvvvv4.getLeft();
        this._vvvvvvvv6 = this._vvvvvv4.getTop();
        Common common3 = this.__c;
        this._vvvvvvv4 = false;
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
            _vvvv5((int) (Common.Power(1.0d - (now / iAbs), this._vvvvvvv2) * i));
            Common common8 = this.__c;
            if (Common.SubExists(this.ba, this._vvvvvvvvv4, this._vvvvvvvvv3)) {
                Common common9 = this.__c;
                BA ba = this.ba;
                Object obj = this._vvvvvvvvv4;
                String str = this._vvvvvvvvv3;
                Common common10 = this.__c;
                Common.CallSubNew2(ba, obj, str, Boolean.valueOf(Common.Not(z)));
            }
            Common common11 = this.__c;
            Common.DoEvents();
            if (this._vvvvvvv4) {
                now = 0;
                break;
            }
        }
        if (now != 0) {
            _vvvv5(i);
        }
        this._vvvvvvv3 = (byte) 0;
        _vvvvvv3();
        return "";
    }

    public String _block_touch(int i, float f, float f2) throws Exception {
        return "";
    }

    public String _btn_click(Object obj) throws Exception {
        if (_vvvvv4()) {
            if (this._vvvvvvv3 == this._vvvvvvvvv6) {
                _vvvvv6();
                return "";
            }
            _vvvv7();
            return "";
        }
        _vvvvv6();
        return "";
    }

    public int _vvvv6(boolean z) throws Exception {
        switch (BA.switchObjectToInt(Byte.valueOf(this._vvvvvv0), (byte) 0, (byte) 1, (byte) 2, (byte) 3)) {
            case 0:
                if (this._vvvvvvv1 == 2) {
                    if (z) {
                        return -this._vvvvvv5.getLeft();
                    }
                    return (-this._vvvvvv5.getLeft()) - this._vvvvvv5.getWidth();
                }
                if (z) {
                    return this._vvvvvv5.getWidth() - this._vvvvvv4.getLeft();
                }
                return -this._vvvvvv4.getLeft();
            case 1:
                if (this._vvvvvvv1 == 2) {
                    if (z) {
                        return ((-this._vvvvvv5.getLeft()) + this._vvvvvv4.getWidth()) - this._vvvvvv5.getWidth();
                    }
                    return (-this._vvvvvv5.getLeft()) + this._vvvvvv4.getWidth();
                }
                if (z) {
                    return (-this._vvvvvv5.getWidth()) - this._vvvvvv4.getLeft();
                }
                return -this._vvvvvv4.getLeft();
            case 2:
                if (this._vvvvvvv1 == 2) {
                    if (z) {
                        return -this._vvvvvv5.getTop();
                    }
                    return (-this._vvvvvv5.getTop()) - this._vvvvvv5.getHeight();
                }
                if (z) {
                    return this._vvvvvv5.getHeight() - this._vvvvvv4.getTop();
                }
                return -this._vvvvvv4.getTop();
            case 3:
                if (this._vvvvvvv1 == 2) {
                    if (z) {
                        return ((-this._vvvvvv5.getTop()) + this._vvvvvv4.getHeight()) - this._vvvvvv5.getHeight();
                    }
                    return (-this._vvvvvv5.getTop()) + this._vvvvvv4.getHeight();
                }
                if (z) {
                    return (-this._vvvvvv5.getHeight()) - this._vvvvvv4.getTop();
                }
                return -this._vvvvvv4.getTop();
            default:
                return 0;
        }
    }

    public String _class_globals() throws Exception {
        this._vvvvvv4 = new PanelWrapper();
        this._vvvvvv5 = new PanelWrapper();
        this._vvvvvv6 = new PanelWrapper();
        this._vvvvvv7 = new PanelWrapper();
        this._vvvvvv0 = (byte) 0;
        this._vvvvvvv1 = (byte) 0;
        this._vvvvvvv2 = 0.0f;
        this._vvvvvvv3 = (byte) 0;
        this._vvvvvvv4 = false;
        this._vvvvvvv5 = 0;
        this._vvvvvvv6 = 0;
        this._vvvvvvv7 = false;
        this._vvvvvvv0 = false;
        this._vvvvvvvv1 = 0;
        this._vvvvvvvv2 = 0;
        this._vvvvvvvv3 = 0;
        this._vvvvvvvv4 = 0;
        this._vvvvvvvv5 = 0;
        this._vvvvvvvv6 = 0;
        this._vvvvvvvv7 = new ConcreteViewWrapper();
        this._vvvvvvvv0 = (byte) 0;
        this._vvvvvvvvv1 = "";
        this._vvvvvvvvv2 = "";
        this._vvvvvvvvv3 = "";
        this._vvvvvvvvv4 = new Object();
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
        this._vvvvvvvvv5 = (byte) 0;
        this._vvvvvvvvv5 = (byte) 1;
        this._vvvvvvvvv6 = (byte) 0;
        this._vvvvvvvvv6 = (byte) 2;
        return "";
    }

    public String _vvvv7() throws Exception {
        if (this._vvvvvvv3 == this._vvvvvvvvv5) {
            Common common = this.__c;
            this._vvvvvvv4 = true;
            Common common2 = this.__c;
            Common.CallSubDelayed2(this.ba, this, "AnimateSidebar", Boolean.valueOf(this._close_anim));
            return "";
        }
        if (this._vvvvvvv3 == 0) {
            _animatesidebar(this._close_anim);
            return "";
        }
        return "";
    }

    public PanelWrapper _vvvv0() throws Exception {
        return this._vvvvvv4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String _vvvvv1(boolean z, int i, byte b) throws Exception {
        Common common = this.__c;
        if (Common.Not(z)) {
            if (this._vvvvvv6.IsInitialized()) {
                this._vvvvvv6.RemoveView();
            }
            PanelWrapper panelWrapper = this._vvvvvv6;
            Common common2 = this.__c;
            panelWrapper.setObject((ViewGroup) Common.Null);
            return "";
        }
        if (this._vvvvvv6.IsInitialized()) {
            switch (BA.switchObjectToInt(Byte.valueOf(this._vvvvvv0), (byte) 0, (byte) 1, (byte) 2, (byte) 3)) {
                case 0:
                    this._vvvvvv6.SetLayout((int) (this._vvvvvv4.getLeft() - (i / 2.0d)), 0, i, _vvvvv2());
                    break;
                case 1:
                    this._vvvvvv6.SetLayout((int) ((this._vvvvvv4.getLeft() + this._vvvvvv4.getWidth()) - (i / 2.0d)), 0, i, _vvvvv2());
                    break;
                case 2:
                    this._vvvvvv6.SetLayout(0, (int) (this._vvvvvv4.getTop() - (i / 2.0d)), _vvvvv3(), i);
                    break;
                case 3:
                    this._vvvvvv6.SetLayout(0, (int) ((this._vvvvvv4.getTop() + this._vvvvvv4.getHeight()) - (i / 2.0d)), _vvvvv3(), i);
                    break;
            }
        } else {
            this._vvvvvv6.Initialize(this.ba, "");
            switch (BA.switchObjectToInt(Byte.valueOf(this._vvvvvv0), (byte) 0, (byte) 1, (byte) 2, (byte) 3)) {
                case 0:
                    this._vvvvvv7.AddView((View) this._vvvvvv6.getObject(), (int) (this._vvvvvv4.getLeft() - (i / 2.0d)), 0, i, _vvvvv2());
                    break;
                case 1:
                    this._vvvvvv7.AddView((View) this._vvvvvv6.getObject(), (int) ((this._vvvvvv4.getLeft() + this._vvvvvv4.getWidth()) - (i / 2.0d)), 0, i, _vvvvv2());
                    break;
                case 2:
                    this._vvvvvv7.AddView((View) this._vvvvvv6.getObject(), 0, (int) (this._vvvvvv4.getTop() - (i / 2.0d)), _vvvvv3(), i);
                    break;
                case 3:
                    this._vvvvvv7.AddView((View) this._vvvvvv6.getObject(), 0, (int) ((this._vvvvvv4.getTop() + this._vvvvvv4.getHeight()) - (i / 2.0d)), _vvvvv3(), i);
                    break;
            }
            Reflection reflection = new Reflection();
            reflection.Target = this._vvvvvv6.getObject();
            reflection.SetOnTouchListener(this.ba, "Gesture_onTouch");
        }
        this._vvvvvvvv0 = b;
        return "";
    }

    public boolean _gesture_ontouch(Object obj, int i, float f, float f2, Object obj2) throws Exception {
        if (i == 0) {
            Common common = this.__c;
            this._vvvvvvv4 = true;
            this._vvvvvvvv1 = (int) f;
            this._vvvvvvvv2 = (int) f2;
        } else if (i == 2) {
            switch (BA.switchObjectToInt(Byte.valueOf(this._vvvvvv0), (byte) 0, (byte) 1, (byte) 2, (byte) 3)) {
                case 0:
                    if (this._vvvvvvv1 == 2) {
                        int left = this._vvvvvv5.getLeft();
                        PanelWrapper panelWrapper = this._vvvvvv5;
                        Common common2 = this.__c;
                        double d = -this._vvvvvv5.getWidth();
                        Common common3 = this.__c;
                        panelWrapper.setLeft((int) Common.Max(d, Common.Min((this._vvvvvv5.getLeft() + f) - this._vvvvvvvv1, 0.0d)));
                        if (this._vvvvvvvv7.IsInitialized()) {
                            this._vvvvvvvv7.setLeft((this._vvvvvvvv7.getLeft() - left) + this._vvvvvv5.getLeft());
                        }
                        if (this._vvvvvv6.IsInitialized()) {
                            this._vvvvvv6.setLeft((this._vvvvvv6.getLeft() - left) + this._vvvvvv5.getLeft());
                        }
                    } else {
                        int left2 = this._vvvvvv4.getLeft();
                        PanelWrapper panelWrapper2 = this._vvvvvv4;
                        Common common4 = this.__c;
                        Common common5 = this.__c;
                        panelWrapper2.setLeft((int) Common.Max(0.0d, Common.Min((this._vvvvvv4.getLeft() + f) - this._vvvvvvvv1, this._vvvvvv5.getWidth())));
                        if (this._vvvvvvv1 == 1) {
                            this._vvvvvv5.setLeft(this._vvvvvv4.getLeft() - this._vvvvvv5.getWidth());
                        }
                        if (this._vvvvvvvv7.IsInitialized()) {
                            this._vvvvvvvv7.setLeft((this._vvvvvvvv7.getLeft() - left2) + this._vvvvvv4.getLeft());
                        }
                        if (this._vvvvvv6.IsInitialized()) {
                            this._vvvvvv6.setLeft((this._vvvvvv6.getLeft() - left2) + this._vvvvvv4.getLeft());
                        }
                    }
                    this._vvvvvvv0 = f > ((float) this._vvvvvvvv1);
                    break;
                case 1:
                    if (this._vvvvvvv1 == 2) {
                        int left3 = this._vvvvvv5.getLeft();
                        PanelWrapper panelWrapper3 = this._vvvvvv5;
                        Common common6 = this.__c;
                        double width = this._vvvvvv4.getWidth() - this._vvvvvv5.getWidth();
                        Common common7 = this.__c;
                        panelWrapper3.setLeft((int) Common.Max(width, Common.Min((this._vvvvvv5.getLeft() + f) - this._vvvvvvvv1, this._vvvvvv4.getWidth())));
                        if (this._vvvvvvvv7.IsInitialized()) {
                            this._vvvvvvvv7.setLeft((this._vvvvvvvv7.getLeft() - left3) + this._vvvvvv5.getLeft());
                        }
                        if (this._vvvvvv6.IsInitialized()) {
                            this._vvvvvv6.setLeft((this._vvvvvv6.getLeft() - left3) + this._vvvvvv5.getLeft());
                        }
                    } else {
                        int left4 = this._vvvvvv4.getLeft();
                        PanelWrapper panelWrapper4 = this._vvvvvv4;
                        Common common8 = this.__c;
                        double d2 = -this._vvvvvv5.getWidth();
                        Common common9 = this.__c;
                        panelWrapper4.setLeft((int) Common.Max(d2, Common.Min((this._vvvvvv4.getLeft() + f) - this._vvvvvvvv1, 0.0d)));
                        if (this._vvvvvvv1 == 1) {
                            this._vvvvvv5.setLeft(this._vvvvvv4.getLeft() + this._vvvvvv4.getWidth());
                        }
                        if (this._vvvvvvvv7.IsInitialized()) {
                            this._vvvvvvvv7.setLeft((this._vvvvvvvv7.getLeft() - left4) + this._vvvvvv4.getLeft());
                        }
                        if (this._vvvvvv6.IsInitialized()) {
                            this._vvvvvv6.setLeft((this._vvvvvv6.getLeft() - left4) + this._vvvvvv4.getLeft());
                        }
                    }
                    this._vvvvvvv0 = f < ((float) this._vvvvvvvv1);
                    break;
                case 2:
                    if (this._vvvvvvv1 == 2) {
                        int top = this._vvvvvv5.getTop();
                        PanelWrapper panelWrapper5 = this._vvvvvv5;
                        Common common10 = this.__c;
                        double d3 = -this._vvvvvv5.getHeight();
                        Common common11 = this.__c;
                        panelWrapper5.setTop((int) Common.Max(d3, Common.Min((this._vvvvvv5.getTop() + f2) - this._vvvvvvvv2, 0.0d)));
                        if (this._vvvvvvvv7.IsInitialized()) {
                            this._vvvvvvvv7.setTop((this._vvvvvvvv7.getTop() - top) + this._vvvvvv5.getTop());
                        }
                        if (this._vvvvvv6.IsInitialized()) {
                            this._vvvvvv6.setTop((this._vvvvvv6.getTop() - top) + this._vvvvvv5.getTop());
                        }
                    } else {
                        int top2 = this._vvvvvv4.getTop();
                        PanelWrapper panelWrapper6 = this._vvvvvv4;
                        Common common12 = this.__c;
                        Common common13 = this.__c;
                        panelWrapper6.setTop((int) Common.Max(0.0d, Common.Min((this._vvvvvv4.getTop() + f2) - this._vvvvvvvv2, this._vvvvvv5.getHeight())));
                        if (this._vvvvvvv1 == 1) {
                            this._vvvvvv5.setTop(this._vvvvvv4.getTop() - this._vvvvvv5.getHeight());
                        }
                        if (this._vvvvvvvv7.IsInitialized()) {
                            this._vvvvvvvv7.setTop((this._vvvvvvvv7.getTop() - top2) + this._vvvvvv4.getTop());
                        }
                        if (this._vvvvvv6.IsInitialized()) {
                            this._vvvvvv6.setTop((this._vvvvvv6.getTop() - top2) + this._vvvvvv4.getTop());
                        }
                    }
                    this._vvvvvvv0 = f2 > ((float) this._vvvvvvvv2);
                    break;
                case 3:
                    if (this._vvvvvvv1 == 2) {
                        int top3 = this._vvvvvv5.getTop();
                        PanelWrapper panelWrapper7 = this._vvvvvv5;
                        Common common14 = this.__c;
                        double height = this._vvvvvv4.getHeight() - this._vvvvvv5.getHeight();
                        Common common15 = this.__c;
                        panelWrapper7.setTop((int) Common.Max(height, Common.Min((this._vvvvvv5.getTop() + f2) - this._vvvvvvvv2, this._vvvvvv4.getHeight())));
                        if (this._vvvvvvvv7.IsInitialized()) {
                            this._vvvvvvvv7.setTop((this._vvvvvvvv7.getTop() - top3) + this._vvvvvv5.getTop());
                        }
                        if (this._vvvvvv6.IsInitialized()) {
                            this._vvvvvv6.setTop((this._vvvvvv6.getTop() - top3) + this._vvvvvv5.getTop());
                        }
                    } else {
                        int top4 = this._vvvvvv4.getTop();
                        PanelWrapper panelWrapper8 = this._vvvvvv4;
                        Common common16 = this.__c;
                        double d4 = -this._vvvvvv5.getHeight();
                        Common common17 = this.__c;
                        panelWrapper8.setTop((int) Common.Max(d4, Common.Min((this._vvvvvv4.getTop() + f2) - this._vvvvvvvv2, 0.0d)));
                        if (this._vvvvvvv1 == 1) {
                            this._vvvvvv5.setTop(this._vvvvvv4.getTop() + this._vvvvvv4.getHeight());
                        }
                        if (this._vvvvvvvv7.IsInitialized()) {
                            this._vvvvvvvv7.setTop((this._vvvvvvvv7.getTop() - top4) + this._vvvvvv4.getTop());
                        }
                        if (this._vvvvvv6.IsInitialized()) {
                            this._vvvvvv6.setTop((this._vvvvvv6.getTop() - top4) + this._vvvvvv4.getTop());
                        }
                    }
                    this._vvvvvvv0 = f2 < ((float) this._vvvvvvvv2);
                    break;
            }
            this._vvvvvvv7 = _vvvv6(this._from_close) != 0;
            Common common18 = this.__c;
            if (Common.SubExists(this.ba, this._vvvvvvvvv4, this._vvvvvvvvv3)) {
                if (this._vvvvvvv0) {
                    Common common19 = this.__c;
                    BA ba = this.ba;
                    Object obj3 = this._vvvvvvvvv4;
                    String str = this._vvvvvvvvv3;
                    Common common20 = this.__c;
                    Common.CallSubNew2(ba, obj3, str, true);
                } else {
                    Common common21 = this.__c;
                    BA ba2 = this.ba;
                    Object obj4 = this._vvvvvvvvv4;
                    String str2 = this._vvvvvvvvv3;
                    Common common22 = this.__c;
                    Common.CallSubNew2(ba2, obj4, str2, false);
                }
            }
        } else if (i == 1) {
            if (this._vvvvvvvv0 > 0 && this._vvvvvvv7) {
                if (this._vvvvvvvv0 == 2) {
                    Common common23 = this.__c;
                    int iAbs = Common.Abs(_vvvv6(this._from_close));
                    Common common24 = this.__c;
                    this._vvvvvvv0 = iAbs >= Common.Abs(_vvvv6(this._from_open));
                }
                if (this._vvvvvvv0) {
                    Common common25 = this.__c;
                    Common.CallSubDelayed2(this.ba, this, "AnimateSidebar", Boolean.valueOf(this._open_anim));
                } else {
                    Common common26 = this.__c;
                    Common.CallSubDelayed2(this.ba, this, "AnimateSidebar", Boolean.valueOf(this._close_anim));
                }
            } else {
                _vvvvvv3();
            }
        }
        Common common27 = this.__c;
        return true;
    }

    public int _vvvvv2() throws Exception {
        if (this._vvvvvv7.getHeight() >= 0) {
            return this._vvvvvv7.getHeight();
        }
        Reflection reflection = new Reflection();
        reflection.Target = this._vvvvvv7.getObject();
        int iObjectToNumber = (int) BA.ObjectToNumber(reflection.RunMethod("getHeight"));
        if (iObjectToNumber == 0) {
            Common common = this.__c;
            Common.DoEvents();
            return (int) BA.ObjectToNumber(reflection.RunMethod("getHeight"));
        }
        return iObjectToNumber;
    }

    public int _vvvvv3() throws Exception {
        if (this._vvvvvv7.getWidth() >= 0) {
            return this._vvvvvv7.getWidth();
        }
        Reflection reflection = new Reflection();
        reflection.Target = this._vvvvvv7.getObject();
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
        this._vvvvvv7 = panelWrapper;
        this._vvvvvv4.Initialize(this.ba, "Block");
        panelWrapper.AddView((View) this._vvvvvv4.getObject(), 0, 0, _vvvvv3(), _vvvvv2());
        this._vvvvvv5.Initialize(this.ba, "Block");
        switch (BA.switchObjectToInt(Byte.valueOf(b), (byte) 0, (byte) 1, (byte) 2, (byte) 3)) {
            case 0:
                if (b2 == 0) {
                    panelWrapper.AddView((View) this._vvvvvv5.getObject(), 0, 0, i, _vvvvv2());
                    break;
                } else {
                    panelWrapper.AddView((View) this._vvvvvv5.getObject(), -i, 0, i, _vvvvv2());
                    break;
                }
            case 1:
                if (b2 == 0) {
                    panelWrapper.AddView((View) this._vvvvvv5.getObject(), _vvvvv3() - i, 0, i, _vvvvv2());
                    break;
                } else {
                    panelWrapper.AddView((View) this._vvvvvv5.getObject(), _vvvvv3(), 0, i, _vvvvv2());
                    break;
                }
            case 2:
                if (b2 == 0) {
                    panelWrapper.AddView((View) this._vvvvvv5.getObject(), 0, 0, _vvvvv3(), i);
                    break;
                } else {
                    panelWrapper.AddView((View) this._vvvvvv5.getObject(), 0, -i, _vvvvv3(), i);
                    break;
                }
            case 3:
                if (b2 == 0) {
                    panelWrapper.AddView((View) this._vvvvvv5.getObject(), 0, _vvvvv2() - i, _vvvvv3(), i);
                    break;
                } else {
                    panelWrapper.AddView((View) this._vvvvvv5.getObject(), 0, _vvvvv2(), _vvvvv3(), i);
                    break;
                }
        }
        if (b2 == 0) {
            this._vvvvvv5.SendToBack();
        }
        this._vvvvvv0 = b;
        this._vvvvvvv1 = b2;
        this._vvvvvvv2 = 0.7f;
        this._vvvvvvv5 = i2;
        this._vvvvvvv6 = i3;
        Common common = this.__c;
        this._vvvvvvv7 = false;
        return "";
    }

    public boolean _vvvvv4() throws Exception {
        return this._vvvvvvv7;
    }

    public Object _vvvvv5(String str) throws Exception {
        Reflection reflection = new Reflection();
        reflection.Target = reflection.GetContext(this.ba);
        reflection.Target = reflection.RunMethod("getResources");
        reflection.Target = reflection.RunMethod("getSystem");
        int iObjectToNumber = (int) BA.ObjectToNumber(reflection.RunMethod4("getIdentifier", new Object[]{str, "drawable", "android"}, new String[]{"java.lang.String", "java.lang.String", "java.lang.String"}));
        reflection.Target = reflection.GetContext(this.ba);
        reflection.Target = reflection.RunMethod("getResources");
        return reflection.RunMethod2("getDrawable", BA.NumberToString(iObjectToNumber), "java.lang.int");
    }

    public String _vvvvv6() throws Exception {
        if (this._vvvvvvv3 == this._vvvvvvvvv6) {
            Common common = this.__c;
            this._vvvvvvv4 = true;
            Common common2 = this.__c;
            Common.CallSubDelayed2(this.ba, this, "AnimateSidebar", Boolean.valueOf(this._open_anim));
            return "";
        }
        if (this._vvvvvvv3 == 0) {
            _animatesidebar(this._open_anim);
            return "";
        }
        return "";
    }

    public String _vvvvv7(float f) throws Exception {
        this._vvvvvvv2 = f;
        return "";
    }

    public String _vvvvv0(Object obj, String str, String str2, String str3) throws Exception {
        this._vvvvvvvvv4 = obj;
        this._vvvvvvvvv1 = str;
        this._vvvvvvvvv2 = str2;
        this._vvvvvvvvv3 = str3;
        return "";
    }

    public String _vvvvvv1(ConcreteViewWrapper concreteViewWrapper) throws Exception {
        if (concreteViewWrapper == null) {
            return "";
        }
        Reflection reflection = new Reflection();
        reflection.Target = concreteViewWrapper.getObject();
        reflection.SetOnClickListener(this.ba, "Btn_Click");
        return "";
    }

    public PanelWrapper _vvvvvv2() throws Exception {
        return this._vvvvvv5;
    }

    public String _vvvvvv3() throws Exception {
        if (_vvvv6(this._from_open) == 0) {
            Common common = this.__c;
            if (Common.SubExists(this.ba, this._vvvvvvvvv4, this._vvvvvvvvv1)) {
                Common common2 = this.__c;
                Common.CallSubNew(this.ba, this._vvvvvvvvv4, this._vvvvvvvvv1);
                return "";
            }
        }
        if (_vvvv6(this._from_close) != 0) {
            return "";
        }
        Common common3 = this.__c;
        if (Common.SubExists(this.ba, this._vvvvvvvvv4, this._vvvvvvvvv2)) {
            Common common4 = this.__c;
            Common.CallSubNew(this.ba, this._vvvvvvvvv4, this._vvvvvvvvv2);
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

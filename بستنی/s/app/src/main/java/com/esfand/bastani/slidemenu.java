package com.esfand.bastani;

import android.graphics.Bitmap;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import anywheresoftware.b4a.B4AClass;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.keywords.Common;
import anywheresoftware.b4a.keywords.constants.Colors;
import anywheresoftware.b4a.objects.ActivityWrapper;
import anywheresoftware.b4a.objects.AnimationWrapper;
import anywheresoftware.b4a.objects.LabelWrapper;
import anywheresoftware.b4a.objects.ListViewWrapper;
import anywheresoftware.b4a.objects.PanelWrapper;
import anywheresoftware.b4a.objects.SimpleListAdapter;
import anywheresoftware.b4a.objects.drawable.CanvasWrapper;
import anywheresoftware.b4a.objects.drawable.GradientDrawable;
import java.lang.reflect.Method;
import java.util.HashMap;

/* loaded from: classes.dex */
public class slidemenu extends B4AClass.ImplB4AClass implements BA.SubDelegator {
    private static HashMap<String, Method> htSubs;
    public Common __c = null;
    public PanelWrapper _vv5 = null;
    public PanelWrapper _vv6 = null;
    public Object _vv7 = null;
    public String _vv0 = "";
    public ListViewWrapper _vvv1 = null;
    public AnimationWrapper _vvv2 = null;
    public AnimationWrapper _vvv3 = null;
    public int _vvv4 = 0;
    public main _vvv5 = null;
    public content _vvv6 = null;
    public favorite _vvv7 = null;
    public fehrest _vvv0 = null;
    public search _vvvv1 = null;
    public setting _vvvv2 = null;
    public info _vvvv3 = null;
    public reference _vvvv4 = null;
    public splash _vvvv5 = null;

    private void innerInitialize(BA ba) throws Exception {
        if (this.ba == null) {
            this.ba = new BA(ba, this, htSubs, "com.esfand.bastani.slidemenu");
            if (htSubs == null) {
                this.ba.loadHtSubs(getClass());
                htSubs = this.ba.htSubs;
            }
        }
        if (BA.isShellModeRuntimeCheck(this.ba)) {
            getClass().getMethod("_class_globals", slidemenu.class).invoke(this, null);
        } else {
            this.ba.raiseEvent2(null, true, "class_globals", false, new Object[0]);
        }
    }

    public static class _actionitem {
        public CanvasWrapper.BitmapWrapper Image;
        public boolean IsInitialized;
        public String Text;
        public Object Value;

        public void Initialize() {
            this.IsInitialized = true;
            this.Text = "";
            this.Image = new CanvasWrapper.BitmapWrapper();
            this.Value = new Object();
        }

        public String toString() {
            return BA.TypeToString(this, false);
        }
    }

    public String _vv1(String str, CanvasWrapper.BitmapWrapper bitmapWrapper, Object obj) throws Exception {
        _actionitem _actionitemVar = new _actionitem();
        _actionitemVar.Initialize();
        _actionitemVar.Text = str;
        _actionitemVar.Image = bitmapWrapper;
        _actionitemVar.Value = obj;
        Common common = this.__c;
        if (Common.Not(bitmapWrapper.IsInitialized())) {
            ListViewWrapper listViewWrapper = this._vvv1;
            Common common2 = this.__c;
            listViewWrapper.AddTwoLinesAndBitmap2(str, "", (Bitmap) Common.Null, obj);
            return "";
        }
        this._vvv1.AddTwoLinesAndBitmap2(str, "", bitmapWrapper.getObject(), obj);
        return "";
    }

    public String _class_globals() throws Exception {
        this._vv5 = new PanelWrapper();
        this._vv6 = new PanelWrapper();
        this._vv7 = new Object();
        this._vv0 = "";
        this._vvv1 = new ListViewWrapper();
        this._vvv2 = new AnimationWrapper();
        this._vvv3 = new AnimationWrapper();
        this._vvv4 = 0;
        return "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String _vv2() throws Exception {
        boolean z_vv3 = _vv3();
        Common common = this.__c;
        if (!z_vv3) {
            return "";
        }
        this._vv6.setLeft(this._vvv4 + this._vv6.getWidth());
        this._vv5.setLeft(this._vvv4 + this._vv5.getWidth());
        this._vvv3.Start((View) this._vv5.getObject());
        return "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String _initialize(BA ba, ActivityWrapper activityWrapper, Object obj, String str, int i, int i2) throws Exception {
        innerInitialize(ba);
        this._vv7 = obj;
        this._vv0 = str;
        this._vv5.Initialize(this.ba, "mSlidePanel");
        this._vvv1.Initialize(this.ba, "mListView");
        SimpleListAdapter.TwoLinesAndBitmapLayout twoLinesAndBitmap = this._vvv1.getTwoLinesAndBitmap();
        Common common = this.__c;
        twoLinesAndBitmap.setItemHeight(Common.DipToCurrent(40));
        LabelWrapper labelWrapper = this._vvv1.getTwoLinesAndBitmap().Label;
        Common common2 = this.__c;
        labelWrapper.setVisible(false);
        this._vvv1.getTwoLinesAndBitmap().ImageView.SetLayout(0, 0, i2, this._vvv1.getTwoLinesAndBitmap().getItemHeight());
        ListViewWrapper listViewWrapper = this._vvv1;
        Common common3 = this.__c;
        Colors colors = Common.Colors;
        listViewWrapper.setColor(-1);
        this._vvv2.InitializeTranslate(this.ba, "", activityWrapper.getWidth(), 0.0f, 0.0f, 0.0f);
        this._vvv2.setDuration(250L);
        this._vvv3.InitializeTranslate(this.ba, "Out", i2, 0.0f, 0.0f, 0.0f);
        this._vvv3.setDuration(250L);
        this._vvv4 = activityWrapper.getWidth();
        GradientDrawable gradientDrawable = new GradientDrawable();
        Common common4 = this.__c;
        Colors colors2 = Common.Colors;
        Common common5 = this.__c;
        Colors colors3 = Common.Colors;
        gradientDrawable.Initialize((GradientDrawable.Orientation) BA.getEnumFromString(GradientDrawable.Orientation.class, "TOP_BOTTOM"), new int[]{-1, -1});
        Common common6 = this.__c;
        gradientDrawable.setCornerRadius(Common.DipToCurrent(10));
        this._vv5.setBackground(gradientDrawable.getObject());
        this._vvv1.setBackground(gradientDrawable.getObject());
        View view = (View) this._vv5.getObject();
        int width = activityWrapper.getWidth() - i2;
        Common common7 = this.__c;
        activityWrapper.AddView(view, width, i, i2, Common.PerYToCurrent(100.0f, this.ba) - i);
        this._vv6.Initialize(this.ba, "mBackPanel");
        PanelWrapper panelWrapper = this._vv6;
        Common common8 = this.__c;
        Colors colors4 = Common.Colors;
        panelWrapper.setColor(0);
        View view2 = (View) this._vv6.getObject();
        Common common9 = this.__c;
        int i3 = -Common.PerXToCurrent(100.0f, this.ba);
        Common common10 = this.__c;
        int iPerXToCurrent = Common.PerXToCurrent(100.0f, this.ba);
        Common common11 = this.__c;
        activityWrapper.AddView(view2, i3, 0, iPerXToCurrent, Common.PerYToCurrent(100.0f, this.ba));
        this._vv5.AddView((View) this._vvv1.getObject(), 0, 0, this._vv5.getWidth(), this._vv5.getHeight());
        PanelWrapper panelWrapper2 = this._vv5;
        Common common12 = this.__c;
        panelWrapper2.setVisible(false);
        return "";
    }

    public boolean _vv3() throws Exception {
        return this._vv5.getVisible();
    }

    public String _mbackpanel_touch(int i, float f, float f2) throws Exception {
        if (i == 1) {
            _vv2();
            return "";
        }
        return "";
    }

    public String _mlistview_itemclick(int i, Object obj) throws Exception {
        _vv2();
        String str = this._vv0 + "_Click";
        Common common = this.__c;
        if (Common.SubExists(this.ba, this._vv7, str)) {
            Common common2 = this.__c;
            Common.CallSubNew2(this.ba, this._vv7, str, obj);
            return "";
        }
        return "";
    }

    public String _out_animationend() throws Exception {
        PanelWrapper panelWrapper = this._vv5;
        Common common = this.__c;
        panelWrapper.setVisible(false);
        return "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String _vv4() throws Exception {
        boolean z_vv3 = _vv3();
        Common common = this.__c;
        if (z_vv3) {
            return "";
        }
        this._vv6.BringToFront();
        this._vv5.BringToFront();
        this._vv6.setLeft(this._vvv4 - this._vv6.getWidth());
        this._vv5.setLeft(this._vvv4 - this._vv5.getWidth());
        PanelWrapper panelWrapper = this._vv5;
        Common common2 = this.__c;
        panelWrapper.setVisible(true);
        this._vvv2.Start((View) this._vv5.getObject());
        return "";
    }

    @Override // anywheresoftware.b4a.BA.SubDelegator
    public Object callSub(String str, Object obj, Object[] objArr) throws Exception {
        BA.senderHolder.set(obj);
        return BA.SubDelegator.SubNotFound;
    }
}

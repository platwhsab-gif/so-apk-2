package b4a.example;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import anywheresoftware.b4a.AbsObjectWrapper;
import anywheresoftware.b4a.B4AClass;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.keywords.Common;
import anywheresoftware.b4a.keywords.constants.Colors;
import anywheresoftware.b4a.keywords.constants.Gravity;
import anywheresoftware.b4a.keywords.constants.TypefaceWrapper;
import anywheresoftware.b4a.objects.ConcreteViewWrapper;
import anywheresoftware.b4a.objects.LabelWrapper;
import anywheresoftware.b4a.objects.PanelWrapper;
import anywheresoftware.b4a.phone.Phone;
import anywheresoftware.b4j.object.JavaObject;
import de.amberhome.objects.appcompat.ACToolbarLightWrapper;
import java.lang.reflect.Method;
import java.util.HashMap;

/* loaded from: classes.dex */
public class abc_material extends B4AClass.ImplB4AClass implements BA.SubDelegator {
    private static HashMap<String, Method> htSubs;
    public Common __c = null;
    public LabelWrapper _label1 = null;
    public ACToolbarLightWrapper _toolbar1 = null;
    public int _textsize1 = 0;
    public String _text1 = "";
    public int _color1 = 0;
    public TypefaceWrapper _font1 = null;

    private void innerInitialize(BA ba) throws Exception {
        if (this.ba == null) {
            this.ba = new BA(ba, this, htSubs, "b4a.example.abc_material");
            if (htSubs == null) {
                this.ba.loadHtSubs(getClass());
                htSubs = this.ba.htSubs;
            }
        }
        if (BA.isShellModeRuntimeCheck(this.ba)) {
            getClass().getMethod("_class_globals", abc_material.class).invoke(this, null);
        } else {
            this.ba.raiseEvent2(null, true, "class_globals", false, new Object[0]);
        }
    }

    public String _class_globals() throws Exception {
        this._label1 = new LabelWrapper();
        this._toolbar1 = new ACToolbarLightWrapper();
        this._textsize1 = 0;
        this._text1 = "";
        this._color1 = 0;
        this._font1 = new TypefaceWrapper();
        return "";
    }

    public String _initialize(BA ba, String str) throws Exception {
        innerInitialize(ba);
        return "";
    }

    public String _isinitialized() throws Exception {
        return "";
    }

    public String _setnavigationcolor(int i) throws Exception {
        new Phone();
        if (Phone.getSdkVersion() >= 21) {
            JavaObject javaObject = new JavaObject();
            javaObject.InitializeContext(this.ba);
            new JavaObject();
            Common common = this.__c;
            JavaObject javaObjectRunMethodJO = javaObject.RunMethodJO("getWindow", (Object[]) Common.Null);
            javaObjectRunMethodJO.RunMethod("addFlags", new Object[]{Integer.MIN_VALUE});
            javaObjectRunMethodJO.RunMethod("clearFlags", new Object[]{67108864});
            javaObjectRunMethodJO.RunMethod("setNavigationBarColor", new Object[]{Integer.valueOf(i)});
            return "";
        }
        return "";
    }

    public String _setstatusbarcolor(int i) throws Exception {
        new Phone();
        if (Phone.getSdkVersion() >= 21) {
            JavaObject javaObject = new JavaObject();
            javaObject.InitializeContext(this.ba);
            new JavaObject();
            Common common = this.__c;
            JavaObject javaObjectRunMethodJO = javaObject.RunMethodJO("getWindow", (Object[]) Common.Null);
            javaObjectRunMethodJO.RunMethod("addFlags", new Object[]{Integer.MIN_VALUE});
            javaObjectRunMethodJO.RunMethod("clearFlags", new Object[]{67108864});
            javaObjectRunMethodJO.RunMethod("setStatusBarColor", new Object[]{Integer.valueOf(i)});
            return "";
        }
        return "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String _settablayoutfont(PanelWrapper panelWrapper, TypefaceWrapper typefaceWrapper, int i) throws Exception {
        ConcreteViewWrapper concreteViewWrapper = new ConcreteViewWrapper();
        int size = panelWrapper.getSize();
        for (int i2 = 0; i2 < size; i2++) {
            concreteViewWrapper.setObject((View) panelWrapper.Get(i2));
            if (concreteViewWrapper.getObjectOrNull() instanceof TextView) {
                LabelWrapper labelWrapper = new LabelWrapper();
                labelWrapper.setObject((TextView) concreteViewWrapper.getObject());
                labelWrapper.setTypeface(typefaceWrapper.getObject());
                labelWrapper.setTextSize(i);
            } else if (concreteViewWrapper.getObjectOrNull() instanceof ViewGroup) {
                _settablayoutfont((PanelWrapper) AbsObjectWrapper.ConvertToWrapper(new PanelWrapper(), (ViewGroup) concreteViewWrapper.getObject()), typefaceWrapper, i);
            }
        }
        return "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String _toolbar_right(LabelWrapper labelWrapper, ACToolbarLightWrapper aCToolbarLightWrapper, int i, String str, int i2, TypefaceWrapper typefaceWrapper) throws Exception {
        this._label1 = labelWrapper;
        this._toolbar1 = aCToolbarLightWrapper;
        this._textsize1 = i;
        this._text1 = str;
        this._color1 = i2;
        this._font1 = typefaceWrapper;
        ACToolbarLightWrapper aCToolbarLightWrapper2 = this._toolbar1;
        View view = (View) labelWrapper.getObject();
        int width = aCToolbarLightWrapper.getWidth();
        int height = aCToolbarLightWrapper.getHeight();
        Common common = this.__c;
        Gravity gravity = Common.Gravity;
        aCToolbarLightWrapper2.AddView(view, width, height, 5);
        this._label1.setText((Object) ("   " + this._text1));
        this._label1.setTextSize(this._textsize1);
        this._label1.setTypeface(typefaceWrapper.getObject());
        this._label1.setTextColor(this._color1);
        LabelWrapper labelWrapper2 = this._label1;
        Common common2 = this.__c;
        Colors colors = Common.Colors;
        labelWrapper2.setColor(0);
        LabelWrapper labelWrapper3 = this._label1;
        Common common3 = this.__c;
        Gravity gravity2 = Common.Gravity;
        labelWrapper3.setGravity(Gravity.FILL);
        return "";
    }

    @Override // anywheresoftware.b4a.BA.SubDelegator
    public Object callSub(String str, Object obj, Object[] objArr) throws Exception {
        BA.senderHolder.set(obj);
        return BA.SubDelegator.SubNotFound;
    }
}

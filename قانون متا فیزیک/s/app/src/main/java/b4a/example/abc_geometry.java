package b4a.example;

import anywheresoftware.b4a.B4AClass;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.keywords.Common;
import anywheresoftware.b4a.objects.LabelWrapper;
import java.lang.reflect.Method;
import java.util.HashMap;

/* loaded from: classes.dex */
public class abc_geometry extends B4AClass.ImplB4AClass implements BA.SubDelegator {
    private static HashMap<String, Method> htSubs;
    public Common __c = null;
    public double _number1 = 0.0d;
    public double _number2 = 0.0d;
    public httputils2service _httputils2service = null;

    private void innerInitialize(BA ba) throws Exception {
        if (this.ba == null) {
            this.ba = new BA(ba, this, htSubs, "b4a.example.abc_geometry");
            if (htSubs == null) {
                this.ba.loadHtSubs(getClass());
                htSubs = this.ba.htSubs;
            }
        }
        if (BA.isShellModeRuntimeCheck(this.ba)) {
            getClass().getMethod("_class_globals", abc_geometry.class).invoke(this, null);
        } else {
            this.ba.raiseEvent2(null, true, "class_globals", false, new Object[0]);
        }
    }

    public String _class_globals() throws Exception {
        this._number1 = 0.0d;
        this._number2 = 0.0d;
        return "";
    }

    public String _initialize(BA ba) throws Exception {
        innerInitialize(ba);
        return "";
    }

    public String _isinitialized() throws Exception {
        return "";
    }

    public String _rectangulararea(LabelWrapper labelWrapper) throws Exception {
        labelWrapper.setText(BA.ObjectToCharSequence(Double.valueOf(this._number1 * this._number2)));
        return "";
    }

    public String _rectangularperimeter(LabelWrapper labelWrapper) throws Exception {
        labelWrapper.setText(BA.ObjectToCharSequence(Double.valueOf(this._number1 + (this._number2 * 2.0d) + this._number1)));
        return "";
    }

    public String _rectangularside(double d, double d2) throws Exception {
        this._number1 = d;
        this._number2 = d2;
        return "";
    }

    public String _squarearea(LabelWrapper labelWrapper) throws Exception {
        labelWrapper.setText(BA.ObjectToCharSequence(Double.valueOf(this._number1 * this._number1)));
        return "";
    }

    public String _squareperimeter(LabelWrapper labelWrapper) throws Exception {
        labelWrapper.setText(BA.ObjectToCharSequence(Double.valueOf(this._number1 * 4.0d)));
        return "";
    }

    public String _squareside(double d) throws Exception {
        this._number1 = d;
        return "";
    }

    @Override // anywheresoftware.b4a.BA.SubDelegator
    public Object callSub(String str, Object obj, Object[] objArr) throws Exception {
        BA.senderHolder.set(obj);
        return BA.SubDelegator.SubNotFound;
    }
}

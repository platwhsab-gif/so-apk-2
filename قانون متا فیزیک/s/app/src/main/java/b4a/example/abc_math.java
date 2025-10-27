package b4a.example;

import anywheresoftware.b4a.B4AClass;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.keywords.Common;
import anywheresoftware.b4a.objects.LabelWrapper;
import java.lang.reflect.Method;
import java.util.HashMap;

/* loaded from: classes.dex */
public class abc_math extends B4AClass.ImplB4AClass implements BA.SubDelegator {
    private static HashMap<String, Method> htSubs;
    public Common __c = null;
    public double _number1 = 0.0d;
    public double _number2 = 0.0d;
    public httputils2service _httputils2service = null;

    private void innerInitialize(BA ba) throws Exception {
        if (this.ba == null) {
            this.ba = new BA(ba, this, htSubs, "b4a.example.abc_math");
            if (htSubs == null) {
                this.ba.loadHtSubs(getClass());
                htSubs = this.ba.htSubs;
            }
        }
        if (BA.isShellModeRuntimeCheck(this.ba)) {
            getClass().getMethod("_class_globals", abc_math.class).invoke(this, null);
        } else {
            this.ba.raiseEvent2(null, true, "class_globals", false, new Object[0]);
        }
    }

    public String _class_globals() throws Exception {
        this._number1 = 0.0d;
        this._number2 = 0.0d;
        return "";
    }

    public String _cosinos(LabelWrapper labelWrapper) throws Exception {
        Common common = this.__c;
        labelWrapper.setText(BA.ObjectToCharSequence(Double.valueOf(Common.Cos(this._number1))));
        return "";
    }

    public String _cosinosnumber(double d) throws Exception {
        this._number1 = d;
        return "";
    }

    public String _division(LabelWrapper labelWrapper) throws Exception {
        labelWrapper.setText(BA.ObjectToCharSequence(Double.valueOf(this._number1 / this._number2)));
        return "";
    }

    public String _divisionnumber(double d, double d2) throws Exception {
        this._number1 = d;
        this._number2 = d2;
        return "";
    }

    public String _increase2(LabelWrapper labelWrapper) throws Exception {
        labelWrapper.setText(BA.ObjectToCharSequence(Double.valueOf(this._number1 * this._number1)));
        return "";
    }

    public String _increase3(LabelWrapper labelWrapper) throws Exception {
        labelWrapper.setText(BA.ObjectToCharSequence(Double.valueOf(this._number1 * this._number1 * this._number1)));
        return "";
    }

    public String _increase4(LabelWrapper labelWrapper) throws Exception {
        labelWrapper.setText(BA.ObjectToCharSequence(Double.valueOf(this._number1 * this._number1 * this._number1 * this._number1)));
        return "";
    }

    public String _increase5(LabelWrapper labelWrapper) throws Exception {
        labelWrapper.setText(BA.ObjectToCharSequence(Double.valueOf(this._number1 * this._number1 * this._number1 * this._number1 * this._number1)));
        return "";
    }

    public String _increasenumber2(double d) throws Exception {
        this._number1 = d;
        return "";
    }

    public String _increasenumber3(double d) throws Exception {
        this._number1 = d;
        return "";
    }

    public String _increasenumber4(double d) throws Exception {
        this._number1 = d;
        return "";
    }

    public String _increasenumber5(double d) throws Exception {
        this._number1 = d;
        return "";
    }

    public String _initialize(BA ba) throws Exception {
        innerInitialize(ba);
        return "";
    }

    public String _isinitialized() throws Exception {
        return "";
    }

    public String _logaritm(LabelWrapper labelWrapper) throws Exception {
        Common common = this.__c;
        labelWrapper.setText(BA.ObjectToCharSequence(Double.valueOf(Common.Logarithm(this._number1, this._number2))));
        return "";
    }

    public String _logaritmnumber(double d, double d2) throws Exception {
        this._number1 = d;
        this._number2 = d2;
        return "";
    }

    public String _multiplication(LabelWrapper labelWrapper) throws Exception {
        labelWrapper.setText(BA.ObjectToCharSequence(Double.valueOf(this._number1 * this._number2)));
        return "";
    }

    public String _multiplicationnumber(double d, double d2) throws Exception {
        this._number1 = d;
        this._number2 = d2;
        return "";
    }

    public String _negative(LabelWrapper labelWrapper) throws Exception {
        labelWrapper.setText(BA.ObjectToCharSequence(Double.valueOf(this._number1 - this._number2)));
        return "";
    }

    public String _negativenumber(double d, double d2) throws Exception {
        this._number1 = d;
        this._number2 = d2;
        return "";
    }

    public String _percentage(LabelWrapper labelWrapper) throws Exception {
        labelWrapper.setText(BA.ObjectToCharSequence(Double.valueOf((this._number1 * 100.0d) / this._number2)));
        return "";
    }

    public String _percentagenumber(double d, double d2) throws Exception {
        this._number1 = d;
        this._number2 = d2;
        return "";
    }

    public String _positive(LabelWrapper labelWrapper) throws Exception {
        labelWrapper.setText(BA.ObjectToCharSequence(Double.valueOf(this._number1 + this._number2)));
        return "";
    }

    public String _positivenumber(double d, double d2) throws Exception {
        this._number1 = d;
        this._number2 = d2;
        return "";
    }

    public String _reverse(LabelWrapper labelWrapper) throws Exception {
        double d = this._number1 % 10.0d;
        labelWrapper.setText(BA.ObjectToCharSequence(Double.valueOf((d * 10.0d) + ((this._number1 - d) / 10.0d))));
        return "";
    }

    public String _reversenumber(double d) throws Exception {
        if (9.0d < d && d < 100.0d) {
            this._number1 = d;
            return "";
        }
        return "";
    }

    public String _sinos(LabelWrapper labelWrapper) throws Exception {
        Common common = this.__c;
        labelWrapper.setText(BA.ObjectToCharSequence(Double.valueOf(Common.Sin(this._number1))));
        return "";
    }

    public String _sinosnumber(double d) throws Exception {
        this._number1 = d;
        return "";
    }

    public String _tanjant(LabelWrapper labelWrapper) throws Exception {
        Common common = this.__c;
        labelWrapper.setText(BA.ObjectToCharSequence(Double.valueOf(Common.Tan(this._number1))));
        return "";
    }

    public String _tanjantnumber(double d) throws Exception {
        this._number1 = d;
        return "";
    }

    public boolean _test() throws Exception {
        if (this._number1 % 2.0d == 0.0d) {
            Common common = this.__c;
            return true;
        }
        Common common2 = this.__c;
        return false;
    }

    public String _testnumber(double d) throws Exception {
        this._number1 = d;
        return "";
    }

    @Override // anywheresoftware.b4a.BA.SubDelegator
    public Object callSub(String str, Object obj, Object[] objArr) throws Exception {
        BA.senderHolder.set(obj);
        return BA.SubDelegator.SubNotFound;
    }
}

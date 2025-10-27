package b4a.example;

import android.view.View;
import android.widget.TextView;
import anywheresoftware.b4a.B4AClass;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.agraham.reflection.Reflection;
import anywheresoftware.b4a.keywords.Common;
import anywheresoftware.b4a.objects.LabelWrapper;
import anywheresoftware.b4a.objects.PanelWrapper;
import anywheresoftware.b4a.objects.StringUtils;
import anywheresoftware.b4a.objects.collections.Map;
import anywheresoftware.b4a.objects.drawable.CanvasWrapper;
import java.lang.reflect.Method;
import java.util.HashMap;

/* loaded from: classes.dex */
public class abc_textsizefix extends B4AClass.ImplB4AClass implements BA.SubDelegator {
    private static HashMap<String, Method> htSubs;
    public Common __c = null;
    public CanvasWrapper _cvs = null;
    public LabelWrapper _mlbl = null;
    public StringUtils _su = null;
    public httputils2service _httputils2service = null;

    private void innerInitialize(BA ba) throws Exception {
        if (this.ba == null) {
            this.ba = new BA(ba, this, htSubs, "b4a.example.abc_textsizefix");
            if (htSubs == null) {
                this.ba.loadHtSubs(getClass());
                htSubs = this.ba.htSubs;
            }
        }
        if (BA.isShellModeRuntimeCheck(this.ba)) {
            getClass().getMethod("_class_globals", abc_textsizefix.class).invoke(this, null);
        } else {
            this.ba.raiseEvent2(null, true, "class_globals", false, new Object[0]);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean _checksize(float f, boolean z) throws Exception {
        this._mlbl.setTextSize(f);
        if (z) {
            return this._su.MeasureMultilineTextHeight((TextView) this._mlbl.getObject(), BA.ObjectToCharSequence(this._mlbl.getText())) > this._mlbl.getHeight();
        }
        return this._cvs.MeasureStringWidth(this._mlbl.getText(), this._mlbl.getTypeface(), f) > ((float) this._mlbl.getWidth()) || this._su.MeasureMultilineTextHeight((TextView) this._mlbl.getObject(), BA.ObjectToCharSequence(this._mlbl.getText())) > this._mlbl.getHeight();
    }

    public String _class_globals() throws Exception {
        this._cvs = new CanvasWrapper();
        this._mlbl = new LabelWrapper();
        this._su = new StringUtils();
        return "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String _designercreateview(PanelWrapper panelWrapper, LabelWrapper labelWrapper, Map map) throws Exception {
        CanvasWrapper.BitmapWrapper bitmapWrapper = new CanvasWrapper.BitmapWrapper();
        Common common = this.__c;
        int iDipToCurrent = Common.DipToCurrent(1);
        Common common2 = this.__c;
        bitmapWrapper.InitializeMutable(iDipToCurrent, Common.DipToCurrent(1));
        this._cvs.Initialize2(bitmapWrapper.getObject());
        panelWrapper.AddView((View) labelWrapper.getObject(), 0, 0, panelWrapper.getWidth(), panelWrapper.getHeight());
        this._mlbl = labelWrapper;
        Reflection reflection = new Reflection();
        reflection.Target = this._mlbl.getObject();
        reflection.RunMethod4("setPadding", new Object[]{0, 0, 0, 0}, new String[]{"java.lang.int", "java.lang.int", "java.lang.int", "java.lang.int"});
        Common common3 = this.__c;
        reflection.RunMethod4("setIncludeFontPadding", new Object[]{false}, new String[]{"java.lang.boolean"});
        _settext(this._mlbl.getText());
        return "";
    }

    public String _gettext() throws Exception {
        return this._mlbl.getText();
    }

    public String _initialize(BA ba, Object obj, String str) throws Exception {
        innerInitialize(ba);
        return "";
    }

    public String _isinitialized() throws Exception {
        return "";
    }

    public String _settext(String str) throws Exception {
        this._mlbl.setText(BA.ObjectToCharSequence(str));
        String text = this._mlbl.getText();
        Common common = this.__c;
        boolean zContains = text.contains(Common.CRLF);
        float f = 2.0f;
        while (f <= 80.0d && !_checksize(f, zContains)) {
            f = (float) (f + 0.0f + 1.0d);
        }
        float f2 = (float) (f - 0.5d);
        if (_checksize(f2, zContains)) {
            f2 = (float) (f2 - 0.5d);
        }
        this._mlbl.setTextSize(f2);
        return "";
    }

    @Override // anywheresoftware.b4a.BA.SubDelegator
    public Object callSub(String str, Object obj, Object[] objArr) throws Exception {
        BA.senderHolder.set(obj);
        return BA.SubDelegator.SubNotFound;
    }
}

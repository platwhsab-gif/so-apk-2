package b4a.example;

import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.util.Linkify;
import android.widget.EditText;
import android.widget.TextView;
import anywheresoftware.b4a.B4AClass;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.keywords.Common;
import anywheresoftware.b4a.objects.EditTextWrapper;
import anywheresoftware.b4j.object.JavaObject;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;

/* loaded from: classes.dex */
public class abc_edittextplus extends B4AClass.ImplB4AClass implements BA.SubDelegator {
    private static HashMap<String, Method> htSubs;
    public Common __c = null;
    public JavaObject _j = null;
    public httputils2service _httputils2service = null;

    private void innerInitialize(BA ba) throws Exception {
        if (this.ba == null) {
            this.ba = new BA(ba, this, htSubs, "b4a.example.abc_edittextplus");
            if (htSubs == null) {
                this.ba.loadHtSubs(getClass());
                htSubs = this.ba.htSubs;
            }
        }
        if (BA.isShellModeRuntimeCheck(this.ba)) {
            getClass().getMethod("_class_globals", abc_edittextplus.class).invoke(this, null);
        } else {
            this.ba.raiseEvent2(null, true, "class_globals", false, new Object[0]);
        }
    }

    public String _class_globals() throws Exception {
        this._j = new JavaObject();
        return "";
    }

    public String _geterror(EditTextWrapper editTextWrapper) throws Exception {
        return BA.ObjectToString(this._j.RunMethod("getError", new Object[]{editTextWrapper.getObject()}));
    }

    public String _getlinecount(EditTextWrapper editTextWrapper) throws Exception {
        return BA.ObjectToString(this._j.RunMethod("getLineCount", new Object[]{editTextWrapper.getObject()}));
    }

    public String _gettextofalines(EditTextWrapper editTextWrapper, int i) throws Exception {
        return BA.ObjectToString(this._j.RunMethod("getLineCount", new Object[]{editTextWrapper.getObject(), Integer.valueOf(i)}));
    }

    public String _initialize(BA ba) throws Exception {
        innerInitialize(ba);
        this._j.setObject(this);
        return "";
    }

    public String _inserttexttocursorposition(EditTextWrapper editTextWrapper, String str) throws Exception {
        return BA.ObjectToString(this._j.RunMethod("insertTextToCursorPosition", new Object[]{editTextWrapper.getObject(), str}));
    }

    public String _inserttexttoindex(EditTextWrapper editTextWrapper, String str, int i) throws Exception {
        return BA.ObjectToString(this._j.RunMethod("insertTextToIndex", new Object[]{editTextWrapper.getObject(), str, Integer.valueOf(i)}));
    }

    public String _iscursorvisible(EditTextWrapper editTextWrapper) throws Exception {
        return BA.ObjectToString(this._j.RunMethod("isCursorVisible", new Object[]{editTextWrapper.getObject()}));
    }

    public String _setcursordrawablecolor(EditTextWrapper editTextWrapper, int i) throws Exception {
        return BA.ObjectToString(this._j.RunMethod("setCursorDrawableColor", new Object[]{editTextWrapper.getObject(), Integer.valueOf(i)}));
    }

    public String _setcursorvisible(EditTextWrapper editTextWrapper, boolean z) throws Exception {
        return BA.ObjectToString(this._j.RunMethod("setCursorVisible", new Object[]{editTextWrapper.getObject()}));
    }

    public String _setemailsclickable(EditTextWrapper editTextWrapper, boolean z, int i) throws Exception {
        return BA.ObjectToString(this._j.RunMethod("setEmailsClickable", new Object[]{editTextWrapper.getObject(), Boolean.valueOf(z), Integer.valueOf(i)}));
    }

    public String _seterror(EditTextWrapper editTextWrapper, String str) throws Exception {
        return BA.ObjectToString(this._j.RunMethod("setError", new Object[]{editTextWrapper.getObject(), str}));
    }

    public String _sethighlightcolor(EditTextWrapper editTextWrapper, int i) throws Exception {
        return BA.ObjectToString(this._j.RunMethod("setHighlightColor", new Object[]{editTextWrapper.getObject(), Integer.valueOf(i)}));
    }

    public String _setlinksclickable(EditTextWrapper editTextWrapper, boolean z, int i) throws Exception {
        return BA.ObjectToString(this._j.RunMethod("setLinksClickable", new Object[]{editTextWrapper.getObject(), Boolean.valueOf(z), Integer.valueOf(i)}));
    }

    public String _setselection(EditTextWrapper editTextWrapper, int i, int i2) throws Exception {
        return BA.ObjectToString(this._j.RunMethod("setSelection", new Object[]{editTextWrapper.getObject(), Integer.valueOf(i), Integer.valueOf(i2)}));
    }

    public String _setunderlinecolor(EditTextWrapper editTextWrapper, int i) throws Exception {
        return BA.ObjectToString(this._j.RunMethod("setUnderLineColor", new Object[]{editTextWrapper.getObject(), Integer.valueOf(i)}));
    }

    @Override // anywheresoftware.b4a.BA.SubDelegator
    public Object callSub(String str, Object obj, Object[] objArr) throws Exception {
        BA.senderHolder.set(obj);
        return BA.SubDelegator.SubNotFound;
    }

    public void setError(EditText editText, String str) {
        editText.setError(str);
    }

    public String getError(EditText editText) {
        return String.valueOf(editText.getError());
    }

    public void setCursorVisible(EditText editText, Boolean bool) {
        editText.setCursorVisible(bool.booleanValue());
    }

    public static Boolean isCursorVisible(EditText editText) {
        return Boolean.valueOf(editText.isCursorVisible());
    }

    public void setHighlightColor(EditText editText, int i) {
        editText.setHighlightColor(i);
    }

    public void setSelection(EditText editText, int i, int i2) {
        editText.setSelection(i, i2);
    }

    public void insertTextToCursorPosition(EditText editText, String str) {
        editText.getText().insert(editText.getSelectionStart(), str);
    }

    public void insertTextToIndex(EditText editText, String str, int i) {
        editText.getText().insert(i, str);
    }

    public void setCursorDrawableColor(EditText editText, int i) {
        try {
            Field declaredField = TextView.class.getDeclaredField("mCursorDrawableRes");
            declaredField.setAccessible(true);
            int i2 = declaredField.getInt(editText);
            Field declaredField2 = TextView.class.getDeclaredField("mEditor");
            declaredField2.setAccessible(true);
            Object obj = declaredField2.get(editText);
            Field declaredField3 = obj.getClass().getDeclaredField("mCursorDrawable");
            declaredField3.setAccessible(true);
            Resources resources = editText.getContext().getResources();
            Drawable[] drawableArr = {resources.getDrawable(i2), resources.getDrawable(i2)};
            drawableArr[0].setColorFilter(i, PorterDuff.Mode.SRC_IN);
            drawableArr[1].setColorFilter(i, PorterDuff.Mode.SRC_IN);
            declaredField3.set(obj, drawableArr);
        } catch (Throwable th) {
        }
    }

    public void setUnderLineColor(EditText editText, int i) {
        editText.getBackground().setColorFilter(i, PorterDuff.Mode.SRC_IN);
    }

    public void setLinksClickable(EditText editText, Boolean bool, int i) {
        editText.setLinksClickable(bool.booleanValue());
        editText.setLinkTextColor(i);
        editText.setAutoLinkMask(1);
        Linkify.addLinks(editText, 1);
    }

    public void setEmailsClickable(EditText editText, Boolean bool, int i) {
        editText.setLinksClickable(bool.booleanValue());
        editText.setLinkTextColor(i);
        editText.setAutoLinkMask(2);
        Linkify.addLinks(editText, 2);
    }

    public int getLineCount(EditText editText) {
        return editText.getLineCount();
    }

    public String getTextOfALines(EditText editText, int i) {
        return editText.getText().toString().split(Common.CRLF)[i - 1];
    }
}

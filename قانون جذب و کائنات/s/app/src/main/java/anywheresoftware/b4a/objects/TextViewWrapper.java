package anywheresoftware.b4a.objects;

import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.view.Gravity;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.keywords.LayoutBuilder;
import anywheresoftware.b4a.keywords.constants.Colors;
import java.util.Map;

@BA.Hide
/* loaded from: classes.dex */
public class TextViewWrapper<T extends TextView> extends ViewWrapper<T> implements LayoutBuilder.DesignerTextSizeMethod {
    public String getText() {
        return getObject().getText().toString();
    }

    public void setText(Object Text) {
        CharSequence cs;
        if (Text instanceof CharSequence) {
            cs = (CharSequence) Text;
        } else {
            cs = String.valueOf(Text);
        }
        getObject().setText(cs);
    }

    public void setTextColor(int Color) {
        getObject().setTextColor(Color);
    }

    public int getTextColor() {
        return getObject().getTextColors().getDefaultColor();
    }

    @Override // anywheresoftware.b4a.keywords.LayoutBuilder.DesignerTextSizeMethod
    public void setTextSize(float TextSize) {
        getObject().setTextSize(TextSize);
    }

    @Override // anywheresoftware.b4a.keywords.LayoutBuilder.DesignerTextSizeMethod
    public float getTextSize() {
        float pixels = getObject().getTextSize();
        return pixels / getObject().getContext().getResources().getDisplayMetrics().scaledDensity;
    }

    public void setGravity(int Gravity) {
        getObject().setGravity(Gravity);
    }

    public int getGravity() {
        return getObject().getGravity();
    }

    public void setTypeface(Typeface Typeface) {
        getObject().setTypeface(Typeface);
    }

    public Typeface getTypeface() {
        return getObject().getTypeface();
    }

    @Override // anywheresoftware.b4a.objects.ViewWrapper, anywheresoftware.b4a.AbsObjectWrapper
    @BA.Hide
    public String toString() {
        String s = super.toString();
        return IsInitialized() ? String.valueOf(s) + ", Text=" + getText() : s;
    }

    @BA.Hide
    public static View build(Object prev, Map<String, Object> props, boolean designer) throws Exception {
        TextView v = (TextView) ViewWrapper.build(prev, props, designer);
        v.setText((CharSequence) props.get("text"));
        ColorStateList defaultTextColor = null;
        if (designer) {
            defaultTextColor = (ColorStateList) ViewWrapper.getDefault(v, "textColor", v.getTextColors());
        }
        String typeFace = (String) props.get("typeface");
        Typeface tf = (Typeface) Typeface.class.getField(typeFace).get(null);
        int style = ((Integer) Typeface.class.getField((String) props.get("style")).get(null)).intValue();
        v.setTextSize(((Float) props.get("fontsize")).floatValue());
        v.setTypeface(tf, style);
        int vAlign = ((Integer) Gravity.class.getField((String) props.get("vAlignment")).get(null)).intValue();
        int hAlign = ((Integer) Gravity.class.getField((String) props.get("hAlignment")).get(null)).intValue();
        v.setGravity(vAlign | hAlign);
        int textColor = ((Integer) props.get("textColor")).intValue();
        if (textColor != -984833) {
            v.setTextColor(textColor);
        }
        if (designer && textColor == -984833) {
            v.setTextColor(defaultTextColor);
        }
        if (designer) {
            setHint(v, (String) props.get("name"));
        }
        return v;
    }

    @BA.Hide
    public static void setHint(TextView v, String name) {
        if (v.getText().length() == 0 && !(v instanceof EditText)) {
            v.setText(name);
            v.setTextColor(Colors.Gray);
        }
    }
}

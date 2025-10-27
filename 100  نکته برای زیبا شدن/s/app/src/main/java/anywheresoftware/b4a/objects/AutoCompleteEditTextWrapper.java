package anywheresoftware.b4a.objects;

import android.content.Context;
import android.graphics.Typeface;
import android.support.v4.view.accessibility.AccessibilityEventCompat;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.TextView;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.keywords.Common;
import anywheresoftware.b4a.objects.collections.List;
import java.util.HashMap;

@BA.ShortName("AutoCompleteEditText")
/* loaded from: classes.dex */
public class AutoCompleteEditTextWrapper extends EditTextWrapper {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // anywheresoftware.b4a.objects.EditTextWrapper, anywheresoftware.b4a.objects.ViewWrapper
    @BA.Hide
    public void innerInitialize(final BA ba, final String eventName, boolean keepOldObject) {
        this.ba = ba;
        if (!keepOldObject) {
            setObject(new AutoCompleteTextView(ba.context));
            ((EditText) getObject()).setSingleLine(true);
            ((EditText) getObject()).setImeOptions(6);
        }
        super.innerInitialize(ba, eventName, true);
        final AutoCompleteTextView a = (AutoCompleteTextView) getObject();
        if ((a.getInputType() & 15) == 1) {
            a.setInputType(a.getInputType() | AccessibilityEventCompat.TYPE_GESTURE_DETECTION_END);
        }
        a.setThreshold(1);
        a.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: anywheresoftware.b4a.objects.AutoCompleteEditTextWrapper.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                InputMethodManager imm = (InputMethodManager) BA.applicationContext.getSystemService("input_method");
                imm.hideSoftInputFromWindow(((EditText) AutoCompleteEditTextWrapper.this.getObject()).getWindowToken(), 0);
                ba.raiseEventFromUI(AutoCompleteEditTextWrapper.this.getObject(), String.valueOf(eventName) + "_itemclick", String.valueOf(a.getAdapter().getItem(position)));
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void SetItems(BA ba, List Items) {
        MyArrayAdapter aa = new MyArrayAdapter(ba.context, Items.getObject(), getTextSize(), getTypeface(), getGravity(), getTextColor());
        AutoCompleteTextView a = (AutoCompleteTextView) getObject();
        a.setAdapter(aa);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void SetItems2(BA ba, List Items, Typeface Typeface, int Gravity, float TextSize, int TextColor) {
        MyArrayAdapter aa = new MyArrayAdapter(ba.context, Items.getObject(), TextSize, Typeface, Gravity, TextColor);
        AutoCompleteTextView a = (AutoCompleteTextView) getObject();
        a.setAdapter(aa);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void ShowDropDown() {
        AutoCompleteTextView a = (AutoCompleteTextView) getObject();
        a.showDropDown();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void DismissDropDown() {
        AutoCompleteTextView a = (AutoCompleteTextView) getObject();
        a.dismissDropDown();
    }

    @BA.Hide
    public static View build(Object prev, HashMap<String, Object> props, boolean designer, Object tag) throws Exception {
        AutoCompleteTextView v;
        if (prev == null) {
            v = (AutoCompleteTextView) ViewWrapper.buildNativeView((Context) tag, AutoCompleteTextView.class, props, designer);
        } else {
            v = (AutoCompleteTextView) prev;
        }
        return EditTextWrapper.build(v, props, designer, tag);
    }

    @BA.Hide
    public static class MyArrayAdapter extends ArrayAdapter<String> {
        int gravity;
        int textColor;
        float textSize;
        private Typeface typeface;

        public MyArrayAdapter(Context context, java.util.List list, float textSize, Typeface typeface, int gravity, int textColor) {
            super(context, 0, list);
            this.typeface = typeface;
            this.textColor = textColor;
            this.textSize = textSize;
            this.gravity = gravity;
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public View getView(int position, View convertView, ViewGroup parent) {
            TextView tv;
            if (convertView == null) {
                tv = new TextView(getContext());
                tv.setLayoutParams(new AbsListView.LayoutParams(-1, -1));
                int p = Common.DipToCurrent(10);
                tv.setPadding(p, p, p, p);
                tv.setTextColor(this.textColor);
                tv.setTextSize(this.textSize);
                tv.setTypeface(this.typeface);
                tv.setGravity(this.gravity);
            } else {
                tv = (TextView) convertView;
            }
            tv.setText(getItem(position));
            return tv;
        }
    }
}

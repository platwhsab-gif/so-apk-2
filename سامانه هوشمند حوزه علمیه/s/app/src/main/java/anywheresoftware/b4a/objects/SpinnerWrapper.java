package anywheresoftware.b4a.objects;

import android.R;
import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.keywords.LayoutBuilder;
import anywheresoftware.b4a.objects.collections.List;
import java.util.ArrayList;
import java.util.HashMap;

@BA.ActivityObject
@BA.ShortName("Spinner")
/* loaded from: classes.dex */
public class SpinnerWrapper extends ViewWrapper<B4ASpinner> implements LayoutBuilder.DesignerTextSizeMethod {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // anywheresoftware.b4a.objects.ViewWrapper
    @BA.Hide
    public void innerInitialize(BA ba, String eventName, boolean keepOldObject) {
        if (!keepOldObject) {
            setObject(new B4ASpinner(ba.context));
        }
        super.innerInitialize(ba, eventName, true);
        ((B4ASpinner) getObject()).ba = ba;
        ((B4ASpinner) getObject()).eventName = eventName;
        ((B4ASpinner) getObject()).disallowItemClick = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int getSize() {
        return ((B4ASpinner) getObject()).adapter.getCount();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int getSelectedIndex() {
        return ((B4ASpinner) getObject()).selectedItem;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setSelectedIndex(int value) {
        ((B4ASpinner) getObject()).disallowItemClick = true;
        try {
            ((B4ASpinner) getObject()).setSelection(value);
            ((B4ASpinner) getObject()).selectedItem = value;
        } finally {
            ((B4ASpinner) getObject()).disallowItemClick = false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String getSelectedItem() {
        Object o = ((B4ASpinner) getObject()).getItemAtPosition(((B4ASpinner) getObject()).selectedItem);
        if (o == null) {
            o = "";
        }
        return String.valueOf(o);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int IndexOf(String value) {
        return ((B4ASpinner) getObject()).adapter.items.indexOf(value);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String getPrompt() {
        return (String) ((B4ASpinner) getObject()).getPrompt();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setPrompt(CharSequence title) {
        if (title == null || title.length() == 0) {
            title = null;
        }
        ((B4ASpinner) getObject()).setPrompt(title);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void Add(String Item) {
        ((B4ASpinner) getObject()).disallowItemClick = true;
        try {
            ((B4ASpinner) getObject()).adapter.items.add(Item);
            ((B4ASpinner) getObject()).adapter.notifyDataSetChanged();
            if (((B4ASpinner) getObject()).selectedItem == -1) {
                ((B4ASpinner) getObject()).selectedItem = 0;
            }
        } finally {
            ((B4ASpinner) getObject()).disallowItemClick = false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void AddAll(List List) {
        ((B4ASpinner) getObject()).disallowItemClick = true;
        try {
            ((B4ASpinner) getObject()).adapter.items.addAll(List.getObject());
            ((B4ASpinner) getObject()).adapter.notifyDataSetChanged();
            if (((B4ASpinner) getObject()).selectedItem == -1) {
                ((B4ASpinner) getObject()).selectedItem = 0;
            }
        } finally {
            ((B4ASpinner) getObject()).disallowItemClick = false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String GetItem(int Index) {
        return String.valueOf(((B4ASpinner) getObject()).adapter.getItem(Index));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void RemoveAt(int Index) {
        ((B4ASpinner) getObject()).disallowItemClick = true;
        try {
            ((B4ASpinner) getObject()).adapter.items.remove(Index);
            ((B4ASpinner) getObject()).adapter.notifyDataSetChanged();
            if (((B4ASpinner) getObject()).selectedItem == ((B4ASpinner) getObject()).adapter.getCount()) {
                B4ASpinner b4ASpinner = (B4ASpinner) getObject();
                b4ASpinner.selectedItem--;
            }
        } finally {
            ((B4ASpinner) getObject()).disallowItemClick = false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void Clear() {
        ((B4ASpinner) getObject()).disallowItemClick = true;
        try {
            ((B4ASpinner) getObject()).adapter.items.clear();
            ((B4ASpinner) getObject()).adapter.notifyDataSetChanged();
            ((B4ASpinner) getObject()).selectedItem = -1;
        } finally {
            ((B4ASpinner) getObject()).disallowItemClick = false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setTextColor(int Color) {
        ((B4ASpinner) getObject()).adapter.textColor = Color;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int getTextColor() {
        return ((B4ASpinner) getObject()).adapter.textColor;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setDropdownTextColor(int Color) {
        ((B4ASpinner) getObject()).adapter.dropdownTextColor = Color;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int getDropdownTextColor() {
        return ((B4ASpinner) getObject()).adapter.dropdownTextColor;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setDropdownBackgroundColor(int Color) {
        ((B4ASpinner) getObject()).adapter.ddbackgroundColor = Color;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int getDropdownBackgroundColor() {
        return ((B4ASpinner) getObject()).adapter.ddbackgroundColor;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // anywheresoftware.b4a.keywords.LayoutBuilder.DesignerTextSizeMethod
    public void setTextSize(float TextSize) {
        ((B4ASpinner) getObject()).adapter.textSize = TextSize;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // anywheresoftware.b4a.keywords.LayoutBuilder.DesignerTextSizeMethod
    public float getTextSize() {
        float pixels = ((B4ASpinner) getObject()).adapter.textSize;
        return pixels;
    }

    @BA.Hide
    public static class B4ASpinner extends Spinner {
        public B4ASpinnerAdapter adapter;
        public BA ba;
        public boolean disallowItemClick;
        public String eventName;
        int selectedItem;

        public B4ASpinner(Context context) {
            super(context);
            this.selectedItem = -1;
            this.disallowItemClick = true;
            this.adapter = new B4ASpinnerAdapter(context);
            setAdapter((SpinnerAdapter) this.adapter);
        }

        @Override // android.widget.AbsSpinner, android.widget.AdapterView
        public void setSelection(int position) {
            super.setSelection(position);
            this.selectedItem = position;
            if (this.ba != null && !this.disallowItemClick) {
                this.ba.raiseEventFromUI(this, String.valueOf(this.eventName) + "_itemclick", Integer.valueOf(this.selectedItem), this.adapter.getItem(this.selectedItem));
            }
        }
    }

    @BA.Hide
    public static View build(Object prev, HashMap<String, Object> props, boolean designer, Object tag) throws Exception {
        if (prev == null) {
            prev = ViewWrapper.buildNativeView((Context) tag, B4ASpinner.class, props, designer);
        }
        B4ASpinner list = (B4ASpinner) ViewWrapper.build(prev, props, designer);
        Float f = (Float) props.get("fontsize");
        if (f != null) {
            list.adapter.textSize = f.floatValue();
            list.adapter.textColor = ((Integer) props.get("textColor")).intValue();
            if (Color.alpha(list.adapter.textColor) == 0 || list.adapter.textColor == -984833) {
                list.adapter.textColor = 0;
            }
        }
        if (designer) {
            list.adapter.items.clear();
            list.adapter.items.add(props.get("name"));
            list.adapter.notifyDataSetChanged();
        }
        String prompt = (String) props.get("prompt");
        if (prompt != null && prompt.length() > 0) {
            list.setPrompt(prompt);
        }
        return list;
    }

    @BA.Hide
    public static class B4ASpinnerAdapter extends BaseAdapter implements SpinnerAdapter {
        private LayoutInflater inflater;
        ArrayList<Object> items = new ArrayList<>();
        public float textSize = 16.0f;
        public int textColor = 0;
        public int dropdownTextColor = 0;
        public int ddbackgroundColor = 0;

        public B4ASpinnerAdapter(Context context) {
            this.inflater = (LayoutInflater) context.getSystemService("layout_inflater");
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return this.items.size();
        }

        @Override // android.widget.Adapter
        public Object getItem(int position) {
            return this.items.get(position);
        }

        @Override // android.widget.Adapter
        public long getItemId(int position) {
            return 0L;
        }

        @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
        public View getDropDownView(int position, View convertView, ViewGroup parent) {
            if (convertView == null) {
                convertView = this.inflater.inflate(R.layout.simple_spinner_dropdown_item, parent, false);
                ((TextView) convertView).setTextSize(this.textSize);
                if (this.textColor != 0 && this.dropdownTextColor == 0) {
                    ((TextView) convertView).setTextColor(this.textColor);
                } else if (this.dropdownTextColor != 0) {
                    ((TextView) convertView).setTextColor(this.dropdownTextColor);
                }
                if (this.ddbackgroundColor != 0) {
                    convertView.setBackgroundColor(this.ddbackgroundColor);
                }
            }
            TextView tv = (TextView) convertView;
            Object o = this.items.get(position);
            if (o instanceof CharSequence) {
                tv.setText((CharSequence) o);
            } else {
                tv.setText(String.valueOf(o));
            }
            return convertView;
        }

        @Override // android.widget.Adapter
        public View getView(int position, View convertView, ViewGroup parent) {
            if (convertView == null) {
                convertView = this.inflater.inflate(R.layout.simple_spinner_item, parent, false);
                ((TextView) convertView).setTextSize(this.textSize);
                if (this.textColor != 0) {
                    ((TextView) convertView).setTextColor(this.textColor);
                }
            }
            TextView tv = (TextView) convertView;
            Object o = this.items.get(position);
            if (o instanceof CharSequence) {
                tv.setText((CharSequence) o);
            } else {
                tv.setText(String.valueOf(o));
            }
            return convertView;
        }
    }
}

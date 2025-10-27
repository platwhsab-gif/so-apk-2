package de.amberhome.objects.appcompat;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.support.v7.widget.AppCompatSpinner;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.keywords.Common;
import anywheresoftware.b4a.objects.CustomViewWrapper;
import anywheresoftware.b4a.objects.LabelWrapper;
import anywheresoftware.b4a.objects.PanelWrapper;
import anywheresoftware.b4a.objects.R;
import anywheresoftware.b4a.objects.ViewWrapper;
import anywheresoftware.b4a.objects.collections.List;
import anywheresoftware.b4a.objects.collections.Map;
import java.util.ArrayList;

@BA.ActivityObject
@BA.ShortName("ACSpinner")
/* loaded from: classes.dex */
public class ACSpinnerWrapper extends ViewWrapper<ACB4ASpinner> implements Common.DesignerCustomView {
    public static final int THEME_DARK = 1;
    public static final int THEME_LIGHT = 2;
    private int mTheme = 0;

    @Override // anywheresoftware.b4a.objects.ViewWrapper
    public void Initialize(BA ba, String EventName) {
        super.Initialize(ba, EventName);
    }

    public void Initialize2(BA ba, String EventName, int Theme) {
        this.mTheme = 1;
        super.Initialize(ba, EventName);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // anywheresoftware.b4a.objects.ViewWrapper
    @BA.Hide
    public void innerInitialize(BA ba, String eventName, boolean keepOldObject) {
        ContextThemeWrapper wrapper;
        if (!keepOldObject) {
            if (this.mTheme == 1) {
                wrapper = new ContextThemeWrapper(ba.context, R.style.ThemeOverlay_AppCompat_Dark);
            } else if (this.mTheme == 2) {
                wrapper = new ContextThemeWrapper(ba.context, R.style.ThemeOverlay_AppCompat);
            } else {
                wrapper = ba.activity;
            }
            setObject(new ACB4ASpinner(wrapper));
        }
        super.innerInitialize(ba, eventName, true);
        ((ACB4ASpinner) getObject()).ba = ba;
        ((ACB4ASpinner) getObject()).eventName = eventName;
        ((ACB4ASpinner) getObject()).disallowItemClick = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // anywheresoftware.b4a.keywords.Common.DesignerCustomView
    public void DesignerCreateView(PanelWrapper base, LabelWrapper label, Map props) {
        setPrompt(label.getText());
        setTextSize(label.getTextSize());
        setTextColor(label.getTextColor());
        setTag(base.getTag());
        setVisible(base.getVisible());
        setEnabled(base.getEnabled());
        if (props.Get("DropDownTextColor") != null && ((Integer) props.Get("DropDownTextColor")).intValue() != -984833) {
            setDropdownTextColor(((Integer) props.Get("DropDownTextColor")).intValue());
        }
        if (props.Get("DropDownBackgroundColor") != null && ((Integer) props.Get("DropDownBackgroundColor")).intValue() != -984833) {
            setDropdownBackgroundColor(((Integer) props.Get("DropDownBackgroundColor")).intValue());
        }
        CustomViewWrapper.replaceBaseWithView(base, (View) getObject());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int getSize() {
        return ((ACB4ASpinner) getObject()).adapter.getCount();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int getSelectedIndex() {
        return ((ACB4ASpinner) getObject()).selectedItem;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setSelectedIndex(int value) {
        ((ACB4ASpinner) getObject()).disallowItemClick = true;
        try {
            ((ACB4ASpinner) getObject()).setSelection(value);
            ((ACB4ASpinner) getObject()).selectedItem = value;
        } finally {
            ((ACB4ASpinner) getObject()).disallowItemClick = false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String getSelectedItem() {
        Object o = ((ACB4ASpinner) getObject()).getItemAtPosition(((ACB4ASpinner) getObject()).selectedItem);
        return (String) (o == null ? "" : o);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int IndexOf(CharSequence value) {
        return ((ACB4ASpinner) getObject()).adapter.items.indexOf(value);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String getPrompt() {
        return String.valueOf(((ACB4ASpinner) getObject()).getPrompt());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setPrompt(CharSequence title) {
        if (title == null || title.length() == 0) {
            title = null;
        }
        ((ACB4ASpinner) getObject()).setPrompt(title);
    }

    public void Add(CharSequence Item) {
        Add2(Item, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void Add2(CharSequence Item, Drawable Icon) {
        ((ACB4ASpinner) getObject()).disallowItemClick = true;
        try {
            ((ACB4ASpinner) getObject()).adapter.items.add(Item);
            ((ACB4ASpinner) getObject()).adapter.icons.add(Icon);
            ((ACB4ASpinner) getObject()).adapter.notifyDataSetChanged();
            if (((ACB4ASpinner) getObject()).selectedItem == -1) {
                ((ACB4ASpinner) getObject()).selectedItem = 0;
            }
        } finally {
            ((ACB4ASpinner) getObject()).disallowItemClick = false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void AddAll(List List) {
        ((ACB4ASpinner) getObject()).disallowItemClick = true;
        try {
            ((ACB4ASpinner) getObject()).adapter.items.addAll(List.getObject());
            for (int i = 0; i < List.getSize(); i++) {
                ((ACB4ASpinner) getObject()).adapter.icons.add(null);
            }
            ((ACB4ASpinner) getObject()).adapter.notifyDataSetChanged();
            if (((ACB4ASpinner) getObject()).selectedItem == -1) {
                ((ACB4ASpinner) getObject()).selectedItem = 0;
            }
        } finally {
            ((ACB4ASpinner) getObject()).disallowItemClick = false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String GetItem(int Index) {
        return String.valueOf(((ACB4ASpinner) getObject()).adapter.getItem(Index));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void RemoveAt(int Index) {
        ((ACB4ASpinner) getObject()).disallowItemClick = true;
        try {
            ((ACB4ASpinner) getObject()).adapter.items.remove(Index);
            ((ACB4ASpinner) getObject()).adapter.icons.remove(Index);
            ((ACB4ASpinner) getObject()).adapter.notifyDataSetChanged();
            if (((ACB4ASpinner) getObject()).selectedItem == ((ACB4ASpinner) getObject()).adapter.getCount()) {
                ACB4ASpinner aCB4ASpinner = (ACB4ASpinner) getObject();
                aCB4ASpinner.selectedItem--;
            }
        } finally {
            ((ACB4ASpinner) getObject()).disallowItemClick = false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void Clear() {
        ((ACB4ASpinner) getObject()).disallowItemClick = true;
        try {
            ((ACB4ASpinner) getObject()).adapter.items.clear();
            ((ACB4ASpinner) getObject()).adapter.notifyDataSetChanged();
            ((ACB4ASpinner) getObject()).selectedItem = -1;
        } finally {
            ((ACB4ASpinner) getObject()).disallowItemClick = false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setTextColor(int Color) {
        ((ACB4ASpinner) getObject()).adapter.textColor = Color;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int getTextColor() {
        return ((ACB4ASpinner) getObject()).adapter.textColor;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setDropdownTextColor(int Color) {
        ((ACB4ASpinner) getObject()).adapter.dropdownTextColor = Color;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int getDropdownTextColor() {
        return ((ACB4ASpinner) getObject()).adapter.dropdownTextColor;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setDropdownBackgroundColor(int Color) {
        ((ACB4ASpinner) getObject()).adapter.ddbackgroundColor = Color;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int getDropdownBackgroundColor() {
        return ((ACB4ASpinner) getObject()).adapter.ddbackgroundColor;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setTextSize(float TextSize) {
        ((ACB4ASpinner) getObject()).adapter.textSize = TextSize;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public float getTextSize() {
        float pixels = ((ACB4ASpinner) getObject()).adapter.textSize;
        return pixels;
    }

    @Override // anywheresoftware.b4a.keywords.Common.DesignerCustomView
    @BA.Hide
    public void _initialize(BA ba, Object activityClass, String EventName) {
        Initialize(ba, EventName);
    }

    @Override // anywheresoftware.b4a.objects.ViewWrapper
    public void Invalidate2(Rect Rect) {
        super.Invalidate2(Rect);
    }

    @Override // anywheresoftware.b4a.objects.ViewWrapper
    public void Invalidate3(int Left, int Top, int Right, int Bottom) {
        super.Invalidate3(Left, Top, Right, Bottom);
    }

    @Override // anywheresoftware.b4a.objects.ViewWrapper
    public void SetColorAnimated(int Duration, int FromColor, int ToColor) {
        super.SetColorAnimated(Duration, FromColor, ToColor);
    }

    @Override // anywheresoftware.b4a.objects.ViewWrapper
    public void SetVisibleAnimated(int Duration, boolean Visible) {
        super.SetVisibleAnimated(Duration, Visible);
    }

    @Override // anywheresoftware.b4a.objects.ViewWrapper
    public void SetLayoutAnimated(int Duration, int Left, int Top, int Width, int Height) {
        super.SetLayoutAnimated(Duration, Left, Top, Width, Height);
    }

    @Override // anywheresoftware.b4a.objects.ViewWrapper
    public void SetLayout(int Left, int Top, int Width, int Height) {
        super.SetLayout(Left, Top, Width, Height);
    }

    @Override // anywheresoftware.b4a.objects.ViewWrapper
    public void setLeft(int Left) {
        super.setLeft(Left);
    }

    @Override // anywheresoftware.b4a.objects.ViewWrapper
    public int getLeft() {
        return super.getLeft();
    }

    @Override // anywheresoftware.b4a.objects.ViewWrapper
    public void setTop(int Top) {
        super.setTop(Top);
    }

    @Override // anywheresoftware.b4a.objects.ViewWrapper
    public int getTop() {
        return super.getTop();
    }

    @Override // anywheresoftware.b4a.objects.ViewWrapper
    public void setWidth(int Width) {
        super.setWidth(Width);
    }

    @Override // anywheresoftware.b4a.objects.ViewWrapper
    public int getWidth() {
        return super.getWidth();
    }

    @Override // anywheresoftware.b4a.objects.ViewWrapper
    public void setHeight(int Height) {
        super.setHeight(Height);
    }

    @Override // anywheresoftware.b4a.objects.ViewWrapper
    public int getHeight() {
        return super.getHeight();
    }

    @BA.Hide
    public static class ACB4ASpinner extends AppCompatSpinner {
        public ACB4ASpinnerAdapter adapter;
        public BA ba;
        public boolean disallowItemClick;
        public String eventName;
        int selectedItem;

        public ACB4ASpinner(Context context) {
            super(context);
            this.selectedItem = -1;
            this.disallowItemClick = true;
            this.adapter = new ACB4ASpinnerAdapter(context);
            setAdapter((SpinnerAdapter) this.adapter);
        }

        @Override // android.widget.AbsSpinner, android.widget.AdapterView
        public void setSelection(int position) {
            super.setSelection(position);
            this.selectedItem = position;
            if (this.ba != null && !this.disallowItemClick) {
                this.ba.raiseEventFromUI(this, this.eventName + "_itemclick", Integer.valueOf(this.selectedItem), this.adapter.getItem(this.selectedItem));
            }
        }
    }

    @BA.Hide
    public static class ACB4ASpinnerAdapter extends BaseAdapter implements SpinnerAdapter {
        private LayoutInflater inflater;
        ArrayList<Object> items = new ArrayList<>();
        ArrayList<Object> icons = new ArrayList<>();
        public float textSize = 16.0f;
        public int textColor = 0;
        public int dropdownTextColor = 0;
        public int ddbackgroundColor = 0;

        public ACB4ASpinnerAdapter(Context context) {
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
                convertView = this.inflater.inflate(R.layout.ac_spinner_row_layout, parent, false);
                TextView tv = (TextView) convertView.findViewById(R.id.text);
                tv.setTextSize(this.textSize);
                if (this.textColor != 0 && this.dropdownTextColor == 0) {
                    tv.setTextColor(this.textColor);
                } else if (this.dropdownTextColor != 0) {
                    tv.setTextColor(this.dropdownTextColor);
                }
                if (this.ddbackgroundColor != 0) {
                    convertView.setBackgroundColor(this.ddbackgroundColor);
                }
            }
            TextView tv2 = (TextView) convertView.findViewById(R.id.text);
            Object o = this.items.get(position);
            if (o instanceof CharSequence) {
                tv2.setText((CharSequence) o);
            } else {
                tv2.setText(String.valueOf(o));
            }
            ImageView iv = (ImageView) convertView.findViewById(R.id.icon);
            if (hasIcon()) {
                Object oi = this.icons.get(position);
                if (oi == null) {
                    iv.setImageDrawable(null);
                } else if (oi instanceof Drawable) {
                    iv.setImageDrawable((Drawable) oi);
                } else if (oi instanceof Bitmap) {
                    iv.setImageBitmap((Bitmap) oi);
                }
            } else {
                iv.setVisibility(8);
            }
            return convertView;
        }

        @Override // android.widget.Adapter
        public View getView(int position, View convertView, ViewGroup parent) {
            if (convertView == null) {
                convertView = this.inflater.inflate(R.layout.ac_spinner_row_layout, parent, false);
                TextView tv = (TextView) convertView.findViewById(R.id.text);
                tv.setTextSize(this.textSize);
                if (this.textColor != 0) {
                    tv.setTextColor(this.textColor);
                }
            }
            TextView tv2 = (TextView) convertView.findViewById(R.id.text);
            Object o = this.items.get(position);
            if (o instanceof CharSequence) {
                tv2.setText((CharSequence) o);
            } else {
                tv2.setText(String.valueOf(o));
            }
            ImageView iv = (ImageView) convertView.findViewById(R.id.icon);
            if (hasIcon()) {
                Object oi = this.icons.get(position);
                if (oi == null) {
                    iv.setImageDrawable(null);
                } else if (oi instanceof Drawable) {
                    iv.setImageDrawable((Drawable) oi);
                } else if (oi instanceof Bitmap) {
                    iv.setImageBitmap((Bitmap) oi);
                }
            } else {
                iv.setVisibility(8);
            }
            return convertView;
        }

        private boolean hasIcon() {
            for (int i = 0; i < this.icons.size(); i++) {
                if (this.icons.get(i) != null) {
                    return true;
                }
            }
            return false;
        }
    }
}

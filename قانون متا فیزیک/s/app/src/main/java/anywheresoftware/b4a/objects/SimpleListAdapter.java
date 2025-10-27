package anywheresoftware.b4a.objects;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.TextView;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.BALayout;
import anywheresoftware.b4a.keywords.Common;
import anywheresoftware.b4a.keywords.constants.Colors;
import java.util.ArrayList;

@BA.Hide
/* loaded from: classes.dex */
public class SimpleListAdapter extends BaseAdapter implements ListAdapter {
    private static final int SINGLE_LINE_ITEM = 0;
    private static final int TWO_LINES_AND_BITMAP_ITEM = 2;
    private static final int TWO_LINES_ITEM = 1;
    public SingleLineLayout SingleLine;
    public TwoLinesLayout TwoLines;
    public TwoLinesAndBitmapLayout TwoLinesAndBitmap;
    public BALayout dummyParent;
    public ArrayList<SimpleItem> items = new ArrayList<>();
    private ItemLayout[] layouts = new ItemLayout[3];

    public interface ItemLayout {
        int getItemHeight();
    }

    public interface SimpleItem {
        void addNewToLayout(ViewGroup viewGroup, SimpleListAdapter simpleListAdapter);

        Object getReturnValue();

        int getType();

        void updateExisting(ViewGroup viewGroup, SimpleListAdapter simpleListAdapter);
    }

    public SimpleListAdapter(Context context) {
        boolean z = false;
        TwoLinesAndBitmapLayout twoLinesAndBitmapLayout = null;
        this.dummyParent = new BALayout(context);
        this.SingleLine = new SingleLineLayout(this.dummyParent, z, twoLinesAndBitmapLayout, twoLinesAndBitmapLayout);
        this.TwoLines = new TwoLinesLayout(this.dummyParent, z, twoLinesAndBitmapLayout, twoLinesAndBitmapLayout);
        this.TwoLinesAndBitmap = new TwoLinesAndBitmapLayout(this.dummyParent, twoLinesAndBitmapLayout);
        this.layouts[0] = this.SingleLine;
        this.layouts[1] = this.TwoLines;
        this.layouts[2] = this.TwoLinesAndBitmap;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int position) {
        return this.items.get(position).getType();
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return 3;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.items.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return this.items.get(position).getReturnValue();
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        SimpleItem item = this.items.get(position);
        if (convertView == null) {
            BALayout bl = new BALayout(parent.getContext());
            bl.setLayoutParams(new AbsListView.LayoutParams(-1, this.layouts[item.getType()].getItemHeight()));
            item.addNewToLayout(bl, this);
            convertView = bl;
        }
        item.updateExisting((ViewGroup) convertView, this);
        return convertView;
    }

    public static class SingleLineLayout implements ItemLayout {
        public Drawable Background;
        public LabelWrapper Label;
        protected int itemHeight;

        private SingleLineLayout(ViewGroup dummyParent, boolean dontSetLayout) {
            TextView t = new TextView(dummyParent.getContext());
            this.Label = new LabelWrapper();
            this.Label.setObject(t);
            if (!dontSetLayout) {
                t.setTextSize(22.5f);
                t.setTextColor(-1);
                this.itemHeight = Common.DipToCurrent(50);
                t.setGravity(16);
                dummyParent.addView(t, new BALayout.LayoutParams(Common.DipToCurrent(5), 0, -1, -1));
            }
        }

        /* synthetic */ SingleLineLayout(ViewGroup viewGroup, boolean z, SingleLineLayout singleLineLayout) {
            this(viewGroup, z);
        }

        /* synthetic */ SingleLineLayout(ViewGroup viewGroup, boolean z, SingleLineLayout singleLineLayout, SingleLineLayout singleLineLayout2) {
            this(viewGroup, z);
        }

        @Override // anywheresoftware.b4a.objects.SimpleListAdapter.ItemLayout
        public int getItemHeight() {
            return this.itemHeight;
        }

        public void setItemHeight(int Height) {
            this.itemHeight = Height;
        }
    }

    public static class TwoLinesLayout extends SingleLineLayout {
        public LabelWrapper SecondLabel;

        /* synthetic */ TwoLinesLayout(ViewGroup viewGroup, boolean z, TwoLinesLayout twoLinesLayout) {
            this(viewGroup, z);
        }

        /* synthetic */ TwoLinesLayout(ViewGroup viewGroup, boolean z, TwoLinesLayout twoLinesLayout, TwoLinesLayout twoLinesLayout2) {
            this(viewGroup, z);
        }

        /* JADX WARN: Multi-variable type inference failed */
        private TwoLinesLayout(ViewGroup dummyParent, boolean dontSetLayout) {
            super(dummyParent, true, null);
            TextView t2 = new TextView(dummyParent.getContext());
            this.SecondLabel = new LabelWrapper();
            this.SecondLabel.setObject(t2);
            if (!dontSetLayout) {
                TextView t = (TextView) this.Label.getObject();
                t.setTextSize(19.5f);
                t2.setTextSize(16.5f);
                this.itemHeight = Common.DipToCurrent(60);
                t.setGravity(80);
                t2.setGravity(48);
                t.setTextColor(-1);
                t2.setTextColor(Colors.Gray);
                dummyParent.addView(t, new BALayout.LayoutParams(Common.DipToCurrent(5), 0, -1, Common.DipToCurrent(30)));
                dummyParent.addView(t2, new BALayout.LayoutParams(Common.DipToCurrent(5), Common.DipToCurrent(32), -1, Common.DipToCurrent(28)));
            }
        }
    }

    public static class TwoLinesAndBitmapLayout extends TwoLinesLayout {
        public ImageViewWrapper ImageView;

        /* synthetic */ TwoLinesAndBitmapLayout(ViewGroup viewGroup, TwoLinesAndBitmapLayout twoLinesAndBitmapLayout) {
            this(viewGroup);
        }

        /* JADX WARN: Multi-variable type inference failed */
        private TwoLinesAndBitmapLayout(ViewGroup dummyParent) {
            super(dummyParent, true, null);
            TextView t = (TextView) this.Label.getObject();
            TextView t2 = (TextView) this.SecondLabel.getObject();
            t.setTextSize(19.5f);
            t2.setTextSize(16.5f);
            this.itemHeight = Common.DipToCurrent(60);
            t.setGravity(80);
            t2.setGravity(48);
            t.setTextColor(-1);
            t2.setTextColor(Colors.Gray);
            dummyParent.addView(t, new BALayout.LayoutParams(Common.DipToCurrent(60), 0, -1, Common.DipToCurrent(30)));
            dummyParent.addView(t2, new BALayout.LayoutParams(Common.DipToCurrent(60), Common.DipToCurrent(32), -1, Common.DipToCurrent(28)));
            ImageView iv = new ImageView(dummyParent.getContext());
            this.ImageView = new ImageViewWrapper();
            this.ImageView.setObject(iv);
            dummyParent.addView(iv, new BALayout.LayoutParams(Common.DipToCurrent(5), Common.DipToCurrent(5), Common.DipToCurrent(50), Common.DipToCurrent(50)));
        }
    }

    @BA.Hide
    public static class SingleLineData implements SimpleItem {
        public Object ReturnValue;
        public CharSequence Text;

        /* JADX WARN: Multi-variable type inference failed */
        @Override // anywheresoftware.b4a.objects.SimpleListAdapter.SimpleItem
        @BA.Hide
        public void addNewToLayout(ViewGroup layout2, SimpleListAdapter adapter) {
            layout2.setBackgroundDrawable(adapter.SingleLine.Background);
            addNewToLayoutImpl(layout2, (TextView) adapter.SingleLine.Label.getObject());
        }

        protected void addNewToLayoutImpl(ViewGroup layout2, TextView model) {
            TextView tv = new TextView(layout2.getContext());
            layout2.addView(tv, model.getLayoutParams());
            tv.setBackgroundDrawable(model.getBackground());
            tv.setTextSize(model.getTextSize() / layout2.getContext().getResources().getDisplayMetrics().scaledDensity);
            tv.setTextColor(model.getTextColors());
            tv.setGravity(model.getGravity());
            tv.setVisibility(model.getVisibility());
            tv.setTypeface(model.getTypeface());
        }

        @Override // anywheresoftware.b4a.objects.SimpleListAdapter.SimpleItem
        @BA.Hide
        public void updateExisting(ViewGroup layout2, SimpleListAdapter adapter) {
            ((TextView) layout2.getChildAt(0)).setText(this.Text);
        }

        @Override // anywheresoftware.b4a.objects.SimpleListAdapter.SimpleItem
        @BA.Hide
        public int getType() {
            return 0;
        }

        @Override // anywheresoftware.b4a.objects.SimpleListAdapter.SimpleItem
        @BA.Hide
        public Object getReturnValue() {
            return this.ReturnValue == null ? String.valueOf(this.Text) : this.ReturnValue;
        }
    }

    @BA.Hide
    public static class TwoLinesData extends SingleLineData {
        public CharSequence SecondLineText;

        /* JADX WARN: Multi-variable type inference failed */
        @Override // anywheresoftware.b4a.objects.SimpleListAdapter.SingleLineData, anywheresoftware.b4a.objects.SimpleListAdapter.SimpleItem
        @BA.Hide
        public void addNewToLayout(ViewGroup layout2, SimpleListAdapter adapter) {
            layout2.setBackgroundDrawable(adapter.TwoLines.Background);
            super.addNewToLayoutImpl(layout2, (TextView) adapter.TwoLines.Label.getObject());
            super.addNewToLayoutImpl(layout2, (TextView) adapter.TwoLines.SecondLabel.getObject());
        }

        @Override // anywheresoftware.b4a.objects.SimpleListAdapter.SingleLineData, anywheresoftware.b4a.objects.SimpleListAdapter.SimpleItem
        @BA.Hide
        public void updateExisting(ViewGroup layout2, SimpleListAdapter adapter) {
            super.updateExisting(layout2, adapter);
            ((TextView) layout2.getChildAt(1)).setText(this.SecondLineText);
        }

        @Override // anywheresoftware.b4a.objects.SimpleListAdapter.SingleLineData, anywheresoftware.b4a.objects.SimpleListAdapter.SimpleItem
        @BA.Hide
        public int getType() {
            return 1;
        }
    }

    @BA.Hide
    public static class TwoLinesAndBitmapData extends TwoLinesData {
        public Bitmap Bitmap;

        /* JADX WARN: Multi-variable type inference failed */
        @Override // anywheresoftware.b4a.objects.SimpleListAdapter.TwoLinesData, anywheresoftware.b4a.objects.SimpleListAdapter.SingleLineData, anywheresoftware.b4a.objects.SimpleListAdapter.SimpleItem
        @BA.Hide
        public void addNewToLayout(ViewGroup layout2, SimpleListAdapter adapter) {
            layout2.setBackgroundDrawable(adapter.TwoLinesAndBitmap.Background);
            super.addNewToLayoutImpl(layout2, (TextView) adapter.TwoLinesAndBitmap.Label.getObject());
            super.addNewToLayoutImpl(layout2, (TextView) adapter.TwoLinesAndBitmap.SecondLabel.getObject());
            ImageView iv = new ImageView(layout2.getContext());
            ImageView model = (ImageView) adapter.TwoLinesAndBitmap.ImageView.getObject();
            layout2.addView(iv, model.getLayoutParams());
            iv.setVisibility(model.getVisibility());
        }

        @Override // anywheresoftware.b4a.objects.SimpleListAdapter.TwoLinesData, anywheresoftware.b4a.objects.SimpleListAdapter.SingleLineData, anywheresoftware.b4a.objects.SimpleListAdapter.SimpleItem
        @BA.Hide
        public void updateExisting(ViewGroup layout2, SimpleListAdapter adapter) {
            super.updateExisting(layout2, adapter);
            ImageView iv = (ImageView) layout2.getChildAt(2);
            iv.setVisibility(this.Bitmap != null ? 0 : 8);
            if (this.Bitmap != null) {
                iv.setBackgroundDrawable(new BitmapDrawable(this.Bitmap));
            }
        }

        @Override // anywheresoftware.b4a.objects.SimpleListAdapter.TwoLinesData, anywheresoftware.b4a.objects.SimpleListAdapter.SingleLineData, anywheresoftware.b4a.objects.SimpleListAdapter.SimpleItem
        @BA.Hide
        public int getType() {
            return 2;
        }
    }
}

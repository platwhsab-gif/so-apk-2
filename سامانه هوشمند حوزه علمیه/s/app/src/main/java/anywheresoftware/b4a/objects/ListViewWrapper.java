package anywheresoftware.b4a.objects;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.DynamicBuilder;
import anywheresoftware.b4a.objects.SimpleListAdapter;
import java.util.HashMap;

@BA.ActivityObject
@BA.ShortName("ListView")
/* loaded from: classes.dex */
public class ListViewWrapper extends ViewWrapper<SimpleListView> {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // anywheresoftware.b4a.objects.ViewWrapper
    @BA.Hide
    public void innerInitialize(final BA ba, final String eventName, boolean keepOldObject) {
        if (!keepOldObject) {
            SimpleListView s = new SimpleListView(ba.context);
            setObject(s);
        }
        super.innerInitialize(ba, eventName, true);
        if (ba.subExists(String.valueOf(eventName) + "_itemclick")) {
            ((SimpleListView) getObject()).setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: anywheresoftware.b4a.objects.ListViewWrapper.1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // android.widget.AdapterView.OnItemClickListener
                public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                    ba.raiseEventFromUI(ListViewWrapper.this.getObject(), String.valueOf(eventName) + "_itemclick", Integer.valueOf(position), ((SimpleListView) ListViewWrapper.this.getObject()).adapter.getItem(position));
                }
            });
        }
        if (ba.subExists(String.valueOf(eventName) + "_itemlongclick")) {
            ((SimpleListView) getObject()).setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() { // from class: anywheresoftware.b4a.objects.ListViewWrapper.2
                /* JADX WARN: Multi-variable type inference failed */
                @Override // android.widget.AdapterView.OnItemLongClickListener
                public boolean onItemLongClick(AdapterView<?> parent, View view, int position, long id) {
                    ba.raiseEventFromUI(ListViewWrapper.this.getObject(), String.valueOf(eventName) + "_itemlongclick", Integer.valueOf(position), ((SimpleListView) ListViewWrapper.this.getObject()).adapter.getItem(position));
                    return true;
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int getSize() {
        return ((SimpleListView) getObject()).adapter.getCount();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SimpleListAdapter.SingleLineLayout getSingleLineLayout() {
        return ((SimpleListView) getObject()).adapter.SingleLine;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SimpleListAdapter.TwoLinesLayout getTwoLinesLayout() {
        return ((SimpleListView) getObject()).adapter.TwoLines;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SimpleListAdapter.TwoLinesAndBitmapLayout getTwoLinesAndBitmap() {
        return ((SimpleListView) getObject()).adapter.TwoLinesAndBitmap;
    }

    public void AddSingleLine(CharSequence Text) {
        AddSingleLine2(Text, null);
    }

    public void AddSingleLine2(CharSequence Text, Object ReturnValue) {
        SimpleListAdapter.SingleLineData sl = new SimpleListAdapter.SingleLineData();
        sl.Text = Text;
        sl.ReturnValue = ReturnValue;
        add(sl);
    }

    public void AddTwoLines(CharSequence Text1, CharSequence Text2) {
        AddTwoLines2(Text1, Text2, null);
    }

    public void AddTwoLines2(CharSequence Text1, CharSequence Text2, Object ReturnValue) {
        SimpleListAdapter.TwoLinesData t = new SimpleListAdapter.TwoLinesData();
        t.Text = Text1;
        t.ReturnValue = ReturnValue;
        t.SecondLineText = Text2;
        add(t);
    }

    public void AddTwoLinesAndBitmap(CharSequence Text1, CharSequence Text2, Bitmap Bitmap) {
        AddTwoLinesAndBitmap2(Text1, Text2, Bitmap, null);
    }

    public void AddTwoLinesAndBitmap2(CharSequence Text1, CharSequence Text2, Bitmap Bitmap, Object ReturnValue) {
        SimpleListAdapter.TwoLinesAndBitmapData t = new SimpleListAdapter.TwoLinesAndBitmapData();
        t.Text = Text1;
        t.ReturnValue = ReturnValue;
        t.SecondLineText = Text2;
        t.Bitmap = Bitmap;
        add(t);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @BA.Hide
    public void add(SimpleListAdapter.SimpleItem si) {
        ((SimpleListView) getObject()).adapter.items.add(si);
        ((SimpleListView) getObject()).adapter.notifyDataSetChanged();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Object GetItem(int Index) {
        return ((SimpleListView) getObject()).adapter.getItem(Index);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void RemoveAt(int Index) {
        ((SimpleListView) getObject()).adapter.items.remove(Index);
        ((SimpleListView) getObject()).adapter.notifyDataSetChanged();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void Clear() {
        ((SimpleListView) getObject()).adapter.items.clear();
        ((SimpleListView) getObject()).adapter.notifyDataSetChanged();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setFastScrollEnabled(boolean Enabled) {
        ((SimpleListView) getObject()).setFastScrollEnabled(Enabled);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean getFastScrollEnabled() {
        return ((SimpleListView) getObject()).isFastScrollEnabled();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setScrollingBackgroundColor(int Color) {
        ((SimpleListView) getObject()).setCacheColorHint(Color);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void SetSelection(int Position) {
        ((SimpleListView) getObject()).setSelection(Position);
    }

    @BA.Hide
    public static class SimpleListView extends ListView {
        public SimpleListAdapter adapter;

        public SimpleListView(Context context) {
            super(context);
            this.adapter = new SimpleListAdapter(context);
            setAdapter((ListAdapter) this.adapter);
        }
    }

    @BA.Hide
    public static View build(Object prev, HashMap<String, Object> props, boolean designer, Object tag) throws Exception {
        if (prev == null) {
            prev = ViewWrapper.buildNativeView((Context) tag, SimpleListView.class, props, designer);
        }
        ListView list = (ListView) ViewWrapper.build(prev, props, designer);
        HashMap<String, Object> drawProps = (HashMap) props.get("drawable");
        Drawable d = (Drawable) DynamicBuilder.build(list, drawProps, designer, null);
        if (d != null) {
            list.setBackgroundDrawable(d);
        }
        list.setFastScrollEnabled(((Boolean) props.get("fastScrollEnabled")).booleanValue());
        if (designer) {
            SimpleListView slv = (SimpleListView) list;
            if (slv.adapter.items.size() == 0) {
                for (int i = 1; i <= 10; i++) {
                    SimpleListAdapter.SingleLineData s = new SimpleListAdapter.SingleLineData();
                    s.Text = "Item #" + i;
                    slv.adapter.items.add(s);
                }
                slv.adapter.notifyDataSetChanged();
            }
        }
        return list;
    }
}

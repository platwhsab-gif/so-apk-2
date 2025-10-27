package z;

import android.content.Context;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.DataSetObserver;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import z.b;

/* loaded from: classes.dex */
public abstract class a extends BaseAdapter implements Filterable, b.a {

    /* renamed from: g, reason: collision with root package name */
    protected boolean f19174g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f19175h;

    /* renamed from: i, reason: collision with root package name */
    protected Cursor f19176i;

    /* renamed from: j, reason: collision with root package name */
    protected Context f19177j;

    /* renamed from: k, reason: collision with root package name */
    protected int f19178k;

    /* renamed from: l, reason: collision with root package name */
    protected C0238a f19179l;

    /* renamed from: m, reason: collision with root package name */
    protected DataSetObserver f19180m;

    /* renamed from: n, reason: collision with root package name */
    protected z.b f19181n;

    /* renamed from: z.a$a, reason: collision with other inner class name */
    private class C0238a extends ContentObserver {
        C0238a() {
            super(new Handler());
        }

        @Override // android.database.ContentObserver
        public boolean deliverSelfNotifications() {
            return true;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z8) {
            a.this.i();
        }
    }

    private class b extends DataSetObserver {
        b() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            a aVar = a.this;
            aVar.f19174g = true;
            aVar.notifyDataSetChanged();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            a aVar = a.this;
            aVar.f19174g = false;
            aVar.notifyDataSetInvalidated();
        }
    }

    public a(Context context, Cursor cursor, boolean z8) {
        f(context, cursor, z8 ? 1 : 2);
    }

    public void a(Cursor cursor) {
        Cursor cursorJ = j(cursor);
        if (cursorJ != null) {
            cursorJ.close();
        }
    }

    @Override // z.b.a
    public Cursor b() {
        return this.f19176i;
    }

    public abstract CharSequence c(Cursor cursor);

    public abstract void e(View view, Context context, Cursor cursor);

    void f(Context context, Cursor cursor, int i8) {
        b bVar;
        if ((i8 & 1) == 1) {
            i8 |= 2;
            this.f19175h = true;
        } else {
            this.f19175h = false;
        }
        boolean z8 = cursor != null;
        this.f19176i = cursor;
        this.f19174g = z8;
        this.f19177j = context;
        this.f19178k = z8 ? cursor.getColumnIndexOrThrow("_id") : -1;
        if ((i8 & 2) == 2) {
            this.f19179l = new C0238a();
            bVar = new b();
        } else {
            bVar = null;
            this.f19179l = null;
        }
        this.f19180m = bVar;
        if (z8) {
            C0238a c0238a = this.f19179l;
            if (c0238a != null) {
                cursor.registerContentObserver(c0238a);
            }
            DataSetObserver dataSetObserver = this.f19180m;
            if (dataSetObserver != null) {
                cursor.registerDataSetObserver(dataSetObserver);
            }
        }
    }

    public abstract View g(Context context, Cursor cursor, ViewGroup viewGroup);

    @Override // android.widget.Adapter
    public int getCount() {
        Cursor cursor;
        if (!this.f19174g || (cursor = this.f19176i) == null) {
            return 0;
        }
        return cursor.getCount();
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i8, View view, ViewGroup viewGroup) {
        if (!this.f19174g) {
            return null;
        }
        this.f19176i.moveToPosition(i8);
        if (view == null) {
            view = g(this.f19177j, this.f19176i, viewGroup);
        }
        e(view, this.f19177j, this.f19176i);
        return view;
    }

    @Override // android.widget.Filterable
    public Filter getFilter() {
        if (this.f19181n == null) {
            this.f19181n = new z.b(this);
        }
        return this.f19181n;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i8) {
        Cursor cursor;
        if (!this.f19174g || (cursor = this.f19176i) == null) {
            return null;
        }
        cursor.moveToPosition(i8);
        return this.f19176i;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i8) {
        Cursor cursor;
        if (this.f19174g && (cursor = this.f19176i) != null && cursor.moveToPosition(i8)) {
            return this.f19176i.getLong(this.f19178k);
        }
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i8, View view, ViewGroup viewGroup) {
        if (!this.f19174g) {
            throw new IllegalStateException("this should only be called when the cursor is valid");
        }
        if (this.f19176i.moveToPosition(i8)) {
            if (view == null) {
                view = h(this.f19177j, this.f19176i, viewGroup);
            }
            e(view, this.f19177j, this.f19176i);
            return view;
        }
        throw new IllegalStateException("couldn't move cursor to position " + i8);
    }

    public abstract View h(Context context, Cursor cursor, ViewGroup viewGroup);

    protected void i() {
        Cursor cursor;
        if (!this.f19175h || (cursor = this.f19176i) == null || cursor.isClosed()) {
            return;
        }
        this.f19174g = this.f19176i.requery();
    }

    public Cursor j(Cursor cursor) {
        Cursor cursor2 = this.f19176i;
        if (cursor == cursor2) {
            return null;
        }
        if (cursor2 != null) {
            C0238a c0238a = this.f19179l;
            if (c0238a != null) {
                cursor2.unregisterContentObserver(c0238a);
            }
            DataSetObserver dataSetObserver = this.f19180m;
            if (dataSetObserver != null) {
                cursor2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.f19176i = cursor;
        if (cursor != null) {
            C0238a c0238a2 = this.f19179l;
            if (c0238a2 != null) {
                cursor.registerContentObserver(c0238a2);
            }
            DataSetObserver dataSetObserver2 = this.f19180m;
            if (dataSetObserver2 != null) {
                cursor.registerDataSetObserver(dataSetObserver2);
            }
            this.f19178k = cursor.getColumnIndexOrThrow("_id");
            this.f19174g = true;
            notifyDataSetChanged();
        } else {
            this.f19178k = -1;
            this.f19174g = false;
            notifyDataSetInvalidated();
        }
        return cursor2;
    }
}

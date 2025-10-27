package z;

import android.content.Context;
import android.database.Cursor;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes.dex */
public abstract class c extends a {

    /* renamed from: o, reason: collision with root package name */
    private int f19185o;

    /* renamed from: p, reason: collision with root package name */
    private int f19186p;

    /* renamed from: q, reason: collision with root package name */
    private LayoutInflater f19187q;

    @Deprecated
    public c(Context context, int i8, Cursor cursor, boolean z8) {
        super(context, cursor, z8);
        this.f19186p = i8;
        this.f19185o = i8;
        this.f19187q = (LayoutInflater) context.getSystemService("layout_inflater");
    }

    @Override // z.a
    public View g(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.f19187q.inflate(this.f19186p, viewGroup, false);
    }

    @Override // z.a
    public View h(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.f19187q.inflate(this.f19185o, viewGroup, false);
    }
}

package com.bumptech.glide;

import android.widget.AbsListView;
import java.util.List;

/* loaded from: classes.dex */
public class ListPreloader<T> implements AbsListView.OnScrollListener {

    /* renamed from: a, reason: collision with root package name */
    private final int f3232a;

    /* renamed from: b, reason: collision with root package name */
    private final PreloadModelProvider<T> f3233b;

    /* renamed from: c, reason: collision with root package name */
    private final PreloadSizeProvider<T> f3234c;

    /* renamed from: d, reason: collision with root package name */
    private int f3235d;

    /* renamed from: e, reason: collision with root package name */
    private int f3236e;

    /* renamed from: f, reason: collision with root package name */
    private int f3237f;

    /* renamed from: g, reason: collision with root package name */
    private int f3238g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f3239h;

    public interface PreloadModelProvider<U> {
        List<U> a(int i8);

        RequestBuilder<?> b(U u8);
    }

    public interface PreloadSizeProvider<T> {
        int[] a(T t8, int i8, int i9);
    }

    private void a() {
        throw null;
    }

    private void b(int i8, int i9) {
        int iMin;
        int iMax;
        if (i8 < i9) {
            iMax = Math.max(this.f3235d, i8);
            iMin = i9;
        } else {
            iMin = Math.min(this.f3236e, i8);
            iMax = i9;
        }
        int iMin2 = Math.min(this.f3238g, iMin);
        int iMin3 = Math.min(this.f3238g, Math.max(0, iMax));
        if (i8 < i9) {
            for (int i10 = iMin3; i10 < iMin2; i10++) {
                d(this.f3233b.a(i10), i10, true);
            }
        } else {
            for (int i11 = iMin2 - 1; i11 >= iMin3; i11--) {
                d(this.f3233b.a(i11), i11, false);
            }
        }
        this.f3236e = iMin3;
        this.f3235d = iMin2;
    }

    private void c(int i8, boolean z8) {
        if (this.f3239h != z8) {
            this.f3239h = z8;
            a();
        }
        b(i8, (z8 ? this.f3232a : -this.f3232a) + i8);
    }

    private void d(List<T> list, int i8, boolean z8) {
        int size = list.size();
        if (z8) {
            for (int i9 = 0; i9 < size; i9++) {
                e(list.get(i9), i8, i9);
            }
            return;
        }
        for (int i10 = size - 1; i10 >= 0; i10--) {
            e(list.get(i10), i8, i10);
        }
    }

    private void e(T t8, int i8, int i9) {
        int[] iArrA;
        if (t8 == null || (iArrA = this.f3234c.a(t8, i8, i9)) == null || this.f3233b.b(t8) == null) {
            return;
        }
        int i10 = iArrA[0];
        int i11 = iArrA[1];
        throw null;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView absListView, int i8, int i9, int i10) {
        this.f3238g = i10;
        int i11 = this.f3237f;
        if (i8 > i11) {
            c(i9 + i8, true);
        } else if (i8 < i11) {
            c(i8, false);
        }
        this.f3237f = i8;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i8) {
    }
}

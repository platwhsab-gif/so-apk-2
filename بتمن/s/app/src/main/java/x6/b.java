package x6;

import java.util.NoSuchElementException;
import l6.v;

/* loaded from: classes.dex */
public final class b extends v {

    /* renamed from: g, reason: collision with root package name */
    private final int f18750g;

    /* renamed from: h, reason: collision with root package name */
    private final int f18751h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f18752i;

    /* renamed from: j, reason: collision with root package name */
    private int f18753j;

    public b(int i8, int i9, int i10) {
        this.f18750g = i10;
        this.f18751h = i9;
        boolean z8 = true;
        if (i10 <= 0 ? i8 < i9 : i8 > i9) {
            z8 = false;
        }
        this.f18752i = z8;
        this.f18753j = z8 ? i8 : i9;
    }

    @Override // l6.v
    public int a() {
        int i8 = this.f18753j;
        if (i8 != this.f18751h) {
            this.f18753j = this.f18750g + i8;
        } else {
            if (!this.f18752i) {
                throw new NoSuchElementException();
            }
            this.f18752i = false;
        }
        return i8;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f18752i;
    }
}

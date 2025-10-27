package com.bumptech.glide.request.target;

import com.bumptech.glide.util.Util;

@Deprecated
/* loaded from: classes.dex */
public abstract class SimpleTarget<Z> extends BaseTarget<Z> {

    /* renamed from: h, reason: collision with root package name */
    private final int f4205h;

    /* renamed from: i, reason: collision with root package name */
    private final int f4206i;

    public SimpleTarget() {
        this(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    public SimpleTarget(int i8, int i9) {
        this.f4205h = i8;
        this.f4206i = i9;
    }

    @Override // com.bumptech.glide.request.target.Target
    public void a(SizeReadyCallback sizeReadyCallback) {
    }

    @Override // com.bumptech.glide.request.target.Target
    public final void k(SizeReadyCallback sizeReadyCallback) {
        if (Util.u(this.f4205h, this.f4206i)) {
            sizeReadyCallback.e(this.f4205h, this.f4206i);
            return;
        }
        throw new IllegalArgumentException("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: " + this.f4205h + " and height: " + this.f4206i + ", either provide dimensions in the constructor or call override()");
    }
}

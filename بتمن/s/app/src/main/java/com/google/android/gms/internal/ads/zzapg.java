package com.google.android.gms.internal.ads;

import android.annotation.TargetApi;
import android.content.Context;
import android.view.TextureView;

@TargetApi(14)
@zzadh
/* loaded from: classes.dex */
public abstract class zzapg extends TextureView implements q5 {

    /* renamed from: g, reason: collision with root package name */
    protected final zzapp f8188g;

    /* renamed from: h, reason: collision with root package name */
    protected final zzapz f8189h;

    public zzapg(Context context) {
        super(context);
        this.f8188g = new zzapp();
        this.f8189h = new zzapz(context, this);
    }

    public abstract void a();

    public abstract void b();

    public abstract void c();

    public abstract void d(int i8);

    public abstract void e();

    public abstract void f(float f8, float f9);

    public abstract void g(zzapf zzapfVar);

    public abstract int getCurrentPosition();

    public abstract int getDuration();

    public abstract int getVideoHeight();

    public abstract int getVideoWidth();

    public abstract String h();

    public abstract void setVideoPath(String str);
}

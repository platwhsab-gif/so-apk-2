package com.bumptech.glide.request.target;

import android.app.Notification;
import android.app.NotificationManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.widget.RemoteViews;
import com.bumptech.glide.request.transition.Transition;
import com.bumptech.glide.util.Preconditions;

/* loaded from: classes.dex */
public class NotificationTarget extends CustomTarget<Bitmap> {

    /* renamed from: j, reason: collision with root package name */
    private final RemoteViews f4197j;

    /* renamed from: k, reason: collision with root package name */
    private final Context f4198k;

    /* renamed from: l, reason: collision with root package name */
    private final int f4199l;

    /* renamed from: m, reason: collision with root package name */
    private final String f4200m;

    /* renamed from: n, reason: collision with root package name */
    private final Notification f4201n;

    /* renamed from: o, reason: collision with root package name */
    private final int f4202o;

    private void f(Bitmap bitmap) {
        this.f4197j.setImageViewBitmap(this.f4202o, bitmap);
        h();
    }

    private void h() {
        ((NotificationManager) Preconditions.d((NotificationManager) this.f4198k.getSystemService("notification"))).notify(this.f4200m, this.f4199l, this.f4201n);
    }

    @Override // com.bumptech.glide.request.target.Target
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public void b(Bitmap bitmap, Transition<? super Bitmap> transition) {
        f(bitmap);
    }

    @Override // com.bumptech.glide.request.target.Target
    public void j(Drawable drawable) {
        f(null);
    }
}

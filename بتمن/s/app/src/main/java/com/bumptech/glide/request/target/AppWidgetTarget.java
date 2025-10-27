package com.bumptech.glide.request.target;

import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.widget.RemoteViews;
import com.bumptech.glide.request.transition.Transition;

/* loaded from: classes.dex */
public class AppWidgetTarget extends CustomTarget<Bitmap> {

    /* renamed from: j, reason: collision with root package name */
    private final int[] f4174j;

    /* renamed from: k, reason: collision with root package name */
    private final ComponentName f4175k;

    /* renamed from: l, reason: collision with root package name */
    private final RemoteViews f4176l;

    /* renamed from: m, reason: collision with root package name */
    private final Context f4177m;

    /* renamed from: n, reason: collision with root package name */
    private final int f4178n;

    private void f(Bitmap bitmap) {
        this.f4176l.setImageViewBitmap(this.f4178n, bitmap);
        h();
    }

    private void h() {
        AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(this.f4177m);
        ComponentName componentName = this.f4175k;
        if (componentName != null) {
            appWidgetManager.updateAppWidget(componentName, this.f4176l);
        } else {
            appWidgetManager.updateAppWidget(this.f4174j, this.f4176l);
        }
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

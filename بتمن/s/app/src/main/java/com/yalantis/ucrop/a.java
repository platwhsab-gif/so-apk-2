package com.yalantis.ucrop;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import com.yalantis.ucrop.model.AspectRatio;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;

/* loaded from: classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private Intent f11016a = new Intent();

    /* renamed from: b, reason: collision with root package name */
    private Bundle f11017b;

    /* renamed from: com.yalantis.ucrop.a$a, reason: collision with other inner class name */
    public static class C0095a {

        /* renamed from: a, reason: collision with root package name */
        private final Bundle f11018a = new Bundle();

        public Bundle a() {
            return this.f11018a;
        }

        public void b(int i8) {
            this.f11018a.putInt("com.yalantis.ucrop.UcropColorControlsWidgetActive", i8);
        }

        public void c(int i8, AspectRatio... aspectRatioArr) {
            if (i8 > aspectRatioArr.length) {
                throw new IllegalArgumentException(String.format(Locale.US, "Index [selectedByDefault = %d] cannot be higher than aspect ratio options count [count = %d].", Integer.valueOf(i8), Integer.valueOf(aspectRatioArr.length)));
            }
            this.f11018a.putInt("com.yalantis.ucrop.AspectRatioSelectedByDefault", i8);
            this.f11018a.putParcelableArrayList("com.yalantis.ucrop.AspectRatioOptions", new ArrayList<>(Arrays.asList(aspectRatioArr)));
        }

        public void d(boolean z8) {
            this.f11018a.putBoolean("com.yalantis.ucrop.CircleDimmedLayer", z8);
        }

        public void e(Bitmap.CompressFormat compressFormat) {
            this.f11018a.putString("com.yalantis.ucrop.CompressionFormatName", compressFormat.name());
        }

        public void f(int i8) {
            this.f11018a.putInt("com.yalantis.ucrop.CompressionQuality", i8);
        }

        public void g(int i8) {
            this.f11018a.putInt("com.yalantis.ucrop.CropFrameColor", i8);
        }

        public void h(int i8) {
            this.f11018a.putInt("com.yalantis.ucrop.CropFrameStrokeWidth", i8);
        }

        public void i(int i8) {
            this.f11018a.putInt("com.yalantis.ucrop.CropGridColor", i8);
        }

        public void j(int i8) {
            this.f11018a.putInt("com.yalantis.ucrop.CropGridColumnCount", i8);
        }

        public void k(int i8) {
            this.f11018a.putInt("com.yalantis.ucrop.CropGridRowCount", i8);
        }

        public void l(int i8) {
            this.f11018a.putInt("com.yalantis.ucrop.CropGridStrokeWidth", i8);
        }

        public void m(int i8) {
            this.f11018a.putInt("com.yalantis.ucrop.DimmedLayerColor", i8);
        }

        public void n(boolean z8) {
            this.f11018a.putBoolean("com.yalantis.ucrop.FreeStyleCrop", z8);
        }

        public void o(boolean z8) {
            this.f11018a.putBoolean("com.yalantis.ucrop.HideBottomControls", z8);
        }

        public void p(int i8) {
            this.f11018a.putInt("com.yalantis.ucrop.UcropRootViewBackgroundColor", i8);
        }

        public void q(boolean z8) {
            this.f11018a.putBoolean("com.yalantis.ucrop.ShowCropGrid", z8);
        }

        public void r(int i8) {
            this.f11018a.putInt("com.yalantis.ucrop.StatusBarColor", i8);
        }

        public void s(int i8) {
            this.f11018a.putInt("com.yalantis.ucrop.ToolbarColor", i8);
        }

        public void t(String str) {
            this.f11018a.putString("com.yalantis.ucrop.UcropToolbarTitleText", str);
        }

        public void u(int i8) {
            this.f11018a.putInt("com.yalantis.ucrop.UcropToolbarWidgetColor", i8);
        }
    }

    private a(Uri uri, Uri uri2) {
        Bundle bundle = new Bundle();
        this.f11017b = bundle;
        bundle.putParcelable("com.yalantis.ucrop.InputUri", uri);
        this.f11017b.putParcelable("com.yalantis.ucrop.OutputUri", uri2);
    }

    public static Throwable a(Intent intent) {
        return (Throwable) intent.getSerializableExtra("com.yalantis.ucrop.Error");
    }

    public static Uri c(Intent intent) {
        return (Uri) intent.getParcelableExtra("com.yalantis.ucrop.OutputUri");
    }

    public static a d(Uri uri, Uri uri2) {
        return new a(uri, uri2);
    }

    public Intent b(Context context) {
        this.f11016a.setClass(context, UCropActivity.class);
        this.f11016a.putExtras(this.f11017b);
        return this.f11016a;
    }

    public a e(float f8, float f9) {
        this.f11017b.putFloat("com.yalantis.ucrop.AspectRatioX", f8);
        this.f11017b.putFloat("com.yalantis.ucrop.AspectRatioY", f9);
        return this;
    }

    public a f(int i8, int i9) {
        if (i8 < 10) {
            i8 = 10;
        }
        if (i9 < 10) {
            i9 = 10;
        }
        this.f11017b.putInt("com.yalantis.ucrop.MaxSizeX", i8);
        this.f11017b.putInt("com.yalantis.ucrop.MaxSizeY", i9);
        return this;
    }

    public a g(C0095a c0095a) {
        this.f11017b.putAll(c0095a.a());
        return this;
    }
}

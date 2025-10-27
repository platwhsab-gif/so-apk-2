package ir.tapsell.sdk.nativeads;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.target.SimpleTarget;
import com.bumptech.glide.request.transition.Transition;
import com.squareup.picasso.Picasso;
import com.squareup.picasso.RequestCreator;
import com.squareup.picasso.Target;
import ir.tapsell.sdk.nativeads.views.RateStarView;
import ir.tapsell.sdk.utils.g;
import m.e;

/* loaded from: classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private static final e<String, Bitmap> f13342a = new c(4194304);

    /* renamed from: ir.tapsell.sdk.nativeads.a$a, reason: collision with other inner class name */
    class C0155a extends SimpleTarget<Bitmap> {

        /* renamed from: j, reason: collision with root package name */
        final /* synthetic */ String f13343j;

        /* renamed from: k, reason: collision with root package name */
        final /* synthetic */ e6.e f13344k;

        C0155a(String str, e6.e eVar) {
            this.f13343j = str;
            this.f13344k = eVar;
        }

        @Override // com.bumptech.glide.request.target.Target
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public void b(Bitmap bitmap, Transition<? super Bitmap> transition) {
            a.f13342a.e(this.f13343j, bitmap);
            if (a.f13342a.h().size() == 2) {
                this.f13344k.a();
            }
        }
    }

    class b implements Target {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f13345a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ e6.e f13346b;

        b(String str, e6.e eVar) {
            this.f13345a = str;
            this.f13346b = eVar;
        }
    }

    class c extends e<String, Bitmap> {
        c(int i8) {
            super(i8);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // m.e
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public int g(String str, Bitmap bitmap) {
            return bitmap.getByteCount() / 1024;
        }
    }

    public static void b(Context context, String str, e6.e eVar) {
        if (g.h("com.bumptech.glide.Glide")) {
            Glide.t(context).f().C0(str).w0(new C0155a(str, eVar));
        } else if (g.h("com.squareup.picasso.Picasso")) {
            Picasso.get().load(str).into(new b(str, eVar));
        }
    }

    public static void c(View view, float f8) {
        if (view == null) {
            return;
        }
        if (view instanceof RatingBar) {
            RatingBar ratingBar = (RatingBar) view;
            ratingBar.setRating(f8);
            ratingBar.setIsIndicator(true);
        } else if (view instanceof RateStarView) {
            ((RateStarView) view).setRate(f8);
        }
    }

    public static void d(View view, String str) {
        if (view == null) {
            return;
        }
        if (str == null) {
            str = "";
        }
        ((TextView) view).setText(str);
    }

    private static void e(ImageView imageView, String str, Drawable drawable, boolean z8) {
        b6.b.l(false, "NativeUtils", "loadWidthGlide: " + str);
        if (Build.VERSION.SDK_INT > 23 || z8) {
            Glide.t(imageView.getContext().getApplicationContext()).p(str).a0(drawable).h(DiskCacheStrategy.f3436d).z0(imageView);
        } else {
            imageView.setImageBitmap(f13342a.d(str));
        }
    }

    public static void f() {
        f13342a.c();
    }

    private static void g(ImageView imageView, String str, Drawable drawable, boolean z8) {
        b6.b.l(false, "NativeUtils", "loadWidthPicasso: " + str);
        if (Build.VERSION.SDK_INT <= 23 && !z8) {
            imageView.setImageBitmap(f13342a.d(str));
            return;
        }
        RequestCreator requestCreatorLoad = Picasso.get().load(str);
        if (drawable != null) {
            requestCreatorLoad.placeholder(drawable);
        }
        requestCreatorLoad.into(imageView);
    }

    public static void h(ImageView imageView, String str, Drawable drawable, boolean z8) {
        if (imageView == null || str == null || str.isEmpty()) {
            return;
        }
        if (g.h("com.bumptech.glide.Glide")) {
            e(imageView, str, drawable, z8);
        } else if (g.h("com.squareup.picasso.Picasso")) {
            g(imageView, str, drawable, z8);
        }
    }

    public static void i(ImageView imageView, String str, Drawable drawable, boolean z8) {
        h(imageView, str, drawable, z8);
    }
}

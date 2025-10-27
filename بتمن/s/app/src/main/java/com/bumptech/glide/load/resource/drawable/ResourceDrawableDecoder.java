package com.bumptech.glide.load.resource.drawable;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.engine.Resource;
import java.util.List;

/* loaded from: classes.dex */
public class ResourceDrawableDecoder implements ResourceDecoder<Uri, Drawable> {

    /* renamed from: a, reason: collision with root package name */
    private final Context f3984a;

    public ResourceDrawableDecoder(Context context) {
        this.f3984a = context.getApplicationContext();
    }

    private Context d(Uri uri, String str) {
        if (str.equals(this.f3984a.getPackageName())) {
            return this.f3984a;
        }
        try {
            return this.f3984a.createPackageContext(str, 0);
        } catch (PackageManager.NameNotFoundException e8) {
            if (str.contains(this.f3984a.getPackageName())) {
                return this.f3984a;
            }
            throw new IllegalArgumentException("Failed to obtain context or unrecognized Uri format for: " + uri, e8);
        }
    }

    private int e(Uri uri) {
        try {
            return Integer.parseInt(uri.getPathSegments().get(0));
        } catch (NumberFormatException e8) {
            throw new IllegalArgumentException("Unrecognized Uri format: " + uri, e8);
        }
    }

    private int f(Context context, Uri uri) {
        List<String> pathSegments = uri.getPathSegments();
        String authority = uri.getAuthority();
        String str = pathSegments.get(0);
        String str2 = pathSegments.get(1);
        int identifier = context.getResources().getIdentifier(str2, str, authority);
        if (identifier == 0) {
            identifier = Resources.getSystem().getIdentifier(str2, str, "android");
        }
        if (identifier != 0) {
            return identifier;
        }
        throw new IllegalArgumentException("Failed to find resource id for: " + uri);
    }

    private int g(Context context, Uri uri) {
        List<String> pathSegments = uri.getPathSegments();
        if (pathSegments.size() == 2) {
            return f(context, uri);
        }
        if (pathSegments.size() == 1) {
            return e(uri);
        }
        throw new IllegalArgumentException("Unrecognized Uri format: " + uri);
    }

    @Override // com.bumptech.glide.load.ResourceDecoder
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public Resource<Drawable> b(Uri uri, int i8, int i9, Options options) {
        Context contextD = d(uri, uri.getAuthority());
        return a.f(DrawableDecoderCompat.b(this.f3984a, contextD, g(contextD, uri)));
    }

    @Override // com.bumptech.glide.load.ResourceDecoder
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public boolean a(Uri uri, Options options) {
        return uri.getScheme().equals("android.resource");
    }
}

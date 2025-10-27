package android.support.v4.media;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.media.MediaDescription;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.session.MediaSessionCompat;
import android.text.TextUtils;

@SuppressLint({"BanParcelableUsage"})
/* loaded from: classes.dex */
public final class MediaDescriptionCompat implements Parcelable {
    public static final Parcelable.Creator<MediaDescriptionCompat> CREATOR = new a();

    /* renamed from: g, reason: collision with root package name */
    private final String f426g;

    /* renamed from: h, reason: collision with root package name */
    private final CharSequence f427h;

    /* renamed from: i, reason: collision with root package name */
    private final CharSequence f428i;

    /* renamed from: j, reason: collision with root package name */
    private final CharSequence f429j;

    /* renamed from: k, reason: collision with root package name */
    private final Bitmap f430k;

    /* renamed from: l, reason: collision with root package name */
    private final Uri f431l;

    /* renamed from: m, reason: collision with root package name */
    private final Bundle f432m;

    /* renamed from: n, reason: collision with root package name */
    private final Uri f433n;

    /* renamed from: o, reason: collision with root package name */
    private MediaDescription f434o;

    class a implements Parcelable.Creator<MediaDescriptionCompat> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MediaDescriptionCompat createFromParcel(Parcel parcel) {
            return Build.VERSION.SDK_INT < 21 ? new MediaDescriptionCompat(parcel) : MediaDescriptionCompat.a(MediaDescription.CREATOR.createFromParcel(parcel));
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public MediaDescriptionCompat[] newArray(int i8) {
            return new MediaDescriptionCompat[i8];
        }
    }

    private static class b {
        static MediaDescription a(MediaDescription.Builder builder) {
            return builder.build();
        }

        static MediaDescription.Builder b() {
            return new MediaDescription.Builder();
        }

        static CharSequence c(MediaDescription mediaDescription) {
            return mediaDescription.getDescription();
        }

        static Bundle d(MediaDescription mediaDescription) {
            return mediaDescription.getExtras();
        }

        static Bitmap e(MediaDescription mediaDescription) {
            return mediaDescription.getIconBitmap();
        }

        static Uri f(MediaDescription mediaDescription) {
            return mediaDescription.getIconUri();
        }

        static String g(MediaDescription mediaDescription) {
            return mediaDescription.getMediaId();
        }

        static CharSequence h(MediaDescription mediaDescription) {
            return mediaDescription.getSubtitle();
        }

        static CharSequence i(MediaDescription mediaDescription) {
            return mediaDescription.getTitle();
        }

        static void j(MediaDescription.Builder builder, CharSequence charSequence) {
            builder.setDescription(charSequence);
        }

        static void k(MediaDescription.Builder builder, Bundle bundle) {
            builder.setExtras(bundle);
        }

        static void l(MediaDescription.Builder builder, Bitmap bitmap) {
            builder.setIconBitmap(bitmap);
        }

        static void m(MediaDescription.Builder builder, Uri uri) {
            builder.setIconUri(uri);
        }

        static void n(MediaDescription.Builder builder, String str) {
            builder.setMediaId(str);
        }

        static void o(MediaDescription.Builder builder, CharSequence charSequence) {
            builder.setSubtitle(charSequence);
        }

        static void p(MediaDescription.Builder builder, CharSequence charSequence) {
            builder.setTitle(charSequence);
        }
    }

    private static class c {
        static Uri a(MediaDescription mediaDescription) {
            return mediaDescription.getMediaUri();
        }

        static void b(MediaDescription.Builder builder, Uri uri) {
            builder.setMediaUri(uri);
        }
    }

    public static final class d {

        /* renamed from: a, reason: collision with root package name */
        private String f435a;

        /* renamed from: b, reason: collision with root package name */
        private CharSequence f436b;

        /* renamed from: c, reason: collision with root package name */
        private CharSequence f437c;

        /* renamed from: d, reason: collision with root package name */
        private CharSequence f438d;

        /* renamed from: e, reason: collision with root package name */
        private Bitmap f439e;

        /* renamed from: f, reason: collision with root package name */
        private Uri f440f;

        /* renamed from: g, reason: collision with root package name */
        private Bundle f441g;

        /* renamed from: h, reason: collision with root package name */
        private Uri f442h;

        public MediaDescriptionCompat a() {
            return new MediaDescriptionCompat(this.f435a, this.f436b, this.f437c, this.f438d, this.f439e, this.f440f, this.f441g, this.f442h);
        }

        public d b(CharSequence charSequence) {
            this.f438d = charSequence;
            return this;
        }

        public d c(Bundle bundle) {
            this.f441g = bundle;
            return this;
        }

        public d d(Bitmap bitmap) {
            this.f439e = bitmap;
            return this;
        }

        public d e(Uri uri) {
            this.f440f = uri;
            return this;
        }

        public d f(String str) {
            this.f435a = str;
            return this;
        }

        public d g(Uri uri) {
            this.f442h = uri;
            return this;
        }

        public d h(CharSequence charSequence) {
            this.f437c = charSequence;
            return this;
        }

        public d i(CharSequence charSequence) {
            this.f436b = charSequence;
            return this;
        }
    }

    MediaDescriptionCompat(Parcel parcel) {
        this.f426g = parcel.readString();
        this.f427h = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f428i = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f429j = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        ClassLoader classLoader = MediaDescriptionCompat.class.getClassLoader();
        this.f430k = (Bitmap) parcel.readParcelable(classLoader);
        this.f431l = (Uri) parcel.readParcelable(classLoader);
        this.f432m = parcel.readBundle(classLoader);
        this.f433n = (Uri) parcel.readParcelable(classLoader);
    }

    MediaDescriptionCompat(String str, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, Bitmap bitmap, Uri uri, Bundle bundle, Uri uri2) {
        this.f426g = str;
        this.f427h = charSequence;
        this.f428i = charSequence2;
        this.f429j = charSequence3;
        this.f430k = bitmap;
        this.f431l = uri;
        this.f432m = bundle;
        this.f433n = uri2;
    }

    public static MediaDescriptionCompat a(Object obj) {
        int i8;
        Bundle bundle = null;
        if (obj == null || (i8 = Build.VERSION.SDK_INT) < 21) {
            return null;
        }
        d dVar = new d();
        MediaDescription mediaDescription = (MediaDescription) obj;
        dVar.f(b.g(mediaDescription));
        dVar.i(b.i(mediaDescription));
        dVar.h(b.h(mediaDescription));
        dVar.b(b.c(mediaDescription));
        dVar.d(b.e(mediaDescription));
        dVar.e(b.f(mediaDescription));
        Bundle bundleD = b.d(mediaDescription);
        if (bundleD != null) {
            bundleD = MediaSessionCompat.u(bundleD);
        }
        Uri uri = bundleD != null ? (Uri) bundleD.getParcelable("android.support.v4.media.description.MEDIA_URI") : null;
        if (uri == null) {
            bundle = bundleD;
        } else if (!bundleD.containsKey("android.support.v4.media.description.NULL_BUNDLE_FLAG") || bundleD.size() != 2) {
            bundleD.remove("android.support.v4.media.description.MEDIA_URI");
            bundleD.remove("android.support.v4.media.description.NULL_BUNDLE_FLAG");
            bundle = bundleD;
        }
        dVar.c(bundle);
        if (uri != null) {
            dVar.g(uri);
        } else if (i8 >= 23) {
            dVar.g(c.a(mediaDescription));
        }
        MediaDescriptionCompat mediaDescriptionCompatA = dVar.a();
        mediaDescriptionCompatA.f434o = mediaDescription;
        return mediaDescriptionCompatA;
    }

    public CharSequence b() {
        return this.f429j;
    }

    public Uri c() {
        return this.f431l;
    }

    public Object d() {
        int i8;
        Bundle bundle;
        MediaDescription mediaDescription = this.f434o;
        if (mediaDescription != null || (i8 = Build.VERSION.SDK_INT) < 21) {
            return mediaDescription;
        }
        MediaDescription.Builder builderB = b.b();
        b.n(builderB, this.f426g);
        b.p(builderB, this.f427h);
        b.o(builderB, this.f428i);
        b.j(builderB, this.f429j);
        b.l(builderB, this.f430k);
        b.m(builderB, this.f431l);
        if (i8 >= 23 || this.f433n == null) {
            bundle = this.f432m;
        } else {
            if (this.f432m == null) {
                bundle = new Bundle();
                bundle.putBoolean("android.support.v4.media.description.NULL_BUNDLE_FLAG", true);
            } else {
                bundle = new Bundle(this.f432m);
            }
            bundle.putParcelable("android.support.v4.media.description.MEDIA_URI", this.f433n);
        }
        b.k(builderB, bundle);
        if (i8 >= 23) {
            c.b(builderB, this.f433n);
        }
        MediaDescription mediaDescriptionA = b.a(builderB);
        this.f434o = mediaDescriptionA;
        return mediaDescriptionA;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String e() {
        return this.f426g;
    }

    public CharSequence g() {
        return this.f428i;
    }

    public CharSequence i() {
        return this.f427h;
    }

    public String toString() {
        return ((Object) this.f427h) + ", " + ((Object) this.f428i) + ", " + ((Object) this.f429j);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i8) {
        if (Build.VERSION.SDK_INT >= 21) {
            ((MediaDescription) d()).writeToParcel(parcel, i8);
            return;
        }
        parcel.writeString(this.f426g);
        TextUtils.writeToParcel(this.f427h, parcel, i8);
        TextUtils.writeToParcel(this.f428i, parcel, i8);
        TextUtils.writeToParcel(this.f429j, parcel, i8);
        parcel.writeParcelable(this.f430k, i8);
        parcel.writeParcelable(this.f431l, i8);
        parcel.writeBundle(this.f432m);
        parcel.writeParcelable(this.f433n, i8);
    }
}

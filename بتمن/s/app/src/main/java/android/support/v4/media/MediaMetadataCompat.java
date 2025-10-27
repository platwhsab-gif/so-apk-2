package android.support.v4.media;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.media.MediaMetadata;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.session.MediaSessionCompat;
import android.text.TextUtils;
import android.util.Log;

@SuppressLint({"BanParcelableUsage"})
/* loaded from: classes.dex */
public final class MediaMetadataCompat implements Parcelable {
    public static final Parcelable.Creator<MediaMetadataCompat> CREATOR;

    /* renamed from: j, reason: collision with root package name */
    static final m.a<String, Integer> f443j;

    /* renamed from: k, reason: collision with root package name */
    private static final String[] f444k;

    /* renamed from: l, reason: collision with root package name */
    private static final String[] f445l;

    /* renamed from: m, reason: collision with root package name */
    private static final String[] f446m;

    /* renamed from: g, reason: collision with root package name */
    final Bundle f447g;

    /* renamed from: h, reason: collision with root package name */
    private MediaMetadata f448h;

    /* renamed from: i, reason: collision with root package name */
    private MediaDescriptionCompat f449i;

    class a implements Parcelable.Creator<MediaMetadataCompat> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MediaMetadataCompat createFromParcel(Parcel parcel) {
            return new MediaMetadataCompat(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public MediaMetadataCompat[] newArray(int i8) {
            return new MediaMetadataCompat[i8];
        }
    }

    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        private final Bundle f450a;

        public b() {
            this.f450a = new Bundle();
        }

        public b(MediaMetadataCompat mediaMetadataCompat) {
            Bundle bundle = new Bundle(mediaMetadataCompat.f447g);
            this.f450a = bundle;
            MediaSessionCompat.a(bundle);
        }

        public b(MediaMetadataCompat mediaMetadataCompat, int i8) {
            this(mediaMetadataCompat);
            for (String str : this.f450a.keySet()) {
                Object obj = this.f450a.get(str);
                if (obj instanceof Bitmap) {
                    Bitmap bitmap = (Bitmap) obj;
                    if (bitmap.getHeight() > i8 || bitmap.getWidth() > i8) {
                        b(str, f(bitmap, i8));
                    }
                }
            }
        }

        private Bitmap f(Bitmap bitmap, int i8) {
            float f8 = i8;
            float fMin = Math.min(f8 / bitmap.getWidth(), f8 / bitmap.getHeight());
            return Bitmap.createScaledBitmap(bitmap, (int) (bitmap.getWidth() * fMin), (int) (bitmap.getHeight() * fMin), true);
        }

        public MediaMetadataCompat a() {
            return new MediaMetadataCompat(this.f450a);
        }

        public b b(String str, Bitmap bitmap) {
            m.a<String, Integer> aVar = MediaMetadataCompat.f443j;
            if (!aVar.containsKey(str) || aVar.get(str).intValue() == 2) {
                this.f450a.putParcelable(str, bitmap);
                return this;
            }
            throw new IllegalArgumentException("The " + str + " key cannot be used to put a Bitmap");
        }

        public b c(String str, long j8) {
            m.a<String, Integer> aVar = MediaMetadataCompat.f443j;
            if (!aVar.containsKey(str) || aVar.get(str).intValue() == 0) {
                this.f450a.putLong(str, j8);
                return this;
            }
            throw new IllegalArgumentException("The " + str + " key cannot be used to put a long");
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v3, types: [android.os.Parcelable] */
        public b d(String str, RatingCompat ratingCompat) {
            RatingCompat ratingCompat2;
            Bundle bundle;
            m.a<String, Integer> aVar = MediaMetadataCompat.f443j;
            if (aVar.containsKey(str) && aVar.get(str).intValue() != 3) {
                throw new IllegalArgumentException("The " + str + " key cannot be used to put a Rating");
            }
            if (Build.VERSION.SDK_INT >= 19) {
                bundle = this.f450a;
                ratingCompat2 = (Parcelable) ratingCompat.c();
            } else {
                bundle = this.f450a;
                ratingCompat2 = ratingCompat;
            }
            bundle.putParcelable(str, ratingCompat2);
            return this;
        }

        public b e(String str, String str2) {
            m.a<String, Integer> aVar = MediaMetadataCompat.f443j;
            if (!aVar.containsKey(str) || aVar.get(str).intValue() == 1) {
                this.f450a.putCharSequence(str, str2);
                return this;
            }
            throw new IllegalArgumentException("The " + str + " key cannot be used to put a String");
        }
    }

    static {
        m.a<String, Integer> aVar = new m.a<>();
        f443j = aVar;
        aVar.put("android.media.metadata.TITLE", 1);
        aVar.put("android.media.metadata.ARTIST", 1);
        aVar.put("android.media.metadata.DURATION", 0);
        aVar.put("android.media.metadata.ALBUM", 1);
        aVar.put("android.media.metadata.AUTHOR", 1);
        aVar.put("android.media.metadata.WRITER", 1);
        aVar.put("android.media.metadata.COMPOSER", 1);
        aVar.put("android.media.metadata.COMPILATION", 1);
        aVar.put("android.media.metadata.DATE", 1);
        aVar.put("android.media.metadata.YEAR", 0);
        aVar.put("android.media.metadata.GENRE", 1);
        aVar.put("android.media.metadata.TRACK_NUMBER", 0);
        aVar.put("android.media.metadata.NUM_TRACKS", 0);
        aVar.put("android.media.metadata.DISC_NUMBER", 0);
        aVar.put("android.media.metadata.ALBUM_ARTIST", 1);
        aVar.put("android.media.metadata.ART", 2);
        aVar.put("android.media.metadata.ART_URI", 1);
        aVar.put("android.media.metadata.ALBUM_ART", 2);
        aVar.put("android.media.metadata.ALBUM_ART_URI", 1);
        aVar.put("android.media.metadata.USER_RATING", 3);
        aVar.put("android.media.metadata.RATING", 3);
        aVar.put("android.media.metadata.DISPLAY_TITLE", 1);
        aVar.put("android.media.metadata.DISPLAY_SUBTITLE", 1);
        aVar.put("android.media.metadata.DISPLAY_DESCRIPTION", 1);
        aVar.put("android.media.metadata.DISPLAY_ICON", 2);
        aVar.put("android.media.metadata.DISPLAY_ICON_URI", 1);
        aVar.put("android.media.metadata.MEDIA_ID", 1);
        aVar.put("android.media.metadata.BT_FOLDER_TYPE", 0);
        aVar.put("android.media.metadata.MEDIA_URI", 1);
        aVar.put("android.media.metadata.ADVERTISEMENT", 0);
        aVar.put("android.media.metadata.DOWNLOAD_STATUS", 0);
        f444k = new String[]{"android.media.metadata.TITLE", "android.media.metadata.ARTIST", "android.media.metadata.ALBUM", "android.media.metadata.ALBUM_ARTIST", "android.media.metadata.WRITER", "android.media.metadata.AUTHOR", "android.media.metadata.COMPOSER"};
        f445l = new String[]{"android.media.metadata.DISPLAY_ICON", "android.media.metadata.ART", "android.media.metadata.ALBUM_ART"};
        f446m = new String[]{"android.media.metadata.DISPLAY_ICON_URI", "android.media.metadata.ART_URI", "android.media.metadata.ALBUM_ART_URI"};
        CREATOR = new a();
    }

    MediaMetadataCompat(Bundle bundle) {
        Bundle bundle2 = new Bundle(bundle);
        this.f447g = bundle2;
        MediaSessionCompat.a(bundle2);
    }

    MediaMetadataCompat(Parcel parcel) {
        this.f447g = parcel.readBundle(MediaSessionCompat.class.getClassLoader());
    }

    public static MediaMetadataCompat b(Object obj) {
        if (obj == null || Build.VERSION.SDK_INT < 21) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        MediaMetadata mediaMetadata = (MediaMetadata) obj;
        mediaMetadata.writeToParcel(parcelObtain, 0);
        parcelObtain.setDataPosition(0);
        MediaMetadataCompat mediaMetadataCompatCreateFromParcel = CREATOR.createFromParcel(parcelObtain);
        parcelObtain.recycle();
        mediaMetadataCompatCreateFromParcel.f448h = mediaMetadata;
        return mediaMetadataCompatCreateFromParcel;
    }

    public boolean a(String str) {
        return this.f447g.containsKey(str);
    }

    public Bitmap c(String str) {
        try {
            return (Bitmap) this.f447g.getParcelable(str);
        } catch (Exception e8) {
            Log.w("MediaMetadata", "Failed to retrieve a key as Bitmap.", e8);
            return null;
        }
    }

    public Bundle d() {
        return new Bundle(this.f447g);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public MediaDescriptionCompat e() {
        Bitmap bitmapC;
        Uri uri;
        MediaDescriptionCompat mediaDescriptionCompat = this.f449i;
        if (mediaDescriptionCompat != null) {
            return mediaDescriptionCompat;
        }
        String strK = k("android.media.metadata.MEDIA_ID");
        CharSequence[] charSequenceArr = new CharSequence[3];
        CharSequence charSequenceL = l("android.media.metadata.DISPLAY_TITLE");
        if (TextUtils.isEmpty(charSequenceL)) {
            int i8 = 0;
            int i9 = 0;
            while (i8 < 3) {
                String[] strArr = f444k;
                if (i9 >= strArr.length) {
                    break;
                }
                int i10 = i9 + 1;
                CharSequence charSequenceL2 = l(strArr[i9]);
                if (!TextUtils.isEmpty(charSequenceL2)) {
                    charSequenceArr[i8] = charSequenceL2;
                    i8++;
                }
                i9 = i10;
            }
        } else {
            charSequenceArr[0] = charSequenceL;
            charSequenceArr[1] = l("android.media.metadata.DISPLAY_SUBTITLE");
            charSequenceArr[2] = l("android.media.metadata.DISPLAY_DESCRIPTION");
        }
        int i11 = 0;
        while (true) {
            String[] strArr2 = f445l;
            if (i11 >= strArr2.length) {
                bitmapC = null;
                break;
            }
            bitmapC = c(strArr2[i11]);
            if (bitmapC != null) {
                break;
            }
            i11++;
        }
        int i12 = 0;
        while (true) {
            String[] strArr3 = f446m;
            if (i12 >= strArr3.length) {
                uri = null;
                break;
            }
            String strK2 = k(strArr3[i12]);
            if (!TextUtils.isEmpty(strK2)) {
                uri = Uri.parse(strK2);
                break;
            }
            i12++;
        }
        String strK3 = k("android.media.metadata.MEDIA_URI");
        Uri uri2 = TextUtils.isEmpty(strK3) ? null : Uri.parse(strK3);
        MediaDescriptionCompat.d dVar = new MediaDescriptionCompat.d();
        dVar.f(strK);
        dVar.i(charSequenceArr[0]);
        dVar.h(charSequenceArr[1]);
        dVar.b(charSequenceArr[2]);
        dVar.d(bitmapC);
        dVar.e(uri);
        dVar.g(uri2);
        Bundle bundle = new Bundle();
        if (this.f447g.containsKey("android.media.metadata.BT_FOLDER_TYPE")) {
            bundle.putLong("android.media.extra.BT_FOLDER_TYPE", g("android.media.metadata.BT_FOLDER_TYPE"));
        }
        if (this.f447g.containsKey("android.media.metadata.DOWNLOAD_STATUS")) {
            bundle.putLong("android.media.extra.DOWNLOAD_STATUS", g("android.media.metadata.DOWNLOAD_STATUS"));
        }
        if (!bundle.isEmpty()) {
            dVar.c(bundle);
        }
        MediaDescriptionCompat mediaDescriptionCompatA = dVar.a();
        this.f449i = mediaDescriptionCompatA;
        return mediaDescriptionCompatA;
    }

    public long g(String str) {
        return this.f447g.getLong(str, 0L);
    }

    public Object i() {
        if (this.f448h == null && Build.VERSION.SDK_INT >= 21) {
            Parcel parcelObtain = Parcel.obtain();
            writeToParcel(parcelObtain, 0);
            parcelObtain.setDataPosition(0);
            this.f448h = (MediaMetadata) MediaMetadata.CREATOR.createFromParcel(parcelObtain);
            parcelObtain.recycle();
        }
        return this.f448h;
    }

    public RatingCompat j(String str) {
        try {
            return Build.VERSION.SDK_INT >= 19 ? RatingCompat.a(this.f447g.getParcelable(str)) : (RatingCompat) this.f447g.getParcelable(str);
        } catch (Exception e8) {
            Log.w("MediaMetadata", "Failed to retrieve a key as Rating.", e8);
            return null;
        }
    }

    public String k(String str) {
        CharSequence charSequence = this.f447g.getCharSequence(str);
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    public CharSequence l(String str) {
        return this.f447g.getCharSequence(str);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i8) {
        parcel.writeBundle(this.f447g);
    }
}

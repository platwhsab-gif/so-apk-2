package androidx.media2.common;

import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import androidx.versionedparcelable.CustomVersionedParcelable;
import androidx.versionedparcelable.ParcelImpl;
import i0.b;
import java.util.ArrayList;
import java.util.Iterator;
import m.a;

/* loaded from: classes.dex */
public final class MediaMetadata extends CustomVersionedParcelable {

    /* renamed from: d, reason: collision with root package name */
    static final a<String, Integer> f2515d;

    /* renamed from: a, reason: collision with root package name */
    Bundle f2516a;

    /* renamed from: b, reason: collision with root package name */
    Bundle f2517b;

    /* renamed from: c, reason: collision with root package name */
    ParcelImplListSlice f2518c;

    static final class BitmapEntry implements b {

        /* renamed from: a, reason: collision with root package name */
        String f2519a;

        /* renamed from: b, reason: collision with root package name */
        Bitmap f2520b;

        BitmapEntry() {
        }

        BitmapEntry(String str, Bitmap bitmap) {
            this.f2519a = str;
            this.f2520b = bitmap;
            int iD = d(bitmap);
            if (iD > 262144) {
                int width = bitmap.getWidth();
                int height = bitmap.getHeight();
                double d8 = iD;
                Double.isNaN(d8);
                double dSqrt = Math.sqrt(262144.0d / d8);
                double d9 = width;
                Double.isNaN(d9);
                int i8 = (int) (d9 * dSqrt);
                double d10 = height;
                Double.isNaN(d10);
                int i9 = (int) (d10 * dSqrt);
                Log.i("MediaMetadata", "Scaling large bitmap of " + width + "x" + height + " into " + i8 + "x" + i9);
                this.f2520b = Bitmap.createScaledBitmap(bitmap, i8, i9, true);
            }
        }

        private int d(Bitmap bitmap) {
            return Build.VERSION.SDK_INT >= 19 ? bitmap.getAllocationByteCount() : bitmap.getByteCount();
        }

        Bitmap c() {
            return this.f2520b;
        }

        String e() {
            return this.f2519a;
        }
    }

    static {
        a<String, Integer> aVar = new a<>();
        f2515d = aVar;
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
        aVar.put("android.media.metadata.MEDIA_URI", 1);
        aVar.put("androidx.media2.metadata.RADIO_FREQUENCY", 4);
        aVar.put("androidx.media2.metadata.RADIO_PROGRAM_NAME", 1);
        aVar.put("androidx.media2.metadata.BROWSABLE", 0);
        aVar.put("androidx.media2.metadata.PLAYABLE", 0);
        aVar.put("androidx.media2.metadata.ADVERTISEMENT", 0);
        aVar.put("androidx.media2.metadata.DOWNLOAD_STATUS", 0);
        aVar.put("androidx.media2.metadata.EXTRAS", 5);
    }

    MediaMetadata() {
    }

    @Override // androidx.versionedparcelable.CustomVersionedParcelable
    public void c() {
        Bundle bundle = this.f2517b;
        if (bundle == null) {
            bundle = new Bundle();
        }
        this.f2516a = bundle;
        ParcelImplListSlice parcelImplListSlice = this.f2518c;
        if (parcelImplListSlice != null) {
            Iterator<ParcelImpl> it = parcelImplListSlice.a().iterator();
            while (it.hasNext()) {
                BitmapEntry bitmapEntry = (BitmapEntry) MediaParcelUtils.a(it.next());
                this.f2516a.putParcelable(bitmapEntry.e(), bitmapEntry.c());
            }
        }
    }

    @Override // androidx.versionedparcelable.CustomVersionedParcelable
    public void d(boolean z8) {
        synchronized (this.f2516a) {
            if (this.f2517b == null) {
                this.f2517b = new Bundle(this.f2516a);
                ArrayList arrayList = new ArrayList();
                for (String str : this.f2516a.keySet()) {
                    Object obj = this.f2516a.get(str);
                    if (obj instanceof Bitmap) {
                        arrayList.add(MediaParcelUtils.b(new BitmapEntry(str, (Bitmap) obj)));
                        this.f2517b.remove(str);
                    }
                }
                this.f2518c = new ParcelImplListSlice(arrayList);
            }
        }
    }

    public boolean e(String str) {
        if (str != null) {
            return this.f2516a.containsKey(str);
        }
        throw new NullPointerException("key shouldn't be null");
    }

    public long f(String str) {
        if (str != null) {
            return this.f2516a.getLong(str, 0L);
        }
        throw new NullPointerException("key shouldn't be null");
    }

    public String g(String str) {
        if (str == null) {
            throw new NullPointerException("key shouldn't be null");
        }
        CharSequence charSequence = this.f2516a.getCharSequence(str);
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    public String toString() {
        return this.f2516a.toString();
    }
}

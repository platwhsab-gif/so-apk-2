package androidx.media2.session;

/* loaded from: classes.dex */
public final class ThumbRatingParcelizer {
    public static ThumbRating read(androidx.versionedparcelable.a aVar) {
        ThumbRating thumbRating = new ThumbRating();
        thumbRating.f2621a = aVar.i(thumbRating.f2621a, 1);
        thumbRating.f2622b = aVar.i(thumbRating.f2622b, 2);
        return thumbRating;
    }

    public static void write(ThumbRating thumbRating, androidx.versionedparcelable.a aVar) {
        aVar.K(false, false);
        aVar.M(thumbRating.f2621a, 1);
        aVar.M(thumbRating.f2622b, 2);
    }
}

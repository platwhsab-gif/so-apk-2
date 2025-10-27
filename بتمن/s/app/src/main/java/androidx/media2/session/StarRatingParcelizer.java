package androidx.media2.session;

/* loaded from: classes.dex */
public final class StarRatingParcelizer {
    public static StarRating read(androidx.versionedparcelable.a aVar) {
        StarRating starRating = new StarRating();
        starRating.f2619a = aVar.v(starRating.f2619a, 1);
        starRating.f2620b = aVar.s(starRating.f2620b, 2);
        return starRating;
    }

    public static void write(StarRating starRating, androidx.versionedparcelable.a aVar) {
        aVar.K(false, false);
        aVar.Y(starRating.f2619a, 1);
        aVar.W(starRating.f2620b, 2);
    }
}

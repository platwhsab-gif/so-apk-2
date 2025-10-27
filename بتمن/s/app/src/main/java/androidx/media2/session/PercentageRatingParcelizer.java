package androidx.media2.session;

/* loaded from: classes.dex */
public final class PercentageRatingParcelizer {
    public static PercentageRating read(androidx.versionedparcelable.a aVar) {
        PercentageRating percentageRating = new PercentageRating();
        percentageRating.f2589a = aVar.s(percentageRating.f2589a, 1);
        return percentageRating;
    }

    public static void write(PercentageRating percentageRating, androidx.versionedparcelable.a aVar) {
        aVar.K(false, false);
        aVar.W(percentageRating.f2589a, 1);
    }
}

package android.support.v4.media;

import android.annotation.SuppressLint;
import android.media.Rating;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;

@SuppressLint({"BanParcelableUsage"})
/* loaded from: classes.dex */
public final class RatingCompat implements Parcelable {
    public static final Parcelable.Creator<RatingCompat> CREATOR = new a();

    /* renamed from: g, reason: collision with root package name */
    private final int f451g;

    /* renamed from: h, reason: collision with root package name */
    private final float f452h;

    /* renamed from: i, reason: collision with root package name */
    private Object f453i;

    class a implements Parcelable.Creator<RatingCompat> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public RatingCompat createFromParcel(Parcel parcel) {
            return new RatingCompat(parcel.readInt(), parcel.readFloat());
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public RatingCompat[] newArray(int i8) {
            return new RatingCompat[i8];
        }
    }

    private static class b {
        static float a(Rating rating) {
            return rating.getPercentRating();
        }

        static int b(Rating rating) {
            return rating.getRatingStyle();
        }

        static float c(Rating rating) {
            return rating.getStarRating();
        }

        static boolean d(Rating rating) {
            return rating.hasHeart();
        }

        static boolean e(Rating rating) {
            return rating.isRated();
        }

        static boolean f(Rating rating) {
            return rating.isThumbUp();
        }

        static Rating g(boolean z8) {
            return Rating.newHeartRating(z8);
        }

        static Rating h(float f8) {
            return Rating.newPercentageRating(f8);
        }

        static Rating i(int i8, float f8) {
            return Rating.newStarRating(i8, f8);
        }

        static Rating j(boolean z8) {
            return Rating.newThumbRating(z8);
        }

        static Rating k(int i8) {
            return Rating.newUnratedRating(i8);
        }
    }

    RatingCompat(int i8, float f8) {
        this.f451g = i8;
        this.f452h = f8;
    }

    public static RatingCompat a(Object obj) {
        RatingCompat ratingCompatP = null;
        if (obj != null && Build.VERSION.SDK_INT >= 19) {
            Rating rating = (Rating) obj;
            int iB = b.b(rating);
            if (b.e(rating)) {
                switch (iB) {
                    case 1:
                        ratingCompatP = k(b.d(rating));
                        break;
                    case 2:
                        ratingCompatP = n(b.f(rating));
                        break;
                    case 3:
                    case 4:
                    case 5:
                        ratingCompatP = m(iB, b.c(rating));
                        break;
                    case 6:
                        ratingCompatP = l(b.a(rating));
                        break;
                    default:
                        return null;
                }
            } else {
                ratingCompatP = p(iB);
            }
            ratingCompatP.f453i = obj;
        }
        return ratingCompatP;
    }

    public static RatingCompat k(boolean z8) {
        return new RatingCompat(1, z8 ? 1.0f : 0.0f);
    }

    public static RatingCompat l(float f8) {
        if (f8 >= 0.0f && f8 <= 100.0f) {
            return new RatingCompat(6, f8);
        }
        Log.e("Rating", "Invalid percentage-based rating value");
        return null;
    }

    public static RatingCompat m(int i8, float f8) {
        float f9;
        String str;
        if (i8 == 3) {
            f9 = 3.0f;
        } else if (i8 == 4) {
            f9 = 4.0f;
        } else {
            if (i8 != 5) {
                str = "Invalid rating style (" + i8 + ") for a star rating";
                Log.e("Rating", str);
                return null;
            }
            f9 = 5.0f;
        }
        if (f8 >= 0.0f && f8 <= f9) {
            return new RatingCompat(i8, f8);
        }
        str = "Trying to set out of range star-based rating";
        Log.e("Rating", str);
        return null;
    }

    public static RatingCompat n(boolean z8) {
        return new RatingCompat(2, z8 ? 1.0f : 0.0f);
    }

    public static RatingCompat p(int i8) {
        switch (i8) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                return new RatingCompat(i8, -1.0f);
            default:
                return null;
        }
    }

    public float b() {
        if (this.f451g == 6 && i()) {
            return this.f452h;
        }
        return -1.0f;
    }

    public Object c() {
        Rating ratingK;
        if (this.f453i == null && Build.VERSION.SDK_INT >= 19) {
            if (i()) {
                int i8 = this.f451g;
                switch (i8) {
                    case 1:
                        ratingK = b.g(g());
                        break;
                    case 2:
                        ratingK = b.j(j());
                        break;
                    case 3:
                    case 4:
                    case 5:
                        ratingK = b.i(i8, e());
                        break;
                    case 6:
                        ratingK = b.h(b());
                        break;
                    default:
                        return null;
                }
            } else {
                ratingK = b.k(this.f451g);
            }
            this.f453i = ratingK;
        }
        return this.f453i;
    }

    public int d() {
        return this.f451g;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return this.f451g;
    }

    public float e() {
        int i8 = this.f451g;
        if ((i8 == 3 || i8 == 4 || i8 == 5) && i()) {
            return this.f452h;
        }
        return -1.0f;
    }

    public boolean g() {
        return this.f451g == 1 && this.f452h == 1.0f;
    }

    public boolean i() {
        return this.f452h >= 0.0f;
    }

    public boolean j() {
        return this.f451g == 2 && this.f452h == 1.0f;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Rating:style=");
        sb.append(this.f451g);
        sb.append(" rating=");
        float f8 = this.f452h;
        sb.append(f8 < 0.0f ? "unrated" : String.valueOf(f8));
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i8) {
        parcel.writeInt(this.f451g);
        parcel.writeFloat(this.f452h);
    }
}

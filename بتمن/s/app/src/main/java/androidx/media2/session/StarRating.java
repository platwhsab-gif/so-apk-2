package androidx.media2.session;

import androidx.media2.common.Rating;
import w.c;

/* loaded from: classes.dex */
public final class StarRating implements Rating {

    /* renamed from: a, reason: collision with root package name */
    int f2619a;

    /* renamed from: b, reason: collision with root package name */
    float f2620b;

    StarRating() {
    }

    public boolean c() {
        return this.f2620b >= 0.0f;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof StarRating)) {
            return false;
        }
        StarRating starRating = (StarRating) obj;
        return this.f2619a == starRating.f2619a && this.f2620b == starRating.f2620b;
    }

    public int hashCode() {
        return c.b(Integer.valueOf(this.f2619a), Float.valueOf(this.f2620b));
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append("StarRating: maxStars=");
        sb.append(this.f2619a);
        if (c()) {
            str = ", starRating=" + this.f2620b;
        } else {
            str = ", unrated";
        }
        sb.append(str);
        return sb.toString();
    }
}

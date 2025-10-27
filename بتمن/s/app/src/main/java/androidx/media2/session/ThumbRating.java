package androidx.media2.session;

import androidx.media2.common.Rating;
import w.c;

/* loaded from: classes.dex */
public final class ThumbRating implements Rating {

    /* renamed from: a, reason: collision with root package name */
    boolean f2621a = false;

    /* renamed from: b, reason: collision with root package name */
    boolean f2622b;

    public boolean equals(Object obj) {
        if (!(obj instanceof ThumbRating)) {
            return false;
        }
        ThumbRating thumbRating = (ThumbRating) obj;
        return this.f2622b == thumbRating.f2622b && this.f2621a == thumbRating.f2621a;
    }

    public int hashCode() {
        return c.b(Boolean.valueOf(this.f2621a), Boolean.valueOf(this.f2622b));
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append("ThumbRating: ");
        if (this.f2621a) {
            str = "isThumbUp=" + this.f2622b;
        } else {
            str = "unrated";
        }
        sb.append(str);
        return sb.toString();
    }
}

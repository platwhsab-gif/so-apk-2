package androidx.media2.session;

import androidx.media2.common.Rating;
import w.c;

/* loaded from: classes.dex */
public final class HeartRating implements Rating {

    /* renamed from: a, reason: collision with root package name */
    boolean f2566a = false;

    /* renamed from: b, reason: collision with root package name */
    boolean f2567b;

    public boolean equals(Object obj) {
        if (!(obj instanceof HeartRating)) {
            return false;
        }
        HeartRating heartRating = (HeartRating) obj;
        return this.f2567b == heartRating.f2567b && this.f2566a == heartRating.f2566a;
    }

    public int hashCode() {
        return c.b(Boolean.valueOf(this.f2566a), Boolean.valueOf(this.f2567b));
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append("HeartRating: ");
        if (this.f2566a) {
            str = "hasHeart=" + this.f2567b;
        } else {
            str = "unrated";
        }
        sb.append(str);
        return sb.toString();
    }
}

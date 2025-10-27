package androidx.media2.session;

import androidx.media2.common.Rating;
import w.c;

/* loaded from: classes.dex */
public final class PercentageRating implements Rating {

    /* renamed from: a, reason: collision with root package name */
    float f2589a = -1.0f;

    public boolean c() {
        return this.f2589a != -1.0f;
    }

    public boolean equals(Object obj) {
        return (obj instanceof PercentageRating) && this.f2589a == ((PercentageRating) obj).f2589a;
    }

    public int hashCode() {
        return c.b(Float.valueOf(this.f2589a));
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append("PercentageRating: ");
        if (c()) {
            str = "percentage=" + this.f2589a;
        } else {
            str = "unrated";
        }
        sb.append(str);
        return sb.toString();
    }
}

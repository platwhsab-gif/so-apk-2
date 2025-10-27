package q3;

import android.content.Context;
import android.graphics.Point;
import android.util.DisplayMetrics;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    private Context f16120a;

    public d(Context context) {
        this.f16120a = context;
    }

    public final e a() {
        return (this.f16120a.getResources().getConfiguration().screenLayout & 15) >= 3 ? e.TABLET : e.PHONE;
    }

    public final Point b() {
        Point point = new Point();
        DisplayMetrics displayMetrics = this.f16120a.getResources().getDisplayMetrics();
        point.set(displayMetrics.widthPixels, displayMetrics.heightPixels);
        return point;
    }
}

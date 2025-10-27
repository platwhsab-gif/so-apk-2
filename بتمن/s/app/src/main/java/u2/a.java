package u2;

/* loaded from: classes.dex */
public final class a {
    public static int a(boolean z8, boolean z9) {
        if (z8 == z9) {
            return 0;
        }
        return z8 ? 1 : -1;
    }

    public static boolean b(boolean[] zArr, boolean z8) {
        for (boolean z9 : zArr) {
            if (z9 == z8) {
                return true;
            }
        }
        return false;
    }
}

package ir.tapsell.sdk.utils;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Point;
import android.net.Uri;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;

/* loaded from: classes.dex */
public class i {

    /* renamed from: a, reason: collision with root package name */
    private static int f13397a;

    /* renamed from: b, reason: collision with root package name */
    private static int f13398b;

    public static String a(String str) {
        if (!str.contains("id=")) {
            return str;
        }
        return "https://cafebazaar.ir/app/" + str.substring(str.indexOf("id=") + 3) + "/";
    }

    private static void b(Context context, Intent intent) {
        if (!(context instanceof Activity)) {
            intent.setFlags(268435456);
        }
        context.startActivity(intent);
    }

    public static void c(Context context, String str) {
        try {
            b(context, new Intent("android.intent.action.VIEW", Uri.parse(str)));
        } catch (Exception unused) {
            b6.b.p("Can't start cta uri.");
            try {
                b(context, new Intent("android.intent.action.VIEW", Uri.parse(a(str))));
            } catch (Exception unused2) {
                b6.b.p("No browser found!");
            }
        }
    }

    public static boolean d(View view, Context context) {
        int[] iArr = {-1, -1};
        view.getLocationOnScreen(iArr);
        if (iArr[0] + view.getWidth() < 0 || iArr[1] + view.getHeight() < 0) {
            return false;
        }
        if (f13397a == 0 || f13398b == 0) {
            if (context == null || context.getSystemService("window") == null) {
                return false;
            }
            try {
                Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getSize(point);
                f13397a = point.x;
                f13398b = point.y;
            } catch (Exception e8) {
                b6.b.p(e8.getMessage());
            }
        }
        return iArr[0] <= f13397a && iArr[1] <= f13398b;
    }
}

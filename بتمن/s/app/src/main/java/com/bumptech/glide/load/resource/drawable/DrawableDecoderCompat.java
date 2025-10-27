package com.bumptech.glide.load.resource.drawable;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import g.d;
import n.h;

/* loaded from: classes.dex */
public final class DrawableDecoderCompat {

    /* renamed from: a, reason: collision with root package name */
    private static volatile boolean f3982a = true;

    private DrawableDecoderCompat() {
    }

    public static Drawable a(Context context, int i8, Resources.Theme theme) {
        return c(context, context, i8, theme);
    }

    public static Drawable b(Context context, Context context2, int i8) {
        return c(context, context2, i8, null);
    }

    private static Drawable c(Context context, Context context2, int i8, Resources.Theme theme) {
        try {
            if (f3982a) {
                return e(context2, i8, theme);
            }
        } catch (Resources.NotFoundException unused) {
        } catch (IllegalStateException e8) {
            if (context.getPackageName().equals(context2.getPackageName())) {
                throw e8;
            }
            return androidx.core.content.a.e(context2, i8);
        } catch (NoClassDefFoundError unused2) {
            f3982a = false;
        }
        if (theme == null) {
            theme = context2.getTheme();
        }
        return d(context2, i8, theme);
    }

    private static Drawable d(Context context, int i8, Resources.Theme theme) {
        return h.d(context.getResources(), i8, theme);
    }

    private static Drawable e(Context context, int i8, Resources.Theme theme) {
        if (theme != null) {
            context = new d(context, theme);
        }
        return e.a.d(context, i8);
    }
}

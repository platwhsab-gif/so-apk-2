package com.jeremyfeinstein.slidingmenu.lib;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;

/* JADX WARN: Classes with same name are omitted:
  classes.dex
 */
/* loaded from: saba.hawzah.ir.apk:bin/library.jar:com/jeremyfeinstein/slidingmenu/lib/MenuInterface.class */
public interface MenuInterface {
    void scrollBehindTo(int i, int i2, CustomViewBehind customViewBehind, float f);

    int getMenuLeft(CustomViewBehind customViewBehind, View view);

    int getAbsLeftBound(CustomViewBehind customViewBehind, View view);

    int getAbsRightBound(CustomViewBehind customViewBehind, View view);

    boolean marginTouchAllowed(View view, int i, int i2);

    boolean menuOpenTouchAllowed(View view, int i, int i2);

    boolean menuTouchInQuickReturn(View view, int i, int i2);

    boolean menuClosedSlideAllowed(int i);

    boolean menuOpenSlideAllowed(int i);

    void drawShadow(Canvas canvas, Drawable drawable, int i);

    void drawFade(Canvas canvas, int i, CustomViewBehind customViewBehind, View view);

    void drawSelector(View view, Canvas canvas, float f);
}

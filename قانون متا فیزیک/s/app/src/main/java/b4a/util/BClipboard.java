package b4a.util;

import android.text.ClipboardManager;
import anywheresoftware.b4a.BA;

@BA.ActivityObject
@BA.ShortName("BClipboard")
/* loaded from: classes.dex */
public class BClipboard {
    public static String getText(BA ba) {
        ClipboardManager cm = (ClipboardManager) ba.context.getSystemService("clipboard");
        return cm.getText().toString();
    }

    public static void setText(BA ba, String text) {
        ClipboardManager cm = (ClipboardManager) ba.context.getSystemService("clipboard");
        cm.setText(text);
    }

    public static boolean hasText(BA ba) {
        ClipboardManager cm = (ClipboardManager) ba.context.getSystemService("clipboard");
        return cm.hasText();
    }

    public static void clrText(BA ba) {
        ClipboardManager cm = (ClipboardManager) ba.context.getSystemService("clipboard");
        cm.setText("");
    }
}

package saba.hawzah.ir.designerscripts;

import anywheresoftware.b4a.keywords.LayoutBuilder;
import java.util.LinkedHashMap;

/* loaded from: classes.dex */
public class LS_lbook {
    public static void LS_general(LinkedHashMap<String, LayoutBuilder.ViewWrapperAndAnchor> linkedHashMap, int i, int i2, float f) {
        LayoutBuilder.setScaleRate(0.3d);
        LayoutBuilder.scaleAll(linkedHashMap);
        linkedHashMap.get("webview1").vw.setLeft((int) (i * 0.03d));
        linkedHashMap.get("webview1").vw.setWidth((int) ((i * 0.97d) - (i * 0.03d)));
        linkedHashMap.get("webview1").vw.setTop((int) (i2 * 0.03d));
        linkedHashMap.get("webview1").vw.setHeight((int) ((i2 * 0.97d) - (i2 * 0.03d)));
    }
}

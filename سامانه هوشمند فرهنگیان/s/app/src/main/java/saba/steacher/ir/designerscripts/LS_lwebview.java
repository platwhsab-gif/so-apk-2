package saba.steacher.ir.designerscripts;

import anywheresoftware.b4a.keywords.LayoutBuilder;
import java.util.LinkedHashMap;

/* loaded from: classes.dex */
public class LS_lwebview {
    public static void LS_general(LinkedHashMap<String, LayoutBuilder.ViewWrapperAndAnchor> linkedHashMap, int i, int i2, float f) {
        LayoutBuilder.setScaleRate(0.3d);
        LayoutBuilder.scaleAll(linkedHashMap);
        linkedHashMap.get("webview1").vw.setTop((int) (i * 0.02d));
        linkedHashMap.get("webview1").vw.setHeight((int) ((i2 * 0.98d) - (i * 0.02d)));
        linkedHashMap.get("webview1").vw.setLeft((int) (i * 0.02d));
        linkedHashMap.get("webview1").vw.setWidth((int) ((i * 0.98d) - (i * 0.02d)));
    }
}

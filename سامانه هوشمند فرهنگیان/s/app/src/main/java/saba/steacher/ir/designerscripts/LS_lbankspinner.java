package saba.steacher.ir.designerscripts;

import anywheresoftware.b4a.keywords.LayoutBuilder;
import java.util.LinkedHashMap;

/* loaded from: classes.dex */
public class LS_lbankspinner {
    public static void LS_general(LinkedHashMap<String, LayoutBuilder.ViewWrapperAndAnchor> linkedHashMap, int i, int i2, float f) {
        LayoutBuilder.setScaleRate(0.3d);
        LayoutBuilder.scaleAll(linkedHashMap);
        LayoutBuilder.scaleAll(linkedHashMap);
        linkedHashMap.get("webview1").vw.setTop((int) (i * 0.22d));
        linkedHashMap.get("webview1").vw.setHeight((int) ((1.0d * i2) - (i * 0.22d)));
        linkedHashMap.get("webview1").vw.setLeft((int) (i * 0.02d));
        linkedHashMap.get("webview1").vw.setWidth((int) ((0.98d * i) - (i * 0.02d)));
    }
}

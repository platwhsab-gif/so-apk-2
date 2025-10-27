package ir.Radan.MetaP.designerscripts;

import anywheresoftware.b4a.keywords.LayoutBuilder;
import java.util.LinkedHashMap;

/* loaded from: classes.dex */
public class LS_fehrest2 {
    public static void LS_general(LinkedHashMap<String, LayoutBuilder.ViewWrapperAndAnchor> linkedHashMap, int i, int i2, float f) {
        LayoutBuilder.setScaleRate(0.3d);
        LayoutBuilder.scaleAll(linkedHashMap);
        linkedHashMap.get("rlv").vw.setLeft(0);
        linkedHashMap.get("rlv").vw.setWidth((int) ((i * 1.0d) - 0.0d));
        linkedHashMap.get("rlv").vw.setTop(linkedHashMap.get("toolbar").vw.getHeight() + linkedHashMap.get("toolbar").vw.getTop());
        linkedHashMap.get("rlv").vw.setHeight((int) ((i2 * 1.0d) - (linkedHashMap.get("toolbar").vw.getHeight() + linkedHashMap.get("toolbar").vw.getTop())));
    }
}

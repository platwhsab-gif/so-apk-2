package ir.Radan.MetaP.designerscripts;

import anywheresoftware.b4a.keywords.LayoutBuilder;
import java.util.LinkedHashMap;

/* loaded from: classes.dex */
public class LS_l1 {
    public static void LS_general(LinkedHashMap<String, LayoutBuilder.ViewWrapperAndAnchor> linkedHashMap, int i, int i2, float f) {
        LayoutBuilder.setScaleRate(0.3d);
        LayoutBuilder.scaleAll(linkedHashMap);
        linkedHashMap.get("btn_meta").vw.setLeft((int) (0.1d * i));
        linkedHashMap.get("btn_meta").vw.setWidth((int) ((0.9d * i) - (0.1d * i)));
        linkedHashMap.get("btn_meta").vw.setTop((int) (0.2d * i2));
        linkedHashMap.get("btn_meta").vw.setHeight((int) ((0.3d * i2) - (0.2d * i2)));
        linkedHashMap.get("btn_medi").vw.setLeft((int) (0.1d * i));
        linkedHashMap.get("btn_medi").vw.setWidth((int) ((0.9d * i) - (0.1d * i)));
        linkedHashMap.get("btn_medi").vw.setTop((int) (0.35d * i2));
        linkedHashMap.get("btn_medi").vw.setHeight((int) ((0.45d * i2) - (0.35d * i2)));
        linkedHashMap.get("btn_re").vw.setLeft((int) (0.1d * i));
        linkedHashMap.get("btn_re").vw.setWidth((int) ((0.9d * i) - (0.1d * i)));
        linkedHashMap.get("btn_re").vw.setTop((int) (0.5d * i2));
        linkedHashMap.get("btn_re").vw.setHeight((int) ((0.6d * i2) - (0.5d * i2)));
        linkedHashMap.get("btn_man").vw.setLeft((int) (0.1d * i));
        linkedHashMap.get("btn_man").vw.setWidth((int) ((0.9d * i) - (0.1d * i)));
        linkedHashMap.get("btn_man").vw.setTop((int) (0.65d * i2));
        linkedHashMap.get("btn_man").vw.setHeight((int) ((0.75d * i2) - (0.65d * i2)));
    }
}

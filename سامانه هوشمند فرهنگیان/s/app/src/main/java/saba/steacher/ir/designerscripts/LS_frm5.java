package saba.steacher.ir.designerscripts;

import anywheresoftware.b4a.keywords.LayoutBuilder;
import java.util.LinkedHashMap;

/* loaded from: classes.dex */
public class LS_frm5 {
    public static void LS_general(LinkedHashMap<String, LayoutBuilder.ViewWrapperAndAnchor> linkedHashMap, int i, int i2, float f) {
        LayoutBuilder.setScaleRate(0.3d);
        linkedHashMap.get("label1").vw.setLeft((int) (0.2d * i));
        linkedHashMap.get("label1").vw.setWidth((int) ((0.8d * i) - (0.2d * i)));
        linkedHashMap.get("label1").vw.setTop((int) (0.18d * i2));
        linkedHashMap.get("label1").vw.setHeight((int) ((0.25d * i2) - (0.18d * i2)));
        linkedHashMap.get("fonttype").vw.setLeft((int) (0.2d * i));
        linkedHashMap.get("fonttype").vw.setWidth((int) ((0.8d * i) - (0.2d * i)));
        linkedHashMap.get("fonttype").vw.setTop((int) (0.25d * i2));
        linkedHashMap.get("fonttype").vw.setHeight((int) ((0.31d * i2) - (0.25d * i2)));
        linkedHashMap.get("label2").vw.setLeft((int) (0.2d * i));
        linkedHashMap.get("label2").vw.setWidth((int) ((0.8d * i) - (0.2d * i)));
        linkedHashMap.get("label2").vw.setTop((int) (0.35d * i2));
        linkedHashMap.get("label2").vw.setHeight((int) ((0.4d * i2) - (0.35d * i2)));
        linkedHashMap.get("label5").vw.setLeft((int) ((0.72d * i) - linkedHashMap.get("label5").vw.getWidth()));
        linkedHashMap.get("label5").vw.setTop((int) ((0.2d * i2) - (linkedHashMap.get("label5").vw.getHeight() / 2)));
        linkedHashMap.get("fontsize").vw.setLeft((int) (0.2d * i));
        linkedHashMap.get("fontsize").vw.setWidth((int) ((0.8d * i) - (0.2d * i)));
        linkedHashMap.get("fontsize").vw.setTop((int) (0.42d * i2));
        linkedHashMap.get("fontsize").vw.setHeight((int) ((0.47d * i2) - (0.42d * i2)));
        linkedHashMap.get("label4").vw.setLeft((int) (0.25d * i));
        linkedHashMap.get("label4").vw.setWidth((int) ((0.75d * i) - (0.25d * i)));
        linkedHashMap.get("label4").vw.setTop((int) (0.6d * i2));
        linkedHashMap.get("label4").vw.setHeight((int) ((0.75d * i2) - (0.6d * i2)));
        linkedHashMap.get("btncolor").vw.setLeft((int) (0.28d * i));
        linkedHashMap.get("btncolor").vw.setWidth((int) ((0.72d * i) - (0.28d * i)));
        linkedHashMap.get("btncolor").vw.setTop((int) (0.52d * i2));
        linkedHashMap.get("btncolor").vw.setHeight((int) ((0.59d * i2) - (0.52d * i2)));
        linkedHashMap.get("btnsave").vw.setLeft((int) (0.28d * i));
        linkedHashMap.get("btnsave").vw.setWidth((int) ((0.72d * i) - (0.28d * i)));
        linkedHashMap.get("btnsave").vw.setTop((int) (0.85d * i2));
        linkedHashMap.get("btnsave").vw.setHeight((int) ((0.92d * i2) - (0.85d * i2)));
    }
}

package saba.hawzah.ir.designerscripts;

import anywheresoftware.b4a.keywords.LayoutBuilder;
import java.util.LinkedHashMap;

/* loaded from: classes.dex */
public class LS_lbanksoal {
    public static void LS_general(LinkedHashMap<String, LayoutBuilder.ViewWrapperAndAnchor> linkedHashMap, int i, int i2, float f) {
        LayoutBuilder.setScaleRate(0.3d);
        LayoutBuilder.scaleAll(linkedHashMap);
        linkedHashMap.get("listview1").vw.setLeft((int) (0.18d * i));
        linkedHashMap.get("listview1").vw.setWidth((int) ((0.8d * i) - (0.18d * i)));
        linkedHashMap.get("listview1").vw.setTop((int) (0.12d * i2));
        linkedHashMap.get("listview1").vw.setHeight((int) ((0.88d * i2) - (0.12d * i2)));
        linkedHashMap.get("button1").vw.setLeft((int) (0.0d * i));
        linkedHashMap.get("button1").vw.setWidth((int) ((0.18d * i) - (0.0d * i)));
        linkedHashMap.get("button1").vw.setTop((int) (0.0d * i2));
        linkedHashMap.get("button1").vw.setHeight((int) ((0.12d * i2) - (0.0d * i2)));
        linkedHashMap.get("button2").vw.setLeft((int) (0.82d * i));
        linkedHashMap.get("button2").vw.setWidth((int) ((1.0d * i) - (0.82d * i)));
        linkedHashMap.get("button2").vw.setTop((int) (0.0d * i2));
        linkedHashMap.get("button2").vw.setHeight((int) ((0.12d * i2) - (0.0d * i2)));
    }
}

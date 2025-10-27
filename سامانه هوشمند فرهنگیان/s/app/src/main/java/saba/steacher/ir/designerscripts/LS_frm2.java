package saba.steacher.ir.designerscripts;

import anywheresoftware.b4a.keywords.LayoutBuilder;
import java.util.LinkedHashMap;

/* loaded from: classes.dex */
public class LS_frm2 {
    public static void LS_general(LinkedHashMap<String, LayoutBuilder.ViewWrapperAndAnchor> linkedHashMap, int i, int i2, float f) {
        LayoutBuilder.setScaleRate(0.3d);
        LayoutBuilder.scaleAll(linkedHashMap);
        linkedHashMap.get("scrollview1").vw.setLeft((int) (0.02d * i));
        linkedHashMap.get("scrollview1").vw.setWidth((int) ((0.98d * i) - (0.02d * i)));
        linkedHashMap.get("scrollview1").vw.setTop((int) (0.12d * i2));
        linkedHashMap.get("scrollview1").vw.setHeight((int) ((0.96d * i2) - (0.12d * i2)));
        linkedHashMap.get("openlist").vw.setLeft((int) (0.02d * i));
        linkedHashMap.get("openlist").vw.setTop((int) ((0.05d * i2) - (linkedHashMap.get("openlist").vw.getHeight() / 2)));
        linkedHashMap.get("btnshare").vw.setLeft((int) (0.18d * i));
        linkedHashMap.get("btnshare").vw.setTop((int) ((0.05d * i2) - (linkedHashMap.get("btnshare").vw.getHeight() / 2)));
        linkedHashMap.get("btnfav").vw.setLeft((int) (0.35d * i));
        linkedHashMap.get("btnfav").vw.setTop((int) ((0.05d * i2) - (linkedHashMap.get("btnfav").vw.getHeight() / 2)));
        linkedHashMap.get("button2").vw.setLeft((int) (0.85d * i));
        linkedHashMap.get("button2").vw.setWidth((int) ((1.0d * i) - (0.85d * i)));
        linkedHashMap.get("button2").vw.setTop((int) (0.0d * i2));
        linkedHashMap.get("button2").vw.setHeight((int) ((0.1d * i2) - (0.0d * i2)));
    }
}

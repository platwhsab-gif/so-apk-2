package saba.steacher.ir.designerscripts;

import anywheresoftware.b4a.keywords.LayoutBuilder;
import java.util.LinkedHashMap;

/* loaded from: classes.dex */
public class LS_frm3 {
    public static void LS_general(LinkedHashMap<String, LayoutBuilder.ViewWrapperAndAnchor> linkedHashMap, int i, int i2, float f) {
        LayoutBuilder.setScaleRate(0.3d);
        LayoutBuilder.scaleAll(linkedHashMap);
        linkedHashMap.get("listview1").vw.setLeft((int) (0.15d * i));
        linkedHashMap.get("listview1").vw.setWidth((int) ((0.85d * i) - (0.15d * i)));
        linkedHashMap.get("listview1").vw.setTop((int) (0.22d * i2));
        linkedHashMap.get("listview1").vw.setHeight((int) ((0.85d * i2) - (0.22d * i2)));
        linkedHashMap.get("edittext1").vw.setLeft((int) ((0.5d * i) - (linkedHashMap.get("edittext1").vw.getWidth() / 2)));
        linkedHashMap.get("edittext1").vw.setTop((int) ((0.16d * i2) - (linkedHashMap.get("edittext1").vw.getHeight() / 2)));
        linkedHashMap.get("edittext2").vw.setLeft((int) ((0.5d * i) - (linkedHashMap.get("edittext2").vw.getWidth() / 2)));
        linkedHashMap.get("edittext2").vw.setTop((int) ((0.16d * i2) - (linkedHashMap.get("edittext2").vw.getHeight() / 2)));
        linkedHashMap.get("imageview1").vw.setLeft((int) ((0.5d * i) - (linkedHashMap.get("imageview1").vw.getWidth() / 2)));
        linkedHashMap.get("imageview1").vw.setTop((int) ((0.16d * i2) - (linkedHashMap.get("imageview1").vw.getHeight() / 2)));
        linkedHashMap.get("radiobutton1").vw.setLeft((int) ((0.33d * i) - (linkedHashMap.get("radiobutton1").vw.getWidth() / 2)));
        linkedHashMap.get("radiobutton1").vw.setTop((int) ((0.05d * i2) - (linkedHashMap.get("radiobutton1").vw.getHeight() / 2)));
        linkedHashMap.get("radiobutton2").vw.setLeft((int) ((0.66d * i) - (linkedHashMap.get("radiobutton2").vw.getWidth() / 2)));
        linkedHashMap.get("radiobutton2").vw.setTop((int) ((0.05d * i2) - (linkedHashMap.get("radiobutton2").vw.getHeight() / 2)));
        linkedHashMap.get("button1").vw.setLeft((int) (0.0d * i));
        linkedHashMap.get("button1").vw.setWidth((int) ((0.15d * i) - (0.0d * i)));
        linkedHashMap.get("button1").vw.setTop((int) (0.0d * i2));
        linkedHashMap.get("button1").vw.setHeight((int) ((0.1d * i2) - (0.0d * i2)));
        linkedHashMap.get("button2").vw.setLeft((int) (0.85d * i));
        linkedHashMap.get("button2").vw.setWidth((int) ((1.0d * i) - (0.85d * i)));
        linkedHashMap.get("button2").vw.setTop((int) (0.0d * i2));
        linkedHashMap.get("button2").vw.setHeight((int) ((0.1d * i2) - (0.0d * i2)));
    }
}

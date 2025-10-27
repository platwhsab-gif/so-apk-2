package ir.worlds.history.designerscripts;

import anywheresoftware.b4a.keywords.LayoutBuilder;
import java.util.LinkedHashMap;

/* loaded from: classes.dex */
public class LS_menusettings {
    public static void LS_general(LinkedHashMap<String, LayoutBuilder.ViewWrapperAndAnchor> linkedHashMap, int i, int i2, float f) {
        LayoutBuilder.setScaleRate(0.3d);
        LayoutBuilder.scaleAll(linkedHashMap);
        linkedHashMap.get("panelmenu").vw.setLeft(0);
        linkedHashMap.get("panelmenu").vw.setWidth((int) ((i * 1.0d) - 0.0d));
        linkedHashMap.get("panelmenu").vw.setTop(0);
        linkedHashMap.get("panelmenu").vw.setHeight((int) ((i2 * 1.0d) - 0.0d));
        linkedHashMap.get("imageviewp").vw.setLeft((int) ((i * 0.5d) - (linkedHashMap.get("imageviewp").vw.getWidth() / 2)));
        linkedHashMap.get("imageviewp").vw.setTop((int) ((0.15d * i2) - (linkedHashMap.get("imageviewp").vw.getHeight() / 2)));
        linkedHashMap.get("button14").vw.setLeft((int) ((i * 0.5d) - (linkedHashMap.get("button14").vw.getWidth() / 2)));
        linkedHashMap.get("button13").vw.setLeft((int) ((i * 0.5d) - (linkedHashMap.get("button13").vw.getWidth() / 2)));
        linkedHashMap.get("button6").vw.setLeft((int) ((i * 0.5d) - (linkedHashMap.get("button6").vw.getWidth() / 2)));
        linkedHashMap.get("button7").vw.setLeft((int) ((i * 0.5d) - (linkedHashMap.get("button7").vw.getWidth() / 2)));
        linkedHashMap.get("button8").vw.setLeft((int) ((i * 0.5d) - (linkedHashMap.get("button8").vw.getWidth() / 2)));
        linkedHashMap.get("button14").vw.setTop((int) ((0.4d * i2) - (linkedHashMap.get("button14").vw.getHeight() / 2)));
        linkedHashMap.get("button13").vw.setTop((int) ((i2 * 0.5d) - (linkedHashMap.get("button13").vw.getHeight() / 2)));
        linkedHashMap.get("button8").vw.setTop((int) ((0.6d * i2) - (linkedHashMap.get("button8").vw.getHeight() / 2)));
        linkedHashMap.get("button6").vw.setTop((int) ((0.7d * i2) - (linkedHashMap.get("button6").vw.getHeight() / 2)));
        linkedHashMap.get("button7").vw.setTop((int) ((0.8d * i2) - (linkedHashMap.get("button7").vw.getHeight() / 2)));
        linkedHashMap.get("imageviewl").vw.setLeft((int) ((i * 0.5d) - (linkedHashMap.get("imageviewl").vw.getWidth() / 2)));
        linkedHashMap.get("imageviewl").vw.setTop((int) ((0.95d * i2) - (linkedHashMap.get("imageviewl").vw.getHeight() / 2)));
    }
}

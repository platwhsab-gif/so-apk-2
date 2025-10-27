package ir.worlds.history.designerscripts;

import anywheresoftware.b4a.keywords.LayoutBuilder;
import java.util.LinkedHashMap;

/* loaded from: classes.dex */
public class LS_menu {
    public static void LS_general(LinkedHashMap<String, LayoutBuilder.ViewWrapperAndAnchor> linkedHashMap, int i, int i2, float f) {
        LayoutBuilder.setScaleRate(0.3d);
        LayoutBuilder.scaleAll(linkedHashMap);
        linkedHashMap.get("panelmenu").vw.setLeft(0);
        linkedHashMap.get("panelmenu").vw.setWidth((int) ((i * 1.0d) - 0.0d));
        linkedHashMap.get("panelmenu").vw.setTop(0);
        linkedHashMap.get("panelmenu").vw.setHeight((int) ((i2 * 1.0d) - 0.0d));
        linkedHashMap.get("imageviewp").vw.setLeft((int) ((i * 0.5d) - (linkedHashMap.get("imageviewp").vw.getWidth() / 2)));
        linkedHashMap.get("imageviewp").vw.setTop((int) ((0.15d * i2) - (linkedHashMap.get("imageviewp").vw.getHeight() / 2)));
        linkedHashMap.get("button4").vw.setLeft((int) ((i * 0.5d) - (linkedHashMap.get("button4").vw.getWidth() / 2)));
        linkedHashMap.get("button5").vw.setLeft((int) ((i * 0.5d) - (linkedHashMap.get("button5").vw.getWidth() / 2)));
        linkedHashMap.get("button3").vw.setLeft((int) ((i * 0.5d) - (linkedHashMap.get("button3").vw.getWidth() / 2)));
        linkedHashMap.get("button6").vw.setLeft((int) ((i * 0.5d) - (linkedHashMap.get("button6").vw.getWidth() / 2)));
        linkedHashMap.get("button7").vw.setLeft((int) ((i * 0.5d) - (linkedHashMap.get("button7").vw.getWidth() / 2)));
        linkedHashMap.get("button8").vw.setLeft((int) ((i * 0.5d) - (linkedHashMap.get("button8").vw.getWidth() / 2)));
        linkedHashMap.get("button4").vw.setTop((int) ((0.4d * i2) - (linkedHashMap.get("button4").vw.getHeight() / 2)));
        linkedHashMap.get("button5").vw.setTop((int) ((i2 * 0.5d) - (linkedHashMap.get("button5").vw.getHeight() / 2)));
        linkedHashMap.get("button3").vw.setTop((int) ((0.6d * i2) - (linkedHashMap.get("button3").vw.getHeight() / 2)));
        linkedHashMap.get("button6").vw.setTop((int) ((0.8d * i2) - (linkedHashMap.get("button6").vw.getHeight() / 2)));
        linkedHashMap.get("button7").vw.setTop((int) ((0.9d * i2) - (linkedHashMap.get("button7").vw.getHeight() / 2)));
        linkedHashMap.get("button8").vw.setTop((int) ((0.7d * i2) - (linkedHashMap.get("button8").vw.getHeight() / 2)));
        linkedHashMap.get("imageviewl").vw.setLeft((int) ((i * 0.5d) - (linkedHashMap.get("imageviewl").vw.getWidth() / 2)));
        linkedHashMap.get("imageviewl").vw.setTop((int) ((0.95d * i2) - (linkedHashMap.get("imageviewl").vw.getHeight() / 2)));
    }
}

package uk.co.martinpearman.b4a.squareup.picasso;

import anywheresoftware.b4a.AbsObjectWrapper;
import anywheresoftware.b4a.BA;

@BA.ShortName("DefaultTarget")
/* loaded from: classes.dex */
public class DefaultTarget extends AbsObjectWrapper<DefaultTargetImpl> {
    public void Initialize(BA pBA, String EventName, Object Tag) {
        setObject(new DefaultTargetImpl(pBA, EventName, Tag));
    }
}

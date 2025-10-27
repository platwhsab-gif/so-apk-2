package com.maximussoft.showtips;

import android.view.View;
import anywheresoftware.b4a.AbsObjectWrapper;
import anywheresoftware.b4a.BA;
import net.frederico.showtipsview.ShowTipsBuilder;
import net.frederico.showtipsview.ShowTipsViewInterface;

@BA.Version(0.9f)
@BA.ActivityObject
@BA.ShortName("MSShowTipsBuilder")
/* loaded from: classes.dex */
public class BuilderWrapper extends AbsObjectWrapper<ShowTipsBuilder> {
    BA mBA;
    String mEventName;
    ShowTipsViewInterface sti = new ShowTipsViewInterface() { // from class: com.maximussoft.showtips.BuilderWrapper.1
        @Override // net.frederico.showtipsview.ShowTipsViewInterface
        public void gotItClicked() {
            if (BuilderWrapper.this.mBA.subExists((String.valueOf(BuilderWrapper.this.mEventName) + "_click").toLowerCase(BA.cul))) {
                BuilderWrapper.this.mBA.raiseEvent(null, (String.valueOf(BuilderWrapper.this.mEventName) + "_click").toLowerCase(BA.cul), null);
            }
        }
    };

    public void Initialize(BA ba, String EventName) {
        setObject(new ShowTipsBuilder(ba.activity));
        getObject().setCallback(this.sti);
        this.mEventName = EventName.toLowerCase(BA.cul);
        this.mBA = ba;
    }

    public BuilderWrapper setTarget(View v) {
        getObject().setTarget(v);
        return this;
    }

    public BuilderWrapper setTarget2(View v, int x, int y, int radius) {
        getObject().setTarget2(v, x, y, radius);
        return this;
    }

    public BuilderWrapper build() {
        return this;
    }

    public void show() {
        getObject().build().show(this.mBA.activity);
    }

    public BuilderWrapper setTitle(String text) {
        getObject().setTitle(text);
        return this;
    }

    public BuilderWrapper setDescription(String text) {
        getObject().setDescription(text);
        return this;
    }

    public BuilderWrapper displayOneTime(int showtipId) {
        getObject().displayOneTime(showtipId);
        return this;
    }

    public BuilderWrapper setDelay(int delay) {
        getObject().setDelay(delay);
        return this;
    }

    public BuilderWrapper setTitleColor(int color) {
        getObject().setTitleColor(color);
        return this;
    }

    public BuilderWrapper setDescriptionColor(int color) {
        getObject().setDescriptionColor(color);
        return this;
    }

    public BuilderWrapper setBackgroundColor(int color) {
        getObject().setBackgroundColor(color);
        return this;
    }

    public BuilderWrapper setCircleColor(int color) {
        getObject().setCircleColor(color);
        return this;
    }

    public BuilderWrapper setButtonText(String text) {
        getObject().setButtonText(text);
        return this;
    }
}

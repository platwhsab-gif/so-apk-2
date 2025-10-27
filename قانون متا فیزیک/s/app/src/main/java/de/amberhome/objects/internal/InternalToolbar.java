package de.amberhome.objects.internal;

import android.content.Context;
import android.support.annotation.Nullable;
import android.support.v7.widget.Toolbar;
import android.util.AttributeSet;

/* loaded from: classes.dex */
public class InternalToolbar extends Toolbar {
    String EventName;

    public String getEventName() {
        return this.EventName;
    }

    public void setEventName(String eventName) {
        this.EventName = eventName;
    }

    public InternalToolbar(Context context) {
        super(context);
    }

    public InternalToolbar(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
    }

    public InternalToolbar(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }
}

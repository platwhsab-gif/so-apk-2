package anywheresoftware.b4a.objects;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import anywheresoftware.b4a.AbsObjectWrapper;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.keywords.Common;

@BA.ShortName("Notification")
/* loaded from: classes.dex */
public class NotificationWrapper extends AbsObjectWrapper<Notification> {
    private static int pendingId = 1;

    public void Initialize() {
        setObject(new Notification());
        getObject().defaults |= -1;
    }

    public void setVibrate(boolean v) {
        setValue(v, 2);
    }

    public void setSound(boolean v) {
        setValue(v, 1);
    }

    public void setLight(boolean v) {
        setValue(v, 4);
    }

    private void setValue(boolean v, int Default) {
        if (v) {
            getObject().defaults |= Default;
        } else {
            getObject().defaults &= Default ^ (-1);
        }
    }

    public void setAutoCancel(boolean v) {
        setFlag(v, 16);
    }

    public void setInsistent(boolean v) {
        setFlag(v, 4);
    }

    public void setOnGoingEvent(boolean v) {
        setFlag(v, 2);
    }

    public int getNumber() {
        return getObject().number;
    }

    public void setNumber(int v) {
        getObject().number = v;
    }

    private void setFlag(boolean v, int Flag) {
        if (v) {
            getObject().flags |= Flag;
        } else {
            getObject().flags &= Flag ^ (-1);
        }
    }

    public void setIcon(String s) {
        getObject().icon = BA.applicationContext.getResources().getIdentifier(s, "drawable", BA.packageName);
    }

    public void SetInfo(BA ba, String Title, String Body, Object Activity) throws ClassNotFoundException {
        SetInfo2(ba, Title, Body, null, Activity);
    }

    public void SetInfo2(BA ba, String Title, String Body, String Tag, Object Activity) throws ClassNotFoundException {
        int i;
        getObject().when = System.currentTimeMillis();
        Intent i2 = Common.getComponentIntent(ba, Activity);
        i2.addFlags(268435456);
        i2.addFlags(131072);
        if (Tag != null) {
            i2.putExtra("Notification_Tag", Tag);
        }
        Context context = ba.context;
        if (Tag == null) {
            i = 0;
        } else {
            i = pendingId;
            pendingId = i + 1;
        }
        PendingIntent pi = PendingIntent.getActivity(context, i, i2, 134217728);
        getObject().setLatestEventInfo(ba.context, Title, Body, pi);
    }

    public void Notify(int Id) {
        NotificationManager nm = (NotificationManager) BA.applicationContext.getSystemService("notification");
        nm.notify(Id, getObject());
    }

    public void Cancel(int Id) {
        NotificationManager nm = (NotificationManager) BA.applicationContext.getSystemService("notification");
        nm.cancel(Id);
    }
}

package anywheresoftware.b4a.objects;

import android.content.ComponentName;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import anywheresoftware.b4a.AbsObjectWrapper;
import anywheresoftware.b4a.BA;
import java.io.Serializable;
import java.net.URISyntaxException;

@BA.ShortName("Intent")
/* loaded from: classes.dex */
public class IntentWrapper extends AbsObjectWrapper<Intent> {
    public static final String ACTION_APPWIDGET_UPDATE = "android.appwidget.action.APPWIDGET_UPDATE";
    public static final String ACTION_CALL = "android.intent.action.CALL";
    public static final String ACTION_EDIT = "android.intent.action.EDIT";
    public static final String ACTION_MAIN = "android.intent.action.MAIN";
    public static final String ACTION_PICK = "android.intent.action.PICK";
    public static final String ACTION_SEND = "android.intent.action.SEND";
    public static final String ACTION_VIEW = "android.intent.action.VIEW";

    public void Initialize(String Action, String Uri) {
        Intent i = new Intent(Action, Uri.length() > 0 ? Uri.parse(Uri) : null);
        setObject(i);
    }

    public void Initialize2(String Uri, int Flags) throws URISyntaxException {
        setObject(Intent.parseUri(Uri, Flags));
    }

    public String getAction() {
        return getObject().getAction() == null ? "" : getObject().getAction();
    }

    public void setAction(String v) {
        getObject().setAction(v);
    }

    public void SetType(String Type) {
        getObject().setDataAndType(getObject().getData(), Type);
    }

    public int getFlags() {
        return getObject().getFlags();
    }

    public void setFlags(int flags) {
        getObject().setFlags(flags);
    }

    public void AddCategory(String Category) {
        getObject().addCategory(Category);
    }

    public String GetData() {
        return getObject().getDataString();
    }

    public void PutExtra(String Name, Object Value) {
        Intent i = getObject();
        if (Value instanceof Serializable) {
            i.putExtra(Name, (Serializable) Value);
        } else if (Value instanceof Parcelable) {
            i.putExtra(Name, (Parcelable) Value);
        }
    }

    public Object GetExtra(String Name) {
        return getObject().getSerializableExtra(Name);
    }

    public boolean HasExtra(String Name) {
        return getObject().hasExtra(Name);
    }

    public String ExtrasToString() {
        if (!IsInitialized()) {
            return "not initialized";
        }
        Bundle b = getObject().getExtras();
        if (b == null) {
            return "no extras";
        }
        b.size();
        return b.toString();
    }

    public void WrapAsIntentChooser(String Title) {
        Intent i = Intent.createChooser(getObject(), Title);
        setObject(i);
    }

    public void SetComponent(String Component) {
        getObject().setComponent(ComponentName.unflattenFromString(Component));
    }
}

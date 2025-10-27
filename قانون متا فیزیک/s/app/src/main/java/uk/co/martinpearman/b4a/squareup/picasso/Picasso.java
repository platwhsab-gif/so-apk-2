package uk.co.martinpearman.b4a.squareup.picasso;

import android.widget.ImageView;
import anywheresoftware.b4a.AbsObjectWrapper;
import anywheresoftware.b4a.BA;
import com.squareup.picasso.Target;
import java.io.File;

@BA.Version(1.0f)
@BA.Author("Martin Pearman")
@BA.ShortName("Picasso")
/* loaded from: classes.dex */
public class Picasso extends AbsObjectWrapper<com.squareup.picasso.Picasso> {
    public static void LIBRARY_DOC() {
    }

    public void CancelRequest(ImageView ImageView1) {
        getObject().cancelRequest(ImageView1);
    }

    public void CancelRequest2(Target Target1) {
        getObject().cancelRequest(Target1);
    }

    public boolean IsDebugging() {
        return getObject().isDebugging();
    }

    public void Initialize(BA pBA) {
        setObject(com.squareup.picasso.Picasso.with(pBA.context));
    }

    public RequestBuilder LoadFile(String FilePath) {
        return new RequestBuilder(getObject().load(new File(FilePath)));
    }

    public RequestBuilder LoadResource(String ResourceName) {
        return new RequestBuilder(getObject().load(BA.applicationContext.getResources().getIdentifier(ResourceName, "drawable", BA.packageName)));
    }

    public RequestBuilder LoadUrl(String Url) {
        return new RequestBuilder(getObject().load(Url));
    }

    public void SetDebugging(boolean Debugging) {
        getObject().setDebugging(Debugging);
    }
}

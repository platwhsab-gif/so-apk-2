package wrap;

import anywheresoftware.b4a.BA;
import qiu.niorgai.StatusBarCompat;

@BA.ActivityObject
@BA.Version(1.0f)
@BA.Author("Sadeq_Nameni")
@BA.ShortName("StatusBarCompat")
/* loaded from: classes.dex */
public class Wrap {
    private BA ba;
    StatusBarCompat cv;

    public void Initialize(BA ba) {
        _initialize(ba, null);
    }

    @BA.Hide
    public void _initialize(BA ba, Object obj) {
        this.ba = ba;
        this.cv = new StatusBarCompat();
    }

    public void setStatusBarColor(int i) {
        this.cv.setStatusBarColor(this.ba.activity, i);
    }

    public void TranslucentStatusBar() {
        this.cv.translucentStatusBar(this.ba.activity);
    }
}

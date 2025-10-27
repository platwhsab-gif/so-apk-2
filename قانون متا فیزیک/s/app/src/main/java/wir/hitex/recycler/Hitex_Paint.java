package wir.hitex.recycler;

import android.annotation.TargetApi;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import anywheresoftware.b4a.AbsObjectWrapper;
import anywheresoftware.b4a.BA;

@TargetApi(11)
@BA.ShortName("Hitex_Paint")
/* loaded from: classes.dex */
public class Hitex_Paint extends AbsObjectWrapper<Paint> {
    public void Initialize() {
        setObject(new Paint());
    }

    public void SetStrokeWidth(float f) {
        getObject().setStrokeWidth(f);
    }

    public void SetPathEffect(float[] fArr, float f) {
        getObject().setPathEffect(new DashPathEffect(fArr, f));
    }

    public void SetAntiAlias(boolean z) {
        getObject().setAntiAlias(z);
    }

    public void SetColor(int i) {
        getObject().setColor(i);
    }

    public void SetXfermode(String str) {
        switch (str) {
            case "LIGHTEN":
                getObject().setXfermode(new PorterDuffXfermode(PorterDuff.Mode.LIGHTEN));
                break;
            case "ADD":
                getObject().setXfermode(new PorterDuffXfermode(PorterDuff.Mode.ADD));
                break;
            case "CLEAR":
                getObject().setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                break;
            case "DARKEN":
                getObject().setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DARKEN));
                break;
            case "OVERLAY":
                getObject().setXfermode(new PorterDuffXfermode(PorterDuff.Mode.OVERLAY));
                break;
            case "MULTIPLY":
                getObject().setXfermode(new PorterDuffXfermode(PorterDuff.Mode.MULTIPLY));
                break;
            case "SCREEN":
                getObject().setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SCREEN));
                break;
        }
    }

    public void SetAlpha(int i) {
        getObject().setAlpha(i);
    }

    public void Reset() {
        getObject().reset();
    }
}

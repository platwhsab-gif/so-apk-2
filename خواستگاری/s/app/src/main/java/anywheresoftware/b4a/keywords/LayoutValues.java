package anywheresoftware.b4a.keywords;

import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.ConnectorUtils;
import java.io.DataInputStream;
import java.io.IOException;

@BA.ShortName("LayoutValues")
/* loaded from: classes.dex */
public class LayoutValues {
    public int Height;
    public float Scale;
    public int Width;

    public double getApproximateScreenSize() {
        return Math.sqrt(Math.pow(this.Width / this.Scale, 2.0d) + Math.pow(this.Height / this.Scale, 2.0d)) / 160.0d;
    }

    @BA.Hide
    public static LayoutValues readFromStream(DataInputStream din) throws IOException {
        LayoutValues lv = new LayoutValues();
        lv.Scale = Float.intBitsToFloat(ConnectorUtils.readInt(din));
        lv.Width = ConnectorUtils.readInt(din);
        lv.Height = ConnectorUtils.readInt(din);
        return lv;
    }

    @BA.Hide
    public float calcDistance(LayoutValues device) {
        float fixedScale = device.Scale / this.Scale;
        float w = this.Width * fixedScale;
        float h = this.Height * fixedScale;
        if (w > device.Width * 1.2d || h > device.Height * 1.2d) {
            return Float.MAX_VALUE;
        }
        if (w > device.Width) {
            w += 50.0f;
        }
        if (h > device.Height) {
            h += 50.0f;
        }
        float sameOrientation = Math.signum(w - h) == Math.signum((float) (device.Width - device.Height)) ? 0 : 100;
        return Math.abs(w - device.Width) + Math.abs(h - device.Height) + (100.0f * Math.abs(this.Scale - device.Scale)) + sameOrientation;
    }

    public String toString() {
        return this.Width + " x " + this.Height + ", scale = " + this.Scale + " (" + ((int) (this.Scale * 160.0f)) + " dpi)";
    }
}

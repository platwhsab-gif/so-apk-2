package ir.worlds.history;

import android.widget.TextView;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.keywords.Common;
import anywheresoftware.b4a.objects.LabelWrapper;
import anywheresoftware.b4a.objects.StringUtils;

/* loaded from: classes.dex */
public class changefontbylabelsize {
    private static changefontbylabelsize mostCurrent = new changefontbylabelsize();
    public Common __c = null;
    public main _main = null;
    public home _home = null;
    public aboutus _aboutus = null;
    public content _content = null;
    public contactus _contactus = null;
    public settings _settings = null;
    public page _page = null;
    public starter _starter = null;

    public static Object getObject() {
        throw new RuntimeException("Code module does not support this method.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String _fittolabelsize(BA ba, LabelWrapper labelWrapper) throws Exception {
        StringUtils stringUtils = new StringUtils();
        if (!labelWrapper.getText().equals("")) {
            int i = 1;
            while (true) {
                int i2 = i;
                if (i2 <= 1000) {
                    labelWrapper.setTextSize(i2);
                    if (stringUtils.MeasureMultilineTextHeight((TextView) labelWrapper.getObject(), labelWrapper.getText()) != labelWrapper.getHeight()) {
                        if (stringUtils.MeasureMultilineTextHeight((TextView) labelWrapper.getObject(), labelWrapper.getText()) <= labelWrapper.getHeight()) {
                            i = i2 + 0 + 1;
                        } else {
                            labelWrapper.setTextSize(i2 - 1);
                            return "";
                        }
                    } else {
                        return "";
                    }
                } else {
                    return "";
                }
            }
        } else {
            return "";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String _minimomfontlabel(BA ba, LabelWrapper labelWrapper, int i) throws Exception {
        StringUtils stringUtils = new StringUtils();
        if (!labelWrapper.getText().equals("")) {
            for (int i2 = 1; i2 <= i; i2 = i2 + 0 + 1) {
                labelWrapper.setTextSize(i2);
                if (stringUtils.MeasureMultilineTextHeight((TextView) labelWrapper.getObject(), labelWrapper.getText()) != labelWrapper.getHeight()) {
                    if (stringUtils.MeasureMultilineTextHeight((TextView) labelWrapper.getObject(), labelWrapper.getText()) > labelWrapper.getHeight()) {
                        labelWrapper.setTextSize(i2 - 1);
                        return "";
                    }
                } else {
                    return "";
                }
            }
            return "";
        }
        return "";
    }

    public static String _process_globals() throws Exception {
        return "";
    }
}

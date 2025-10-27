package com.madelephantstudios.MESShareLibrary;

import android.content.Intent;
import android.net.Uri;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.objects.IntentWrapper;

@BA.ActivityObject
@BA.Version(1.2f)
@BA.Author("SSG")
@BA.ShortName("MESShareLibrary")
/* loaded from: classes.dex */
public class MESShareLibrary {
    public void sharebinary(BA ba, String p_path, String p_type, String p_msg, String p_textval, String p_title) {
        Intent sharingIntent = new Intent(IntentWrapper.ACTION_SEND);
        sharingIntent.setType(p_type);
        if (p_path.trim().length() > 0) {
            Uri lUri = Uri.parse(p_path);
            sharingIntent.putExtra("android.intent.extra.STREAM", lUri);
        }
        sharingIntent.putExtra("android.intent.extra.TEXT", p_textval);
        sharingIntent.putExtra("android.intent.extra.TITLE", p_title);
        ba.activity.startActivity(Intent.createChooser(sharingIntent, p_msg));
    }
}

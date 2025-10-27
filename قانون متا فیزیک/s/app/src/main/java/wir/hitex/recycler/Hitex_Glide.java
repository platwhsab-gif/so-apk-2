package wir.hitex.recycler;

import android.view.View;
import anywheresoftware.b4a.BA;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import ir.glide.Hi_DrawableTypeRequest;
import java.io.IOException;

@BA.ActivityObject
@BA.ShortName("Hitex_Glide")
/* loaded from: classes.dex */
public class Hitex_Glide {
    public Hi_DrawableTypeRequest Load(BA ba, String str, String str2) throws IOException {
        return new Hi_DrawableTypeRequest(Glide.with(ba.context).load(Hitex_Utils.getRealPath(str, str2)));
    }

    public Hi_DrawableTypeRequest Load2(BA ba, Object obj) throws IOException {
        return new Hi_DrawableTypeRequest(Glide.with(ba.context).load((RequestManager) Hitex_Utils.getRealPath(obj)));
    }

    public void ClearDiskCache(final BA ba) {
        new Thread(new Runnable() { // from class: wir.hitex.recycler.Hitex_Glide.1
            @Override // java.lang.Runnable
            public void run() {
                Glide.get(ba.context).clearDiskCache();
            }
        }).start();
    }

    public void ClearMemory(final BA ba) {
        ba.activity.runOnUiThread(new Runnable() { // from class: wir.hitex.recycler.Hitex_Glide.2
            @Override // java.lang.Runnable
            public void run() {
                Glide.get(ba.context).clearMemory();
            }
        });
    }

    public String GetPhotoCacheDir(BA ba) {
        return Glide.getPhotoCacheDir(ba.context).getPath();
    }

    public void Clear(View view) {
        Glide.clear(view);
    }
}

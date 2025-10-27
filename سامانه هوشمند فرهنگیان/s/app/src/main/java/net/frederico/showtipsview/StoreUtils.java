package net.frederico.showtipsview;

import android.content.Context;
import android.content.SharedPreferences;

/* loaded from: classes.dex */
public class StoreUtils {
    private Context context;

    public StoreUtils(Context context) {
        this.context = context;
    }

    boolean hasShown(int id) {
        return this.context.getSharedPreferences("showtips", 0).getBoolean("id" + id, false);
    }

    void storeShownId(int id) {
        SharedPreferences internal = this.context.getSharedPreferences("showtips", 0);
        internal.edit().putBoolean("id" + id, true).apply();
    }
}

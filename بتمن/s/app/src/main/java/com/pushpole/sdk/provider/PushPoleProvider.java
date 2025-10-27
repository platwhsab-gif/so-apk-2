package com.pushpole.sdk.provider;

import android.content.Context;
import android.util.Log;
import androidx.core.content.FileProvider;
import com.pushpole.sdk.internal.log.a;
import com.pushpole.sdk.internal.log.f;
import com.pushpole.sdk.internal.log.g;
import y3.b;

/* loaded from: classes.dex */
public class PushPoleProvider extends FileProvider {
    @Override // androidx.core.content.FileProvider, android.content.ContentProvider
    public boolean onCreate() {
        super.onCreate();
        try {
            Context context = getContext();
            if (context != null) {
                a.f(context.getApplicationContext());
                String strD = b.e(context).d("user_sentry_report_dsn", "");
                if (strD != null && !strD.isEmpty()) {
                    g.e(context, strD);
                }
            }
        } catch (Exception e8) {
            f.t("Error occurred in PushPoleProvider", e8);
            Log.e("PushPole", "Error occurred in PushPoleProvider", e8);
        }
        return true;
    }
}

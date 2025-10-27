package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;

@zzadh
/* loaded from: classes.dex */
public final class zzadv {
    /* JADX INFO: Access modifiers changed from: private */
    public static boolean a(Context context, boolean z8) {
        if (!z8) {
            return true;
        }
        int iC = DynamiteModule.c(context, ModuleDescriptor.MODULE_ID);
        return iC != 0 && iC <= DynamiteModule.a(context, ModuleDescriptor.MODULE_ID);
    }
}

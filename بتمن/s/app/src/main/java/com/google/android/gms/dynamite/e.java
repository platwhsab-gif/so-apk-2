package com.google.android.gms.dynamite;

import android.content.Context;
import com.google.android.gms.dynamite.DynamiteModule;

/* loaded from: classes.dex */
final class e implements DynamiteModule.VersionPolicy {
    e() {
    }

    @Override // com.google.android.gms.dynamite.DynamiteModule.VersionPolicy
    public final DynamiteModule.VersionPolicy.SelectionResult a(Context context, String str, DynamiteModule.VersionPolicy.IVersions iVersions) throws DynamiteModule.LoadingException {
        DynamiteModule.VersionPolicy.SelectionResult selectionResult = new DynamiteModule.VersionPolicy.SelectionResult();
        int iA = iVersions.a(context, str, true);
        selectionResult.f6319b = iA;
        if (iA != 0) {
            selectionResult.f6320c = 1;
        } else {
            int iB = iVersions.b(context, str);
            selectionResult.f6318a = iB;
            if (iB != 0) {
                selectionResult.f6320c = -1;
            }
        }
        return selectionResult;
    }
}

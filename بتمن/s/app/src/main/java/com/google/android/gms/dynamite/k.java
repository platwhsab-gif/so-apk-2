package com.google.android.gms.dynamite;

import android.content.Context;
import com.google.android.gms.dynamite.DynamiteModule;

/* loaded from: classes.dex */
final class k implements DynamiteModule.VersionPolicy {
    k() {
    }

    @Override // com.google.android.gms.dynamite.DynamiteModule.VersionPolicy
    public final DynamiteModule.VersionPolicy.SelectionResult a(Context context, String str, DynamiteModule.VersionPolicy.IVersions iVersions) throws DynamiteModule.LoadingException {
        DynamiteModule.VersionPolicy.SelectionResult selectionResult = new DynamiteModule.VersionPolicy.SelectionResult();
        int iB = iVersions.b(context, str);
        selectionResult.f6318a = iB;
        int i8 = 0;
        int iA = iB != 0 ? iVersions.a(context, str, false) : iVersions.a(context, str, true);
        selectionResult.f6319b = iA;
        int i9 = selectionResult.f6318a;
        if (i9 == 0) {
            if (iA == 0) {
                selectionResult.f6320c = 0;
            }
            return selectionResult;
        }
        i8 = i9;
        if (iA >= i8) {
            selectionResult.f6320c = 1;
        } else {
            selectionResult.f6320c = -1;
        }
        return selectionResult;
    }
}

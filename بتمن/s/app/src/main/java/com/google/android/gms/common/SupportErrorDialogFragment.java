package com.google.android.gms.common;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import com.google.android.gms.common.internal.Preconditions;

/* loaded from: classes.dex */
public class SupportErrorDialogFragment extends androidx.fragment.app.c {

    /* renamed from: x0, reason: collision with root package name */
    private Dialog f5501x0;

    /* renamed from: y0, reason: collision with root package name */
    private DialogInterface.OnCancelListener f5502y0;

    /* renamed from: z0, reason: collision with root package name */
    private Dialog f5503z0;

    public static SupportErrorDialogFragment i2(Dialog dialog, DialogInterface.OnCancelListener onCancelListener) {
        SupportErrorDialogFragment supportErrorDialogFragment = new SupportErrorDialogFragment();
        Dialog dialog2 = (Dialog) Preconditions.l(dialog, "Cannot display null dialog");
        dialog2.setOnCancelListener(null);
        dialog2.setOnDismissListener(null);
        supportErrorDialogFragment.f5501x0 = dialog2;
        if (onCancelListener != null) {
            supportErrorDialogFragment.f5502y0 = onCancelListener;
        }
        return supportErrorDialogFragment;
    }

    @Override // androidx.fragment.app.c
    public Dialog b2(Bundle bundle) {
        Dialog dialog = this.f5501x0;
        if (dialog != null) {
            return dialog;
        }
        f2(false);
        if (this.f5503z0 == null) {
            this.f5503z0 = new AlertDialog.Builder((Context) Preconditions.k(r())).create();
        }
        return this.f5503z0;
    }

    @Override // androidx.fragment.app.c
    public void h2(FragmentManager fragmentManager, String str) {
        super.h2(fragmentManager, str);
    }

    @Override // androidx.fragment.app.c, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        DialogInterface.OnCancelListener onCancelListener = this.f5502y0;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }
}

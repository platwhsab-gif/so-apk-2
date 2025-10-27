package ir.tapsell.sdk.nativeads;

import android.app.Dialog;
import android.app.DialogFragment;
import android.os.Bundle;
import ir.tapsell.sdk.models.suggestions.NativeVideoAdSuggestion;

/* loaded from: classes.dex */
public class c extends DialogFragment {

    /* renamed from: g, reason: collision with root package name */
    private b f13364g;

    /* renamed from: h, reason: collision with root package name */
    private NativeVideoAdSuggestion f13365h;

    public c() {
        setRetainInstance(true);
    }

    public static c a(NativeVideoAdSuggestion nativeVideoAdSuggestion) {
        c cVar = new c();
        cVar.b(nativeVideoAdSuggestion);
        return cVar;
    }

    public void b(NativeVideoAdSuggestion nativeVideoAdSuggestion) {
        this.f13365h = nativeVideoAdSuggestion;
    }

    @Override // android.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        if (this.f13365h == null) {
            dismiss();
        }
        b bVar = new b(getActivity(), this.f13365h);
        this.f13364g = bVar;
        return bVar;
    }

    @Override // android.app.DialogFragment, android.app.Fragment
    public void onDestroyView() {
        Dialog dialog = getDialog();
        if (dialog != null && getRetainInstance()) {
            dialog.setDismissMessage(null);
        }
        super.onDestroyView();
    }

    @Override // android.app.Fragment
    public void onPause() {
        super.onPause();
        this.f13364g.h();
    }

    @Override // android.app.Fragment
    public void onResume() {
        super.onResume();
        this.f13364g.k();
    }
}

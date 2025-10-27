package com.google.android.gms.ads;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.RemoteException;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.common.annotation.KeepForSdkWithMembers;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.ads.zzaap;
import com.google.android.gms.internal.ads.zzane;
import com.google.android.gms.internal.ads.zzkb;

@KeepForSdkWithMembers
/* loaded from: classes.dex */
public class AdActivity extends Activity {

    /* renamed from: g, reason: collision with root package name */
    private zzaap f4880g;

    private final void a() {
        zzaap zzaapVar = this.f4880g;
        if (zzaapVar != null) {
            try {
                zzaapVar.U1();
            } catch (RemoteException e8) {
                zzane.g("#007 Could not call remote method.", e8);
            }
        }
    }

    @Override // android.app.Activity
    protected void onActivityResult(int i8, int i9, Intent intent) {
        try {
            this.f4880g.w(i8, i9, intent);
        } catch (Exception e8) {
            zzane.g("#007 Could not call remote method.", e8);
        }
        super.onActivityResult(i8, i9, intent);
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        boolean zE4 = true;
        try {
            zzaap zzaapVar = this.f4880g;
            if (zzaapVar != null) {
                zE4 = zzaapVar.E4();
            }
        } catch (RemoteException e8) {
            zzane.g("#007 Could not call remote method.", e8);
        }
        if (zE4) {
            super.onBackPressed();
        }
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        try {
            this.f4880g.W1(ObjectWrapper.Z(configuration));
        } catch (RemoteException e8) {
            zzane.g("#007 Could not call remote method.", e8);
        }
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        zzaap zzaapVarE = zzkb.c().e(this);
        this.f4880g = zzaapVarE;
        if (zzaapVarE == null) {
            e = null;
        } else {
            try {
                zzaapVarE.d7(bundle);
                return;
            } catch (RemoteException e8) {
                e = e8;
            }
        }
        zzane.g("#007 Could not call remote method.", e);
        finish();
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        try {
            zzaap zzaapVar = this.f4880g;
            if (zzaapVar != null) {
                zzaapVar.onDestroy();
            }
        } catch (RemoteException e8) {
            zzane.g("#007 Could not call remote method.", e8);
        }
        super.onDestroy();
    }

    @Override // android.app.Activity
    protected void onPause() {
        try {
            zzaap zzaapVar = this.f4880g;
            if (zzaapVar != null) {
                zzaapVar.onPause();
            }
        } catch (RemoteException e8) {
            zzane.g("#007 Could not call remote method.", e8);
            finish();
        }
        super.onPause();
    }

    @Override // android.app.Activity
    protected void onRestart() {
        super.onRestart();
        try {
            zzaap zzaapVar = this.f4880g;
            if (zzaapVar != null) {
                zzaapVar.J5();
            }
        } catch (RemoteException e8) {
            zzane.g("#007 Could not call remote method.", e8);
            finish();
        }
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        try {
            zzaap zzaapVar = this.f4880g;
            if (zzaapVar != null) {
                zzaapVar.onResume();
            }
        } catch (RemoteException e8) {
            zzane.g("#007 Could not call remote method.", e8);
            finish();
        }
    }

    @Override // android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        try {
            zzaap zzaapVar = this.f4880g;
            if (zzaapVar != null) {
                zzaapVar.H(bundle);
            }
        } catch (RemoteException e8) {
            zzane.g("#007 Could not call remote method.", e8);
            finish();
        }
        super.onSaveInstanceState(bundle);
    }

    @Override // android.app.Activity
    protected void onStart() {
        super.onStart();
        try {
            zzaap zzaapVar = this.f4880g;
            if (zzaapVar != null) {
                zzaapVar.onStart();
            }
        } catch (RemoteException e8) {
            zzane.g("#007 Could not call remote method.", e8);
            finish();
        }
    }

    @Override // android.app.Activity
    protected void onStop() {
        try {
            zzaap zzaapVar = this.f4880g;
            if (zzaapVar != null) {
                zzaapVar.Q();
            }
        } catch (RemoteException e8) {
            zzane.g("#007 Could not call remote method.", e8);
            finish();
        }
        super.onStop();
    }

    @Override // android.app.Activity
    public void setContentView(int i8) {
        super.setContentView(i8);
        a();
    }

    @Override // android.app.Activity
    public void setContentView(View view) {
        super.setContentView(view);
        a();
    }

    @Override // android.app.Activity
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        super.setContentView(view, layoutParams);
        a();
    }
}

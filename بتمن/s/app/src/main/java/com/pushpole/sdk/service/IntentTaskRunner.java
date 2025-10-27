package com.pushpole.sdk.service;

import android.app.IntentService;
import android.content.Intent;
import b4.b;
import b4.e;
import com.pushpole.sdk.Constants;
import com.pushpole.sdk.internal.log.a;
import com.pushpole.sdk.internal.log.f;
import f4.c;
import g4.j;

/* loaded from: classes.dex */
public class IntentTaskRunner extends IntentService {
    public IntentTaskRunner() {
        super("PushPoleIntentService");
    }

    @Override // android.app.IntentService
    protected void onHandleIntent(Intent intent) {
        b cVar;
        f.b(this);
        a.f(this);
        if (intent != null) {
            try {
                String action = intent.getAction();
                if (!Constants.a("v\u0082A\u0085\u0082\u0081t\u0086{A\u0083\u0088\u0086{xAehargTf^").equals(action)) {
                    if (Constants.a("v\u0082\u0080Az\u0082\u0082z\u007fxAt\u0081w\u0085\u0082|wAvEw\u0080A|\u0081\u0087x\u0081\u0087AeXZ\\fgeTg\\ba").equals(action) || !Constants.a("v\u0082\u0080Az\u0082\u0082z\u007fxAt\u0081w\u0085\u0082|wAvEw\u0080A|\u0081\u0087x\u0081\u0087AeXVX\\iX").equals(action)) {
                        return;
                    }
                    f.t("Action GCM_RECEIVE received, this should not happen", new Object[0]);
                    return;
                }
                e eVarE = e.e(this);
                String stringExtra = intent.getStringExtra(Constants.a("\u0087t\u0086~r\u0087\u008c\u0083x"));
                String stringExtra2 = intent.getStringExtra(Constants.a("\u0087t\u0086~r|w"));
                j jVarD = null;
                if (stringExtra2 != null) {
                    cVar = eVarE.f2950a.get(stringExtra2);
                    if (cVar == null) {
                        return;
                    }
                } else {
                    cVar = (stringExtra == null || !stringExtra.contains(c.class.getName())) ? null : new c();
                }
                String stringExtra3 = intent.getStringExtra(Constants.a("\u0087t\u0086~rwt\u0087t"));
                if (stringExtra3 != null) {
                    try {
                        jVarD = j.d(stringExtra3);
                    } catch (g4.a e8) {
                        f.t("Error parsing task json data from intent", e8);
                    }
                }
                try {
                    cVar.a(eVarE.f2952c, jVarD);
                } catch (Throwable th) {
                    f.t("Error in running a task", th);
                    th.printStackTrace();
                }
            } catch (Throwable th2) {
                f.t("Error in executing onHandleIntent of IntentTaskRunner ", th2, new com.pushpole.sdk.internal.log.c("Action", "Action is : " + intent.getAction()));
            }
        }
    }
}

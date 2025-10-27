package com.pushpole.sdk.service;

import android.app.IntentService;
import android.content.Intent;
import android.os.IBinder;
import com.google.android.gms.location.ActivityRecognitionResult;
import com.google.android.gms.location.DetectedActivity;
import com.pushpole.sdk.Constants;
import g4.d;
import g4.j;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import w3.c;
import y3.b;

/* loaded from: classes.dex */
public class PushPoleActivityService extends IntentService {

    final class a implements Comparator<DetectedActivity> {
        a() {
        }

        @Override // java.util.Comparator
        public final /* synthetic */ int compare(DetectedActivity detectedActivity, DetectedActivity detectedActivity2) {
            DetectedActivity detectedActivity3 = detectedActivity;
            DetectedActivity detectedActivity4 = detectedActivity2;
            int iCompareTo = Integer.valueOf(detectedActivity4.r()).compareTo(Integer.valueOf(detectedActivity3.r()));
            return iCompareTo == 0 ? Integer.valueOf(detectedActivity3.t()).compareTo(Integer.valueOf(detectedActivity4.t())) : iCompareTo;
        }
    }

    public PushPoleActivityService() {
        super("PushPoleActivityService");
    }

    private static String a(int i8) {
        return i8 != 0 ? i8 != 1 ? i8 != 2 ? i8 != 3 ? i8 != 5 ? i8 != 7 ? i8 != 8 ? "unknown" : "running" : "walking" : "tilt" : "still" : "foot" : "bicycle" : "vehicle";
    }

    @Override // android.app.IntentService, android.app.Service
    public IBinder onBind(Intent intent) {
        return super.onBind(intent);
    }

    @Override // android.app.IntentService
    protected void onHandleIntent(Intent intent) {
        DetectedActivity detectedActivityT;
        try {
            if (ActivityRecognitionResult.C(intent)) {
                boolean booleanExtra = intent.getBooleanExtra(Constants.a("\u0086x\u0081wT\u007f\u007f"), false);
                ActivityRecognitionResult activityRecognitionResultR = ActivityRecognitionResult.r(intent);
                List<DetectedActivity> listU = activityRecognitionResultR.u();
                if (booleanExtra) {
                    long jY = activityRecognitionResultR.y();
                    d dVar = new d();
                    for (DetectedActivity detectedActivity : listU) {
                        j jVar = new j();
                        jVar.n(Constants.a("v\u0082\u0081y"), detectedActivity.r());
                        jVar.put(Constants.a("\u0088\u0086x\u0085r\u0086\u0087t\u0087\u0088\u0086"), a(detectedActivity.t()));
                        jVar.j(Constants.a("\u0087|\u0080x"), jY);
                        dVar.add(jVar);
                    }
                    c.a(getApplicationContext()).c(Constants.a("\u0087J"), dVar);
                    return;
                }
                if (activityRecognitionResultR.t().t() != 4) {
                    detectedActivityT = activityRecognitionResultR.t();
                } else {
                    Collections.sort(listU, new a());
                    detectedActivityT = listU.size() > 1 ? listU.get(1) : listU.get(0);
                }
                b.e(getApplicationContext()).k(Constants.a("\u0080\u0082\u0086\u0087r\u0083\u0085\u0082ur\u0088\u0086x\u0085rtv\u0087|\u0089|\u0087\u008c"), a(detectedActivityT.t()) + "_" + detectedActivityT.r());
            }
        } catch (Exception unused) {
        }
    }
}

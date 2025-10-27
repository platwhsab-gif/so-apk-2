package com.pushpole.sdk.task.tasks;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.TrafficStats;
import android.net.wifi.WifiInfo;
import com.pushpole.sdk.Constants;
import com.pushpole.sdk.receiver.ConnectivityReceiver;
import g4.f;
import g4.j;
import w3.c;
import y3.b;

/* loaded from: classes.dex */
public class NetworkConnect extends JobService {
    private static void a(Context context, long j8, long j9, long j10, long j11, long j12, long j13, long j14, NetworkInfo networkInfo) {
        long j15;
        String str;
        boolean zG;
        String str2;
        String bssid;
        long j16;
        WifiInfo wifiInfoB;
        long jB = b.e(context).b(Constants.a("\u0083\u0088\u0086{xrv\u0082\u0081\u0081xv\u0087xwr\u0081x\u0087r\u0087|\u0080xr~x\u008c"), 0L);
        long jB2 = b.e(context).b(Constants.a("\u0083\u0088\u0086{xrv\u0082\u0081\u0081xv\u0087xwr\u0081x\u0087rt\u0083\u0083r\u0085\u008bru\u008c\u0087xr~x\u008c"), 0L);
        long jB3 = b.e(context).b(Constants.a("\u0083\u0088\u0086{xrv\u0082\u0081\u0081xv\u0087xwr\u0081x\u0087rt\u0083\u0083r\u0087\u008bru\u008c\u0087xr~x\u008c"), 0L);
        long jB4 = b.e(context).b(Constants.a("\u0083\u0088\u0086{xrv\u0082\u0081\u0081xv\u0087xwr\u0081x\u0087r\u0087\u0082\u0087t\u007fr\u0087\u008bru\u008c\u0087xr~x\u008c"), 0L);
        long jB5 = b.e(context).b(Constants.a("\u0083\u0088\u0086{xrv\u0082\u0081\u0081xv\u0087xwr\u0081x\u0087r\u0087\u0082\u0087t\u007fr\u0085\u008bru\u008c\u0087xr~x\u008c"), 0L);
        long jB6 = b.e(context).b(Constants.a("\u0083\u0088\u0086{xrv\u0082\u0081\u0081xv\u0087xwr\u0081x\u0087r\u0080\u0082u|\u007fxr\u0085\u008bru\u008c\u0087xr~x\u008c"), 0L);
        long jB7 = b.e(context).b(Constants.a("\u0083\u0088\u0086{xrv\u0082\u0081\u0081xv\u0087xwr\u0081x\u0087r\u0080\u0082u|\u007fxr\u0087\u008bru\u008c\u0087xr~x\u008c"), 0L);
        String lowerCase = "";
        if (networkInfo == null || networkInfo.getTypeName() == null) {
            j15 = jB3;
            String strD = b.e(context).d(Constants.a("\u0083\u0088\u0086{xrv\u0082\u0081\u0081xv\u0087xwr\u0081x\u0087r\u0087\u008c\u0083xr~x\u008c"), null);
            if (strD == null) {
                return;
            }
            String strD2 = b.e(context).d(Constants.a("\u0083\u0088\u0086{xrv\u0082\u0081\u0081xv\u0087xwr\u0081x\u0087r\u0086\u0088u\u0087\u008c\u0083xr~x\u008c"), null);
            String strD3 = b.e(context).d(Constants.a("\u0083\u0088\u0086{xrv\u0082\u0081\u0081xv\u0087xwr\u0081x\u0087rx\u008b\u0087\u0085tr~x\u008c"), null);
            str = strD;
            zG = b.e(context).g(Constants.a("\u0083\u0088\u0086{xrv\u0082\u0081\u0081xv\u0087xwr\u0081x\u0087r\u0085\u0082t\u0080|\u0081zr~x\u008c"), false);
            str2 = strD2;
            bssid = strD3;
            j16 = jB2;
        } else {
            String lowerCase2 = networkInfo.getTypeName().toLowerCase();
            if (networkInfo.getTypeName() != null && !Constants.a("\u008a|y|").equals(networkInfo.getTypeName().toLowerCase())) {
                lowerCase = networkInfo.getSubtypeName().toLowerCase();
                bssid = networkInfo.getExtraInfo().toLowerCase();
                zG = networkInfo.isRoaming();
                j16 = jB2;
            } else if (networkInfo.getTypeName() == null || !Constants.a("\u008a|y|").equals(networkInfo.getTypeName().toLowerCase()) || (wifiInfoB = f.b.b(context)) == null) {
                j16 = jB2;
                zG = false;
                bssid = null;
            } else {
                bssid = wifiInfoB.getBSSID();
                j16 = jB2;
                zG = false;
            }
            str2 = lowerCase;
            str = lowerCase2;
            j15 = jB3;
        }
        j jVar = new j();
        jVar.put(Constants.a("\u0087\u008c\u0083x"), str);
        if (bssid != null) {
            jVar.put(Constants.a("x\u008b\u0087\u0085t"), bssid);
        }
        if (!Constants.a("\u008a|y|").equals(str.toLowerCase())) {
            jVar.p(Constants.a("\u0085\u0082t\u0080|\u0081z"), zG);
            jVar.put(Constants.a("\u0081x\u0087\u008a\u0082\u0085~"), str2);
        }
        long j17 = j12 - jB6;
        if (j17 > 0) {
            jVar.j(Constants.a("\u0080\u0082u|\u007fxr\u0085\u008b"), j17 / 1000);
        }
        long j18 = j13 - jB7;
        if (j18 > 0) {
            jVar.j(Constants.a("\u0080\u0082u|\u007fxr\u0087\u008b"), j18 / 1000);
        }
        long j19 = j8 - jB5;
        if (j19 > 0) {
            jVar.j(Constants.a("\u008a|y|r\u0085\u008b"), (j19 - j17) / 1000);
        }
        long j20 = j9 - jB4;
        if (j20 > 0) {
            jVar.j(Constants.a("\u008a|y|r\u0087\u008b"), (j20 - j18) / 1000);
        }
        jVar.j(Constants.a("v\u0082\u0081\u0081xv\u0087rt\u0087"), jB);
        jVar.j(Constants.a("w|\u0086v\u0082\u0081\u0081rt\u0087"), j14);
        int iA = b.e(context).a(Constants.a("\u0083\u0088\u0086{xrv\u0082\u0081\u0081xv\u0087xwr\u0081x\u0087r\u0087{\u0085x\u0086{\u0082\u007fwr~x\u008c"), 10);
        if (j19 + (j20 / 1000) < iA) {
            com.pushpole.sdk.internal.log.f.h("Network connectivity usage was less than %dKB and dropped", Integer.valueOf(iA));
            return;
        }
        long j21 = j10 - j16;
        if (j21 > 0) {
            jVar.j(Constants.a("t\u0083\u0083r\u0085\u008b"), j21 / 1000);
        }
        long j22 = j11 - j15;
        if (j22 > 0) {
            jVar.j(Constants.a("t\u0083\u0083r\u0087\u008b"), j22 / 1000);
        }
        c.a(context).d(Constants.a("\u0087EI"), jVar);
    }

    @Override // android.app.job.JobService
    public boolean onStartJob(JobParameters jobParameters) {
        NetworkInfo activeNetworkInfo;
        WifiInfo wifiInfoB;
        com.pushpole.sdk.internal.log.f.h("Network Connect job called ...", new Object[0]);
        try {
            Context applicationContext = getApplicationContext();
            try {
                activeNetworkInfo = ((ConnectivityManager) applicationContext.getSystemService("connectivity")).getActiveNetworkInfo();
            } catch (NullPointerException unused) {
                activeNetworkInfo = null;
            }
            long totalRxBytes = TrafficStats.getTotalRxBytes();
            long totalTxBytes = TrafficStats.getTotalTxBytes();
            long mobileRxBytes = TrafficStats.getMobileRxBytes();
            long mobileTxBytes = TrafficStats.getMobileTxBytes();
            long uidRxBytes = TrafficStats.getUidRxBytes(ConnectivityReceiver.a(applicationContext, applicationContext.getApplicationContext().getPackageName()));
            long uidTxBytes = TrafficStats.getUidTxBytes(ConnectivityReceiver.a(applicationContext, applicationContext.getApplicationContext().getPackageName()));
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (activeNetworkInfo == null || !activeNetworkInfo.isConnectedOrConnecting()) {
                a(applicationContext, totalRxBytes, totalTxBytes, uidRxBytes, uidTxBytes, mobileRxBytes, mobileTxBytes, jCurrentTimeMillis, null);
                b.e(applicationContext).h(Constants.a("\u0083\u0088\u0086{xrv\u0082\u0081\u0081xv\u0087xwr\u0081x\u0087r\u0087\u008c\u0083xr~x\u008c"));
                b.e(applicationContext).h(Constants.a("\u0083\u0088\u0086{xrv\u0082\u0081\u0081xv\u0087xwr\u0081x\u0087r\u0086\u0088u\u0087\u008c\u0083xr~x\u008c"));
                b.e(applicationContext).h(Constants.a("\u0083\u0088\u0086{xrv\u0082\u0081\u0081xv\u0087xwr\u0081x\u0087r\u0085\u0082t\u0080|\u0081zr~x\u008c"));
                b.e(applicationContext).h(Constants.a("\u0083\u0088\u0086{xrv\u0082\u0081\u0081xv\u0087xwr\u0081x\u0087rx\u008b\u0087\u0085tr~x\u008c"));
                b.e(applicationContext).h(Constants.a("\u0083\u0088\u0086{xrv\u0082\u0081\u0081xv\u0087xwr\u0081x\u0087r\u0087|\u0080xr~x\u008c"));
            } else {
                if (!Constants.a("\u008a|y|").equals(b.e(applicationContext).d(Constants.a("\u0083\u0088\u0086{xrv\u0082\u0081\u0081xv\u0087xwr\u0081x\u0087r\u0087\u008c\u0083xr~x\u008c"), null))) {
                    b.e(applicationContext).d(Constants.a("\u0083\u0088\u0086{xrv\u0082\u0081\u0081xv\u0087xwr\u0081x\u0087r\u0086\u0088u\u0087\u008c\u0083xr~x\u008c"), null);
                }
                String typeName = activeNetworkInfo.getTypeName();
                String subtypeName = activeNetworkInfo.getSubtypeName();
                String lowerCase = typeName != null ? activeNetworkInfo.getTypeName().toLowerCase() : null;
                if (activeNetworkInfo.getType() == 0 && subtypeName != null) {
                    lowerCase = activeNetworkInfo.getSubtypeName().toLowerCase();
                }
                if (lowerCase != null) {
                    a(applicationContext, totalRxBytes, totalTxBytes, uidRxBytes, uidTxBytes, mobileRxBytes, mobileTxBytes, jCurrentTimeMillis, activeNetworkInfo);
                    String typeName2 = activeNetworkInfo.getTypeName();
                    String subtypeName2 = activeNetworkInfo.getSubtypeName();
                    String extraInfo = activeNetworkInfo.getExtraInfo();
                    b.e(applicationContext).j(Constants.a("\u0083\u0088\u0086{xrv\u0082\u0081\u0081xv\u0087xwr\u0081x\u0087rt\u0083\u0083r\u0085\u008bru\u008c\u0087xr~x\u008c"), uidRxBytes);
                    b.e(applicationContext).j(Constants.a("\u0083\u0088\u0086{xrv\u0082\u0081\u0081xv\u0087xwr\u0081x\u0087rt\u0083\u0083r\u0087\u008bru\u008c\u0087xr~x\u008c"), uidTxBytes);
                    b.e(applicationContext).j(Constants.a("\u0083\u0088\u0086{xrv\u0082\u0081\u0081xv\u0087xwr\u0081x\u0087r\u0087\u0082\u0087t\u007fr\u0087\u008bru\u008c\u0087xr~x\u008c"), totalTxBytes);
                    b.e(applicationContext).j(Constants.a("\u0083\u0088\u0086{xrv\u0082\u0081\u0081xv\u0087xwr\u0081x\u0087r\u0087\u0082\u0087t\u007fr\u0085\u008bru\u008c\u0087xr~x\u008c"), totalRxBytes);
                    b.e(applicationContext).k(Constants.a("\u0083\u0088\u0086{xrv\u0082\u0081\u0081xv\u0087xwr\u0081x\u0087r\u0087\u008c\u0083xr~x\u008c"), typeName2 == null ? null : typeName2.toLowerCase());
                    if (typeName2 != null && !Constants.a("\u008a|y|").equals(typeName2.toLowerCase())) {
                        b.e(applicationContext).k(Constants.a("\u0083\u0088\u0086{xrv\u0082\u0081\u0081xv\u0087xwr\u0081x\u0087r\u0086\u0088u\u0087\u008c\u0083xr~x\u008c"), subtypeName2 == null ? null : subtypeName2.toLowerCase());
                        b.e(applicationContext).k(Constants.a("\u0083\u0088\u0086{xrv\u0082\u0081\u0081xv\u0087xwr\u0081x\u0087rx\u008b\u0087\u0085tr~x\u008c"), extraInfo == null ? null : extraInfo.toLowerCase());
                        b.e(applicationContext).l(Constants.a("\u0083\u0088\u0086{xrv\u0082\u0081\u0081xv\u0087xwr\u0081x\u0087r\u0085\u0082t\u0080|\u0081zr~x\u008c"), activeNetworkInfo.isRoaming());
                    } else if (typeName2 != null && Constants.a("\u008a|y|").equals(typeName2.toLowerCase()) && (wifiInfoB = f.b.b(applicationContext)) != null) {
                        b.e(applicationContext).k(Constants.a("\u0083\u0088\u0086{xrv\u0082\u0081\u0081xv\u0087xwr\u0081x\u0087rx\u008b\u0087\u0085tr~x\u008c"), wifiInfoB.getBSSID());
                    }
                    b.e(applicationContext).j(Constants.a("\u0083\u0088\u0086{xrv\u0082\u0081\u0081xv\u0087xwr\u0081x\u0087r\u0080\u0082u|\u007fxr\u0087\u008bru\u008c\u0087xr~x\u008c"), mobileTxBytes);
                    b.e(applicationContext).j(Constants.a("\u0083\u0088\u0086{xrv\u0082\u0081\u0081xv\u0087xwr\u0081x\u0087r\u0080\u0082u|\u007fxr\u0085\u008bru\u008c\u0087xr~x\u008c"), mobileRxBytes);
                    b.e(applicationContext).j(Constants.a("\u0083\u0088\u0086{xrv\u0082\u0081\u0081xv\u0087xwr\u0081x\u0087r\u0087|\u0080xr~x\u008c"), jCurrentTimeMillis);
                }
            }
            return true;
        } catch (Exception e8) {
            com.pushpole.sdk.internal.log.f.s("Problem interacting with connectivity service", new com.pushpole.sdk.internal.log.c("Message", e8.getMessage()));
            return true;
        }
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters jobParameters) {
        return true;
    }
}

package com.pushpole.sdk.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.pm.PackageManager;
import com.pushpole.sdk.Constants;
import com.pushpole.sdk.internal.log.f;
import g4.j;
import w3.c;
import y3.b;

/* loaded from: classes.dex */
public class ConnectivityReceiver extends BroadcastReceiver {
    public static int a(Context context, String str) {
        try {
            return context.getPackageManager().getPackageInfo(str, 128).applicationInfo.uid;
        } catch (PackageManager.NameNotFoundException unused) {
            return -1;
        }
    }

    private static void b(Context context, long j8, long j9, long j10, long j11, long j12) {
        long j13;
        long jB = b.e(context).b(Constants.a("\u0083\u0088\u0086{xrv\u0082\u0081\u0081xv\u0087xwr\u0081x\u0087r\u0087|\u0080xr~x\u008c"), 0L);
        long jB2 = b.e(context).b(Constants.a("\u0083\u0088\u0086{xrv\u0082\u0081\u0081xv\u0087xwr\u0081x\u0087rt\u0083\u0083r\u0085\u008bru\u008c\u0087xr~x\u008c"), 0L);
        long jB3 = b.e(context).b(Constants.a("\u0083\u0088\u0086{xrv\u0082\u0081\u0081xv\u0087xwr\u0081x\u0087rt\u0083\u0083r\u0087\u008bru\u008c\u0087xr~x\u008c"), 0L);
        long jB4 = b.e(context).b(Constants.a("\u0083\u0088\u0086{xrv\u0082\u0081\u0081xv\u0087xwr\u0081x\u0087r\u0087\u0082\u0087t\u007fr\u0087\u008bru\u008c\u0087xr~x\u008c"), 0L);
        long jB5 = b.e(context).b(Constants.a("\u0083\u0088\u0086{xrv\u0082\u0081\u0081xv\u0087xwr\u0081x\u0087r\u0087\u0082\u0087t\u007fr\u0085\u008bru\u008c\u0087xr~x\u008c"), 0L);
        String strD = b.e(context).d(Constants.a("\u0083\u0088\u0086{xrv\u0082\u0081\u0081xv\u0087xwr\u0081x\u0087r\u0087\u008c\u0083xr~x\u008c"), null);
        String strD2 = b.e(context).d(Constants.a("\u0083\u0088\u0086{xrv\u0082\u0081\u0081xv\u0087xwr\u0081x\u0087r\u0086\u0088u\u0087\u008c\u0083xr~x\u008c"), null);
        String strD3 = b.e(context).d(Constants.a("\u0083\u0088\u0086{xrv\u0082\u0081\u0081xv\u0087xwr\u0081x\u0087rx\u008b\u0087\u0085tr~x\u008c"), null);
        boolean zG = b.e(context).g(Constants.a("\u0083\u0088\u0086{xrv\u0082\u0081\u0081xv\u0087xwr\u0081x\u0087r\u0085\u0082t\u0080|\u0081zr~x\u008c"), false);
        if (strD == null) {
            return;
        }
        j jVar = new j();
        jVar.put(Constants.a("\u0087\u008c\u0083x"), strD);
        if (strD3 != null) {
            jVar.put(Constants.a("x\u008b\u0087\u0085t"), strD3);
        }
        if (!Constants.a("\u008a|y|").equals(strD.toLowerCase())) {
            jVar.p(Constants.a("\u0085\u0082t\u0080|\u0081z"), zG);
            jVar.put(Constants.a("\u0081x\u0087\u008a\u0082\u0085~"), strD2);
        }
        jVar.j(Constants.a("v\u0082\u0081\u0081xv\u0087rt\u0087"), jB);
        jVar.j(Constants.a("w|\u0086v\u0082\u0081\u0081rt\u0087"), j12);
        int iA = b.e(context).a(Constants.a("\u0083\u0088\u0086{xrv\u0082\u0081\u0081xv\u0087xwr\u0081x\u0087r\u0087{\u0085x\u0086{\u0082\u007fwr~x\u008c"), 10);
        long j14 = j8 - jB5;
        long j15 = j9 - jB4;
        long j16 = j15 / 1000;
        if (j14 + j16 < iA) {
            f.h("Network connectivity usage was less than %dKB and dropped", Integer.valueOf(iA));
            return;
        }
        long j17 = j10 - jB2;
        if (j17 > 0) {
            j13 = 1000;
            jVar.j(Constants.a("t\u0083\u0083r\u0085\u008b"), j17 / 1000);
        } else {
            j13 = 1000;
        }
        long j18 = j11 - jB3;
        if (j18 > 0) {
            jVar.j(Constants.a("t\u0083\u0083r\u0087\u008b"), j18 / j13);
        }
        if (j14 > 0) {
            jVar.j(Constants.a("\u0085\u008b"), j14 / j13);
        }
        if (j15 > 0) {
            jVar.j(Constants.a("\u0087\u008b"), j16);
        }
        c.a(context).d(Constants.a("\u0087EI"), jVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x01d3 A[RETURN] */
    @Override // android.content.BroadcastReceiver
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onReceive(android.content.Context r29, android.content.Intent r30) {
        /*
            Method dump skipped, instructions count: 486
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pushpole.sdk.receiver.ConnectivityReceiver.onReceive(android.content.Context, android.content.Intent):void");
    }
}

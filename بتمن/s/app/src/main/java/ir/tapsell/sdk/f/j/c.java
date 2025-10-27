package ir.tapsell.sdk.f.j;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.Build;
import android.telephony.CellIdentityWcdma;
import android.telephony.CellInfo;
import android.telephony.CellInfoWcdma;
import android.telephony.CellLocation;
import android.telephony.TelephonyManager;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public class c {

    /* renamed from: e, reason: collision with root package name */
    private static String f13228e = "SimpleCellScanner";

    /* renamed from: a, reason: collision with root package name */
    private final Context f13229a;

    /* renamed from: b, reason: collision with root package name */
    private InterfaceC0152c f13230b;

    /* renamed from: c, reason: collision with root package name */
    private TelephonyManager f13231c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f13232d;

    private static class b implements InterfaceC0152c {
        private b() {
        }

        @Override // ir.tapsell.sdk.f.j.c.InterfaceC0152c
        public List<ir.tapsell.sdk.f.j.a> a(TelephonyManager telephonyManager) {
            return Collections.emptyList();
        }
    }

    /* renamed from: ir.tapsell.sdk.f.j.c$c, reason: collision with other inner class name */
    interface InterfaceC0152c {
        List<ir.tapsell.sdk.f.j.a> a(TelephonyManager telephonyManager);
    }

    @TargetApi(18)
    private class d implements InterfaceC0152c {
        private d() {
        }

        @Override // ir.tapsell.sdk.f.j.c.InterfaceC0152c
        public List<ir.tapsell.sdk.f.j.a> a(TelephonyManager telephonyManager) {
            List<CellInfo> allCellInfo = telephonyManager.getAllCellInfo();
            if (allCellInfo == null || allCellInfo.isEmpty()) {
                return Collections.emptyList();
            }
            ArrayList arrayList = new ArrayList(allCellInfo.size());
            for (CellInfo cellInfo : allCellInfo) {
                if (!c.this.c(arrayList, cellInfo, telephonyManager)) {
                    b6.b.v(false, c.f13228e, "Skipped CellInfo of unknown class: " + cellInfo.toString());
                }
            }
            return arrayList;
        }
    }

    c(Context context) {
        this.f13229a = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    @android.annotation.TargetApi(18)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean c(java.util.List<ir.tapsell.sdk.f.j.a> r17, android.telephony.CellInfo r18, android.telephony.TelephonyManager r19) {
        /*
            r16 = this;
            r0 = r17
            r1 = r18
            int r2 = r19.getPhoneType()
            r3 = 0
            if (r2 != 0) goto Lc
            return r3
        Lc:
            boolean r2 = r1 instanceof android.telephony.CellInfoGsm
            r4 = 1
            r5 = 2147483647(0x7fffffff, float:NaN)
            if (r2 == 0) goto L4c
            r2 = r1
            android.telephony.CellInfoGsm r2 = (android.telephony.CellInfoGsm) r2
            android.telephony.CellIdentityGsm r6 = r2.getCellIdentity()
            int r7 = r6.getMcc()
            if (r7 == r5) goto Lb9
            int r7 = r6.getMnc()
            if (r7 == r5) goto Lb9
            android.telephony.CellSignalStrengthGsm r2 = r2.getCellSignalStrength()
            ir.tapsell.sdk.f.j.a r3 = new ir.tapsell.sdk.f.j.a
            r3.<init>()
            int r8 = r6.getMcc()
            int r9 = r6.getMnc()
            int r10 = r6.getLac()
            int r11 = r6.getCid()
            int r12 = r2.getAsuLevel()
            r7 = r3
            r7.d(r8, r9, r10, r11, r12)
        L48:
            r0.add(r3)
            goto L76
        L4c:
            boolean r2 = r1 instanceof android.telephony.CellInfoCdma
            if (r2 == 0) goto L78
            ir.tapsell.sdk.f.j.a r2 = new ir.tapsell.sdk.f.j.a
            r2.<init>()
            r3 = r1
            android.telephony.CellInfoCdma r3 = (android.telephony.CellInfoCdma) r3
            android.telephony.CellIdentityCdma r5 = r3.getCellIdentity()
            android.telephony.CellSignalStrengthCdma r3 = r3.getCellSignalStrength()
            int r6 = r5.getBasestationId()
            int r7 = r5.getNetworkId()
            int r5 = r5.getSystemId()
            int r3 = r3.getDbm()
            r2.c(r6, r7, r5, r3)
            r0.add(r2)
        L76:
            r3 = 1
            goto Lb9
        L78:
            boolean r2 = r1 instanceof android.telephony.CellInfoLte
            if (r2 == 0) goto Lb9
            r2 = r1
            android.telephony.CellInfoLte r2 = (android.telephony.CellInfoLte) r2
            android.telephony.CellIdentityLte r6 = r2.getCellIdentity()
            int r7 = r6.getMnc()
            if (r7 == r5) goto Lb9
            int r7 = r6.getMcc()
            if (r7 == r5) goto Lb9
            ir.tapsell.sdk.f.j.a r3 = new ir.tapsell.sdk.f.j.a
            r3.<init>()
            android.telephony.CellSignalStrengthLte r2 = r2.getCellSignalStrength()
            int r9 = r6.getMcc()
            int r10 = r6.getMnc()
            int r11 = r6.getCi()
            int r12 = r6.getPci()
            int r13 = r6.getTac()
            int r14 = r2.getAsuLevel()
            int r15 = r2.getTimingAdvance()
            r8 = r3
            r8.g(r9, r10, r11, r12, r13, r14, r15)
            goto L48
        Lb9:
            if (r3 != 0) goto Lc5
            int r2 = android.os.Build.VERSION.SDK_INT
            r4 = 18
            if (r2 < r4) goto Lc5
            boolean r3 = r16.e(r17, r18, r19)
        Lc5:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: ir.tapsell.sdk.f.j.c.c(java.util.List, android.telephony.CellInfo, android.telephony.TelephonyManager):boolean");
    }

    @TargetApi(18)
    private boolean e(List<ir.tapsell.sdk.f.j.a> list, CellInfo cellInfo, TelephonyManager telephonyManager) {
        if (Build.VERSION.SDK_INT >= 18 && (cellInfo instanceof CellInfoWcdma)) {
            CellInfoWcdma cellInfoWcdma = (CellInfoWcdma) cellInfo;
            CellIdentityWcdma cellIdentity = cellInfoWcdma.getCellIdentity();
            if (cellIdentity.getMnc() != Integer.MAX_VALUE && cellIdentity.getMcc() != Integer.MAX_VALUE) {
                ir.tapsell.sdk.f.j.a aVar = new ir.tapsell.sdk.f.j.a();
                aVar.e(cellIdentity.getMcc(), cellIdentity.getMnc(), cellIdentity.getLac(), cellIdentity.getCid(), cellIdentity.getPsc(), cellInfoWcdma.getCellSignalStrength().getAsuLevel());
                list.add(aVar);
                return true;
            }
        }
        return false;
    }

    private ir.tapsell.sdk.f.j.a f() {
        try {
            CellLocation cellLocation = this.f13231c.getCellLocation();
            if (cellLocation == null) {
                return null;
            }
            ir.tapsell.sdk.f.j.a aVar = new ir.tapsell.sdk.f.j.a();
            aVar.i(cellLocation, androidx.core.content.a.a(this.f13229a, "android.permission.READ_PHONE_STATE") != 0 ? 0 : Build.VERSION.SDK_INT >= 24 ? this.f13231c.getDataNetworkType() : this.f13231c.getNetworkType(), h(), null);
            return aVar;
        } catch (Throwable unused) {
            return null;
        }
    }

    private List<ir.tapsell.sdk.f.j.a> g() {
        return Collections.emptyList();
    }

    private String h() {
        String networkOperator = this.f13231c.getNetworkOperator();
        return (networkOperator == null || networkOperator.length() <= 3) ? this.f13231c.getSimOperator() : networkOperator;
    }

    synchronized List<ir.tapsell.sdk.f.j.a> d() {
        ArrayList arrayList = new ArrayList();
        List<ir.tapsell.sdk.f.j.a> listA = this.f13230b.a(this.f13231c);
        if (listA.isEmpty()) {
            ir.tapsell.sdk.f.j.a aVarF = f();
            if (aVarF == null) {
                return arrayList;
            }
            arrayList.add(aVarF);
        } else {
            arrayList.addAll(listA);
        }
        arrayList.addAll(g());
        return arrayList;
    }

    synchronized boolean i() {
        return this.f13232d;
    }

    boolean j() {
        TelephonyManager telephonyManager = this.f13231c;
        if (telephonyManager == null) {
            telephonyManager = (TelephonyManager) this.f13229a.getSystemService("phone");
        }
        return telephonyManager != null && (telephonyManager.getPhoneType() == 2 || telephonyManager.getPhoneType() == 1);
    }

    public synchronized void k() {
        if (!this.f13232d && j()) {
            this.f13232d = true;
            if (this.f13231c == null) {
                this.f13230b = Build.VERSION.SDK_INT >= 18 ? new d() : new b();
                TelephonyManager telephonyManager = (TelephonyManager) this.f13229a.getSystemService("phone");
                this.f13231c = telephonyManager;
                if (telephonyManager == null) {
                } else {
                    telephonyManager.getPhoneType();
                }
            }
        }
    }
}

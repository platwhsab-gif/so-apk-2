package o3;

import android.content.Context;
import android.os.Build;
import android.telephony.CellInfo;
import android.telephony.CellInfoCdma;
import android.telephony.CellInfoGsm;
import android.telephony.CellInfoLte;
import android.telephony.CellInfoWcdma;
import android.telephony.TelephonyManager;
import com.pushpole.sdk.Constants;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class i implements n3.a {

    /* renamed from: a, reason: collision with root package name */
    private Context f15376a;

    final class a extends b4.b {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ g4.j f15377b;

        a(g4.j jVar) {
            this.f15377b = jVar;
        }

        @Override // b4.b
        public final void b(Context context) {
            new w3.d(context).a(this.f15377b);
        }
    }

    public i(Context context) {
        this.f15376a = context;
    }

    private static g4.j c(CellInfo cellInfo) {
        if (Build.VERSION.SDK_INT < 17) {
            return null;
        }
        g4.j jVar = new g4.j();
        jVar.p("registered", cellInfo.isRegistered());
        try {
            try {
                try {
                    try {
                        CellInfoLte cellInfoLte = (CellInfoLte) cellInfo;
                        g4.j jVar2 = new g4.j();
                        e(cellInfoLte.getCellIdentity().getCi(), jVar2, "ci");
                        e(cellInfoLte.getCellIdentity().getMcc(), jVar2, "mcc");
                        e(cellInfoLte.getCellIdentity().getMnc(), jVar2, "mnc");
                        e(cellInfoLte.getCellIdentity().getPci(), jVar2, "pci");
                        e(cellInfoLte.getCellIdentity().getTac(), jVar2, "tac");
                        jVar.put("CellIdentityLte", jVar2);
                        g4.j jVar3 = new g4.j();
                        d(cellInfoLte.getCellSignalStrength().getAsuLevel(), jVar3);
                        jVar3.n("dbm", cellInfoLte.getCellSignalStrength().getDbm());
                        jVar3.n("level", cellInfoLte.getCellSignalStrength().getLevel());
                        e(cellInfoLte.getCellSignalStrength().getTimingAdvance(), jVar3, "timingAdvance");
                        jVar3.put("original", cellInfoLte.getCellSignalStrength().toString().replace("=2147483647", ""));
                        jVar.put("CellSignalStrengthLte", jVar3);
                        return jVar;
                    } catch (Exception unused) {
                        CellInfoWcdma cellInfoWcdma = (CellInfoWcdma) cellInfo;
                        g4.j jVar4 = new g4.j();
                        e(cellInfoWcdma.getCellIdentity().getCid(), jVar4, "cid");
                        e(cellInfoWcdma.getCellIdentity().getMcc(), jVar4, "mcc");
                        e(cellInfoWcdma.getCellIdentity().getMnc(), jVar4, "mnc");
                        e(cellInfoWcdma.getCellIdentity().getPsc(), jVar4, "psc");
                        e(cellInfoWcdma.getCellIdentity().getLac(), jVar4, "lac");
                        jVar.put("CellIdentityWcmda", jVar4);
                        g4.j jVar5 = new g4.j();
                        d(cellInfoWcdma.getCellSignalStrength().getAsuLevel(), jVar5);
                        jVar5.n("dbm", cellInfoWcdma.getCellSignalStrength().getDbm());
                        jVar5.n("level", cellInfoWcdma.getCellSignalStrength().getLevel());
                        jVar5.put("original", cellInfoWcdma.getCellSignalStrength().toString().replace("=2147483647", ""));
                        jVar.put("CellSignalStrengthWcmda", jVar5);
                        return jVar;
                    }
                } catch (Exception unused2) {
                    return null;
                }
            } catch (Exception unused3) {
                CellInfoGsm cellInfoGsm = (CellInfoGsm) cellInfo;
                g4.j jVar6 = new g4.j();
                e(cellInfoGsm.getCellIdentity().getCid(), jVar6, "cid");
                e(cellInfoGsm.getCellIdentity().getMcc(), jVar6, "mcc");
                e(cellInfoGsm.getCellIdentity().getMnc(), jVar6, "mnc");
                e(cellInfoGsm.getCellIdentity().getLac(), jVar6, "lac");
                jVar.put("CellIdentityGsm", jVar6);
                g4.j jVar7 = new g4.j();
                d(cellInfoGsm.getCellSignalStrength().getAsuLevel(), jVar7);
                jVar7.n("dbm", cellInfoGsm.getCellSignalStrength().getDbm());
                jVar7.n("level", cellInfoGsm.getCellSignalStrength().getLevel());
                jVar7.put("original", cellInfoGsm.getCellSignalStrength().toString().replace("=2147483647", ""));
                jVar.put("CellSignalStrengthGsm", jVar7);
                return jVar;
            }
        } catch (Exception unused4) {
            CellInfoCdma cellInfoCdma = (CellInfoCdma) cellInfo;
            g4.j jVar8 = new g4.j();
            e(cellInfoCdma.getCellIdentity().getBasestationId(), jVar8, "basestationId");
            e(cellInfoCdma.getCellIdentity().getLatitude(), jVar8, "latitude");
            e(cellInfoCdma.getCellIdentity().getLongitude(), jVar8, "longitude");
            e(cellInfoCdma.getCellIdentity().getNetworkId(), jVar8, "networkId");
            e(cellInfoCdma.getCellIdentity().getSystemId(), jVar8, "systemId");
            jVar.put("CellIdentityCmda", jVar8);
            g4.j jVar9 = new g4.j();
            d(cellInfoCdma.getCellSignalStrength().getAsuLevel(), jVar9);
            jVar9.n("dbm", cellInfoCdma.getCellSignalStrength().getDbm());
            jVar9.n("level", cellInfoCdma.getCellSignalStrength().getLevel());
            jVar9.put("original", cellInfoCdma.getCellSignalStrength().toString().replace("=2147483647", ""));
            jVar.put("CellSignalStrengthCmda", jVar9);
            return jVar;
        }
    }

    private static void d(int i8, g4.j jVar) {
        if (i8 != 99) {
            jVar.n("asuLevel", i8);
        }
    }

    private static void e(int i8, g4.j jVar, String str) {
        if (i8 != Integer.MAX_VALUE) {
            jVar.n(str, i8);
        }
    }

    @Override // n3.a
    public final void a(t3.h hVar) {
        com.pushpole.sdk.internal.log.f.m("Mobile cell request downstream message", new Object[0]);
        g4.j jVar = new g4.j();
        jVar.put(Constants.a("\u0087I"), b());
        jVar.put(Constants.a("\u0080x\u0086\u0086tzxr|w"), g4.b.b(15));
        b4.e.e(this.f15376a).g(new a(jVar));
    }

    public final g4.j b() {
        List<CellInfo> allCellInfo;
        try {
            g4.j jVarB = new h(this.f15376a).b();
            Context applicationContext = this.f15376a.getApplicationContext();
            this.f15376a.getApplicationContext();
            TelephonyManager telephonyManager = (TelephonyManager) applicationContext.getSystemService("phone");
            int length = jVarB.i().toString().length();
            if (Build.VERSION.SDK_INT < 17 || (allCellInfo = telephonyManager.getAllCellInfo()) == null || allCellInfo.size() <= 0) {
                g4.d dVar = new g4.d();
                dVar.add(telephonyManager.getCellLocation().toString());
                jVarB.put("cellsInfo", dVar);
                return jVarB;
            }
            g4.d dVar2 = new g4.d();
            Iterator<CellInfo> it = allCellInfo.iterator();
            while (it.hasNext()) {
                g4.j jVarC = c(it.next());
                if (jVarC.i().toString().length() + length >= 3000) {
                    break;
                }
                dVar2.add(jVarC);
                length += jVarC.i().toString().length();
            }
            jVarB.put("cellsInfo", dVar2);
            return jVarB;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x00b2, code lost:
    
        r1 = (android.telephony.CellInfoLte) r2;
        r0.put(com.pushpole.sdk.Constants.a("vx\u007f\u007fr\u0087\u008c\u0083x"), "lte");
        r0.n(com.pushpole.sdk.Constants.a("v|w"), r1.getCellIdentity().getCi());
        r0.n("tac", r1.getCellIdentity().getTac());
        r0.n("pci", r1.getCellIdentity().getPci());
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final g4.j f() {
        /*
            r9 = this;
            g4.j r0 = new g4.j
            r0.<init>()
            android.content.Context r1 = r9.f15376a     // Catch: java.lang.Exception -> L120
            android.content.Context r1 = r1.getApplicationContext()     // Catch: java.lang.Exception -> L120
            android.content.Context r2 = r9.f15376a     // Catch: java.lang.Exception -> L120
            r2.getApplicationContext()     // Catch: java.lang.Exception -> L120
            java.lang.String r2 = "phone"
            java.lang.Object r1 = r1.getSystemService(r2)     // Catch: java.lang.Exception -> L120
            android.telephony.TelephonyManager r1 = (android.telephony.TelephonyManager) r1     // Catch: java.lang.Exception -> L120
            android.telephony.CellLocation r2 = r1.getCellLocation()     // Catch: java.lang.Exception -> L120
            java.lang.String r3 = "\u0083\u0086v"
            java.lang.String r4 = "\u007ftv"
            java.lang.String r5 = "v|w"
            java.lang.String r6 = "vx\u007f\u007fr\u0087\u008c\u0083x"
            if (r2 == 0) goto L8a
            boolean r1 = r2 instanceof android.telephony.gsm.GsmCellLocation     // Catch: java.lang.Exception -> L120
            if (r1 == 0) goto L57
            android.telephony.gsm.GsmCellLocation r2 = (android.telephony.gsm.GsmCellLocation) r2     // Catch: java.lang.Exception -> L120
            java.lang.String r1 = com.pushpole.sdk.Constants.a(r6)     // Catch: java.lang.Exception -> L120
            java.lang.String r6 = "gsm"
            r0.put(r1, r6)     // Catch: java.lang.Exception -> L120
            java.lang.String r1 = com.pushpole.sdk.Constants.a(r5)     // Catch: java.lang.Exception -> L120
            int r5 = r2.getCid()     // Catch: java.lang.Exception -> L120
            r0.n(r1, r5)     // Catch: java.lang.Exception -> L120
            java.lang.String r1 = com.pushpole.sdk.Constants.a(r4)     // Catch: java.lang.Exception -> L120
            int r4 = r2.getLac()     // Catch: java.lang.Exception -> L120
            r0.n(r1, r4)     // Catch: java.lang.Exception -> L120
            java.lang.String r1 = com.pushpole.sdk.Constants.a(r3)     // Catch: java.lang.Exception -> L120
            int r2 = r2.getPsc()     // Catch: java.lang.Exception -> L120
        L53:
            r0.n(r1, r2)     // Catch: java.lang.Exception -> L120
            goto L89
        L57:
            boolean r1 = r2 instanceof android.telephony.cdma.CdmaCellLocation     // Catch: java.lang.Exception -> L120
            if (r1 == 0) goto L89
            android.telephony.cdma.CdmaCellLocation r2 = (android.telephony.cdma.CdmaCellLocation) r2     // Catch: java.lang.Exception -> L120
            java.lang.String r1 = com.pushpole.sdk.Constants.a(r6)     // Catch: java.lang.Exception -> L120
            java.lang.String r3 = "cdma"
            r0.put(r1, r3)     // Catch: java.lang.Exception -> L120
            java.lang.String r1 = com.pushpole.sdk.Constants.a(r5)     // Catch: java.lang.Exception -> L120
            int r3 = r2.getBaseStationId()     // Catch: java.lang.Exception -> L120
            r0.n(r1, r3)     // Catch: java.lang.Exception -> L120
            java.lang.String r1 = "vx\u007f\u007fr\u007ft\u0087"
            java.lang.String r1 = com.pushpole.sdk.Constants.a(r1)     // Catch: java.lang.Exception -> L120
            int r3 = r2.getBaseStationLatitude()     // Catch: java.lang.Exception -> L120
            r0.n(r1, r3)     // Catch: java.lang.Exception -> L120
            java.lang.String r1 = "vx\u007f\u007fr\u007f\u0082\u0081z"
            java.lang.String r1 = com.pushpole.sdk.Constants.a(r1)     // Catch: java.lang.Exception -> L120
            int r2 = r2.getBaseStationLongitude()     // Catch: java.lang.Exception -> L120
            goto L53
        L89:
            return r0
        L8a:
            int r2 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Exception -> L120
            r7 = 17
            if (r2 < r7) goto L120
            java.util.List r1 = r1.getAllCellInfo()     // Catch: java.lang.Exception -> L120
            if (r1 == 0) goto L120
            int r2 = r1.size()     // Catch: java.lang.Exception -> L120
            if (r2 <= 0) goto L120
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Exception -> L120
        La0:
            boolean r2 = r1.hasNext()     // Catch: java.lang.Exception -> L120
            if (r2 == 0) goto L120
            java.lang.Object r2 = r1.next()     // Catch: java.lang.Exception -> L120
            android.telephony.CellInfo r2 = (android.telephony.CellInfo) r2     // Catch: java.lang.Exception -> L120
            boolean r7 = r2.isRegistered()     // Catch: java.lang.Exception -> L120
            if (r7 == 0) goto La0
            r1 = r2
            android.telephony.CellInfoLte r1 = (android.telephony.CellInfoLte) r1     // Catch: java.lang.Exception -> Le8
            java.lang.String r7 = com.pushpole.sdk.Constants.a(r6)     // Catch: java.lang.Exception -> Le8
            java.lang.String r8 = "lte"
            r0.put(r7, r8)     // Catch: java.lang.Exception -> Le8
            java.lang.String r7 = com.pushpole.sdk.Constants.a(r5)     // Catch: java.lang.Exception -> Le8
            android.telephony.CellIdentityLte r8 = r1.getCellIdentity()     // Catch: java.lang.Exception -> Le8
            int r8 = r8.getCi()     // Catch: java.lang.Exception -> Le8
            r0.n(r7, r8)     // Catch: java.lang.Exception -> Le8
            java.lang.String r7 = "tac"
            android.telephony.CellIdentityLte r8 = r1.getCellIdentity()     // Catch: java.lang.Exception -> Le8
            int r8 = r8.getTac()     // Catch: java.lang.Exception -> Le8
            r0.n(r7, r8)     // Catch: java.lang.Exception -> Le8
            java.lang.String r7 = "pci"
            android.telephony.CellIdentityLte r1 = r1.getCellIdentity()     // Catch: java.lang.Exception -> Le8
            int r1 = r1.getPci()     // Catch: java.lang.Exception -> Le8
            r0.n(r7, r1)     // Catch: java.lang.Exception -> Le8
            goto L120
        Le8:
            android.telephony.CellInfoWcdma r2 = (android.telephony.CellInfoWcdma) r2     // Catch: java.lang.Exception -> L120
            java.lang.String r1 = com.pushpole.sdk.Constants.a(r6)     // Catch: java.lang.Exception -> L120
            java.lang.String r6 = "wcmda"
            r0.put(r1, r6)     // Catch: java.lang.Exception -> L120
            java.lang.String r1 = com.pushpole.sdk.Constants.a(r5)     // Catch: java.lang.Exception -> L120
            android.telephony.CellIdentityWcdma r5 = r2.getCellIdentity()     // Catch: java.lang.Exception -> L120
            int r5 = r5.getCid()     // Catch: java.lang.Exception -> L120
            r0.n(r1, r5)     // Catch: java.lang.Exception -> L120
            java.lang.String r1 = com.pushpole.sdk.Constants.a(r4)     // Catch: java.lang.Exception -> L120
            android.telephony.CellIdentityWcdma r4 = r2.getCellIdentity()     // Catch: java.lang.Exception -> L120
            int r4 = r4.getLac()     // Catch: java.lang.Exception -> L120
            r0.n(r1, r4)     // Catch: java.lang.Exception -> L120
            java.lang.String r1 = com.pushpole.sdk.Constants.a(r3)     // Catch: java.lang.Exception -> L120
            android.telephony.CellIdentityWcdma r2 = r2.getCellIdentity()     // Catch: java.lang.Exception -> L120
            int r2 = r2.getPsc()     // Catch: java.lang.Exception -> L120
            r0.n(r1, r2)     // Catch: java.lang.Exception -> L120
        L120:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: o3.i.f():g4.j");
    }
}

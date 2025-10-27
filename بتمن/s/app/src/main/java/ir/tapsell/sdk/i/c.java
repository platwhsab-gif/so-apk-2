package ir.tapsell.sdk.i;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.android.vending.billing.IInAppBillingService;
import ir.tapsell.sdk.i.a;
import ir.tapsell.sdk.models.requestModels.IabInventoryModel;
import ir.tapsell.sdk.models.responseModels.DefaultErrorModel;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONException;

/* loaded from: classes.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    public String f13255a;

    /* renamed from: c, reason: collision with root package name */
    IInAppBillingService f13257c;

    /* renamed from: d, reason: collision with root package name */
    ServiceConnection f13258d;

    /* renamed from: e, reason: collision with root package name */
    private String f13259e;

    /* renamed from: f, reason: collision with root package name */
    private String f13260f;

    /* renamed from: g, reason: collision with root package name */
    private Context f13261g;

    /* renamed from: b, reason: collision with root package name */
    boolean f13256b = false;

    /* renamed from: h, reason: collision with root package name */
    private boolean f13262h = false;

    /* renamed from: i, reason: collision with root package name */
    private boolean f13263i = false;

    class a extends c6.b<Void, DefaultErrorModel> {
        a() {
        }

        @Override // c6.b
        public void d(x7.b<Void> bVar, Throwable th) {
        }

        @Override // c6.b
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void c(x7.b<Void> bVar, DefaultErrorModel defaultErrorModel) {
        }

        @Override // c6.b
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public void e(x7.b<Void> bVar, Void r22) {
        }
    }

    class b implements ServiceConnection {
        b() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            c.this.g("Billing service connected.");
            c.this.f13257c = IInAppBillingService.Stub.asInterface(iBinder);
            String packageName = c.this.f13261g.getPackageName();
            try {
                c.this.g("Checking for in-app billing 3 support.");
                if (c.this.f13257c.isBillingSupported(3, packageName, "inapp") != 0) {
                    c.this.f13263i = false;
                    return;
                }
                int iIsBillingSupported = c.this.f13257c.isBillingSupported(3, packageName, "subs");
                if (iIsBillingSupported == 0) {
                    c.this.g("Subscriptions AVAILABLE.");
                    c.this.f13263i = true;
                } else {
                    c.this.g("Subscriptions NOT AVAILABLE. Response: " + iIsBillingSupported);
                }
                c.this.f13262h = true;
            } catch (RemoteException e8) {
                c.this.g("Problem in setup");
                e8.printStackTrace();
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            c.this.g("Billing service disconnected.");
            c cVar = c.this;
            cVar.f13257c = null;
            cVar.f13262h = false;
        }
    }

    public c(String str, String str2, String str3, Context context) {
        this.f13255a = "";
        this.f13255a = str;
        this.f13259e = str2;
        this.f13260f = str3;
        this.f13261g = context;
    }

    private int b(g gVar, String str) {
        if (!this.f13262h) {
            return 3;
        }
        g("Querying owned items, item type: " + str);
        g("Package name: " + this.f13261g.getPackageName());
        String string = null;
        while (this.f13262h) {
            g("Calling getPurchases with continuation token: " + string);
            Bundle purchases = this.f13257c.getPurchases(3, this.f13261g.getPackageName(), str, string);
            int iA = a(purchases);
            g("Owned items response: " + e(iA));
            if (iA != 0) {
                g("getPurchases() failed: " + e(iA));
                return iA;
            }
            if (!purchases.containsKey("INAPP_PURCHASE_ITEM_LIST") || !purchases.containsKey("INAPP_PURCHASE_DATA_LIST") || !purchases.containsKey("INAPP_DATA_SIGNATURE_LIST")) {
                g("Bundle returned from getPurchases() doesn't contain required fields.");
                return -1002;
            }
            ArrayList<String> stringArrayList = purchases.getStringArrayList("INAPP_PURCHASE_ITEM_LIST");
            ArrayList<String> stringArrayList2 = purchases.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
            ArrayList<String> stringArrayList3 = purchases.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
            for (int i8 = 0; i8 < stringArrayList2.size(); i8++) {
                String str2 = stringArrayList2.get(i8);
                String str3 = stringArrayList3.get(i8);
                stringArrayList.get(i8);
                h hVar = new h(str, str2, str3);
                TextUtils.isEmpty(hVar.c());
                gVar.b(hVar);
            }
            string = purchases.getString("INAPP_CONTINUATION_TOKEN");
            g("Continuation token: " + string);
            if (TextUtils.isEmpty(string)) {
                return 0;
            }
        }
        return 3;
    }

    private ir.tapsell.sdk.i.a d(h hVar, i iVar) {
        return new a.C0153a().c(hVar.f13288g).g(hVar.f13284c).a(hVar.f13287f).b(hVar.f13286e).o(this.f13255a).l(hVar.f13289h).p(iVar.f13296e).h(iVar.f13295d).j(iVar.f13293b).r(iVar.f13294c).d();
    }

    public static String e(int i8) {
        StringBuilder sb;
        String str;
        String[] strArrSplit = "0:OK/1:User Canceled/2:Unknown/3:Billing Unavailable/4:Item unavailable/5:Developer Error/6:Error/7:Item Already Owned/8:Item not owned".split("/");
        String[] strArrSplit2 = "0:OK/-1001:Remote exception during initialization/-1002:Bad response received/-1003:TapsellPurchase signature verification failed/-1004:Send intent failed/-1005:User cancelled/-1006:Unknown purchase response/-1007:Missing token/-1008:Unknown error/-1009:Subscriptions not available/-1010:Invalid consumption attempt".split("/");
        if (i8 <= -1000) {
            int i9 = (-1000) - i8;
            if (i9 >= 0 && i9 < strArrSplit2.length) {
                return strArrSplit2[i9];
            }
            sb = new StringBuilder();
            sb.append(i8);
            str = ":Unknown IAB Manager Error";
        } else {
            if (i8 >= 0 && i8 < strArrSplit.length) {
                return strArrSplit[i8];
            }
            sb = new StringBuilder();
            sb.append(i8);
            str = ":Unknown";
        }
        sb.append(str);
        return sb.toString();
    }

    private static void f(ir.tapsell.sdk.i.b bVar) {
        try {
            if (bVar.f13254a.isEmpty()) {
                IabInventoryModel iabInventoryModel = new IabInventoryModel();
                iabInventoryModel.setUserExtraInfo(y5.b.I().h());
                iabInventoryModel.setData(bVar);
                d6.b.d(iabInventoryModel, new a());
            }
        } catch (Exception e8) {
            b6.b.g("StoreHandler", e8);
        }
    }

    private boolean h() {
        if (ir.tapsell.sdk.utils.g.i() != null) {
            return ir.tapsell.sdk.utils.g.i().isIabEnabled();
        }
        return true;
    }

    private boolean j(g gVar) {
        return gVar.f13280a.size() > 0 && gVar.f13281b.size() > 0;
    }

    private int k(g gVar, String str) {
        g("Querying SKU details.");
        ArrayList<String> arrayList = new ArrayList<>();
        arrayList.addAll(gVar.a(str));
        if (arrayList.size() == 0) {
            g("queryPrices: nothing to do because there are no SKUs.");
            return 0;
        }
        Bundle bundle = new Bundle();
        bundle.putStringArrayList("ITEM_ID_LIST", arrayList);
        if (!this.f13262h) {
            return 3;
        }
        Bundle skuDetails = this.f13257c.getSkuDetails(3, this.f13261g.getPackageName(), str, bundle);
        if (skuDetails.containsKey("DETAILS_LIST")) {
            Iterator<String> it = skuDetails.getStringArrayList("DETAILS_LIST").iterator();
            while (it.hasNext()) {
                i iVar = new i(str, it.next());
                g("Got sku details: " + iVar);
                gVar.c(iVar);
            }
            return 0;
        }
        int iA = a(skuDetails);
        if (iA == 0) {
            g("getSkuDetails() returned a bundle with neither an error nor a detail list.");
            return -1002;
        }
        g("getSkuDetails() failed: " + e(iA));
        return iA;
    }

    private ir.tapsell.sdk.i.b l(g gVar) {
        ir.tapsell.sdk.i.b bVar = new ir.tapsell.sdk.i.b();
        for (String str : gVar.f13281b.keySet()) {
            if (gVar.e(str) && gVar.d(str)) {
                bVar.a(d(gVar.f13281b.get(str), gVar.f13280a.get(str)));
            }
        }
        return bVar;
    }

    int a(Bundle bundle) {
        Object obj = bundle.get("RESPONSE_CODE");
        if (obj == null) {
            g("Bundle with null response code, assuming OK (known issue)");
            return 0;
        }
        if (obj instanceof Integer) {
            return ((Integer) obj).intValue();
        }
        if (obj instanceof Long) {
            return (int) ((Long) obj).longValue();
        }
        g("Unexpected type for bundle response code.");
        g(obj.getClass().getName());
        throw new RuntimeException("Unexpected type for bundle response code: " + obj.getClass().getName());
    }

    void g(String str) {
        if (this.f13256b) {
            Log.d("StoreHandler_" + this.f13255a, str);
        }
    }

    public void m() {
        if (this.f13262h) {
            return;
        }
        g("In start setup");
        this.f13258d = new b();
        Intent intent = new Intent(this.f13259e);
        intent.setPackage(this.f13260f);
        if (this.f13261g.getPackageManager().queryIntentServices(intent, 0).isEmpty()) {
            g("Billing service unavailable on device.");
        } else {
            g("Bound service.");
            this.f13261g.bindService(intent, this.f13258d, 1);
        }
    }

    public void n(String str) throws d {
        g gVar = new g();
        if (this.f13262h) {
            try {
                int iB = b(gVar, str);
                if (iB != 0) {
                    throw new d(iB, "Error refreshing inventory (querying owned items).");
                }
                int iK = k(gVar, "inapp");
                if (iK != 0) {
                    throw new d(iK, "Error refreshing inventory (querying prices of items).");
                }
                if (!j(gVar) || !h()) {
                    g("Not sending inventory.");
                } else {
                    g("Sending inventory");
                    f(l(gVar));
                }
            } catch (RemoteException e8) {
                throw new d(-1001, "Remote exception while refreshing inventory.", e8);
            } catch (JSONException e9) {
                throw new d(-1002, "Error parsing JSON response while refreshing inventory.", e9);
            }
        }
    }
}

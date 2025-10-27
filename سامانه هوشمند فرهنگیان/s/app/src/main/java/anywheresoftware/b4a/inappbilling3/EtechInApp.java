package anywheresoftware.b4a.inappbilling3;

import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.objects.IBnventory;
import anywheresoftware.b4a.objects.IbHelper;
import anywheresoftware.b4a.objects.IbResult;
import anywheresoftware.b4a.objects.collections.Map;
import org.json.JSONException;
import org.json.JSONObject;

@BA.Version(1.2f)
@BA.ShortName("EtechInApp")
/* loaded from: classes.dex */
public class EtechInApp {
    private String eventName;
    private IbHelper helper;

    public void Initialize(final BA ba, String EventName, String PublicKey) {
        this.eventName = EventName.toLowerCase(BA.cul);
        this.helper = new IbHelper(BA.applicationContext, PublicKey);
        this.helper.startSetup(new IbHelper.OnIabSetupFinishedListener() { // from class: anywheresoftware.b4a.inappbilling3.EtechInApp.1
            @Override // anywheresoftware.b4a.objects.IbHelper.OnIabSetupFinishedListener
            public void onIabSetupFinished(IbResult result) {
                BA ba2 = ba;
                EtechInApp etechInApp = EtechInApp.this;
                String str = String.valueOf(EtechInApp.this.eventName) + "_billingsupported";
                Object[] objArr = new Object[2];
                objArr[0] = Boolean.valueOf(result.isSuccess());
                objArr[1] = result.getMessage() == null ? "" : result.getMessage();
                ba2.raiseEvent(etechInApp, str, objArr);
            }
        });
    }

    public void setDebugLogging(boolean v) {
        this.helper.enableDebugLogging(v);
    }

    public boolean getSubscriptionsSupported() {
        return this.helper.subscriptionsSupported();
    }

    public String getAbout() {
        return "Myket in app billing (Mservices co)";
    }

    public void GetOwnedProducts(final BA ba) {
        IbHelper.QueryInventoryFinishedListener lis = new IbHelper.QueryInventoryFinishedListener() { // from class: anywheresoftware.b4a.inappbilling3.EtechInApp.2
            @Override // anywheresoftware.b4a.objects.IbHelper.QueryInventoryFinishedListener
            public void onQueryInventoryFinished(IbResult result, IBnventory inv) {
                Map map = new Map();
                map.Initialize();
                if (inv != null && inv.mPurchaseMap != null) {
                    map.getObject().putAll(inv.mPurchaseMap);
                }
                ba.raiseEvent(EtechInApp.this, String.valueOf(EtechInApp.this.eventName) + "_ownedproducts", Boolean.valueOf(result.isSuccess()), map);
            }
        };
        this.helper.queryInventoryAsync(lis);
    }

    public void RequestPayment(final BA ba, String ProductId, String ProductType, String DeveloperPayload) {
        this.helper.launchPurchaseFlow(ba.sharedProcessBA.activityBA.get().activity, ProductId, ProductType, 1, new IbHelper.OnIabPurchaseFinishedListener() { // from class: anywheresoftware.b4a.inappbilling3.EtechInApp.3
            @Override // anywheresoftware.b4a.objects.IbHelper.OnIabPurchaseFinishedListener
            public void onIabPurchaseFinished(IbResult result, Prchase info) {
                if (result.isFailure()) {
                    BA.LogError(result.getMessage());
                }
                ba.raiseEvent(EtechInApp.this, String.valueOf(EtechInApp.this.eventName) + "_purchasecompleted", Boolean.valueOf(result.isSuccess()), info);
            }
        }, DeveloperPayload, ba);
    }

    public void ConsumeProduct(final BA ba, Prchase Product) {
        this.helper.consumeAsync(Product, new IbHelper.OnConsumeFinishedListener() { // from class: anywheresoftware.b4a.inappbilling3.EtechInApp.4
            @Override // anywheresoftware.b4a.objects.IbHelper.OnConsumeFinishedListener
            public void onConsumeFinished(Prchase purchase, IbResult result) {
                if (result.isFailure()) {
                    BA.LogError(result.getMessage());
                }
                ba.raiseEvent(EtechInApp.this, String.valueOf(EtechInApp.this.eventName) + "_productconsumed", Boolean.valueOf(result.isSuccess()), purchase);
            }
        });
    }

    @BA.ShortName("Purchase")
    public static class Prchase {
        public static final int STATE_CANCELED = 1;
        public static final int STATE_PURCHASED = 0;
        public static final int STATE_REFUNDED = 2;
        String mDeveloperPayload;

        @BA.Hide
        public String mItemType;
        String mOrderId;
        String mOriginalJson;
        String mPackageName;
        int mPurchaseState;
        long mPurchaseTime;
        String mSignature;
        String mSku;
        String mToken;

        public Prchase() {
        }

        public Prchase(String itemType, String jsonPurchaseInfo, String signature) throws JSONException {
            this.mItemType = itemType;
            this.mOriginalJson = jsonPurchaseInfo;
            JSONObject o = new JSONObject(this.mOriginalJson);
            this.mOrderId = o.optString("orderId");
            this.mPackageName = o.optString("packageName");
            this.mSku = o.optString("productId");
            this.mPurchaseTime = o.optLong("purchaseTime");
            this.mPurchaseState = o.optInt("purchaseState");
            this.mDeveloperPayload = o.optString("developerPayload");
            this.mToken = o.optString("token", o.optString("purchaseToken"));
            this.mSignature = signature;
        }

        public String getItemType() {
            return this.mItemType;
        }

        @BA.Hide
        public String getOrderId() {
            return this.mOrderId;
        }

        @BA.Hide
        public String getPackageName() {
            return this.mPackageName;
        }

        public String getProductId() {
            return this.mSku;
        }

        public long getPurchaseTime() {
            return this.mPurchaseTime;
        }

        public int getPurchaseState() {
            return this.mPurchaseState;
        }

        public String getDeveloperPayload() {
            return this.mDeveloperPayload;
        }

        @BA.Hide
        public String getToken() {
            return this.mToken;
        }

        @BA.Hide
        public String getOriginalJson() {
            return this.mOriginalJson;
        }

        @BA.Hide
        public String getSignature() {
            return this.mSignature;
        }

        public String toString() {
            return "Purchase(type:" + this.mItemType + "): " + this.mSku + ", state = " + this.mPurchaseState;
        }
    }
}

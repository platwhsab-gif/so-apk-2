package anywheresoftware.b4a.objects;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.RemoteException;
import android.text.TextUtils;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.IOnActivityResult;
import anywheresoftware.b4a.inappbilling3.EtechInApp;
import com.android.vending.billing.IInAppBillingService;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;

@BA.Hide
/* loaded from: classes.dex */
public class IbHelper {
    public static final int BILLING_RESPONSE_RESULT_BILLING_UNAVAILABLE = 3;
    public static final int BILLING_RESPONSE_RESULT_DEVELOPER_ERROR = 5;
    public static final int BILLING_RESPONSE_RESULT_ERROR = 6;
    public static final int BILLING_RESPONSE_RESULT_ITEM_ALREADY_OWNED = 7;
    public static final int BILLING_RESPONSE_RESULT_ITEM_NOT_OWNED = 8;
    public static final int BILLING_RESPONSE_RESULT_ITEM_UNAVAILABLE = 4;
    public static final int BILLING_RESPONSE_RESULT_OK = 0;
    public static final int BILLING_RESPONSE_RESULT_USER_CANCELED = 1;
    public static final String GET_SKU_DETAILS_ITEM_LIST = "ITEM_ID_LIST";
    public static final String GET_SKU_DETAILS_ITEM_TYPE_LIST = "ITEM_TYPE_LIST";
    public static final int IABHELPER_BAD_RESPONSE = -1002;
    public static final int IABHELPER_ERROR_BASE = -1000;
    public static final int IABHELPER_INVALID_CONSUMPTION = -1010;
    public static final int IABHELPER_MISSING_TOKEN = -1007;
    public static final int IABHELPER_REMOTE_EXCEPTION = -1001;
    public static final int IABHELPER_SEND_INTENT_FAILED = -1004;
    public static final int IABHELPER_SUBSCRIPTIONS_NOT_AVAILABLE = -1009;
    public static final int IABHELPER_UNKNOWN_ERROR = -1008;
    public static final int IABHELPER_UNKNOWN_PURCHASE_RESPONSE = -1006;
    public static final int IABHELPER_USER_CANCELLED = -1005;
    public static final int IABHELPER_VERIFICATION_FAILED = -1003;
    public static final String INAPP_CONTINUATION_TOKEN = "INAPP_CONTINUATION_TOKEN";
    public static final String ITEM_TYPE_INAPP = "inapp";
    public static final String ITEM_TYPE_SUBS = "subs";
    public static final String RESPONSE_BUY_INTENT = "BUY_INTENT";
    public static final String RESPONSE_CODE = "RESPONSE_CODE";
    public static final String RESPONSE_GET_SKU_DETAILS_LIST = "DETAILS_LIST";
    public static final String RESPONSE_INAPP_ITEM_LIST = "INAPP_PURCHASE_ITEM_LIST";
    public static final String RESPONSE_INAPP_PURCHASE_DATA = "INAPP_PURCHASE_DATA";
    public static final String RESPONSE_INAPP_PURCHASE_DATA_LIST = "INAPP_PURCHASE_DATA_LIST";
    public static final String RESPONSE_INAPP_SIGNATURE = "INAPP_DATA_SIGNATURE";
    public static final String RESPONSE_INAPP_SIGNATURE_LIST = "INAPP_DATA_SIGNATURE_LIST";
    private IOnActivityResult ion;
    Context mContext;
    OnIabPurchaseFinishedListener mPurchaseListener;
    String mPurchasingItemType;
    int mRequestCode;
    IInAppBillingService mService;
    ServiceConnection mServiceConn;
    String mSignatureBase64;
    boolean mDebugLog = false;
    String mDebugTag = "IabHelper";
    boolean mSetupDone = false;
    boolean mSubscriptionsSupported = false;
    boolean mAsyncInProgress = false;
    String mAsyncOperation = "";

    public interface OnConsumeFinishedListener {
        void onConsumeFinished(EtechInApp.Prchase prchase, IbResult ibResult);
    }

    public interface OnConsumeMultiFinishedListener {
        void onConsumeMultiFinished(List<EtechInApp.Prchase> list, List<IbResult> list2);
    }

    public interface OnIabPurchaseFinishedListener {
        void onIabPurchaseFinished(IbResult ibResult, EtechInApp.Prchase prchase);
    }

    public interface OnIabSetupFinishedListener {
        void onIabSetupFinished(IbResult ibResult);
    }

    public interface QueryInventoryFinishedListener {
        void onQueryInventoryFinished(IbResult ibResult, IBnventory iBnventory);
    }

    public IbHelper(Context ctx, String base64PublicKey) {
        this.mSignatureBase64 = null;
        this.mContext = ctx.getApplicationContext();
        this.mSignatureBase64 = base64PublicKey;
        logDebug("IAB helper created.");
    }

    public void enableDebugLogging(boolean enable, String tag) {
        this.mDebugLog = enable;
        this.mDebugTag = tag;
    }

    public void enableDebugLogging(boolean enable) {
        this.mDebugLog = enable;
    }

    public void startSetup(final OnIabSetupFinishedListener listener) {
        if (this.mSetupDone) {
            throw new IllegalStateException("IAB helper is already set up.");
        }
        logDebug("Starting in-app billing setup.");
        this.mServiceConn = new ServiceConnection() { // from class: anywheresoftware.b4a.objects.IbHelper.1
            @Override // android.content.ServiceConnection
            public void onServiceDisconnected(ComponentName name) {
                IbHelper.this.logDebug("Billing service disconnected.");
                IbHelper.this.mService = null;
            }

            @Override // android.content.ServiceConnection
            public void onServiceConnected(ComponentName name, IBinder service) {
                IbHelper.this.logDebug("Billing service connected.");
                IbHelper.this.mService = IInAppBillingService.Stub.asInterface(service);
                String packageName = IbHelper.this.mContext.getPackageName();
                try {
                    IbHelper.this.logDebug("Checking for in-app billing 3 support.");
                    int e = IbHelper.this.mService.isBillingSupported(3, packageName, IbHelper.ITEM_TYPE_INAPP);
                    if (e != 0) {
                        if (listener != null) {
                            listener.onIabSetupFinished(new IbResult(e, "Error checking for billing v3 support."));
                        }
                        IbHelper.this.mSubscriptionsSupported = false;
                        return;
                    }
                    IbHelper.this.logDebug("In-app billing version 3 supported for " + packageName);
                    int e2 = IbHelper.this.mService.isBillingSupported(3, packageName, IbHelper.ITEM_TYPE_SUBS);
                    if (e2 == 0) {
                        IbHelper.this.logDebug("Subscriptions AVAILABLE.");
                        IbHelper.this.mSubscriptionsSupported = true;
                    } else {
                        IbHelper.this.logDebug("Subscriptions NOT AVAILABLE. Response: " + e2);
                    }
                    IbHelper.this.mSetupDone = true;
                    if (listener != null) {
                        listener.onIabSetupFinished(new IbResult(0, "Setup successful."));
                    }
                } catch (RemoteException var5) {
                    if (listener != null) {
                        listener.onIabSetupFinished(new IbResult(IbHelper.IABHELPER_REMOTE_EXCEPTION, "RemoteException while setting up in-app billing."));
                    }
                    var5.printStackTrace();
                }
            }
        };
        Intent serviceIntent = new Intent("ir.cafebazaar.pardakht.InAppBillingService.BIND");
        serviceIntent.setPackage("com.farsitel.bazaar");
        if (!this.mContext.getPackageManager().queryIntentServices(serviceIntent, 0).isEmpty()) {
            this.mContext.bindService(serviceIntent, this.mServiceConn, 1);
        } else if (listener != null) {
            listener.onIabSetupFinished(new IbResult(3, "Billing service unavailable on device."));
        }
    }

    public void dispose() {
        logDebug("Disposing.");
        this.mSetupDone = false;
        if (this.mServiceConn != null) {
            logDebug("Unbinding from service.");
            if (this.mContext != null) {
                this.mContext.unbindService(this.mServiceConn);
            }
            this.mServiceConn = null;
            this.mService = null;
            this.mPurchaseListener = null;
        }
    }

    public boolean subscriptionsSupported() {
        return this.mSubscriptionsSupported;
    }

    public void launchPurchaseFlow(Activity act, String sku, String itemType, int requestCode, OnIabPurchaseFinishedListener listener, String extraData, BA ba) {
        checkSetupDone("launchPurchaseFlow");
        flagStartAsync("launchPurchaseFlow");
        if (itemType.equals(ITEM_TYPE_SUBS) && !this.mSubscriptionsSupported) {
            IbResult e2 = new IbResult(IABHELPER_SUBSCRIPTIONS_NOT_AVAILABLE, "Subscriptions are not available.");
            if (listener != null) {
                listener.onIabPurchaseFinished(e2, null);
            }
            flagEndAsync();
            return;
        }
        try {
            logDebug("Constructing buy intent for " + sku + ", item type: " + itemType);
            Bundle e = this.mService.getBuyIntent(3, this.mContext.getPackageName(), sku, itemType, extraData);
            int result1 = getResponseCodeFromBundle(e);
            if (result1 != 0) {
                logError("Unable to buy item, Error response: " + getResponseDesc(result1));
                IbResult pendingIntent1 = new IbResult(result1, "Unable to buy item");
                if (listener != null) {
                    listener.onIabPurchaseFinished(pendingIntent1, null);
                }
                flagEndAsync();
                return;
            }
            PendingIntent pendingIntent = (PendingIntent) e.getParcelable(RESPONSE_BUY_INTENT);
            this.mRequestCode = requestCode;
            this.mPurchaseListener = listener;
            this.mPurchasingItemType = itemType;
            this.ion = new IOnActivityResult() { // from class: anywheresoftware.b4a.objects.IbHelper.2
                @Override // anywheresoftware.b4a.IOnActivityResult
                public void ResultArrived(int resultCode, Intent intent) {
                    IbHelper.this.handleActivityResult(IbHelper.this.mRequestCode, resultCode, intent);
                }
            };
            try {
                ba.startActivityForResult(this.ion, null);
            } catch (NullPointerException e3) {
            }
            BA.SharedProcessBA sba = ba.sharedProcessBA;
            try {
                Field e1 = BA.SharedProcessBA.class.getDeclaredField("onActivityResultCode");
                e1.setAccessible(true);
                this.mRequestCode = e1.getInt(sba) - 1;
                BA.Log("requestCode = " + this.mRequestCode);
                IntentSender intentSender = pendingIntent.getIntentSender();
                int i = this.mRequestCode;
                Intent intent = new Intent();
                Integer num = 0;
                int iIntValue = num.intValue();
                Integer num2 = 0;
                int iIntValue2 = num2.intValue();
                Integer num3 = 0;
                act.startIntentSenderForResult(intentSender, i, intent, iIntValue, iIntValue2, num3.intValue());
            } catch (Exception var13) {
                throw new RuntimeException(var13);
            }
        } catch (IntentSender.SendIntentException var15) {
            logError("SendIntentException while launching purchase flow for sku " + sku);
            var15.printStackTrace();
            IbResult result = new IbResult(IABHELPER_SEND_INTENT_FAILED, "Failed to send intent.");
            if (listener != null) {
                listener.onIabPurchaseFinished(result, null);
            }
            flagEndAsync();
        } catch (RemoteException var16) {
            logError("RemoteException while launching purchase flow for sku " + sku);
            var16.printStackTrace();
            IbResult result2 = new IbResult(IABHELPER_REMOTE_EXCEPTION, "Remote exception while starting purchase flow");
            if (listener != null) {
                listener.onIabPurchaseFinished(result2, null);
            }
            flagEndAsync();
        }
    }

    public boolean handleActivityResult(int requestCode, int resultCode, Intent data) {
        BA.Log("Arrived: " + requestCode + ", " + this.mRequestCode);
        if (requestCode != this.mRequestCode) {
            return false;
        }
        checkSetupDone("handleActivityResult");
        flagEndAsync();
        if (data == null) {
            logError("Null data in IAB activity result.");
            IbResult responseCode1 = new IbResult(IABHELPER_BAD_RESPONSE, "Null data in IAB result");
            if (this.mPurchaseListener != null) {
                this.mPurchaseListener.onIabPurchaseFinished(responseCode1, null);
            }
            return true;
        }
        int responseCode = getResponseCodeFromIntent(data);
        String purchaseData = data.getStringExtra(RESPONSE_INAPP_PURCHASE_DATA);
        String dataSignature = data.getStringExtra(RESPONSE_INAPP_SIGNATURE);
        if (resultCode == -1 && responseCode == 0) {
            logDebug("Successful resultcode from purchase activity.");
            logDebug("Purchase data: " + purchaseData);
            logDebug("Data signature: " + dataSignature);
            logDebug("Extras: " + data.getExtras());
            logDebug("Expected item type: " + this.mPurchasingItemType);
            if (purchaseData == null || dataSignature == null) {
                logError("BUG: either purchaseData or dataSignature is null.");
                logDebug("Extras: " + data.getExtras().toString());
                IbResult result = new IbResult(IABHELPER_UNKNOWN_ERROR, "IAB returned null purchaseData or dataSignature");
                if (this.mPurchaseListener != null) {
                    this.mPurchaseListener.onIabPurchaseFinished(result, null);
                }
                return true;
            }
            try {
                EtechInApp.Prchase result2 = new EtechInApp.Prchase(this.mPurchasingItemType, purchaseData, dataSignature);
                String e = result2.getProductId();
                if (!IBSecurity.verifyPurchase(this.mSignatureBase64, purchaseData, dataSignature)) {
                    logError("Purchase signature verification FAILED for sku " + e);
                    IbResult result1 = new IbResult(IABHELPER_VERIFICATION_FAILED, "Signature verification failed for Product ID " + e);
                    if (this.mPurchaseListener != null) {
                        this.mPurchaseListener.onIabPurchaseFinished(result1, result2);
                    }
                    return true;
                }
                logDebug("Purchase signature successfully verified.");
                if (this.mPurchaseListener != null) {
                    this.mPurchaseListener.onIabPurchaseFinished(new IbResult(0, "Success"), result2);
                }
            } catch (JSONException var10) {
                logError("Failed to parse purchase data.");
                var10.printStackTrace();
                IbResult result12 = new IbResult(IABHELPER_BAD_RESPONSE, "Failed to parse purchase data.");
                if (this.mPurchaseListener != null) {
                    this.mPurchaseListener.onIabPurchaseFinished(result12, null);
                }
                return true;
            }
        } else if (resultCode == -1) {
            logDebug("Result code was OK but in-app billing response was not OK: " + getResponseDesc(responseCode));
            if (this.mPurchaseListener != null) {
                IbResult result3 = new IbResult(responseCode, "Problem purchashing item.");
                this.mPurchaseListener.onIabPurchaseFinished(result3, null);
            }
        } else if (resultCode == 0) {
            logDebug("Purchase canceled - Response: " + getResponseDesc(responseCode));
            IbResult result4 = new IbResult(IABHELPER_USER_CANCELLED, "User canceled.");
            if (this.mPurchaseListener != null) {
                this.mPurchaseListener.onIabPurchaseFinished(result4, null);
            }
        } else {
            logError("Purchase failed. Result code: " + Integer.toString(resultCode) + ". Response: " + getResponseDesc(responseCode));
            IbResult result5 = new IbResult(IABHELPER_UNKNOWN_PURCHASE_RESPONSE, "Unknown purchase response.");
            if (this.mPurchaseListener != null) {
                this.mPurchaseListener.onIabPurchaseFinished(result5, null);
            }
        }
        return true;
    }

    public IBnventory queryInventory(boolean querySkuDetails, List<String> moreSkus) throws IbException {
        return queryInventory(querySkuDetails, moreSkus, null);
    }

    public IBnventory queryInventory(boolean querySkuDetails, List<String> moreItemSkus, List<String> moreSubsSkus) throws IbException {
        int r;
        int r2;
        checkSetupDone("queryInventory");
        try {
            IBnventory e = new IBnventory();
            int r3 = queryPurchases(e, ITEM_TYPE_INAPP);
            if (r3 != 0) {
                throw new IbException(r3, "Error refreshing inventory (querying owned items).");
            }
            if (querySkuDetails && (r2 = querySkuDetails(ITEM_TYPE_INAPP, e, moreItemSkus)) != 0) {
                throw new IbException(r2, "Error refreshing inventory (querying prices of items).");
            }
            if (this.mSubscriptionsSupported) {
                int r4 = queryPurchases(e, ITEM_TYPE_SUBS);
                if (r4 != 0) {
                    throw new IbException(r4, "Error refreshing inventory (querying owned subscriptions).");
                }
                if (querySkuDetails && (r = querySkuDetails(ITEM_TYPE_SUBS, e, moreItemSkus)) != 0) {
                    throw new IbException(r, "Error refreshing inventory (querying prices of subscriptions).");
                }
            }
            return e;
        } catch (RemoteException var6) {
            throw new IbException(IABHELPER_REMOTE_EXCEPTION, "Remote exception while refreshing inventory.", var6);
        } catch (JSONException var7) {
            throw new IbException(IABHELPER_BAD_RESPONSE, "Error parsing JSON response while refreshing inventory.", var7);
        }
    }

    public void queryInventoryAsync(final boolean querySkuDetails, final List<String> moreSkus, final QueryInventoryFinishedListener listener) {
        final Handler handler = new Handler();
        checkSetupDone("queryInventory");
        flagStartAsync("refresh inventory");
        new Thread(new Runnable() { // from class: anywheresoftware.b4a.objects.IbHelper.3
            @Override // java.lang.Runnable
            public void run() {
                throw new Error("Unresolved compilation problems: \n\tThe final local variable inv cannot be assigned. It must be blank and not using a compound assignment\n\tThe final local variable result cannot be assigned. It must be blank and not using a compound assignment\n");
            }
        }).start();
    }

    public void queryInventoryAsync(QueryInventoryFinishedListener listener) {
        queryInventoryAsync(true, null, listener);
    }

    public void queryInventoryAsync(boolean querySkuDetails, QueryInventoryFinishedListener listener) {
        queryInventoryAsync(querySkuDetails, null, listener);
    }

    void consume(EtechInApp.Prchase itemInfo) throws IbException {
        checkSetupDone("consume");
        itemInfo.mItemType.equals(ITEM_TYPE_INAPP);
        try {
            String e = itemInfo.getToken();
            String sku = itemInfo.getProductId();
            if (e != null && !e.equals("")) {
                logDebug("Consuming sku: " + sku + ", token: " + e);
                int response = this.mService.consumePurchase(3, this.mContext.getPackageName(), e);
                if (response == 0) {
                    logDebug("Successfully consumed sku: " + sku);
                    return;
                } else {
                    logDebug("Error consuming consuming sku " + sku + ". " + getResponseDesc(response));
                    throw new IbException(response, "Error consuming sku " + sku);
                }
            }
            logError("Can't consume " + sku + ". No token.");
            throw new IbException(IABHELPER_MISSING_TOKEN, "PurchaseInfo is missing token for Product ID: " + sku + " " + itemInfo);
        } catch (RemoteException var5) {
            throw new IbException(IABHELPER_REMOTE_EXCEPTION, "Remote exception while consuming. PurchaseInfo: " + itemInfo, var5);
        }
    }

    public void consumeAsync(EtechInApp.Prchase purchase, OnConsumeFinishedListener listener) {
        checkSetupDone("consume");
        ArrayList purchases = new ArrayList();
        purchases.add(purchase);
        consumeAsyncInternal(purchases, listener, null);
    }

    public void consumeAsync(List<EtechInApp.Prchase> purchases, OnConsumeMultiFinishedListener listener) {
        checkSetupDone("consume");
        consumeAsyncInternal(purchases, null, listener);
    }

    public static String getResponseDesc(int code) {
        String[] iab_msgs = "0:OK/1:User Canceled/2:Unknown/3:Billing Unavailable/4:Item unavailable/5:Developer Error/6:Error/7:Item Already Owned/8:Item not owned/9:User not logged in".split("/");
        String[] iabhelper_msgs = "0:OK/-1001:Remote exception during initialization/-1002:Bad response received/-1003:Purchase signature verification failed/-1004:Send intent failed/-1005:User cancelled/-1006:Unknown purchase response/-1007:Missing token/-1008:Unknown error/-1009:Subscriptions not available/-1010:Invalid consumption attempt".split("/");
        if (code > -1000) {
            return (code < 0 || code >= iab_msgs.length) ? String.valueOf(String.valueOf(code)) + ":Unknown" : iab_msgs[code];
        }
        int index = (-1000) - code;
        return (index < 0 || index >= iabhelper_msgs.length) ? String.valueOf(String.valueOf(code)) + ":Unknown IAB Helper Error" : iabhelper_msgs[index];
    }

    void checkSetupDone(String operation) {
        if (!this.mSetupDone) {
            logError("Illegal state for operation (" + operation + "): IAB helper is not set up.");
            throw new IllegalStateException("IAB helper is not set up. Can't perform operation: " + operation);
        }
    }

    int getResponseCodeFromBundle(Bundle b) {
        Object o = b.get(RESPONSE_CODE);
        if (o == null) {
            logDebug("Bundle with null response code, assuming OK (known issue)");
            return 0;
        }
        if (o instanceof Integer) {
            return ((Integer) o).intValue();
        }
        if (o instanceof Long) {
            return (int) ((Long) o).longValue();
        }
        logError("Unexpected type for bundle response code.");
        logError(o.getClass().getName());
        throw new RuntimeException("Unexpected type for bundle response code: " + o.getClass().getName());
    }

    int getResponseCodeFromIntent(Intent i) {
        Object o = i.getExtras().get(RESPONSE_CODE);
        if (o == null) {
            logError("Intent with no response code, assuming OK (known issue)");
            return 0;
        }
        if (o instanceof Integer) {
            return ((Integer) o).intValue();
        }
        if (o instanceof Long) {
            return (int) ((Long) o).longValue();
        }
        logError("Unexpected type for intent response code.");
        logError(o.getClass().getName());
        throw new RuntimeException("Unexpected type for intent response code: " + o.getClass().getName());
    }

    void flagStartAsync(String operation) {
        if (this.mAsyncInProgress) {
            throw new IllegalStateException("Can't start async operation (" + operation + ") because another async operation(" + this.mAsyncOperation + ") is in progress.");
        }
        this.mAsyncOperation = operation;
        this.mAsyncInProgress = true;
        logDebug("Starting async operation: " + operation);
    }

    void flagEndAsync() {
        logDebug("Ending async operation: " + this.mAsyncOperation);
        this.mAsyncOperation = "";
        this.mAsyncInProgress = false;
    }

    int queryPurchases(IBnventory inv, String itemType) throws JSONException, IbException, RemoteException {
        logDebug("Querying owned items, item type: " + itemType);
        logDebug("Package name: " + this.mContext.getPackageName());
        boolean verificationFailed = false;
        String continueToken = null;
        do {
            logDebug("Calling getPurchases with continuation token: " + continueToken);
            Bundle ownedItems = this.mService.getPurchases(3, this.mContext.getPackageName(), itemType, continueToken);
            int response = getResponseCodeFromBundle(ownedItems);
            logDebug("Owned items response: " + String.valueOf(response));
            if (response != 0) {
                logDebug("getPurchases() failed: " + getResponseDesc(response));
                return response;
            }
            if (!ownedItems.containsKey(RESPONSE_INAPP_ITEM_LIST) || !ownedItems.containsKey(RESPONSE_INAPP_PURCHASE_DATA_LIST) || !ownedItems.containsKey(RESPONSE_INAPP_SIGNATURE_LIST)) {
                logError("Bundle returned from getPurchases() doesn't contain required fields.");
                return IABHELPER_BAD_RESPONSE;
            }
            ArrayList ownedSkus = ownedItems.getStringArrayList(RESPONSE_INAPP_ITEM_LIST);
            ArrayList purchaseDataList = ownedItems.getStringArrayList(RESPONSE_INAPP_PURCHASE_DATA_LIST);
            ArrayList signatureList = ownedItems.getStringArrayList(RESPONSE_INAPP_SIGNATURE_LIST);
            for (int i = 0; i < purchaseDataList.size(); i++) {
                String purchaseData = purchaseDataList.get(i);
                String signature = signatureList.get(i);
                String sku = ownedSkus.get(i);
                if (IBSecurity.verifyPurchase(this.mSignatureBase64, purchaseData, signature)) {
                    logDebug("Sku is owned: " + sku);
                    EtechInApp.Prchase purchase = new EtechInApp.Prchase(itemType, purchaseData, signature);
                    if (TextUtils.isEmpty(purchase.getToken())) {
                        logWarn("BUG: empty/null token!");
                        logDebug("Purchase data: " + purchaseData);
                    }
                    inv.addPurchase(purchase);
                } else {
                    logWarn("Purchase signature verification **FAILED**. Not adding item.");
                    logDebug("   Purchase data: " + purchaseData);
                    logDebug("   Signature: " + signature);
                    if (itemType.equals(ITEM_TYPE_INAPP)) {
                        consume(new EtechInApp.Prchase(itemType, purchaseData, signature));
                    }
                    verificationFailed = true;
                }
            }
            continueToken = ownedItems.getString(INAPP_CONTINUATION_TOKEN);
            logDebug("Continuation token: " + continueToken);
        } while (!TextUtils.isEmpty(continueToken));
        return verificationFailed ? IABHELPER_VERIFICATION_FAILED : 0;
    }

    int querySkuDetails(String itemType, IBnventory inv, List<String> moreSkus) throws JSONException, RemoteException {
        logDebug("Querying SKU details.");
        ArrayList skuList = new ArrayList();
        skuList.addAll(inv.getAllOwnedSkus(itemType));
        if (moreSkus != null) {
            skuList.addAll(moreSkus);
        }
        if (skuList.size() == 0) {
            logDebug("queryPrices: nothing to do because there are no SKUs.");
            return 0;
        }
        Bundle querySkus = new Bundle();
        querySkus.putStringArrayList(GET_SKU_DETAILS_ITEM_LIST, skuList);
        Bundle skuDetails = this.mService.getSkuDetails(3, this.mContext.getPackageName(), itemType, querySkus);
        if (!skuDetails.containsKey(RESPONSE_GET_SKU_DETAILS_LIST)) {
            int responseList1 = getResponseCodeFromBundle(skuDetails);
            if (responseList1 != 0) {
                logDebug("getSkuDetails() failed: " + getResponseDesc(responseList1));
                return responseList1;
            }
            logError("getSkuDetails() returned a bundle with neither an error nor a detail list.");
            return IABHELPER_BAD_RESPONSE;
        }
        ArrayList responseList = skuDetails.getStringArrayList(RESPONSE_GET_SKU_DETAILS_LIST);
        Iterator var9 = responseList.iterator();
        while (var9.hasNext()) {
            String thisResponse = var9.next();
            SkDetails d = new SkDetails(itemType, thisResponse);
            logDebug("Got sku details: " + d);
            inv.addSkuDetails(d);
        }
        return 0;
    }

    void consumeAsyncInternal(final List<EtechInApp.Prchase> purchases, final OnConsumeFinishedListener singleListener, final OnConsumeMultiFinishedListener multiListener) {
        final Handler handler = new Handler();
        flagStartAsync("consume");
        new Thread(new Runnable() { // from class: anywheresoftware.b4a.objects.IbHelper.4
            @Override // java.lang.Runnable
            public void run() {
                final ArrayList results = new ArrayList();
                for (EtechInApp.Prchase purchase : purchases) {
                    try {
                        IbHelper.this.consume(purchase);
                        results.add(new IbResult(0, "Successful consume of Product Id " + purchase.getProductId()));
                    } catch (IbException var5) {
                        results.add(var5.getResult());
                    }
                }
                IbHelper.this.flagEndAsync();
                if (singleListener != null) {
                    Handler handler2 = handler;
                    final OnConsumeFinishedListener onConsumeFinishedListener = singleListener;
                    final List list = purchases;
                    handler2.post(new Runnable() { // from class: anywheresoftware.b4a.objects.IbHelper.4.1
                        @Override // java.lang.Runnable
                        public void run() {
                            onConsumeFinishedListener.onConsumeFinished((EtechInApp.Prchase) list.get(0), (IbResult) results.get(0));
                        }
                    });
                }
                if (multiListener != null) {
                    Handler handler3 = handler;
                    final OnConsumeMultiFinishedListener onConsumeMultiFinishedListener = multiListener;
                    final List list2 = purchases;
                    handler3.post(new Runnable() { // from class: anywheresoftware.b4a.objects.IbHelper.4.2
                        @Override // java.lang.Runnable
                        public void run() {
                            onConsumeMultiFinishedListener.onConsumeMultiFinished(list2, results);
                        }
                    });
                }
            }
        }).start();
    }

    void logDebug(String msg) {
        if (this.mDebugLog) {
            BA.Log(msg);
        }
    }

    void logError(String msg) {
        if (this.mDebugLog) {
            BA.LogError(msg);
        }
    }

    void logWarn(String msg) {
        if (this.mDebugLog) {
            BA.Log(msg);
        }
    }
}

package anywheresoftware.b4a.objects;

import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.inappbilling3.EtechInApp;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@BA.Hide
/* loaded from: classes.dex */
public class IBnventory {
    public Map<String, SkDetails> mSkuMap = new HashMap();
    public Map<String, EtechInApp.Prchase> mPurchaseMap = new HashMap();

    public SkDetails getSkuDetails(String sku) {
        return this.mSkuMap.get(sku);
    }

    public EtechInApp.Prchase getPurchase(String sku) {
        return this.mPurchaseMap.get(sku);
    }

    public boolean hasPurchase(String sku) {
        return this.mPurchaseMap.containsKey(sku);
    }

    public boolean hasDetails(String sku) {
        return this.mSkuMap.containsKey(sku);
    }

    public void erasePurchase(String sku) {
        if (this.mPurchaseMap.containsKey(sku)) {
            this.mPurchaseMap.remove(sku);
        }
    }

    List<String> getAllOwnedSkus() {
        return new ArrayList(this.mPurchaseMap.keySet());
    }

    List<String> getAllOwnedSkus(String itemType) {
        ArrayList result = new ArrayList();
        for (EtechInApp.Prchase p : this.mPurchaseMap.values()) {
            if (p.getItemType().equals(itemType)) {
                result.add(p.getProductId());
            }
        }
        return result;
    }

    List<EtechInApp.Prchase> getAllPurchases() {
        return new ArrayList(this.mPurchaseMap.values());
    }

    void addSkuDetails(SkDetails d) {
        this.mSkuMap.put(d.getSku(), d);
    }

    void addPurchase(EtechInApp.Prchase p) {
        this.mPurchaseMap.put(p.getProductId(), p);
    }
}

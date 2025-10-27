package ir.tapsell.sdk.advertiser;

import ir.tapsell.sdk.TapsellAd;
import ir.tapsell.sdk.models.responseModels.subModels.KeyValuePair;
import ir.tapsell.sdk.models.responseModels.subModels.VastTrackingData;
import ir.tapsell.sdk.models.wrappers.DirectCreativeWrapper;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public class d {
    private void d(VastTrackingData vastTrackingData) {
        if (vastTrackingData.isFirstQuartileTrackerReported()) {
            return;
        }
        vastTrackingData.setFirstQuartileTrackerReported(true);
        List<String> firstQuartileTrackerUrls = vastTrackingData.getFirstQuartileTrackerUrls();
        if (firstQuartileTrackerUrls == null) {
            return;
        }
        for (int i8 = 0; i8 < firstQuartileTrackerUrls.size(); i8++) {
            d6.b.f(firstQuartileTrackerUrls.get(i8));
        }
    }

    private void e(VastTrackingData vastTrackingData, int i8, int i9) throws NumberFormatException {
        Iterator<KeyValuePair<String, String>> it = vastTrackingData.getProgressTrackingUrls().iterator();
        while (it.hasNext()) {
            KeyValuePair<String, String> next = it.next();
            if (next != null && next.getFirst() != null) {
                if (next.getFirst().matches("[0-9]{2}:[0-9]{2}:[0-9]{2}.[0-9]{3}")) {
                    String[] strArrSplit = next.getFirst().split("\\.");
                    String[] strArrSplit2 = strArrSplit[0].split(":");
                    int i10 = Integer.parseInt(strArrSplit[1]);
                    int i11 = Integer.parseInt(strArrSplit2[0]);
                    if (i8 >= i10 + (Integer.parseInt(strArrSplit2[2]) * 1000) + (Integer.parseInt(strArrSplit2[1]) * 60000) + (i11 * 3600000)) {
                        f(next.getSecond());
                        it.remove();
                        return;
                    }
                    return;
                }
                if (next.getFirst().matches("[0-9]{2}:[0-9]{2}:[0-9]{2}")) {
                    String[] strArrSplit3 = next.getFirst().split(":");
                    int i12 = Integer.parseInt(strArrSplit3[0]);
                    if (i8 >= (Integer.parseInt(strArrSplit3[2]) * 1000) + (Integer.parseInt(strArrSplit3[1]) * 60000) + (i12 * 3600000)) {
                        f(next.getSecond());
                        it.remove();
                        return;
                    }
                    return;
                }
                if (next.getFirst().matches("[0-9]+%")) {
                    if (i9 >= Integer.parseInt(next.getFirst().replace("%", ""))) {
                        f(next.getSecond());
                        it.remove();
                        return;
                    }
                    return;
                }
            }
        }
    }

    private void f(String str) {
        if (str != null) {
            d6.b.f(str);
        }
    }

    private void g(List<String> list) {
        if (list != null) {
            for (int i8 = 0; i8 < list.size(); i8++) {
                d6.b.f(list.get(i8));
            }
        }
    }

    private void i(VastTrackingData vastTrackingData) {
        if (vastTrackingData.isMidpointTrackerReported()) {
            return;
        }
        vastTrackingData.setMidpointTrackerReported(true);
        List<String> midpointTrackerUrls = vastTrackingData.getMidpointTrackerUrls();
        if (midpointTrackerUrls == null) {
            return;
        }
        for (int i8 = 0; i8 < midpointTrackerUrls.size(); i8++) {
            d6.b.f(midpointTrackerUrls.get(i8));
        }
    }

    private void l(VastTrackingData vastTrackingData) {
        if (vastTrackingData.isStartTrackerReported()) {
            return;
        }
        vastTrackingData.setStartTrackerReported(true);
        List<String> startTrackerUrls = vastTrackingData.getStartTrackerUrls();
        if (startTrackerUrls == null) {
            return;
        }
        for (int i8 = 0; i8 < startTrackerUrls.size(); i8++) {
            d6.b.f(startTrackerUrls.get(i8));
        }
    }

    private void n(VastTrackingData vastTrackingData) {
        if (vastTrackingData.isThirdQuartileTrackerReported()) {
            return;
        }
        vastTrackingData.setThirdQuartileTrackerReported(true);
        List<String> thirdQuartileTrackerUrls = vastTrackingData.getThirdQuartileTrackerUrls();
        if (thirdQuartileTrackerUrls == null) {
            return;
        }
        for (int i8 = 0; i8 < thirdQuartileTrackerUrls.size(); i8++) {
            d6.b.f(thirdQuartileTrackerUrls.get(i8));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected VastTrackingData a(TapsellAd tapsellAd) {
        if (tapsellAd == null || tapsellAd.getAd() == null || tapsellAd.getAd().getCreative() == 0 || ((DirectCreativeWrapper) tapsellAd.getAd().getCreative()).getVastTrackingData() == null) {
            return null;
        }
        return ((DirectCreativeWrapper) tapsellAd.getAd().getCreative()).getVastTrackingData();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void b(int i8, TapsellAd tapsellAd, int i9) {
        if (tapsellAd == null || tapsellAd.getAd() == null || tapsellAd.getAd().getCreative() == 0 || ((DirectCreativeWrapper) tapsellAd.getAd().getCreative()).getVastTrackingData() == null) {
            return;
        }
        VastTrackingData vastTrackingData = ((DirectCreativeWrapper) tapsellAd.getAd().getCreative()).getVastTrackingData();
        if (i8 >= 0) {
            l(vastTrackingData);
        }
        if (i8 >= 25) {
            d(vastTrackingData);
        }
        if (i8 >= 50) {
            i(vastTrackingData);
        }
        if (i8 >= 75) {
            n(vastTrackingData);
        }
        int i10 = (i9 * i8) / 100;
        if (vastTrackingData.getProgressTrackingUrls() == null || vastTrackingData.getProgressTrackingUrls().size() <= 0) {
            return;
        }
        e(vastTrackingData, i10, i8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void c(TapsellAd tapsellAd, boolean z8) {
        if (z8 && tapsellAd != null && tapsellAd.getAd() != null && tapsellAd.getAd().getCreative() != 0 && ((DirectCreativeWrapper) tapsellAd.getAd().getCreative()).getVastTrackingData() != null) {
            VastTrackingData vastTrackingData = ((DirectCreativeWrapper) tapsellAd.getAd().getCreative()).getVastTrackingData();
            if (!vastTrackingData.isCompleteTrackerReported() && vastTrackingData.getCompleteTrackerUrls() != null && vastTrackingData.getCompleteTrackerUrls().size() > 0) {
                g(vastTrackingData.getCompleteTrackerUrls());
                ((DirectCreativeWrapper) tapsellAd.getAd().getCreative()).getVastTrackingData().setCompleteTrackerReported(true);
            }
        }
        if (!z8 || tapsellAd == null || tapsellAd.getAd() == null) {
            return;
        }
        tapsellAd.getAd().reportAdIsDone();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void h(TapsellAd tapsellAd) {
        if (tapsellAd == null || tapsellAd.getAd() == null || tapsellAd.getAd().getCreative() == 0 || ((DirectCreativeWrapper) tapsellAd.getAd().getCreative()).getVastTrackingData() == null) {
            return;
        }
        VastTrackingData vastTrackingData = ((DirectCreativeWrapper) tapsellAd.getAd().getCreative()).getVastTrackingData();
        if (vastTrackingData.getReplayTrackerUrls() == null || vastTrackingData.getReplayTrackerUrls().size() <= 0) {
            return;
        }
        m(vastTrackingData.getReplayTrackerUrls());
    }

    protected void j(List<String> list) {
        if (list != null) {
            for (int i8 = 0; i8 < list.size(); i8++) {
                d6.b.f(list.get(i8));
            }
        }
    }

    protected void k(TapsellAd tapsellAd) {
        VastTrackingData vastTrackingDataA = a(tapsellAd);
        if (vastTrackingDataA == null || vastTrackingDataA.getSkipTrackerUrls() == null) {
            return;
        }
        for (int i8 = 0; i8 < vastTrackingDataA.getSkipTrackerUrls().size(); i8++) {
            d6.b.f(vastTrackingDataA.getSkipTrackerUrls().get(i8));
        }
        vastTrackingDataA.setSkipTrackerReported(true);
    }

    protected void m(List<String> list) {
        if (list != null) {
            for (int i8 = 0; i8 < list.size(); i8++) {
                d6.b.f(list.get(i8));
                System.out.println("WebServices.callUrl(" + list.get(i8) + ")");
            }
        }
    }

    protected void o(List<String> list) {
        if (list != null) {
            for (int i8 = 0; i8 < list.size(); i8++) {
                d6.b.f(list.get(i8));
            }
        }
    }
}

package org.chromium.support_lib_boundary;

/* loaded from: classes.dex */
public interface ServiceWorkerWebSettingsBoundaryInterface {
    boolean getAllowContentAccess();

    boolean getAllowFileAccess();

    boolean getBlockNetworkLoads();

    int getCacheMode();

    void setAllowContentAccess(boolean z8);

    void setAllowFileAccess(boolean z8);

    void setBlockNetworkLoads(boolean z8);

    void setCacheMode(int i8);
}

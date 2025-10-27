package ir.tapsell.sdk.models.requestModels.userExtraInfo;

import e3.c;
import java.util.List;

/* loaded from: classes.dex */
public class UserExtraInfo {

    @c("adInfo")
    private AdInfo adInfo;

    @c("androidId")
    private String androidId;

    @c("appVersionCode")
    private int appVersionCode;

    @c("appVersionName")
    private String appVersionName;

    @c("carrier")
    private String carrier;

    @c("cellList")
    public List<CellInfo> cellList;

    @c("customerUserId")
    private String customerUserId;

    @c("dataAvailability")
    private boolean dataAvailability;

    @c("deviceBrand")
    private String deviceBrand;

    @c("deviceLanguage")
    private String deviceLanguage;

    @c("deviceManufacturer")
    private String deviceManufacturer;

    @c("deviceModel")
    private String deviceModel;

    @c("geoList")
    public List<GeoInfo> geoList;

    @c("imei")
    private String imei;

    @c("isRooted")
    private boolean isRooted;

    @c("networkType")
    private int networkType;

    @c("npa")
    private boolean npa;

    @c("os")
    private String os;

    @c("screenDensity")
    private float screenDensity;

    @c("screenHeight")
    private int screenHeight;

    @c("screenOrientation")
    private int screenOrientation;

    @c("screenRealTimeOrientation")
    private int screenRealTimeOrientation;

    @c("screenWidth")
    private int screenWidth;

    @c("userId")
    private String userId;

    @c("wifiList")
    public List<WifiInfo> wifiList;

    public AdInfo getAdInfo() {
        return this.adInfo;
    }

    public String getAndroidId() {
        String str = this.androidId;
        return str == null ? "" : str;
    }

    public int getAppVersionCode() {
        return this.appVersionCode;
    }

    public String getAppVersionName() {
        String str = this.appVersionName;
        return str == null ? "" : str;
    }

    public String getCarrier() {
        String str = this.carrier;
        return str == null ? "" : str;
    }

    public String getCustomerUserId() {
        String str = this.customerUserId;
        return str == null ? "" : str;
    }

    public boolean getDataAvailability() {
        return this.dataAvailability;
    }

    public String getDeviceBrand() {
        String str = this.deviceBrand;
        return str == null ? "" : str;
    }

    public String getDeviceLanguage() {
        String str = this.deviceLanguage;
        return str == null ? "" : str;
    }

    public String getDeviceManufacturer() {
        String str = this.deviceManufacturer;
        return str == null ? "" : str;
    }

    public String getDeviceModel() {
        String str = this.deviceModel;
        return str == null ? "" : str;
    }

    public String getImei() {
        String str = this.imei;
        return str == null ? "" : str;
    }

    public int getNetworkType() {
        return this.networkType;
    }

    public boolean getNpa() {
        return this.npa;
    }

    public String getOs() {
        String str = this.os;
        return str == null ? "" : str;
    }

    public boolean getRooted() {
        return this.isRooted;
    }

    public float getScreenDensity() {
        return this.screenDensity;
    }

    public int getScreenHeight() {
        return this.screenHeight;
    }

    public int getScreenOrientation() {
        return this.screenOrientation;
    }

    public int getScreenRealTimeOrientation() {
        return this.screenRealTimeOrientation;
    }

    public int getScreenWidth() {
        return this.screenWidth;
    }

    public String getUserId() {
        String str = this.userId;
        return str == null ? "" : str;
    }

    public void setAdInfo(AdInfo adInfo) {
        this.adInfo = adInfo;
    }

    public void setAndroidId(String str) {
        this.androidId = str;
    }

    public void setAppVersionCode(int i8) {
        this.appVersionCode = i8;
    }

    public void setAppVersionName(String str) {
        this.appVersionName = str;
    }

    public void setCarrier(String str) {
        this.carrier = str;
    }

    public void setCustomerUserId(String str) {
        this.customerUserId = str;
    }

    public void setDataAvailability(boolean z8) {
        this.dataAvailability = z8;
    }

    public void setDeviceBrand(String str) {
        this.deviceBrand = str;
    }

    public void setDeviceLanguage(String str) {
        this.deviceLanguage = str;
    }

    public void setDeviceManufacturer(String str) {
        this.deviceManufacturer = str;
    }

    public void setDeviceModel(String str) {
        this.deviceModel = str;
    }

    public void setImei(String str) {
        this.imei = str;
    }

    public void setNetworkType(int i8) {
        this.networkType = i8;
    }

    public void setNpa(boolean z8) {
        this.npa = z8;
    }

    public void setOs(String str) {
        this.os = str;
    }

    public void setRooted(boolean z8) {
        this.isRooted = z8;
    }

    public void setScreenDensity(float f8) {
        this.screenDensity = f8;
    }

    public void setScreenHeight(int i8) {
        this.screenHeight = i8;
    }

    public void setScreenOrientation(int i8) {
        this.screenOrientation = i8;
    }

    public void setScreenRealTimeOrientation(int i8) {
        this.screenRealTimeOrientation = i8;
    }

    public void setScreenWidth(int i8) {
        this.screenWidth = i8;
    }

    public void setUserId(String str) {
        this.userId = str;
    }
}

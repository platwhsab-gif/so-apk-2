package ir.tapsell.sdk.sentry.model.contexts;

import e3.c;

/* loaded from: classes.dex */
public class DeviceContextModel {

    @c("arch")
    private String architecture;

    @c("battery_level")
    private float batteryLevel;

    @c("boot_time")
    private String bootTime;

    @c("brand")
    private String brand;

    @c("charging")
    private boolean charging;

    @c("external_free_storage")
    private long externalFreeStorage;

    @c("external_storage_size")
    private long externalStorageSize;

    @c("family")
    private String family;

    @c("free_memory")
    private long freeMemory;

    @c("free_storage")
    private long freeStorage;

    @c("low_memory")
    private boolean lowMemory;

    @c("manufacturer")
    private String manufacturer;

    @c("memory_size")
    private long memorySize;

    @c("model")
    private String model;

    @c("model_id")
    private String modelId;

    @c("name")
    private String name;

    @c("online")
    private boolean online;

    @c("orientation")
    private String orientation;

    @c("screen_density")
    private float screenDensity;

    @c("screen_dpi")
    private int screenDpi;

    @c("screen_resolution")
    private String screenResolution;

    @c("simulator")
    private boolean simulator;

    @c("storage_size")
    private long storageSize;

    @c("timezone")
    private String timezone;

    @c("usable_memory")
    private long usableMemory;

    public static class Builder {
        private String architecture;
        private float batteryLevel;
        private String bootTime;
        private String brand;
        private boolean charging;
        private long externalFreeStorage;
        private long externalStorageSize;
        private String family;
        private long freeMemory;
        private long freeStorage;
        private boolean lowMemory;
        private String manufacturer;
        private long memorySize;
        private String model;
        private String modelId;
        private String name;
        private boolean online;
        private String orientation;
        private float screenDensity;
        private int screenDpi;
        private String screenResolution;
        private boolean simulator;
        private long storageSize;
        private String timezone;
        private long usableMemory;

        public DeviceContextModel build() {
            return new DeviceContextModel(this);
        }

        public Builder setArchitecture(String str) {
            this.architecture = str;
            return this;
        }

        public Builder setBatteryLevel(float f8) {
            this.batteryLevel = f8;
            return this;
        }

        public Builder setBootTime(String str) {
            this.bootTime = str;
            return this;
        }

        public Builder setBrand(String str) {
            this.brand = str;
            return this;
        }

        public Builder setCharging(boolean z8) {
            this.charging = z8;
            return this;
        }

        public Builder setExternalFreeStorage(long j8) {
            this.externalFreeStorage = j8;
            return this;
        }

        public Builder setExternalStorageSize(long j8) {
            this.externalStorageSize = j8;
            return this;
        }

        public Builder setFamily(String str) {
            this.family = str;
            return this;
        }

        public Builder setFreeMemory(long j8) {
            this.freeMemory = j8;
            return this;
        }

        public Builder setFreeStorage(long j8) {
            this.freeStorage = j8;
            return this;
        }

        public Builder setLowMemory(boolean z8) {
            this.lowMemory = z8;
            return this;
        }

        public Builder setManufacturer(String str) {
            this.manufacturer = str;
            return this;
        }

        public Builder setMemorySize(long j8) {
            this.memorySize = j8;
            return this;
        }

        public Builder setModel(String str) {
            this.model = str;
            return this;
        }

        public Builder setModelId(String str) {
            this.modelId = str;
            return this;
        }

        public Builder setName(String str) {
            this.name = str;
            return this;
        }

        public Builder setOnline(boolean z8) {
            this.online = z8;
            return this;
        }

        public Builder setOrientation(String str) {
            this.orientation = str;
            return this;
        }

        public Builder setScreenDensity(float f8) {
            this.screenDensity = f8;
            return this;
        }

        public Builder setScreenDpi(int i8) {
            this.screenDpi = i8;
            return this;
        }

        public Builder setScreenResolution(String str) {
            this.screenResolution = str;
            return this;
        }

        public Builder setSimulator(boolean z8) {
            this.simulator = z8;
            return this;
        }

        public Builder setStorageSize(long j8) {
            this.storageSize = j8;
            return this;
        }

        public Builder setTimezone(String str) {
            this.timezone = str;
            return this;
        }

        public Builder setUsableMemory(long j8) {
            this.usableMemory = j8;
            return this;
        }
    }

    private DeviceContextModel(Builder builder) {
        this.name = builder.name;
        this.family = builder.family;
        this.model = builder.model;
        this.modelId = builder.modelId;
        this.architecture = builder.architecture;
        this.batteryLevel = builder.batteryLevel;
        this.orientation = builder.orientation;
        this.manufacturer = builder.manufacturer;
        this.brand = builder.brand;
        this.screenResolution = builder.screenResolution;
        this.screenDensity = builder.screenDensity;
        this.screenDpi = builder.screenDpi;
        this.online = builder.online;
        this.charging = builder.charging;
        this.lowMemory = builder.lowMemory;
        this.simulator = builder.simulator;
        this.memorySize = builder.memorySize;
        this.freeMemory = builder.freeMemory;
        this.usableMemory = builder.usableMemory;
        this.storageSize = builder.storageSize;
        this.freeStorage = builder.freeStorage;
        this.externalStorageSize = builder.externalStorageSize;
        this.externalFreeStorage = builder.externalFreeStorage;
        this.bootTime = builder.bootTime;
        this.timezone = builder.timezone;
    }

    public void setFreeMemory(long j8) {
        this.freeMemory = j8;
    }

    public void setLowMemory(boolean z8) {
        this.lowMemory = z8;
    }

    public void setMemorySize(long j8) {
        this.memorySize = j8;
    }
}

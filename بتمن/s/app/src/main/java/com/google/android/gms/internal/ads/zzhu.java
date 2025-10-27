package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzbbo;

/* loaded from: classes.dex */
public final class zzhu {

    public static final class zza extends zzbbo<zza, C0076zza> implements zzbcw {
        private static final zza zzakg;
        private static volatile zzbdf<zza> zzakh;

        /* renamed from: com.google.android.gms.internal.ads.zzhu$zza$zza, reason: collision with other inner class name */
        public static final class C0076zza extends zzbbo.zza<zza, C0076zza> implements zzbcw {
            private C0076zza() {
                super(zza.zzakg);
            }

            /* synthetic */ C0076zza(eg egVar) {
                this();
            }
        }

        public enum zzb implements zzbbr {
            UNKNOWN_EVENT_TYPE(0),
            AD_REQUEST(1),
            AD_LOADED(2),
            AD_FAILED_TO_LOAD(3),
            AD_FAILED_TO_LOAD_NO_FILL(4),
            AD_IMPRESSION(5),
            AD_FIRST_CLICK(6),
            AD_SUBSEQUENT_CLICK(7),
            REQUEST_WILL_START(8),
            REQUEST_DID_END(9),
            REQUEST_WILL_UPDATE_SIGNALS(10),
            REQUEST_DID_UPDATE_SIGNALS(11),
            REQUEST_WILL_BUILD_URL(12),
            REQUEST_DID_BUILD_URL(13),
            REQUEST_WILL_MAKE_NETWORK_REQUEST(14),
            REQUEST_DID_RECEIVE_NETWORK_RESPONSE(15),
            REQUEST_WILL_PROCESS_RESPONSE(16),
            REQUEST_DID_PROCESS_RESPONSE(17),
            REQUEST_WILL_RENDER(18),
            REQUEST_DID_RENDER(19),
            REQUEST_WILL_UPDATE_GMS_SIGNALS(1000),
            REQUEST_DID_UPDATE_GMS_SIGNALS(1001),
            REQUEST_FAILED_TO_UPDATE_GMS_SIGNALS(1002),
            REQUEST_FAILED_TO_BUILD_URL(1003),
            REQUEST_FAILED_TO_MAKE_NETWORK_REQUEST(1004),
            REQUEST_FAILED_TO_PROCESS_RESPONSE(1005),
            REQUEST_FAILED_TO_UPDATE_SIGNALS(1006),
            BANNER_SIZE_INVALID(10000),
            BANNER_SIZE_VALID(10001);

            private static final zzbbs<zzb> zzall = new fg();
            private final int value;

            zzb(int i8) {
                this.value = i8;
            }

            public static zzb zzp(int i8) {
                if (i8 == 10000) {
                    return BANNER_SIZE_INVALID;
                }
                if (i8 == 10001) {
                    return BANNER_SIZE_VALID;
                }
                switch (i8) {
                    case 0:
                        return UNKNOWN_EVENT_TYPE;
                    case 1:
                        return AD_REQUEST;
                    case 2:
                        return AD_LOADED;
                    case 3:
                        return AD_FAILED_TO_LOAD;
                    case 4:
                        return AD_FAILED_TO_LOAD_NO_FILL;
                    case 5:
                        return AD_IMPRESSION;
                    case 6:
                        return AD_FIRST_CLICK;
                    case 7:
                        return AD_SUBSEQUENT_CLICK;
                    case 8:
                        return REQUEST_WILL_START;
                    case 9:
                        return REQUEST_DID_END;
                    case 10:
                        return REQUEST_WILL_UPDATE_SIGNALS;
                    case 11:
                        return REQUEST_DID_UPDATE_SIGNALS;
                    case 12:
                        return REQUEST_WILL_BUILD_URL;
                    case 13:
                        return REQUEST_DID_BUILD_URL;
                    case 14:
                        return REQUEST_WILL_MAKE_NETWORK_REQUEST;
                    case 15:
                        return REQUEST_DID_RECEIVE_NETWORK_RESPONSE;
                    case 16:
                        return REQUEST_WILL_PROCESS_RESPONSE;
                    case 17:
                        return REQUEST_DID_PROCESS_RESPONSE;
                    case 18:
                        return REQUEST_WILL_RENDER;
                    case 19:
                        return REQUEST_DID_RENDER;
                    default:
                        switch (i8) {
                            case 1000:
                                return REQUEST_WILL_UPDATE_GMS_SIGNALS;
                            case 1001:
                                return REQUEST_DID_UPDATE_GMS_SIGNALS;
                            case 1002:
                                return REQUEST_FAILED_TO_UPDATE_GMS_SIGNALS;
                            case 1003:
                                return REQUEST_FAILED_TO_BUILD_URL;
                            case 1004:
                                return REQUEST_FAILED_TO_MAKE_NETWORK_REQUEST;
                            case 1005:
                                return REQUEST_FAILED_TO_PROCESS_RESPONSE;
                            case 1006:
                                return REQUEST_FAILED_TO_UPDATE_SIGNALS;
                            default:
                                return null;
                        }
                }
            }

            @Override // com.google.android.gms.internal.ads.zzbbr
            public final int zzhq() {
                return this.value;
            }
        }

        static {
            zza zzaVar = new zza();
            zzakg = zzaVar;
            zzbbo.r(zza.class, zzaVar);
        }

        private zza() {
        }

        /* JADX WARN: Type inference failed for: r1v13, types: [com.google.android.gms.internal.ads.zzbbo$zzb, com.google.android.gms.internal.ads.zzbdf<com.google.android.gms.internal.ads.zzhu$zza>] */
        @Override // com.google.android.gms.internal.ads.zzbbo
        protected final Object n(int i8, Object obj, Object obj2) {
            zzbdf<zza> zzbdfVar;
            eg egVar = null;
            switch (eg.f6600a[i8 - 1]) {
                case 1:
                    return new zza();
                case 2:
                    return new C0076zza(egVar);
                case 3:
                    return zzbbo.p(zzakg, "\u0001\u0000", null);
                case 4:
                    return zzakg;
                case 5:
                    zzbdf<zza> zzbdfVar2 = zzakh;
                    zzbdf<zza> zzbdfVar3 = zzbdfVar2;
                    if (zzbdfVar2 == null) {
                        synchronized (zza.class) {
                            zzbdf<zza> zzbdfVar4 = zzakh;
                            zzbdfVar = zzbdfVar4;
                            if (zzbdfVar4 == null) {
                                ?? zzbVar = new zzbbo.zzb(zzakg);
                                zzakh = zzbVar;
                                zzbdfVar = zzbVar;
                            }
                        }
                        zzbdfVar3 = zzbdfVar;
                    }
                    return zzbdfVar3;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }
    }
}

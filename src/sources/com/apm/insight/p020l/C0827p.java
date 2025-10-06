package com.apm.insight.p020l;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;
import com.amazon.device.ads.DTBMetricsConfiguration;
import com.apm.insight.p019k.C0803e;
import com.ironsource.network.C7167b;

/* renamed from: com.apm.insight.l.p */
/* loaded from: classes.dex */
public final class C0827p {

    /* renamed from: com.apm.insight.l.p$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a */
        static final /* synthetic */ int[] f1348a;

        static {
            int[] iArr = new int[C0803e.b.values().length];
            f1348a = iArr;
            try {
                iArr[C0803e.b.WIFI.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1348a[C0803e.b.MOBILE_2G.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1348a[C0803e.b.MOBILE_3G.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f1348a[C0803e.b.MOBILE_4G.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f1348a[C0803e.b.MOBILE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f1348a[C0803e.b.MOBILE_5G.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* renamed from: a */
    public static String m1768a(Context context) {
        return m1769a(m1771c(context));
    }

    /* renamed from: a */
    public static String m1769a(C0803e.b bVar) {
        String str;
        try {
            switch (AnonymousClass1.f1348a[bVar.ordinal()]) {
                case 1:
                    str = C7167b.f17126b;
                    break;
                case 2:
                    str = "2g";
                    break;
                case 3:
                    str = C7167b.f17125a;
                    break;
                case 4:
                    str = "4g";
                    break;
                case 5:
                    str = DTBMetricsConfiguration.APSMETRICS_LEVEL2_KEY;
                    break;
                case 6:
                    str = "5g";
                    break;
                default:
                    return "";
            }
            return str;
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: b */
    public static boolean m1770b(Context context) {
        NetworkInfo activeNetworkInfo;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null) {
                return false;
            }
            return activeNetworkInfo.isAvailable();
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: c */
    private static C0803e.b m1771c(Context context) {
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager == null) {
                return C0803e.b.NONE;
            }
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            if (activeNetworkInfo != null && activeNetworkInfo.isAvailable()) {
                int type = activeNetworkInfo.getType();
                if (1 == type) {
                    return C0803e.b.WIFI;
                }
                if (type != 0) {
                    return C0803e.b.MOBILE;
                }
                int networkType = ((TelephonyManager) context.getSystemService("phone")).getNetworkType();
                if (networkType != 3) {
                    if (networkType == 20) {
                        return C0803e.b.MOBILE_5G;
                    }
                    if (networkType != 5 && networkType != 6) {
                        switch (networkType) {
                            case 8:
                            case 9:
                            case 10:
                                break;
                            default:
                                switch (networkType) {
                                    case 12:
                                    case 14:
                                    case 15:
                                        break;
                                    case 13:
                                        return C0803e.b.MOBILE_4G;
                                    default:
                                        return C0803e.b.MOBILE;
                                }
                        }
                    }
                }
                return C0803e.b.MOBILE_3G;
            }
            return C0803e.b.NONE;
        } catch (Throwable unused) {
            return C0803e.b.MOBILE;
        }
    }
}

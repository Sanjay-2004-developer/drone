package com.ironsource.mediationsdk.utils;

import android.content.Context;
import android.text.TextUtils;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.model.InterstitialPlacement;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.mediationsdk.model.r;
import com.ironsource.mediationsdk.model.s;
import java.util.Calendar;
import java.util.TimeZone;

/* loaded from: classes3.dex */
public class m {

    /* renamed from: a, reason: collision with root package name */
    private static final String f10654a = "CappingManager.IS_DELIVERY_ENABLED";

    /* renamed from: b, reason: collision with root package name */
    private static final String f10655b = "CappingManager.IS_CAPPING_ENABLED";

    /* renamed from: c, reason: collision with root package name */
    private static final String f10656c = "CappingManager.IS_PACING_ENABLED";

    /* renamed from: d, reason: collision with root package name */
    private static final String f10657d = "CappingManager.MAX_NUMBER_OF_SHOWS";

    /* renamed from: e, reason: collision with root package name */
    private static final String f10658e = "CappingManager.CAPPING_TYPE";

    /* renamed from: f, reason: collision with root package name */
    private static final String f10659f = "CappingManager.SECONDS_BETWEEN_SHOWS";

    /* renamed from: g, reason: collision with root package name */
    private static final String f10660g = "CappingManager.CURRENT_NUMBER_OF_SHOWS";

    /* renamed from: h, reason: collision with root package name */
    private static final String f10661h = "CappingManager.CAPPING_TIME_THRESHOLD";

    /* renamed from: i, reason: collision with root package name */
    private static final String f10662i = "CappingManager.TIME_OF_THE_PREVIOUS_SHOW";

    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f10663a;

        static {
            int[] iArr = new int[s.values().length];
            f10663a = iArr;
            try {
                iArr[s.PER_DAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10663a[s.PER_HOUR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public enum b {
        CAPPED_PER_DELIVERY,
        CAPPED_PER_COUNT,
        CAPPED_PER_PACE,
        NOT_CAPPED
    }

    private static long a(s sVar) {
        Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
        int i2 = a.f10663a[sVar.ordinal()];
        if (i2 == 1) {
            calendar.set(14, 0);
            calendar.set(13, 0);
            calendar.set(12, 0);
            calendar.set(11, 0);
            calendar.add(6, 1);
        } else if (i2 == 2) {
            calendar.set(14, 0);
            calendar.set(13, 0);
            calendar.set(12, 0);
            calendar.add(11, 1);
        }
        return calendar.getTimeInMillis();
    }

    private static String a(IronSource.AD_UNIT ad_unit) {
        return ad_unit == IronSource.AD_UNIT.REWARDED_VIDEO ? IronSourceConstants.REWARDED_VIDEO_AD_UNIT : ad_unit == IronSource.AD_UNIT.INTERSTITIAL ? "Interstitial" : ad_unit == IronSource.AD_UNIT.BANNER ? "Banner" : ad_unit == IronSource.AD_UNIT.NATIVE_AD ? IronSourceConstants.NATIVE_AD_UNIT : ad_unit.toString();
    }

    private static String a(String str, String str2, String str3) {
        return str + "_" + str2 + "_" + str3;
    }

    public static synchronized void a(Context context, InterstitialPlacement interstitialPlacement) {
        synchronized (m.class) {
            if (context == null || interstitialPlacement == null) {
                return;
            }
            r placementAvailabilitySettings = interstitialPlacement.getPlacementAvailabilitySettings();
            if (placementAvailabilitySettings == null) {
                return;
            }
            a(context, "Interstitial", interstitialPlacement.getPlacementName(), placementAvailabilitySettings);
        }
    }

    public static synchronized void a(Context context, Placement placement) {
        synchronized (m.class) {
            if (context == null || placement == null) {
                return;
            }
            r placementAvailabilitySettings = placement.getPlacementAvailabilitySettings();
            if (placementAvailabilitySettings == null) {
                return;
            }
            a(context, IronSourceConstants.REWARDED_VIDEO_AD_UNIT, placement.getPlacementName(), placementAvailabilitySettings);
        }
    }

    public static synchronized void a(Context context, com.ironsource.mediationsdk.model.i iVar) {
        synchronized (m.class) {
            if (context == null || iVar == null) {
                return;
            }
            r placementAvailabilitySettings = iVar.getPlacementAvailabilitySettings();
            if (placementAvailabilitySettings == null) {
                return;
            }
            a(context, "Banner", iVar.getPlacementName(), placementAvailabilitySettings);
        }
    }

    public static synchronized void a(Context context, com.ironsource.mediationsdk.model.o oVar) {
        synchronized (m.class) {
            if (context == null || oVar == null) {
                return;
            }
            r placementAvailabilitySettings = oVar.getPlacementAvailabilitySettings();
            if (placementAvailabilitySettings == null) {
                return;
            }
            a(context, IronSourceConstants.NATIVE_AD_UNIT, oVar.getPlacementName(), placementAvailabilitySettings);
        }
    }

    public static synchronized void a(Context context, String str) {
        synchronized (m.class) {
            if (!TextUtils.isEmpty(str)) {
                a(context, "Banner", str);
            }
        }
    }

    public static synchronized void a(Context context, String str, IronSource.AD_UNIT ad_unit) {
        synchronized (m.class) {
            a(context, a(ad_unit), str);
        }
    }

    private static void a(Context context, String str, String str2) {
        s sVar;
        int i2 = 0;
        if (IronSourceUtils.getBooleanFromSharedPrefs(context, a(str, f10656c, str2), false)) {
            IronSourceUtils.saveLongToSharedPrefs(context, a(str, f10662i, str2), System.currentTimeMillis());
        }
        if (IronSourceUtils.getBooleanFromSharedPrefs(context, a(str, f10655b, str2), false)) {
            IronSourceUtils.getIntFromSharedPrefs(context, a(str, f10657d, str2), 0);
            String a2 = a(str, f10660g, str2);
            int intFromSharedPrefs = IronSourceUtils.getIntFromSharedPrefs(context, a2, 0);
            if (intFromSharedPrefs == 0) {
                String stringFromSharedPrefs = IronSourceUtils.getStringFromSharedPrefs(context, a(str, f10658e, str2), s.PER_DAY.toString());
                s[] values = s.values();
                int length = values.length;
                while (true) {
                    if (i2 >= length) {
                        sVar = null;
                        break;
                    }
                    sVar = values[i2];
                    if (sVar.f10171a.equals(stringFromSharedPrefs)) {
                        break;
                    } else {
                        i2++;
                    }
                }
                IronSourceUtils.saveLongToSharedPrefs(context, a(str, f10661h, str2), a(sVar));
            }
            IronSourceUtils.saveIntToSharedPrefs(context, a2, intFromSharedPrefs + 1);
        }
    }

    private static void a(Context context, String str, String str2, r rVar) {
        boolean e2 = rVar.e();
        IronSourceUtils.saveBooleanToSharedPrefs(context, a(str, f10654a, str2), e2);
        if (e2) {
            boolean d2 = rVar.d();
            IronSourceUtils.saveBooleanToSharedPrefs(context, a(str, f10655b, str2), d2);
            if (d2) {
                IronSourceUtils.saveIntToSharedPrefs(context, a(str, f10657d, str2), rVar.b());
                IronSourceUtils.saveStringToSharedPrefs(context, a(str, f10658e, str2), rVar.a().toString());
            }
            boolean f2 = rVar.f();
            IronSourceUtils.saveBooleanToSharedPrefs(context, a(str, f10656c, str2), f2);
            if (f2) {
                IronSourceUtils.saveIntToSharedPrefs(context, a(str, f10659f, str2), rVar.c());
            }
        }
    }

    private static b b(Context context, String str, String str2) {
        long currentTimeMillis = System.currentTimeMillis();
        if (!IronSourceUtils.getBooleanFromSharedPrefs(context, a(str, f10654a, str2), true)) {
            return b.CAPPED_PER_DELIVERY;
        }
        if (IronSourceUtils.getBooleanFromSharedPrefs(context, a(str, f10656c, str2), false)) {
            if (currentTimeMillis - IronSourceUtils.getLongFromSharedPrefs(context, a(str, f10662i, str2), 0L) < IronSourceUtils.getIntFromSharedPrefs(context, a(str, f10659f, str2), 0) * 1000) {
                return b.CAPPED_PER_PACE;
            }
        }
        if (IronSourceUtils.getBooleanFromSharedPrefs(context, a(str, f10655b, str2), false)) {
            int intFromSharedPrefs = IronSourceUtils.getIntFromSharedPrefs(context, a(str, f10657d, str2), 0);
            String a2 = a(str, f10660g, str2);
            int intFromSharedPrefs2 = IronSourceUtils.getIntFromSharedPrefs(context, a2, 0);
            String a3 = a(str, f10661h, str2);
            if (currentTimeMillis >= IronSourceUtils.getLongFromSharedPrefs(context, a3, 0L)) {
                IronSourceUtils.saveIntToSharedPrefs(context, a2, 0);
                IronSourceUtils.saveLongToSharedPrefs(context, a3, 0L);
            } else if (intFromSharedPrefs2 >= intFromSharedPrefs) {
                return b.CAPPED_PER_COUNT;
            }
        }
        return b.NOT_CAPPED;
    }

    public static synchronized void b(Context context, InterstitialPlacement interstitialPlacement) {
        synchronized (m.class) {
            if (interstitialPlacement != null) {
                a(context, "Interstitial", interstitialPlacement.getPlacementName());
            }
        }
    }

    public static synchronized void b(Context context, Placement placement) {
        synchronized (m.class) {
            if (placement != null) {
                a(context, IronSourceConstants.REWARDED_VIDEO_AD_UNIT, placement.getPlacementName());
            }
        }
    }

    public static synchronized void b(Context context, String str) {
        synchronized (m.class) {
            a(context, "Interstitial", str);
        }
    }

    public static synchronized boolean b(Context context, String str, IronSource.AD_UNIT ad_unit) {
        boolean z;
        synchronized (m.class) {
            z = b(context, a(ad_unit), str) != b.NOT_CAPPED;
        }
        return z;
    }

    public static synchronized b c(Context context, InterstitialPlacement interstitialPlacement) {
        synchronized (m.class) {
            if (context != null && interstitialPlacement != null) {
                if (interstitialPlacement.getPlacementAvailabilitySettings() != null) {
                    return b(context, "Interstitial", interstitialPlacement.getPlacementName());
                }
            }
            return b.NOT_CAPPED;
        }
    }

    public static synchronized b c(Context context, Placement placement) {
        synchronized (m.class) {
            if (context != null && placement != null) {
                if (placement.getPlacementAvailabilitySettings() != null) {
                    return b(context, IronSourceConstants.REWARDED_VIDEO_AD_UNIT, placement.getPlacementName());
                }
            }
            return b.NOT_CAPPED;
        }
    }

    public static synchronized void c(Context context, String str) {
        synchronized (m.class) {
            a(context, IronSourceConstants.REWARDED_VIDEO_AD_UNIT, str);
        }
    }

    public static synchronized boolean d(Context context, String str) {
        boolean z;
        synchronized (m.class) {
            z = b(context, "Banner", str) != b.NOT_CAPPED;
        }
        return z;
    }

    public static synchronized boolean e(Context context, String str) {
        boolean z;
        synchronized (m.class) {
            z = b(context, "Interstitial", str) != b.NOT_CAPPED;
        }
        return z;
    }

    public static synchronized boolean f(Context context, String str) {
        boolean z;
        synchronized (m.class) {
            z = b(context, IronSourceConstants.REWARDED_VIDEO_AD_UNIT, str) != b.NOT_CAPPED;
        }
        return z;
    }
}

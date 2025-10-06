package com.ironsource.mediationsdk.utils;

import android.content.Context;
import android.text.TextUtils;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.model.C7078i;
import com.ironsource.mediationsdk.model.C7084o;
import com.ironsource.mediationsdk.model.C7087r;
import com.ironsource.mediationsdk.model.EnumC7088s;
import com.ironsource.mediationsdk.model.InterstitialPlacement;
import com.ironsource.mediationsdk.model.Placement;
import java.util.Calendar;
import java.util.TimeZone;

/* renamed from: com.ironsource.mediationsdk.utils.m */
/* loaded from: classes3.dex */
public class C7151m {

    /* renamed from: a */
    private static final String f16834a = "CappingManager.IS_DELIVERY_ENABLED";

    /* renamed from: b */
    private static final String f16835b = "CappingManager.IS_CAPPING_ENABLED";

    /* renamed from: c */
    private static final String f16836c = "CappingManager.IS_PACING_ENABLED";

    /* renamed from: d */
    private static final String f16837d = "CappingManager.MAX_NUMBER_OF_SHOWS";

    /* renamed from: e */
    private static final String f16838e = "CappingManager.CAPPING_TYPE";

    /* renamed from: f */
    private static final String f16839f = "CappingManager.SECONDS_BETWEEN_SHOWS";

    /* renamed from: g */
    private static final String f16840g = "CappingManager.CURRENT_NUMBER_OF_SHOWS";

    /* renamed from: h */
    private static final String f16841h = "CappingManager.CAPPING_TIME_THRESHOLD";

    /* renamed from: i */
    private static final String f16842i = "CappingManager.TIME_OF_THE_PREVIOUS_SHOW";

    /* renamed from: com.ironsource.mediationsdk.utils.m$a */
    static /* synthetic */ class a {

        /* renamed from: a */
        static final /* synthetic */ int[] f16843a;

        static {
            int[] iArr = new int[EnumC7088s.values().length];
            f16843a = iArr;
            try {
                iArr[EnumC7088s.PER_DAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f16843a[EnumC7088s.PER_HOUR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* renamed from: com.ironsource.mediationsdk.utils.m$b */
    public enum b {
        CAPPED_PER_DELIVERY,
        CAPPED_PER_COUNT,
        CAPPED_PER_PACE,
        NOT_CAPPED
    }

    /* renamed from: a */
    private static long m22662a(EnumC7088s enumC7088s) {
        Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
        int i2 = a.f16843a[enumC7088s.ordinal()];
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

    /* renamed from: a */
    private static String m22663a(IronSource.AD_UNIT ad_unit) {
        return ad_unit == IronSource.AD_UNIT.REWARDED_VIDEO ? IronSourceConstants.REWARDED_VIDEO_AD_UNIT : ad_unit == IronSource.AD_UNIT.INTERSTITIAL ? "Interstitial" : ad_unit == IronSource.AD_UNIT.BANNER ? "Banner" : ad_unit == IronSource.AD_UNIT.NATIVE_AD ? IronSourceConstants.NATIVE_AD_UNIT : ad_unit.toString();
    }

    /* renamed from: a */
    private static String m22664a(String str, String str2, String str3) {
        return str + "_" + str2 + "_" + str3;
    }

    /* renamed from: a */
    public static synchronized void m22665a(Context context, InterstitialPlacement interstitialPlacement) {
        synchronized (C7151m.class) {
            if (context == null || interstitialPlacement == null) {
                return;
            }
            C7087r placementAvailabilitySettings = interstitialPlacement.getPlacementAvailabilitySettings();
            if (placementAvailabilitySettings == null) {
                return;
            }
            m22672a(context, "Interstitial", interstitialPlacement.getPlacementName(), placementAvailabilitySettings);
        }
    }

    /* renamed from: a */
    public static synchronized void m22666a(Context context, Placement placement) {
        synchronized (C7151m.class) {
            if (context == null || placement == null) {
                return;
            }
            C7087r placementAvailabilitySettings = placement.getPlacementAvailabilitySettings();
            if (placementAvailabilitySettings == null) {
                return;
            }
            m22672a(context, IronSourceConstants.REWARDED_VIDEO_AD_UNIT, placement.getPlacementName(), placementAvailabilitySettings);
        }
    }

    /* renamed from: a */
    public static synchronized void m22667a(Context context, C7078i c7078i) {
        synchronized (C7151m.class) {
            if (context == null || c7078i == null) {
                return;
            }
            C7087r placementAvailabilitySettings = c7078i.getPlacementAvailabilitySettings();
            if (placementAvailabilitySettings == null) {
                return;
            }
            m22672a(context, "Banner", c7078i.getPlacementName(), placementAvailabilitySettings);
        }
    }

    /* renamed from: a */
    public static synchronized void m22668a(Context context, C7084o c7084o) {
        synchronized (C7151m.class) {
            if (context == null || c7084o == null) {
                return;
            }
            C7087r placementAvailabilitySettings = c7084o.getPlacementAvailabilitySettings();
            if (placementAvailabilitySettings == null) {
                return;
            }
            m22672a(context, IronSourceConstants.NATIVE_AD_UNIT, c7084o.getPlacementName(), placementAvailabilitySettings);
        }
    }

    /* renamed from: a */
    public static synchronized void m22669a(Context context, String str) {
        synchronized (C7151m.class) {
            if (!TextUtils.isEmpty(str)) {
                m22671a(context, "Banner", str);
            }
        }
    }

    /* renamed from: a */
    public static synchronized void m22670a(Context context, String str, IronSource.AD_UNIT ad_unit) {
        synchronized (C7151m.class) {
            m22671a(context, m22663a(ad_unit), str);
        }
    }

    /* renamed from: a */
    private static void m22671a(Context context, String str, String str2) {
        EnumC7088s enumC7088s;
        int i2 = 0;
        if (IronSourceUtils.getBooleanFromSharedPrefs(context, m22664a(str, f16836c, str2), false)) {
            IronSourceUtils.saveLongToSharedPrefs(context, m22664a(str, f16842i, str2), System.currentTimeMillis());
        }
        if (IronSourceUtils.getBooleanFromSharedPrefs(context, m22664a(str, f16835b, str2), false)) {
            IronSourceUtils.getIntFromSharedPrefs(context, m22664a(str, f16837d, str2), 0);
            String m22664a = m22664a(str, f16840g, str2);
            int intFromSharedPrefs = IronSourceUtils.getIntFromSharedPrefs(context, m22664a, 0);
            if (intFromSharedPrefs == 0) {
                String stringFromSharedPrefs = IronSourceUtils.getStringFromSharedPrefs(context, m22664a(str, f16838e, str2), EnumC7088s.PER_DAY.toString());
                EnumC7088s[] values = EnumC7088s.values();
                int length = values.length;
                while (true) {
                    if (i2 >= length) {
                        enumC7088s = null;
                        break;
                    }
                    enumC7088s = values[i2];
                    if (enumC7088s.f16288a.equals(stringFromSharedPrefs)) {
                        break;
                    } else {
                        i2++;
                    }
                }
                IronSourceUtils.saveLongToSharedPrefs(context, m22664a(str, f16841h, str2), m22662a(enumC7088s));
            }
            IronSourceUtils.saveIntToSharedPrefs(context, m22664a, intFromSharedPrefs + 1);
        }
    }

    /* renamed from: a */
    private static void m22672a(Context context, String str, String str2, C7087r c7087r) {
        boolean m22063e = c7087r.m22063e();
        IronSourceUtils.saveBooleanToSharedPrefs(context, m22664a(str, f16834a, str2), m22063e);
        if (m22063e) {
            boolean m22062d = c7087r.m22062d();
            IronSourceUtils.saveBooleanToSharedPrefs(context, m22664a(str, f16835b, str2), m22062d);
            if (m22062d) {
                IronSourceUtils.saveIntToSharedPrefs(context, m22664a(str, f16837d, str2), c7087r.m22060b());
                IronSourceUtils.saveStringToSharedPrefs(context, m22664a(str, f16838e, str2), c7087r.m22059a().toString());
            }
            boolean m22064f = c7087r.m22064f();
            IronSourceUtils.saveBooleanToSharedPrefs(context, m22664a(str, f16836c, str2), m22064f);
            if (m22064f) {
                IronSourceUtils.saveIntToSharedPrefs(context, m22664a(str, f16839f, str2), c7087r.m22061c());
            }
        }
    }

    /* renamed from: b */
    private static b m22673b(Context context, String str, String str2) {
        long currentTimeMillis = System.currentTimeMillis();
        if (!IronSourceUtils.getBooleanFromSharedPrefs(context, m22664a(str, f16834a, str2), true)) {
            return b.CAPPED_PER_DELIVERY;
        }
        if (IronSourceUtils.getBooleanFromSharedPrefs(context, m22664a(str, f16836c, str2), false)) {
            if (currentTimeMillis - IronSourceUtils.getLongFromSharedPrefs(context, m22664a(str, f16842i, str2), 0L) < IronSourceUtils.getIntFromSharedPrefs(context, m22664a(str, f16839f, str2), 0) * 1000) {
                return b.CAPPED_PER_PACE;
            }
        }
        if (IronSourceUtils.getBooleanFromSharedPrefs(context, m22664a(str, f16835b, str2), false)) {
            int intFromSharedPrefs = IronSourceUtils.getIntFromSharedPrefs(context, m22664a(str, f16837d, str2), 0);
            String m22664a = m22664a(str, f16840g, str2);
            int intFromSharedPrefs2 = IronSourceUtils.getIntFromSharedPrefs(context, m22664a, 0);
            String m22664a2 = m22664a(str, f16841h, str2);
            if (currentTimeMillis >= IronSourceUtils.getLongFromSharedPrefs(context, m22664a2, 0L)) {
                IronSourceUtils.saveIntToSharedPrefs(context, m22664a, 0);
                IronSourceUtils.saveLongToSharedPrefs(context, m22664a2, 0L);
            } else if (intFromSharedPrefs2 >= intFromSharedPrefs) {
                return b.CAPPED_PER_COUNT;
            }
        }
        return b.NOT_CAPPED;
    }

    /* renamed from: b */
    public static synchronized void m22674b(Context context, InterstitialPlacement interstitialPlacement) {
        synchronized (C7151m.class) {
            if (interstitialPlacement != null) {
                m22671a(context, "Interstitial", interstitialPlacement.getPlacementName());
            }
        }
    }

    /* renamed from: b */
    public static synchronized void m22675b(Context context, Placement placement) {
        synchronized (C7151m.class) {
            if (placement != null) {
                m22671a(context, IronSourceConstants.REWARDED_VIDEO_AD_UNIT, placement.getPlacementName());
            }
        }
    }

    /* renamed from: b */
    public static synchronized void m22676b(Context context, String str) {
        synchronized (C7151m.class) {
            m22671a(context, "Interstitial", str);
        }
    }

    /* renamed from: b */
    public static synchronized boolean m22677b(Context context, String str, IronSource.AD_UNIT ad_unit) {
        boolean z;
        synchronized (C7151m.class) {
            z = m22673b(context, m22663a(ad_unit), str) != b.NOT_CAPPED;
        }
        return z;
    }

    /* renamed from: c */
    public static synchronized b m22678c(Context context, InterstitialPlacement interstitialPlacement) {
        synchronized (C7151m.class) {
            if (context != null && interstitialPlacement != null) {
                if (interstitialPlacement.getPlacementAvailabilitySettings() != null) {
                    return m22673b(context, "Interstitial", interstitialPlacement.getPlacementName());
                }
            }
            return b.NOT_CAPPED;
        }
    }

    /* renamed from: c */
    public static synchronized b m22679c(Context context, Placement placement) {
        synchronized (C7151m.class) {
            if (context != null && placement != null) {
                if (placement.getPlacementAvailabilitySettings() != null) {
                    return m22673b(context, IronSourceConstants.REWARDED_VIDEO_AD_UNIT, placement.getPlacementName());
                }
            }
            return b.NOT_CAPPED;
        }
    }

    /* renamed from: c */
    public static synchronized void m22680c(Context context, String str) {
        synchronized (C7151m.class) {
            m22671a(context, IronSourceConstants.REWARDED_VIDEO_AD_UNIT, str);
        }
    }

    /* renamed from: d */
    public static synchronized boolean m22681d(Context context, String str) {
        boolean z;
        synchronized (C7151m.class) {
            z = m22673b(context, "Banner", str) != b.NOT_CAPPED;
        }
        return z;
    }

    /* renamed from: e */
    public static synchronized boolean m22682e(Context context, String str) {
        boolean z;
        synchronized (C7151m.class) {
            z = m22673b(context, "Interstitial", str) != b.NOT_CAPPED;
        }
        return z;
    }

    /* renamed from: f */
    public static synchronized boolean m22683f(Context context, String str) {
        boolean z;
        synchronized (C7151m.class) {
            z = m22673b(context, IronSourceConstants.REWARDED_VIDEO_AD_UNIT, str) != b.NOT_CAPPED;
        }
        return z;
    }
}

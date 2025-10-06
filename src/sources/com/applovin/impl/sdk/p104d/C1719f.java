package com.applovin.impl.sdk.p104d;

import android.text.TextUtils;
import java.util.HashSet;
import java.util.Set;

/* renamed from: com.applovin.impl.sdk.d.f */
/* loaded from: classes.dex */
public class C1719f {
    private static final Set<String> aSP = new HashSet(32);
    private static final Set<C1719f> aSR = new HashSet(16);
    public static final C1719f aSS = m8776do("ad_req");
    public static final C1719f aST = m8776do("ad_imp");
    public static final C1719f aSU = m8776do("max_ad_imp");
    public static final C1719f aSV = m8776do("ad_session_start");
    public static final C1719f aSW = m8776do("ad_imp_session");
    public static final C1719f aSX = m8776do("max_ad_imp_session");
    public static final C1719f aSY = m8776do("cached_files_expired");
    public static final C1719f aSZ = m8776do("cache_drop_count");
    public static final C1719f aTa = m8775c("sdk_reset_state_count", true);
    public static final C1719f aTb = m8775c("ad_response_process_failures", true);
    public static final C1719f aTc = m8775c("response_process_failures", true);
    public static final C1719f aTd = m8775c("incent_failed_to_display_count", true);
    public static final C1719f aTe = m8776do("app_paused_and_resumed");
    public static final C1719f aTf = m8775c("ad_rendered_with_mismatched_sdk_key", true);
    public static final C1719f aTg = m8776do("ad_shown_outside_app_count");
    public static final C1719f aTh = m8776do("med_ad_req");
    public static final C1719f aTi = m8775c("med_ad_response_process_failures", true);
    public static final C1719f aTj = m8775c("med_waterfall_ad_no_fill", true);
    public static final C1719f aTk = m8775c("med_waterfall_ad_adapter_load_failed", true);
    public static final C1719f aTl = m8775c("med_waterfall_ad_invalid_response", true);
    private final String aSQ;

    static {
        m8776do("fullscreen_ad_nil_vc_count");
        m8776do("applovin_bundle_missing");
    }

    public String getName() {
        return this.aSQ;
    }

    private C1719f(String str) {
        this.aSQ = str;
    }

    /* renamed from: do */
    private static C1719f m8776do(String str) {
        return m8775c(str, false);
    }

    /* renamed from: c */
    private static C1719f m8775c(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("No key name specified");
        }
        Set<String> set = aSP;
        if (set.contains(str)) {
            throw new IllegalArgumentException("Key has already been used: " + str);
        }
        set.add(str);
        C1719f c1719f = new C1719f(str);
        if (z) {
            aSR.add(c1719f);
        }
        return c1719f;
    }

    /* renamed from: JV */
    public static Set<C1719f> m8774JV() {
        return aSR;
    }
}

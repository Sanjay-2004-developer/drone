package com.applovin.impl.sdk.p104d;

import android.text.TextUtils;
import java.util.HashSet;
import java.util.Set;

/* renamed from: com.applovin.impl.sdk.d.b */
/* loaded from: classes.dex */
public class C1715b {
    public static final C1715b aSA;
    public static final C1715b aSB;
    public static final C1715b aSC;
    public static final C1715b aSD;
    public static final C1715b aSE;
    private static final Set<String> aSb = new HashSet(32);
    public static final C1715b aSc;
    public static final C1715b aSd;
    public static final C1715b aSe;
    public static final C1715b aSf;
    public static final C1715b aSg;
    public static final C1715b aSh;
    public static final C1715b aSi;
    public static final C1715b aSj;
    public static final C1715b aSk;
    public static final C1715b aSl;
    public static final C1715b aSm;
    public static final C1715b aSn;
    public static final C1715b aSo;
    public static final C1715b aSp;
    public static final C1715b aSq;
    public static final C1715b aSr;
    public static final C1715b aSs;
    public static final C1715b aSt;
    public static final C1715b aSu;
    public static final C1715b aSv;
    public static final C1715b aSw;
    public static final C1715b aSx;
    public static final C1715b aSy;
    public static final C1715b aSz;
    private final String aSa;
    private final String name;

    static {
        m8748J("sisw", "IS_STREAMING_WEBKIT");
        m8748J("surw", "UNABLE_TO_RETRIEVE_WEBKIT_HTML_STRING");
        m8748J("surp", "UNABLE_TO_PERSIST_WEBKIT_HTML_PLACEMENT_REPLACED_STRING");
        m8748J("swhp", "SUCCESSFULLY_PERSISTED_WEBKIT_HTML_STRING");
        m8748J("skr", "STOREKIT_REDIRECTED");
        m8748J("sklf", "STOREKIT_LOAD_FAILURE");
        m8748J("skps", "STOREKIT_PRELOAD_SKIPPED");
        aSc = m8748J("sas", "AD_SOURCE");
        aSd = m8748J("srt", "AD_RENDER_TIME");
        aSe = m8748J("sft", "AD_FETCH_TIME");
        aSf = m8748J("sfs", "AD_FETCH_SIZE");
        aSg = m8748J("sadb", "AD_DOWNLOADED_BYTES");
        aSh = m8748J("sacb", "AD_CACHED_BYTES");
        aSi = m8748J("stdl", "TIME_TO_DISPLAY_FROM_LOAD");
        aSj = m8748J("stdi", "TIME_TO_DISPLAY_FROM_INIT");
        aSk = m8748J("snas", "AD_NUMBER_IN_SESSION");
        aSl = m8748J("snat", "AD_NUMBER_TOTAL");
        aSm = m8748J("stah", "TIME_AD_HIDDEN_FROM_SHOW");
        aSn = m8748J("stas", "TIME_TO_SKIP_FROM_SHOW");
        aSo = m8748J("stac", "TIME_TO_CLICK_FROM_SHOW");
        aSp = m8748J("stbe", "TIME_TO_EXPAND_FROM_SHOW");
        aSq = m8748J("stbc", "TIME_TO_CONTRACT_FROM_SHOW");
        aSr = m8748J("suvs", "INTERSTITIAL_USED_VIDEO_STREAM");
        aSs = m8748J("sugs", "AD_USED_GRAPHIC_STREAM");
        aSt = m8748J("svpv", "INTERSTITIAL_VIDEO_PERCENT_VIEWED");
        aSu = m8748J("stpd", "INTERSTITIAL_PAUSED_DURATION");
        aSv = m8748J("shsc", "HTML_RESOURCE_CACHE_SUCCESS_COUNT");
        aSw = m8748J("shfc", "HTML_RESOURCE_CACHE_FAILURE_COUNT");
        aSx = m8748J("schc", "AD_CANCELLED_HTML_CACHING");
        aSy = m8748J("smwm", "AD_SHOWN_IN_MULTIWINDOW_MODE");
        aSz = m8748J("vssc", "VIDEO_STREAM_STALLED_COUNT");
        aSA = m8748J("wvem", "WEB_VIEW_ERROR_MESSAGES");
        aSB = m8748J("wvhec", "WEB_VIEW_HTTP_ERROR_COUNT");
        aSC = m8748J("wvrec", "WEB_VIEW_RENDER_ERROR_COUNT");
        aSD = m8748J("wvsem", "WEB_VIEW_SSL_ERROR_MESSAGES");
        aSE = m8748J("wvruc", "WEB_VIEW_RENDERER_UNRESPONSIVE_COUNT");
    }

    /* renamed from: J */
    private static C1715b m8748J(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("No key name specified");
        }
        Set<String> set = aSb;
        if (set.contains(str)) {
            throw new IllegalArgumentException("Key has already been used: " + str);
        }
        if (TextUtils.isEmpty(str2)) {
            throw new IllegalArgumentException("No debug name specified");
        }
        set.add(str);
        return new C1715b(str, str2);
    }

    private C1715b(String str, String str2) {
        this.name = str;
        this.aSa = str2;
    }
}

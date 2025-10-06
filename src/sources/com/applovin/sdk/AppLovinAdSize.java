package com.applovin.sdk;

import com.ironsource.mediationsdk.C7119t;
import java.util.Locale;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* loaded from: classes.dex */
public class AppLovinAdSize {
    public static final int SPAN = -1;

    /* renamed from: dE */
    private final int f5792dE;

    /* renamed from: dp */
    private final String f5793dp;
    private final int height;
    public static final AppLovinAdSize BANNER = new AppLovinAdSize(-1, 50, C7119t.f16571a);
    public static final AppLovinAdSize LEADER = new AppLovinAdSize(-1, 90, "LEADER");
    public static final AppLovinAdSize MREC = new AppLovinAdSize(IjkMediaCodecInfo.RANK_SECURE, 250, "MREC");
    public static final AppLovinAdSize INTERSTITIAL = new AppLovinAdSize(-1, -1, "INTER");
    public static final AppLovinAdSize CROSS_PROMO = new AppLovinAdSize(-1, -1, "XPROMO");
    public static final AppLovinAdSize NATIVE = new AppLovinAdSize(-1, -1, "NATIVE");

    private AppLovinAdSize(int i2, int i3, String str) {
        this.f5792dE = i2;
        this.height = i3;
        this.f5793dp = str;
    }

    public int getWidth() {
        return this.f5792dE;
    }

    public int getHeight() {
        return this.height;
    }

    public String getLabel() {
        return this.f5793dp.toUpperCase(Locale.ENGLISH);
    }

    public String toString() {
        return getLabel();
    }

    public static AppLovinAdSize fromString(String str) {
        if (C7119t.f16571a.equalsIgnoreCase(str)) {
            return BANNER;
        }
        if ("MREC".equalsIgnoreCase(str)) {
            return MREC;
        }
        if ("LEADER".equalsIgnoreCase(str)) {
            return LEADER;
        }
        if ("INTERSTITIAL".equalsIgnoreCase(str) || "INTER".equalsIgnoreCase(str)) {
            return INTERSTITIAL;
        }
        if ("XPROMO".equalsIgnoreCase(str)) {
            return CROSS_PROMO;
        }
        if ("NATIVE".equalsIgnoreCase(str)) {
            return NATIVE;
        }
        throw new IllegalArgumentException("Unknown Ad Size: " + str);
    }
}

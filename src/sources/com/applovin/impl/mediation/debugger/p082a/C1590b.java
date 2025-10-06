package com.applovin.impl.mediation.debugger.p082a;

import com.amazon.device.ads.DTBAdSize;
import com.amazon.device.ads.DtbConstants;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.mediation.MaxAdFormat;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.mediation.debugger.a.b */
/* loaded from: classes.dex */
public class C1590b {
    private final String aoj;
    private final DTBAdSize aok;

    /* renamed from: com.applovin.impl.mediation.debugger.a.b$a */
    private enum a {
        VIDEO,
        DISPLAY,
        INTERSTITIAL
    }

    public C1590b(String str, JSONObject jSONObject, MaxAdFormat maxAdFormat) {
        this.aoj = str;
        this.aok = m7757a(JsonUtils.getInt(jSONObject, "type", m7758a(maxAdFormat).ordinal()), maxAdFormat, str);
    }

    /* renamed from: uF */
    public DTBAdSize m7759uF() {
        return this.aok;
    }

    /* renamed from: a */
    private a m7758a(MaxAdFormat maxAdFormat) {
        return maxAdFormat.isAdViewAd() ? a.DISPLAY : a.INTERSTITIAL;
    }

    /* renamed from: a */
    private DTBAdSize m7757a(int i2, MaxAdFormat maxAdFormat, String str) {
        try {
            if (a.VIDEO.ordinal() == i2) {
                return new DTBAdSize.DTBVideo(DtbConstants.DEFAULT_PLAYER_WIDTH, DtbConstants.DEFAULT_PLAYER_HEIGHT, str);
            }
            if (a.DISPLAY.ordinal() == i2) {
                return new DTBAdSize(maxAdFormat.getSize().getWidth(), maxAdFormat.getSize().getHeight(), str);
            }
            if (a.INTERSTITIAL.ordinal() == i2) {
                return new DTBAdSize.DTBInterstitialAdSize(str);
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }
}

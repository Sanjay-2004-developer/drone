package com.applovin.impl.sdk.utils;

import android.os.Bundle;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.applovin.adview.AppLovinAdView;
import com.applovin.impl.mediation.p077b.AbstractC1561a;
import com.applovin.impl.p075b.C1521a;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.p101ad.AbstractC1694e;
import com.applovin.impl.sdk.p101ad.C1690a;

/* renamed from: com.applovin.impl.sdk.utils.n */
/* loaded from: classes.dex */
public class C1805n {
    private final StringBuilder aqX = new StringBuilder();

    public String toString() {
        return this.aqX.toString();
    }

    /* renamed from: e */
    public C1805n m9814e(String str, Object obj) {
        return m9811a(str, obj, "");
    }

    /* renamed from: a */
    public C1805n m9811a(String str, Object obj, String str2) {
        StringBuilder sb = this.aqX;
        sb.append("\n");
        sb.append(str);
        sb.append(": ");
        sb.append(obj);
        sb.append(str2);
        return this;
    }

    /* renamed from: dz */
    public C1805n m9813dz(String str) {
        StringBuilder sb = this.aqX;
        sb.append("\n");
        sb.append(str);
        return this;
    }

    /* renamed from: dA */
    public C1805n m9812dA(String str) {
        this.aqX.append(str);
        return this;
    }

    /* renamed from: Lo */
    public C1805n m9808Lo() {
        this.aqX.append("\n========================================");
        return this;
    }

    /* renamed from: g */
    public C1805n m9815g(AbstractC1694e abstractC1694e) {
        boolean z = abstractC1694e instanceof C1521a;
        m9814e("Format", abstractC1694e.getAdZone().getFormat() != null ? abstractC1694e.getAdZone().getFormat().getLabel() : null).m9814e("Ad ID", Long.valueOf(abstractC1694e.getAdIdNumber())).m9814e("Zone ID", abstractC1694e.getAdZone().m8539mQ()).m9814e("Source", abstractC1694e.getSource()).m9814e("Ad Class", z ? "VastAd" : "AdServerAd");
        String dspName = abstractC1694e.getDspName();
        if (StringUtils.isValidString(dspName)) {
            m9814e("DSP Name", dspName);
        }
        if (z) {
            m9814e("VAST DSP", ((C1521a) abstractC1694e).m7133LT());
        }
        return this;
    }

    /* renamed from: h */
    public C1805n m9816h(AbstractC1694e abstractC1694e) {
        m9814e("Target", abstractC1694e.m8573Gb()).m9814e("close_style", abstractC1694e.m8578Gg()).m9811a("close_delay_graphic", Long.valueOf(abstractC1694e.m8576Ge()), ApsMetricsDataMap.APSMETRICS_FIELD_SDK);
        if (abstractC1694e instanceof C1690a) {
            C1690a c1690a = (C1690a) abstractC1694e;
            m9814e("HTML", c1690a.m8508FB().substring(0, Math.min(c1690a.m8508FB().length(), 64)));
        }
        if (abstractC1694e.hasVideoUrl()) {
            m9811a("close_delay", Long.valueOf(abstractC1694e.m8574Gc()), ApsMetricsDataMap.APSMETRICS_FIELD_SDK).m9814e("skip_style", abstractC1694e.m8580Gj()).m9814e("Streaming", Boolean.valueOf(abstractC1694e.mo7120FF())).m9814e("Video Location", abstractC1694e.mo7119FD()).m9814e("video_button_properties", abstractC1694e.m8586Gp());
        }
        return this;
    }

    /* renamed from: n */
    public C1805n m9817n(AbstractC1561a abstractC1561a) {
        return m9814e("Network", abstractC1561a.m7484yA()).m9814e("Adapter Version", abstractC1561a.getAdapterVersion()).m9814e("Format", abstractC1561a.getFormat().getLabel()).m9814e("Ad Unit ID", abstractC1561a.getAdUnitId()).m9814e("Placement", abstractC1561a.getPlacement()).m9814e("Network Placement", abstractC1561a.getThirdPartyAdPlacementId()).m9814e("Serve ID", abstractC1561a.m7406xA()).m9814e("Creative ID", StringUtils.isValidString(abstractC1561a.getCreativeId()) ? abstractC1561a.getCreativeId() : "None").m9814e("Ad Review Creative ID", StringUtils.isValidString(abstractC1561a.getAdReviewCreativeId()) ? abstractC1561a.getAdReviewCreativeId() : "None").m9814e("Ad Domain", StringUtils.isValidString(abstractC1561a.m7407xB()) ? abstractC1561a.m7407xB() : "None").m9814e("DSP Name", StringUtils.isValidString(abstractC1561a.getDspName()) ? abstractC1561a.getDspName() : "None").m9814e("DSP ID", StringUtils.isValidString(abstractC1561a.getDspId()) ? abstractC1561a.getDspId() : "None").m9814e("Server Parameters", abstractC1561a.getServerParameters());
    }

    /* renamed from: a */
    public C1805n m9810a(AppLovinAdView appLovinAdView) {
        return m9814e("Size", appLovinAdView.getSize().getWidth() + "x" + appLovinAdView.getSize().getHeight()).m9814e("Alpha", Float.valueOf(appLovinAdView.getAlpha())).m9814e("Visibility", C1813v.m9979ha(appLovinAdView.getVisibility()));
    }

    /* renamed from: L */
    public C1805n m9807L(C1760n c1760n) {
        return m9814e("Muted", Boolean.valueOf(c1760n.getSettings().isMuted()));
    }

    /* renamed from: T */
    public C1805n m9809T(Bundle bundle) {
        if (bundle == null) {
            return this;
        }
        for (String str : bundle.keySet()) {
            m9814e(str, bundle.get(str));
        }
        return this;
    }
}

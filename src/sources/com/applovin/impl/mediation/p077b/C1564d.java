package com.applovin.impl.mediation.p077b;

import android.os.SystemClock;
import android.view.ViewGroup;
import com.applovin.impl.mediation.C1639g;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.p101ad.InterfaceC1696g;
import com.applovin.impl.sdk.p103c.C1708a;
import com.applovin.impl.sdk.utils.BundleUtils;
import com.applovin.mediation.nativeAds.MaxNativeAd;
import com.applovin.mediation.nativeAds.MaxNativeAdView;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.mediation.b.d */
/* loaded from: classes.dex */
public class C1564d extends AbstractC1565e implements InterfaceC1696g {
    private final AtomicBoolean auD;
    private final AtomicBoolean auE;

    public C1564d(int i2, Map<String, Object> map, JSONObject jSONObject, JSONObject jSONObject2, C1760n c1760n) {
        super(i2, map, jSONObject, jSONObject2, null, c1760n);
        this.auD = new AtomicBoolean();
        this.auE = new AtomicBoolean();
    }

    private C1564d(C1564d c1564d, C1639g c1639g) {
        super(c1564d.m7401ah(), c1564d.getLocalExtraParameters(), c1564d.m7491yz(), c1564d.m7490yy(), c1639g, c1564d.sdk);
        this.auD = new AtomicBoolean();
        this.auE = new AtomicBoolean();
    }

    @Override // com.applovin.impl.mediation.p077b.AbstractC1561a
    /* renamed from: k */
    public AbstractC1561a mo7405k(C1639g c1639g) {
        return new C1564d(this, c1639g);
    }

    public void setNativeAdView(MaxNativeAdView maxNativeAdView) {
        this.auw.m8173a(maxNativeAdView);
    }

    /* renamed from: yl */
    public MaxNativeAdView m7455yl() {
        return this.auw.m8179ud();
    }

    /* renamed from: c */
    public void m7453c(ViewGroup viewGroup) {
        this.auw.m8176b(viewGroup);
    }

    /* renamed from: ym */
    public ViewGroup m7456ym() {
        return this.auw.m8180ue();
    }

    /* renamed from: yn */
    public String m7457yn() {
        return BundleUtils.getString("template", "", getServerParameters());
    }

    public boolean isContainerClickable() {
        return m7473b("inacc", (Boolean) this.sdk.m9165a(C1708a.aKa)).booleanValue();
    }

    /* renamed from: ur */
    public boolean m7454ur() {
        return this.auw == null;
    }

    /* renamed from: yo */
    public AtomicBoolean m7458yo() {
        return this.auD;
    }

    /* renamed from: yp */
    public AtomicBoolean m7459yp() {
        return this.auE;
    }

    @Override // com.applovin.impl.sdk.p101ad.InterfaceC1696g
    public long getTimeToLiveMillis() {
        return m7452yj() - (SystemClock.elapsedRealtime() - m7417xM());
    }

    /* renamed from: yj */
    private long m7452yj() {
        long longFromAdObject = getLongFromAdObject("ad_expiration_ms", -1L);
        return longFromAdObject < 0 ? getLongFromFullResponse("ad_expiration_ms", ((Long) this.sdk.m9165a(C1708a.aJI)).longValue()) : longFromAdObject;
    }

    @Override // com.applovin.impl.sdk.p101ad.InterfaceC1696g
    public void setExpired() {
        MaxNativeAd nativeAd = getNativeAd();
        if (nativeAd != null) {
            nativeAd.setExpired();
        }
    }
}

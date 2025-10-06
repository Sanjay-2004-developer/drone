package com.applovin.impl.mediation.debugger.p082a;

import com.amazon.device.ads.AdError;
import com.amazon.device.ads.DTBAdCallback;
import com.amazon.device.ads.DTBAdRequest;
import com.amazon.device.ads.DTBAdResponse;
import com.amazon.device.ads.DTBAdSize;
import com.applovin.mediation.MaxAdFormat;
import java.util.Arrays;
import java.util.List;

/* renamed from: com.applovin.impl.mediation.debugger.a.a */
/* loaded from: classes.dex */
public class C1589a implements DTBAdCallback {
    private final a aoh;
    private DTBAdRequest aoi;
    private final MaxAdFormat format;

    /* renamed from: com.applovin.impl.mediation.debugger.a.a$a */
    public interface a {
        void onAdLoadFailed(AdError adError, MaxAdFormat maxAdFormat);

        void onAdResponseLoaded(DTBAdResponse dTBAdResponse, MaxAdFormat maxAdFormat);
    }

    public C1589a(C1590b c1590b, MaxAdFormat maxAdFormat, a aVar) {
        this((List<?>) Arrays.asList(c1590b.m7759uF()), maxAdFormat, aVar);
    }

    public C1589a(List<?> list, MaxAdFormat maxAdFormat, a aVar) {
        this.format = maxAdFormat;
        this.aoh = aVar;
        try {
            DTBAdSize[] dTBAdSizeArr = new DTBAdSize[list.size()];
            for (int i2 = 0; i2 < list.size(); i2++) {
                Object obj = list.get(i2);
                if (obj instanceof DTBAdSize) {
                    dTBAdSizeArr[i2] = (DTBAdSize) obj;
                }
            }
            DTBAdRequest dTBAdRequest = new DTBAdRequest();
            this.aoi = dTBAdRequest;
            dTBAdRequest.setSizes(dTBAdSizeArr);
        } catch (Throwable unused) {
        }
    }

    public void loadAd() {
        DTBAdRequest dTBAdRequest = this.aoi;
        if (dTBAdRequest == null) {
            this.aoh.onAdLoadFailed(null, this.format);
        } else {
            dTBAdRequest.loadAd(this);
        }
    }

    @Override // com.amazon.device.ads.DTBAdCallback
    public void onSuccess(DTBAdResponse dTBAdResponse) {
        this.aoh.onAdResponseLoaded(dTBAdResponse, this.format);
    }

    @Override // com.amazon.device.ads.DTBAdCallback
    public void onFailure(AdError adError) {
        this.aoh.onAdLoadFailed(adError, this.format);
    }
}

package com.amazon.aps.ads;

import com.amazon.aps.ads.model.ApsAdFormat;
import com.amazon.aps.shared.APSAnalytics;
import com.amazon.aps.shared.analytics.APSEventSeverity;
import com.amazon.aps.shared.analytics.APSEventType;
import com.amazon.device.ads.DTBAdResponse;
import com.amazon.device.ads.DTBAdView;
import com.amazon.device.ads.DTBMetricsConfiguration;
import com.amazon.device.ads.SDKUtilities;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public class ApsAd extends DTBAdResponse {
    private static final String INSTREAM_VIDEO_INVENTORY_TYPE = "MOBILE_VIDEO";
    private static final String INTERSTITIAL_VIDEO_INVENTORY_TYPE = "MOBILE_INTERSTITIAL";
    private static final String REWARDED_INVENTORY_TYPE = "MOBILE_APP_REWARDED";
    private ApsAdFormat apsAdFormatFromRequest;
    private ApsAdRequest apsAdRequest;
    private WeakReference<DTBAdView> dtbAdViewWeakReference;
    private String slotUuid;

    ApsAd(DTBAdResponse dTBAdResponse, ApsAdFormat apsAdFormat) {
        super(dTBAdResponse);
        this.apsAdFormatFromRequest = apsAdFormat;
    }

    public ApsAdRequest getApsAdRequest() {
        if (this.apsAdRequest == null && this.refreshLoader != null) {
            setApsAdRequest(new ApsAdRequest(this.refreshLoader, getSlotUuid(), this.apsAdFormatFromRequest));
        }
        return this.apsAdRequest;
    }

    public String getBidInfo() {
        return SDKUtilities.getBidInfo(this);
    }

    public String getPricePoint() {
        try {
            return SDKUtilities.getPricePoint(this);
        } catch (RuntimeException e2) {
            APSAnalytics.logEvent(APSEventSeverity.FATAL, APSEventType.EXCEPTION, "Error getting the price point from ApsAd", e2);
            return null;
        }
    }

    public String getSlotUuid() {
        return this.slotUuid;
    }

    public ApsAdFormat getApsAdFormat() {
        RuntimeException e2;
        int i2;
        if (DTBMetricsConfiguration.getInstance().isFeatureEnabled(DTBMetricsConfiguration.FEATURE_AD_FORMAT_FROM_AAX)) {
            int i3 = -1;
            try {
            } catch (RuntimeException e3) {
                e2 = e3;
                i2 = -1;
            }
            if (isVideo()) {
                if (REWARDED_INVENTORY_TYPE.equalsIgnoreCase(this.videoInventoryType)) {
                    return ApsAdFormat.REWARDED_VIDEO;
                }
                if (INSTREAM_VIDEO_INVENTORY_TYPE.equalsIgnoreCase(this.videoInventoryType)) {
                    return ApsAdFormat.INSTREAM_VIDEO;
                }
                return ApsAdFormat.INTERSTITIAL;
            }
            i2 = getWidthFromAax();
            try {
                i3 = getHeightFromAax();
            } catch (RuntimeException e4) {
                e2 = e4;
                APSAnalytics.logEvent(APSEventSeverity.FATAL, APSEventType.EXCEPTION, "Error in parsing the ad format in ApsAd - getApsAdFormat", e2);
                APSAnalytics.logEvent(APSEventSeverity.FATAL, APSEventType.LOG, "Invalid ad format received from the AAX in ApsAd - getApsAdFormat:" + i2 + ":" + i3);
                return this.apsAdFormatFromRequest;
            }
            if (i3 == 50 && i2 == 320) {
                return ApsAdFormat.BANNER;
            }
            if (i3 == 250 && i2 == 300) {
                return ApsAdFormat.MREC;
            }
            if (i3 == 90 && i2 == 728) {
                return ApsAdFormat.LEADERBOARD;
            }
            if (i3 == 9999 && i2 == 9999) {
                return ApsAdFormat.INTERSTITIAL;
            }
            APSAnalytics.logEvent(APSEventSeverity.FATAL, APSEventType.LOG, "Invalid ad format received from the AAX in ApsAd - getApsAdFormat:" + i2 + ":" + i3);
        }
        return this.apsAdFormatFromRequest;
    }

    int getHeightFromAax() {
        try {
            return getDTBAds().get(0).getHeight();
        } catch (RuntimeException e2) {
            APSAnalytics.logEvent(APSEventSeverity.FATAL, APSEventType.EXCEPTION, "Error getting the height from ApsAd", e2);
            return -1;
        }
    }

    int getWidthFromAax() {
        try {
            return getDTBAds().get(0).getWidth();
        } catch (RuntimeException e2) {
            APSAnalytics.logEvent(APSEventSeverity.FATAL, APSEventType.EXCEPTION, "Error getting the width from ApsAd", e2);
            return -1;
        }
    }

    void setApsAdRequest(ApsAdRequest apsAdRequest) {
        this.apsAdRequest = apsAdRequest;
    }

    @Override // com.amazon.device.ads.DTBAdResponse
    public ApsAdRequest getAdLoader() {
        return getApsAdRequest();
    }

    void setAdView(DTBAdView dTBAdView) {
        this.dtbAdViewWeakReference = new WeakReference<>(dTBAdView);
    }

    void setSlotUuid(String str) {
        this.slotUuid = str;
    }

    public DTBAdView getAdView() {
        WeakReference<DTBAdView> weakReference = this.dtbAdViewWeakReference;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }
}

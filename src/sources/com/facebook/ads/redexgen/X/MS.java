package com.facebook.ads.redexgen.X;

import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.facebook.ads.NativeAdLayout;
import com.mbridge.msdk.foundation.entity.CampaignEx;

/* loaded from: assets/audience_network.dex */
public final class MS {
    public static String[] A00 = {"Mh7OQPY25mJ4xZdJdnJU4lIWxnSb2W80", "uMvQGqYS2R9kLiwAhxbB5gyg9uPLoFmG", "JD8RnvPxGeaTxsc34jN0O6vhnDfoaLvm", ApsMetricsDataMap.APSMETRICS_FIELD_VERSION, "yiVoJ6", "bh6EDcFJy1WMlrC6ew5uNV", "HsXTYL", CampaignEx.JSON_KEY_AD_K};
    public static final int A01 = (int) (C0874Ku.A02 * 200.0f);
    public static final int A03 = (int) (C0874Ku.A02 * 200.0f);
    public static final int A02 = (int) (C0874Ku.A02 * 50.0f);

    public static AnonymousClass11 A00(NativeAdLayout nativeAdLayout) {
        if (nativeAdLayout == null) {
            return AnonymousClass11.A05;
        }
        if (A03(nativeAdLayout)) {
            return AnonymousClass11.A06;
        }
        return AnonymousClass11.A04;
    }

    public static MR A01(YA ya, InterfaceC0812If interfaceC0812If, String str, NativeAdLayout nativeAdLayout) {
        if (nativeAdLayout == null) {
            return null;
        }
        int h2 = nativeAdLayout.getWidth();
        int w = nativeAdLayout.getHeight();
        int i2 = A01;
        if (h2 >= i2 && w >= i2) {
            return new TM(ya, interfaceC0812If, str);
        }
        if (h2 < A03 || w < A02) {
            return null;
        }
        return new TN(ya, interfaceC0812If, str);
    }

    public static TO A02(YA ya, InterfaceC0812If interfaceC0812If, String str, C1X c1x, InterfaceC0900Lu interfaceC0900Lu, InterfaceC0899Lt interfaceC0899Lt) {
        return new TO(ya, interfaceC0812If, str, c1x, interfaceC0900Lu, interfaceC0899Lt);
    }

    public static boolean A03(NativeAdLayout nativeAdLayout) {
        int h2 = nativeAdLayout.getWidth();
        int height = nativeAdLayout.getHeight();
        int w = A01;
        if (h2 < w || height < w) {
            if (h2 >= A03) {
                int i2 = A02;
                if (A00[5].length() != 22) {
                    throw new RuntimeException();
                }
                A00[5] = "hhrIY4o6fKEkU42z4UVpb3";
                if (height < i2) {
                }
            }
            return true;
        }
        return false;
    }
}

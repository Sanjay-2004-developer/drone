package com.facebook.ads.redexgen.p284X;

import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.facebook.ads.NativeAdLayout;
import com.mbridge.msdk.foundation.entity.CampaignEx;

/* renamed from: com.facebook.ads.redexgen.X.MS */
/* loaded from: assets/audience_network.dex */
public final class C4649MS {
    public static String[] A00 = {"Mh7OQPY25mJ4xZdJdnJU4lIWxnSb2W80", "uMvQGqYS2R9kLiwAhxbB5gyg9uPLoFmG", "JD8RnvPxGeaTxsc34jN0O6vhnDfoaLvm", ApsMetricsDataMap.APSMETRICS_FIELD_VERSION, "yiVoJ6", "bh6EDcFJy1WMlrC6ew5uNV", "HsXTYL", CampaignEx.JSON_KEY_AD_K};
    public static final int A01 = (int) (C4553Ku.A02 * 200.0f);
    public static final int A03 = (int) (C4553Ku.A02 * 200.0f);
    public static final int A02 = (int) (C4553Ku.A02 * 50.0f);

    public static EnumC337111 A00(NativeAdLayout nativeAdLayout) {
        if (nativeAdLayout == null) {
            return EnumC337111.A05;
        }
        if (A03(nativeAdLayout)) {
            return EnumC337111.A06;
        }
        return EnumC337111.A04;
    }

    public static AbstractC4648MR A01(C5371YA c5371ya, InterfaceC4419If interfaceC4419If, String str, NativeAdLayout nativeAdLayout) {
        if (nativeAdLayout == null) {
            return null;
        }
        int h2 = nativeAdLayout.getWidth();
        int w = nativeAdLayout.getHeight();
        int i2 = A01;
        if (h2 >= i2 && w >= i2) {
            return new C5077TM(c5371ya, interfaceC4419If, str);
        }
        if (h2 < A03 || w < A02) {
            return null;
        }
        return new C5078TN(c5371ya, interfaceC4419If, str);
    }

    public static C5079TO A02(C5371YA c5371ya, InterfaceC4419If interfaceC4419If, String str, C34031X c34031x, InterfaceC4615Lu interfaceC4615Lu, InterfaceC4614Lt interfaceC4614Lt) {
        return new C5079TO(c5371ya, interfaceC4419If, str, c34031x, interfaceC4615Lu, interfaceC4614Lt);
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

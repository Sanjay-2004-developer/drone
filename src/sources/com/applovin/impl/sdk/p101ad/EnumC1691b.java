package com.applovin.impl.sdk.p101ad;

/* renamed from: com.applovin.impl.sdk.ad.b */
/* loaded from: classes.dex */
public enum EnumC1691b {
    UNKNOWN(0),
    APPLOVIN_PRIMARY_ZONE(1),
    APPLOVIN_CUSTOM_ZONE(2),
    APPLOVIN_MULTIZONE(3),
    REGULAR_AD_TOKEN(4),
    DECODED_AD_TOKEN_JSON(5);

    private final int ahF;

    public int getValue() {
        return this.ahF;
    }

    EnumC1691b(int i2) {
        this.ahF = i2;
    }

    /* renamed from: gB */
    public static EnumC1691b m8518gB(int i2) {
        if (i2 == 1) {
            return APPLOVIN_PRIMARY_ZONE;
        }
        if (i2 == 2) {
            return APPLOVIN_CUSTOM_ZONE;
        }
        if (i2 == 3) {
            return APPLOVIN_MULTIZONE;
        }
        if (i2 == 4) {
            return REGULAR_AD_TOKEN;
        }
        if (i2 == 5) {
            return DECODED_AD_TOKEN_JSON;
        }
        return UNKNOWN;
    }
}

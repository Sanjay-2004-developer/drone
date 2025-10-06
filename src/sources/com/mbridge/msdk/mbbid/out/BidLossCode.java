package com.mbridge.msdk.mbbid.out;

/* loaded from: classes3.dex */
public class BidLossCode {

    /* renamed from: a */
    private static int f21626a;

    private BidLossCode(int i2) {
        f21626a = i2;
    }

    public static BidLossCode bidTimeOut() {
        return new BidLossCode(2);
    }

    public static BidLossCode bidPriceNotHighest() {
        return new BidLossCode(102);
    }

    public static BidLossCode bidWinButNotShow() {
        return new BidLossCode(3001);
    }

    public int getCurrentCode() {
        return f21626a;
    }
}

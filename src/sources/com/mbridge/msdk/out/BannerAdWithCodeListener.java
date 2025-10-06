package com.mbridge.msdk.out;

import com.mbridge.msdk.p330f.C7521a;

/* loaded from: classes3.dex */
public abstract class BannerAdWithCodeListener implements BannerAdListener {
    public abstract void onLoadFailedWithCode(MBridgeIds mBridgeIds, int i2, String str);

    @Override // com.mbridge.msdk.out.BannerAdListener
    public void onLoadFailed(MBridgeIds mBridgeIds, String str) {
        onLoadFailedWithCode(mBridgeIds, C7521a.m25054a(2000, str), str);
    }
}

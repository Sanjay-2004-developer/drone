package com.mbridge.msdk.newinterstitial.out;

import androidx.vectordrawable.graphics.drawable.PathInterpolatorCompat;
import com.mbridge.msdk.out.MBridgeIds;
import com.mbridge.msdk.p330f.C7521a;

/* loaded from: classes3.dex */
public abstract class NewInterstitialWithCodeListener implements NewInterstitialListener {
    public abstract void onResourceLoadFailWithCode(MBridgeIds mBridgeIds, int i2, String str);

    public abstract void onShowFailWithCode(MBridgeIds mBridgeIds, int i2, String str);

    @Override // com.mbridge.msdk.newinterstitial.out.NewInterstitialListener
    public void onResourceLoadFail(MBridgeIds mBridgeIds, String str) {
        onResourceLoadFailWithCode(mBridgeIds, C7521a.m25054a(PathInterpolatorCompat.MAX_NUM_POINTS, str), str);
    }

    @Override // com.mbridge.msdk.newinterstitial.out.NewInterstitialListener
    public void onShowFail(MBridgeIds mBridgeIds, String str) {
        onShowFailWithCode(mBridgeIds, 3900, str);
    }
}

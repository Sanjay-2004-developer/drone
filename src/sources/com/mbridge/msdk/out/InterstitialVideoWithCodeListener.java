package com.mbridge.msdk.out;

import androidx.vectordrawable.graphics.drawable.PathInterpolatorCompat;
import com.mbridge.msdk.interstitialvideo.out.InterstitialVideoListener;
import com.mbridge.msdk.p330f.C7521a;

/* loaded from: classes3.dex */
public abstract class InterstitialVideoWithCodeListener implements InterstitialVideoListener {
    public abstract void onShowFailWithCode(MBridgeIds mBridgeIds, int i2, String str);

    public abstract void onVideoLoadFailWithCode(MBridgeIds mBridgeIds, int i2, String str);

    @Override // com.mbridge.msdk.interstitialvideo.out.InterstitialVideoListener
    public void onVideoLoadFail(MBridgeIds mBridgeIds, String str) {
        onVideoLoadFailWithCode(mBridgeIds, C7521a.m25054a(PathInterpolatorCompat.MAX_NUM_POINTS, str), str);
    }

    @Override // com.mbridge.msdk.interstitialvideo.out.InterstitialVideoListener
    public void onShowFail(MBridgeIds mBridgeIds, String str) {
        onShowFailWithCode(mBridgeIds, 3900, str);
    }
}

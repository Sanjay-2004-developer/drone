package com.mbridge.msdk.out;

import com.mbridge.msdk.p330f.C7521a;

/* loaded from: classes3.dex */
public abstract class MBSplashLoadWithCodeListener implements MBSplashLoadListener {
    public abstract void onLoadFailedWithCode(MBridgeIds mBridgeIds, int i2, String str, int i3);

    @Override // com.mbridge.msdk.out.MBSplashLoadListener
    public void onLoadFailed(MBridgeIds mBridgeIds, String str, int i2) {
        onLoadFailedWithCode(mBridgeIds, C7521a.m25054a(5000, str), str, i2);
    }
}

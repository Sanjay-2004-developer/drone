package com.mbridge.msdk.out;

/* loaded from: classes3.dex */
public interface MBSplashLoadListener {
    void isSupportZoomOut(MBridgeIds mBridgeIds, boolean z);

    void onLoadFailed(MBridgeIds mBridgeIds, String str, int i2);

    void onLoadSuccessed(MBridgeIds mBridgeIds, int i2);
}

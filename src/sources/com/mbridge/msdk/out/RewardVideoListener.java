package com.mbridge.msdk.out;

import com.mbridge.msdk.video.p396bt.module.p399b.InterfaceC8264g;

/* loaded from: classes3.dex */
public interface RewardVideoListener extends InterfaceC8264g {
    @Override // com.mbridge.msdk.video.p396bt.module.p399b.InterfaceC8264g
    void onAdClose(MBridgeIds mBridgeIds, RewardInfo rewardInfo);

    @Override // com.mbridge.msdk.video.p396bt.module.p399b.InterfaceC8264g
    void onAdShow(MBridgeIds mBridgeIds);

    @Override // com.mbridge.msdk.video.p396bt.module.p399b.InterfaceC8264g
    void onEndcardShow(MBridgeIds mBridgeIds);

    @Override // com.mbridge.msdk.video.p396bt.module.p399b.InterfaceC8264g
    void onLoadSuccess(MBridgeIds mBridgeIds);

    @Override // com.mbridge.msdk.video.p396bt.module.p399b.InterfaceC8264g
    void onShowFail(MBridgeIds mBridgeIds, String str);

    @Override // com.mbridge.msdk.video.p396bt.module.p399b.InterfaceC8264g
    void onVideoAdClicked(MBridgeIds mBridgeIds);

    @Override // com.mbridge.msdk.video.p396bt.module.p399b.InterfaceC8264g
    void onVideoComplete(MBridgeIds mBridgeIds);

    @Override // com.mbridge.msdk.video.p396bt.module.p399b.InterfaceC8264g
    void onVideoLoadFail(MBridgeIds mBridgeIds, String str);

    @Override // com.mbridge.msdk.video.p396bt.module.p399b.InterfaceC8264g
    void onVideoLoadSuccess(MBridgeIds mBridgeIds);
}

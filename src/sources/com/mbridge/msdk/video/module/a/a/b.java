package com.mbridge.msdk.video.module.a.a;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.video.module.MBridgeContainerView;
import com.mbridge.msdk.video.module.MBridgeVideoView;

/* compiled from: ContainerViewDefaultListener.java */
/* loaded from: classes4.dex */
public final class b extends d {

    /* renamed from: k, reason: collision with root package name */
    private MBridgeVideoView f16424k;

    /* renamed from: l, reason: collision with root package name */
    private MBridgeContainerView f16425l;

    public b(MBridgeVideoView mBridgeVideoView, MBridgeContainerView mBridgeContainerView, CampaignEx campaignEx, com.mbridge.msdk.videocommon.b.c cVar, com.mbridge.msdk.videocommon.download.a aVar, String str, String str2, com.mbridge.msdk.video.module.a.a aVar2, int i2, boolean z) {
        super(campaignEx, aVar, cVar, str, str2, aVar2, i2, z);
        this.f16424k = mBridgeVideoView;
        this.f16425l = mBridgeContainerView;
        if (mBridgeVideoView == null || mBridgeContainerView == null) {
            this.f16435a = false;
        }
    }

    @Override // com.mbridge.msdk.video.module.a.a.d, com.mbridge.msdk.video.module.a.a.k, com.mbridge.msdk.video.module.a.a.f, com.mbridge.msdk.video.module.a.a
    public final void a(int i2, Object obj) {
        if (this.f16435a) {
            if (i2 == 8) {
                MBridgeContainerView mBridgeContainerView = this.f16425l;
                if (mBridgeContainerView != null) {
                    if (!mBridgeContainerView.showAlertWebView()) {
                        MBridgeVideoView mBridgeVideoView = this.f16424k;
                        if (mBridgeVideoView != null) {
                            mBridgeVideoView.showAlertView();
                        }
                    } else {
                        MBridgeVideoView mBridgeVideoView2 = this.f16424k;
                        if (mBridgeVideoView2 != null) {
                            mBridgeVideoView2.alertWebViewShowed();
                        }
                    }
                } else {
                    MBridgeVideoView mBridgeVideoView3 = this.f16424k;
                    if (mBridgeVideoView3 != null) {
                        mBridgeVideoView3.showAlertView();
                    }
                }
            } else if (i2 == 107) {
                this.f16425l.showVideoClickView(-1);
                this.f16424k.setCover(false);
                this.f16424k.setMiniEndCardState(false);
                this.f16424k.videoOperate(1);
            } else if (i2 == 112) {
                this.f16424k.setCover(true);
                this.f16424k.setMiniEndCardState(true);
                this.f16424k.videoOperate(2);
            } else if (i2 == 115) {
                this.f16425l.resizeMiniCard(this.f16424k.getBorderViewWidth(), this.f16424k.getBorderViewHeight(), this.f16424k.getBorderViewRadius());
            }
        }
        super.a(i2, obj);
    }
}

package com.mbridge.msdk.video.module.p415a.p416a;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.video.module.MBridgeContainerView;
import com.mbridge.msdk.video.module.MBridgeVideoView;
import com.mbridge.msdk.video.module.p415a.InterfaceC8375a;
import com.mbridge.msdk.videocommon.download.C8522a;
import com.mbridge.msdk.videocommon.p421b.C8515c;

/* compiled from: ContainerViewDefaultListener.java */
/* renamed from: com.mbridge.msdk.video.module.a.a.b */
/* loaded from: classes4.dex */
public final class C8377b extends C8379d {

    /* renamed from: k */
    private MBridgeVideoView f23920k;

    /* renamed from: l */
    private MBridgeContainerView f23921l;

    public C8377b(MBridgeVideoView mBridgeVideoView, MBridgeContainerView mBridgeContainerView, CampaignEx campaignEx, C8515c c8515c, C8522a c8522a, String str, String str2, InterfaceC8375a interfaceC8375a, int i2, boolean z) {
        super(campaignEx, c8522a, c8515c, str, str2, interfaceC8375a, i2, z);
        this.f23920k = mBridgeVideoView;
        this.f23921l = mBridgeContainerView;
        if (mBridgeVideoView == null || mBridgeContainerView == null) {
            this.f23931a = false;
        }
    }

    @Override // com.mbridge.msdk.video.module.p415a.p416a.C8379d, com.mbridge.msdk.video.module.p415a.p416a.C8386k, com.mbridge.msdk.video.module.p415a.p416a.C8381f, com.mbridge.msdk.video.module.p415a.InterfaceC8375a
    /* renamed from: a */
    public final void mo28042a(int i2, Object obj) {
        if (this.f23931a) {
            if (i2 == 8) {
                MBridgeContainerView mBridgeContainerView = this.f23921l;
                if (mBridgeContainerView != null) {
                    if (!mBridgeContainerView.showAlertWebView()) {
                        MBridgeVideoView mBridgeVideoView = this.f23920k;
                        if (mBridgeVideoView != null) {
                            mBridgeVideoView.showAlertView();
                        }
                    } else {
                        MBridgeVideoView mBridgeVideoView2 = this.f23920k;
                        if (mBridgeVideoView2 != null) {
                            mBridgeVideoView2.alertWebViewShowed();
                        }
                    }
                } else {
                    MBridgeVideoView mBridgeVideoView3 = this.f23920k;
                    if (mBridgeVideoView3 != null) {
                        mBridgeVideoView3.showAlertView();
                    }
                }
            } else if (i2 == 107) {
                this.f23921l.showVideoClickView(-1);
                this.f23920k.setCover(false);
                this.f23920k.setMiniEndCardState(false);
                this.f23920k.videoOperate(1);
            } else if (i2 == 112) {
                this.f23920k.setCover(true);
                this.f23920k.setMiniEndCardState(true);
                this.f23920k.videoOperate(2);
            } else if (i2 == 115) {
                this.f23921l.resizeMiniCard(this.f23920k.getBorderViewWidth(), this.f23920k.getBorderViewHeight(), this.f23920k.getBorderViewRadius());
            }
        }
        super.mo28042a(i2, obj);
    }
}

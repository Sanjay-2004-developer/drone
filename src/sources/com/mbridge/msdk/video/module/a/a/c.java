package com.mbridge.msdk.video.module.a.a;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.video.signal.factory.IJSFactory;

/* compiled from: ContainerViewJSListener.java */
/* loaded from: classes4.dex */
public final class c extends d {

    /* renamed from: k, reason: collision with root package name */
    private IJSFactory f16426k;

    public c(IJSFactory iJSFactory, CampaignEx campaignEx, com.mbridge.msdk.videocommon.b.c cVar, com.mbridge.msdk.videocommon.download.a aVar, String str, String str2, com.mbridge.msdk.video.module.a.a aVar2, int i2, boolean z) {
        super(campaignEx, aVar, cVar, str, str2, aVar2, i2, z);
        this.f16426k = iJSFactory;
        if (iJSFactory == null) {
            this.f16435a = false;
        }
    }

    @Override // com.mbridge.msdk.video.module.a.a.d, com.mbridge.msdk.video.module.a.a.k, com.mbridge.msdk.video.module.a.a.f, com.mbridge.msdk.video.module.a.a
    public final void a(int i2, Object obj) {
        if (this.f16435a) {
            if (i2 != 8) {
                if (i2 == 105) {
                    this.f16426k.getJSNotifyProxy().a(3, obj.toString());
                    i2 = -1;
                } else if (i2 == 107) {
                    this.f16426k.getJSContainerModule().showVideoClickView(-1);
                    this.f16426k.getJSVideoModule().setCover(false);
                    this.f16426k.getJSVideoModule().setMiniEndCardState(false);
                    this.f16426k.getJSVideoModule().videoOperate(1);
                } else if (i2 == 112) {
                    this.f16426k.getJSVideoModule().setCover(true);
                    this.f16426k.getJSVideoModule().setMiniEndCardState(true);
                    this.f16426k.getJSVideoModule().videoOperate(2);
                } else if (i2 == 115) {
                    com.mbridge.msdk.video.signal.i jSVideoModule = this.f16426k.getJSVideoModule();
                    this.f16426k.getJSContainerModule().resizeMiniCard(jSVideoModule.getBorderViewWidth(), jSVideoModule.getBorderViewHeight(), jSVideoModule.getBorderViewRadius());
                }
            } else if (!this.f16426k.getJSContainerModule().showAlertWebView()) {
                this.f16426k.getJSVideoModule().showAlertView();
            } else {
                this.f16426k.getJSVideoModule().alertWebViewShowed();
            }
        }
        super.a(i2, obj);
    }
}

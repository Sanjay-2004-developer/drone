package com.mbridge.msdk.video.module.p415a.p416a;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.video.module.p415a.InterfaceC8375a;
import com.mbridge.msdk.video.signal.InterfaceC8509i;
import com.mbridge.msdk.video.signal.factory.IJSFactory;
import com.mbridge.msdk.videocommon.download.C8522a;
import com.mbridge.msdk.videocommon.p421b.C8515c;

/* compiled from: ContainerViewJSListener.java */
/* renamed from: com.mbridge.msdk.video.module.a.a.c */
/* loaded from: classes4.dex */
public final class C8378c extends C8379d {

    /* renamed from: k */
    private IJSFactory f23922k;

    public C8378c(IJSFactory iJSFactory, CampaignEx campaignEx, C8515c c8515c, C8522a c8522a, String str, String str2, InterfaceC8375a interfaceC8375a, int i2, boolean z) {
        super(campaignEx, c8522a, c8515c, str, str2, interfaceC8375a, i2, z);
        this.f23922k = iJSFactory;
        if (iJSFactory == null) {
            this.f23931a = false;
        }
    }

    @Override // com.mbridge.msdk.video.module.p415a.p416a.C8379d, com.mbridge.msdk.video.module.p415a.p416a.C8386k, com.mbridge.msdk.video.module.p415a.p416a.C8381f, com.mbridge.msdk.video.module.p415a.InterfaceC8375a
    /* renamed from: a */
    public final void mo28042a(int i2, Object obj) {
        if (this.f23931a) {
            if (i2 != 8) {
                if (i2 == 105) {
                    this.f23922k.getJSNotifyProxy().mo28538a(3, obj.toString());
                    i2 = -1;
                } else if (i2 == 107) {
                    this.f23922k.getJSContainerModule().showVideoClickView(-1);
                    this.f23922k.getJSVideoModule().setCover(false);
                    this.f23922k.getJSVideoModule().setMiniEndCardState(false);
                    this.f23922k.getJSVideoModule().videoOperate(1);
                } else if (i2 == 112) {
                    this.f23922k.getJSVideoModule().setCover(true);
                    this.f23922k.getJSVideoModule().setMiniEndCardState(true);
                    this.f23922k.getJSVideoModule().videoOperate(2);
                } else if (i2 == 115) {
                    InterfaceC8509i jSVideoModule = this.f23922k.getJSVideoModule();
                    this.f23922k.getJSContainerModule().resizeMiniCard(jSVideoModule.getBorderViewWidth(), jSVideoModule.getBorderViewHeight(), jSVideoModule.getBorderViewRadius());
                }
            } else if (!this.f23922k.getJSContainerModule().showAlertWebView()) {
                this.f23922k.getJSVideoModule().showAlertView();
            } else {
                this.f23922k.getJSVideoModule().alertWebViewShowed();
            }
        }
        super.mo28042a(i2, obj);
    }
}

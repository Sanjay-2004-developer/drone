package com.mbridge.msdk.video.module.p415a.p416a;

import com.mbridge.msdk.video.module.MBridgeClickMiniCardView;
import com.mbridge.msdk.video.module.p415a.InterfaceC8375a;

/* compiled from: MiniCardProxyNotifyListener.java */
/* renamed from: com.mbridge.msdk.video.module.a.a.g */
/* loaded from: classes4.dex */
public final class C8382g extends C8384i {

    /* renamed from: a */
    private MBridgeClickMiniCardView f23928a;

    public C8382g(MBridgeClickMiniCardView mBridgeClickMiniCardView, InterfaceC8375a interfaceC8375a) {
        super(interfaceC8375a);
        this.f23928a = mBridgeClickMiniCardView;
    }

    @Override // com.mbridge.msdk.video.module.p415a.p416a.C8384i, com.mbridge.msdk.video.module.p415a.p416a.C8381f, com.mbridge.msdk.video.module.p415a.InterfaceC8375a
    /* renamed from: a */
    public final void mo28042a(int i2, Object obj) {
        boolean z = false;
        switch (i2) {
            case 100:
                MBridgeClickMiniCardView mBridgeClickMiniCardView = this.f23928a;
                if (mBridgeClickMiniCardView != null) {
                    mBridgeClickMiniCardView.webviewshow();
                    MBridgeClickMiniCardView mBridgeClickMiniCardView2 = this.f23928a;
                    mBridgeClickMiniCardView2.onSelfConfigurationChanged(mBridgeClickMiniCardView2.getResources().getConfiguration());
                    break;
                }
                break;
            case 101:
            case 102:
                z = true;
                break;
            case 103:
                i2 = 107;
                break;
        }
        if (z) {
            return;
        }
        super.mo28042a(i2, obj);
    }
}

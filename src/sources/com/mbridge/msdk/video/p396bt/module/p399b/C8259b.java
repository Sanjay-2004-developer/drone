package com.mbridge.msdk.video.p396bt.module.p399b;

import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.videocommon.p421b.C8515c;

/* compiled from: DefaultShowRewardListener.java */
/* renamed from: com.mbridge.msdk.video.bt.module.b.b */
/* loaded from: classes4.dex */
public class C8259b implements InterfaceC8265h {
    @Override // com.mbridge.msdk.video.p396bt.module.p399b.InterfaceC8265h
    /* renamed from: a */
    public void mo27488a() {
        C7712aa.m26192a("ShowRewardListener", "onAdShow");
    }

    @Override // com.mbridge.msdk.video.p396bt.module.p399b.InterfaceC8265h
    /* renamed from: a */
    public void mo27493a(boolean z, C8515c c8515c) {
        C7712aa.m26192a("ShowRewardListener", "onAdClose:isCompleteView:" + z + ",reward:" + c8515c);
    }

    @Override // com.mbridge.msdk.video.p396bt.module.p399b.InterfaceC8265h
    /* renamed from: a */
    public void mo27490a(String str) {
        C7712aa.m26192a("ShowRewardListener", "onShowFail:" + str);
    }

    @Override // com.mbridge.msdk.video.p396bt.module.p399b.InterfaceC8265h
    /* renamed from: a */
    public void mo27494a(boolean z, String str, String str2) {
        C7712aa.m26192a("ShowRewardListener", "onVideoAdClicked:" + str2);
    }

    @Override // com.mbridge.msdk.video.p396bt.module.p399b.InterfaceC8265h
    /* renamed from: a */
    public void mo27491a(String str, String str2) {
        C7712aa.m26192a("ShowRewardListener", "onVideoComplete: " + str2);
    }

    @Override // com.mbridge.msdk.video.p396bt.module.p399b.InterfaceC8265h
    /* renamed from: a */
    public void mo27492a(boolean z, int i2) {
        C7712aa.m26192a("ShowRewardListener", "onAdCloseWithIVReward: " + z + "  " + i2);
    }

    @Override // com.mbridge.msdk.video.p396bt.module.p399b.InterfaceC8265h
    /* renamed from: b */
    public void mo27495b(String str, String str2) {
        C7712aa.m26192a("ShowRewardListener", "onEndcardShow: " + str2);
    }

    @Override // com.mbridge.msdk.video.p396bt.module.p399b.InterfaceC8265h
    /* renamed from: a */
    public void mo27489a(int i2, String str, String str2) {
        C7712aa.m26192a("ShowRewardListener", "onAutoLoad: " + str2);
    }
}

package com.mbridge.msdk.video.p396bt.module.p399b;

import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.video.p396bt.module.p398a.InterfaceC8257b;
import com.mbridge.msdk.videocommon.p421b.C8515c;

/* compiled from: H5ShowRewardListener.java */
/* renamed from: com.mbridge.msdk.video.bt.module.b.c */
/* loaded from: classes4.dex */
public final class C8260c extends C8259b {

    /* renamed from: a */
    private InterfaceC8257b f23338a;

    /* renamed from: b */
    private String f23339b;

    public C8260c(InterfaceC8257b interfaceC8257b, String str) {
        this.f23338a = interfaceC8257b;
        this.f23339b = str;
    }

    @Override // com.mbridge.msdk.video.p396bt.module.p399b.C8259b, com.mbridge.msdk.video.p396bt.module.p399b.InterfaceC8265h
    /* renamed from: a */
    public final void mo27488a() {
        if (this.f23338a != null) {
            C7712aa.m26192a("H5ShowRewardListener", "onAdShow");
            this.f23338a.mo28077a(this.f23339b);
        }
    }

    @Override // com.mbridge.msdk.video.p396bt.module.p399b.C8259b, com.mbridge.msdk.video.p396bt.module.p399b.InterfaceC8265h
    /* renamed from: a */
    public final void mo27493a(boolean z, C8515c c8515c) {
        if (this.f23338a != null) {
            C7712aa.m26192a("H5ShowRewardListener", "onAdClose");
            this.f23338a.mo28081a(this.f23339b, z, c8515c);
        }
    }

    @Override // com.mbridge.msdk.video.p396bt.module.p399b.C8259b, com.mbridge.msdk.video.p396bt.module.p399b.InterfaceC8265h
    /* renamed from: a */
    public final void mo27490a(String str) {
        if (this.f23338a != null) {
            C7712aa.m26192a("H5ShowRewardListener", "onShowFail");
            this.f23338a.mo28079a(this.f23339b, str);
        }
    }

    @Override // com.mbridge.msdk.video.p396bt.module.p399b.C8259b, com.mbridge.msdk.video.p396bt.module.p399b.InterfaceC8265h
    /* renamed from: a */
    public final void mo27494a(boolean z, String str, String str2) {
        if (this.f23338a != null) {
            C7712aa.m26192a("H5ShowRewardListener", "onVideoAdClicked");
            this.f23338a.mo28080a(this.f23339b, str, str2);
        }
    }

    @Override // com.mbridge.msdk.video.p396bt.module.p399b.C8259b, com.mbridge.msdk.video.p396bt.module.p399b.InterfaceC8265h
    /* renamed from: a */
    public final void mo27491a(String str, String str2) {
        if (this.f23338a != null) {
            C7712aa.m26192a("H5ShowRewardListener", "onVideoComplete");
            this.f23338a.mo28083b(this.f23339b, str, str2);
        }
    }

    @Override // com.mbridge.msdk.video.p396bt.module.p399b.C8259b, com.mbridge.msdk.video.p396bt.module.p399b.InterfaceC8265h
    /* renamed from: b */
    public final void mo27495b(String str, String str2) {
        if (this.f23338a != null) {
            C7712aa.m26192a("H5ShowRewardListener", "onEndcardShow");
            this.f23338a.mo28084c(this.f23339b, str, str2);
        }
    }

    @Override // com.mbridge.msdk.video.p396bt.module.p399b.C8259b, com.mbridge.msdk.video.p396bt.module.p399b.InterfaceC8265h
    /* renamed from: a */
    public final void mo27489a(int i2, String str, String str2) {
        if (this.f23338a != null) {
            C7712aa.m26192a("H5ShowRewardListener", "onAutoLoad");
            this.f23338a.mo28078a(this.f23339b, i2, str, str2);
        }
    }
}

package com.mbridge.msdk.video.bt.module.b;

import com.mbridge.msdk.foundation.tools.aa;

/* compiled from: H5ShowRewardListener.java */
/* loaded from: classes4.dex */
public final class c extends b {

    /* renamed from: a, reason: collision with root package name */
    private com.mbridge.msdk.video.bt.module.a.b f16016a;

    /* renamed from: b, reason: collision with root package name */
    private String f16017b;

    public c(com.mbridge.msdk.video.bt.module.a.b bVar, String str) {
        this.f16016a = bVar;
        this.f16017b = str;
    }

    @Override // com.mbridge.msdk.video.bt.module.b.b, com.mbridge.msdk.video.bt.module.b.h
    public final void a() {
        if (this.f16016a != null) {
            aa.a("H5ShowRewardListener", "onAdShow");
            this.f16016a.a(this.f16017b);
        }
    }

    @Override // com.mbridge.msdk.video.bt.module.b.b, com.mbridge.msdk.video.bt.module.b.h
    public final void a(boolean z, com.mbridge.msdk.videocommon.b.c cVar) {
        if (this.f16016a != null) {
            aa.a("H5ShowRewardListener", "onAdClose");
            this.f16016a.a(this.f16017b, z, cVar);
        }
    }

    @Override // com.mbridge.msdk.video.bt.module.b.b, com.mbridge.msdk.video.bt.module.b.h
    public final void a(String str) {
        if (this.f16016a != null) {
            aa.a("H5ShowRewardListener", "onShowFail");
            this.f16016a.a(this.f16017b, str);
        }
    }

    @Override // com.mbridge.msdk.video.bt.module.b.b, com.mbridge.msdk.video.bt.module.b.h
    public final void a(boolean z, String str, String str2) {
        if (this.f16016a != null) {
            aa.a("H5ShowRewardListener", "onVideoAdClicked");
            this.f16016a.a(this.f16017b, str, str2);
        }
    }

    @Override // com.mbridge.msdk.video.bt.module.b.b, com.mbridge.msdk.video.bt.module.b.h
    public final void a(String str, String str2) {
        if (this.f16016a != null) {
            aa.a("H5ShowRewardListener", "onVideoComplete");
            this.f16016a.b(this.f16017b, str, str2);
        }
    }

    @Override // com.mbridge.msdk.video.bt.module.b.b, com.mbridge.msdk.video.bt.module.b.h
    public final void b(String str, String str2) {
        if (this.f16016a != null) {
            aa.a("H5ShowRewardListener", "onEndcardShow");
            this.f16016a.c(this.f16017b, str, str2);
        }
    }

    @Override // com.mbridge.msdk.video.bt.module.b.b, com.mbridge.msdk.video.bt.module.b.h
    public final void a(int i2, String str, String str2) {
        if (this.f16016a != null) {
            aa.a("H5ShowRewardListener", "onAutoLoad");
            this.f16016a.a(this.f16017b, i2, str, str2);
        }
    }
}

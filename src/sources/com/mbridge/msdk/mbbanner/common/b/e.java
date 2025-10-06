package com.mbridge.msdk.mbbanner.common.b;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.videocommon.download.g;

/* compiled from: DownloadBannerUrlListener.java */
/* loaded from: classes3.dex */
public class e implements g.b {

    /* renamed from: a, reason: collision with root package name */
    private static final String f14522a = "e";

    /* renamed from: b, reason: collision with root package name */
    private String f14523b;

    /* renamed from: c, reason: collision with root package name */
    private com.mbridge.msdk.mbbanner.common.c.b f14524c;

    /* renamed from: d, reason: collision with root package name */
    private CampaignEx f14525d;

    public e(com.mbridge.msdk.mbbanner.common.c.b bVar, String str, CampaignEx campaignEx) {
        this.f14524c = bVar;
        this.f14523b = str;
        this.f14525d = campaignEx;
    }

    @Override // com.mbridge.msdk.videocommon.download.g.a
    public final void a(String str, String str2, boolean z) {
        com.mbridge.msdk.mbbanner.common.c.b bVar = this.f14524c;
        if (bVar != null) {
            bVar.a(this.f14523b, 3, str, true, this.f14525d);
        }
    }

    @Override // com.mbridge.msdk.videocommon.download.g.a
    public final void a(String str, String str2) {
        com.mbridge.msdk.mbbanner.common.c.b bVar = this.f14524c;
        if (bVar != null) {
            bVar.a(this.f14523b, 3, str, false, this.f14525d);
        }
    }
}

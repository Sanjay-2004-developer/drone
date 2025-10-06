package com.mbridge.msdk.mbbanner.common.p364b;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.mbbanner.common.p365c.C7805b;
import com.mbridge.msdk.videocommon.download.C8528g;

/* compiled from: DownloadBannerUrlListener.java */
/* renamed from: com.mbridge.msdk.mbbanner.common.b.e */
/* loaded from: classes3.dex */
public class C7796e implements C8528g.b {

    /* renamed from: a */
    private static final String f21453a = "e";

    /* renamed from: b */
    private String f21454b;

    /* renamed from: c */
    private C7805b f21455c;

    /* renamed from: d */
    private CampaignEx f21456d;

    public C7796e(C7805b c7805b, String str, CampaignEx campaignEx) {
        this.f21455c = c7805b;
        this.f21454b = str;
        this.f21456d = campaignEx;
    }

    @Override // com.mbridge.msdk.videocommon.download.C8528g.a
    /* renamed from: a */
    public final void mo24034a(String str, String str2, boolean z) {
        C7805b c7805b = this.f21455c;
        if (c7805b != null) {
            c7805b.m26739a(this.f21454b, 3, str, true, this.f21456d);
        }
    }

    @Override // com.mbridge.msdk.videocommon.download.C8528g.a
    /* renamed from: a */
    public final void mo24033a(String str, String str2) {
        C7805b c7805b = this.f21455c;
        if (c7805b != null) {
            c7805b.m26739a(this.f21454b, 3, str, false, this.f21456d);
        }
    }
}

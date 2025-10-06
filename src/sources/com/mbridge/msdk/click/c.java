package com.mbridge.msdk.click;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.mbridge.msdk.click.entity.JumpLoaderResult;
import com.mbridge.msdk.foundation.entity.CampaignEx;

/* compiled from: CommonJumpLoader.java */
/* loaded from: classes3.dex */
public final class c extends d {

    /* renamed from: d, reason: collision with root package name */
    private int f12437d;

    /* renamed from: g, reason: collision with root package name */
    private com.mbridge.msdk.foundation.same.e.b f12440g;

    /* renamed from: h, reason: collision with root package name */
    private m f12441h;

    /* renamed from: b, reason: collision with root package name */
    private int f12435b = 0;

    /* renamed from: c, reason: collision with root package name */
    private String f12436c = null;

    /* renamed from: a, reason: collision with root package name */
    JumpLoaderResult f12434a = null;

    /* renamed from: e, reason: collision with root package name */
    private e f12438e = null;

    /* renamed from: f, reason: collision with root package name */
    private boolean f12439f = true;

    /* renamed from: i, reason: collision with root package name */
    private Handler f12442i = new Handler(Looper.getMainLooper());

    public c(Context context) {
        this.f12440g = new com.mbridge.msdk.foundation.same.e.b(context);
        this.f12441h = new m(context);
    }

    public final void a(String str, CampaignEx campaignEx, e eVar, String str2, boolean z, boolean z2, int i2) {
        String str3;
        boolean z3;
        this.f12436c = str2;
        this.f12438e = eVar;
        this.f12434a = null;
        this.f12437d = i2;
        if (campaignEx != null) {
            boolean z4 = CampaignEx.CLICKMODE_ON.equals(campaignEx.getClick_mode()) || "6".equals(campaignEx.getClick_mode());
            str3 = campaignEx.getId();
            z3 = z4;
        } else {
            str3 = "";
            z3 = false;
        }
        this.f12441h.a(str2, eVar, z3, str3, str, campaignEx, z, z2, i2);
    }

    public final void a(String str, CampaignEx campaignEx, e eVar) {
        this.f12436c = new String(campaignEx.getClickURL());
        this.f12438e = eVar;
        this.f12434a = null;
        this.f12441h.a(campaignEx.getClickURL(), eVar, CampaignEx.CLICKMODE_ON.equals(campaignEx.getClick_mode()) || "6".equals(campaignEx.getClick_mode()), campaignEx.getId(), str, campaignEx, true, false, com.mbridge.msdk.click.a.a.f12398j);
    }

    @Override // com.mbridge.msdk.click.d
    public final void a() {
        this.f12439f = false;
    }
}

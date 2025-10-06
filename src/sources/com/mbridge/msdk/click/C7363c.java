package com.mbridge.msdk.click;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.mbridge.msdk.click.entity.JumpLoaderResult;
import com.mbridge.msdk.click.p315a.C7358a;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.p343e.C7626b;

/* compiled from: CommonJumpLoader.java */
/* renamed from: com.mbridge.msdk.click.c */
/* loaded from: classes3.dex */
public final class C7363c extends C7364d {

    /* renamed from: d */
    private int f19194d;

    /* renamed from: g */
    private C7626b f19197g;

    /* renamed from: h */
    private C7375m f19198h;

    /* renamed from: b */
    private int f19192b = 0;

    /* renamed from: c */
    private String f19193c = null;

    /* renamed from: a */
    JumpLoaderResult f19191a = null;

    /* renamed from: e */
    private InterfaceC7365e f19195e = null;

    /* renamed from: f */
    private boolean f19196f = true;

    /* renamed from: i */
    private Handler f19199i = new Handler(Looper.getMainLooper());

    public C7363c(Context context) {
        this.f19197g = new C7626b(context);
        this.f19198h = new C7375m(context);
    }

    /* renamed from: a */
    public final void m24541a(String str, CampaignEx campaignEx, InterfaceC7365e interfaceC7365e, String str2, boolean z, boolean z2, int i2) {
        String str3;
        boolean z3;
        this.f19193c = str2;
        this.f19195e = interfaceC7365e;
        this.f19191a = null;
        this.f19194d = i2;
        if (campaignEx != null) {
            boolean z4 = CampaignEx.CLICKMODE_ON.equals(campaignEx.getClick_mode()) || "6".equals(campaignEx.getClick_mode());
            str3 = campaignEx.getId();
            z3 = z4;
        } else {
            str3 = "";
            z3 = false;
        }
        this.f19198h.m24619a(str2, interfaceC7365e, z3, str3, str, campaignEx, z, z2, i2);
    }

    /* renamed from: a */
    public final void m24540a(String str, CampaignEx campaignEx, InterfaceC7365e interfaceC7365e) {
        this.f19193c = new String(campaignEx.getClickURL());
        this.f19195e = interfaceC7365e;
        this.f19191a = null;
        this.f19198h.m24619a(campaignEx.getClickURL(), interfaceC7365e, CampaignEx.CLICKMODE_ON.equals(campaignEx.getClick_mode()) || "6".equals(campaignEx.getClick_mode()), campaignEx.getId(), str, campaignEx, true, false, C7358a.f19155j);
    }

    @Override // com.mbridge.msdk.click.C7364d
    /* renamed from: a */
    public final void mo24539a() {
        this.f19196f = false;
    }
}

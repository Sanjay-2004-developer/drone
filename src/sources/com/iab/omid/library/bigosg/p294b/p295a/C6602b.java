package com.iab.omid.library.bigosg.p294b.p295a;

import com.iab.omid.library.bigosg.p294b.C6615l;
import com.iab.omid.library.bigosg.p298e.C6630d;
import com.mbridge.msdk.foundation.entity.CampaignEx;

/* renamed from: com.iab.omid.library.bigosg.b.a.b */
/* loaded from: classes3.dex */
public final class C6602b {

    /* renamed from: a */
    public final C6615l f13871a;

    public C6602b(C6615l c6615l) {
        this.f13871a = c6615l;
    }

    /* renamed from: a */
    public static void m19453a(float f2) {
        if (f2 < 0.0f || f2 > 1.0f) {
            throw new IllegalArgumentException("Invalid Media volume");
        }
    }

    /* renamed from: a */
    public final void m19454a() {
        C6630d.m19523b(this.f13871a);
        this.f13871a.f13935c.m19534a("firstQuartile");
    }

    /* renamed from: b */
    public final void m19455b() {
        C6630d.m19523b(this.f13871a);
        this.f13871a.f13935c.m19534a(CampaignEx.JSON_NATIVE_VIDEO_MIDPOINT);
    }

    /* renamed from: c */
    public final void m19456c() {
        C6630d.m19523b(this.f13871a);
        this.f13871a.f13935c.m19534a("thirdQuartile");
    }

    /* renamed from: d */
    public final void m19457d() {
        C6630d.m19523b(this.f13871a);
        this.f13871a.f13935c.m19534a(CampaignEx.JSON_NATIVE_VIDEO_COMPLETE);
    }

    /* renamed from: e */
    public final void m19458e() {
        C6630d.m19523b(this.f13871a);
        this.f13871a.f13935c.m19534a(CampaignEx.JSON_NATIVE_VIDEO_PAUSE);
    }

    /* renamed from: f */
    public final void m19459f() {
        C6630d.m19523b(this.f13871a);
        this.f13871a.f13935c.m19534a(CampaignEx.JSON_NATIVE_VIDEO_RESUME);
    }

    /* renamed from: g */
    public final void m19460g() {
        C6630d.m19523b(this.f13871a);
        this.f13871a.f13935c.m19534a("bufferStart");
    }

    /* renamed from: h */
    public final void m19461h() {
        C6630d.m19523b(this.f13871a);
        this.f13871a.f13935c.m19534a("bufferFinish");
    }

    /* renamed from: i */
    public final void m19462i() {
        C6630d.m19523b(this.f13871a);
        this.f13871a.f13935c.m19534a("skipped");
    }
}

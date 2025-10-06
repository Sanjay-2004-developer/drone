package com.iab.omid.library.bigosg.b.a;

import com.iab.omid.library.bigosg.b.l;
import com.mbridge.msdk.foundation.entity.CampaignEx;

/* loaded from: classes3.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final l f8179a;

    public b(l lVar) {
        this.f8179a = lVar;
    }

    public static void a(float f2) {
        if (f2 < 0.0f || f2 > 1.0f) {
            throw new IllegalArgumentException("Invalid Media volume");
        }
    }

    public final void a() {
        com.iab.omid.library.bigosg.e.d.b(this.f8179a);
        this.f8179a.f8243c.a("firstQuartile");
    }

    public final void b() {
        com.iab.omid.library.bigosg.e.d.b(this.f8179a);
        this.f8179a.f8243c.a(CampaignEx.JSON_NATIVE_VIDEO_MIDPOINT);
    }

    public final void c() {
        com.iab.omid.library.bigosg.e.d.b(this.f8179a);
        this.f8179a.f8243c.a("thirdQuartile");
    }

    public final void d() {
        com.iab.omid.library.bigosg.e.d.b(this.f8179a);
        this.f8179a.f8243c.a(CampaignEx.JSON_NATIVE_VIDEO_COMPLETE);
    }

    public final void e() {
        com.iab.omid.library.bigosg.e.d.b(this.f8179a);
        this.f8179a.f8243c.a(CampaignEx.JSON_NATIVE_VIDEO_PAUSE);
    }

    public final void f() {
        com.iab.omid.library.bigosg.e.d.b(this.f8179a);
        this.f8179a.f8243c.a(CampaignEx.JSON_NATIVE_VIDEO_RESUME);
    }

    public final void g() {
        com.iab.omid.library.bigosg.e.d.b(this.f8179a);
        this.f8179a.f8243c.a("bufferStart");
    }

    public final void h() {
        com.iab.omid.library.bigosg.e.d.b(this.f8179a);
        this.f8179a.f8243c.a("bufferFinish");
    }

    public final void i() {
        com.iab.omid.library.bigosg.e.d.b(this.f8179a);
        this.f8179a.f8243c.a("skipped");
    }
}

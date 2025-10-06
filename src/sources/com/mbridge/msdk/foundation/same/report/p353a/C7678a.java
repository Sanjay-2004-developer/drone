package com.mbridge.msdk.foundation.same.report.p353a;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.entity.C7595h;
import com.mbridge.msdk.foundation.p337db.C7546h;
import com.mbridge.msdk.foundation.p337db.C7550l;
import com.mbridge.msdk.foundation.tools.C7748w;

/* compiled from: CampaignRequestTimeUtil.java */
/* renamed from: com.mbridge.msdk.foundation.same.report.a.a */
/* loaded from: classes3.dex */
public final class C7678a {

    /* renamed from: a */
    private C7595h f20871a;

    /* renamed from: b */
    private C7546h f20872b;

    /* renamed from: c */
    private Context f20873c;

    public C7678a(C7595h c7595h) {
        Context context;
        this.f20872b = null;
        this.f20871a = c7595h;
        Context m25238g = C7535b.m25216d().m25238g();
        this.f20873c = m25238g;
        this.f20872b = C7546h.m25341a(m25238g);
        if (this.f20871a == null || (context = this.f20873c) == null) {
            return;
        }
        int m26456r = C7748w.m26456r(context);
        this.f20871a.m25504d(m26456r);
        this.f20871a.m25502c(C7748w.m26421a(this.f20873c, m26456r));
    }

    /* renamed from: a */
    public final void m25919a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f20871a.m25496a(str);
    }

    /* renamed from: a */
    public final void m25918a(int i2) {
        C7595h c7595h = this.f20871a;
        if (c7595h != null) {
            c7595h.m25498b(i2);
        }
    }

    /* renamed from: b */
    public final void m25920b(int i2) {
        C7595h c7595h = this.f20871a;
        if (c7595h != null) {
            c7595h.m25501c(i2);
        }
    }

    /* renamed from: a */
    public final void m25917a() {
        if (this.f20871a != null) {
            C7550l.m25360a(this.f20872b).m25363a(this.f20871a);
        }
    }

    /* renamed from: b */
    public final void m25921b(String str) {
        C7595h c7595h = this.f20871a;
        if (c7595h != null) {
            c7595h.m25499b(str);
        }
    }

    /* renamed from: c */
    public final void m25922c(int i2) {
        C7595h c7595h = this.f20871a;
        if (c7595h != null) {
            c7595h.m25495a(i2);
        }
    }
}

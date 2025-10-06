package com.mbridge.msdk.foundation.same.report.a;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.controller.b;
import com.mbridge.msdk.foundation.db.l;
import com.mbridge.msdk.foundation.entity.h;
import com.mbridge.msdk.foundation.tools.w;

/* compiled from: CampaignRequestTimeUtil.java */
/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private h f13969a;

    /* renamed from: b, reason: collision with root package name */
    private com.mbridge.msdk.foundation.db.h f13970b;

    /* renamed from: c, reason: collision with root package name */
    private Context f13971c;

    public a(h hVar) {
        Context context;
        this.f13970b = null;
        this.f13969a = hVar;
        Context g2 = b.d().g();
        this.f13971c = g2;
        this.f13970b = com.mbridge.msdk.foundation.db.h.a(g2);
        if (this.f13969a == null || (context = this.f13971c) == null) {
            return;
        }
        int r2 = w.r(context);
        this.f13969a.d(r2);
        this.f13969a.c(w.a(this.f13971c, r2));
    }

    public final void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f13969a.a(str);
    }

    public final void a(int i2) {
        h hVar = this.f13969a;
        if (hVar != null) {
            hVar.b(i2);
        }
    }

    public final void b(int i2) {
        h hVar = this.f13969a;
        if (hVar != null) {
            hVar.c(i2);
        }
    }

    public final void a() {
        if (this.f13969a != null) {
            l.a(this.f13970b).a(this.f13969a);
        }
    }

    public final void b(String str) {
        h hVar = this.f13969a;
        if (hVar != null) {
            hVar.b(str);
        }
    }

    public final void c(int i2) {
        h hVar = this.f13969a;
        if (hVar != null) {
            hVar.a(i2);
        }
    }
}

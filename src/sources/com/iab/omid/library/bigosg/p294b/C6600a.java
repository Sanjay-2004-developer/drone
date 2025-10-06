package com.iab.omid.library.bigosg.p294b;

import com.iab.omid.library.bigosg.p296c.C6621e;
import com.iab.omid.library.bigosg.p298e.C6630d;

/* renamed from: com.iab.omid.library.bigosg.b.a */
/* loaded from: classes3.dex */
public final class C6600a {

    /* renamed from: a */
    public final C6615l f13866a;

    public C6600a(C6615l c6615l) {
        this.f13866a = c6615l;
    }

    /* renamed from: a */
    public final void m19452a() {
        C6630d.m19520a(this.f13866a);
        C6630d.m19524c(this.f13866a);
        if (!this.f13866a.m19476f()) {
            try {
                this.f13866a.mo19465a();
            } catch (Exception unused) {
            }
        }
        if (this.f13866a.m19476f()) {
            C6615l c6615l = this.f13866a;
            if (c6615l.f13939g) {
                throw new IllegalStateException("Impression event can only be sent once");
            }
            C6621e.m19493a().m19500a(c6615l.f13935c.m19537c(), "publishImpressionEvent", new Object[0]);
            c6615l.f13939g = true;
        }
    }
}

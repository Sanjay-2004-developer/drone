package com.iab.omid.library.bigosg.b;

/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final l f8174a;

    public a(l lVar) {
        this.f8174a = lVar;
    }

    public final void a() {
        com.iab.omid.library.bigosg.e.d.a(this.f8174a);
        com.iab.omid.library.bigosg.e.d.c(this.f8174a);
        if (!this.f8174a.f()) {
            try {
                this.f8174a.a();
            } catch (Exception unused) {
            }
        }
        if (this.f8174a.f()) {
            l lVar = this.f8174a;
            if (lVar.f8247g) {
                throw new IllegalStateException("Impression event can only be sent once");
            }
            com.iab.omid.library.bigosg.c.e.a().a(lVar.f8243c.c(), "publishImpressionEvent", new Object[0]);
            lVar.f8247g = true;
        }
    }
}

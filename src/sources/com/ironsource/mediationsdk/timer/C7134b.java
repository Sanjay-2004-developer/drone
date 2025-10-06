package com.ironsource.mediationsdk.timer;

/* renamed from: com.ironsource.mediationsdk.timer.b */
/* loaded from: classes3.dex */
public class C7134b extends AbstractC7133a<a> {

    /* renamed from: com.ironsource.mediationsdk.timer.b$a */
    public interface a {
        /* renamed from: a */
        void m22506a();
    }

    public C7134b(long j2) {
        super(j2);
    }

    /* renamed from: a */
    public void m22504a(a aVar) {
        m22499a((C7134b) aVar);
    }

    @Override // com.ironsource.mediationsdk.timer.AbstractC7133a
    /* renamed from: b */
    protected void mo22501b() {
        T t = this.f16682c;
        if (t != 0) {
            ((a) t).m22506a();
        }
    }

    /* renamed from: e */
    public void m22505e() {
        m22502c();
    }
}

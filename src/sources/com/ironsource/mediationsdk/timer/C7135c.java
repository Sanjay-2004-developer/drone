package com.ironsource.mediationsdk.timer;

/* renamed from: com.ironsource.mediationsdk.timer.c */
/* loaded from: classes3.dex */
public class C7135c extends AbstractC7133a<a> {

    /* renamed from: com.ironsource.mediationsdk.timer.c$a */
    public interface a {
        /* renamed from: a */
        void mo21075a();
    }

    public C7135c(long j2) {
        super(j2);
    }

    /* renamed from: a */
    public void m22507a(a aVar) {
        m22499a((C7135c) aVar);
    }

    @Override // com.ironsource.mediationsdk.timer.AbstractC7133a
    /* renamed from: b */
    protected void mo22501b() {
        T t = this.f16682c;
        if (t != 0) {
            ((a) t).mo21075a();
        }
    }

    /* renamed from: e */
    public void m22508e() {
        m22502c();
    }
}

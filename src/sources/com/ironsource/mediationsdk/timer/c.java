package com.ironsource.mediationsdk.timer;

/* loaded from: classes3.dex */
public class c extends com.ironsource.mediationsdk.timer.a<a> {

    public interface a {
        void a();
    }

    public c(long j2) {
        super(j2);
    }

    public void a(a aVar) {
        a((c) aVar);
    }

    @Override // com.ironsource.mediationsdk.timer.a
    protected void b() {
        T t = this.f10534c;
        if (t != 0) {
            ((a) t).a();
        }
    }

    public void e() {
        c();
    }
}

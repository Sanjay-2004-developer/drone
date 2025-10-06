package com.bytedance.sdk.component.a;

/* compiled from: BaseStatefulMethod.java */
/* loaded from: classes2.dex */
public abstract class d<P, R> extends com.bytedance.sdk.component.a.b<P, R> {

    /* renamed from: a, reason: collision with root package name */
    private boolean f2276a = true;

    /* renamed from: b, reason: collision with root package name */
    private a f2277b;

    /* renamed from: c, reason: collision with root package name */
    private f f2278c;

    /* compiled from: BaseStatefulMethod.java */
    interface a {
        void a(Throwable th);
    }

    /* compiled from: BaseStatefulMethod.java */
    public interface b {
        d a();
    }

    protected abstract void a(P p2, f fVar) throws Exception;

    protected abstract void d();

    @Override // com.bytedance.sdk.component.a.b
    public /* bridge */ /* synthetic */ String a() {
        return super.a();
    }

    protected final void a(Throwable th) {
        if (g()) {
            this.f2277b.a(th);
            e();
        }
    }

    protected final void c() {
        a((Throwable) null);
    }

    protected void e() {
        this.f2276a = false;
        this.f2278c = null;
    }

    void a(P p2, f fVar, a aVar) throws Exception {
        this.f2278c = fVar;
        this.f2277b = aVar;
        a(p2, fVar);
    }

    void f() {
        d();
        e();
    }

    private boolean g() {
        if (this.f2276a) {
            return true;
        }
        i.a(new IllegalStateException("Jsb async call already finished: " + a() + ", hashcode: " + hashCode()));
        return false;
    }
}

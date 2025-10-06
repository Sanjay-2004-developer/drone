package com.bytedance.sdk.component.p159a;

/* compiled from: BaseStatefulMethod.java */
/* renamed from: com.bytedance.sdk.component.a.d */
/* loaded from: classes2.dex */
public abstract class AbstractC2111d<P, R> extends AbstractC2109b<P, R> {

    /* renamed from: a */
    private boolean f6810a = true;

    /* renamed from: b */
    private a f6811b;

    /* renamed from: c */
    private C2113f f6812c;

    /* compiled from: BaseStatefulMethod.java */
    /* renamed from: com.bytedance.sdk.component.a.d$a */
    interface a {
        /* renamed from: a */
        void mo11104a(Throwable th);
    }

    /* compiled from: BaseStatefulMethod.java */
    /* renamed from: com.bytedance.sdk.component.a.d$b */
    public interface b {
        /* renamed from: a */
        AbstractC2111d mo11105a();
    }

    /* renamed from: a */
    protected abstract void mo11097a(P p2, C2113f c2113f) throws Exception;

    /* renamed from: d */
    protected abstract void mo11101d();

    @Override // com.bytedance.sdk.component.p159a.AbstractC2109b
    /* renamed from: a */
    public /* bridge */ /* synthetic */ String mo11092a() {
        return super.mo11092a();
    }

    /* renamed from: a */
    protected final void m11099a(Throwable th) {
        if (m11096g()) {
            this.f6811b.mo11104a(th);
            m11102e();
        }
    }

    /* renamed from: c */
    protected final void m11100c() {
        m11099a((Throwable) null);
    }

    /* renamed from: e */
    protected void m11102e() {
        this.f6810a = false;
        this.f6812c = null;
    }

    /* renamed from: a */
    void m11098a(P p2, C2113f c2113f, a aVar) throws Exception {
        this.f6812c = c2113f;
        this.f6811b = aVar;
        mo11097a(p2, c2113f);
    }

    /* renamed from: f */
    void m11103f() {
        mo11101d();
        m11102e();
    }

    /* renamed from: g */
    private boolean m11096g() {
        if (this.f6810a) {
            return true;
        }
        C2116i.m11123a(new IllegalStateException("Jsb async call already finished: " + mo11092a() + ", hashcode: " + hashCode()));
        return false;
    }
}

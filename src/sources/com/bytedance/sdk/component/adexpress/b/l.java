package com.bytedance.sdk.component.adexpress.b;

import com.bytedance.sdk.component.adexpress.b.j;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: RenderRealChain.java */
/* loaded from: classes2.dex */
public class l implements j.a {

    /* renamed from: a, reason: collision with root package name */
    o f2451a;

    /* renamed from: b, reason: collision with root package name */
    private List<j> f2452b;

    /* renamed from: c, reason: collision with root package name */
    private i f2453c;

    /* renamed from: d, reason: collision with root package name */
    private AtomicBoolean f2454d = new AtomicBoolean(false);

    public l(List<j> list, i iVar) {
        this.f2452b = list;
        this.f2453c = iVar;
    }

    @Override // com.bytedance.sdk.component.adexpress.b.j.a
    public void a() {
        this.f2453c.a();
        Iterator<j> it = this.f2452b.iterator();
        while (it.hasNext() && !it.next().a(this)) {
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.b.j.a
    public void a(j jVar) {
        int indexOf = this.f2452b.indexOf(jVar);
        if (indexOf < 0) {
            return;
        }
        do {
            indexOf++;
            if (indexOf >= this.f2452b.size()) {
                return;
            }
        } while (!this.f2452b.get(indexOf).a(this));
    }

    @Override // com.bytedance.sdk.component.adexpress.b.j.a
    public boolean b(j jVar) {
        int indexOf = this.f2452b.indexOf(jVar);
        return indexOf < this.f2452b.size() - 1 && indexOf >= 0;
    }

    @Override // com.bytedance.sdk.component.adexpress.b.j.a
    public o b() {
        return this.f2451a;
    }

    @Override // com.bytedance.sdk.component.adexpress.b.j.a
    public void a(o oVar) {
        this.f2451a = oVar;
    }

    @Override // com.bytedance.sdk.component.adexpress.b.j.a
    public void a(boolean z) {
        this.f2454d.getAndSet(z);
    }

    @Override // com.bytedance.sdk.component.adexpress.b.j.a
    public boolean c() {
        return this.f2454d.get();
    }
}

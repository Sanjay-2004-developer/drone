package com.bytedance.sdk.component.adexpress.p164b;

import com.bytedance.sdk.component.adexpress.p164b.InterfaceC2158j;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: RenderRealChain.java */
/* renamed from: com.bytedance.sdk.component.adexpress.b.l */
/* loaded from: classes2.dex */
public class C2160l implements InterfaceC2158j.a {

    /* renamed from: a */
    InterfaceC2163o f6985a;

    /* renamed from: b */
    private List<InterfaceC2158j> f6986b;

    /* renamed from: c */
    private InterfaceC2157i f6987c;

    /* renamed from: d */
    private AtomicBoolean f6988d = new AtomicBoolean(false);

    public C2160l(List<InterfaceC2158j> list, InterfaceC2157i interfaceC2157i) {
        this.f6986b = list;
        this.f6987c = interfaceC2157i;
    }

    @Override // com.bytedance.sdk.component.adexpress.p164b.InterfaceC2158j.a
    /* renamed from: a */
    public void mo11444a() {
        this.f6987c.mo11427a();
        Iterator<InterfaceC2158j> it = this.f6986b.iterator();
        while (it.hasNext() && !it.next().mo11414a(this)) {
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.p164b.InterfaceC2158j.a
    /* renamed from: a */
    public void mo11445a(InterfaceC2158j interfaceC2158j) {
        int indexOf = this.f6986b.indexOf(interfaceC2158j);
        if (indexOf < 0) {
            return;
        }
        do {
            indexOf++;
            if (indexOf >= this.f6986b.size()) {
                return;
            }
        } while (!this.f6986b.get(indexOf).mo11414a(this));
    }

    @Override // com.bytedance.sdk.component.adexpress.p164b.InterfaceC2158j.a
    /* renamed from: b */
    public boolean mo11449b(InterfaceC2158j interfaceC2158j) {
        int indexOf = this.f6986b.indexOf(interfaceC2158j);
        return indexOf < this.f6986b.size() - 1 && indexOf >= 0;
    }

    @Override // com.bytedance.sdk.component.adexpress.p164b.InterfaceC2158j.a
    /* renamed from: b */
    public InterfaceC2163o mo11448b() {
        return this.f6985a;
    }

    @Override // com.bytedance.sdk.component.adexpress.p164b.InterfaceC2158j.a
    /* renamed from: a */
    public void mo11446a(InterfaceC2163o interfaceC2163o) {
        this.f6985a = interfaceC2163o;
    }

    @Override // com.bytedance.sdk.component.adexpress.p164b.InterfaceC2158j.a
    /* renamed from: a */
    public void mo11447a(boolean z) {
        this.f6988d.getAndSet(z);
    }

    @Override // com.bytedance.sdk.component.adexpress.p164b.InterfaceC2158j.a
    /* renamed from: c */
    public boolean mo11450c() {
        return this.f6988d.get();
    }
}

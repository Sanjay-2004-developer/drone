package com.bytedance.sdk.component.adexpress.dynamic.animation.p168a;

import android.view.View;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.InterfaceC2248e;
import com.bytedance.sdk.component.adexpress.dynamic.p169b.C2199a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: AnimationSets.java */
/* renamed from: com.bytedance.sdk.component.adexpress.dynamic.animation.a.b */
/* loaded from: classes2.dex */
public class C2182b implements InterfaceC2248e {

    /* renamed from: a */
    List<AbstractC2184d> f7139a = new ArrayList();

    public C2182b(View view, List<C2199a> list) {
        Iterator<C2199a> it = list.iterator();
        while (it.hasNext()) {
            AbstractC2184d m11637a = C2183c.m11636a().m11637a(view, it.next());
            if (m11637a != null) {
                this.f7139a.add(m11637a);
            }
        }
    }

    /* renamed from: a */
    public void m11634a() {
        Iterator<AbstractC2184d> it = this.f7139a.iterator();
        while (it.hasNext()) {
            try {
                it.next().m11640c();
            } catch (Exception unused) {
            }
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.InterfaceC2248e
    /* renamed from: b */
    public void mo11635b() {
        Iterator<AbstractC2184d> it = this.f7139a.iterator();
        while (it.hasNext()) {
            try {
                it.next().mo11635b();
            } catch (Exception unused) {
            }
        }
    }
}

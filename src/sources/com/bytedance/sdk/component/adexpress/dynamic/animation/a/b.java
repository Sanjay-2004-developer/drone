package com.bytedance.sdk.component.adexpress.dynamic.animation.a;

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: AnimationSets.java */
/* loaded from: classes2.dex */
public class b implements com.bytedance.sdk.component.adexpress.dynamic.dynamicview.e {

    /* renamed from: a, reason: collision with root package name */
    List<d> f2589a = new ArrayList();

    public b(View view, List<com.bytedance.sdk.component.adexpress.dynamic.b.a> list) {
        Iterator<com.bytedance.sdk.component.adexpress.dynamic.b.a> it = list.iterator();
        while (it.hasNext()) {
            d a2 = c.a().a(view, it.next());
            if (a2 != null) {
                this.f2589a.add(a2);
            }
        }
    }

    public void a() {
        Iterator<d> it = this.f2589a.iterator();
        while (it.hasNext()) {
            try {
                it.next().c();
            } catch (Exception unused) {
            }
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.e
    public void b() {
        Iterator<d> it = this.f2589a.iterator();
        while (it.hasNext()) {
            try {
                it.next().b();
            } catch (Exception unused) {
            }
        }
    }
}

package com.bytedance.sdk.component.p179d.p188d;

import android.graphics.Bitmap;
import com.bytedance.sdk.component.p179d.EnumC2414u;
import com.bytedance.sdk.component.p179d.InterfaceC2410q;
import com.bytedance.sdk.component.p179d.p182c.C2375c;
import java.util.Collection;
import java.util.Iterator;

/* compiled from: MemoryCacheVisitor.java */
/* renamed from: com.bytedance.sdk.component.d.d.j */
/* loaded from: classes2.dex */
public class C2394j extends AbstractC2385a {
    @Override // com.bytedance.sdk.component.p179d.p188d.InterfaceC2393i
    /* renamed from: a */
    public String mo12738a() {
        return "memory_cache";
    }

    @Override // com.bytedance.sdk.component.p179d.p188d.InterfaceC2393i
    /* renamed from: a */
    public void mo12739a(C2375c c2375c) {
        Bitmap m12744b;
        EnumC2414u m12629l = c2375c.m12629l();
        if (m12629l != EnumC2414u.BITMAP && m12629l != EnumC2414u.AUTO) {
            m12744b = null;
        } else if (c2375c.m12638u() || c2375c.m12637t().mo12494f()) {
            m12744b = m12744b(c2375c);
        } else {
            m12744b = m12745c(c2375c);
        }
        if (m12744b == null) {
            c2375c.m12617a(new C2396l());
        } else {
            c2375c.m12617a(new C2397m(m12744b, null, false));
        }
    }

    /* renamed from: b */
    private Bitmap m12744b(C2375c c2375c) {
        Collection<InterfaceC2410q> m12726a = c2375c.m12636s().m12726a();
        Bitmap bitmap = null;
        if (m12726a == null) {
            return null;
        }
        Iterator<InterfaceC2410q> it = m12726a.iterator();
        while (it.hasNext() && (bitmap = it.next().mo12481a(c2375c.mo12622e())) == null) {
        }
        return bitmap;
    }

    /* renamed from: c */
    private Bitmap m12745c(C2375c c2375c) {
        return c2375c.m12636s().m12725a(c2375c.m12637t()).mo12481a(c2375c.mo12622e());
    }
}

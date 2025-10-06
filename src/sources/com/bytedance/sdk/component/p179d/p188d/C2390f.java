package com.bytedance.sdk.component.p179d.p188d;

import com.bytedance.sdk.component.p179d.InterfaceC2359c;
import com.bytedance.sdk.component.p179d.p182c.C2375c;
import java.util.Collection;
import java.util.Iterator;

/* compiled from: DiskCacheVisitor.java */
/* renamed from: com.bytedance.sdk.component.d.d.f */
/* loaded from: classes2.dex */
public class C2390f extends AbstractC2385a {
    @Override // com.bytedance.sdk.component.p179d.p188d.InterfaceC2393i
    /* renamed from: a */
    public String mo12738a() {
        return "disk_cache";
    }

    @Override // com.bytedance.sdk.component.p179d.p188d.InterfaceC2393i
    /* renamed from: a */
    public void mo12739a(C2375c c2375c) {
        byte[] m12741a;
        String m12627j = c2375c.m12627j();
        if (c2375c.m12638u() || c2375c.m12637t().mo12494f()) {
            m12741a = m12741a(c2375c, m12627j);
        } else {
            m12741a = m12742b(c2375c, m12627j);
        }
        if (m12741a == null) {
            c2375c.m12617a(new C2395k());
        } else {
            c2375c.m12617a(new C2386b(m12741a, null));
            c2375c.m12636s().m12727b(c2375c.m12637t()).mo12482a(m12627j, m12741a);
        }
    }

    /* renamed from: a */
    private byte[] m12741a(C2375c c2375c, String str) {
        Collection<InterfaceC2359c> m12730c = c2375c.m12636s().m12730c();
        if (m12730c == null) {
            return null;
        }
        Iterator<InterfaceC2359c> it = m12730c.iterator();
        while (it.hasNext()) {
            byte[] a2 = it.next().mo12481a((InterfaceC2359c) str);
            if (a2 != null) {
                return a2;
            }
        }
        return null;
    }

    /* renamed from: b */
    private byte[] m12742b(C2375c c2375c, String str) {
        InterfaceC2359c m12729c = c2375c.m12636s().m12729c(c2375c.m12637t());
        if (m12729c == null) {
            return null;
        }
        return m12729c.mo12481a((InterfaceC2359c) str);
    }
}

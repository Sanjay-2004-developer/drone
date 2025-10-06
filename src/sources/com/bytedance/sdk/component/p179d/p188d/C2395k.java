package com.bytedance.sdk.component.p179d.p188d;

import com.bytedance.sdk.component.p179d.InterfaceC2353b;
import com.bytedance.sdk.component.p179d.InterfaceC2384d;
import com.bytedance.sdk.component.p179d.InterfaceC2399f;
import com.bytedance.sdk.component.p179d.p181b.C2356c;
import com.bytedance.sdk.component.p179d.p182c.C2375c;
import com.bytedance.sdk.component.p179d.p182c.C2381f;

/* compiled from: NetVisitor.java */
/* renamed from: com.bytedance.sdk.component.d.d.k */
/* loaded from: classes2.dex */
public class C2395k extends AbstractC2385a {
    @Override // com.bytedance.sdk.component.p179d.p188d.InterfaceC2393i
    /* renamed from: a */
    public String mo12738a() {
        return "net_request";
    }

    @Override // com.bytedance.sdk.component.p179d.p188d.InterfaceC2393i
    /* renamed from: a */
    public void mo12739a(final C2375c c2375c) {
        final C2381f m12636s = c2375c.m12636s();
        InterfaceC2384d m12731d = m12636s.m12731d();
        c2375c.m12616a(false);
        try {
            InterfaceC2399f mo12496a = m12731d.mo12496a(new C2356c(c2375c.mo12611a(), c2375c.m12630m(), c2375c.m12631n()));
            int mo12504b = mo12496a.mo12504b();
            c2375c.m12614a(mo12496a.mo12502a());
            if (mo12496a.mo12504b() == 200) {
                final byte[] bArr = (byte[]) mo12496a.mo12505c();
                c2375c.m12617a(new C2386b(bArr, mo12496a));
                final String m12627j = c2375c.m12627j();
                final InterfaceC2353b m12637t = c2375c.m12637t();
                if (m12637t.mo12491c()) {
                    m12636s.m12727b(c2375c.m12637t()).mo12482a(m12627j, bArr);
                }
                m12636s.m12733f().submit(new Runnable() { // from class: com.bytedance.sdk.component.d.d.k.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (m12637t.mo12492d()) {
                            m12636s.m12729c(c2375c.m12637t()).mo12482a(m12627j, bArr);
                        }
                    }
                });
                return;
            }
            m12636s.m12735h().mo12736a(String.valueOf(mo12496a));
            Object mo12505c = mo12496a.mo12505c();
            m12746a(mo12504b, mo12496a.mo12506d(), mo12505c instanceof Throwable ? (Throwable) mo12505c : null, c2375c);
        } catch (Throwable th) {
            m12746a(1004, "net request failed!", th, c2375c);
        }
    }

    /* renamed from: a */
    private void m12746a(int i2, String str, Throwable th, C2375c c2375c) {
        c2375c.m12617a(new C2392h(i2, str, th));
    }
}

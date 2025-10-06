package com.bytedance.sdk.component.p179d.p188d;

import android.graphics.Bitmap;
import com.bytedance.sdk.component.p179d.InterfaceC2399f;
import com.bytedance.sdk.component.p179d.p182c.C2375c;
import com.bytedance.sdk.component.p179d.p182c.C2381f;

/* compiled from: DecoderVisitor.java */
/* renamed from: com.bytedance.sdk.component.d.d.e */
/* loaded from: classes2.dex */
public class C2389e extends AbstractC2385a {

    /* renamed from: a */
    private byte[] f8240a;

    /* renamed from: b */
    private InterfaceC2399f f8241b;

    @Override // com.bytedance.sdk.component.p179d.p188d.InterfaceC2393i
    /* renamed from: a */
    public String mo12738a() {
        return "decode";
    }

    public C2389e(byte[] bArr, InterfaceC2399f interfaceC2399f) {
        this.f8240a = bArr;
        this.f8241b = interfaceC2399f;
    }

    @Override // com.bytedance.sdk.component.p179d.p188d.InterfaceC2393i
    /* renamed from: a */
    public void mo12739a(C2375c c2375c) {
        C2381f m12636s = c2375c.m12636s();
        try {
            Bitmap m12596a = m12636s.m12723a(c2375c).m12596a(this.f8240a);
            if (m12596a != null) {
                c2375c.m12617a(new C2397m(m12596a, this.f8241b, false));
                m12636s.m12725a(c2375c.m12637t()).mo12482a(c2375c.mo12622e(), m12596a);
            } else {
                m12740a(1002, "decode failed bitmap null", null, c2375c);
            }
        } catch (Throwable th) {
            m12740a(1002, "decode failed:" + th.getMessage(), th, c2375c);
        }
    }

    /* renamed from: a */
    private void m12740a(int i2, String str, Throwable th, C2375c c2375c) {
        if (this.f8241b == null) {
            c2375c.m12617a(new C2395k());
        } else {
            c2375c.m12617a(new C2392h(i2, str, th));
        }
    }
}

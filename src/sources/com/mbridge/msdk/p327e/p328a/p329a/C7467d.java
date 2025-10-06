package com.mbridge.msdk.p327e.p328a.p329a;

import com.mbridge.msdk.p327e.p328a.AbstractC7486m;
import com.mbridge.msdk.p327e.p328a.InterfaceC7476c;
import org.objectweb.asm.signature.SignatureVisitor;

/* compiled from: DefaultCacheKeyGenerator.java */
/* renamed from: com.mbridge.msdk.e.a.a.d */
/* loaded from: classes3.dex */
public final class C7467d implements InterfaceC7476c {
    @Override // com.mbridge.msdk.p327e.p328a.InterfaceC7476c
    /* renamed from: a */
    public final String mo24803a(AbstractC7486m<?> abstractC7486m) {
        String m24858h = abstractC7486m.m24858h();
        int m24856f = abstractC7486m.m24856f();
        if (m24856f == 0) {
            return m24858h;
        }
        return Integer.toString(m24856f) + SignatureVisitor.SUPER + m24858h;
    }
}

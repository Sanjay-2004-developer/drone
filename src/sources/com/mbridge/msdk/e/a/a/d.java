package com.mbridge.msdk.e.a.a;

import com.mbridge.msdk.e.a.m;
import org.objectweb.asm.signature.SignatureVisitor;

/* compiled from: DefaultCacheKeyGenerator.java */
/* loaded from: classes3.dex */
public final class d implements com.mbridge.msdk.e.a.c {
    @Override // com.mbridge.msdk.e.a.c
    public final String a(m<?> mVar) {
        String h2 = mVar.h();
        int f2 = mVar.f();
        if (f2 == 0) {
            return h2;
        }
        return Integer.toString(f2) + SignatureVisitor.SUPER + h2;
    }
}

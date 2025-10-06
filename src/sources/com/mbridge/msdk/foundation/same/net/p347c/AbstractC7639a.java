package com.mbridge.msdk.foundation.same.net.p347c;

import com.mbridge.msdk.foundation.same.net.C7650f;
import com.mbridge.msdk.foundation.same.net.C7669l;
import com.mbridge.msdk.foundation.same.net.p346b.C7637a;
import com.mbridge.msdk.foundation.same.net.p351g.C7655a;
import com.mbridge.msdk.foundation.tools.C7712aa;

/* compiled from: CommonStringResponseHandler.java */
/* renamed from: com.mbridge.msdk.foundation.same.net.c.a */
/* loaded from: classes3.dex */
public abstract class AbstractC7639a extends C7650f<String> {

    /* renamed from: a */
    private static final String f20664a = "a";

    /* renamed from: a */
    public abstract void mo23972a(String str);

    /* renamed from: b */
    public abstract void mo23973b(String str);

    @Override // com.mbridge.msdk.foundation.same.net.C7650f, com.mbridge.msdk.foundation.same.net.InterfaceC7643e
    public void onSuccess(C7669l<String> c7669l) {
        if (c7669l != null) {
            mo23972a(c7669l.f20825a);
        }
    }

    @Override // com.mbridge.msdk.foundation.same.net.C7650f, com.mbridge.msdk.foundation.same.net.InterfaceC7643e
    public void onError(C7637a c7637a) {
        C7712aa.m26198d(f20664a, "errorCode = " + c7637a.f20662a);
        mo23973b(C7655a.m25816a(c7637a));
    }
}

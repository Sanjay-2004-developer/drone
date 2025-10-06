package com.mbridge.msdk.foundation.same.report;

import java.io.UnsupportedEncodingException;

/* compiled from: StringReportResponseHandler.java */
/* loaded from: classes3.dex */
public final class u extends com.mbridge.msdk.e.v {
    @Override // com.mbridge.msdk.e.v
    protected final com.mbridge.msdk.e.a.o<String> a(com.mbridge.msdk.e.a.k kVar) {
        String str;
        try {
            str = new String(kVar.f13089b, com.mbridge.msdk.e.a.a.e.a(kVar.f13090c, "ISO-8859-1"));
        } catch (UnsupportedEncodingException unused) {
            str = new String(kVar.f13089b);
        }
        return com.mbridge.msdk.e.a.o.a(str, com.mbridge.msdk.e.a.a.e.a(kVar));
    }
}

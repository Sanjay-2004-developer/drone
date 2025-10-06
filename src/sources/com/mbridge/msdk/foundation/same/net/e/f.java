package com.mbridge.msdk.foundation.same.net.e;

import com.mbridge.msdk.foundation.same.net.j;
import com.mbridge.msdk.foundation.same.net.l;
import com.mbridge.msdk.foundation.tools.aa;
import java.io.UnsupportedEncodingException;

/* compiled from: StringRequest.java */
/* loaded from: classes3.dex */
public class f extends j<String> {

    /* renamed from: c, reason: collision with root package name */
    private static final String f13844c = "f";

    /* renamed from: d, reason: collision with root package name */
    private String f13845d;

    public f(int i2, String str, String str2, com.mbridge.msdk.foundation.same.net.e<String> eVar) {
        super(i2, str, eVar);
        this.f13845d = str2;
    }

    @Override // com.mbridge.msdk.foundation.same.net.j
    public final byte[] f() {
        try {
            String str = this.f13845d;
            if (str == null) {
                return null;
            }
            return str.getBytes(com.ironsource.sdk.constants.b.L);
        } catch (UnsupportedEncodingException unused) {
            aa.d(f13844c, "Unsupported Encoding while trying to get the bytes of " + this.f13845d + " using utf-8");
            return null;
        }
    }

    @Override // com.mbridge.msdk.foundation.same.net.j
    protected final l<String> a(com.mbridge.msdk.foundation.same.net.f.c cVar) {
        try {
            return l.a(new String(cVar.f13853b, com.mbridge.msdk.foundation.same.net.g.b.a(cVar.f13855d)), cVar);
        } catch (UnsupportedEncodingException e2) {
            aa.d(f13844c, e2.getMessage());
            return l.a(new com.mbridge.msdk.foundation.same.net.b.a(8, cVar));
        }
    }
}

package com.mbridge.msdk.foundation.same.net.p349e;

import com.ironsource.sdk.constants.C7199b;
import com.mbridge.msdk.foundation.same.net.AbstractC7667j;
import com.mbridge.msdk.foundation.same.net.C7669l;
import com.mbridge.msdk.foundation.same.net.InterfaceC7643e;
import com.mbridge.msdk.foundation.same.net.p346b.C7637a;
import com.mbridge.msdk.foundation.same.net.p350f.C7653c;
import com.mbridge.msdk.foundation.same.net.p351g.C7656b;
import com.mbridge.msdk.foundation.tools.C7712aa;
import java.io.UnsupportedEncodingException;

/* compiled from: StringRequest.java */
/* renamed from: com.mbridge.msdk.foundation.same.net.e.f */
/* loaded from: classes3.dex */
public class C7649f extends AbstractC7667j<String> {

    /* renamed from: c */
    private static final String f20707c = "f";

    /* renamed from: d */
    private String f20708d;

    public C7649f(int i2, String str, String str2, InterfaceC7643e<String> interfaceC7643e) {
        super(i2, str, interfaceC7643e);
        this.f20708d = str2;
    }

    @Override // com.mbridge.msdk.foundation.same.net.AbstractC7667j
    /* renamed from: f */
    public final byte[] mo25808f() {
        try {
            String str = this.f20708d;
            if (str == null) {
                return null;
            }
            return str.getBytes(C7199b.f17716L);
        } catch (UnsupportedEncodingException unused) {
            C7712aa.m26198d(f20707c, "Unsupported Encoding while trying to get the bytes of " + this.f20708d + " using utf-8");
            return null;
        }
    }

    @Override // com.mbridge.msdk.foundation.same.net.AbstractC7667j
    /* renamed from: a */
    protected final C7669l<String> mo25797a(C7653c c7653c) {
        try {
            return C7669l.m25893a(new String(c7653c.f20716b, C7656b.m25817a(c7653c.f20718d)), c7653c);
        } catch (UnsupportedEncodingException e2) {
            C7712aa.m26198d(f20707c, e2.getMessage());
            return C7669l.m25892a(new C7637a(8, c7653c));
        }
    }
}

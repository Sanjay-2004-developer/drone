package com.mbridge.msdk.foundation.same.net.p349e;

import com.mbridge.msdk.foundation.same.net.C7669l;
import com.mbridge.msdk.foundation.same.net.InterfaceC7643e;
import com.mbridge.msdk.foundation.same.net.p346b.C7637a;
import com.mbridge.msdk.foundation.same.net.p350f.C7653c;
import com.mbridge.msdk.foundation.same.net.p351g.C7656b;
import com.mbridge.msdk.foundation.tools.C7712aa;
import java.io.UnsupportedEncodingException;
import org.json.JSONArray;
import org.json.JSONException;

/* compiled from: JsonArrayRequest.java */
/* renamed from: com.mbridge.msdk.foundation.same.net.e.c */
/* loaded from: classes3.dex */
public class C7646c extends AbstractC7648e<JSONArray> {

    /* renamed from: c */
    private static final String f20703c = "c";

    public C7646c(int i2, String str, String str2, InterfaceC7643e<JSONArray> interfaceC7643e) {
        super(i2, str, str2, interfaceC7643e);
    }

    @Override // com.mbridge.msdk.foundation.same.net.AbstractC7667j
    /* renamed from: a */
    protected final C7669l<JSONArray> mo25797a(C7653c c7653c) {
        try {
            return C7669l.m25893a(new JSONArray(new String(c7653c.f20716b, C7656b.m25817a(c7653c.f20718d))), c7653c);
        } catch (UnsupportedEncodingException e2) {
            C7712aa.m26198d(f20703c, e2.getMessage());
            return C7669l.m25892a(new C7637a(8, c7653c));
        } catch (JSONException e3) {
            C7712aa.m26198d(f20703c, e3.getMessage());
            return C7669l.m25892a(new C7637a(8, c7653c));
        }
    }
}

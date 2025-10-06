package com.mbridge.msdk.foundation.same.net.p349e;

import com.mbridge.msdk.foundation.same.net.C7669l;
import com.mbridge.msdk.foundation.same.net.InterfaceC7643e;
import com.mbridge.msdk.foundation.same.net.p346b.C7637a;
import com.mbridge.msdk.foundation.same.net.p350f.C7653c;
import com.mbridge.msdk.foundation.same.net.p351g.C7656b;
import com.mbridge.msdk.foundation.tools.C7712aa;
import java.io.UnsupportedEncodingException;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: JsonObjectRequest.java */
/* renamed from: com.mbridge.msdk.foundation.same.net.e.d */
/* loaded from: classes3.dex */
public class C7647d extends AbstractC7648e<JSONObject> {

    /* renamed from: c */
    private static final String f20704c = "d";

    public C7647d(int i2, String str, String str2, InterfaceC7643e<JSONObject> interfaceC7643e) {
        super(i2, str, str2, interfaceC7643e);
    }

    public C7647d(int i2, String str, String str2, InterfaceC7643e<JSONObject> interfaceC7643e, boolean z) {
        super(i2, str, str2, interfaceC7643e, z);
    }

    @Override // com.mbridge.msdk.foundation.same.net.AbstractC7667j
    /* renamed from: a */
    protected final C7669l<JSONObject> mo25797a(C7653c c7653c) {
        try {
            String str = new String(c7653c.f20716b, C7656b.m25817a(c7653c.f20718d));
            if (c7653c.f20715a == 204) {
                return C7669l.m25893a(new JSONObject(), c7653c);
            }
            return C7669l.m25893a(new JSONObject(str), c7653c);
        } catch (UnsupportedEncodingException e2) {
            C7712aa.m26198d(f20704c, e2.getMessage());
            return C7669l.m25892a(new C7637a(8, c7653c));
        } catch (JSONException e3) {
            C7712aa.m26198d(f20704c, e3.getMessage());
            return C7669l.m25892a(new C7637a(8, c7653c));
        }
    }
}

package com.mbridge.msdk.foundation.same.net.e;

import com.mbridge.msdk.foundation.same.net.l;
import com.mbridge.msdk.foundation.tools.aa;
import java.io.UnsupportedEncodingException;
import org.json.JSONArray;
import org.json.JSONException;

/* compiled from: JsonArrayRequest.java */
/* loaded from: classes3.dex */
public class c extends e<JSONArray> {

    /* renamed from: c, reason: collision with root package name */
    private static final String f13840c = "c";

    public c(int i2, String str, String str2, com.mbridge.msdk.foundation.same.net.e<JSONArray> eVar) {
        super(i2, str, str2, eVar);
    }

    @Override // com.mbridge.msdk.foundation.same.net.j
    protected final l<JSONArray> a(com.mbridge.msdk.foundation.same.net.f.c cVar) {
        try {
            return l.a(new JSONArray(new String(cVar.f13853b, com.mbridge.msdk.foundation.same.net.g.b.a(cVar.f13855d))), cVar);
        } catch (UnsupportedEncodingException e2) {
            aa.d(f13840c, e2.getMessage());
            return l.a(new com.mbridge.msdk.foundation.same.net.b.a(8, cVar));
        } catch (JSONException e3) {
            aa.d(f13840c, e3.getMessage());
            return l.a(new com.mbridge.msdk.foundation.same.net.b.a(8, cVar));
        }
    }
}

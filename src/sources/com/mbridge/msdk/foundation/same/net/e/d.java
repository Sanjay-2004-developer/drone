package com.mbridge.msdk.foundation.same.net.e;

import com.mbridge.msdk.foundation.same.net.l;
import com.mbridge.msdk.foundation.tools.aa;
import java.io.UnsupportedEncodingException;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: JsonObjectRequest.java */
/* loaded from: classes3.dex */
public class d extends e<JSONObject> {

    /* renamed from: c, reason: collision with root package name */
    private static final String f13841c = "d";

    public d(int i2, String str, String str2, com.mbridge.msdk.foundation.same.net.e<JSONObject> eVar) {
        super(i2, str, str2, eVar);
    }

    public d(int i2, String str, String str2, com.mbridge.msdk.foundation.same.net.e<JSONObject> eVar, boolean z) {
        super(i2, str, str2, eVar, z);
    }

    @Override // com.mbridge.msdk.foundation.same.net.j
    protected final l<JSONObject> a(com.mbridge.msdk.foundation.same.net.f.c cVar) {
        try {
            String str = new String(cVar.f13853b, com.mbridge.msdk.foundation.same.net.g.b.a(cVar.f13855d));
            if (cVar.f13852a == 204) {
                return l.a(new JSONObject(), cVar);
            }
            return l.a(new JSONObject(str), cVar);
        } catch (UnsupportedEncodingException e2) {
            aa.d(f13841c, e2.getMessage());
            return l.a(new com.mbridge.msdk.foundation.same.net.b.a(8, cVar));
        } catch (JSONException e3) {
            aa.d(f13841c, e3.getMessage());
            return l.a(new com.mbridge.msdk.foundation.same.net.b.a(8, cVar));
        }
    }
}

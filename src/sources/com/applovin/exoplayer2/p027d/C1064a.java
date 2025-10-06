package com.applovin.exoplayer2.p027d;

import com.applovin.exoplayer2.p063l.C1392ai;
import com.applovin.exoplayer2.p063l.C1409q;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.objectweb.asm.signature.SignatureVisitor;

/* renamed from: com.applovin.exoplayer2.d.a */
/* loaded from: classes.dex */
final class C1064a {
    /* renamed from: l */
    public static byte[] m3647l(byte[] bArr) {
        return C1392ai.acV >= 27 ? bArr : C1392ai.m5887bk(m3649y(C1392ai.m5843J(bArr)));
    }

    /* renamed from: m */
    public static byte[] m3648m(byte[] bArr) {
        if (C1392ai.acV >= 27) {
            return bArr;
        }
        try {
            JSONObject jSONObject = new JSONObject(C1392ai.m5843J(bArr));
            StringBuilder sb = new StringBuilder("{\"keys\":[");
            JSONArray jSONArray = jSONObject.getJSONArray("keys");
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                if (i2 != 0) {
                    sb.append(",");
                }
                JSONObject jSONObject2 = jSONArray.getJSONObject(i2);
                sb.append("{\"k\":\"");
                sb.append(m3650z(jSONObject2.getString(CampaignEx.JSON_KEY_AD_K)));
                sb.append("\",\"kid\":\"");
                sb.append(m3650z(jSONObject2.getString("kid")));
                sb.append("\",\"kty\":\"");
                sb.append(jSONObject2.getString("kty"));
                sb.append("\"}");
            }
            sb.append("]}");
            return C1392ai.m5887bk(sb.toString());
        } catch (JSONException e2) {
            C1409q.m5997c("ClearKeyUtil", "Failed to adjust response data: " + C1392ai.m5843J(bArr), e2);
            return bArr;
        }
    }

    /* renamed from: y */
    private static String m3649y(String str) {
        return str.replace(SignatureVisitor.EXTENDS, SignatureVisitor.SUPER).replace('/', '_');
    }

    /* renamed from: z */
    private static String m3650z(String str) {
        return str.replace(SignatureVisitor.SUPER, SignatureVisitor.EXTENDS).replace('_', '/');
    }
}

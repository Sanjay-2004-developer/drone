package com.mbridge.msdk.foundation.tools;

import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: JsonUtils.java */
/* renamed from: com.mbridge.msdk.foundation.tools.o */
/* loaded from: classes3.dex */
public final class C7740o {
    /* renamed from: a */
    public static ArrayList<String> m26387a(JSONArray jSONArray) {
        if (jSONArray == null) {
            return null;
        }
        int length = jSONArray.length();
        ArrayList<String> arrayList = new ArrayList<>(length);
        for (int i2 = 0; i2 < length; i2++) {
            arrayList.add(jSONArray.optString(i2));
        }
        return arrayList;
    }

    /* renamed from: a */
    public static String m26386a(int i2, int i3, int i4, int i5, int i6) {
        JSONObject jSONObject = new JSONObject();
        try {
            try {
                jSONObject.put("code", 0);
                jSONObject.put("message", "Sucess");
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("rotateAngle", i2);
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put(TtmlNode.LEFT, i3);
                jSONObject3.put(TtmlNode.RIGHT, i4);
                jSONObject3.put("top", i5);
                jSONObject3.put("bottom", i6);
                jSONObject2.put("cutoutInfo", jSONObject3);
                jSONObject.put("data", jSONObject2);
            } catch (Exception e2) {
                C7712aa.m26198d("JSONUtils", e2.getMessage());
            }
        } catch (Throwable th) {
            C7712aa.m26198d("JSONUtils", th.getMessage());
            try {
                jSONObject.put("code", 1);
                jSONObject.put("message", "Fail");
            } catch (JSONException e3) {
                C7712aa.m26198d("JSONUtils", e3.getMessage());
            }
        }
        return jSONObject.toString();
    }
}

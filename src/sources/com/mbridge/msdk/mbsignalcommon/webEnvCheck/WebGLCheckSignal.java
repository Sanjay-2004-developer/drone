package com.mbridge.msdk.mbsignalcommon.webEnvCheck;

import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.mbsignalcommon.windvane.AbsFeedBackForH5;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class WebGLCheckSignal extends AbsFeedBackForH5 {
    public void webglState(Object obj, String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            C7535b.m25216d().m25232c(jSONObject.optInt("webgl"));
            C7535b.m25216d().m25226a(jSONObject);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }
}

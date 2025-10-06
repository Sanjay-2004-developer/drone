package com.ironsource.sdk.Events;

import android.util.Base64;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class e implements com.ironsource.eventsTracker.d {
    @Override // com.ironsource.eventsTracker.d
    public String a(Map<String, Object> map) {
        try {
            return String.format("%s=%s", "data", Base64.encodeToString(new JSONObject().put(com.ironsource.sdk.constants.b.O, com.ironsource.sdk.constants.b.P).put("data", new JSONObject(map)).toString().getBytes(), 2));
        } catch (JSONException e2) {
            e2.printStackTrace();
            return "";
        }
    }
}

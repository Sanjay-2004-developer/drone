package com.ironsource.sdk.Events;

import android.util.Base64;
import com.ironsource.eventsTracker.InterfaceC6921d;
import com.ironsource.sdk.constants.C7199b;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.ironsource.sdk.Events.e */
/* loaded from: classes3.dex */
public class C7176e implements InterfaceC6921d {
    @Override // com.ironsource.eventsTracker.InterfaceC6921d
    /* renamed from: a */
    public String mo20681a(Map<String, Object> map) {
        try {
            return String.format("%s=%s", "data", Base64.encodeToString(new JSONObject().put(C7199b.f17719O, C7199b.f17720P).put("data", new JSONObject(map)).toString().getBytes(), 2));
        } catch (JSONException e2) {
            e2.printStackTrace();
            return "";
        }
    }
}

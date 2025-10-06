package com.ironsource.mediationsdk.events;

import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
class f extends a {

    /* renamed from: i, reason: collision with root package name */
    private final String f9747i = "https://outcome-ssp.supersonicads.com/mediation?adUnit=2";

    /* renamed from: j, reason: collision with root package name */
    private final String f9748j = "super.dwh.mediation_events";

    /* renamed from: k, reason: collision with root package name */
    private final String f9749k = com.ironsource.sdk.constants.b.O;

    /* renamed from: l, reason: collision with root package name */
    private final String f9750l = "data";

    f(int i2) {
        this.f9696g = i2;
    }

    @Override // com.ironsource.mediationsdk.events.a
    public String a() {
        return "https://outcome-ssp.supersonicads.com/mediation?adUnit=2";
    }

    @Override // com.ironsource.mediationsdk.events.a
    public String a(ArrayList<com.ironsource.eventsmodule.b> arrayList, JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        this.f9695f = jSONObject;
        try {
            JSONArray jSONArray = new JSONArray();
            if (arrayList != null && !arrayList.isEmpty()) {
                Iterator<com.ironsource.eventsmodule.b> it = arrayList.iterator();
                while (it.hasNext()) {
                    JSONObject a2 = a(it.next());
                    if (a2 != null) {
                        jSONArray.put(a2);
                    }
                }
            }
            jSONObject2.put(com.ironsource.sdk.constants.b.O, "super.dwh.mediation_events");
            jSONObject2.put("data", a(jSONArray));
            return jSONObject2.toString();
        } catch (JSONException e2) {
            e2.printStackTrace();
            return "";
        }
    }

    @Override // com.ironsource.mediationsdk.events.a
    public String c() {
        return "ironbeast";
    }
}

package com.ironsource.mediationsdk.events;

import com.ironsource.eventsmodule.C6924b;
import com.ironsource.sdk.constants.C7199b;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.ironsource.mediationsdk.events.f */
/* loaded from: classes3.dex */
class C7035f extends AbstractC7030a {

    /* renamed from: i */
    private final String f15742i = "https://outcome-ssp.supersonicads.com/mediation?adUnit=2";

    /* renamed from: j */
    private final String f15743j = "super.dwh.mediation_events";

    /* renamed from: k */
    private final String f15744k = C7199b.f17719O;

    /* renamed from: l */
    private final String f15745l = "data";

    C7035f(int i2) {
        this.f15666g = i2;
    }

    @Override // com.ironsource.mediationsdk.events.AbstractC7030a
    /* renamed from: a */
    public String mo21403a() {
        return "https://outcome-ssp.supersonicads.com/mediation?adUnit=2";
    }

    @Override // com.ironsource.mediationsdk.events.AbstractC7030a
    /* renamed from: a */
    public String mo21404a(ArrayList<C6924b> arrayList, JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        this.f15665f = jSONObject;
        try {
            JSONArray jSONArray = new JSONArray();
            if (arrayList != null && !arrayList.isEmpty()) {
                Iterator<C6924b> it = arrayList.iterator();
                while (it.hasNext()) {
                    JSONObject m21406a = m21406a(it.next());
                    if (m21406a != null) {
                        jSONArray.put(m21406a);
                    }
                }
            }
            jSONObject2.put(C7199b.f17719O, "super.dwh.mediation_events");
            jSONObject2.put("data", m21405a(jSONArray));
            return jSONObject2.toString();
        } catch (JSONException e2) {
            e2.printStackTrace();
            return "";
        }
    }

    @Override // com.ironsource.mediationsdk.events.AbstractC7030a
    /* renamed from: c */
    public String mo21409c() {
        return "ironbeast";
    }
}

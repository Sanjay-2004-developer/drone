package com.ironsource.mediationsdk.events;

import com.ironsource.mediationsdk.utils.l;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes3.dex */
class g extends a {

    /* renamed from: i, reason: collision with root package name */
    private final String f9751i = l.f10650a;

    g(int i2) {
        this.f9696g = i2;
    }

    @Override // com.ironsource.mediationsdk.events.a
    public String a() {
        return l.f10650a;
    }

    @Override // com.ironsource.mediationsdk.events.a
    public String a(ArrayList<com.ironsource.eventsmodule.b> arrayList, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        this.f9695f = jSONObject;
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
        return a(jSONArray);
    }

    @Override // com.ironsource.mediationsdk.events.a
    public String c() {
        return "outcome";
    }
}

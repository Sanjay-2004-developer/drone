package com.ironsource.mediationsdk.events;

import com.ironsource.eventsmodule.C6924b;
import com.ironsource.mediationsdk.utils.C7150l;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.ironsource.mediationsdk.events.g */
/* loaded from: classes3.dex */
class C7036g extends AbstractC7030a {

    /* renamed from: i */
    private final String f15746i = C7150l.f16830a;

    C7036g(int i2) {
        this.f15666g = i2;
    }

    @Override // com.ironsource.mediationsdk.events.AbstractC7030a
    /* renamed from: a */
    public String mo21403a() {
        return C7150l.f16830a;
    }

    @Override // com.ironsource.mediationsdk.events.AbstractC7030a
    /* renamed from: a */
    public String mo21404a(ArrayList<C6924b> arrayList, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        this.f15665f = jSONObject;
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
        return m21405a(jSONArray);
    }

    @Override // com.ironsource.mediationsdk.events.AbstractC7030a
    /* renamed from: c */
    public String mo21409c() {
        return "outcome";
    }
}

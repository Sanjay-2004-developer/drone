package sg.bigo.ads.core.p498d.p499a;

import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONObject;
import sg.bigo.ads.common.p470k.C9080a;
import sg.bigo.ads.common.utils.C9132q;

/* renamed from: sg.bigo.ads.core.d.a.a */
/* loaded from: classes4.dex */
public final class C9253a {

    /* renamed from: a */
    public int f27332a = 10;

    /* renamed from: b */
    public int f27333b = 900000;

    /* renamed from: c */
    public final HashMap<String, a> f27334c;

    /* renamed from: sg.bigo.ads.core.d.a.a$a */
    public static class a {

        /* renamed from: a */
        String f27335a;

        /* renamed from: b */
        boolean f27336b;

        /* renamed from: c */
        public boolean f27337c;

        /* renamed from: d */
        public int f27338d;

        /* renamed from: a */
        public static a m31173a(String str) {
            a aVar = new a();
            aVar.f27335a = str;
            aVar.f27336b = true;
            aVar.f27337c = true;
            aVar.f27338d = 86400000;
            return aVar;
        }

        /* renamed from: a */
        public final void m31174a(JSONObject jSONObject) {
            if (jSONObject == null) {
                C9080a.m30532a(0, "Stats", "eventConfig is null.");
                return;
            }
            this.f27335a = jSONObject.optString("event_id");
            this.f27336b = jSONObject.optInt("status") == 1;
            this.f27337c = jSONObject.optInt("delay") == 1;
            int optInt = jSONObject.optInt("expired") * 1000;
            this.f27338d = optInt;
            if (optInt == 0) {
                this.f27338d = 86400000;
            }
        }
    }

    public C9253a() {
        HashMap<String, a> hashMap = new HashMap<>();
        this.f27334c = hashMap;
        m31169b();
        hashMap.put("06002002", a.m31173a("06002002"));
        hashMap.put("06002007", a.m31173a("06002007"));
    }

    /* renamed from: b */
    private void m31169b() {
        this.f27332a = 10;
        this.f27333b = 900000;
        this.f27334c.clear();
    }

    /* renamed from: a */
    public final int m31170a() {
        return Math.round(this.f27332a * 0.8f);
    }

    /* renamed from: a */
    public final void m31171a(JSONObject jSONObject) {
        if (jSONObject == null) {
            m31169b();
            return;
        }
        this.f27332a = jSONObject.optInt("delay_num", 10);
        int optInt = jSONObject.optInt("delay_interval") * 1000;
        this.f27333b = optInt;
        if (optInt == 0) {
            this.f27333b = 900000;
        }
        JSONArray optJSONArray = jSONObject.optJSONArray("event_config");
        if (optJSONArray == null || optJSONArray.length() <= 0) {
            return;
        }
        for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
            a aVar = new a();
            aVar.m31174a(optJSONArray.optJSONObject(i2));
            if (C9132q.m30792b(aVar.f27335a)) {
                this.f27334c.put(aVar.f27335a, aVar);
            }
        }
    }

    /* renamed from: a */
    public final boolean m31172a(String str) {
        a aVar = this.f27334c.get(str);
        if (aVar == null) {
            return false;
        }
        return aVar.f27336b;
    }
}

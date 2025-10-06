package sg.bigo.ads.core.d.a;

import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONObject;
import sg.bigo.ads.common.utils.q;

/* loaded from: classes4.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public int f19468a = 10;

    /* renamed from: b, reason: collision with root package name */
    public int f19469b = 900000;

    /* renamed from: c, reason: collision with root package name */
    public final HashMap<String, C0363a> f19470c;

    /* renamed from: sg.bigo.ads.core.d.a.a$a, reason: collision with other inner class name */
    public static class C0363a {

        /* renamed from: a, reason: collision with root package name */
        String f19471a;

        /* renamed from: b, reason: collision with root package name */
        boolean f19472b;

        /* renamed from: c, reason: collision with root package name */
        public boolean f19473c;

        /* renamed from: d, reason: collision with root package name */
        public int f19474d;

        public static C0363a a(String str) {
            C0363a c0363a = new C0363a();
            c0363a.f19471a = str;
            c0363a.f19472b = true;
            c0363a.f19473c = true;
            c0363a.f19474d = 86400000;
            return c0363a;
        }

        public final void a(JSONObject jSONObject) {
            if (jSONObject == null) {
                sg.bigo.ads.common.k.a.a(0, "Stats", "eventConfig is null.");
                return;
            }
            this.f19471a = jSONObject.optString("event_id");
            this.f19472b = jSONObject.optInt("status") == 1;
            this.f19473c = jSONObject.optInt("delay") == 1;
            int optInt = jSONObject.optInt("expired") * 1000;
            this.f19474d = optInt;
            if (optInt == 0) {
                this.f19474d = 86400000;
            }
        }
    }

    public a() {
        HashMap<String, C0363a> hashMap = new HashMap<>();
        this.f19470c = hashMap;
        b();
        hashMap.put("06002002", C0363a.a("06002002"));
        hashMap.put("06002007", C0363a.a("06002007"));
    }

    private void b() {
        this.f19468a = 10;
        this.f19469b = 900000;
        this.f19470c.clear();
    }

    public final int a() {
        return Math.round(this.f19468a * 0.8f);
    }

    public final void a(JSONObject jSONObject) {
        if (jSONObject == null) {
            b();
            return;
        }
        this.f19468a = jSONObject.optInt("delay_num", 10);
        int optInt = jSONObject.optInt("delay_interval") * 1000;
        this.f19469b = optInt;
        if (optInt == 0) {
            this.f19469b = 900000;
        }
        JSONArray optJSONArray = jSONObject.optJSONArray("event_config");
        if (optJSONArray == null || optJSONArray.length() <= 0) {
            return;
        }
        for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
            C0363a c0363a = new C0363a();
            c0363a.a(optJSONArray.optJSONObject(i2));
            if (q.b(c0363a.f19471a)) {
                this.f19470c.put(c0363a.f19471a, c0363a);
            }
        }
    }

    public final boolean a(String str) {
        C0363a c0363a = this.f19470c.get(str);
        if (c0363a == null) {
            return false;
        }
        return c0363a.f19472b;
    }
}

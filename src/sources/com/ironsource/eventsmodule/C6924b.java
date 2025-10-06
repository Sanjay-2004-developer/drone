package com.ironsource.eventsmodule;

import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.ironsource.eventsmodule.b */
/* loaded from: classes3.dex */
public class C6924b {

    /* renamed from: a */
    private int f14952a;

    /* renamed from: b */
    private long f14953b;

    /* renamed from: c */
    private JSONObject f14954c;

    public C6924b(int i2, long j2, JSONObject jSONObject) {
        this.f14952a = i2;
        this.f14953b = j2;
        if (jSONObject == null) {
            this.f14954c = new JSONObject();
        } else {
            this.f14954c = jSONObject;
        }
    }

    public C6924b(int i2, JSONObject jSONObject) {
        this.f14953b = -1L;
        this.f14952a = i2;
        this.f14953b = System.currentTimeMillis();
        if (jSONObject == null) {
            this.f14954c = new JSONObject();
        } else {
            this.f14954c = jSONObject;
        }
    }

    /* renamed from: a */
    public String m20688a() {
        return this.f14954c.toString();
    }

    /* renamed from: a */
    public void m20689a(int i2) {
        this.f14952a = i2;
    }

    /* renamed from: a */
    public void m20690a(String str, Object obj) {
        try {
            this.f14954c.put(str, obj);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: b */
    public JSONObject m20691b() {
        return this.f14954c;
    }

    /* renamed from: c */
    public int m20692c() {
        return this.f14952a;
    }

    /* renamed from: d */
    public long m20693d() {
        return this.f14953b;
    }

    public String toString() {
        return ("{\"eventId\":" + m20692c() + ",\"timestamp\":" + m20693d() + "," + m20688a().substring(1) + "}").replace(",", "\n");
    }
}

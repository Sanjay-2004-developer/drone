package com.ironsource.eventsmodule;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private int f9059a;

    /* renamed from: b, reason: collision with root package name */
    private long f9060b;

    /* renamed from: c, reason: collision with root package name */
    private JSONObject f9061c;

    public b(int i2, long j2, JSONObject jSONObject) {
        this.f9059a = i2;
        this.f9060b = j2;
        if (jSONObject == null) {
            this.f9061c = new JSONObject();
        } else {
            this.f9061c = jSONObject;
        }
    }

    public b(int i2, JSONObject jSONObject) {
        this.f9060b = -1L;
        this.f9059a = i2;
        this.f9060b = System.currentTimeMillis();
        if (jSONObject == null) {
            this.f9061c = new JSONObject();
        } else {
            this.f9061c = jSONObject;
        }
    }

    public String a() {
        return this.f9061c.toString();
    }

    public void a(int i2) {
        this.f9059a = i2;
    }

    public void a(String str, Object obj) {
        try {
            this.f9061c.put(str, obj);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    public JSONObject b() {
        return this.f9061c;
    }

    public int c() {
        return this.f9059a;
    }

    public long d() {
        return this.f9060b;
    }

    public String toString() {
        return ("{\"eventId\":" + c() + ",\"timestamp\":" + d() + "," + a().substring(1) + "}").replace(",", "\n");
    }
}

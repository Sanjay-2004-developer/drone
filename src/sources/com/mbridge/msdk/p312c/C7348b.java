package com.mbridge.msdk.p312c;

import com.mbridge.msdk.foundation.same.net.p351g.C7658d;
import org.json.JSONObject;

/* compiled from: EventLibMonitorSetting.java */
/* renamed from: com.mbridge.msdk.c.b */
/* loaded from: classes3.dex */
public final class C7348b {

    /* renamed from: a */
    private String f18915a;

    /* renamed from: b */
    private String f18916b;

    /* renamed from: c */
    private int f18917c;

    /* renamed from: d */
    private int f18918d = 0;

    /* renamed from: e */
    private int f18919e = 1;

    /* renamed from: f */
    private int f18920f = 30;

    /* renamed from: g */
    private int f18921g = 0;

    /* renamed from: h */
    private int f18922h = 1;

    /* renamed from: i */
    private int f18923i = 0;

    /* renamed from: a */
    public final String m24205a() {
        return this.f18915a;
    }

    /* renamed from: b */
    public final String m24206b() {
        return this.f18916b;
    }

    /* renamed from: c */
    public final int m24207c() {
        return this.f18917c;
    }

    /* renamed from: d */
    public final int m24208d() {
        return this.f18920f;
    }

    /* renamed from: e */
    public final int m24209e() {
        return this.f18921g;
    }

    /* renamed from: a */
    public static C7348b m24204a(String str) {
        Exception e2;
        C7348b c7348b;
        JSONObject jSONObject;
        try {
            jSONObject = new JSONObject(str);
            c7348b = new C7348b();
        } catch (Exception e3) {
            e2 = e3;
            c7348b = null;
        }
        try {
            c7348b.f18915a = jSONObject.optString("h_d", C7658d.m25828a().f20762c);
            c7348b.f18916b = jSONObject.optString("t_d", C7658d.m25828a().f20770k);
            c7348b.f18917c = jSONObject.optInt("t_p", C7658d.m25828a().f20774o);
            c7348b.f18918d = jSONObject.optInt("type", 1);
            c7348b.f18920f = jSONObject.optInt("d_t", 30);
            c7348b.f18921g = jSONObject.optInt("d_a", 0);
        } catch (Exception e4) {
            e2 = e4;
            e2.printStackTrace();
            return c7348b;
        }
        return c7348b;
    }
}

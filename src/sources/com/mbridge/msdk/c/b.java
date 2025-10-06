package com.mbridge.msdk.c;

import org.json.JSONObject;

/* compiled from: EventLibMonitorSetting.java */
/* loaded from: classes3.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    private String f12264a;

    /* renamed from: b, reason: collision with root package name */
    private String f12265b;

    /* renamed from: c, reason: collision with root package name */
    private int f12266c;

    /* renamed from: d, reason: collision with root package name */
    private int f12267d = 0;

    /* renamed from: e, reason: collision with root package name */
    private int f12268e = 1;

    /* renamed from: f, reason: collision with root package name */
    private int f12269f = 30;

    /* renamed from: g, reason: collision with root package name */
    private int f12270g = 0;

    /* renamed from: h, reason: collision with root package name */
    private int f12271h = 1;

    /* renamed from: i, reason: collision with root package name */
    private int f12272i = 0;

    public final String a() {
        return this.f12264a;
    }

    public final String b() {
        return this.f12265b;
    }

    public final int c() {
        return this.f12266c;
    }

    public final int d() {
        return this.f12269f;
    }

    public final int e() {
        return this.f12270g;
    }

    public static b a(String str) {
        Exception e2;
        b bVar;
        JSONObject jSONObject;
        try {
            jSONObject = new JSONObject(str);
            bVar = new b();
        } catch (Exception e3) {
            e2 = e3;
            bVar = null;
        }
        try {
            bVar.f12264a = jSONObject.optString("h_d", com.mbridge.msdk.foundation.same.net.g.d.a().f13867c);
            bVar.f12265b = jSONObject.optString("t_d", com.mbridge.msdk.foundation.same.net.g.d.a().f13875k);
            bVar.f12266c = jSONObject.optInt("t_p", com.mbridge.msdk.foundation.same.net.g.d.a().f13879o);
            bVar.f12267d = jSONObject.optInt("type", 1);
            bVar.f12269f = jSONObject.optInt("d_t", 30);
            bVar.f12270g = jSONObject.optInt("d_a", 0);
        } catch (Exception e4) {
            e2 = e4;
            e2.printStackTrace();
            return bVar;
        }
        return bVar;
    }
}

package com.mbridge.msdk.c;

import com.ironsource.mediationsdk.utils.IronSourceConstants;
import org.json.JSONObject;

/* compiled from: BCP.java */
/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private String f12254a;

    /* renamed from: b, reason: collision with root package name */
    private String f12255b;

    /* renamed from: c, reason: collision with root package name */
    private int f12256c;

    /* renamed from: d, reason: collision with root package name */
    private int f12257d = 0;

    /* renamed from: e, reason: collision with root package name */
    private int f12258e = 1;

    /* renamed from: f, reason: collision with root package name */
    private int f12259f = 0;

    /* renamed from: g, reason: collision with root package name */
    private int f12260g = 0;

    /* renamed from: h, reason: collision with root package name */
    private int f12261h = 0;

    public final int a() {
        return this.f12261h;
    }

    public final String b() {
        return this.f12254a;
    }

    public final String c() {
        return this.f12255b;
    }

    public final int d() {
        return this.f12256c;
    }

    public final int e() {
        return this.f12257d;
    }

    public final int f() {
        return this.f12258e;
    }

    public final int g() {
        return this.f12259f;
    }

    public final int h() {
        return this.f12260g;
    }

    public static a a(String str) {
        Exception e2;
        a aVar;
        JSONObject jSONObject;
        try {
            jSONObject = new JSONObject(str);
            aVar = new a();
        } catch (Exception e3) {
            e2 = e3;
            aVar = null;
        }
        try {
            aVar.f12254a = jSONObject.optString("http_domain", com.mbridge.msdk.foundation.same.net.g.d.a().f13866b);
            aVar.f12255b = jSONObject.optString("tcp_domain", com.mbridge.msdk.foundation.same.net.g.d.a().f13873i);
            aVar.f12256c = jSONObject.optInt("tcp_port", com.mbridge.msdk.foundation.same.net.g.d.a().f13877m);
            aVar.f12257d = jSONObject.optInt("type", 0);
            int i2 = 1;
            int optInt = jSONObject.optInt("batch_size", 1);
            if (optInt >= 1) {
                i2 = optInt;
            }
            aVar.f12258e = i2;
            aVar.f12259f = jSONObject.optInt(IronSourceConstants.EVENTS_DURATION, 0);
            aVar.f12260g = jSONObject.optInt("disable", 0);
            aVar.f12261h = jSONObject.optInt("e_t_l", 0);
        } catch (Exception e4) {
            e2 = e4;
            e2.printStackTrace();
            return aVar;
        }
        return aVar;
    }
}

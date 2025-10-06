package com.mbridge.msdk.p312c;

import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.same.net.p351g.C7658d;
import org.json.JSONObject;

/* compiled from: BCP.java */
/* renamed from: com.mbridge.msdk.c.a */
/* loaded from: classes3.dex */
public final class C7344a {

    /* renamed from: a */
    private String f18905a;

    /* renamed from: b */
    private String f18906b;

    /* renamed from: c */
    private int f18907c;

    /* renamed from: d */
    private int f18908d = 0;

    /* renamed from: e */
    private int f18909e = 1;

    /* renamed from: f */
    private int f18910f = 0;

    /* renamed from: g */
    private int f18911g = 0;

    /* renamed from: h */
    private int f18912h = 0;

    /* renamed from: a */
    public final int m24196a() {
        return this.f18912h;
    }

    /* renamed from: b */
    public final String m24197b() {
        return this.f18905a;
    }

    /* renamed from: c */
    public final String m24198c() {
        return this.f18906b;
    }

    /* renamed from: d */
    public final int m24199d() {
        return this.f18907c;
    }

    /* renamed from: e */
    public final int m24200e() {
        return this.f18908d;
    }

    /* renamed from: f */
    public final int m24201f() {
        return this.f18909e;
    }

    /* renamed from: g */
    public final int m24202g() {
        return this.f18910f;
    }

    /* renamed from: h */
    public final int m24203h() {
        return this.f18911g;
    }

    /* renamed from: a */
    public static C7344a m24195a(String str) {
        Exception e2;
        C7344a c7344a;
        JSONObject jSONObject;
        try {
            jSONObject = new JSONObject(str);
            c7344a = new C7344a();
        } catch (Exception e3) {
            e2 = e3;
            c7344a = null;
        }
        try {
            c7344a.f18905a = jSONObject.optString("http_domain", C7658d.m25828a().f20761b);
            c7344a.f18906b = jSONObject.optString("tcp_domain", C7658d.m25828a().f20768i);
            c7344a.f18907c = jSONObject.optInt("tcp_port", C7658d.m25828a().f20772m);
            c7344a.f18908d = jSONObject.optInt("type", 0);
            int i2 = 1;
            int optInt = jSONObject.optInt("batch_size", 1);
            if (optInt >= 1) {
                i2 = optInt;
            }
            c7344a.f18909e = i2;
            c7344a.f18910f = jSONObject.optInt(IronSourceConstants.EVENTS_DURATION, 0);
            c7344a.f18911g = jSONObject.optInt("disable", 0);
            c7344a.f18912h = jSONObject.optInt("e_t_l", 0);
        } catch (Exception e4) {
            e2 = e4;
            e2.printStackTrace();
            return c7344a;
        }
        return c7344a;
    }
}

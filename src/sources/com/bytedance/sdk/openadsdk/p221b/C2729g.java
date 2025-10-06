package com.bytedance.sdk.openadsdk.p221b;

import org.json.JSONObject;

/* compiled from: AdShowTime.java */
/* renamed from: com.bytedance.sdk.openadsdk.b.g */
/* loaded from: classes2.dex */
public class C2729g {

    /* renamed from: a */
    private long f9661a;

    /* renamed from: b */
    private long f9662b;

    /* renamed from: c */
    private long f9663c;

    /* renamed from: d */
    private long f9664d;

    /* renamed from: e */
    private long f9665e;

    /* renamed from: a */
    public void m14373a(long j2) {
        if (this.f9661a <= 0) {
            this.f9661a = j2;
        }
    }

    /* renamed from: b */
    public void m14377b(long j2) {
        if (this.f9662b <= 0) {
            this.f9662b = j2;
        }
    }

    /* renamed from: c */
    public void m14378c(long j2) {
        if (this.f9663c <= 0) {
            this.f9663c = j2;
        }
    }

    /* renamed from: d */
    public void m14379d(long j2) {
        if (this.f9664d <= 0) {
            this.f9664d = j2;
        }
    }

    /* renamed from: e */
    public void m14380e(long j2) {
        if (this.f9665e <= 0) {
            this.f9665e = j2;
        }
    }

    /* renamed from: a */
    public boolean m14375a() {
        return this.f9661a > 0;
    }

    /* renamed from: a */
    public void m14374a(long j2, float f2) {
        if (f2 > 0.0f) {
            m14373a(j2);
        }
        double d2 = f2;
        if (d2 >= 0.25d) {
            m14373a(j2);
            m14377b(j2);
        }
        if (d2 >= 0.5d) {
            m14373a(j2);
            m14377b(j2);
            m14378c(j2);
        }
        if (d2 >= 0.75d) {
            m14373a(j2);
            m14377b(j2);
            m14378c(j2);
            m14379d(j2);
        }
        if (f2 >= 1.0f) {
            m14373a(j2);
            m14377b(j2);
            m14378c(j2);
            m14379d(j2);
            m14380e(j2);
        }
    }

    /* renamed from: b */
    public JSONObject m14376b() {
        return m14372a((JSONObject) null);
    }

    /* renamed from: a */
    public JSONObject m14372a(JSONObject jSONObject) {
        if (jSONObject == null) {
            try {
                jSONObject = new JSONObject();
            } catch (Exception unused) {
            }
        }
        long j2 = this.f9661a;
        if (j2 > 0) {
            jSONObject.put("show_start", j2);
            long j3 = this.f9662b;
            if (j3 > 0) {
                jSONObject.put("show_firstQuartile", j3);
                long j4 = this.f9663c;
                if (j4 > 0) {
                    jSONObject.put("show_mid", j4);
                    long j5 = this.f9664d;
                    if (j5 > 0) {
                        jSONObject.put("show_thirdQuartile", j5);
                        long j6 = this.f9665e;
                        if (j6 > 0) {
                            jSONObject.put("show_full", j6);
                        }
                    }
                }
            }
        }
        return jSONObject;
    }
}

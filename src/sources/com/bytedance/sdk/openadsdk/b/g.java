package com.bytedance.sdk.openadsdk.b;

import org.json.JSONObject;

/* compiled from: AdShowTime.java */
/* loaded from: classes2.dex */
public class g {

    /* renamed from: a, reason: collision with root package name */
    private long f4836a;

    /* renamed from: b, reason: collision with root package name */
    private long f4837b;

    /* renamed from: c, reason: collision with root package name */
    private long f4838c;

    /* renamed from: d, reason: collision with root package name */
    private long f4839d;

    /* renamed from: e, reason: collision with root package name */
    private long f4840e;

    public void a(long j2) {
        if (this.f4836a <= 0) {
            this.f4836a = j2;
        }
    }

    public void b(long j2) {
        if (this.f4837b <= 0) {
            this.f4837b = j2;
        }
    }

    public void c(long j2) {
        if (this.f4838c <= 0) {
            this.f4838c = j2;
        }
    }

    public void d(long j2) {
        if (this.f4839d <= 0) {
            this.f4839d = j2;
        }
    }

    public void e(long j2) {
        if (this.f4840e <= 0) {
            this.f4840e = j2;
        }
    }

    public boolean a() {
        return this.f4836a > 0;
    }

    public void a(long j2, float f2) {
        if (f2 > 0.0f) {
            a(j2);
        }
        double d2 = f2;
        if (d2 >= 0.25d) {
            a(j2);
            b(j2);
        }
        if (d2 >= 0.5d) {
            a(j2);
            b(j2);
            c(j2);
        }
        if (d2 >= 0.75d) {
            a(j2);
            b(j2);
            c(j2);
            d(j2);
        }
        if (f2 >= 1.0f) {
            a(j2);
            b(j2);
            c(j2);
            d(j2);
            e(j2);
        }
    }

    public JSONObject b() {
        return a((JSONObject) null);
    }

    public JSONObject a(JSONObject jSONObject) {
        if (jSONObject == null) {
            try {
                jSONObject = new JSONObject();
            } catch (Exception unused) {
            }
        }
        long j2 = this.f4836a;
        if (j2 > 0) {
            jSONObject.put("show_start", j2);
            long j3 = this.f4837b;
            if (j3 > 0) {
                jSONObject.put("show_firstQuartile", j3);
                long j4 = this.f4838c;
                if (j4 > 0) {
                    jSONObject.put("show_mid", j4);
                    long j5 = this.f4839d;
                    if (j5 > 0) {
                        jSONObject.put("show_thirdQuartile", j5);
                        long j6 = this.f4840e;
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

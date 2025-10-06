package sg.bigo.ads.core.p493b.p494a;

import org.json.JSONObject;

/* renamed from: sg.bigo.ads.core.b.a.a */
/* loaded from: classes4.dex */
public final class C9243a {

    /* renamed from: a */
    public int f27273a = 10;

    /* renamed from: b */
    public int f27274b = 900000;

    /* renamed from: c */
    public int f27275c = 259200000;

    public C9243a() {
        m31071b();
    }

    /* renamed from: b */
    private void m31071b() {
        this.f27273a = 10;
        this.f27274b = 900000;
        this.f27275c = 259200000;
    }

    /* renamed from: a */
    public final int m31072a() {
        return Math.round(this.f27273a * 0.8f);
    }

    /* renamed from: a */
    public final void m31073a(JSONObject jSONObject) {
        if (jSONObject == null) {
            m31071b();
            return;
        }
        this.f27273a = jSONObject.optInt("num", 10);
        int optInt = jSONObject.optInt("interval") * 1000;
        this.f27274b = optInt;
        if (optInt == 0) {
            this.f27274b = 900000;
        }
        this.f27275c = jSONObject.optInt("expired") * 1000;
    }
}

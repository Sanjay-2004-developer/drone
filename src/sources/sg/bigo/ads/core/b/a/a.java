package sg.bigo.ads.core.b.a;

import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public int f19409a = 10;

    /* renamed from: b, reason: collision with root package name */
    public int f19410b = 900000;

    /* renamed from: c, reason: collision with root package name */
    public int f19411c = 259200000;

    public a() {
        b();
    }

    private void b() {
        this.f19409a = 10;
        this.f19410b = 900000;
        this.f19411c = 259200000;
    }

    public final int a() {
        return Math.round(this.f19409a * 0.8f);
    }

    public final void a(JSONObject jSONObject) {
        if (jSONObject == null) {
            b();
            return;
        }
        this.f19409a = jSONObject.optInt("num", 10);
        int optInt = jSONObject.optInt("interval") * 1000;
        this.f19410b = optInt;
        if (optInt == 0) {
            this.f19410b = 900000;
        }
        this.f19411c = jSONObject.optInt("expired") * 1000;
    }
}

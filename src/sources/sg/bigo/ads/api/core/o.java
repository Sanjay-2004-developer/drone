package sg.bigo.ads.api.core;

import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public boolean f18315a = false;

    /* renamed from: b, reason: collision with root package name */
    private String f18316b = "";

    /* renamed from: c, reason: collision with root package name */
    private int f18317c = 0;

    /* renamed from: d, reason: collision with root package name */
    private int f18318d = 0;

    public o() {
        a();
    }

    private void a() {
        this.f18315a = false;
        this.f18316b = "";
        this.f18317c = 3;
        this.f18318d = 20000;
    }

    public final void a(JSONObject jSONObject) {
        if (jSONObject == null) {
            a();
            return;
        }
        this.f18315a = true;
        this.f18316b = jSONObject.optString("http_succ_code");
        this.f18317c = jSONObject.optInt("retry_cnt", 3);
        int optInt = jSONObject.optInt("retry_interval") * 1000;
        this.f18318d = optInt;
        if (optInt < 20000) {
            this.f18318d = 20000;
        }
    }

    public final boolean a(int i2) {
        if (i2 >= 100) {
            return this.f18316b.contains(String.valueOf(i2));
        }
        return false;
    }

    public final boolean a(long j2, long j3) {
        return j2 + ((long) this.f18318d) < j3;
    }

    public final boolean b(int i2) {
        return i2 < this.f18317c;
    }
}

package sg.bigo.ads.common.d.a;

import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public int f18416a = 3;

    /* renamed from: c, reason: collision with root package name */
    private int f18418c = 20;

    /* renamed from: b, reason: collision with root package name */
    public long f18417b = 432000000;

    public a() {
        c();
    }

    private void c() {
        this.f18416a = 3;
        this.f18418c = 20;
        this.f18417b = 432000000L;
    }

    public final int a() {
        int i2 = this.f18418c;
        if (i2 == 0) {
            return Integer.MAX_VALUE;
        }
        return i2;
    }

    public final void a(JSONObject jSONObject) {
        if (jSONObject == null) {
            c();
            return;
        }
        this.f18416a = jSONObject.optInt("download_parallel_num", 3);
        this.f18418c = jSONObject.optInt("num", 20);
        long optInt = jSONObject.optInt("valid_period") * 1000;
        if (optInt == 0) {
            optInt = 432000000;
        }
        this.f18417b = optInt;
    }

    public final boolean b() {
        return this.f18416a <= 0;
    }
}

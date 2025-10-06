package sg.bigo.ads.common.p461d.p462a;

import org.json.JSONObject;

/* renamed from: sg.bigo.ads.common.d.a.a */
/* loaded from: classes4.dex */
public final class C9040a {

    /* renamed from: a */
    public int f26188a = 3;

    /* renamed from: c */
    private int f26190c = 20;

    /* renamed from: b */
    public long f26189b = 432000000;

    public C9040a() {
        m30304c();
    }

    /* renamed from: c */
    private void m30304c() {
        this.f26188a = 3;
        this.f26190c = 20;
        this.f26189b = 432000000L;
    }

    /* renamed from: a */
    public final int m30305a() {
        int i2 = this.f26190c;
        if (i2 == 0) {
            return Integer.MAX_VALUE;
        }
        return i2;
    }

    /* renamed from: a */
    public final void m30306a(JSONObject jSONObject) {
        if (jSONObject == null) {
            m30304c();
            return;
        }
        this.f26188a = jSONObject.optInt("download_parallel_num", 3);
        this.f26190c = jSONObject.optInt("num", 20);
        long optInt = jSONObject.optInt("valid_period") * 1000;
        if (optInt == 0) {
            optInt = 432000000;
        }
        this.f26189b = optInt;
    }

    /* renamed from: b */
    public final boolean m30307b() {
        return this.f26188a <= 0;
    }
}

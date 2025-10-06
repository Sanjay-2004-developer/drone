package sg.bigo.ads.api.core;

import org.json.JSONObject;

/* renamed from: sg.bigo.ads.api.core.o */
/* loaded from: classes4.dex */
public final class C9019o {

    /* renamed from: a */
    public boolean f26087a = false;

    /* renamed from: b */
    private String f26088b = "";

    /* renamed from: c */
    private int f26089c = 0;

    /* renamed from: d */
    private int f26090d = 0;

    public C9019o() {
        m30238a();
    }

    /* renamed from: a */
    private void m30238a() {
        this.f26087a = false;
        this.f26088b = "";
        this.f26089c = 3;
        this.f26090d = 20000;
    }

    /* renamed from: a */
    public final void m30239a(JSONObject jSONObject) {
        if (jSONObject == null) {
            m30238a();
            return;
        }
        this.f26087a = true;
        this.f26088b = jSONObject.optString("http_succ_code");
        this.f26089c = jSONObject.optInt("retry_cnt", 3);
        int optInt = jSONObject.optInt("retry_interval") * 1000;
        this.f26090d = optInt;
        if (optInt < 20000) {
            this.f26090d = 20000;
        }
    }

    /* renamed from: a */
    public final boolean m30240a(int i2) {
        if (i2 >= 100) {
            return this.f26088b.contains(String.valueOf(i2));
        }
        return false;
    }

    /* renamed from: a */
    public final boolean m30241a(long j2, long j3) {
        return j2 + ((long) this.f26090d) < j3;
    }

    /* renamed from: b */
    public final boolean m30242b(int i2) {
        return i2 < this.f26089c;
    }
}

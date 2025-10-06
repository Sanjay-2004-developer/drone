package sg.bigo.ads.core.p492a;

import org.json.JSONObject;

/* renamed from: sg.bigo.ads.core.a.b */
/* loaded from: classes4.dex */
public final class C9221b {

    /* renamed from: a */
    int f27138a;

    /* renamed from: b */
    private int f27139b;

    /* renamed from: c */
    private int f27140c;

    /* renamed from: d */
    private int f27141d;

    /* renamed from: e */
    private int f27142e;

    /* renamed from: sg.bigo.ads.core.a.b$a */
    public static class a {

        /* renamed from: a */
        private static final C9221b f27143a = new C9221b(0);
    }

    private C9221b() {
        this.f27139b = 0;
        this.f27140c = 86400;
        this.f27138a = 10;
        this.f27141d = 3600;
        this.f27142e = 259200;
    }

    /* synthetic */ C9221b(byte b2) {
        this();
    }

    /* renamed from: a */
    public final void m30994a(JSONObject jSONObject) {
        this.f27139b = jSONObject.optInt("app_chk_state", 0);
        this.f27138a = jSONObject.optInt("app_chk_batch_size", 10);
        this.f27140c = jSONObject.optInt("app_chk_list_interval", 3600);
        this.f27141d = jSONObject.optInt("app_chk_interval", 3600);
        this.f27142e = jSONObject.optInt("app_chk_expire", 259200);
    }

    /* renamed from: a */
    public final boolean m30995a() {
        return this.f27139b == 1;
    }

    /* renamed from: b */
    public final long m30996b() {
        return this.f27141d * 1000;
    }

    /* renamed from: c */
    public final long m30997c() {
        return this.f27142e * 1000;
    }

    /* renamed from: d */
    public final long m30998d() {
        return this.f27140c * 1000;
    }
}

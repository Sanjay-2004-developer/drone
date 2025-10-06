package sg.bigo.ads.core.a;

import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    int f19274a;

    /* renamed from: b, reason: collision with root package name */
    private int f19275b;

    /* renamed from: c, reason: collision with root package name */
    private int f19276c;

    /* renamed from: d, reason: collision with root package name */
    private int f19277d;

    /* renamed from: e, reason: collision with root package name */
    private int f19278e;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private static final b f19279a = new b(0);
    }

    private b() {
        this.f19275b = 0;
        this.f19276c = 86400;
        this.f19274a = 10;
        this.f19277d = 3600;
        this.f19278e = 259200;
    }

    /* synthetic */ b(byte b2) {
        this();
    }

    public final void a(JSONObject jSONObject) {
        this.f19275b = jSONObject.optInt("app_chk_state", 0);
        this.f19274a = jSONObject.optInt("app_chk_batch_size", 10);
        this.f19276c = jSONObject.optInt("app_chk_list_interval", 3600);
        this.f19277d = jSONObject.optInt("app_chk_interval", 3600);
        this.f19278e = jSONObject.optInt("app_chk_expire", 259200);
    }

    public final boolean a() {
        return this.f19275b == 1;
    }

    public final long b() {
        return this.f19277d * 1000;
    }

    public final long c() {
        return this.f19278e * 1000;
    }

    public final long d() {
        return this.f19276c * 1000;
    }
}

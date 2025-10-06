package sg.bigo.ads.core.a;

import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public String f19268a;

    /* renamed from: b, reason: collision with root package name */
    String f19269b;

    /* renamed from: c, reason: collision with root package name */
    String f19270c;

    /* renamed from: d, reason: collision with root package name */
    String f19271d;

    /* renamed from: e, reason: collision with root package name */
    String f19272e;

    /* renamed from: sg.bigo.ads.core.a.a$a, reason: collision with other inner class name */
    public static class C0360a {

        /* renamed from: a, reason: collision with root package name */
        private static final a f19273a = new a(0);
    }

    private a() {
        this.f19268a = "";
        this.f19269b = "";
        this.f19270c = "";
        this.f19271d = "";
        this.f19272e = "";
    }

    /* synthetic */ a(byte b2) {
        this();
    }

    public final void a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        this.f19268a = jSONObject.optString("k0", "");
        this.f19269b = jSONObject.optString("k1", "");
        this.f19270c = jSONObject.optString("k2", "");
        this.f19271d = jSONObject.optString("k3", "");
        this.f19272e = jSONObject.optString("k4", "");
        this.f19268a = sg.bigo.ads.common.utils.o.b(this.f19268a, "FEFFFFFFFFFAFFFDCBFFFFFFFFFFFF4F");
        this.f19269b = sg.bigo.ads.common.utils.o.b(this.f19269b, "FEFFFFFFFFFAFFFDCBFFFFFFFFFFFF4F");
        this.f19270c = sg.bigo.ads.common.utils.o.b(this.f19270c, "FEFFFFFFFFFAFFFDCBFFFFFFFFFFFF4F");
        this.f19271d = sg.bigo.ads.common.utils.o.b(this.f19271d, "FEFFFFFFFFFAFFFDCBFFFFFFFFFFFF4F");
        this.f19272e = sg.bigo.ads.common.utils.o.b(this.f19272e, "FEFFFFFFFFFAFFFDCBFFFFFFFFFFFF4F");
        sg.bigo.ads.common.k.a.a("k0 (QUERY_ALL_PACKAGE开关): ", this.f19268a);
        sg.bigo.ads.common.k.a.a("k1 (OVERLAY_CHANGED开关): ", this.f19269b);
        sg.bigo.ads.common.k.a.a("k2 (PACKAGE_ADDED开关): ", this.f19270c);
        sg.bigo.ads.common.k.a.a("k3 (PACKAGE_REMOVED开关): ", this.f19271d);
        sg.bigo.ads.common.k.a.a("k4 (PACKAGE_REPLACED开关): ", this.f19272e);
    }
}

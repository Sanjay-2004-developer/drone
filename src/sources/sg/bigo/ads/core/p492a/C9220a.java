package sg.bigo.ads.core.p492a;

import org.json.JSONObject;
import sg.bigo.ads.common.p470k.C9080a;
import sg.bigo.ads.common.utils.C9130o;

/* renamed from: sg.bigo.ads.core.a.a */
/* loaded from: classes4.dex */
public final class C9220a {

    /* renamed from: a */
    public String f27132a;

    /* renamed from: b */
    String f27133b;

    /* renamed from: c */
    String f27134c;

    /* renamed from: d */
    String f27135d;

    /* renamed from: e */
    String f27136e;

    /* renamed from: sg.bigo.ads.core.a.a$a */
    public static class a {

        /* renamed from: a */
        private static final C9220a f27137a = new C9220a(0);
    }

    private C9220a() {
        this.f27132a = "";
        this.f27133b = "";
        this.f27134c = "";
        this.f27135d = "";
        this.f27136e = "";
    }

    /* synthetic */ C9220a(byte b2) {
        this();
    }

    /* renamed from: a */
    public final void m30992a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        this.f27132a = jSONObject.optString("k0", "");
        this.f27133b = jSONObject.optString("k1", "");
        this.f27134c = jSONObject.optString("k2", "");
        this.f27135d = jSONObject.optString("k3", "");
        this.f27136e = jSONObject.optString("k4", "");
        this.f27132a = C9130o.m30766b(this.f27132a, "FEFFFFFFFFFAFFFDCBFFFFFFFFFFFF4F");
        this.f27133b = C9130o.m30766b(this.f27133b, "FEFFFFFFFFFAFFFDCBFFFFFFFFFFFF4F");
        this.f27134c = C9130o.m30766b(this.f27134c, "FEFFFFFFFFFAFFFDCBFFFFFFFFFFFF4F");
        this.f27135d = C9130o.m30766b(this.f27135d, "FEFFFFFFFFFAFFFDCBFFFFFFFFFFFF4F");
        this.f27136e = C9130o.m30766b(this.f27136e, "FEFFFFFFFFFAFFFDCBFFFFFFFFFFFF4F");
        C9080a.m30533a("k0 (QUERY_ALL_PACKAGE开关): ", this.f27132a);
        C9080a.m30533a("k1 (OVERLAY_CHANGED开关): ", this.f27133b);
        C9080a.m30533a("k2 (PACKAGE_ADDED开关): ", this.f27134c);
        C9080a.m30533a("k3 (PACKAGE_REMOVED开关): ", this.f27135d);
        C9080a.m30533a("k4 (PACKAGE_REPLACED开关): ", this.f27136e);
    }
}

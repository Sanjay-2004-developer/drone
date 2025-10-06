package sg.bigo.ads.core.p493b;

import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;
import sg.bigo.ads.common.p470k.C9080a;
import sg.bigo.ads.common.p477o.C9108a;
import sg.bigo.ads.core.p493b.p495b.C9245a;

/* renamed from: sg.bigo.ads.core.b.b */
/* loaded from: classes4.dex */
public final class C9244b {

    /* renamed from: c */
    private static final C9244b f27276c = new C9244b();

    /* renamed from: a */
    public C9245a f27277a;

    /* renamed from: b */
    public final AtomicBoolean f27278b = new AtomicBoolean(false);

    private C9244b() {
    }

    /* renamed from: a */
    public static C9244b m31074a() {
        return f27276c;
    }

    /* renamed from: a */
    public final void m31075a(String str, Map<String, Object> map) {
        if (C9108a.m30652p()) {
            return;
        }
        if (!this.f27278b.get()) {
            C9080a.m30531a(0, 3, "Callback", "please execute init first");
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                jSONObject.putOpt(entry.getKey(), entry.getValue());
            }
        } catch (JSONException unused) {
        }
        this.f27277a.m31079a(str, jSONObject);
    }
}

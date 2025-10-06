package sg.bigo.ads.core.b;

import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class b {

    /* renamed from: c, reason: collision with root package name */
    private static final b f19412c = new b();

    /* renamed from: a, reason: collision with root package name */
    public sg.bigo.ads.core.b.b.a f19413a;

    /* renamed from: b, reason: collision with root package name */
    public final AtomicBoolean f19414b = new AtomicBoolean(false);

    private b() {
    }

    public static b a() {
        return f19412c;
    }

    public final void a(String str, Map<String, Object> map) {
        if (sg.bigo.ads.common.o.a.p()) {
            return;
        }
        if (!this.f19414b.get()) {
            sg.bigo.ads.common.k.a.a(0, 3, "Callback", "please execute init first");
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                jSONObject.putOpt(entry.getKey(), entry.getValue());
            }
        } catch (JSONException unused) {
        }
        this.f19413a.a(str, jSONObject);
    }
}

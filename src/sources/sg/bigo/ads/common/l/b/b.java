package sg.bigo.ads.common.l.b;

import java.io.UnsupportedEncodingException;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import sg.bigo.ads.common.l.a;
import sg.bigo.ads.common.l.f;
import sg.bigo.ads.common.utils.k;

/* loaded from: classes4.dex */
public class b<T extends sg.bigo.ads.common.l.a> extends c<T> {

    /* renamed from: a, reason: collision with root package name */
    public static final f f18624a = f.a("text/plain;charset=utf-8");

    /* renamed from: b, reason: collision with root package name */
    public JSONObject f18625b;

    /* renamed from: c, reason: collision with root package name */
    public byte[] f18626c;

    /* renamed from: d, reason: collision with root package name */
    public f f18627d;

    /* renamed from: k, reason: collision with root package name */
    private String f18628k;

    public b(int i2, T t) {
        super(i2, t, true);
    }

    @Override // sg.bigo.ads.common.l.b.c
    public final String a() {
        return "POST";
    }

    protected final void a(Map<String, Object> map) {
        if (this.f18625b == null || k.a(map)) {
            return;
        }
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            try {
                this.f18625b.putOpt(entry.getKey(), entry.getValue());
            } catch (JSONException unused) {
            }
        }
        this.f18626c = null;
    }

    @Override // sg.bigo.ads.common.l.b.c
    public final f b() {
        f fVar = this.f18627d;
        return fVar != null ? fVar : f18624a;
    }

    @Override // sg.bigo.ads.common.l.b.c
    public final byte[] c() {
        JSONObject jSONObject;
        if (this.f18626c == null && (jSONObject = this.f18625b) != null) {
            String jSONObject2 = jSONObject.toString();
            this.f18628k = jSONObject2;
            try {
                this.f18626c = jSONObject2.getBytes(com.ironsource.sdk.constants.b.L);
            } catch (UnsupportedEncodingException unused) {
            }
        }
        return this.f18626c;
    }

    @Override // sg.bigo.ads.common.l.b.c
    public final String d() {
        return e() >= 0 ? this.f18628k : "content is null.";
    }

    @Override // sg.bigo.ads.common.l.b.c
    public final int e() {
        byte[] c2 = c();
        return c2 != null ? c2.length : super.e();
    }
}

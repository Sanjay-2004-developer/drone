package sg.bigo.ads.common.p471l.p473b;

import com.ironsource.sdk.constants.C7199b;
import java.io.UnsupportedEncodingException;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import sg.bigo.ads.common.p471l.C9099f;
import sg.bigo.ads.common.p471l.InterfaceC9081a;
import sg.bigo.ads.common.utils.C9126k;

/* renamed from: sg.bigo.ads.common.l.b.b */
/* loaded from: classes4.dex */
public class C9089b<T extends InterfaceC9081a> extends AbstractC9090c<T> {

    /* renamed from: a */
    public static final C9099f f26396a = C9099f.m30588a("text/plain;charset=utf-8");

    /* renamed from: b */
    public JSONObject f26397b;

    /* renamed from: c */
    public byte[] f26398c;

    /* renamed from: d */
    public C9099f f26399d;

    /* renamed from: k */
    private String f26400k;

    public C9089b(int i2, T t) {
        super(i2, t, true);
    }

    @Override // sg.bigo.ads.common.p471l.p473b.AbstractC9090c
    /* renamed from: a */
    public final String mo30573a() {
        return "POST";
    }

    /* renamed from: a */
    protected final void m30574a(Map<String, Object> map) {
        if (this.f26397b == null || C9126k.m30751a(map)) {
            return;
        }
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            try {
                this.f26397b.putOpt(entry.getKey(), entry.getValue());
            } catch (JSONException unused) {
            }
        }
        this.f26398c = null;
    }

    @Override // sg.bigo.ads.common.p471l.p473b.AbstractC9090c
    /* renamed from: b */
    public final C9099f mo30575b() {
        C9099f c9099f = this.f26399d;
        return c9099f != null ? c9099f : f26396a;
    }

    @Override // sg.bigo.ads.common.p471l.p473b.AbstractC9090c
    /* renamed from: c */
    public final byte[] mo30576c() {
        JSONObject jSONObject;
        if (this.f26398c == null && (jSONObject = this.f26397b) != null) {
            String jSONObject2 = jSONObject.toString();
            this.f26400k = jSONObject2;
            try {
                this.f26398c = jSONObject2.getBytes(C7199b.f17716L);
            } catch (UnsupportedEncodingException unused) {
            }
        }
        return this.f26398c;
    }

    @Override // sg.bigo.ads.common.p471l.p473b.AbstractC9090c
    /* renamed from: d */
    public final String mo30577d() {
        return mo30578e() >= 0 ? this.f26400k : "content is null.";
    }

    @Override // sg.bigo.ads.common.p471l.p473b.AbstractC9090c
    /* renamed from: e */
    public final int mo30578e() {
        byte[] mo30576c = mo30576c();
        return mo30576c != null ? mo30576c.length : super.mo30578e();
    }
}

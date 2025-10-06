package sg.bigo.ads.controller.b;

import android.content.Context;
import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;
import sg.bigo.ads.api.core.o;
import sg.bigo.ads.core.a.a;
import sg.bigo.ads.core.a.b;

/* loaded from: classes4.dex */
public final class c extends d {

    /* renamed from: a, reason: collision with root package name */
    public final o f18924a;

    /* renamed from: e, reason: collision with root package name */
    public final sg.bigo.ads.common.d.a.a f18925e;

    /* renamed from: f, reason: collision with root package name */
    public final sg.bigo.ads.core.d.a.a f18926f;

    /* renamed from: g, reason: collision with root package name */
    public final sg.bigo.ads.core.b.a.a f18927g;

    /* renamed from: h, reason: collision with root package name */
    public final sg.bigo.ads.core.a.b f18928h;

    /* renamed from: i, reason: collision with root package name */
    public final sg.bigo.ads.core.a.a f18929i;

    public c(Context context) {
        super(context);
        sg.bigo.ads.core.a.b bVar;
        sg.bigo.ads.core.a.a aVar;
        this.f18924a = new o();
        this.f18925e = new sg.bigo.ads.common.d.a.a();
        this.f18926f = new sg.bigo.ads.core.d.a.a();
        this.f18927g = new sg.bigo.ads.core.b.a.a();
        bVar = b.a.f19279a;
        this.f18928h = bVar;
        aVar = a.C0360a.f19273a;
        this.f18929i = aVar;
    }

    @Override // sg.bigo.ads.controller.b.d
    protected final void a(JSONObject jSONObject) {
        this.f18924a.a(jSONObject);
    }

    @Override // sg.bigo.ads.common.c
    public final String b() {
        return "GlobalConfigData";
    }

    @Override // sg.bigo.ads.controller.b.d
    protected final void b(JSONObject jSONObject) {
        this.f18925e.a(jSONObject);
    }

    @Override // sg.bigo.ads.controller.b.d
    protected final void c(JSONObject jSONObject) {
        this.f18926f.a(jSONObject);
    }

    @Override // sg.bigo.ads.controller.b.d
    protected final void d(JSONObject jSONObject) {
        this.f18927g.a(jSONObject);
    }

    @Override // sg.bigo.ads.controller.b.d
    protected final void e(JSONObject jSONObject) {
        this.f18928h.a(jSONObject);
    }

    @Override // sg.bigo.ads.controller.b.d
    protected final void f(JSONObject jSONObject) {
        this.f18929i.a(jSONObject);
    }

    @Override // sg.bigo.ads.api.a.e
    public final o h() {
        return this.f18924a;
    }

    @Override // sg.bigo.ads.common.c
    public final void o() {
        super.o();
        if (!TextUtils.isEmpty(this.x)) {
            try {
                d(new JSONObject(this.x));
            } catch (JSONException unused) {
            }
        }
        if (!TextUtils.isEmpty(this.w)) {
            try {
                a(new JSONObject(this.w));
            } catch (JSONException unused2) {
            }
        }
        if (!TextUtils.isEmpty(this.v)) {
            try {
                b(new JSONObject(this.v));
            } catch (JSONException unused3) {
            }
        }
        if (!TextUtils.isEmpty(this.y)) {
            try {
                c(new JSONObject(this.y));
            } catch (JSONException unused4) {
            }
        }
        if (!TextUtils.isEmpty(this.z)) {
            try {
                e(new JSONObject(this.z));
            } catch (JSONException unused5) {
            }
        }
        if (TextUtils.isEmpty(this.L)) {
            return;
        }
        try {
            f(new JSONObject(this.L));
        } catch (JSONException unused6) {
        }
    }

    public final String toString() {
        return "GlobalConfigData{huaweiAdIdInfo=" + this.f18931j + ", googleAdIdInfo=" + this.f18932k + ", location=" + this.f18933l + ", state=" + this.f18935n + ", configId=" + this.f18936o + ", interval=" + this.f18937p + ", token='" + this.f18938q + "', antiBan='" + this.f18939r + "', strategy=" + this.f18940s + ", abflags='" + this.t + "', country='" + this.u + "', creatives='" + this.v + "', trackConfig='" + this.w + "', callbackConfig='" + this.x + "', reportConfig='" + this.y + "', appCheckConfig='" + this.z + "', uid='" + this.A + "', maxRequestNum=" + this.B + ", negFeedbackState=" + this.C + ", omUrl='" + this.D + "', globalSwitch=" + this.F.f18309a + ", bannerJsUrl='" + this.E + "', reqCountry='" + this.M + "', appFlag='" + this.O + "'}";
    }
}

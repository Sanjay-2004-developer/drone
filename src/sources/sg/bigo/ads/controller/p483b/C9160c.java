package sg.bigo.ads.controller.p483b;

import android.content.Context;
import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;
import sg.bigo.ads.api.core.C9019o;
import sg.bigo.ads.common.p461d.p462a.C9040a;
import sg.bigo.ads.core.p492a.C9220a;
import sg.bigo.ads.core.p492a.C9221b;
import sg.bigo.ads.core.p493b.p494a.C9243a;
import sg.bigo.ads.core.p498d.p499a.C9253a;

/* renamed from: sg.bigo.ads.controller.b.c */
/* loaded from: classes4.dex */
public final class C9160c extends AbstractC9161d {

    /* renamed from: a */
    public final C9019o f26696a;

    /* renamed from: e */
    public final C9040a f26697e;

    /* renamed from: f */
    public final C9253a f26698f;

    /* renamed from: g */
    public final C9243a f26699g;

    /* renamed from: h */
    public final C9221b f26700h;

    /* renamed from: i */
    public final C9220a f26701i;

    public C9160c(Context context) {
        super(context);
        C9221b c9221b;
        C9220a c9220a;
        this.f26696a = new C9019o();
        this.f26697e = new C9040a();
        this.f26698f = new C9253a();
        this.f26699g = new C9243a();
        c9221b = C9221b.a.f27143a;
        this.f26700h = c9221b;
        c9220a = C9220a.a.f27137a;
        this.f26701i = c9220a;
    }

    @Override // sg.bigo.ads.controller.p483b.AbstractC9161d
    /* renamed from: a */
    protected final void mo30869a(JSONObject jSONObject) {
        this.f26696a.m30239a(jSONObject);
    }

    @Override // sg.bigo.ads.common.AbstractC9028c
    /* renamed from: b */
    public final String mo29441b() {
        return "GlobalConfigData";
    }

    @Override // sg.bigo.ads.controller.p483b.AbstractC9161d
    /* renamed from: b */
    protected final void mo30870b(JSONObject jSONObject) {
        this.f26697e.m30306a(jSONObject);
    }

    @Override // sg.bigo.ads.controller.p483b.AbstractC9161d
    /* renamed from: c */
    protected final void mo30871c(JSONObject jSONObject) {
        this.f26698f.m31171a(jSONObject);
    }

    @Override // sg.bigo.ads.controller.p483b.AbstractC9161d
    /* renamed from: d */
    protected final void mo30872d(JSONObject jSONObject) {
        this.f26699g.m31073a(jSONObject);
    }

    @Override // sg.bigo.ads.controller.p483b.AbstractC9161d
    /* renamed from: e */
    protected final void mo30873e(JSONObject jSONObject) {
        this.f26700h.m30994a(jSONObject);
    }

    @Override // sg.bigo.ads.controller.p483b.AbstractC9161d
    /* renamed from: f */
    protected final void mo30874f(JSONObject jSONObject) {
        this.f26701i.m30992a(jSONObject);
    }

    @Override // sg.bigo.ads.api.p454a.InterfaceC8995e
    /* renamed from: h */
    public final C9019o mo29994h() {
        return this.f26696a;
    }

    @Override // sg.bigo.ads.common.AbstractC9028c
    /* renamed from: o */
    public final void mo30261o() {
        super.mo30261o();
        if (!TextUtils.isEmpty(this.f26732x)) {
            try {
                mo30872d(new JSONObject(this.f26732x));
            } catch (JSONException unused) {
            }
        }
        if (!TextUtils.isEmpty(this.f26731w)) {
            try {
                mo30869a(new JSONObject(this.f26731w));
            } catch (JSONException unused2) {
            }
        }
        if (!TextUtils.isEmpty(this.f26730v)) {
            try {
                mo30870b(new JSONObject(this.f26730v));
            } catch (JSONException unused3) {
            }
        }
        if (!TextUtils.isEmpty(this.f26733y)) {
            try {
                mo30871c(new JSONObject(this.f26733y));
            } catch (JSONException unused4) {
            }
        }
        if (!TextUtils.isEmpty(this.f26734z)) {
            try {
                mo30873e(new JSONObject(this.f26734z));
            } catch (JSONException unused5) {
            }
        }
        if (TextUtils.isEmpty(this.f26713L)) {
            return;
        }
        try {
            mo30874f(new JSONObject(this.f26713L));
        } catch (JSONException unused6) {
        }
    }

    public final String toString() {
        return "GlobalConfigData{huaweiAdIdInfo=" + this.f26718j + ", googleAdIdInfo=" + this.f26719k + ", location=" + this.f26720l + ", state=" + this.f26722n + ", configId=" + this.f26723o + ", interval=" + this.f26724p + ", token='" + this.f26725q + "', antiBan='" + this.f26726r + "', strategy=" + this.f26727s + ", abflags='" + this.f26728t + "', country='" + this.f26729u + "', creatives='" + this.f26730v + "', trackConfig='" + this.f26731w + "', callbackConfig='" + this.f26732x + "', reportConfig='" + this.f26733y + "', appCheckConfig='" + this.f26734z + "', uid='" + this.f26702A + "', maxRequestNum=" + this.f26703B + ", negFeedbackState=" + this.f26704C + ", omUrl='" + this.f26705D + "', globalSwitch=" + this.f26707F.f26081a + ", bannerJsUrl='" + this.f26706E + "', reqCountry='" + this.f26714M + "', appFlag='" + this.f26716O + "'}";
    }
}

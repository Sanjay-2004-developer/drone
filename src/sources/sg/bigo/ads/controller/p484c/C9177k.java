package sg.bigo.ads.controller.p484c;

import android.text.TextUtils;
import com.ironsource.sdk.constants.C7198a;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONObject;
import sg.bigo.ads.api.core.InterfaceC9007c;
import sg.bigo.ads.common.utils.C9132q;

/* renamed from: sg.bigo.ads.controller.c.k */
/* loaded from: classes4.dex */
public final class C9177k implements InterfaceC9007c.b {

    /* renamed from: a */
    private String f26840a;

    /* renamed from: b */
    private final String f26841b;

    /* renamed from: c */
    private final int f26842c;

    /* renamed from: d */
    private final String f26843d;

    /* renamed from: e */
    private final int f26844e;

    /* renamed from: f */
    private final String f26845f;

    /* renamed from: g */
    private final int f26846g;

    /* renamed from: h */
    private final String f26847h;

    /* renamed from: i */
    private final Map<String, String> f26848i = new LinkedHashMap();

    /* renamed from: j */
    private final String f26849j;

    /* renamed from: k */
    private final int f26850k;

    public C9177k(JSONObject jSONObject) {
        this.f26840a = jSONObject.optString("land_url", "");
        this.f26841b = jSONObject.optString("deeplink_url", "");
        this.f26842c = jSONObject.optInt("web_ad_model", 0);
        this.f26843d = jSONObject.optString("return_tracker_url", "");
        this.f26844e = jSONObject.optInt("land_preload_type", 0);
        this.f26845f = jSONObject.optString("click_open_pkg", "");
        this.f26846g = jSONObject.optInt("probe_interval", 0);
        JSONObject optJSONObject = jSONObject.optJSONObject("pixel");
        if (optJSONObject != null) {
            this.f26847h = optJSONObject.optString("host", "");
            String optString = optJSONObject.optString("value", "");
            if (!C9132q.m30789a((CharSequence) optString)) {
                m30900b(optString);
            }
        } else {
            this.f26847h = "";
        }
        this.f26849j = jSONObject.optString("pre_landing_url", "");
        this.f26850k = jSONObject.optInt("pre_landing_scene", 0);
    }

    /* renamed from: b */
    private void m30900b(String str) {
        this.f26848i.clear();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        for (String str2 : str.split(C7198a.i.f17665c)) {
            if (str2.indexOf(C7198a.i.f17663b) >= 0) {
                String substring = str2.substring(0, str2.indexOf(C7198a.i.f17663b));
                if (!TextUtils.isEmpty(substring)) {
                    String str3 = this.f26848i.get(substring);
                    if (C9132q.m30792b(str3)) {
                        str2 = str3 + C7198a.i.f17665c + str2;
                    }
                    this.f26848i.put(substring, str2);
                }
            }
        }
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9007c.b
    /* renamed from: a */
    public final String mo30131a() {
        return this.f26840a;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9007c.b
    /* renamed from: a */
    public final void mo30132a(String str) {
        this.f26840a = str;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9007c.b
    /* renamed from: b */
    public final String mo30133b() {
        return this.f26841b;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9007c.b
    /* renamed from: c */
    public final int mo30134c() {
        return this.f26842c;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9007c.b
    /* renamed from: d */
    public final String mo30135d() {
        return this.f26843d;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9007c.b
    /* renamed from: e */
    public final int mo30136e() {
        return this.f26844e;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9007c.b
    /* renamed from: f */
    public final String mo30137f() {
        return this.f26845f;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9007c.b
    /* renamed from: g */
    public final String mo30138g() {
        return this.f26847h;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9007c.b
    /* renamed from: h */
    public final Map<String, String> mo30139h() {
        return this.f26848i;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9007c.b
    /* renamed from: i */
    public final String mo30140i() {
        return this.f26849j;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9007c.b
    /* renamed from: j */
    public final int mo30141j() {
        return this.f26850k;
    }
}

package sg.bigo.ads.controller.c;

import android.text.TextUtils;
import com.ironsource.sdk.constants.a;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONObject;
import sg.bigo.ads.api.core.c;

/* loaded from: classes4.dex */
public final class k implements c.b {

    /* renamed from: a, reason: collision with root package name */
    private String f19006a;

    /* renamed from: b, reason: collision with root package name */
    private final String f19007b;

    /* renamed from: c, reason: collision with root package name */
    private final int f19008c;

    /* renamed from: d, reason: collision with root package name */
    private final String f19009d;

    /* renamed from: e, reason: collision with root package name */
    private final int f19010e;

    /* renamed from: f, reason: collision with root package name */
    private final String f19011f;

    /* renamed from: g, reason: collision with root package name */
    private final int f19012g;

    /* renamed from: h, reason: collision with root package name */
    private final String f19013h;

    /* renamed from: i, reason: collision with root package name */
    private final Map<String, String> f19014i = new LinkedHashMap();

    /* renamed from: j, reason: collision with root package name */
    private final String f19015j;

    /* renamed from: k, reason: collision with root package name */
    private final int f19016k;

    public k(JSONObject jSONObject) {
        this.f19006a = jSONObject.optString("land_url", "");
        this.f19007b = jSONObject.optString("deeplink_url", "");
        this.f19008c = jSONObject.optInt("web_ad_model", 0);
        this.f19009d = jSONObject.optString("return_tracker_url", "");
        this.f19010e = jSONObject.optInt("land_preload_type", 0);
        this.f19011f = jSONObject.optString("click_open_pkg", "");
        this.f19012g = jSONObject.optInt("probe_interval", 0);
        JSONObject optJSONObject = jSONObject.optJSONObject("pixel");
        if (optJSONObject != null) {
            this.f19013h = optJSONObject.optString("host", "");
            String optString = optJSONObject.optString("value", "");
            if (!sg.bigo.ads.common.utils.q.a((CharSequence) optString)) {
                b(optString);
            }
        } else {
            this.f19013h = "";
        }
        this.f19015j = jSONObject.optString("pre_landing_url", "");
        this.f19016k = jSONObject.optInt("pre_landing_scene", 0);
    }

    private void b(String str) {
        this.f19014i.clear();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        for (String str2 : str.split(a.i.f11174c)) {
            if (str2.indexOf(a.i.f11173b) >= 0) {
                String substring = str2.substring(0, str2.indexOf(a.i.f11173b));
                if (!TextUtils.isEmpty(substring)) {
                    String str3 = this.f19014i.get(substring);
                    if (sg.bigo.ads.common.utils.q.b(str3)) {
                        str2 = str3 + a.i.f11174c + str2;
                    }
                    this.f19014i.put(substring, str2);
                }
            }
        }
    }

    @Override // sg.bigo.ads.api.core.c.b
    public final String a() {
        return this.f19006a;
    }

    @Override // sg.bigo.ads.api.core.c.b
    public final void a(String str) {
        this.f19006a = str;
    }

    @Override // sg.bigo.ads.api.core.c.b
    public final String b() {
        return this.f19007b;
    }

    @Override // sg.bigo.ads.api.core.c.b
    public final int c() {
        return this.f19008c;
    }

    @Override // sg.bigo.ads.api.core.c.b
    public final String d() {
        return this.f19009d;
    }

    @Override // sg.bigo.ads.api.core.c.b
    public final int e() {
        return this.f19010e;
    }

    @Override // sg.bigo.ads.api.core.c.b
    public final String f() {
        return this.f19011f;
    }

    @Override // sg.bigo.ads.api.core.c.b
    public final String g() {
        return this.f19013h;
    }

    @Override // sg.bigo.ads.api.core.c.b
    public final Map<String, String> h() {
        return this.f19014i;
    }

    @Override // sg.bigo.ads.api.core.c.b
    public final String i() {
        return this.f19015j;
    }

    @Override // sg.bigo.ads.api.core.c.b
    public final int j() {
        return this.f19016k;
    }
}

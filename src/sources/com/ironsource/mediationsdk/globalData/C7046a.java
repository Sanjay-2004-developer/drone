package com.ironsource.mediationsdk.globalData;

import android.content.Context;
import android.text.TextUtils;
import com.ironsource.environment.globaldata.C6894a;
import com.ironsource.environment.globaldata.C6898e;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.WaterfallConfiguration;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;
import p428g.C8734b;
import p441p.C8901a;

/* renamed from: com.ironsource.mediationsdk.globalData.a */
/* loaded from: classes3.dex */
public class C7046a {

    /* renamed from: a */
    C6898e f15927a = new C6898e();

    /* renamed from: a */
    public void m21693a(int i2) {
        this.f15927a.m20599a(C6894a.f14641V, Integer.valueOf(i2));
    }

    /* renamed from: a */
    public void m21694a(Context context) {
        this.f15927a.m20597a(context);
    }

    /* renamed from: a */
    public void m21695a(IronSource.AD_UNIT ad_unit, WaterfallConfiguration waterfallConfiguration) {
        JSONObject jSONObject = new JSONObject();
        if (waterfallConfiguration != null) {
            try {
                jSONObject.put(C6894a.f14638T0, waterfallConfiguration.getFloor());
                jSONObject.put(C6894a.f14640U0, waterfallConfiguration.getCeiling());
            } catch (JSONException unused) {
            }
        }
        if (jSONObject.length() == 0) {
            this.f15927a.m20598a(C6894a.f14636S0, C8901a.m29405a(ad_unit));
        } else {
            this.f15927a.m20600a(C6894a.f14636S0, jSONObject, C8901a.m29405a(ad_unit));
        }
    }

    /* renamed from: a */
    public void m21696a(C8734b c8734b) {
        try {
            HashMap hashMap = new HashMap();
            hashMap.put(C6894a.f14693w, c8734b.m29254a());
            hashMap.put(C6894a.f14691v, c8734b.m29255b());
            hashMap.put(C6894a.f14617J, c8734b.m29256c());
            this.f15927a.m20602a(hashMap);
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    public void m21697a(Boolean bool) {
        this.f15927a.m20599a(C6894a.f14690u0, bool);
    }

    /* renamed from: a */
    public void m21698a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f15927a.m20599a(C6894a.f14684r0, str);
    }

    /* renamed from: a */
    public void m21699a(JSONObject jSONObject) {
        this.f15927a.m20599a("md", (Object) jSONObject);
    }

    /* renamed from: a */
    public void m21700a(boolean z) {
        this.f15927a.m20599a(C6894a.f14688t0, Boolean.valueOf(z));
    }

    /* renamed from: b */
    public void m21701b(int i2) {
        this.f15927a.m20599a(C6894a.f14637T, Integer.valueOf(i2));
    }

    /* renamed from: b */
    public void m21702b(String str) {
        this.f15927a.m20599a(C6894a.f14676n0, str);
    }

    /* renamed from: b */
    public void m21703b(JSONObject jSONObject) {
        this.f15927a.m20599a(C6894a.f14610F0, (Object) jSONObject);
    }

    /* renamed from: b */
    public void m21704b(boolean z) {
        this.f15927a.m20599a("gpi", Boolean.valueOf(z));
    }

    /* renamed from: c */
    public void m21705c(String str) {
        this.f15927a.m20599a(C6894a.f14680p0, str);
    }

    /* renamed from: d */
    public void m21706d(String str) {
        this.f15927a.m20599a("mt", str);
    }

    /* renamed from: e */
    public void m21707e(String str) {
        this.f15927a.m20599a(C6894a.f14687t, str);
    }

    /* renamed from: f */
    public void m21708f(String str) {
        this.f15927a.m20599a(C6894a.f14601B, str);
    }

    /* renamed from: g */
    public void m21709g(String str) {
        this.f15927a.m20599a(C6894a.f14606D0, str);
    }

    /* renamed from: h */
    public void m21710h(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f15927a.m20599a(C6894a.f14635S, str);
    }
}

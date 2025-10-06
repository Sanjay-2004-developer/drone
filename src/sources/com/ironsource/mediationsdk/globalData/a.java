package com.ironsource.mediationsdk.globalData;

import android.content.Context;
import android.text.TextUtils;
import com.ironsource.environment.globaldata.e;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.WaterfallConfiguration;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    e f9827a = new e();

    public void a(int i2) {
        this.f9827a.a(com.ironsource.environment.globaldata.a.V, Integer.valueOf(i2));
    }

    public void a(Context context) {
        this.f9827a.a(context);
    }

    public void a(IronSource.AD_UNIT ad_unit, WaterfallConfiguration waterfallConfiguration) {
        JSONObject jSONObject = new JSONObject();
        if (waterfallConfiguration != null) {
            try {
                jSONObject.put(com.ironsource.environment.globaldata.a.T0, waterfallConfiguration.getFloor());
                jSONObject.put(com.ironsource.environment.globaldata.a.U0, waterfallConfiguration.getCeiling());
            } catch (JSONException unused) {
            }
        }
        if (jSONObject.length() == 0) {
            this.f9827a.a(com.ironsource.environment.globaldata.a.S0, p.a.a(ad_unit));
        } else {
            this.f9827a.a(com.ironsource.environment.globaldata.a.S0, jSONObject, p.a.a(ad_unit));
        }
    }

    public void a(g.b bVar) {
        try {
            HashMap hashMap = new HashMap();
            hashMap.put(com.ironsource.environment.globaldata.a.w, bVar.a());
            hashMap.put(com.ironsource.environment.globaldata.a.v, bVar.b());
            hashMap.put(com.ironsource.environment.globaldata.a.J, bVar.c());
            this.f9827a.a(hashMap);
        } catch (Exception unused) {
        }
    }

    public void a(Boolean bool) {
        this.f9827a.a(com.ironsource.environment.globaldata.a.u0, bool);
    }

    public void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f9827a.a(com.ironsource.environment.globaldata.a.r0, str);
    }

    public void a(JSONObject jSONObject) {
        this.f9827a.a("md", (Object) jSONObject);
    }

    public void a(boolean z) {
        this.f9827a.a(com.ironsource.environment.globaldata.a.t0, Boolean.valueOf(z));
    }

    public void b(int i2) {
        this.f9827a.a(com.ironsource.environment.globaldata.a.T, Integer.valueOf(i2));
    }

    public void b(String str) {
        this.f9827a.a(com.ironsource.environment.globaldata.a.n0, str);
    }

    public void b(JSONObject jSONObject) {
        this.f9827a.a(com.ironsource.environment.globaldata.a.F0, (Object) jSONObject);
    }

    public void b(boolean z) {
        this.f9827a.a("gpi", Boolean.valueOf(z));
    }

    public void c(String str) {
        this.f9827a.a(com.ironsource.environment.globaldata.a.p0, str);
    }

    public void d(String str) {
        this.f9827a.a("mt", str);
    }

    public void e(String str) {
        this.f9827a.a(com.ironsource.environment.globaldata.a.t, str);
    }

    public void f(String str) {
        this.f9827a.a(com.ironsource.environment.globaldata.a.B, str);
    }

    public void g(String str) {
        this.f9827a.a(com.ironsource.environment.globaldata.a.D0, str);
    }

    public void h(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f9827a.a(com.ironsource.environment.globaldata.a.S, str);
    }
}

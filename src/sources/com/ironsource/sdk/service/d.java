package com.ironsource.sdk.service;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.ironsource.environment.l;
import com.ironsource.sdk.data.d;
import com.ironsource.sdk.utils.IronSourceQaProperties;
import com.ironsource.sdk.utils.IronSourceStorageUtils;
import com.ironsource.sdk.utils.SDKUtils;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    com.ironsource.environment.globaldata.e f11946a = new com.ironsource.environment.globaldata.e();

    public void a() {
        JSONObject jSONObject = new JSONObject(IronSourceQaProperties.getInstance().getParameters());
        if (jSONObject.length() > 0) {
            this.f11946a.a("debug", jSONObject);
        }
    }

    public void a(Context context) {
        if (context instanceof Activity) {
            this.f11946a.a("imm", Boolean.valueOf(com.ironsource.services.a.a((Activity) context)));
        }
    }

    public void a(d.c cVar) {
        this.f11946a.a(com.ironsource.environment.globaldata.a.X0, Integer.valueOf(cVar.ordinal()));
    }

    public void a(JSONObject jSONObject) {
        this.f11946a.a(com.ironsource.environment.globaldata.a.f8916k, jSONObject);
    }

    public void b() {
        String controllerConfig = SDKUtils.getControllerConfig();
        if (TextUtils.isEmpty(controllerConfig)) {
            return;
        }
        try {
            this.f11946a.a(com.ironsource.environment.globaldata.a.f8914i, new JSONObject(controllerConfig).opt("chinaCDN"));
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    public void b(Context context) {
        this.f11946a.a("gpi", Boolean.valueOf(l.d(context)));
    }

    public void c() {
        this.f11946a.a("uxt", Boolean.valueOf(IronSourceStorageUtils.isUxt()));
    }

    public void d() {
        this.f11946a.a(com.ironsource.environment.globaldata.a.J, "7.6.0");
    }

    public void e() {
        HashMap hashMap = new HashMap();
        hashMap.put(com.ironsource.environment.globaldata.a.w, com.ironsource.sdk.analytics.omid.a.f11005f);
        hashMap.put(com.ironsource.environment.globaldata.a.v, com.ironsource.sdk.analytics.omid.a.f11004e);
        this.f11946a.a(hashMap);
    }
}

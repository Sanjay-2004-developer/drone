package com.ironsource.sdk.service;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.ironsource.environment.C6903l;
import com.ironsource.environment.globaldata.C6894a;
import com.ironsource.environment.globaldata.C6898e;
import com.ironsource.sdk.analytics.omid.C7195a;
import com.ironsource.sdk.data.C7246d;
import com.ironsource.sdk.utils.IronSourceQaProperties;
import com.ironsource.sdk.utils.IronSourceStorageUtils;
import com.ironsource.sdk.utils.SDKUtils;
import com.ironsource.services.C7300a;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.ironsource.sdk.service.d */
/* loaded from: classes3.dex */
public class C7288d {

    /* renamed from: a */
    C6898e f18559a = new C6898e();

    /* renamed from: a */
    public void m23771a() {
        JSONObject jSONObject = new JSONObject(IronSourceQaProperties.getInstance().getParameters());
        if (jSONObject.length() > 0) {
            this.f18559a.m20601a("debug", jSONObject);
        }
    }

    /* renamed from: a */
    public void m23772a(Context context) {
        if (context instanceof Activity) {
            this.f18559a.m20599a("imm", Boolean.valueOf(C7300a.m23899a((Activity) context)));
        }
    }

    /* renamed from: a */
    public void m23773a(C7246d.c cVar) {
        this.f18559a.m20599a(C6894a.f14646X0, Integer.valueOf(cVar.ordinal()));
    }

    /* renamed from: a */
    public void m23774a(JSONObject jSONObject) {
        this.f18559a.m20601a(C6894a.f14669k, jSONObject);
    }

    /* renamed from: b */
    public void m23775b() {
        String controllerConfig = SDKUtils.getControllerConfig();
        if (TextUtils.isEmpty(controllerConfig)) {
            return;
        }
        try {
            this.f18559a.m20599a(C6894a.f14665i, new JSONObject(controllerConfig).opt("chinaCDN"));
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: b */
    public void m23776b(Context context) {
        this.f18559a.m20599a("gpi", Boolean.valueOf(C6903l.m20614d(context)));
    }

    /* renamed from: c */
    public void m23777c() {
        this.f18559a.m20599a("uxt", Boolean.valueOf(IronSourceStorageUtils.isUxt()));
    }

    /* renamed from: d */
    public void m23778d() {
        this.f18559a.m20599a(C6894a.f14617J, "7.6.0");
    }

    /* renamed from: e */
    public void m23779e() {
        HashMap hashMap = new HashMap();
        hashMap.put(C6894a.f14693w, C7195a.f17334f);
        hashMap.put(C6894a.f14691v, C7195a.f17333e);
        this.f18559a.m20602a(hashMap);
    }
}

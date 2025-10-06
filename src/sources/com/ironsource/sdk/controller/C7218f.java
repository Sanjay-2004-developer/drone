package com.ironsource.sdk.controller;

import org.json.JSONObject;

/* renamed from: com.ironsource.sdk.controller.f */
/* loaded from: classes3.dex */
public class C7218f {

    /* renamed from: a */
    public static final String f17838a = "SSA_CORE.SDKController.runFunction";

    /* renamed from: a */
    public static String m23125a(C7220g c7220g) {
        return String.format("%1$s('%2$s%3$s'%4$s)", f17838a, c7220g.m23315b(), m23126a(c7220g.m23316c()), m23127b(c7220g));
    }

    /* renamed from: a */
    private static String m23126a(JSONObject jSONObject) {
        return (jSONObject == null || jSONObject.length() == 0) ? "" : jSONObject.toString();
    }

    /* renamed from: b */
    private static String m23127b(C7220g c7220g) {
        return (c7220g.m23317d() == null || c7220g.m23314a() == null) ? "" : String.format(", '%1$s', '%2$s'", c7220g.m23317d(), c7220g.m23314a());
    }
}

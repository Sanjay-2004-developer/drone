package com.ironsource.sdk.controller;

import org.json.JSONObject;

/* loaded from: classes3.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    public static final String f11299a = "SSA_CORE.SDKController.runFunction";

    public static String a(g gVar) {
        return String.format("%1$s('%2$s%3$s'%4$s)", f11299a, gVar.b(), a(gVar.c()), b(gVar));
    }

    private static String a(JSONObject jSONObject) {
        return (jSONObject == null || jSONObject.length() == 0) ? "" : jSONObject.toString();
    }

    private static String b(g gVar) {
        return (gVar.d() == null || gVar.a() == null) ? "" : String.format(", '%1$s', '%2$s'", gVar.d(), gVar.a());
    }
}

package com.mbridge.msdk.videocommon.b;

import org.json.JSONObject;

/* compiled from: AdParams.java */
/* loaded from: classes4.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private String f16837a;

    /* renamed from: b, reason: collision with root package name */
    private String f16838b;

    private a(String str, String str2) {
        this.f16837a = str;
        this.f16838b = str2;
    }

    public static a a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            return new a(jSONObject.optString("appId"), jSONObject.optString(com.ironsource.sdk.constants.a.f11060i));
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }
}

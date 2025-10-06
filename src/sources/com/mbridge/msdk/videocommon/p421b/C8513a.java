package com.mbridge.msdk.videocommon.p421b;

import com.ironsource.sdk.constants.C7198a;
import org.json.JSONObject;

/* compiled from: AdParams.java */
/* renamed from: com.mbridge.msdk.videocommon.b.a */
/* loaded from: classes4.dex */
public final class C8513a {

    /* renamed from: a */
    private String f24343a;

    /* renamed from: b */
    private String f24344b;

    private C8513a(String str, String str2) {
        this.f24343a = str;
        this.f24344b = str2;
    }

    /* renamed from: a */
    public static C8513a m28719a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            return new C8513a(jSONObject.optString("appId"), jSONObject.optString(C7198a.f17390i));
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }
}

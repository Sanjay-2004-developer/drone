package com.bytedance.sdk.openadsdk.core.model;

import com.bytedance.sdk.component.utils.C2528l;
import com.mbridge.msdk.foundation.download.database.DownloadModel;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import org.json.JSONObject;

/* compiled from: AppInfo.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.model.c */
/* loaded from: classes2.dex */
public class C2930c {

    /* renamed from: a */
    private String f11224a = "";

    /* renamed from: b */
    private String f11225b = "";

    /* renamed from: c */
    private String f11226c = "";

    /* renamed from: d */
    private double f11227d = -1.0d;

    /* renamed from: e */
    private int f11228e = -1;

    /* renamed from: f */
    private int f11229f;

    /* renamed from: a */
    public String m16012a() {
        return this.f11224a;
    }

    /* renamed from: a */
    public void m16015a(String str) {
        this.f11224a = str;
    }

    /* renamed from: b */
    public String m16016b() {
        return this.f11225b;
    }

    /* renamed from: b */
    public void m16018b(String str) {
        this.f11225b = str;
    }

    /* renamed from: c */
    public String m16019c() {
        return this.f11226c;
    }

    /* renamed from: c */
    public void m16020c(String str) {
        this.f11226c = str;
    }

    /* renamed from: d */
    public double m16021d() {
        return this.f11227d;
    }

    /* renamed from: a */
    public void m16013a(double d2) {
        if (d2 < 1.0d || d2 > 5.0d) {
            this.f11227d = -1.0d;
        } else {
            this.f11227d = d2;
        }
    }

    /* renamed from: e */
    public int m16022e() {
        return this.f11228e;
    }

    /* renamed from: a */
    public void m16014a(int i2) {
        if (i2 <= 0) {
            this.f11228e = -1;
        } else {
            this.f11228e = i2;
        }
    }

    /* renamed from: f */
    public int m16023f() {
        return this.f11229f;
    }

    /* renamed from: b */
    public void m16017b(int i2) {
        this.f11229f = i2;
    }

    /* renamed from: g */
    public JSONObject m16024g() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("app_name", m16016b());
            jSONObject.put(CampaignEx.JSON_KEY_APP_SIZE, m16023f());
            jSONObject.put("comment_num", m16022e());
            jSONObject.put(DownloadModel.DOWNLOAD_URL, m16012a());
            jSONObject.put("package_name", m16019c());
            jSONObject.put("score", m16021d());
        } catch (Exception e2) {
            C2528l.m13485d(e2.toString());
        }
        return jSONObject;
    }
}

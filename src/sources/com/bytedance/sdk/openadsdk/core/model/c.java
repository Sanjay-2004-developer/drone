package com.bytedance.sdk.openadsdk.core.model;

import com.mbridge.msdk.foundation.download.database.DownloadModel;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import org.json.JSONObject;

/* compiled from: AppInfo.java */
/* loaded from: classes2.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    private String f6265a = "";

    /* renamed from: b, reason: collision with root package name */
    private String f6266b = "";

    /* renamed from: c, reason: collision with root package name */
    private String f6267c = "";

    /* renamed from: d, reason: collision with root package name */
    private double f6268d = -1.0d;

    /* renamed from: e, reason: collision with root package name */
    private int f6269e = -1;

    /* renamed from: f, reason: collision with root package name */
    private int f6270f;

    public String a() {
        return this.f6265a;
    }

    public void a(String str) {
        this.f6265a = str;
    }

    public String b() {
        return this.f6266b;
    }

    public void b(String str) {
        this.f6266b = str;
    }

    public String c() {
        return this.f6267c;
    }

    public void c(String str) {
        this.f6267c = str;
    }

    public double d() {
        return this.f6268d;
    }

    public void a(double d2) {
        if (d2 < 1.0d || d2 > 5.0d) {
            this.f6268d = -1.0d;
        } else {
            this.f6268d = d2;
        }
    }

    public int e() {
        return this.f6269e;
    }

    public void a(int i2) {
        if (i2 <= 0) {
            this.f6269e = -1;
        } else {
            this.f6269e = i2;
        }
    }

    public int f() {
        return this.f6270f;
    }

    public void b(int i2) {
        this.f6270f = i2;
    }

    public JSONObject g() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("app_name", b());
            jSONObject.put(CampaignEx.JSON_KEY_APP_SIZE, f());
            jSONObject.put("comment_num", e());
            jSONObject.put(DownloadModel.DOWNLOAD_URL, a());
            jSONObject.put("package_name", c());
            jSONObject.put("score", d());
        } catch (Exception e2) {
            com.bytedance.sdk.component.utils.l.d(e2.toString());
        }
        return jSONObject;
    }
}

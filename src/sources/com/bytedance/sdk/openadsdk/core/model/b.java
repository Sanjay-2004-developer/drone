package com.bytedance.sdk.openadsdk.core.model;

import com.bytedance.sdk.openadsdk.AdSlot;
import java.util.ArrayList;
import java.util.Collection;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: AdLogInfoModel.java */
/* loaded from: classes2.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    public String f6259a;

    /* renamed from: b, reason: collision with root package name */
    public int f6260b;

    /* renamed from: c, reason: collision with root package name */
    public int f6261c = 1;

    /* renamed from: d, reason: collision with root package name */
    public ArrayList<Integer> f6262d;

    /* renamed from: e, reason: collision with root package name */
    public AdSlot f6263e;

    public String a() {
        return this.f6259a;
    }

    public void a(String str) {
        this.f6259a = str;
    }

    public int b() {
        return this.f6260b;
    }

    public void a(int i2) {
        this.f6260b = i2;
    }

    public int c() {
        return this.f6261c;
    }

    public void b(int i2) {
        this.f6261c = i2;
    }

    public AdSlot d() {
        return this.f6263e;
    }

    public void a(AdSlot adSlot) {
        this.f6263e = adSlot;
    }

    public ArrayList<Integer> e() {
        return this.f6262d;
    }

    public void a(ArrayList<Integer> arrayList) {
        this.f6262d = arrayList;
    }

    public static void a(b bVar) {
        int b2;
        if (bVar == null || bVar.d() == null || (b2 = bVar.b()) >= 0 || b2 == -8) {
            return;
        }
        com.bytedance.sdk.openadsdk.j.b.a();
        com.bytedance.sdk.openadsdk.j.b.a("rd_client_custom_error", false, new com.bytedance.sdk.openadsdk.j.a() { // from class: com.bytedance.sdk.openadsdk.core.model.b.1
            @Override // com.bytedance.sdk.openadsdk.j.a
            public com.bytedance.sdk.openadsdk.j.a.a getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("from", b.this.c());
                jSONObject.put("err_code", b.this.b());
                jSONObject.put("server_res_str", b.this.a());
                if (b.this.e() != null && b.this.e().size() > 0) {
                    jSONObject.put("mate_unavailable_code_list", new JSONArray((Collection) b.this.e()).toString());
                }
                com.bytedance.sdk.component.utils.l.b("AdLogInfoModel", "rd_client_custom_error = ", jSONObject);
                return com.bytedance.sdk.openadsdk.j.a.b.b().a("rd_client_custom_error").a(b.this.d().getDurationSlotType()).b(jSONObject.toString());
            }
        });
    }
}

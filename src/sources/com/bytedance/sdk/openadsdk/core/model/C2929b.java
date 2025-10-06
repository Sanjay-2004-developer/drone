package com.bytedance.sdk.openadsdk.core.model;

import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.p264j.C3095b;
import com.bytedance.sdk.openadsdk.p264j.InterfaceC3091a;
import com.bytedance.sdk.openadsdk.p264j.p265a.C3093b;
import com.bytedance.sdk.openadsdk.p264j.p265a.InterfaceC3092a;
import java.util.ArrayList;
import java.util.Collection;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: AdLogInfoModel.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.model.b */
/* loaded from: classes2.dex */
public class C2929b {

    /* renamed from: a */
    public String f11218a;

    /* renamed from: b */
    public int f11219b;

    /* renamed from: c */
    public int f11220c = 1;

    /* renamed from: d */
    public ArrayList<Integer> f11221d;

    /* renamed from: e */
    public AdSlot f11222e;

    /* renamed from: a */
    public String m16002a() {
        return this.f11218a;
    }

    /* renamed from: a */
    public void m16005a(String str) {
        this.f11218a = str;
    }

    /* renamed from: b */
    public int m16007b() {
        return this.f11219b;
    }

    /* renamed from: a */
    public void m16003a(int i2) {
        this.f11219b = i2;
    }

    /* renamed from: c */
    public int m16009c() {
        return this.f11220c;
    }

    /* renamed from: b */
    public void m16008b(int i2) {
        this.f11220c = i2;
    }

    /* renamed from: d */
    public AdSlot m16010d() {
        return this.f11222e;
    }

    /* renamed from: a */
    public void m16004a(AdSlot adSlot) {
        this.f11222e = adSlot;
    }

    /* renamed from: e */
    public ArrayList<Integer> m16011e() {
        return this.f11221d;
    }

    /* renamed from: a */
    public void m16006a(ArrayList<Integer> arrayList) {
        this.f11221d = arrayList;
    }

    /* renamed from: a */
    public static void m16001a(C2929b c2929b) {
        int m16007b;
        if (c2929b == null || c2929b.m16010d() == null || (m16007b = c2929b.m16007b()) >= 0 || m16007b == -8) {
            return;
        }
        C3095b.m17787a();
        C3095b.m17790a("rd_client_custom_error", false, new InterfaceC3091a() { // from class: com.bytedance.sdk.openadsdk.core.model.b.1
            @Override // com.bytedance.sdk.openadsdk.p264j.InterfaceC3091a
            public InterfaceC3092a getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("from", C2929b.this.m16009c());
                jSONObject.put("err_code", C2929b.this.m16007b());
                jSONObject.put("server_res_str", C2929b.this.m16002a());
                if (C2929b.this.m16011e() != null && C2929b.this.m16011e().size() > 0) {
                    jSONObject.put("mate_unavailable_code_list", new JSONArray((Collection) C2929b.this.m16011e()).toString());
                }
                C2528l.m13479b("AdLogInfoModel", "rd_client_custom_error = ", jSONObject);
                return C3093b.m17751b().m17755a("rd_client_custom_error").m17754a(C2929b.this.m16010d().getDurationSlotType()).m17757b(jSONObject.toString());
            }
        });
    }
}

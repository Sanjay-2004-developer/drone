package com.bytedance.sdk.openadsdk.p221b.p225d.p227b;

import com.bytedance.sdk.component.utils.C2528l;
import org.json.JSONObject;

/* compiled from: LoadVideoErrorModel.java */
/* renamed from: com.bytedance.sdk.openadsdk.b.d.b.j */
/* loaded from: classes2.dex */
public class C2721j implements InterfaceC2714c {

    /* renamed from: a */
    private String f9620a;

    /* renamed from: b */
    private long f9621b;

    /* renamed from: c */
    private long f9622c;

    /* renamed from: d */
    private int f9623d;

    /* renamed from: e */
    private String f9624e;

    /* renamed from: f */
    private String f9625f;

    /* renamed from: a */
    public void m14332a(String str) {
        this.f9620a = str;
    }

    /* renamed from: a */
    public void m14331a(long j2) {
        this.f9621b = j2;
    }

    /* renamed from: b */
    public void m14333b(long j2) {
        this.f9622c = j2;
    }

    /* renamed from: a */
    public void m14330a(int i2) {
        this.f9623d = i2;
    }

    /* renamed from: b */
    public void m14334b(String str) {
        this.f9624e = str;
    }

    /* renamed from: c */
    public void m14335c(String str) {
        this.f9625f = str;
    }

    @Override // com.bytedance.sdk.openadsdk.p221b.p225d.p227b.InterfaceC2714c
    /* renamed from: a */
    public void mo14313a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("preload_url", this.f9620a);
            jSONObject.put("preload_size", this.f9621b);
            jSONObject.put("load_time", this.f9622c);
            jSONObject.put("error_code", this.f9623d);
            jSONObject.put("error_message", this.f9624e);
            jSONObject.put("error_message_server", this.f9625f);
        } catch (Throwable th) {
            C2528l.m13490e("LoadVideoErrorModel", th.getMessage());
        }
    }
}

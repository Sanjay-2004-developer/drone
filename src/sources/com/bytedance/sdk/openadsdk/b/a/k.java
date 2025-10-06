package com.bytedance.sdk.openadsdk.b.a;

import android.content.Context;
import androidx.core.app.NotificationCompat;
import com.bytedance.sdk.component.utils.o;
import com.bytedance.sdk.openadsdk.multipro.aidl.BinderPoolService;
import com.bytedance.sdk.openadsdk.utils.aa;
import com.bytedance.sdk.openadsdk.utils.ac;
import java.util.concurrent.Executor;
import org.json.JSONObject;

/* compiled from: OverSeaLogDepend.java */
/* loaded from: classes2.dex */
public class k implements com.bytedance.sdk.component.e.a.f {

    /* renamed from: a, reason: collision with root package name */
    private final String f4665a = "[5603]";

    @Override // com.bytedance.sdk.component.e.a.f
    public com.bytedance.sdk.component.e.a.d.a a(JSONObject jSONObject) {
        return null;
    }

    @Override // com.bytedance.sdk.component.e.a.f
    public boolean a() {
        return false;
    }

    @Override // com.bytedance.sdk.component.e.a.f
    public boolean b() {
        return false;
    }

    @Override // com.bytedance.sdk.component.e.a.f
    public String c() {
        return "[5603]";
    }

    @Override // com.bytedance.sdk.component.e.a.f
    public boolean d() {
        return true;
    }

    @Override // com.bytedance.sdk.component.e.a.f
    public int g() {
        return 1;
    }

    @Override // com.bytedance.sdk.component.e.a.f
    public boolean h() {
        return false;
    }

    @Override // com.bytedance.sdk.component.e.a.f
    public boolean i() {
        return true;
    }

    @Override // com.bytedance.sdk.component.e.a.f
    public com.bytedance.sdk.component.e.a.h m() {
        return null;
    }

    @Override // com.bytedance.sdk.component.e.a.f
    public boolean a(Context context) {
        return o.a(context);
    }

    @Override // com.bytedance.sdk.component.e.a.f
    public String a(String str) {
        return com.bytedance.sdk.component.c.a.b(str, com.bytedance.sdk.openadsdk.core.a.a());
    }

    @Override // com.bytedance.sdk.component.e.a.f
    public String b(String str) {
        return com.bytedance.sdk.component.c.a.a(str, com.bytedance.sdk.openadsdk.core.a.a());
    }

    @Override // com.bytedance.sdk.component.e.a.f
    public String j() {
        return ac.c();
    }

    @Override // com.bytedance.sdk.component.e.a.f
    public com.bytedance.sdk.component.e.a.e.c k() {
        return new g();
    }

    @Override // com.bytedance.sdk.component.e.a.f
    public Executor e() {
        return aa.c();
    }

    @Override // com.bytedance.sdk.component.e.a.f
    public Executor f() {
        return aa.g();
    }

    @Override // com.bytedance.sdk.component.e.a.f
    public com.bytedance.sdk.component.e.a.g l() {
        com.bytedance.sdk.component.e.a.g a2;
        synchronized (this) {
            a2 = com.bytedance.sdk.openadsdk.multipro.a.a.a(com.bytedance.sdk.openadsdk.core.o.a());
        }
        return a2;
    }

    @Override // com.bytedance.sdk.component.e.a.f
    public void a(final boolean z, final int i2, final String str, final String str2, long j2) {
        a.a(a.f4601c, z, i2, j2);
        com.bytedance.sdk.openadsdk.j.b.a("track_link_result", false, new com.bytedance.sdk.openadsdk.j.a() { // from class: com.bytedance.sdk.openadsdk.b.a.k.1
            @Override // com.bytedance.sdk.openadsdk.j.a
            public com.bytedance.sdk.openadsdk.j.a.a getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("success", z);
                jSONObject.put("url", str2);
                if (!z) {
                    jSONObject.put("code", i2);
                    jSONObject.putOpt(NotificationCompat.CATEGORY_MESSAGE, str);
                }
                return com.bytedance.sdk.openadsdk.j.a.b.b().a("track_link_result").b(jSONObject.toString());
            }
        });
    }

    @Override // com.bytedance.sdk.component.e.a.f
    public void a(boolean z) {
        a.a(a.f4604f, z);
    }

    @Override // com.bytedance.sdk.component.e.a.f
    public boolean o() {
        return BinderPoolService.f7540a;
    }

    @Override // com.bytedance.sdk.component.e.a.f
    public void n() {
        a.a(a.f4604f);
    }
}

package com.bytedance.sdk.openadsdk.core.settings;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.sdk.component.utils.v;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.multipro.aidl.BinderPoolService;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.ac;
import com.bytedance.sdk.openadsdk.utils.u;
import com.ironsource.sdk.constants.a;
import java.io.IOException;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* compiled from: SettingsFetchTask.java */
/* loaded from: classes2.dex */
public class m extends com.bytedance.sdk.component.g.h {

    /* renamed from: a, reason: collision with root package name */
    private final a f6783a;

    /* renamed from: b, reason: collision with root package name */
    private final l f6784b;

    /* renamed from: c, reason: collision with root package name */
    private final d f6785c;

    /* compiled from: SettingsFetchTask.java */
    public interface a {
        void a(boolean z);
    }

    public m(a aVar, l lVar, d dVar) {
        super("SetF");
        this.f6783a = aVar;
        this.f6784b = lVar;
        this.f6785c = dVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        Log.d("TTAD.SdkSettingsFetch", "Start Try");
        int a2 = v.a(com.bytedance.sdk.openadsdk.core.o.a(), 0L);
        if (a2 == 0) {
            Log.d("TTAD.SdkSettingsFetch", "No net");
            this.f6783a.a(false);
            return;
        }
        final com.bytedance.sdk.openadsdk.j.a.c cVar = new com.bytedance.sdk.openadsdk.j.a.c();
        JSONObject a3 = a(a2);
        com.bytedance.sdk.component.f.b.d b2 = com.bytedance.sdk.openadsdk.k.c.a().b().b();
        try {
            String a4 = com.bytedance.sdk.openadsdk.e.d.a(b2, ac.d("/api/ad/union/mediation/settings/"));
            b2.a(a4);
            b2.b("User-Agent", ac.c());
            cVar.a(a4);
        } catch (Exception unused) {
        }
        String jSONObject = b(a3).toString();
        if (com.bytedance.sdk.openadsdk.core.o.d().U() && com.bytedance.sdk.openadsdk.core.v.a().g() == 1) {
            ac.a("Pangle_Debug_Mode", jSONObject, com.bytedance.sdk.openadsdk.core.o.a());
        }
        b2.a(jSONObject, com.bytedance.sdk.openadsdk.core.o.d().q());
        cVar.a(b2.c()).a();
        b2.a(new com.bytedance.sdk.component.f.a.a() { // from class: com.bytedance.sdk.openadsdk.core.settings.m.1
            @Override // com.bytedance.sdk.component.f.a.a
            public void a(com.bytedance.sdk.component.f.b.c cVar2, com.bytedance.sdk.component.f.b bVar) {
                JSONObject jSONObject2;
                int optInt;
                int a5 = bVar.a();
                String d2 = bVar.d();
                if (com.bytedance.sdk.openadsdk.core.o.d().U() && com.bytedance.sdk.openadsdk.core.v.a().g() == 1) {
                    ac.a("Pangle_Debug_Mode", d2, com.bytedance.sdk.openadsdk.core.o.a());
                }
                if (bVar.f() && !TextUtils.isEmpty(d2)) {
                    cVar.c(d2).a(a5).a(true).c();
                    String str = null;
                    try {
                        jSONObject2 = new JSONObject(d2);
                    } catch (JSONException unused2) {
                        jSONObject2 = null;
                    }
                    if (jSONObject2 != null && (optInt = jSONObject2.optInt("cypher", -1)) != -1) {
                        if (optInt == 3) {
                            str = com.bytedance.sdk.component.utils.a.c(jSONObject2.optString("message"));
                            if (!TextUtils.isEmpty(str)) {
                                try {
                                    jSONObject2 = new JSONObject(str);
                                } catch (Throwable unused3) {
                                }
                            }
                        }
                        try {
                            m.this.a(str, bVar.c());
                        } catch (Throwable unused4) {
                        }
                        try {
                            m.this.a(jSONObject2);
                            com.bytedance.sdk.openadsdk.core.o.d().a(System.currentTimeMillis());
                        } catch (Throwable unused5) {
                        }
                        m.this.f6783a.a(true);
                        com.bytedance.sdk.openadsdk.core.f.a.a();
                        return;
                    }
                }
                cVar.c(d2).a(a5).d(bVar.b()).a(bVar.f()).c();
                m.this.f6783a.a(false);
            }

            @Override // com.bytedance.sdk.component.f.a.a
            public void a(com.bytedance.sdk.component.f.b.c cVar2, IOException iOException) {
                cVar.d(iOException != null ? iOException.getMessage() : null).a(false).c();
                m.this.f6783a.a(false);
                com.bytedance.sdk.openadsdk.core.f.a.a();
            }
        });
        DeviceUtils.j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, Map<String, String> map) {
        int i2 = 1;
        try {
            if (!TextUtils.isEmpty(str) && map != null) {
                HashMap hashMap = new HashMap();
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    String key = entry.getKey();
                    if (key != null) {
                        hashMap.put(key.toLowerCase(Locale.US), entry.getValue());
                    }
                }
                int parseInt = Integer.parseInt((String) hashMap.get("active-control"));
                long parseLong = Long.parseLong((String) hashMap.get("ts"));
                String str2 = (String) hashMap.get("pst");
                String a2 = com.bykv.vk.openvk.component.video.api.f.b.a(str + parseInt + parseLong);
                if (a2 != null) {
                    if (a2.equalsIgnoreCase(str2)) {
                        i2 = parseInt;
                    }
                }
            }
        } catch (Throwable unused) {
        }
        k.a(i2);
    }

    private JSONObject a(int i2) {
        JSONObject jSONObject = new JSONObject();
        try {
            e d2 = com.bytedance.sdk.openadsdk.core.o.d();
            jSONObject.put("model", Build.MODEL);
            jSONObject.put("device_city", ac.o());
            if (d2.A(com.ironsource.environment.globaldata.a.v0)) {
                jSONObject.put(com.ironsource.environment.globaldata.a.v0, com.com.bytedance.overseas.sdk.b.a.a().b());
            }
            jSONObject.put("gdpr", com.bytedance.sdk.openadsdk.core.h.b().h());
            jSONObject.put("coppa", com.bytedance.sdk.openadsdk.core.h.b().g());
            jSONObject.put("ccpa", com.bytedance.sdk.openadsdk.core.h.b().t());
            if (d2.A("mcc")) {
                jSONObject.put("mcc", u.b());
            }
            Context a2 = com.bytedance.sdk.openadsdk.core.o.a();
            jSONObject.put("conn_type", ac.g(i2));
            int i3 = 1;
            jSONObject.put("os", 1);
            jSONObject.put("oversea_version_type", 1);
            jSONObject.put("os_version", Build.VERSION.RELEASE);
            jSONObject.put("sdk_version", BuildConfig.VERSION_NAME);
            jSONObject.put(IjkMediaMeta.IJKM_KEY_LANGUAGE, com.bytedance.sdk.openadsdk.core.j.a());
            jSONObject.put("time_zone", ac.r());
            jSONObject.put("package_name", ac.e());
            if (!ac.a()) {
                i3 = 2;
            }
            jSONObject.put(a.h.L, i3);
            jSONObject.put("app_version", ac.g());
            jSONObject.put("vendor", Build.MANUFACTURER);
            jSONObject.put("uuid", com.bytedance.sdk.openadsdk.core.j.c(a2));
            String d3 = com.bytedance.sdk.openadsdk.core.h.b().d();
            if (d3 != null) {
                jSONObject.put("app_id", d3);
            }
            long currentTimeMillis = System.currentTimeMillis() / 1000;
            jSONObject.put("ts", currentTimeMillis);
            jSONObject.put("req_sign", com.bytedance.sdk.component.utils.e.a(d3 != null ? d3.concat(String.valueOf(currentTimeMillis)).concat(BuildConfig.VERSION_NAME) : ""));
            jSONObject.put("tcstring", o.c(a2));
            jSONObject.put("tcf_gdpr", o.b(a2));
            jSONObject.put("lmt", DeviceUtils.b());
            jSONObject.put("locale_language", DeviceUtils.c());
            jSONObject.put("channel", a.h.Z);
            JSONObject e2 = d2.e();
            if (e2 != null) {
                jSONObject.put("digest", e2);
            }
            jSONObject.put("data_time", d2.f());
            jSONObject.put("app_set_id_scope", c.b());
            jSONObject.put("app_set_id", c.c());
            jSONObject.put("installed_source", c.d());
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    private JSONObject b(JSONObject jSONObject) {
        return com.bytedance.sdk.component.utils.a.a(jSONObject);
    }

    public boolean a(JSONObject jSONObject) {
        this.f6784b.a(jSONObject);
        this.f6785c.a(jSONObject);
        return this.f6784b.f6781c;
    }

    public static boolean a() {
        return BinderPoolService.f7540a;
    }
}

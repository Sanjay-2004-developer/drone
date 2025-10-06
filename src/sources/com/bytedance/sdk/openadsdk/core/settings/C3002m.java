package com.bytedance.sdk.openadsdk.core.settings;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import com.bykv.p106vk.openvk.component.video.api.p126f.C1934b;
import com.bytedance.sdk.component.p206f.C2483b;
import com.bytedance.sdk.component.p206f.p207a.AbstractC2482a;
import com.bytedance.sdk.component.p206f.p208b.AbstractC2486c;
import com.bytedance.sdk.component.p206f.p208b.C2487d;
import com.bytedance.sdk.component.p211g.AbstractRunnableC2513h;
import com.bytedance.sdk.component.utils.C2517a;
import com.bytedance.sdk.component.utils.C2521e;
import com.bytedance.sdk.component.utils.C2538v;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.C2922h;
import com.bytedance.sdk.openadsdk.core.C2924j;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.core.C3008v;
import com.bytedance.sdk.openadsdk.core.p245f.C2896a;
import com.bytedance.sdk.openadsdk.multipro.aidl.BinderPoolService;
import com.bytedance.sdk.openadsdk.p258e.C3063d;
import com.bytedance.sdk.openadsdk.p264j.p265a.C3094c;
import com.bytedance.sdk.openadsdk.p268k.C3105c;
import com.bytedance.sdk.openadsdk.utils.C3164ac;
import com.bytedance.sdk.openadsdk.utils.C3186u;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.com.bytedance.overseas.sdk.p281b.C3196a;
import com.ironsource.environment.globaldata.C6894a;
import com.ironsource.sdk.constants.C7198a;
import java.io.IOException;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* compiled from: SettingsFetchTask.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.settings.m */
/* loaded from: classes2.dex */
public class C3002m extends AbstractRunnableC2513h {

    /* renamed from: a */
    private final a f11913a;

    /* renamed from: b */
    private final C3001l f11914b;

    /* renamed from: c */
    private final InterfaceC2993d f11915c;

    /* compiled from: SettingsFetchTask.java */
    /* renamed from: com.bytedance.sdk.openadsdk.core.settings.m$a */
    public interface a {
        /* renamed from: a */
        void mo16941a(boolean z);
    }

    public C3002m(a aVar, C3001l c3001l, InterfaceC2993d interfaceC2993d) {
        super("SetF");
        this.f11913a = aVar;
        this.f11914b = c3001l;
        this.f11915c = interfaceC2993d;
    }

    @Override // java.lang.Runnable
    public void run() {
        Log.d("TTAD.SdkSettingsFetch", "Start Try");
        int m13548a = C2538v.m13548a(C2985o.m16723a(), 0L);
        if (m13548a == 0) {
            Log.d("TTAD.SdkSettingsFetch", "No net");
            this.f11913a.mo16941a(false);
            return;
        }
        final C3094c c3094c = new C3094c();
        JSONObject m16935a = m16935a(m13548a);
        C2487d m13206b = C3105c.m17819a().m17824b().m13206b();
        try {
            String m17700a = C3063d.m17700a(m13206b, C3164ac.m18301d("/api/ad/union/mediation/settings/"));
            m13206b.m13248a(m17700a);
            m13206b.m13251b("User-Agent", C3164ac.m18295c());
            c3094c.m17778a(m17700a);
        } catch (Exception unused) {
        }
        String jSONObject = m16939b(m16935a).toString();
        if (C2985o.m16727d().mo16853U() && C3008v.m17001a().mo17000g() == 1) {
            C3164ac.m18282a("Pangle_Debug_Mode", jSONObject, C2985o.m16723a());
        }
        m13206b.m13262a(jSONObject, C2985o.m16727d().mo16910q());
        c3094c.m17777a(m13206b.m13265c()).m17780a();
        m13206b.m13261a(new AbstractC2482a() { // from class: com.bytedance.sdk.openadsdk.core.settings.m.1
            @Override // com.bytedance.sdk.component.p206f.p207a.AbstractC2482a
            /* renamed from: a */
            public void mo13211a(AbstractC2486c abstractC2486c, C2483b c2483b) {
                JSONObject jSONObject2;
                int optInt;
                int m13221a = c2483b.m13221a();
                String m13227d = c2483b.m13227d();
                if (C2985o.m16727d().mo16853U() && C3008v.m17001a().mo17000g() == 1) {
                    C3164ac.m18282a("Pangle_Debug_Mode", m13227d, C2985o.m16723a());
                }
                if (c2483b.m13229f() && !TextUtils.isEmpty(m13227d)) {
                    c3094c.m17783c(m13227d).m17776a(m13221a).m17779a(true).m17784c();
                    String str = null;
                    try {
                        jSONObject2 = new JSONObject(m13227d);
                    } catch (JSONException unused2) {
                        jSONObject2 = null;
                    }
                    if (jSONObject2 != null && (optInt = jSONObject2.optInt("cypher", -1)) != -1) {
                        if (optInt == 3) {
                            str = C2517a.m13429c(jSONObject2.optString("message"));
                            if (!TextUtils.isEmpty(str)) {
                                try {
                                    jSONObject2 = new JSONObject(str);
                                } catch (Throwable unused3) {
                                }
                            }
                        }
                        try {
                            C3002m.this.m16937a(str, c2483b.m13226c());
                        } catch (Throwable unused4) {
                        }
                        try {
                            C3002m.this.m16940a(jSONObject2);
                            C2985o.m16727d().mo16864a(System.currentTimeMillis());
                        } catch (Throwable unused5) {
                        }
                        C3002m.this.f11913a.mo16941a(true);
                        C2896a.m15664a();
                        return;
                    }
                }
                c3094c.m17783c(m13227d).m17776a(m13221a).m17785d(c2483b.m13225b()).m17779a(c2483b.m13229f()).m17784c();
                C3002m.this.f11913a.mo16941a(false);
            }

            @Override // com.bytedance.sdk.component.p206f.p207a.AbstractC2482a
            /* renamed from: a */
            public void mo13212a(AbstractC2486c abstractC2486c, IOException iOException) {
                c3094c.m17785d(iOException != null ? iOException.getMessage() : null).m17779a(false).m17784c();
                C3002m.this.f11913a.mo16941a(false);
                C2896a.m15664a();
            }
        });
        DeviceUtils.m18219j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m16937a(String str, Map<String, String> map) {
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
                String m10683a = C1934b.m10683a(str + parseInt + parseLong);
                if (m10683a != null) {
                    if (m10683a.equalsIgnoreCase(str2)) {
                        i2 = parseInt;
                    }
                }
            }
        } catch (Throwable unused) {
        }
        C3000k.m16931a(i2);
    }

    /* renamed from: a */
    private JSONObject m16935a(int i2) {
        JSONObject jSONObject = new JSONObject();
        try {
            InterfaceC2994e m16727d = C2985o.m16727d();
            jSONObject.put("model", Build.MODEL);
            jSONObject.put("device_city", C3164ac.m18334o());
            if (m16727d.mo16833A(C6894a.f14692v0)) {
                jSONObject.put(C6894a.f14692v0, C3196a.m18517a().m18519b());
            }
            jSONObject.put("gdpr", C2922h.m15900b().m15932h());
            jSONObject.put("coppa", C2922h.m15900b().m15931g());
            jSONObject.put("ccpa", C2922h.m15900b().m15944t());
            if (m16727d.mo16833A("mcc")) {
                jSONObject.put("mcc", C3186u.m18483b());
            }
            Context m16723a = C2985o.m16723a();
            jSONObject.put("conn_type", C3164ac.m18311g(i2));
            int i3 = 1;
            jSONObject.put("os", 1);
            jSONObject.put("oversea_version_type", 1);
            jSONObject.put("os_version", Build.VERSION.RELEASE);
            jSONObject.put("sdk_version", BuildConfig.VERSION_NAME);
            jSONObject.put(IjkMediaMeta.IJKM_KEY_LANGUAGE, C2924j.m15948a());
            jSONObject.put("time_zone", C3164ac.m18337r());
            jSONObject.put("package_name", C3164ac.m18304e());
            if (!C3164ac.m18285a()) {
                i3 = 2;
            }
            jSONObject.put(C7198a.h.f17569L, i3);
            jSONObject.put("app_version", C3164ac.m18312g());
            jSONObject.put("vendor", Build.MANUFACTURER);
            jSONObject.put("uuid", C2924j.m15953c(m16723a));
            String m15923d = C2922h.m15900b().m15923d();
            if (m15923d != null) {
                jSONObject.put("app_id", m15923d);
            }
            long currentTimeMillis = System.currentTimeMillis() / 1000;
            jSONObject.put("ts", currentTimeMillis);
            jSONObject.put("req_sign", C2521e.m13443a(m15923d != null ? m15923d.concat(String.valueOf(currentTimeMillis)).concat(BuildConfig.VERSION_NAME) : ""));
            jSONObject.put("tcstring", C3004o.m16972c(m16723a));
            jSONObject.put("tcf_gdpr", C3004o.m16968b(m16723a));
            jSONObject.put("lmt", DeviceUtils.m18199b());
            jSONObject.put("locale_language", DeviceUtils.m18205c());
            jSONObject.put("channel", C7198a.h.f17583Z);
            JSONObject mo16885e = m16727d.mo16885e();
            if (mo16885e != null) {
                jSONObject.put("digest", mo16885e);
            }
            jSONObject.put("data_time", m16727d.mo16887f());
            jSONObject.put("app_set_id_scope", C2992c.m16817b());
            jSONObject.put("app_set_id", C2992c.m16819c());
            jSONObject.put("installed_source", C2992c.m16820d());
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    /* renamed from: b */
    private JSONObject m16939b(JSONObject jSONObject) {
        return C2517a.m13426a(jSONObject);
    }

    /* renamed from: a */
    public boolean m16940a(JSONObject jSONObject) {
        this.f11914b.mo16821a(jSONObject);
        this.f11915c.mo16821a(jSONObject);
        return this.f11914b.f11911c;
    }

    /* renamed from: a */
    public static boolean m16938a() {
        return BinderPoolService.f12908a;
    }
}

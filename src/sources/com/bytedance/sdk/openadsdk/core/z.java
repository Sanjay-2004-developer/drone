package com.bytedance.sdk.openadsdk.core;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.b;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity;
import com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity;
import com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity;
import com.bytedance.sdk.openadsdk.api.PangleAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.multipro.b.a;
import com.bytedance.sdk.openadsdk.utils.ac;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: WebHelper.java */
/* loaded from: classes2.dex */
public class z {

    /* renamed from: a, reason: collision with root package name */
    private static boolean f7194a = false;

    public static void a(boolean z) {
        f7194a = z;
    }

    public static boolean a(Context context, com.bytedance.sdk.openadsdk.core.model.q qVar, int i2, PAGNativeAd pAGNativeAd, PangleAd pangleAd, String str, com.com.bytedance.overseas.sdk.a.c cVar, boolean z, int i3) {
        String a2;
        if (context == null || qVar == null || i2 == -1) {
            com.bytedance.sdk.openadsdk.b.c.a(qVar, str, 0, 1, false);
            return false;
        }
        com.bytedance.sdk.openadsdk.core.model.j ab = qVar.ab();
        HashMap hashMap = new HashMap();
        if (qVar.be() == 0) {
            hashMap.put("dpl_probability_jump", Boolean.valueOf(i3 >= 11));
        }
        if (i3 != 0 && qVar.at()) {
            hashMap.put("dsp_click_type", Integer.valueOf(i3));
        }
        if (ab != null && !TextUtils.isEmpty(ab.a())) {
            if (a(context, qVar, i2, str, z, hashMap)) {
                com.bytedance.sdk.openadsdk.b.c.a(qVar, str, 0, 2, false);
                return true;
            }
            if (ab.c() != 2 || qVar.ad() == 5 || qVar.ad() == 15) {
                if (ab.c() == 1 && !TextUtils.isEmpty(ab.b())) {
                    a2 = ab.b();
                } else {
                    a2 = a(qVar);
                }
            } else {
                if (cVar != null) {
                    if (!cVar.a()) {
                        if (cVar.e()) {
                            com.bytedance.sdk.openadsdk.b.c.a(qVar, str, "open_fallback_url", hashMap);
                            com.bytedance.sdk.openadsdk.b.c.a(qVar, str, 0, 3, false);
                            return true;
                        }
                        com.bytedance.sdk.openadsdk.b.c.a(qVar, str, "open_fallback_url", hashMap);
                        com.bytedance.sdk.openadsdk.b.c.a(qVar, str, 0, 3, false);
                        return false;
                    }
                    com.bytedance.sdk.openadsdk.b.c.a(qVar, str, "open_fallback_url", hashMap);
                    com.bytedance.sdk.openadsdk.b.c.a(qVar, str, 0, 3, false);
                    return true;
                }
                a2 = null;
            }
            com.bytedance.sdk.openadsdk.b.c.a(qVar, str, "open_fallback_url", hashMap);
        } else {
            a2 = a(qVar);
        }
        String str2 = a2;
        if (qVar.be() == 0 && !TextUtils.isEmpty(str2) && str2.contains("play.google.com/store")) {
            String substring = str2.substring(str2.indexOf("?id=") + 4);
            com.bytedance.sdk.openadsdk.b.c.a(qVar, str, 0, 4, false);
            return com.com.bytedance.overseas.sdk.a.b.a(context, str2, substring, str, qVar);
        }
        return a(context, qVar, i2, pAGNativeAd, pangleAd, str, z, str2);
    }

    private static String a(com.bytedance.sdk.openadsdk.core.model.q qVar) {
        if (!qVar.at() || qVar.au() == null) {
            return qVar.P();
        }
        return qVar.au().i();
    }

    public static boolean a(Context context, com.bytedance.sdk.openadsdk.core.model.q qVar, int i2, String str, boolean z, Map<String, Object> map) {
        if (qVar == null) {
            return false;
        }
        com.bytedance.sdk.openadsdk.core.model.j ab = qVar.ab();
        if (ab == null || TextUtils.isEmpty(ab.a())) {
            d.a(qVar, str, ab == null ? -1 : -2, ab != null ? ab.d() : null);
            return false;
        }
        Map<String, Object> hashMap = map == null ? new HashMap<>() : map;
        String a2 = ab.a();
        Uri parse = Uri.parse(a2);
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(parse);
        if (ac.h(context)) {
            ac.b a3 = ac.a(context, intent);
            if (a3.f7682b > 0) {
                if (o.d().h()) {
                    ac.a(qVar, str);
                }
                ComponentName resolveActivity = intent.resolveActivity(context.getPackageManager());
                if (!(context instanceof Activity)) {
                    intent.addFlags(268435456);
                }
                hashMap.put("can_query_install", 1);
                if (resolveActivity != null) {
                    hashMap.put("resolved_activity", resolveActivity.getPackageName() + "/" + resolveActivity.getClassName());
                }
                hashMap.put("matched_count", Integer.valueOf(a3.f7682b));
                hashMap.put("url", a2);
                if (a3.f7681a != null) {
                    hashMap.put("target_component", a3.f7681a.getPackageName() + "/" + a3.f7681a.getClassName());
                    intent.setComponent(a3.f7681a);
                }
                com.bytedance.sdk.openadsdk.b.c.a(qVar, str, "open_url_app", hashMap);
                try {
                    context.startActivity(intent);
                    com.bytedance.sdk.openadsdk.b.l.a().a(hashMap).a(qVar, str);
                    com.bytedance.sdk.openadsdk.b.c.a("dp_start_act_success", qVar, str, hashMap);
                    return true;
                } catch (Exception e2) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("exception", e2.getMessage());
                        jSONObject.put("intent", intent.toString());
                        jSONObject.put("can_query_install", 1);
                    } catch (Exception unused) {
                    }
                    d.a(qVar, str, -4, jSONObject);
                    if (!o.d().h()) {
                        a(context, qVar.P(), qVar, i2, str, z);
                        com.bytedance.sdk.component.utils.l.c("WebHelper", "openDetailPage() -> context.startActivity(intent) fail :", e2);
                    }
                    return false;
                }
            }
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("intent", intent.toString());
                jSONObject2.put("can_query_install", 1);
            } catch (Exception unused2) {
            }
            d.a(qVar, str, -3, jSONObject2);
        } else {
            try {
                if (o.d().h()) {
                    ac.a(qVar, str);
                }
                if (!(context instanceof Activity)) {
                    intent.addFlags(268435456);
                }
                hashMap.put("can_query_install", 0);
                com.bytedance.sdk.openadsdk.b.c.a(qVar, str, "open_url_app", hashMap);
                context.startActivity(intent);
                com.bytedance.sdk.openadsdk.b.l.a().a(hashMap).a(qVar, str);
                return true;
            } catch (Throwable unused3) {
            }
        }
        return false;
    }

    public static boolean a(Context context, final com.bytedance.sdk.openadsdk.core.model.q qVar, int i2, PAGNativeAd pAGNativeAd, PangleAd pangleAd, final String str, boolean z, String str2) {
        if (!TextUtils.isEmpty(str2) || com.bytedance.sdk.openadsdk.core.model.t.b(qVar)) {
            if (qVar.M() == 2) {
                if (!com.bytedance.sdk.component.utils.o.a(str2)) {
                    com.bytedance.sdk.openadsdk.b.c.a(qVar, str, 0, 5, false);
                    return false;
                }
                Intent intent = new Intent("android.intent.action.VIEW");
                try {
                    intent.setData(Uri.parse(str2));
                    if (!(context instanceof Activity)) {
                        intent.addFlags(268435456);
                    }
                    final int b2 = ac.b(o.a(), intent);
                    com.bytedance.sdk.component.utils.b.a(context, intent, new b.a() { // from class: com.bytedance.sdk.openadsdk.core.z.1
                        @Override // com.bytedance.sdk.component.utils.b.a
                        public void a() {
                            com.bytedance.sdk.openadsdk.b.c.a(com.bytedance.sdk.openadsdk.core.model.q.this, str, b2, 0, true);
                        }

                        @Override // com.bytedance.sdk.component.utils.b.a
                        public void a(Throwable th) {
                            com.bytedance.sdk.openadsdk.b.c.a(com.bytedance.sdk.openadsdk.core.model.q.this, str, b2, 6, false, th.toString());
                        }
                    });
                    return true;
                } catch (Exception e2) {
                    com.bytedance.sdk.openadsdk.b.c.a(qVar, str, 0, 6, false, e2.toString());
                    return false;
                }
            }
            com.bytedance.sdk.component.utils.b.a(context, a(context, str2, qVar, i2, pAGNativeAd, pangleAd, str, z), null);
            f7194a = false;
            return true;
        }
        com.bytedance.sdk.openadsdk.b.c.a(qVar, str, 0, 5, false);
        return false;
    }

    public static boolean a(Context context, String str, com.bytedance.sdk.openadsdk.core.model.q qVar, int i2, String str2, boolean z) {
        try {
            context.startActivity(a(context, str, qVar, i2, (PAGNativeAd) null, (PangleAd) null, str2, z));
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean b(Context context, String str, com.bytedance.sdk.openadsdk.core.model.q qVar, int i2, String str2, boolean z) {
        try {
            context.startActivity(a(context, str, qVar, i2, (PAGNativeAd) null, (PangleAd) null, str2, z, true));
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    private static Intent a(Context context, String str, com.bytedance.sdk.openadsdk.core.model.q qVar, int i2, PAGNativeAd pAGNativeAd, PangleAd pangleAd, String str2, boolean z) {
        return a(context, str, qVar, i2, pAGNativeAd, pangleAd, str2, z, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static Intent a(Context context, String str, com.bytedance.sdk.openadsdk.core.model.q qVar, int i2, PAGNativeAd pAGNativeAd, PangleAd pangleAd, String str2, boolean z, boolean z2) {
        Intent intent;
        if (!z2 && com.bytedance.sdk.openadsdk.core.model.t.b(qVar) && (pAGNativeAd != 0 || pangleAd != null)) {
            intent = new Intent(context, (Class<?>) TTPlayableLandingPageActivity.class);
            intent.putExtra("ad_pending_download", a(qVar, z));
            String e2 = com.bytedance.sdk.openadsdk.core.model.t.e(qVar);
            if (!TextUtils.isEmpty(e2)) {
                if (e2.contains("?")) {
                    str = e2 + "&orientation=portrait";
                } else {
                    str = e2 + "?orientation=portrait";
                }
            }
        } else {
            intent = (z2 || qVar.M() != 3 || !(qVar.o() == 2 || (qVar.o() == 1 && f7194a)) || qVar.bn()) ? new Intent(context, (Class<?>) TTLandingPageActivity.class) : new Intent(context, (Class<?>) TTVideoLandingPageLink2Activity.class);
        }
        intent.putExtra("url", str);
        intent.putExtra("gecko_id", qVar.af());
        intent.putExtra("web_title", qVar.V());
        intent.putExtra("sdk_version", BuildConfig.VERSION_CODE);
        intent.putExtra("adid", qVar.Y());
        intent.putExtra("log_extra", qVar.ac());
        com.bytedance.sdk.openadsdk.multipro.b.a aVar = null;
        intent.putExtra(CampaignEx.JSON_KEY_ICON_URL, qVar.N() == null ? null : qVar.N().a());
        intent.putExtra("event_tag", str2);
        intent.putExtra("source", i2);
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        if (com.bytedance.sdk.openadsdk.multipro.b.c()) {
            intent.putExtra(TTAdConstant.MULTI_PROCESS_MATERIALMETA, qVar.ao().toString());
        } else {
            s.a().f();
            s.a().a(qVar);
        }
        if (qVar.ad() == 5 || qVar.ad() == 15 || qVar.ad() == 50) {
            if (pAGNativeAd != 0) {
                if (pAGNativeAd instanceof a.InterfaceC0153a) {
                    aVar = ((a.InterfaceC0153a) pAGNativeAd).g();
                } else if (pAGNativeAd instanceof com.bytedance.sdk.openadsdk.apiImpl.feed.feedexpress.a) {
                    aVar = ((com.bytedance.sdk.openadsdk.apiImpl.feed.feedexpress.a) pAGNativeAd).b();
                }
                if (aVar != null) {
                    intent.putExtra(TTAdConstant.MULTI_PROCESS_DATA, aVar.a().toString());
                }
            }
            if ((pangleAd instanceof com.bytedance.sdk.openadsdk.core.bannerexpress.c) && (aVar = ((com.bytedance.sdk.openadsdk.core.bannerexpress.c) pangleAd).c()) != null) {
                intent.putExtra(TTAdConstant.MULTI_PROCESS_DATA, aVar.a().toString());
            }
            if (aVar != null) {
                intent.putExtra("video_is_auto_play", aVar.f7596d);
                if (com.bytedance.sdk.component.utils.l.d()) {
                    com.bytedance.sdk.component.utils.l.c("videoDataModel", "videoDataModel=" + aVar.a().toString());
                }
            }
        }
        return intent;
    }

    private static boolean a(com.bytedance.sdk.openadsdk.core.model.q qVar, boolean z) {
        if (z && qVar != null && qVar.M() == 4) {
            return com.bytedance.sdk.openadsdk.core.model.t.b(qVar);
        }
        return false;
    }
}

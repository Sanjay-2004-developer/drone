package com.bytedance.sdk.openadsdk.core;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.C2518b;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.component.utils.C2531o;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity;
import com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity;
import com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity;
import com.bytedance.sdk.openadsdk.api.PangleAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.apiImpl.feed.feedexpress.C2682a;
import com.bytedance.sdk.openadsdk.core.bannerexpress.C2882c;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.core.model.C2937j;
import com.bytedance.sdk.openadsdk.core.model.C2947t;
import com.bytedance.sdk.openadsdk.multipro.C3136b;
import com.bytedance.sdk.openadsdk.multipro.p275b.C3137a;
import com.bytedance.sdk.openadsdk.p221b.C2703c;
import com.bytedance.sdk.openadsdk.p221b.C2734l;
import com.bytedance.sdk.openadsdk.utils.C3164ac;
import com.com.bytedance.overseas.sdk.p280a.C3193b;
import com.com.bytedance.overseas.sdk.p280a.InterfaceC3194c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: WebHelper.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.z */
/* loaded from: classes2.dex */
public class C3048z {

    /* renamed from: a */
    private static boolean f12473a = false;

    /* renamed from: a */
    public static void m17620a(boolean z) {
        f12473a = z;
    }

    /* renamed from: a */
    public static boolean m17621a(Context context, AbstractC2944q abstractC2944q, int i2, PAGNativeAd pAGNativeAd, PangleAd pangleAd, String str, InterfaceC3194c interfaceC3194c, boolean z, int i3) {
        String m17619a;
        if (context == null || abstractC2944q == null || i2 == -1) {
            C2703c.m14209a(abstractC2944q, str, 0, 1, false);
            return false;
        }
        C2937j mo16302ab = abstractC2944q.mo16302ab();
        HashMap hashMap = new HashMap();
        if (abstractC2944q.mo16338be() == 0) {
            hashMap.put("dpl_probability_jump", Boolean.valueOf(i3 >= 11));
        }
        if (i3 != 0 && abstractC2944q.mo16320at()) {
            hashMap.put("dsp_click_type", Integer.valueOf(i3));
        }
        if (mo16302ab != null && !TextUtils.isEmpty(mo16302ab.m16086a())) {
            if (m17623a(context, abstractC2944q, i2, str, z, hashMap)) {
                C2703c.m14209a(abstractC2944q, str, 0, 2, false);
                return true;
            }
            if (mo16302ab.m16091c() != 2 || abstractC2944q.mo16304ad() == 5 || abstractC2944q.mo16304ad() == 15) {
                if (mo16302ab.m16091c() == 1 && !TextUtils.isEmpty(mo16302ab.m16089b())) {
                    m17619a = mo16302ab.m16089b();
                } else {
                    m17619a = m17619a(abstractC2944q);
                }
            } else {
                if (interfaceC3194c != null) {
                    if (!interfaceC3194c.mo18505a()) {
                        if (interfaceC3194c.mo18515e()) {
                            C2703c.m14223a(abstractC2944q, str, "open_fallback_url", hashMap);
                            C2703c.m14209a(abstractC2944q, str, 0, 3, false);
                            return true;
                        }
                        C2703c.m14223a(abstractC2944q, str, "open_fallback_url", hashMap);
                        C2703c.m14209a(abstractC2944q, str, 0, 3, false);
                        return false;
                    }
                    C2703c.m14223a(abstractC2944q, str, "open_fallback_url", hashMap);
                    C2703c.m14209a(abstractC2944q, str, 0, 3, false);
                    return true;
                }
                m17619a = null;
            }
            C2703c.m14223a(abstractC2944q, str, "open_fallback_url", hashMap);
        } else {
            m17619a = m17619a(abstractC2944q);
        }
        String str2 = m17619a;
        if (abstractC2944q.mo16338be() == 0 && !TextUtils.isEmpty(str2) && str2.contains("play.google.com/store")) {
            String substring = str2.substring(str2.indexOf("?id=") + 4);
            C2703c.m14209a(abstractC2944q, str, 0, 4, false);
            return C3193b.m18509a(context, str2, substring, str, abstractC2944q);
        }
        return m17622a(context, abstractC2944q, i2, pAGNativeAd, pangleAd, str, z, str2);
    }

    /* renamed from: a */
    private static String m17619a(AbstractC2944q abstractC2944q) {
        if (!abstractC2944q.mo16320at() || abstractC2944q.mo16321au() == null) {
            return abstractC2944q.mo16241P();
        }
        return abstractC2944q.mo16321au().m15702i();
    }

    /* renamed from: a */
    public static boolean m17623a(Context context, AbstractC2944q abstractC2944q, int i2, String str, boolean z, Map<String, Object> map) {
        if (abstractC2944q == null) {
            return false;
        }
        C2937j mo16302ab = abstractC2944q.mo16302ab();
        if (mo16302ab == null || TextUtils.isEmpty(mo16302ab.m16086a())) {
            C2887d.m15611a(abstractC2944q, str, mo16302ab == null ? -1 : -2, mo16302ab != null ? mo16302ab.m16092d() : null);
            return false;
        }
        Map<String, Object> hashMap = map == null ? new HashMap<>() : map;
        String m16086a = mo16302ab.m16086a();
        Uri parse = Uri.parse(m16086a);
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(parse);
        if (C3164ac.m18318h(context)) {
            C3164ac.b m18273a = C3164ac.m18273a(context, intent);
            if (m18273a.f13050b > 0) {
                if (C2985o.m16727d().mo16891h()) {
                    C3164ac.m18281a(abstractC2944q, str);
                }
                ComponentName resolveActivity = intent.resolveActivity(context.getPackageManager());
                if (!(context instanceof Activity)) {
                    intent.addFlags(268435456);
                }
                hashMap.put("can_query_install", 1);
                if (resolveActivity != null) {
                    hashMap.put("resolved_activity", resolveActivity.getPackageName() + "/" + resolveActivity.getClassName());
                }
                hashMap.put("matched_count", Integer.valueOf(m18273a.f13050b));
                hashMap.put("url", m16086a);
                if (m18273a.f13049a != null) {
                    hashMap.put("target_component", m18273a.f13049a.getPackageName() + "/" + m18273a.f13049a.getClassName());
                    intent.setComponent(m18273a.f13049a);
                }
                C2703c.m14223a(abstractC2944q, str, "open_url_app", hashMap);
                try {
                    context.startActivity(intent);
                    C2734l.m14419a().m14424a(hashMap).m14425a(abstractC2944q, str);
                    C2703c.m14232a("dp_start_act_success", abstractC2944q, str, hashMap);
                    return true;
                } catch (Exception e2) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("exception", e2.getMessage());
                        jSONObject.put("intent", intent.toString());
                        jSONObject.put("can_query_install", 1);
                    } catch (Exception unused) {
                    }
                    C2887d.m15611a(abstractC2944q, str, -4, jSONObject);
                    if (!C2985o.m16727d().mo16891h()) {
                        m17624a(context, abstractC2944q.mo16241P(), abstractC2944q, i2, str, z);
                        C2528l.m13483c("WebHelper", "openDetailPage() -> context.startActivity(intent) fail :", e2);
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
            C2887d.m15611a(abstractC2944q, str, -3, jSONObject2);
        } else {
            try {
                if (C2985o.m16727d().mo16891h()) {
                    C3164ac.m18281a(abstractC2944q, str);
                }
                if (!(context instanceof Activity)) {
                    intent.addFlags(268435456);
                }
                hashMap.put("can_query_install", 0);
                C2703c.m14223a(abstractC2944q, str, "open_url_app", hashMap);
                context.startActivity(intent);
                C2734l.m14419a().m14424a(hashMap).m14425a(abstractC2944q, str);
                return true;
            } catch (Throwable unused3) {
            }
        }
        return false;
    }

    /* renamed from: a */
    public static boolean m17622a(Context context, final AbstractC2944q abstractC2944q, int i2, PAGNativeAd pAGNativeAd, PangleAd pangleAd, final String str, boolean z, String str2) {
        if (!TextUtils.isEmpty(str2) || C2947t.m16460b(abstractC2944q)) {
            if (abstractC2944q.mo16238M() == 2) {
                if (!C2531o.m13507a(str2)) {
                    C2703c.m14209a(abstractC2944q, str, 0, 5, false);
                    return false;
                }
                Intent intent = new Intent("android.intent.action.VIEW");
                try {
                    intent.setData(Uri.parse(str2));
                    if (!(context instanceof Activity)) {
                        intent.addFlags(268435456);
                    }
                    final int m18287b = C3164ac.m18287b(C2985o.m16723a(), intent);
                    C2518b.m13432a(context, intent, new C2518b.a() { // from class: com.bytedance.sdk.openadsdk.core.z.1
                        @Override // com.bytedance.sdk.component.utils.C2518b.a
                        /* renamed from: a */
                        public void mo13433a() {
                            C2703c.m14209a(AbstractC2944q.this, str, m18287b, 0, true);
                        }

                        @Override // com.bytedance.sdk.component.utils.C2518b.a
                        /* renamed from: a */
                        public void mo13434a(Throwable th) {
                            C2703c.m14210a(AbstractC2944q.this, str, m18287b, 6, false, th.toString());
                        }
                    });
                    return true;
                } catch (Exception e2) {
                    C2703c.m14210a(abstractC2944q, str, 0, 6, false, e2.toString());
                    return false;
                }
            }
            C2518b.m13432a(context, m17617a(context, str2, abstractC2944q, i2, pAGNativeAd, pangleAd, str, z), null);
            f12473a = false;
            return true;
        }
        C2703c.m14209a(abstractC2944q, str, 0, 5, false);
        return false;
    }

    /* renamed from: a */
    public static boolean m17624a(Context context, String str, AbstractC2944q abstractC2944q, int i2, String str2, boolean z) {
        try {
            context.startActivity(m17617a(context, str, abstractC2944q, i2, (PAGNativeAd) null, (PangleAd) null, str2, z));
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: b */
    public static boolean m17626b(Context context, String str, AbstractC2944q abstractC2944q, int i2, String str2, boolean z) {
        try {
            context.startActivity(m17618a(context, str, abstractC2944q, i2, (PAGNativeAd) null, (PangleAd) null, str2, z, true));
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: a */
    private static Intent m17617a(Context context, String str, AbstractC2944q abstractC2944q, int i2, PAGNativeAd pAGNativeAd, PangleAd pangleAd, String str2, boolean z) {
        return m17618a(context, str, abstractC2944q, i2, pAGNativeAd, pangleAd, str2, z, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    private static Intent m17618a(Context context, String str, AbstractC2944q abstractC2944q, int i2, PAGNativeAd pAGNativeAd, PangleAd pangleAd, String str2, boolean z, boolean z2) {
        Intent intent;
        if (!z2 && C2947t.m16460b(abstractC2944q) && (pAGNativeAd != 0 || pangleAd != null)) {
            intent = new Intent(context, (Class<?>) TTPlayableLandingPageActivity.class);
            intent.putExtra("ad_pending_download", m17625a(abstractC2944q, z));
            String m16463e = C2947t.m16463e(abstractC2944q);
            if (!TextUtils.isEmpty(m16463e)) {
                if (m16463e.contains("?")) {
                    str = m16463e + "&orientation=portrait";
                } else {
                    str = m16463e + "?orientation=portrait";
                }
            }
        } else {
            intent = (z2 || abstractC2944q.mo16238M() != 3 || !(abstractC2944q.mo16398o() == 2 || (abstractC2944q.mo16398o() == 1 && f12473a)) || abstractC2944q.mo16347bn()) ? new Intent(context, (Class<?>) TTLandingPageActivity.class) : new Intent(context, (Class<?>) TTVideoLandingPageLink2Activity.class);
        }
        intent.putExtra("url", str);
        intent.putExtra("gecko_id", abstractC2944q.mo16306af());
        intent.putExtra("web_title", abstractC2944q.mo16247V());
        intent.putExtra("sdk_version", BuildConfig.VERSION_CODE);
        intent.putExtra("adid", abstractC2944q.mo16250Y());
        intent.putExtra("log_extra", abstractC2944q.mo16303ac());
        C3137a c3137a = null;
        intent.putExtra(CampaignEx.JSON_KEY_ICON_URL, abstractC2944q.mo16239N() == null ? null : abstractC2944q.mo16239N().m16133a());
        intent.putExtra("event_tag", str2);
        intent.putExtra("source", i2);
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        if (C3136b.m18071c()) {
            intent.putExtra(TTAdConstant.MULTI_PROCESS_MATERIALMETA, abstractC2944q.mo16315ao().toString());
        } else {
            C2989s.m16792a().m16802f();
            C2989s.m16792a().m16797a(abstractC2944q);
        }
        if (abstractC2944q.mo16304ad() == 5 || abstractC2944q.mo16304ad() == 15 || abstractC2944q.mo16304ad() == 50) {
            if (pAGNativeAd != 0) {
                if (pAGNativeAd instanceof C3137a.a) {
                    c3137a = ((C3137a.a) pAGNativeAd).mo14077g();
                } else if (pAGNativeAd instanceof C2682a) {
                    c3137a = ((C2682a) pAGNativeAd).m14090b();
                }
                if (c3137a != null) {
                    intent.putExtra(TTAdConstant.MULTI_PROCESS_DATA, c3137a.m18075a().toString());
                }
            }
            if ((pangleAd instanceof C2882c) && (c3137a = ((C2882c) pangleAd).m15593c()) != null) {
                intent.putExtra(TTAdConstant.MULTI_PROCESS_DATA, c3137a.m18075a().toString());
            }
            if (c3137a != null) {
                intent.putExtra("video_is_auto_play", c3137a.f12964d);
                if (C2528l.m13488d()) {
                    C2528l.m13482c("videoDataModel", "videoDataModel=" + c3137a.m18075a().toString());
                }
            }
        }
        return intent;
    }

    /* renamed from: a */
    private static boolean m17625a(AbstractC2944q abstractC2944q, boolean z) {
        if (z && abstractC2944q != null && abstractC2944q.mo16238M() == 4) {
            return C2947t.m16460b(abstractC2944q);
        }
        return false;
    }
}

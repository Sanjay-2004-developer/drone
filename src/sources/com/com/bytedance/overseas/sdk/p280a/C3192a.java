package com.com.bytedance.overseas.sdk.p280a;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.C2887d;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.p221b.C2703c;
import com.bytedance.sdk.openadsdk.p221b.C2734l;
import com.bytedance.sdk.openadsdk.utils.C3164ac;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: AndroidRGPDownLoader.java */
/* renamed from: com.com.bytedance.overseas.sdk.a.a */
/* loaded from: classes2.dex */
public class C3192a extends C3193b {
    public C3192a(Context context, AbstractC2944q abstractC2944q, String str) {
        super(context, abstractC2944q, str);
    }

    @Override // com.com.bytedance.overseas.sdk.p280a.C3193b, com.com.bytedance.overseas.sdk.p280a.InterfaceC3194c
    /* renamed from: a */
    public boolean mo18505a() {
        HashMap hashMap;
        if (this.f13246a == null) {
            return false;
        }
        if (this.f13247b == null || this.f13247b.mo16338be() != 0) {
            hashMap = null;
        } else {
            hashMap = new HashMap();
            hashMap.put("dpl_probability_jump", Boolean.valueOf(this.f13251g >= 11));
        }
        return m18503a(this.f13247b, this.f13246a.m16019c(), m18513c(), this.f13248c, hashMap);
    }

    /* renamed from: a */
    public static boolean m18503a(AbstractC2944q abstractC2944q, String str, Context context, String str2, Map<String, Object> map) {
        Intent m18272a;
        if (abstractC2944q != null && abstractC2944q.mo16316ap() == 0) {
            return false;
        }
        try {
            if (TextUtils.isEmpty(str) || (m18272a = C3164ac.m18272a(context, str)) == null) {
                return false;
            }
            m18272a.putExtra("START_ONLY_FOR_ANDROID", true);
            if (!(context instanceof Activity)) {
                m18272a.addFlags(268435456);
            }
            context.startActivity(m18272a);
            if (map == null) {
                map = new HashMap<>();
            }
            m18502a(abstractC2944q, map);
            C2703c.m14223a(abstractC2944q, str2, "click_open", map);
            return true;
        } catch (Throwable unused) {
        }
        return false;
    }

    /* renamed from: a */
    private static void m18502a(AbstractC2944q abstractC2944q, Map<String, Object> map) {
        if (map == null) {
            return;
        }
        if (abstractC2944q != null && abstractC2944q.mo16338be() == 0) {
            map.put("auto_click", Boolean.valueOf((abstractC2944q == null || abstractC2944q.mo16361c()) ? false : true));
        }
        map.put("can_query_install", 0);
    }

    @Override // com.com.bytedance.overseas.sdk.p280a.C3193b
    /* renamed from: b */
    public boolean mo18506b() {
        C2887d.m15611a(this.f13247b, this.f13248c, 1, null);
        if (this.f13247b.mo16302ab() != null) {
            HashMap hashMap = new HashMap();
            if (this.f13247b != null && this.f13247b.mo16338be() == 0) {
                hashMap.put("dpl_probability_jump", Boolean.valueOf(this.f13251g >= 11));
            }
            if (m18504a(this.f13247b.mo16302ab().m16086a(), m18513c(), this.f13248c, this.f13247b, hashMap)) {
                return true;
            }
            if (!this.f13249d || this.f13250f.get()) {
                this.f13249d = true;
                m18502a(this.f13247b, hashMap);
                C2703c.m14223a(this.f13247b, this.f13248c, "open_fallback_url", hashMap);
            }
        } else {
            C2887d.m15611a(this.f13247b, this.f13248c, -1, null);
        }
        return false;
    }

    /* renamed from: a */
    public static boolean m18504a(String str, Context context, String str2, AbstractC2944q abstractC2944q, Map<String, Object> map) {
        Intent intent = null;
        try {
        } catch (Throwable th) {
            th = th;
        }
        if (!TextUtils.isEmpty(str)) {
            Uri parse = Uri.parse(str);
            Intent intent2 = new Intent("android.intent.action.VIEW");
            try {
                intent2.setData(parse);
                if (!(context instanceof Activity)) {
                    intent2.addFlags(268435456);
                }
                if (map == null) {
                    map = new HashMap<>();
                }
                m18502a(abstractC2944q, map);
                map.put("url", str);
                C2703c.m14223a(abstractC2944q, str2, "open_url_app", map);
                context.startActivity(intent2);
                C2734l.m14419a().m14424a(map).m14425a(abstractC2944q, str2);
                C2703c.m14232a("dp_start_act_success", abstractC2944q, str2, map);
                return true;
            } catch (Throwable th2) {
                th = th2;
                intent = intent2;
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("exception", th.getMessage());
                    if (intent != null) {
                        jSONObject.put("intent", intent.toString());
                    }
                    jSONObject.put("can_query_install", 0);
                } catch (Exception unused) {
                }
                C2887d.m15611a(abstractC2944q, str2, -4, jSONObject);
                return false;
            }
        }
        C2887d.m15611a(abstractC2944q, str2, -2, null);
        return false;
    }
}

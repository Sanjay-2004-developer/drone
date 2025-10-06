package com.com.bytedance.overseas.sdk.a;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.b.l;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.utils.ac;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: AndroidRGPDownLoader.java */
/* loaded from: classes2.dex */
public class a extends b {
    public a(Context context, q qVar, String str) {
        super(context, qVar, str);
    }

    @Override // com.com.bytedance.overseas.sdk.a.b, com.com.bytedance.overseas.sdk.a.c
    public boolean a() {
        HashMap hashMap;
        if (this.f7767a == null) {
            return false;
        }
        if (this.f7768b == null || this.f7768b.be() != 0) {
            hashMap = null;
        } else {
            hashMap = new HashMap();
            hashMap.put("dpl_probability_jump", Boolean.valueOf(this.f7772g >= 11));
        }
        return a(this.f7768b, this.f7767a.c(), c(), this.f7769c, hashMap);
    }

    public static boolean a(q qVar, String str, Context context, String str2, Map<String, Object> map) {
        Intent a2;
        if (qVar != null && qVar.ap() == 0) {
            return false;
        }
        try {
            if (TextUtils.isEmpty(str) || (a2 = ac.a(context, str)) == null) {
                return false;
            }
            a2.putExtra("START_ONLY_FOR_ANDROID", true);
            if (!(context instanceof Activity)) {
                a2.addFlags(268435456);
            }
            context.startActivity(a2);
            if (map == null) {
                map = new HashMap<>();
            }
            a(qVar, map);
            com.bytedance.sdk.openadsdk.b.c.a(qVar, str2, "click_open", map);
            return true;
        } catch (Throwable unused) {
        }
        return false;
    }

    private static void a(q qVar, Map<String, Object> map) {
        if (map == null) {
            return;
        }
        if (qVar != null && qVar.be() == 0) {
            map.put("auto_click", Boolean.valueOf((qVar == null || qVar.c()) ? false : true));
        }
        map.put("can_query_install", 0);
    }

    @Override // com.com.bytedance.overseas.sdk.a.b
    public boolean b() {
        com.bytedance.sdk.openadsdk.core.d.a(this.f7768b, this.f7769c, 1, null);
        if (this.f7768b.ab() != null) {
            HashMap hashMap = new HashMap();
            if (this.f7768b != null && this.f7768b.be() == 0) {
                hashMap.put("dpl_probability_jump", Boolean.valueOf(this.f7772g >= 11));
            }
            if (a(this.f7768b.ab().a(), c(), this.f7769c, this.f7768b, hashMap)) {
                return true;
            }
            if (!this.f7770d || this.f7771f.get()) {
                this.f7770d = true;
                a(this.f7768b, hashMap);
                com.bytedance.sdk.openadsdk.b.c.a(this.f7768b, this.f7769c, "open_fallback_url", hashMap);
            }
        } else {
            com.bytedance.sdk.openadsdk.core.d.a(this.f7768b, this.f7769c, -1, null);
        }
        return false;
    }

    public static boolean a(String str, Context context, String str2, q qVar, Map<String, Object> map) {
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
                a(qVar, map);
                map.put("url", str);
                com.bytedance.sdk.openadsdk.b.c.a(qVar, str2, "open_url_app", map);
                context.startActivity(intent2);
                l.a().a(map).a(qVar, str2);
                com.bytedance.sdk.openadsdk.b.c.a("dp_start_act_success", qVar, str2, map);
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
                com.bytedance.sdk.openadsdk.core.d.a(qVar, str2, -4, jSONObject);
                return false;
            }
        }
        com.bytedance.sdk.openadsdk.core.d.a(qVar, str2, -2, null);
        return false;
    }
}

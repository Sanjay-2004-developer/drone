package com.com.bytedance.overseas.sdk.p280a;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.core.C2887d;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.core.C3048z;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.core.model.C2930c;
import com.bytedance.sdk.openadsdk.p221b.C2703c;
import com.bytedance.sdk.openadsdk.p221b.C2734l;
import com.bytedance.sdk.openadsdk.utils.C3164ac;
import com.ironsource.sdk.constants.C7198a;
import com.mbridge.msdk.MBridgeConstans;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: GPDownLoader.java */
/* renamed from: com.com.bytedance.overseas.sdk.a.b */
/* loaded from: classes2.dex */
public class C3193b implements InterfaceC3194c {

    /* renamed from: e */
    protected static Boolean f13245e;

    /* renamed from: a */
    protected C2930c f13246a;

    /* renamed from: b */
    protected AbstractC2944q f13247b;

    /* renamed from: c */
    protected String f13248c;

    /* renamed from: g */
    protected int f13251g;

    /* renamed from: h */
    private final WeakReference<Context> f13252h;

    /* renamed from: d */
    protected boolean f13249d = false;

    /* renamed from: f */
    protected final AtomicBoolean f13250f = new AtomicBoolean(false);

    /* renamed from: i */
    private boolean f13253i = false;

    public C3193b(Context context, AbstractC2944q abstractC2944q, String str) {
        this.f13252h = new WeakReference<>(context);
        this.f13247b = abstractC2944q;
        this.f13246a = abstractC2944q.mo16301aa();
        this.f13248c = str;
        C2528l.m13479b("GPDownLoader", str, "====tag===" + str);
        if (C2985o.m16723a() == null) {
            C2985o.m16724a(context);
        }
    }

    @Override // com.com.bytedance.overseas.sdk.p280a.InterfaceC3194c
    /* renamed from: a */
    public void mo18511a(boolean z) {
        this.f13253i = z;
    }

    @Override // com.com.bytedance.overseas.sdk.p280a.InterfaceC3194c
    /* renamed from: a */
    public void mo18510a(int i2) {
        this.f13251g = i2;
    }

    /* renamed from: a */
    public boolean m18512a(Context context, String str, String str2) {
        return m18509a(context, str, str2, this.f13248c, this.f13247b);
    }

    /* renamed from: a */
    public static boolean m18509a(Context context, String str, String str2, String str3, AbstractC2944q abstractC2944q) {
        JSONObject jSONObject = new JSONObject();
        try {
            Boolean bool = f13245e;
            jSONObject.put("storeOpenType", (bool == null || !bool.booleanValue()) ? C7198a.h.f17567K : MBridgeConstans.DYNAMIC_VIEW_WX_APP);
        } catch (JSONException e2) {
            C2528l.m13483c("GPDownLoader", "gotoGooglePlayByPackageNameAndUrl json error", e2);
        }
        String replace = (TextUtils.isEmpty(str3) || !str3.contains("_landingpage")) ? str3 : str3.replace("_landingpage", "");
        if (!TextUtils.isEmpty(str)) {
            try {
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
                intent.setFlags(268435456);
                context.startActivity(intent);
                C2528l.m13482c("GPDownLoader", "Goto Google Play");
                C2528l.m13482c("GPDownLoader", "download_url is : ->" + str);
                C2703c.m14240b(abstractC2944q, replace, "store_open", jSONObject);
                C2528l.m13479b("GPDownLoader", replace, jSONObject.toString());
                return true;
            } catch (Throwable unused) {
            }
        }
        if (context != null && str2 != null && !TextUtils.isEmpty(str2)) {
            C2528l.m13482c("GPDownLoader", "gotoGooglePlay :market://details?id=" + str2);
            try {
                Intent intent2 = new Intent("android.intent.action.VIEW");
                Uri parse = Uri.parse("market://details?id=" + str2);
                intent2.setData(parse);
                Iterator<ResolveInfo> it = context.getPackageManager().queryIntentActivities(intent2, 65536).iterator();
                while (it.hasNext()) {
                    if (it.next().activityInfo.packageName.equals("com.android.vending") && context.getPackageManager().getLaunchIntentForPackage("com.android.vending") != null) {
                        Intent intent3 = new Intent("android.intent.action.VIEW");
                        intent3.setData(parse);
                        intent3.setPackage("com.android.vending");
                        if (!(context instanceof Activity)) {
                            intent3.setFlags(268435456);
                        }
                        context.startActivity(intent3);
                        jSONObject.put("storeOpenType", MBridgeConstans.DYNAMIC_VIEW_WX_APP);
                        C2703c.m14240b(abstractC2944q, replace, "store_open", jSONObject);
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                ApmHelper.reportCustomError("gotoGooglePlayByPackageNameAndUrl error", "gotoGooglePlay", th);
            }
        }
        return false;
    }

    /* renamed from: a */
    public static void m18507a(Context context) {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse("market://details"));
        try {
            Iterator<ResolveInfo> it = context.getPackageManager().queryIntentActivities(intent, 65536).iterator();
            while (it.hasNext()) {
                if (it.next().activityInfo.packageName.equals("com.android.vending")) {
                    f13245e = true;
                    return;
                }
            }
        } catch (Throwable unused) {
            f13245e = false;
        }
        f13245e = false;
    }

    /* renamed from: c */
    protected Context m18513c() {
        WeakReference<Context> weakReference = this.f13252h;
        return (weakReference == null || weakReference.get() == null) ? C2985o.m16723a() : this.f13252h.get();
    }

    @Override // com.com.bytedance.overseas.sdk.p280a.InterfaceC3194c
    /* renamed from: d */
    public void mo18514d() {
        if (m18513c() == null) {
            return;
        }
        if (mo18506b()) {
            this.f13250f.set(true);
            this.f13247b.mo16360c(true);
            return;
        }
        if (mo18505a()) {
            this.f13247b.mo16360c(true);
            return;
        }
        if (mo18515e()) {
            this.f13247b.mo16360c(true);
        } else {
            if (this.f13247b.mo16301aa() != null || this.f13247b.mo16241P() == null) {
                return;
            }
            C3048z.m17624a(m18513c(), this.f13247b.mo16241P(), this.f13247b, C3164ac.m18271a(this.f13248c), this.f13248c, true);
            this.f13247b.mo16360c(true);
        }
    }

    /* renamed from: b */
    public boolean mo18506b() {
        C2887d.m15611a(this.f13247b, this.f13248c, 1, null);
        if (this.f13247b.mo16302ab() != null) {
            String m16086a = this.f13247b.mo16302ab().m16086a();
            if (!TextUtils.isEmpty(m16086a)) {
                Uri parse = Uri.parse(m16086a);
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setData(parse);
                C3164ac.b m18273a = C3164ac.m18273a(m18513c(), intent);
                if (m18273a.f13050b > 0) {
                    if (!(m18513c() instanceof Activity)) {
                        intent.addFlags(268435456);
                    }
                    try {
                        Map<String, Object> hashMap = new HashMap<>();
                        m18508a(hashMap);
                        ComponentName resolveActivity = intent.resolveActivity(m18513c().getPackageManager());
                        if (resolveActivity != null) {
                            hashMap.put("resolved_activity", resolveActivity.getPackageName() + "/" + resolveActivity.getClassName());
                        }
                        hashMap.put("matched_count", Integer.valueOf(m18273a.f13050b));
                        hashMap.put("url", m16086a);
                        if (m18273a.f13049a != null) {
                            hashMap.put("target_component", m18273a.f13049a.getPackageName() + "/" + m18273a.f13049a.getClassName());
                            intent.setComponent(m18273a.f13049a);
                        }
                        C2703c.m14223a(this.f13247b, this.f13248c, "open_url_app", hashMap);
                        m18513c().startActivity(intent);
                        C2734l.m14419a().m14424a(hashMap).m14425a(this.f13247b, this.f13248c);
                        C2703c.m14232a("dp_start_act_success", this.f13247b, this.f13248c, hashMap);
                        return true;
                    } catch (Throwable th) {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("exception", th.getMessage());
                            jSONObject.put("intent", intent.toString());
                            jSONObject.put("can_query_install", 1);
                        } catch (Exception unused) {
                        }
                        C2887d.m15611a(this.f13247b, this.f13248c, -4, jSONObject);
                    }
                } else {
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        jSONObject2.put("intent", intent.toString());
                        jSONObject2.put("can_query_install", 1);
                    } catch (Exception unused2) {
                    }
                    C2887d.m15611a(this.f13247b, this.f13248c, -3, jSONObject2);
                }
            } else {
                AbstractC2944q abstractC2944q = this.f13247b;
                C2887d.m15611a(abstractC2944q, this.f13248c, -2, abstractC2944q.mo16302ab().m16092d());
            }
            if (this.f13249d && !this.f13250f.get()) {
                return false;
            }
            this.f13249d = true;
            Map<String, Object> hashMap2 = new HashMap<>();
            m18508a(hashMap2);
            C2703c.m14223a(this.f13247b, this.f13248c, "open_fallback_url", hashMap2);
            return false;
        }
        C2887d.m15611a(this.f13247b, this.f13248c, -1, null);
        return false;
    }

    /* renamed from: a */
    private void m18508a(Map<String, Object> map) {
        AbstractC2944q abstractC2944q = this.f13247b;
        if (abstractC2944q != null && abstractC2944q.mo16338be() == 0) {
            AbstractC2944q abstractC2944q2 = this.f13247b;
            map.put("auto_click", Boolean.valueOf((abstractC2944q2 == null || abstractC2944q2.mo16361c()) ? false : true));
        }
        AbstractC2944q abstractC2944q3 = this.f13247b;
        if (abstractC2944q3 != null && abstractC2944q3.mo16338be() == 0) {
            map.put("dpl_probability_jump", Boolean.valueOf(this.f13251g >= 11));
        }
        map.put("can_query_install", 1);
    }

    @Override // com.com.bytedance.overseas.sdk.p280a.InterfaceC3194c
    /* renamed from: e */
    public boolean mo18515e() {
        this.f13250f.set(true);
        return this.f13246a != null && m18512a(m18513c(), this.f13246a.m16012a(), this.f13246a.m16019c());
    }

    @Override // com.com.bytedance.overseas.sdk.p280a.InterfaceC3194c
    /* renamed from: a */
    public boolean mo18505a() {
        Intent m18272a;
        if (this.f13246a == null) {
            return false;
        }
        AbstractC2944q abstractC2944q = this.f13247b;
        if (abstractC2944q != null && abstractC2944q.mo16316ap() == 0) {
            return false;
        }
        String m16019c = this.f13246a.m16019c();
        if (TextUtils.isEmpty(m16019c) || !C3164ac.m18292b(m18513c(), m16019c) || (m18272a = C3164ac.m18272a(m18513c(), m16019c)) == null) {
            return false;
        }
        m18272a.putExtra("START_ONLY_FOR_ANDROID", true);
        try {
            m18513c().startActivity(m18272a);
            HashMap hashMap = new HashMap();
            m18508a(hashMap);
            C2703c.m14223a(this.f13247b, this.f13248c, "click_open", hashMap);
            return true;
        } catch (Throwable th) {
            C2528l.m13490e("GPDownLoader", th.getMessage());
            return false;
        }
    }
}

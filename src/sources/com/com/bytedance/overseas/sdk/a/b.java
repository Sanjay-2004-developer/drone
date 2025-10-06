package com.com.bytedance.overseas.sdk.a;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.core.z;
import com.bytedance.sdk.openadsdk.utils.ac;
import com.ironsource.sdk.constants.a;
import com.mbridge.msdk.MBridgeConstans;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: GPDownLoader.java */
/* loaded from: classes2.dex */
public class b implements c {

    /* renamed from: e, reason: collision with root package name */
    protected static Boolean f7766e;

    /* renamed from: a, reason: collision with root package name */
    protected com.bytedance.sdk.openadsdk.core.model.c f7767a;

    /* renamed from: b, reason: collision with root package name */
    protected q f7768b;

    /* renamed from: c, reason: collision with root package name */
    protected String f7769c;

    /* renamed from: g, reason: collision with root package name */
    protected int f7772g;

    /* renamed from: h, reason: collision with root package name */
    private final WeakReference<Context> f7773h;

    /* renamed from: d, reason: collision with root package name */
    protected boolean f7770d = false;

    /* renamed from: f, reason: collision with root package name */
    protected final AtomicBoolean f7771f = new AtomicBoolean(false);

    /* renamed from: i, reason: collision with root package name */
    private boolean f7774i = false;

    public b(Context context, q qVar, String str) {
        this.f7773h = new WeakReference<>(context);
        this.f7768b = qVar;
        this.f7767a = qVar.aa();
        this.f7769c = str;
        l.b("GPDownLoader", str, "====tag===" + str);
        if (o.a() == null) {
            o.a(context);
        }
    }

    @Override // com.com.bytedance.overseas.sdk.a.c
    public void a(boolean z) {
        this.f7774i = z;
    }

    @Override // com.com.bytedance.overseas.sdk.a.c
    public void a(int i2) {
        this.f7772g = i2;
    }

    public boolean a(Context context, String str, String str2) {
        return a(context, str, str2, this.f7769c, this.f7768b);
    }

    public static boolean a(Context context, String str, String str2, String str3, q qVar) {
        JSONObject jSONObject = new JSONObject();
        try {
            Boolean bool = f7766e;
            jSONObject.put("storeOpenType", (bool == null || !bool.booleanValue()) ? a.h.K : MBridgeConstans.DYNAMIC_VIEW_WX_APP);
        } catch (JSONException e2) {
            l.c("GPDownLoader", "gotoGooglePlayByPackageNameAndUrl json error", e2);
        }
        String replace = (TextUtils.isEmpty(str3) || !str3.contains("_landingpage")) ? str3 : str3.replace("_landingpage", "");
        if (!TextUtils.isEmpty(str)) {
            try {
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
                intent.setFlags(268435456);
                context.startActivity(intent);
                l.c("GPDownLoader", "Goto Google Play");
                l.c("GPDownLoader", "download_url is : ->" + str);
                com.bytedance.sdk.openadsdk.b.c.b(qVar, replace, "store_open", jSONObject);
                l.b("GPDownLoader", replace, jSONObject.toString());
                return true;
            } catch (Throwable unused) {
            }
        }
        if (context != null && str2 != null && !TextUtils.isEmpty(str2)) {
            l.c("GPDownLoader", "gotoGooglePlay :market://details?id=" + str2);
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
                        com.bytedance.sdk.openadsdk.b.c.b(qVar, replace, "store_open", jSONObject);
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

    public static void a(Context context) {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse("market://details"));
        try {
            Iterator<ResolveInfo> it = context.getPackageManager().queryIntentActivities(intent, 65536).iterator();
            while (it.hasNext()) {
                if (it.next().activityInfo.packageName.equals("com.android.vending")) {
                    f7766e = true;
                    return;
                }
            }
        } catch (Throwable unused) {
            f7766e = false;
        }
        f7766e = false;
    }

    protected Context c() {
        WeakReference<Context> weakReference = this.f7773h;
        return (weakReference == null || weakReference.get() == null) ? o.a() : this.f7773h.get();
    }

    @Override // com.com.bytedance.overseas.sdk.a.c
    public void d() {
        if (c() == null) {
            return;
        }
        if (b()) {
            this.f7771f.set(true);
            this.f7768b.c(true);
            return;
        }
        if (a()) {
            this.f7768b.c(true);
            return;
        }
        if (e()) {
            this.f7768b.c(true);
        } else {
            if (this.f7768b.aa() != null || this.f7768b.P() == null) {
                return;
            }
            z.a(c(), this.f7768b.P(), this.f7768b, ac.a(this.f7769c), this.f7769c, true);
            this.f7768b.c(true);
        }
    }

    public boolean b() {
        com.bytedance.sdk.openadsdk.core.d.a(this.f7768b, this.f7769c, 1, null);
        if (this.f7768b.ab() != null) {
            String a2 = this.f7768b.ab().a();
            if (!TextUtils.isEmpty(a2)) {
                Uri parse = Uri.parse(a2);
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setData(parse);
                ac.b a3 = ac.a(c(), intent);
                if (a3.f7682b > 0) {
                    if (!(c() instanceof Activity)) {
                        intent.addFlags(268435456);
                    }
                    try {
                        Map<String, Object> hashMap = new HashMap<>();
                        a(hashMap);
                        ComponentName resolveActivity = intent.resolveActivity(c().getPackageManager());
                        if (resolveActivity != null) {
                            hashMap.put("resolved_activity", resolveActivity.getPackageName() + "/" + resolveActivity.getClassName());
                        }
                        hashMap.put("matched_count", Integer.valueOf(a3.f7682b));
                        hashMap.put("url", a2);
                        if (a3.f7681a != null) {
                            hashMap.put("target_component", a3.f7681a.getPackageName() + "/" + a3.f7681a.getClassName());
                            intent.setComponent(a3.f7681a);
                        }
                        com.bytedance.sdk.openadsdk.b.c.a(this.f7768b, this.f7769c, "open_url_app", hashMap);
                        c().startActivity(intent);
                        com.bytedance.sdk.openadsdk.b.l.a().a(hashMap).a(this.f7768b, this.f7769c);
                        com.bytedance.sdk.openadsdk.b.c.a("dp_start_act_success", this.f7768b, this.f7769c, hashMap);
                        return true;
                    } catch (Throwable th) {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("exception", th.getMessage());
                            jSONObject.put("intent", intent.toString());
                            jSONObject.put("can_query_install", 1);
                        } catch (Exception unused) {
                        }
                        com.bytedance.sdk.openadsdk.core.d.a(this.f7768b, this.f7769c, -4, jSONObject);
                    }
                } else {
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        jSONObject2.put("intent", intent.toString());
                        jSONObject2.put("can_query_install", 1);
                    } catch (Exception unused2) {
                    }
                    com.bytedance.sdk.openadsdk.core.d.a(this.f7768b, this.f7769c, -3, jSONObject2);
                }
            } else {
                q qVar = this.f7768b;
                com.bytedance.sdk.openadsdk.core.d.a(qVar, this.f7769c, -2, qVar.ab().d());
            }
            if (this.f7770d && !this.f7771f.get()) {
                return false;
            }
            this.f7770d = true;
            Map<String, Object> hashMap2 = new HashMap<>();
            a(hashMap2);
            com.bytedance.sdk.openadsdk.b.c.a(this.f7768b, this.f7769c, "open_fallback_url", hashMap2);
            return false;
        }
        com.bytedance.sdk.openadsdk.core.d.a(this.f7768b, this.f7769c, -1, null);
        return false;
    }

    private void a(Map<String, Object> map) {
        q qVar = this.f7768b;
        if (qVar != null && qVar.be() == 0) {
            q qVar2 = this.f7768b;
            map.put("auto_click", Boolean.valueOf((qVar2 == null || qVar2.c()) ? false : true));
        }
        q qVar3 = this.f7768b;
        if (qVar3 != null && qVar3.be() == 0) {
            map.put("dpl_probability_jump", Boolean.valueOf(this.f7772g >= 11));
        }
        map.put("can_query_install", 1);
    }

    @Override // com.com.bytedance.overseas.sdk.a.c
    public boolean e() {
        this.f7771f.set(true);
        return this.f7767a != null && a(c(), this.f7767a.a(), this.f7767a.c());
    }

    @Override // com.com.bytedance.overseas.sdk.a.c
    public boolean a() {
        Intent a2;
        if (this.f7767a == null) {
            return false;
        }
        q qVar = this.f7768b;
        if (qVar != null && qVar.ap() == 0) {
            return false;
        }
        String c2 = this.f7767a.c();
        if (TextUtils.isEmpty(c2) || !ac.b(c(), c2) || (a2 = ac.a(c(), c2)) == null) {
            return false;
        }
        a2.putExtra("START_ONLY_FOR_ANDROID", true);
        try {
            c().startActivity(a2);
            HashMap hashMap = new HashMap();
            a(hashMap);
            com.bytedance.sdk.openadsdk.b.c.a(this.f7768b, this.f7769c, "click_open", hashMap);
            return true;
        } catch (Throwable th) {
            l.e("GPDownLoader", th.getMessage());
            return false;
        }
    }
}

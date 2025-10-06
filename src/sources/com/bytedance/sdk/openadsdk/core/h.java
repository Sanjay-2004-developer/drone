package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.os.Build;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.bannerexpress.a;
import com.bytedance.sdk.openadsdk.dislike.TTDislikeListView;
import com.bytedance.sdk.openadsdk.utils.ac;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: GlobalInfo.java */
/* loaded from: classes2.dex */
public class h {

    /* renamed from: a, reason: collision with root package name */
    public static k f6197a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final Set<String> f6198b = new HashSet<String>() { // from class: com.bytedance.sdk.openadsdk.core.h.1
        {
            add("8025677");
            add("5001121");
        }
    };

    /* renamed from: q, reason: collision with root package name */
    private static boolean f6199q = false;

    /* renamed from: c, reason: collision with root package name */
    private boolean f6200c;

    /* renamed from: d, reason: collision with root package name */
    private String f6201d;

    /* renamed from: e, reason: collision with root package name */
    private String f6202e;

    /* renamed from: f, reason: collision with root package name */
    private int f6203f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f6204g;

    /* renamed from: h, reason: collision with root package name */
    private String f6205h;

    /* renamed from: i, reason: collision with root package name */
    private String f6206i;

    /* renamed from: j, reason: collision with root package name */
    private int f6207j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f6208k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f6209l;

    /* renamed from: m, reason: collision with root package name */
    private Bitmap f6210m;

    /* renamed from: n, reason: collision with root package name */
    private Integer f6211n;

    /* renamed from: o, reason: collision with root package name */
    private Integer f6212o;

    /* renamed from: p, reason: collision with root package name */
    private Integer f6213p;

    /* renamed from: r, reason: collision with root package name */
    private int f6214r;

    /* renamed from: s, reason: collision with root package name */
    private boolean f6215s;
    private String t;
    private com.bytedance.sdk.openadsdk.core.video.b.c u;
    private volatile ConcurrentHashMap<String, a.InterfaceC0138a> v;

    public static void a(k kVar) {
        f6197a = kVar;
    }

    public boolean a() {
        return this.f6215s;
    }

    public void a(boolean z) {
        this.f6215s = z;
    }

    private h() {
        this.f6200c = false;
        this.f6207j = 0;
        this.f6208k = true;
        this.f6209l = false;
        this.f6210m = null;
        this.f6211n = null;
        this.f6212o = null;
        this.f6213p = null;
        this.f6214r = 0;
        this.v = null;
        try {
            com.bykv.vk.openvk.component.video.api.f.a.a(o.a());
        } catch (Throwable unused) {
        }
    }

    public static h b() {
        return a.f6227a;
    }

    /* compiled from: GlobalInfo.java */
    private static class a {

        /* renamed from: a, reason: collision with root package name */
        private static final h f6227a = new h();
    }

    public boolean c() {
        return com.bytedance.sdk.openadsdk.multipro.d.d.a("sp_global_file", "sdk_activate_init", true);
    }

    public void b(boolean z) {
        com.bytedance.sdk.openadsdk.multipro.d.d.a("sp_global_file", "sdk_activate_init", Boolean.valueOf(z));
    }

    public String d() {
        if (com.bytedance.sdk.openadsdk.multipro.b.c()) {
            return a("app_id", Long.MAX_VALUE);
        }
        return this.f6201d;
    }

    public void a(String str) {
        f(str);
        this.f6201d = str;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        a("app_id", str);
        com.bytedance.sdk.openadsdk.core.settings.o.aj().d(7);
    }

    public String e() {
        if (TextUtils.isEmpty(this.f6202e)) {
            this.f6202e = a(o.a());
        }
        return this.f6202e;
    }

    private String a(Context context) {
        try {
            PackageManager packageManager = context.getApplicationContext().getPackageManager();
            return (String) packageManager.getApplicationLabel(packageManager.getApplicationInfo(context.getPackageName(), 128));
        } catch (PackageManager.NameNotFoundException unused) {
            return "";
        }
    }

    public void a(int i2) {
        if (com.bytedance.sdk.openadsdk.multipro.b.c()) {
            com.bytedance.sdk.openadsdk.multipro.d.d.a("sp_global_icon_id", "icon_id", Integer.valueOf(i2));
        }
        this.f6203f = i2;
    }

    public int f() {
        if (com.bytedance.sdk.openadsdk.multipro.b.c()) {
            return com.bytedance.sdk.openadsdk.multipro.d.d.a("sp_global_icon_id", "icon_id", 0);
        }
        return this.f6203f;
    }

    public void b(final int i2) {
        if (i2 == 0 || i2 == 1 || i2 == -1) {
            final Integer num = this.f6211n;
            if (num == null || num.intValue() != i2) {
                this.f6211n = Integer.valueOf(i2);
                if (!com.bytedance.sdk.openadsdk.utils.aa.e()) {
                    a(num, i2);
                } else {
                    l.b().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.h.2
                        @Override // java.lang.Runnable
                        public void run() {
                            h.this.a(num, i2);
                        }
                    });
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Integer num, int i2) {
        if (num == null) {
            if (com.bytedance.sdk.openadsdk.multipro.d.d.a("sp_global_privacy", "sdk_coppa", -1) != i2) {
                com.bytedance.sdk.openadsdk.multipro.d.d.a("sp_global_privacy", "sdk_coppa", Integer.valueOf(i2));
                com.bytedance.sdk.openadsdk.core.settings.o.aj().a(3, true);
                return;
            }
            return;
        }
        com.bytedance.sdk.openadsdk.multipro.d.d.a("sp_global_privacy", "sdk_coppa", Integer.valueOf(i2));
        com.bytedance.sdk.openadsdk.core.settings.o.aj().a(3, true);
    }

    public int g() {
        Integer num = this.f6211n;
        if (num != null) {
            return num.intValue();
        }
        return com.bytedance.sdk.openadsdk.multipro.d.d.a("sp_global_privacy", "sdk_coppa", -1);
    }

    public int h() {
        Integer num = this.f6212o;
        if (num != null) {
            return num.intValue();
        }
        return com.bytedance.sdk.openadsdk.multipro.d.d.a("sp_global_privacy", "tt_gdpr", -1);
    }

    public void c(final int i2) {
        if (i2 == 1) {
            i2 = 0;
        } else if (i2 == 0) {
            i2 = 1;
        }
        if (i2 == 0 || i2 == 1 || i2 == -1) {
            final Integer num = this.f6212o;
            if (num == null || num.intValue() != i2) {
                this.f6212o = Integer.valueOf(i2);
                if (!com.bytedance.sdk.openadsdk.utils.aa.e()) {
                    b(num, i2);
                } else {
                    l.b().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.h.3
                        @Override // java.lang.Runnable
                        public void run() {
                            h.this.b(num, i2);
                        }
                    });
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(Integer num, int i2) {
        if (num == null) {
            if (com.bytedance.sdk.openadsdk.multipro.d.d.a("sp_global_privacy", "tt_gdpr", -1) != i2) {
                com.bytedance.sdk.openadsdk.multipro.d.d.a("sp_global_privacy", "tt_gdpr", Integer.valueOf(i2));
                com.bytedance.sdk.openadsdk.core.settings.o.aj().a(4, true);
                return;
            }
            return;
        }
        com.bytedance.sdk.openadsdk.multipro.d.d.a("sp_global_privacy", "tt_gdpr", Integer.valueOf(i2));
        com.bytedance.sdk.openadsdk.core.settings.o.aj().a(4, true);
    }

    public void d(int i2) {
        if (i2 != 0 && i2 != 1) {
            i2 = -99;
        }
        com.bytedance.sdk.openadsdk.multipro.d.d.a("sp_global_privacy", "global_coppa", Integer.valueOf(i2));
        this.f6214r = i2;
    }

    public int i() {
        int a2 = com.bytedance.sdk.openadsdk.multipro.d.d.a("sp_global_privacy", "global_coppa", -99);
        this.f6214r = a2;
        if (a2 == -99) {
            this.f6214r = g();
        }
        return this.f6214r;
    }

    public boolean j() {
        if (com.bytedance.sdk.openadsdk.multipro.b.c()) {
            return com.bytedance.sdk.openadsdk.multipro.d.d.a("sp_global_file", "is_paid", false);
        }
        return this.f6204g;
    }

    public String k() {
        if (com.bytedance.sdk.openadsdk.multipro.b.c()) {
            return com.bytedance.sdk.openadsdk.multipro.d.d.b("sp_global_file", "keywords", null);
        }
        return this.f6205h;
    }

    public String l() {
        if (com.bytedance.sdk.openadsdk.multipro.b.c()) {
            return com.bytedance.sdk.openadsdk.multipro.d.d.b("sp_global_file", "extra_data", null);
        }
        return this.f6206i;
    }

    public void b(final String str) {
        g(str);
        if (com.bytedance.sdk.openadsdk.utils.aa.e()) {
            l.b().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.h.4
                @Override // java.lang.Runnable
                public void run() {
                    if (com.bytedance.sdk.openadsdk.multipro.b.c()) {
                        com.bytedance.sdk.openadsdk.multipro.d.d.a("sp_global_file", "extra_data", str);
                    }
                }
            });
        } else if (com.bytedance.sdk.openadsdk.multipro.b.c()) {
            com.bytedance.sdk.openadsdk.multipro.d.d.a("sp_global_file", "extra_data", str);
        }
        this.f6206i = str;
    }

    public void e(int i2) {
        if (com.bytedance.sdk.openadsdk.multipro.b.c()) {
            com.bytedance.sdk.openadsdk.multipro.d.d.a("sp_global_file", "title_bar_theme", Integer.valueOf(i2));
        }
        this.f6207j = i2;
    }

    public int m() {
        if (com.bytedance.sdk.openadsdk.multipro.b.c()) {
            return com.bytedance.sdk.openadsdk.multipro.d.d.a("sp_global_file", "title_bar_theme", 0);
        }
        return this.f6207j;
    }

    private static void f(String str) {
        k kVar;
        if (TextUtils.isEmpty(str) && (kVar = f6197a) != null) {
            kVar.fail(4000, "appid cannot be empty");
        }
        com.bytedance.sdk.component.utils.l.e("TTAD.GlobalInfo", "appid cannot be empty");
    }

    private static void g(String str) {
        if (TextUtils.isEmpty(str) || str.length() <= 1000) {
            return;
        }
        k kVar = f6197a;
        if (kVar != null) {
            kVar.fail(4000, "Data is very long, the longest is 1000");
        }
        com.bytedance.sdk.component.utils.l.e("TTAD.GlobalInfo", "Data is very long, the longest is 1000");
    }

    public com.bytedance.sdk.openadsdk.core.video.b.c n() {
        if (this.u == null) {
            this.u = new com.bytedance.sdk.openadsdk.core.video.b.c(10, 8);
        }
        return this.u;
    }

    public boolean o() {
        if (com.bytedance.sdk.openadsdk.multipro.b.c()) {
            return com.bytedance.sdk.openadsdk.multipro.d.d.a("sp_global_file", "is_use_texture", false);
        }
        return this.f6209l;
    }

    public void c(boolean z) {
        if (com.bytedance.sdk.openadsdk.multipro.b.c()) {
            com.bytedance.sdk.openadsdk.multipro.d.d.a("sp_global_file", "is_use_texture", Boolean.valueOf(z));
        }
        this.f6209l = z;
    }

    public Bitmap p() {
        if (com.bytedance.sdk.openadsdk.multipro.b.c()) {
            return com.bytedance.sdk.component.utils.d.a(com.bytedance.sdk.openadsdk.multipro.d.d.b("sp_global_file", "pause_icon", null));
        }
        return this.f6210m;
    }

    public boolean q() {
        return f6198b.contains(this.f6201d);
    }

    public boolean r() {
        return "com.union_test.internationad".equals(ac.e());
    }

    public String s() {
        if (!TextUtils.isEmpty(this.t)) {
            return this.t;
        }
        String a2 = com.bytedance.sdk.openadsdk.utils.g.a();
        this.t = a2;
        if (!TextUtils.isEmpty(a2)) {
            return this.t;
        }
        String valueOf = String.valueOf(System.currentTimeMillis());
        com.bytedance.sdk.openadsdk.utils.g.a(valueOf);
        this.t = valueOf;
        return valueOf;
    }

    private static JSONObject h(String str) {
        String b2 = com.bytedance.sdk.openadsdk.multipro.d.d.b("sp_global_file", str, null);
        if (TextUtils.isEmpty(b2)) {
            return null;
        }
        try {
            return new JSONObject(b2);
        } catch (JSONException e2) {
            com.bytedance.sdk.component.utils.l.e("TTAD.GlobalInfo", e2.getMessage());
            return null;
        }
    }

    public static void a(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("value", str2);
            jSONObject.put("time", System.currentTimeMillis());
            com.bytedance.sdk.openadsdk.multipro.d.d.a("sp_global_file", str, jSONObject.toString());
        } catch (JSONException e2) {
            com.bytedance.sdk.component.utils.l.e("TTAD.GlobalInfo", e2.getMessage());
        }
    }

    public static String a(String str, long j2) {
        JSONObject h2;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            h2 = h(str);
        } catch (JSONException e2) {
            com.bytedance.sdk.component.utils.l.e("TTAD.GlobalInfo", e2.getMessage());
        }
        if (h2 == null) {
            return null;
        }
        if (System.currentTimeMillis() - h2.getLong("time") <= j2) {
            return h2.getString("value");
        }
        return null;
    }

    public int t() {
        Integer num = this.f6213p;
        if (num != null) {
            return num.intValue();
        }
        return com.bytedance.sdk.openadsdk.multipro.d.d.a("sp_global_privacy", "global_ccpa", -1);
    }

    public void f(final int i2) {
        if (i2 == 0 || i2 == 1 || i2 == -1) {
            final Integer num = this.f6213p;
            if (num == null || num.intValue() != i2) {
                this.f6213p = Integer.valueOf(i2);
                if (!com.bytedance.sdk.openadsdk.utils.aa.e()) {
                    c(num, i2);
                } else {
                    l.b().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.h.5
                        @Override // java.lang.Runnable
                        public void run() {
                            h.this.c(num, i2);
                        }
                    });
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(Integer num, int i2) {
        if (num == null) {
            if (com.bytedance.sdk.openadsdk.multipro.d.d.a("sp_global_privacy", "global_ccpa", -1) != i2) {
                com.bytedance.sdk.openadsdk.multipro.d.d.a("sp_global_privacy", "global_ccpa", Integer.valueOf(i2));
                com.bytedance.sdk.openadsdk.core.settings.o.aj().a(5, true);
                return;
            }
            return;
        }
        com.bytedance.sdk.openadsdk.multipro.d.d.a("sp_global_privacy", "global_ccpa", Integer.valueOf(i2));
        com.bytedance.sdk.openadsdk.core.settings.o.aj().a(5, true);
    }

    public a.InterfaceC0138a c(String str) {
        if (this.v == null || str == null) {
            return null;
        }
        return this.v.get(str);
    }

    public void a(String str, a.InterfaceC0138a interfaceC0138a) {
        if (TextUtils.isEmpty(str) || interfaceC0138a == null) {
            return;
        }
        if (com.bytedance.sdk.openadsdk.multipro.b.c()) {
            TTDislikeListView.a(6, str, interfaceC0138a);
            return;
        }
        if (this.v == null) {
            synchronized (h.class) {
                if (this.v == null) {
                    this.v = new ConcurrentHashMap<>();
                }
            }
        }
        this.v.put(str, interfaceC0138a);
    }

    public void d(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (com.bytedance.sdk.openadsdk.multipro.b.c()) {
            TTDislikeListView.a(6, str);
        } else if (this.v != null) {
            this.v.remove(str);
        }
    }

    public void u() {
        if (this.v == null || this.v.size() != 0) {
            return;
        }
        this.v = null;
    }

    public void d(boolean z) {
        this.f6200c = z;
    }

    public static boolean v() {
        return f6199q;
    }

    public static void w() {
        if (Build.VERSION.SDK_INT == 26 && "MI 6".equals(Build.MODEL)) {
            f6199q = true;
        }
    }

    public static boolean e(String str) {
        return (!com.bytedance.sdk.openadsdk.utils.s.f7744a || str.contains("sp_full_screen_video") || str.contains("sp_reward_video") || str.contains("tt_openad") || str.contains("pag_sp_bad_par")) ? false : true;
    }
}

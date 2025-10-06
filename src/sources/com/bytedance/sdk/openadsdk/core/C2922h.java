package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.os.Build;
import android.text.TextUtils;
import com.bykv.p106vk.openvk.component.video.api.p126f.C1933a;
import com.bytedance.sdk.component.utils.C2520d;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.openadsdk.core.bannerexpress.C2880a;
import com.bytedance.sdk.openadsdk.core.settings.C3004o;
import com.bytedance.sdk.openadsdk.core.video.p253b.C3013c;
import com.bytedance.sdk.openadsdk.dislike.TTDislikeListView;
import com.bytedance.sdk.openadsdk.multipro.C3136b;
import com.bytedance.sdk.openadsdk.multipro.p277d.C3144d;
import com.bytedance.sdk.openadsdk.utils.C3162aa;
import com.bytedance.sdk.openadsdk.utils.C3164ac;
import com.bytedance.sdk.openadsdk.utils.C3172g;
import com.bytedance.sdk.openadsdk.utils.C3184s;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: GlobalInfo.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.h */
/* loaded from: classes2.dex */
public class C2922h {

    /* renamed from: a */
    public static InterfaceC2925k f11153a = null;

    /* renamed from: b */
    public static final Set<String> f11154b = new HashSet<String>() { // from class: com.bytedance.sdk.openadsdk.core.h.1
        {
            add("8025677");
            add("5001121");
        }
    };

    /* renamed from: q */
    private static boolean f11155q = false;

    /* renamed from: c */
    private boolean f11156c;

    /* renamed from: d */
    private String f11157d;

    /* renamed from: e */
    private String f11158e;

    /* renamed from: f */
    private int f11159f;

    /* renamed from: g */
    private boolean f11160g;

    /* renamed from: h */
    private String f11161h;

    /* renamed from: i */
    private String f11162i;

    /* renamed from: j */
    private int f11163j;

    /* renamed from: k */
    private boolean f11164k;

    /* renamed from: l */
    private boolean f11165l;

    /* renamed from: m */
    private Bitmap f11166m;

    /* renamed from: n */
    private Integer f11167n;

    /* renamed from: o */
    private Integer f11168o;

    /* renamed from: p */
    private Integer f11169p;

    /* renamed from: r */
    private int f11170r;

    /* renamed from: s */
    private boolean f11171s;

    /* renamed from: t */
    private String f11172t;

    /* renamed from: u */
    private C3013c f11173u;

    /* renamed from: v */
    private volatile ConcurrentHashMap<String, C2880a.a> f11174v;

    /* renamed from: a */
    public static void m15897a(InterfaceC2925k interfaceC2925k) {
        f11153a = interfaceC2925k;
    }

    /* renamed from: a */
    public boolean m15915a() {
        return this.f11171s;
    }

    /* renamed from: a */
    public void m15914a(boolean z) {
        this.f11171s = z;
    }

    private C2922h() {
        this.f11156c = false;
        this.f11163j = 0;
        this.f11164k = true;
        this.f11165l = false;
        this.f11166m = null;
        this.f11167n = null;
        this.f11168o = null;
        this.f11169p = null;
        this.f11170r = 0;
        this.f11174v = null;
        try {
            C1933a.m10682a(C2985o.m16723a());
        } catch (Throwable unused) {
        }
    }

    /* renamed from: b */
    public static C2922h m15900b() {
        return a.f11186a;
    }

    /* compiled from: GlobalInfo.java */
    /* renamed from: com.bytedance.sdk.openadsdk.core.h$a */
    private static class a {

        /* renamed from: a */
        private static final C2922h f11186a = new C2922h();
    }

    /* renamed from: c */
    public boolean m15922c() {
        return C3144d.m18141a("sp_global_file", "sdk_activate_init", true);
    }

    /* renamed from: b */
    public void m15918b(boolean z) {
        C3144d.m18135a("sp_global_file", "sdk_activate_init", Boolean.valueOf(z));
    }

    /* renamed from: d */
    public String m15923d() {
        if (C3136b.m18071c()) {
            return m15895a("app_id", Long.MAX_VALUE);
        }
        return this.f11157d;
    }

    /* renamed from: a */
    public void m15912a(String str) {
        m15906f(str);
        this.f11157d = str;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        m15899a("app_id", str);
        C3004o.m16961aj().mo16883d(7);
    }

    /* renamed from: e */
    public String m15927e() {
        if (TextUtils.isEmpty(this.f11158e)) {
            this.f11158e = m15894a(C2985o.m16723a());
        }
        return this.f11158e;
    }

    /* renamed from: a */
    private String m15894a(Context context) {
        try {
            PackageManager packageManager = context.getApplicationContext().getPackageManager();
            return (String) packageManager.getApplicationLabel(packageManager.getApplicationInfo(context.getPackageName(), 128));
        } catch (PackageManager.NameNotFoundException unused) {
            return "";
        }
    }

    /* renamed from: a */
    public void m15911a(int i2) {
        if (C3136b.m18071c()) {
            C3144d.m18136a("sp_global_icon_id", "icon_id", Integer.valueOf(i2));
        }
        this.f11159f = i2;
    }

    /* renamed from: f */
    public int m15929f() {
        if (C3136b.m18071c()) {
            return C3144d.m18131a("sp_global_icon_id", "icon_id", 0);
        }
        return this.f11159f;
    }

    /* renamed from: b */
    public void m15916b(final int i2) {
        if (i2 == 0 || i2 == 1 || i2 == -1) {
            final Integer num = this.f11167n;
            if (num == null || num.intValue() != i2) {
                this.f11167n = Integer.valueOf(i2);
                if (!C3162aa.m18262e()) {
                    m15898a(num, i2);
                } else {
                    C2926l.m15960b().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.h.2
                        @Override // java.lang.Runnable
                        public void run() {
                            C2922h.this.m15898a(num, i2);
                        }
                    });
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m15898a(Integer num, int i2) {
        if (num == null) {
            if (C3144d.m18131a("sp_global_privacy", "sdk_coppa", -1) != i2) {
                C3144d.m18136a("sp_global_privacy", "sdk_coppa", Integer.valueOf(i2));
                C3004o.m16961aj().mo16863a(3, true);
                return;
            }
            return;
        }
        C3144d.m18136a("sp_global_privacy", "sdk_coppa", Integer.valueOf(i2));
        C3004o.m16961aj().mo16863a(3, true);
    }

    /* renamed from: g */
    public int m15931g() {
        Integer num = this.f11167n;
        if (num != null) {
            return num.intValue();
        }
        return C3144d.m18131a("sp_global_privacy", "sdk_coppa", -1);
    }

    /* renamed from: h */
    public int m15932h() {
        Integer num = this.f11168o;
        if (num != null) {
            return num.intValue();
        }
        return C3144d.m18131a("sp_global_privacy", "tt_gdpr", -1);
    }

    /* renamed from: c */
    public void m15920c(final int i2) {
        if (i2 == 1) {
            i2 = 0;
        } else if (i2 == 0) {
            i2 = 1;
        }
        if (i2 == 0 || i2 == 1 || i2 == -1) {
            final Integer num = this.f11168o;
            if (num == null || num.intValue() != i2) {
                this.f11168o = Integer.valueOf(i2);
                if (!C3162aa.m18262e()) {
                    m15902b(num, i2);
                } else {
                    C2926l.m15960b().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.h.3
                        @Override // java.lang.Runnable
                        public void run() {
                            C2922h.this.m15902b(num, i2);
                        }
                    });
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m15902b(Integer num, int i2) {
        if (num == null) {
            if (C3144d.m18131a("sp_global_privacy", "tt_gdpr", -1) != i2) {
                C3144d.m18136a("sp_global_privacy", "tt_gdpr", Integer.valueOf(i2));
                C3004o.m16961aj().mo16863a(4, true);
                return;
            }
            return;
        }
        C3144d.m18136a("sp_global_privacy", "tt_gdpr", Integer.valueOf(i2));
        C3004o.m16961aj().mo16863a(4, true);
    }

    /* renamed from: d */
    public void m15924d(int i2) {
        if (i2 != 0 && i2 != 1) {
            i2 = -99;
        }
        C3144d.m18136a("sp_global_privacy", "global_coppa", Integer.valueOf(i2));
        this.f11170r = i2;
    }

    /* renamed from: i */
    public int m15933i() {
        int m18131a = C3144d.m18131a("sp_global_privacy", "global_coppa", -99);
        this.f11170r = m18131a;
        if (m18131a == -99) {
            this.f11170r = m15931g();
        }
        return this.f11170r;
    }

    /* renamed from: j */
    public boolean m15934j() {
        if (C3136b.m18071c()) {
            return C3144d.m18141a("sp_global_file", "is_paid", false);
        }
        return this.f11160g;
    }

    /* renamed from: k */
    public String m15935k() {
        if (C3136b.m18071c()) {
            return C3144d.m18143b("sp_global_file", "keywords", null);
        }
        return this.f11161h;
    }

    /* renamed from: l */
    public String m15936l() {
        if (C3136b.m18071c()) {
            return C3144d.m18143b("sp_global_file", "extra_data", null);
        }
        return this.f11162i;
    }

    /* renamed from: b */
    public void m15917b(final String str) {
        m15907g(str);
        if (C3162aa.m18262e()) {
            C2926l.m15960b().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.h.4
                @Override // java.lang.Runnable
                public void run() {
                    if (C3136b.m18071c()) {
                        C3144d.m18139a("sp_global_file", "extra_data", str);
                    }
                }
            });
        } else if (C3136b.m18071c()) {
            C3144d.m18139a("sp_global_file", "extra_data", str);
        }
        this.f11162i = str;
    }

    /* renamed from: e */
    public void m15928e(int i2) {
        if (C3136b.m18071c()) {
            C3144d.m18136a("sp_global_file", "title_bar_theme", Integer.valueOf(i2));
        }
        this.f11163j = i2;
    }

    /* renamed from: m */
    public int m15937m() {
        if (C3136b.m18071c()) {
            return C3144d.m18131a("sp_global_file", "title_bar_theme", 0);
        }
        return this.f11163j;
    }

    /* renamed from: f */
    private static void m15906f(String str) {
        InterfaceC2925k interfaceC2925k;
        if (TextUtils.isEmpty(str) && (interfaceC2925k = f11153a) != null) {
            interfaceC2925k.fail(4000, "appid cannot be empty");
        }
        C2528l.m13490e("TTAD.GlobalInfo", "appid cannot be empty");
    }

    /* renamed from: g */
    private static void m15907g(String str) {
        if (TextUtils.isEmpty(str) || str.length() <= 1000) {
            return;
        }
        InterfaceC2925k interfaceC2925k = f11153a;
        if (interfaceC2925k != null) {
            interfaceC2925k.fail(4000, "Data is very long, the longest is 1000");
        }
        C2528l.m13490e("TTAD.GlobalInfo", "Data is very long, the longest is 1000");
    }

    /* renamed from: n */
    public C3013c m15938n() {
        if (this.f11173u == null) {
            this.f11173u = new C3013c(10, 8);
        }
        return this.f11173u;
    }

    /* renamed from: o */
    public boolean m15939o() {
        if (C3136b.m18071c()) {
            return C3144d.m18141a("sp_global_file", "is_use_texture", false);
        }
        return this.f11165l;
    }

    /* renamed from: c */
    public void m15921c(boolean z) {
        if (C3136b.m18071c()) {
            C3144d.m18135a("sp_global_file", "is_use_texture", Boolean.valueOf(z));
        }
        this.f11165l = z;
    }

    /* renamed from: p */
    public Bitmap m15940p() {
        if (C3136b.m18071c()) {
            return C2520d.m13440a(C3144d.m18143b("sp_global_file", "pause_icon", null));
        }
        return this.f11166m;
    }

    /* renamed from: q */
    public boolean m15941q() {
        return f11154b.contains(this.f11157d);
    }

    /* renamed from: r */
    public boolean m15942r() {
        return "com.union_test.internationad".equals(C3164ac.m18304e());
    }

    /* renamed from: s */
    public String m15943s() {
        if (!TextUtils.isEmpty(this.f11172t)) {
            return this.f11172t;
        }
        String m18421a = C3172g.m18421a();
        this.f11172t = m18421a;
        if (!TextUtils.isEmpty(m18421a)) {
            return this.f11172t;
        }
        String valueOf = String.valueOf(System.currentTimeMillis());
        C3172g.m18422a(valueOf);
        this.f11172t = valueOf;
        return valueOf;
    }

    /* renamed from: h */
    private static JSONObject m15908h(String str) {
        String m18143b = C3144d.m18143b("sp_global_file", str, null);
        if (TextUtils.isEmpty(m18143b)) {
            return null;
        }
        try {
            return new JSONObject(m18143b);
        } catch (JSONException e2) {
            C2528l.m13490e("TTAD.GlobalInfo", e2.getMessage());
            return null;
        }
    }

    /* renamed from: a */
    public static void m15899a(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("value", str2);
            jSONObject.put("time", System.currentTimeMillis());
            C3144d.m18139a("sp_global_file", str, jSONObject.toString());
        } catch (JSONException e2) {
            C2528l.m13490e("TTAD.GlobalInfo", e2.getMessage());
        }
    }

    /* renamed from: a */
    public static String m15895a(String str, long j2) {
        JSONObject m15908h;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            m15908h = m15908h(str);
        } catch (JSONException e2) {
            C2528l.m13490e("TTAD.GlobalInfo", e2.getMessage());
        }
        if (m15908h == null) {
            return null;
        }
        if (System.currentTimeMillis() - m15908h.getLong("time") <= j2) {
            return m15908h.getString("value");
        }
        return null;
    }

    /* renamed from: t */
    public int m15944t() {
        Integer num = this.f11169p;
        if (num != null) {
            return num.intValue();
        }
        return C3144d.m18131a("sp_global_privacy", "global_ccpa", -1);
    }

    /* renamed from: f */
    public void m15930f(final int i2) {
        if (i2 == 0 || i2 == 1 || i2 == -1) {
            final Integer num = this.f11169p;
            if (num == null || num.intValue() != i2) {
                this.f11169p = Integer.valueOf(i2);
                if (!C3162aa.m18262e()) {
                    m15904c(num, i2);
                } else {
                    C2926l.m15960b().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.h.5
                        @Override // java.lang.Runnable
                        public void run() {
                            C2922h.this.m15904c(num, i2);
                        }
                    });
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m15904c(Integer num, int i2) {
        if (num == null) {
            if (C3144d.m18131a("sp_global_privacy", "global_ccpa", -1) != i2) {
                C3144d.m18136a("sp_global_privacy", "global_ccpa", Integer.valueOf(i2));
                C3004o.m16961aj().mo16863a(5, true);
                return;
            }
            return;
        }
        C3144d.m18136a("sp_global_privacy", "global_ccpa", Integer.valueOf(i2));
        C3004o.m16961aj().mo16863a(5, true);
    }

    /* renamed from: c */
    public C2880a.a m15919c(String str) {
        if (this.f11174v == null || str == null) {
            return null;
        }
        return this.f11174v.get(str);
    }

    /* renamed from: a */
    public void m15913a(String str, C2880a.a aVar) {
        if (TextUtils.isEmpty(str) || aVar == null) {
            return;
        }
        if (C3136b.m18071c()) {
            TTDislikeListView.m17642a(6, str, aVar);
            return;
        }
        if (this.f11174v == null) {
            synchronized (C2922h.class) {
                if (this.f11174v == null) {
                    this.f11174v = new ConcurrentHashMap<>();
                }
            }
        }
        this.f11174v.put(str, aVar);
    }

    /* renamed from: d */
    public void m15925d(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (C3136b.m18071c()) {
            TTDislikeListView.m17641a(6, str);
        } else if (this.f11174v != null) {
            this.f11174v.remove(str);
        }
    }

    /* renamed from: u */
    public void m15945u() {
        if (this.f11174v == null || this.f11174v.size() != 0) {
            return;
        }
        this.f11174v = null;
    }

    /* renamed from: d */
    public void m15926d(boolean z) {
        this.f11156c = z;
    }

    /* renamed from: v */
    public static boolean m15909v() {
        return f11155q;
    }

    /* renamed from: w */
    public static void m15910w() {
        if (Build.VERSION.SDK_INT == 26 && "MI 6".equals(Build.MODEL)) {
            f11155q = true;
        }
    }

    /* renamed from: e */
    public static boolean m15905e(String str) {
        return (!C3184s.f13223a || str.contains("sp_full_screen_video") || str.contains("sp_reward_video") || str.contains("tt_openad") || str.contains("pag_sp_bad_par")) ? false : true;
    }
}

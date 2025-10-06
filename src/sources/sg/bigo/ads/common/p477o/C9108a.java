package sg.bigo.ads.common.p477o;

import android.content.SharedPreferences;
import android.text.TextUtils;
import android.text.format.DateUtils;
import android.util.Log;
import java.util.UUID;
import sg.bigo.ads.common.p470k.C9080a;
import sg.bigo.ads.common.p477o.C9110c;

/* renamed from: sg.bigo.ads.common.o.a */
/* loaded from: classes4.dex */
public final class C9108a {

    /* renamed from: a */
    private static String f26472a = "";

    /* renamed from: a */
    public static int m30620a() {
        return ((Integer) C9109b.m30661b("sp_cpu_core_num", 0, 0)).intValue();
    }

    /* renamed from: a */
    public static void m30621a(int i2) {
        C9109b.m30658a("sp_cpu_core_num", Integer.valueOf(i2), 0);
    }

    /* renamed from: a */
    public static void m30622a(long j2) {
        C9109b.m30658a("sp_cpu_max_freq", Long.valueOf(j2), 1);
    }

    /* renamed from: a */
    public static void m30623a(String str) {
        C9109b.m30658a("sp_user_agent", str, 3);
    }

    /* renamed from: a */
    public static void m30624a(String str, int i2) {
        C9109b.m30658a("impression_num_".concat(String.valueOf(str)), Integer.valueOf(i2), 0);
    }

    /* renamed from: a */
    public static void m30625a(String str, long j2) {
        C9109b.m30658a("last_impression_ts_".concat(String.valueOf(str)), Long.valueOf(j2), 1);
    }

    /* renamed from: b */
    public static long m30626b() {
        return ((Long) C9109b.m30661b("sp_cpu_max_freq", 0L, 1)).longValue();
    }

    /* renamed from: b */
    public static void m30627b(int i2) {
        C9109b.m30658a("consent_gdpr", Integer.valueOf(i2), 0);
    }

    /* renamed from: b */
    public static void m30628b(long j2) {
        C9109b.m30658a("sp_user_agent_last_check_ts", Long.valueOf(j2), 1);
    }

    /* renamed from: b */
    public static void m30629b(String str) {
        C9109b.m30658a("sp_omid_service_downloaded_url", str, 3);
    }

    /* renamed from: c */
    public static String m30630c() {
        return (String) C9109b.m30661b("sp_user_agent", "", 3);
    }

    /* renamed from: c */
    public static void m30631c(int i2) {
        C9109b.m30658a("consent_ccpa", Integer.valueOf(i2), 0);
    }

    /* renamed from: c */
    public static void m30632c(long j2) {
        C9109b.m30658a("last_app_list_time", Long.valueOf(j2), 1);
    }

    /* renamed from: c */
    public static void m30633c(String str) {
        C9109b.m30658a("sp_banner_js_downloaded_url", str, 3);
    }

    /* renamed from: d */
    public static long m30634d() {
        return ((Long) C9109b.m30661b("sp_user_agent_last_check_ts", 0L, 1)).longValue();
    }

    /* renamed from: d */
    public static void m30635d(long j2) {
        C9109b.m30658a("last_app_check_time", Long.valueOf(j2), 1);
    }

    /* renamed from: d */
    public static void m30636d(String str) {
        C9109b.m30658a("cb_event_count", str, 3);
    }

    /* renamed from: e */
    public static int m30637e(String str) {
        return ((Integer) C9109b.m30661b("impression_num_".concat(String.valueOf(str)), 0, 0)).intValue();
    }

    /* renamed from: e */
    public static long m30638e() {
        return ((Long) C9109b.m30661b("sp_fix_ts_diff", 0L, 1)).longValue();
    }

    /* renamed from: e */
    public static void m30639e(long j2) {
        C9109b.m30658a("last_stat_init_time", Long.valueOf(j2), 1);
    }

    /* renamed from: f */
    public static void m30640f() {
        C9109b.m30658a("sp_fix_ts_diff", 0L, 1);
    }

    /* renamed from: f */
    public static void m30641f(long j2) {
        C9109b.m30658a("last_stat_cb_events_time", Long.valueOf(j2), 1);
    }

    /* renamed from: f */
    public static void m30642f(String str) {
        long longValue = ((Long) C9109b.m30661b("last_impression_ts_".concat(String.valueOf(str)), 0, 1)).longValue();
        if (longValue <= 0 || DateUtils.isToday(longValue)) {
            return;
        }
        m30624a(str, 0);
        m30625a(str, 0L);
    }

    /* renamed from: g */
    public static String m30643g() {
        return (String) C9109b.m30661b("sp_omid_service_downloaded_url", "", 3);
    }

    /* renamed from: h */
    public static String m30644h() {
        return (String) C9109b.m30661b("sp_banner_js_downloaded_url", "", 3);
    }

    /* renamed from: i */
    public static long m30645i() {
        return ((Long) C9109b.m30661b("last_app_list_time", 0, 1)).longValue();
    }

    /* renamed from: j */
    public static long m30646j() {
        return ((Long) C9109b.m30661b("last_app_check_time", 0, 1)).longValue();
    }

    /* renamed from: k */
    public static long m30647k() {
        return ((Long) C9109b.m30661b("last_stat_init_time", 0, 1)).longValue();
    }

    /* renamed from: l */
    public static long m30648l() {
        return ((Long) C9109b.m30661b("last_stat_cb_events_time", 0, 1)).longValue();
    }

    /* renamed from: m */
    public static String m30649m() {
        return (String) C9109b.m30661b("cb_event_count", "", 3);
    }

    /* renamed from: n */
    public static int m30650n() {
        return ((Integer) C9109b.m30661b("consent_gdpr", 0, 0)).intValue();
    }

    /* renamed from: o */
    public static int m30651o() {
        return ((Integer) C9109b.m30661b("consent_ccpa", 0, 0)).intValue();
    }

    /* renamed from: p */
    public static boolean m30652p() {
        return m30650n() == 2 || m30651o() == 2;
    }

    /* renamed from: q */
    public static String m30653q() {
        if (!TextUtils.isEmpty(f26472a)) {
            return f26472a;
        }
        String str = (String) C9109b.m30662b("sp_ads_tiny", "sp_ads_uuid", "", 3);
        f26472a = str;
        if (TextUtils.isEmpty(str)) {
            try {
                m30655s();
                if (!TextUtils.isEmpty(f26472a)) {
                    C9109b.m30659a("sp_ads_tiny", "sp_ads_uuid", f26472a, 3);
                }
            } catch (Throwable unused) {
            }
        }
        return f26472a;
    }

    /* renamed from: r */
    public static void m30654r() {
        try {
            SharedPreferences.Editor m30656a = C9109b.m30656a("sp_ads");
            m30656a.clear();
            C9110c.a.m30663a();
            C9110c.a.C9488a.m30664a(m30656a);
        } catch (Exception e2) {
            C9080a.m30532a(0, "SharedPreferenceManager", Log.getStackTraceString(e2));
        }
    }

    /* renamed from: s */
    private static synchronized void m30655s() {
        synchronized (C9108a.class) {
            if (TextUtils.isEmpty(f26472a)) {
                f26472a = String.valueOf(UUID.randomUUID());
            }
        }
    }
}

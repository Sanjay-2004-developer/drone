package com.mbridge.msdk.foundation.same.report;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.ironsource.mediationsdk.C7098p;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.C7703s;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7714ac;
import java.util.HashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: RewardVideoReportManager.java */
/* renamed from: com.mbridge.msdk.foundation.same.report.r */
/* loaded from: classes3.dex */
public final class C7702r {

    /* renamed from: c */
    private static AtomicBoolean f21039c;

    /* renamed from: a */
    private final Executor f21040a;

    /* renamed from: b */
    private Boolean f21041b;

    private C7702r() {
        this.f21040a = Executors.newSingleThreadExecutor();
    }

    /* renamed from: a */
    public static C7702r m26155a() {
        return a.f21048a;
    }

    /* renamed from: b */
    private boolean m26160b() {
        if (this.f21041b == null) {
            try {
                this.f21041b = Boolean.valueOf(C7714ac.m26204a().m26215a("r_v_r_i_a", false));
            } catch (Throwable th) {
                if (MBridgeConstans.DEBUG) {
                    C7712aa.m26198d("RewardVideoReportManager", th.getMessage());
                }
                this.f21041b = false;
            }
        }
        if (this.f21041b == null) {
            this.f21041b = false;
        }
        return this.f21041b.booleanValue();
    }

    /* renamed from: a */
    public final void m26163a(String str, String str2, boolean z) {
        if (!m26160b() || TextUtils.isEmpty(str) || this.f21040a == null) {
            return;
        }
        this.f21040a.execute(m26161c("load", "", str2, z, str));
    }

    /* renamed from: b */
    public final void m26165b(String str, String str2, boolean z) {
        if (!m26160b() || TextUtils.isEmpty(str) || this.f21040a == null) {
            return;
        }
        this.f21040a.execute(m26161c("campaign_success", "", str2, z, str));
    }

    /* renamed from: c */
    public final void m26166c(String str, String str2, boolean z) {
        if (!m26160b() || TextUtils.isEmpty(str) || this.f21040a == null) {
            return;
        }
        this.f21040a.execute(m26161c("load_success", "", str2, z, str));
    }

    /* renamed from: d */
    public final void m26167d(String str, String str2, boolean z) {
        if (!m26160b() || TextUtils.isEmpty(str) || this.f21040a == null) {
            return;
        }
        this.f21040a.execute(m26161c("is_ready_true", "", str2, z, str));
    }

    /* renamed from: e */
    public final void m26168e(String str, String str2, boolean z) {
        if (!m26160b() || TextUtils.isEmpty(str) || this.f21040a == null) {
            return;
        }
        this.f21040a.execute(m26161c("is_ready_false", "", str2, z, str));
    }

    /* renamed from: a */
    public final void m26162a(String str, String str2, String str3, boolean z) {
        if (!m26160b() || TextUtils.isEmpty(str) || this.f21040a == null) {
            return;
        }
        this.f21040a.execute(m26161c("load_failed", str2, str3, z, str));
    }

    /* renamed from: f */
    public final void m26169f(String str, String str2, boolean z) {
        if (!m26160b() || TextUtils.isEmpty(str) || this.f21040a == null) {
            return;
        }
        this.f21040a.execute(m26161c(C7098p.f16391u, "", str2, z, str));
    }

    /* renamed from: g */
    public final void m26170g(String str, String str2, boolean z) {
        if (!m26160b() || TextUtils.isEmpty(str) || this.f21040a == null) {
            return;
        }
        this.f21040a.execute(m26161c("show_success", "", str2, z, str));
    }

    /* renamed from: b */
    public final void m26164b(String str, String str2, String str3, boolean z) {
        if (!m26160b() || TextUtils.isEmpty(str) || this.f21040a == null) {
            return;
        }
        this.f21040a.execute(m26161c("show_failed", str2, str3, z, str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static C7703s m26159b(String str, String str2, String str3, boolean z, String str4) {
        try {
            if (f21039c == null) {
                f21039c = new AtomicBoolean(C7714ac.m26204a().m26213a("c_r_a_l_c", 0) == 0);
            }
            C7703s.a m26176a = new C7703s.a("2000119").m26176a(NotificationCompat.CATEGORY_EVENT, str);
            if (TextUtils.isEmpty(str2)) {
                str2 = "";
            }
            String str5 = "1";
            C7703s.a m26176a2 = m26176a.m26176a("message", str2).m26176a("background", f21039c.get() ? C7535b.m25216d().m25235e() >= 1 ? "1" : "0" : "-1");
            if (TextUtils.isEmpty(str3)) {
                str3 = "";
            }
            C7703s.a m26176a3 = m26176a2.m26176a("ad_type", str3);
            if (!z) {
                str5 = "0";
            }
            C7703s.a m26176a4 = m26176a3.m26176a(CampaignEx.JSON_KEY_HB, str5);
            if (TextUtils.isEmpty(str4)) {
                str4 = "";
            }
            return m26176a4.m26176a(MBridgeConstans.PROPERTIES_UNIT_ID, str4).m26177a();
        } catch (Throwable th) {
            if (MBridgeConstans.DEBUG) {
                C7712aa.m26198d("RewardVideoReportManager", th.getMessage());
            }
            return null;
        }
    }

    /* renamed from: c */
    private Runnable m26161c(final String str, final String str2, final String str3, final boolean z, final String str4) {
        return new Runnable() { // from class: com.mbridge.msdk.foundation.same.report.r.1
            @Override // java.lang.Runnable
            public final void run() {
                C7703s m26159b = C7702r.m26159b(str, str2, str3, z, str4);
                if (m26159b != null) {
                    try {
                        m26159b.m26173a(str4);
                    } catch (Throwable th) {
                        if (MBridgeConstans.DEBUG) {
                            C7712aa.m26198d("RewardVideoReportManager", th.getMessage());
                        }
                    }
                }
            }
        };
    }

    /* compiled from: RewardVideoReportManager.java */
    /* renamed from: com.mbridge.msdk.foundation.same.report.r$a */
    private static final class a {

        /* renamed from: a */
        private static final C7702r f21048a = new C7702r();
    }

    /* renamed from: a */
    public static void m26157a(String str, String str2, String str3, String str4, int i2) {
        try {
            HashMap hashMap = new HashMap();
            hashMap.put(CampaignEx.JSON_KEY_HB, "0");
            C7697m.m26065a().m26087a(str, str3, str4, str2, i2 + "", hashMap);
        } catch (Exception e2) {
            C7712aa.m26198d("RewardVideoReportManager", e2.getMessage());
        }
    }

    /* renamed from: a */
    public static void m26158a(String str, String str2, String str3, String str4, String str5, int i2) {
        try {
            HashMap hashMap = new HashMap();
            hashMap.put("bid_tk", str);
            hashMap.put(CampaignEx.JSON_KEY_HB, "1");
            C7697m.m26065a().m26087a(str2, str4, str5, str3, i2 + "", hashMap);
        } catch (Exception e2) {
            C7712aa.m26198d("RewardVideoReportManager", e2.getMessage());
        }
    }
}

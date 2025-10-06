package com.bytedance.sdk.component.adexpress.dynamic.p169b;

import android.graphics.Color;
import android.text.TextUtils;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import com.bytedance.sdk.component.adexpress.C2172d;
import com.bytedance.sdk.component.adexpress.dynamic.p170c.C2218j;
import com.ironsource.sdk.constants.C7198a;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;

/* compiled from: DynamicLayoutNativeValue.java */
/* renamed from: com.bytedance.sdk.component.adexpress.dynamic.b.g */
/* loaded from: classes2.dex */
public class C2205g {

    /* renamed from: a */
    public int f7311a;

    /* renamed from: b */
    public String f7312b;

    /* renamed from: c */
    private C2204f f7313c;

    /* renamed from: d */
    private C2203e f7314d;

    /* renamed from: e */
    private String f7315e;

    public C2205g(C2203e c2203e) {
        this.f7314d = c2203e;
        this.f7311a = c2203e.m11691a();
        this.f7312b = c2203e.m11697c();
        this.f7315e = c2203e.m11699d();
        if (C2172d.m11570c() == 1) {
            this.f7313c = c2203e.m11702g();
        } else {
            this.f7313c = c2203e.m11700e();
        }
        if (C2172d.m11569b()) {
            this.f7313c = c2203e.m11700e();
        }
    }

    /* renamed from: a */
    public int m11909a() {
        return (int) this.f7313c.m11841n();
    }

    /* renamed from: b */
    public int m11913b() {
        return (int) this.f7313c.m11852q();
    }

    /* renamed from: c */
    public int m11914c() {
        return (int) this.f7313c.m11845o();
    }

    /* renamed from: d */
    public int m11915d() {
        return (int) this.f7313c.m11849p();
    }

    /* renamed from: e */
    public float m11916e() {
        return this.f7313c.m11855r();
    }

    /* renamed from: f */
    public String m11917f() {
        return this.f7311a == 0 ? this.f7312b : "";
    }

    /* renamed from: g */
    public int m11918g() {
        return m11879a(this.f7313c.m11867v());
    }

    /* renamed from: h */
    public int m11919h() {
        String m11864u = this.f7313c.m11864u();
        if (TtmlNode.LEFT.equals(m11864u)) {
            return 17;
        }
        if (TtmlNode.CENTER.equals(m11864u)) {
            return 4;
        }
        return TtmlNode.RIGHT.equals(m11864u) ? 3 : 2;
    }

    /* renamed from: i */
    public int m11920i() {
        int m11919h = m11919h();
        if (m11919h == 4) {
            return 17;
        }
        return m11919h == 3 ? GravityCompat.END : GravityCompat.START;
    }

    /* renamed from: j */
    public String m11921j() {
        int i2 = this.f7311a;
        return (i2 == 2 || i2 == 13) ? this.f7312b : "";
    }

    /* renamed from: k */
    public String m11922k() {
        return this.f7311a == 1 ? this.f7312b : "";
    }

    /* renamed from: l */
    public String m11923l() {
        return this.f7315e;
    }

    /* renamed from: m */
    public double m11924m() {
        if (this.f7311a == 11) {
            try {
                return !C2172d.m11569b() ? (int) r0 : Double.parseDouble(this.f7312b);
            } catch (NumberFormatException unused) {
            }
        }
        return -1.0d;
    }

    /* renamed from: n */
    public double m11925n() {
        return this.f7313c.m11858s();
    }

    /* renamed from: o */
    public float m11926o() {
        return this.f7313c.m11829k();
    }

    /* renamed from: p */
    public int m11927p() {
        return m11879a(this.f7313c.m11875y());
    }

    /* renamed from: q */
    public float m11928q() {
        return this.f7313c.m11833l();
    }

    /* renamed from: r */
    public int m11929r() {
        return this.f7313c.m11775ay();
    }

    /* renamed from: s */
    public int m11930s() {
        return this.f7313c.m11743aA();
    }

    /* renamed from: t */
    public boolean m11931t() {
        return this.f7313c.m11776az();
    }

    /* renamed from: u */
    public String m11932u() {
        return this.f7313c.m11873x();
    }

    /* renamed from: a */
    public void m11910a(float f2) {
        this.f7313c.m11737a(f2);
    }

    /* renamed from: v */
    public boolean m11933v() {
        return this.f7313c.m11723N();
    }

    /* renamed from: w */
    public int m11934w() {
        return this.f7313c.m11724O();
    }

    /* renamed from: x */
    public int m11935x() {
        String m11719J = this.f7313c.m11719J();
        if ("skip-with-time-skip-btn".equals(this.f7314d.m11694b()) || "skip".equals(this.f7314d.m11694b()) || TextUtils.equals("skip-with-countdowns-skip-btn", this.f7314d.m11694b())) {
            return 6;
        }
        if (!"skip-with-time-countdown".equals(this.f7314d.m11694b()) && !"skip-with-time".equals(this.f7314d.m11694b())) {
            if (this.f7311a == 10 && TextUtils.equals(this.f7313c.m11720K(), CampaignEx.JSON_NATIVE_VIDEO_CLICK)) {
                return 5;
            }
            if (m11880ab() && m11881ac()) {
                return 0;
            }
            if (m11880ab()) {
                return 7;
            }
            if ("feedback-dislike".equals(this.f7314d.m11694b())) {
                return 3;
            }
            if (!TextUtils.isEmpty(m11719J) && !m11719J.equals("none")) {
                if (m11719J.equals("video") || (this.f7314d.m11691a() == 7 && TextUtils.equals(m11719J, "normal"))) {
                    return (C2172d.m11569b() && this.f7314d.m11700e() != null && this.f7314d.m11700e().m11745aC()) ? 11 : 4;
                }
                if (m11719J.equals("normal")) {
                    return 1;
                }
                return (m11719J.equals("creative") || "slide".equals(this.f7313c.m11720K())) ? 2 : 0;
            }
        }
        return 0;
    }

    /* renamed from: ab */
    private boolean m11880ab() {
        return (C2172d.m11569b() && (this.f7314d.m11694b().contains("logo-union") || this.f7314d.m11694b().contains("logounion") || this.f7314d.m11694b().contains("logoad"))) || "logo-union".equals(this.f7314d.m11694b()) || "logounion".equals(this.f7314d.m11694b()) || "logoad".equals(this.f7314d.m11694b());
    }

    /* renamed from: y */
    public int m11936y() {
        return m11879a(this.f7313c.m11870w());
    }

    /* renamed from: z */
    public double m11937z() {
        return this.f7313c.m11815h();
    }

    /* renamed from: A */
    public int m11883A() {
        return this.f7313c.m11784c();
    }

    /* renamed from: B */
    public int m11884B() {
        return this.f7313c.m11777b();
    }

    /* renamed from: C */
    public int m11885C() {
        return this.f7313c.m11798e();
    }

    /* renamed from: D */
    public int m11886D() {
        return this.f7313c.m11791d();
    }

    /* renamed from: E */
    public int m11887E() {
        return this.f7313c.m11820i();
    }

    /* renamed from: F */
    public String m11888F() {
        return this.f7313c.m11825j();
    }

    /* renamed from: G */
    public String m11889G() {
        return this.f7313c.m11720K();
    }

    /* renamed from: ac */
    private boolean m11881ac() {
        if (C2172d.m11569b()) {
            return false;
        }
        return (!TextUtils.isEmpty(this.f7312b) && this.f7312b.contains("adx:")) || C2218j.m12044b();
    }

    /* renamed from: a */
    public static int m11879a(String str) {
        String[] split;
        if (TextUtils.isEmpty(str)) {
            return ViewCompat.MEASURED_STATE_MASK;
        }
        if (str.equals(C7198a.h.f17577T)) {
            return 0;
        }
        if (str.charAt(0) == '#' && str.length() == 7) {
            return Color.parseColor(str);
        }
        if (str.charAt(0) == '#' && str.length() == 9) {
            return Color.parseColor(str);
        }
        return (str.startsWith("rgba") && (split = str.substring(str.indexOf("(") + 1, str.indexOf(")")).split(",")) != null && split.length == 4) ? (((int) ((Float.parseFloat(split[3]) * 255.0f) + 0.5f)) << 24) | (((int) Float.parseFloat(split[0])) << 16) | (((int) Float.parseFloat(split[1])) << 8) | ((int) Float.parseFloat(split[2])) | 0 : ViewCompat.MEASURED_STATE_MASK;
    }

    /* renamed from: b */
    public static float[] m11882b(String str) {
        String[] split = str.substring(str.indexOf("(") + 1, str.indexOf(")")).split(",");
        return (split == null || split.length != 4) ? new float[]{0.0f, 0.0f, 0.0f, 0.0f} : new float[]{Float.parseFloat(split[0]), Float.parseFloat(split[1]), Float.parseFloat(split[2]), Float.parseFloat(split[3])};
    }

    /* renamed from: a */
    public boolean m11911a(int i2) {
        C2203e c2203e = this.f7314d;
        if (c2203e == null) {
            return false;
        }
        if (i2 == 1) {
            this.f7313c = c2203e.m11702g();
        } else {
            this.f7313c = c2203e.m11700e();
        }
        return this.f7313c != null;
    }

    /* renamed from: H */
    public boolean m11890H() {
        return this.f7313c.m11757ag();
    }

    /* renamed from: I */
    public int m11891I() {
        return this.f7313c.m11759ai();
    }

    /* renamed from: J */
    public int m11892J() {
        return this.f7313c.m11758ah();
    }

    /* renamed from: K */
    public String m11893K() {
        return this.f7313c.m11718I();
    }

    /* renamed from: L */
    public int m11894L() {
        return this.f7313c.m11810g();
    }

    /* renamed from: M */
    public int m11895M() {
        return this.f7313c.m11774ax();
    }

    /* renamed from: N */
    public int m11896N() {
        return this.f7313c.m11746aD();
    }

    /* renamed from: O */
    public int m11897O() {
        return this.f7313c.m11768ar();
    }

    /* renamed from: P */
    public int m11898P() {
        return this.f7313c.m11767aq();
    }

    /* renamed from: Q */
    public boolean m11899Q() {
        return this.f7313c.m11769as();
    }

    /* renamed from: R */
    public String m11900R() {
        return this.f7313c.m11707B();
    }

    /* renamed from: S */
    public String m11901S() {
        return this.f7313c.m11770at();
    }

    /* renamed from: T */
    public String m11902T() {
        return this.f7313c.m11747aE();
    }

    /* renamed from: U */
    public boolean m11903U() {
        return this.f7313c.m11840m();
    }

    /* renamed from: V */
    public boolean m11904V() {
        return this.f7313c.m11712D();
    }

    /* renamed from: W */
    public String m11905W() {
        return this.f7313c.m11709C();
    }

    /* renamed from: X */
    public int m11906X() {
        return this.f7313c.m11713E();
    }

    /* renamed from: Y */
    public int m11907Y() {
        return this.f7313c.m11715F();
    }

    /* renamed from: Z */
    public double m11908Z() {
        return this.f7313c.m11716G();
    }

    /* renamed from: aa */
    public double m11912aa() {
        return this.f7313c.m11717H();
    }
}

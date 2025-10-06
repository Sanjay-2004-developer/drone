package com.bytedance.sdk.component.adexpress.dynamic.b;

import android.graphics.Color;
import android.text.TextUtils;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import com.bytedance.sdk.component.adexpress.dynamic.c.j;
import com.ironsource.sdk.constants.a;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;

/* compiled from: DynamicLayoutNativeValue.java */
/* loaded from: classes2.dex */
public class g {

    /* renamed from: a, reason: collision with root package name */
    public int f2689a;

    /* renamed from: b, reason: collision with root package name */
    public String f2690b;

    /* renamed from: c, reason: collision with root package name */
    private f f2691c;

    /* renamed from: d, reason: collision with root package name */
    private e f2692d;

    /* renamed from: e, reason: collision with root package name */
    private String f2693e;

    public g(e eVar) {
        this.f2692d = eVar;
        this.f2689a = eVar.a();
        this.f2690b = eVar.c();
        this.f2693e = eVar.d();
        if (com.bytedance.sdk.component.adexpress.d.c() == 1) {
            this.f2691c = eVar.g();
        } else {
            this.f2691c = eVar.e();
        }
        if (com.bytedance.sdk.component.adexpress.d.b()) {
            this.f2691c = eVar.e();
        }
    }

    public int a() {
        return (int) this.f2691c.n();
    }

    public int b() {
        return (int) this.f2691c.q();
    }

    public int c() {
        return (int) this.f2691c.o();
    }

    public int d() {
        return (int) this.f2691c.p();
    }

    public float e() {
        return this.f2691c.r();
    }

    public String f() {
        return this.f2689a == 0 ? this.f2690b : "";
    }

    public int g() {
        return a(this.f2691c.v());
    }

    public int h() {
        String u = this.f2691c.u();
        if (TtmlNode.LEFT.equals(u)) {
            return 17;
        }
        if (TtmlNode.CENTER.equals(u)) {
            return 4;
        }
        return TtmlNode.RIGHT.equals(u) ? 3 : 2;
    }

    public int i() {
        int h2 = h();
        if (h2 == 4) {
            return 17;
        }
        return h2 == 3 ? GravityCompat.END : GravityCompat.START;
    }

    public String j() {
        int i2 = this.f2689a;
        return (i2 == 2 || i2 == 13) ? this.f2690b : "";
    }

    public String k() {
        return this.f2689a == 1 ? this.f2690b : "";
    }

    public String l() {
        return this.f2693e;
    }

    public double m() {
        if (this.f2689a == 11) {
            try {
                return !com.bytedance.sdk.component.adexpress.d.b() ? (int) r0 : Double.parseDouble(this.f2690b);
            } catch (NumberFormatException unused) {
            }
        }
        return -1.0d;
    }

    public double n() {
        return this.f2691c.s();
    }

    public float o() {
        return this.f2691c.k();
    }

    public int p() {
        return a(this.f2691c.y());
    }

    public float q() {
        return this.f2691c.l();
    }

    public int r() {
        return this.f2691c.ay();
    }

    public int s() {
        return this.f2691c.aA();
    }

    public boolean t() {
        return this.f2691c.az();
    }

    public String u() {
        return this.f2691c.x();
    }

    public void a(float f2) {
        this.f2691c.a(f2);
    }

    public boolean v() {
        return this.f2691c.N();
    }

    public int w() {
        return this.f2691c.O();
    }

    public int x() {
        String J = this.f2691c.J();
        if ("skip-with-time-skip-btn".equals(this.f2692d.b()) || "skip".equals(this.f2692d.b()) || TextUtils.equals("skip-with-countdowns-skip-btn", this.f2692d.b())) {
            return 6;
        }
        if (!"skip-with-time-countdown".equals(this.f2692d.b()) && !"skip-with-time".equals(this.f2692d.b())) {
            if (this.f2689a == 10 && TextUtils.equals(this.f2691c.K(), CampaignEx.JSON_NATIVE_VIDEO_CLICK)) {
                return 5;
            }
            if (ab() && ac()) {
                return 0;
            }
            if (ab()) {
                return 7;
            }
            if ("feedback-dislike".equals(this.f2692d.b())) {
                return 3;
            }
            if (!TextUtils.isEmpty(J) && !J.equals("none")) {
                if (J.equals("video") || (this.f2692d.a() == 7 && TextUtils.equals(J, "normal"))) {
                    return (com.bytedance.sdk.component.adexpress.d.b() && this.f2692d.e() != null && this.f2692d.e().aC()) ? 11 : 4;
                }
                if (J.equals("normal")) {
                    return 1;
                }
                return (J.equals("creative") || "slide".equals(this.f2691c.K())) ? 2 : 0;
            }
        }
        return 0;
    }

    private boolean ab() {
        return (com.bytedance.sdk.component.adexpress.d.b() && (this.f2692d.b().contains("logo-union") || this.f2692d.b().contains("logounion") || this.f2692d.b().contains("logoad"))) || "logo-union".equals(this.f2692d.b()) || "logounion".equals(this.f2692d.b()) || "logoad".equals(this.f2692d.b());
    }

    public int y() {
        return a(this.f2691c.w());
    }

    public double z() {
        return this.f2691c.h();
    }

    public int A() {
        return this.f2691c.c();
    }

    public int B() {
        return this.f2691c.b();
    }

    public int C() {
        return this.f2691c.e();
    }

    public int D() {
        return this.f2691c.d();
    }

    public int E() {
        return this.f2691c.i();
    }

    public String F() {
        return this.f2691c.j();
    }

    public String G() {
        return this.f2691c.K();
    }

    private boolean ac() {
        if (com.bytedance.sdk.component.adexpress.d.b()) {
            return false;
        }
        return (!TextUtils.isEmpty(this.f2690b) && this.f2690b.contains("adx:")) || j.b();
    }

    public static int a(String str) {
        String[] split;
        if (TextUtils.isEmpty(str)) {
            return ViewCompat.MEASURED_STATE_MASK;
        }
        if (str.equals(a.h.T)) {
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

    public static float[] b(String str) {
        String[] split = str.substring(str.indexOf("(") + 1, str.indexOf(")")).split(",");
        return (split == null || split.length != 4) ? new float[]{0.0f, 0.0f, 0.0f, 0.0f} : new float[]{Float.parseFloat(split[0]), Float.parseFloat(split[1]), Float.parseFloat(split[2]), Float.parseFloat(split[3])};
    }

    public boolean a(int i2) {
        e eVar = this.f2692d;
        if (eVar == null) {
            return false;
        }
        if (i2 == 1) {
            this.f2691c = eVar.g();
        } else {
            this.f2691c = eVar.e();
        }
        return this.f2691c != null;
    }

    public boolean H() {
        return this.f2691c.ag();
    }

    public int I() {
        return this.f2691c.ai();
    }

    public int J() {
        return this.f2691c.ah();
    }

    public String K() {
        return this.f2691c.I();
    }

    public int L() {
        return this.f2691c.g();
    }

    public int M() {
        return this.f2691c.ax();
    }

    public int N() {
        return this.f2691c.aD();
    }

    public int O() {
        return this.f2691c.ar();
    }

    public int P() {
        return this.f2691c.aq();
    }

    public boolean Q() {
        return this.f2691c.as();
    }

    public String R() {
        return this.f2691c.B();
    }

    public String S() {
        return this.f2691c.at();
    }

    public String T() {
        return this.f2691c.aE();
    }

    public boolean U() {
        return this.f2691c.m();
    }

    public boolean V() {
        return this.f2691c.D();
    }

    public String W() {
        return this.f2691c.C();
    }

    public int X() {
        return this.f2691c.E();
    }

    public int Y() {
        return this.f2691c.F();
    }

    public double Z() {
        return this.f2691c.G();
    }

    public double aa() {
        return this.f2691c.H();
    }
}

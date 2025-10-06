package com.bytedance.sdk.openadsdk.component.reward.a;

import android.os.Message;
import android.view.View;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.core.model.o;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.model.t;
import com.bytedance.sdk.openadsdk.utils.ad;
import com.ironsource.sdk.constants.a;
import org.json.JSONObject;

/* compiled from: RewardFullEndCardManager.java */
/* loaded from: classes2.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    private final a f5246a;

    /* renamed from: b, reason: collision with root package name */
    private final com.bytedance.sdk.openadsdk.component.reward.view.b f5247b;

    public e(a aVar) {
        this.f5246a = aVar;
        this.f5247b = new com.bytedance.sdk.openadsdk.component.reward.view.b(aVar);
    }

    public void a() {
        this.f5247b.a();
    }

    public void b() {
        this.f5247b.c();
    }

    public void a(com.bytedance.sdk.openadsdk.core.b.e eVar) {
        this.f5247b.a(eVar);
    }

    public void a(boolean z, boolean z2, boolean z3, com.bytedance.sdk.openadsdk.component.reward.b.b bVar, int i2) {
        com.bytedance.sdk.component.utils.l.b("TTAD.RFEndM", "showEndCard() called with: isSkip = [" + z + "], force = [" + z2 + "], isFromLandingPage = [" + z3 + "], mAdType = [" + bVar + a.i.f11176e);
        if (this.f5246a.V.isFinishing() || bVar == null) {
            return;
        }
        this.f5246a.T.l();
        if (z2) {
            this.f5246a.z.set(true);
        }
        if (!this.f5246a.A.get() && !o.g(this.f5246a.f5216a) && (!o.b(this.f5246a.f5216a) || !this.f5246a.z.get() || !this.f5246a.B.get())) {
            if (o.b(this.f5246a.f5216a) && z3) {
                return;
            }
            if ((o.b(this.f5246a.f5216a) || o.c(this.f5246a.f5216a)) && this.f5246a.R != null) {
                this.f5246a.R.c(false);
                bVar.p();
                return;
            }
        }
        if (this.f5246a.V.isDestroyed() || this.f5246a.V.isFinishing()) {
            return;
        }
        if (this.f5246a.f5216a.bd()) {
            this.f5246a.V.finish();
            return;
        }
        this.f5246a.G.m();
        this.f5246a.Q.z();
        this.f5246a.v.set(false);
        this.f5246a.w.set(false);
        this.f5246a.N.a();
        this.f5246a.R.a(!this.f5246a.f5234s && this.f5246a.f5216a.an());
        if (this.f5246a.u.getAndSet(true)) {
            return;
        }
        if (t.b(this.f5246a.f5216a)) {
            com.bytedance.sdk.openadsdk.b.c.a(this.f5246a.f5216a, this.f5246a.f5222g, z, z2, z3, this.f5246a.V.isFinishing(), i2);
        }
        if (this.f5246a.V.p() && t.b(this.f5246a.f5216a) && z) {
            this.f5246a.R.d(true);
        }
        if (t.b(this.f5246a.f5216a)) {
            this.f5246a.R.c(true);
        }
        g();
        if (t.k(this.f5246a.f5216a)) {
            return;
        }
        this.f5246a.C.set(z);
        bVar.o();
        if (this.f5246a.f5216a.at()) {
            this.f5246a.R.d(false);
        } else {
            this.f5246a.R.d(t.k(this.f5246a.f5216a));
        }
        this.f5246a.R.c(t.b(this.f5246a.f5216a));
        if (this.f5246a.V.p() && t.b(this.f5246a.f5216a) && z) {
            this.f5246a.R.d(true);
        }
        this.f5246a.Q.A();
        if (this.f5246a.T.f5751o != null) {
            this.f5246a.T.f5751o.d();
        }
        this.f5246a.T.c();
        if (this.f5246a.J != null) {
            this.f5246a.J.f();
        }
        if (q.a(this.f5246a.f5216a) || this.f5246a.Q.H() || (!q.a(this.f5246a.f5216a, this.f5246a.Q.p(), this.f5246a.I.d(), this.f5246a.Q.B()) && !t.b(this.f5246a.f5216a))) {
            d();
            return;
        }
        if (!q.b(this.f5246a.f5216a) && !t.b(this.f5246a.f5216a)) {
            com.bytedance.sdk.component.utils.l.b("TTAD.RFEndM", "TimeTrackLog report Success from Android");
            this.f5246a.Q.a(true, 0, (String) null);
        }
        this.f5246a.Q.a(0.0f);
        this.f5246a.T.a(0.0f);
        this.f5246a.Q.b(0);
        this.f5246a.Q.I();
        if (this.f5246a.f5234s) {
            ad.a((View) bVar.f5433n, 0);
            this.f5246a.T.f(8);
        }
        if (t.b(this.f5246a.f5216a)) {
            int ar = this.f5246a.f5216a.ar();
            if (t.k(this.f5246a.f5216a)) {
                ar = (this.f5246a.f5216a.aq() + 1) * 1000;
            }
            com.bytedance.sdk.component.utils.l.b("TTAD.RFEndM", "showEndCard1: cT=" + ar);
            if (ar == -1) {
                if (t.c(this.f5246a.f5216a)) {
                    bVar.x();
                } else {
                    bVar.p();
                }
            } else if (ar >= 0) {
                if (t.c(this.f5246a.f5216a)) {
                    this.f5246a.X.sendEmptyMessageDelayed(1, ar);
                } else {
                    this.f5246a.X.sendEmptyMessageDelayed(600, ar);
                }
            }
        } else {
            a(bVar);
        }
        this.f5246a.X.sendEmptyMessageDelayed(500, 100L);
        this.f5246a.Q.a(this.f5246a.f5219d, true);
        this.f5246a.Q.c(true);
        this.f5246a.T.d(8);
        this.f5246a.T.g();
        this.f5246a.Q.b(true);
        this.f5246a.Q.j().a("prerender_page_show", (JSONObject) null);
    }

    public boolean a(com.bytedance.sdk.openadsdk.component.reward.b.b bVar) {
        this.f5246a.t = f();
        com.bytedance.sdk.component.utils.l.b("TTAD.RFEndM", "showEndCard: cT2=" + this.f5246a.t);
        if (this.f5246a.f5216a.d()) {
            return false;
        }
        if (this.f5246a.t == -1) {
            if (t.c(this.f5246a.f5216a) && this.f5246a.Q.p()) {
                bVar.x();
                return true;
            }
            bVar.p();
            return true;
        }
        if (this.f5246a.t < 0) {
            return true;
        }
        Message obtain = Message.obtain();
        obtain.what = 700;
        obtain.arg1 = this.f5246a.t;
        this.f5246a.X.sendMessage(obtain);
        return true;
    }

    private int f() {
        int as = this.f5246a.f5216a.as();
        if (as <= 5000 && as >= 0) {
            if (as < 1000) {
                as += 1000;
            }
            int a2 = com.bytedance.sdk.openadsdk.core.o.d().a(this.f5246a.f5216a.aZ());
            if (a2 <= 5000 && a2 >= 0) {
                if (a2 < 1000) {
                    a2 += 1000;
                }
                return Math.min(as, a2);
            }
        }
        return -1;
    }

    private void g() {
        if (t.l(this.f5246a.f5216a) && this.f5246a.f5219d) {
            this.f5246a.R.b(true);
            this.f5246a.O.a(true);
        }
    }

    public void c() {
        this.f5247b.d();
    }

    public void d() {
        if (!q.b(this.f5246a.f5216a)) {
            com.bytedance.sdk.component.utils.l.b("TTAD.RFEndM", "TimeTrackLog report 408 from backup page");
            this.f5246a.Q.a(false, TTAdConstant.DOWNLOAD_URL_CODE, "end_card_timeout");
        }
        this.f5246a.Q.C();
        this.f5246a.Q.b(8);
        if (this.f5246a.f5234s) {
            ad.a((View) this.f5246a.Y.f5433n, 8);
            this.f5246a.T.f(0);
        }
        this.f5246a.T.d(8);
        if (this.f5246a.f5216a.at()) {
            if (!this.f5247b.a(this.f5246a.G)) {
                this.f5246a.V.finish();
            }
        } else {
            this.f5247b.b();
        }
        this.f5246a.T.g();
        a(this.f5246a.Y);
        this.f5246a.R.c(false);
        this.f5246a.L.a(this.f5246a.V.o());
    }

    public boolean e() {
        com.bytedance.sdk.openadsdk.component.reward.view.b bVar = this.f5247b;
        if (bVar != null) {
            return bVar.e();
        }
        return false;
    }
}

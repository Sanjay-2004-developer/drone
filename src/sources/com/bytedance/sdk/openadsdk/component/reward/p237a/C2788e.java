package com.bytedance.sdk.openadsdk.component.reward.p237a;

import android.os.Message;
import android.view.View;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.component.reward.p238b.AbstractC2800b;
import com.bytedance.sdk.openadsdk.component.reward.view.C2839b;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.core.model.C2942o;
import com.bytedance.sdk.openadsdk.core.model.C2947t;
import com.bytedance.sdk.openadsdk.core.p240b.AbstractC2860e;
import com.bytedance.sdk.openadsdk.p221b.C2703c;
import com.bytedance.sdk.openadsdk.utils.C3165ad;
import com.ironsource.sdk.constants.C7198a;
import org.json.JSONObject;

/* compiled from: RewardFullEndCardManager.java */
/* renamed from: com.bytedance.sdk.openadsdk.component.reward.a.e */
/* loaded from: classes2.dex */
public class C2788e {

    /* renamed from: a */
    private final C2784a f10131a;

    /* renamed from: b */
    private final C2839b f10132b;

    public C2788e(C2784a c2784a) {
        this.f10131a = c2784a;
        this.f10132b = new C2839b(c2784a);
    }

    /* renamed from: a */
    public void m14739a() {
        this.f10132b.m15328a();
    }

    /* renamed from: b */
    public void m14743b() {
        this.f10132b.m15332c();
    }

    /* renamed from: a */
    public void m14740a(AbstractC2860e abstractC2860e) {
        this.f10132b.m15329a(abstractC2860e);
    }

    /* renamed from: a */
    public void m14741a(boolean z, boolean z2, boolean z3, AbstractC2800b abstractC2800b, int i2) {
        C2528l.m13477b("TTAD.RFEndM", "showEndCard() called with: isSkip = [" + z + "], force = [" + z2 + "], isFromLandingPage = [" + z3 + "], mAdType = [" + abstractC2800b + C7198a.i.f17669e);
        if (this.f10131a.f10090V.isFinishing() || abstractC2800b == null) {
            return;
        }
        this.f10131a.f10088T.m15383l();
        if (z2) {
            this.f10131a.f10119z.set(true);
        }
        if (!this.f10131a.f10069A.get() && !C2942o.m16160g(this.f10131a.f10094a) && (!C2942o.m16150b(this.f10131a.f10094a) || !this.f10131a.f10119z.get() || !this.f10131a.f10070B.get())) {
            if (C2942o.m16150b(this.f10131a.f10094a) && z3) {
                return;
            }
            if ((C2942o.m16150b(this.f10131a.f10094a) || C2942o.m16152c(this.f10131a.f10094a)) && this.f10131a.f10086R != null) {
                this.f10131a.f10086R.m14848c(false);
                abstractC2800b.m15082p();
                return;
            }
        }
        if (this.f10131a.f10090V.isDestroyed() || this.f10131a.f10090V.isFinishing()) {
            return;
        }
        if (this.f10131a.f10094a.mo16337bd()) {
            this.f10131a.f10090V.finish();
            return;
        }
        this.f10131a.f10075G.m14907m();
        this.f10131a.f10085Q.m15022z();
        this.f10131a.f10115v.set(false);
        this.f10131a.f10116w.set(false);
        this.f10131a.f10082N.m14727a();
        this.f10131a.f10086R.m14843a(!this.f10131a.f10112s && this.f10131a.f10094a.mo16314an());
        if (this.f10131a.f10114u.getAndSet(true)) {
            return;
        }
        if (C2947t.m16460b(this.f10131a.f10094a)) {
            C2703c.m14227a(this.f10131a.f10094a, this.f10131a.f10100g, z, z2, z3, this.f10131a.f10090V.isFinishing(), i2);
        }
        if (this.f10131a.f10090V.mo13769p() && C2947t.m16460b(this.f10131a.f10094a) && z) {
            this.f10131a.f10086R.m14850d(true);
        }
        if (C2947t.m16460b(this.f10131a.f10094a)) {
            this.f10131a.f10086R.m14848c(true);
        }
        m14738g();
        if (C2947t.m16469k(this.f10131a.f10094a)) {
            return;
        }
        this.f10131a.f10071C.set(z);
        abstractC2800b.m15081o();
        if (this.f10131a.f10094a.mo16320at()) {
            this.f10131a.f10086R.m14850d(false);
        } else {
            this.f10131a.f10086R.m14850d(C2947t.m16469k(this.f10131a.f10094a));
        }
        this.f10131a.f10086R.m14848c(C2947t.m16460b(this.f10131a.f10094a));
        if (this.f10131a.f10090V.mo13769p() && C2947t.m16460b(this.f10131a.f10094a) && z) {
            this.f10131a.f10086R.m14850d(true);
        }
        this.f10131a.f10085Q.m14971A();
        if (this.f10131a.f10088T.f10683o != null) {
            this.f10131a.f10088T.f10683o.m16192d();
        }
        this.f10131a.f10088T.m15370c();
        if (this.f10131a.f10078J != null) {
            this.f10131a.f10078J.m15347f();
        }
        if (AbstractC2944q.m16206a(this.f10131a.f10094a) || this.f10131a.f10085Q.m14978H() || (!AbstractC2944q.m16207a(this.f10131a.f10094a, this.f10131a.f10085Q.m15012p(), this.f10131a.f10077I.m14788d(), this.f10131a.f10085Q.m14972B()) && !C2947t.m16460b(this.f10131a.f10094a))) {
            m14745d();
            return;
        }
        if (!AbstractC2944q.m16210b(this.f10131a.f10094a) && !C2947t.m16460b(this.f10131a.f10094a)) {
            C2528l.m13477b("TTAD.RFEndM", "TimeTrackLog report Success from Android");
            this.f10131a.f10085Q.m14991a(true, 0, (String) null);
        }
        this.f10131a.f10085Q.m14981a(0.0f);
        this.f10131a.f10088T.m15361a(0.0f);
        this.f10131a.f10085Q.m14994b(0);
        this.f10131a.f10085Q.m14979I();
        if (this.f10131a.f10112s) {
            C3165ad.m18358a((View) abstractC2800b.f10356n, 0);
            this.f10131a.f10088T.m15377f(8);
        }
        if (C2947t.m16460b(this.f10131a.f10094a)) {
            int mo16318ar = this.f10131a.f10094a.mo16318ar();
            if (C2947t.m16469k(this.f10131a.f10094a)) {
                mo16318ar = (this.f10131a.f10094a.mo16317aq() + 1) * 1000;
            }
            C2528l.m13477b("TTAD.RFEndM", "showEndCard1: cT=" + mo16318ar);
            if (mo16318ar == -1) {
                if (C2947t.m16461c(this.f10131a.f10094a)) {
                    abstractC2800b.m15090x();
                } else {
                    abstractC2800b.m15082p();
                }
            } else if (mo16318ar >= 0) {
                if (C2947t.m16461c(this.f10131a.f10094a)) {
                    this.f10131a.f10092X.sendEmptyMessageDelayed(1, mo16318ar);
                } else {
                    this.f10131a.f10092X.sendEmptyMessageDelayed(600, mo16318ar);
                }
            }
        } else {
            m14742a(abstractC2800b);
        }
        this.f10131a.f10092X.sendEmptyMessageDelayed(500, 100L);
        this.f10131a.f10085Q.m14992a(this.f10131a.f10097d, true);
        this.f10131a.f10085Q.m14997c(true);
        this.f10131a.f10088T.m15373d(8);
        this.f10131a.f10088T.m15378g();
        this.f10131a.f10085Q.m14996b(true);
        this.f10131a.f10085Q.m15006j().mo17576a("prerender_page_show", (JSONObject) null);
    }

    /* renamed from: a */
    public boolean m14742a(AbstractC2800b abstractC2800b) {
        this.f10131a.f10113t = m14737f();
        C2528l.m13477b("TTAD.RFEndM", "showEndCard: cT2=" + this.f10131a.f10113t);
        if (this.f10131a.f10094a.mo16365d()) {
            return false;
        }
        if (this.f10131a.f10113t == -1) {
            if (C2947t.m16461c(this.f10131a.f10094a) && this.f10131a.f10085Q.m15012p()) {
                abstractC2800b.m15090x();
                return true;
            }
            abstractC2800b.m15082p();
            return true;
        }
        if (this.f10131a.f10113t < 0) {
            return true;
        }
        Message obtain = Message.obtain();
        obtain.what = 700;
        obtain.arg1 = this.f10131a.f10113t;
        this.f10131a.f10092X.sendMessage(obtain);
        return true;
    }

    /* renamed from: f */
    private int m14737f() {
        int mo16319as = this.f10131a.f10094a.mo16319as();
        if (mo16319as <= 5000 && mo16319as >= 0) {
            if (mo16319as < 1000) {
                mo16319as += 1000;
            }
            int mo16859a = C2985o.m16727d().mo16859a(this.f10131a.f10094a.mo16300aZ());
            if (mo16859a <= 5000 && mo16859a >= 0) {
                if (mo16859a < 1000) {
                    mo16859a += 1000;
                }
                return Math.min(mo16319as, mo16859a);
            }
        }
        return -1;
    }

    /* renamed from: g */
    private void m14738g() {
        if (C2947t.m16470l(this.f10131a.f10094a) && this.f10131a.f10097d) {
            this.f10131a.f10086R.m14846b(true);
            this.f10131a.f10083O.m17747a(true);
        }
    }

    /* renamed from: c */
    public void m14744c() {
        this.f10132b.m15333d();
    }

    /* renamed from: d */
    public void m14745d() {
        if (!AbstractC2944q.m16210b(this.f10131a.f10094a)) {
            C2528l.m13477b("TTAD.RFEndM", "TimeTrackLog report 408 from backup page");
            this.f10131a.f10085Q.m14991a(false, TTAdConstant.DOWNLOAD_URL_CODE, "end_card_timeout");
        }
        this.f10131a.f10085Q.m14973C();
        this.f10131a.f10085Q.m14994b(8);
        if (this.f10131a.f10112s) {
            C3165ad.m18358a((View) this.f10131a.f10093Y.f10356n, 8);
            this.f10131a.f10088T.m15377f(0);
        }
        this.f10131a.f10088T.m15373d(8);
        if (this.f10131a.f10094a.mo16320at()) {
            if (!this.f10132b.m15330a(this.f10131a.f10075G)) {
                this.f10131a.f10090V.finish();
            }
        } else {
            this.f10132b.m15331b();
        }
        this.f10131a.f10088T.m15378g();
        m14742a(this.f10131a.f10093Y);
        this.f10131a.f10086R.m14848c(false);
        this.f10131a.f10080L.m14815a(this.f10131a.f10090V.mo13768o());
    }

    /* renamed from: e */
    public boolean m14746e() {
        C2839b c2839b = this.f10132b;
        if (c2839b != null) {
            return c2839b.m15334e();
        }
        return false;
    }
}

package sg.bigo.ads.p447ad.p450b;

import android.app.Activity;
import sg.bigo.ads.api.VideoController;
import sg.bigo.ads.common.p470k.C9080a;
import sg.bigo.ads.core.p498d.C9252a;
import sg.bigo.ads.p447ad.interstitial.AbstractC8955a;
import sg.bigo.ads.p447ad.interstitial.AdCountDownButton;
import sg.bigo.ads.p447ad.interstitial.C8977o;
import sg.bigo.ads.p447ad.interstitial.C8979q;
import sg.bigo.ads.p447ad.p450b.DialogC8941a;

/* renamed from: sg.bigo.ads.ad.b.b */
/* loaded from: classes4.dex */
class C8942b extends C8979q {

    /* renamed from: B */
    protected C8943c f25331B;

    /* renamed from: E */
    private boolean f25332E;

    /* renamed from: F */
    private boolean f25333F;

    protected C8942b(Activity activity) {
        super(activity);
        this.f25332E = true;
        this.f25333F = false;
    }

    @Override // sg.bigo.ads.p447ad.interstitial.AbstractC8965c, sg.bigo.ads.controller.p487f.AbstractC9194b, sg.bigo.ads.api.core.BaseAdActivityImpl
    /* renamed from: A */
    public final void mo29587A() {
        super.mo29587A();
        if (this.f25579v == 0) {
            return;
        }
        if (this.f25579v instanceof C8943c) {
            this.f25331B = (C8943c) this.f25579v;
        }
        if (this.f25331B == null || !m29885L()) {
            m29806a("Illegal video content.");
        }
    }

    @Override // sg.bigo.ads.p447ad.interstitial.AbstractC8965c, sg.bigo.ads.controller.p487f.AbstractC9194b, sg.bigo.ads.api.core.BaseAdActivityImpl
    /* renamed from: F */
    public final void mo29588F() {
        if (this.f25332E && ((AbstractC8955a) this).f25447a == 0) {
            mo29723a(true);
        }
    }

    @Override // sg.bigo.ads.p447ad.interstitial.AbstractC8973k
    /* renamed from: I */
    public final int mo29589I() {
        return this.f25450d.mo30028a("interstitial_video_style.video_play_page.icon_strategy") == 2 ? 2 : 1;
    }

    @Override // sg.bigo.ads.p447ad.interstitial.C8979q, sg.bigo.ads.p447ad.interstitial.AbstractC8955a
    /* renamed from: a */
    public final C8977o mo29590a() {
        C8977o mo29590a = super.mo29590a();
        if (!this.f25332E) {
            mo29590a.f25890b = 0;
            mo29590a.f25891c = -1;
        }
        return mo29590a;
    }

    @Override // sg.bigo.ads.p447ad.interstitial.C8979q, sg.bigo.ads.p447ad.interstitial.AbstractC8955a
    /* renamed from: a */
    public final void mo29591a(AdCountDownButton adCountDownButton) {
        super.mo29591a(adCountDownButton);
        adCountDownButton.setShowCloseButtonInCountdown(this.f25332E);
    }

    @Override // sg.bigo.ads.p447ad.interstitial.C8979q, sg.bigo.ads.p447ad.interstitial.AbstractC8955a
    /* renamed from: c */
    public final boolean mo29592c(boolean z) {
        if (this.f25463q && !this.f25333F) {
            this.f25581x.m29704c();
            C8943c c8943c = this.f25331B;
            if (c8943c != null) {
                this.f25333F = true;
                c8943c.m29599v();
            }
        } else if (this.f25332E && ((AbstractC8955a) this).f25447a == 0) {
            final VideoController K = m29884K();
            new DialogC8941a(this.f26047C).m29570a(new DialogC8941a.a() { // from class: sg.bigo.ads.ad.b.b.1

                /* renamed from: c */
                private int f25336c = -1;

                /* renamed from: d */
                private boolean f25337d = false;

                /* renamed from: e */
                private boolean f25338e = false;

                /* renamed from: d */
                private void m29596d() {
                    if (((AbstractC8955a) C8942b.this).f25447a == 3) {
                        C8942b.this.m29718a(this.f25336c);
                    }
                }

                @Override // sg.bigo.ads.p447ad.p450b.DialogC8941a.a
                /* renamed from: a */
                public final void mo29571a() {
                    this.f25336c = ((AbstractC8955a) C8942b.this).f25447a;
                    C8942b.this.m29718a(3);
                    VideoController videoController = K;
                    if (videoController != null && videoController.isPlaying()) {
                        K.pause();
                        this.f25337d = true;
                    }
                    if (C8942b.this.f25331B != null) {
                        C9252a.m31130a(C8942b.this.f25331B.mo29513o(), ((AbstractC8955a) C8942b.this).f25447a, 2);
                    }
                }

                @Override // sg.bigo.ads.p447ad.p450b.DialogC8941a.a
                /* renamed from: b */
                public final void mo29572b() {
                    VideoController videoController;
                    m29596d();
                    if (this.f25338e || !this.f25337d || (videoController = K) == null || !videoController.isPaused()) {
                        return;
                    }
                    K.play();
                }

                @Override // sg.bigo.ads.p447ad.p450b.DialogC8941a.a
                /* renamed from: c */
                public final void mo29573c() {
                    this.f25338e = true;
                    if (C8942b.this.f25464r != null && C8942b.this.f25464r.f25741u.m29875a()) {
                        m29596d();
                    } else if (!C8942b.this.f25452f && C8942b.this.f25450d.mo30028a("interstitial_video_style.video_play_page.skip_type") != 2) {
                        C8942b.this.m29803E();
                    } else {
                        m29596d();
                        C8942b.this.m29934b(6);
                    }
                }
            });
            return false;
        }
        return super.mo29592c(z);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001f, code lost:
    
        if (r5.f25450d.mo30028a("interstitial_video_style.style") != 2) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x0011, code lost:
    
        if (r5.f25451e.mo30028a("video_play_page.force_staying_time") != (-1)) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0022, code lost:
    
        r1 = false;
     */
    @Override // sg.bigo.ads.p447ad.interstitial.C8979q, sg.bigo.ads.p447ad.interstitial.AbstractC8955a, sg.bigo.ads.p447ad.interstitial.AbstractC8973k, sg.bigo.ads.p447ad.interstitial.AbstractC8965c
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void mo29593g() {
        /*
            r5 = this;
            sg.bigo.ads.api.a.j r0 = r5.f25451e
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L14
            boolean r0 = r5.f25332E
            sg.bigo.ads.api.a.j r3 = r5.f25451e
            java.lang.String r4 = "video_play_page.force_staying_time"
            int r3 = r3.mo30028a(r4)
            r4 = -1
            if (r3 == r4) goto L22
            goto L23
        L14:
            boolean r0 = r5.f25332E
            sg.bigo.ads.api.a.j r3 = r5.f25450d
            java.lang.String r4 = "interstitial_video_style.style"
            int r3 = r3.mo30028a(r4)
            r4 = 2
            if (r3 == r4) goto L22
            goto L23
        L22:
            r1 = 0
        L23:
            r0 = r0 & r1
            r5.f25332E = r0
            super.mo29593g()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: sg.bigo.ads.p447ad.p450b.C8942b.mo29593g():void");
    }

    @Override // sg.bigo.ads.p447ad.interstitial.C8979q, sg.bigo.ads.p447ad.interstitial.AbstractC8955a
    /* renamed from: i */
    public final void mo29594i() {
        super.mo29594i();
        this.f25581x.m29704c();
        C8943c c8943c = this.f25331B;
        if (c8943c == null || this.f25333F) {
            C9080a.m30532a(2, "", "Failed to claim reward because of null RewardVideoAd.");
        } else {
            this.f25333F = true;
            c8943c.m29599v();
        }
    }

    @Override // sg.bigo.ads.p447ad.interstitial.C8979q, sg.bigo.ads.p447ad.interstitial.AbstractC8955a, sg.bigo.ads.p447ad.interstitial.AbstractC8965c, sg.bigo.ads.p447ad.interstitial.AbstractC8967e.b
    /* renamed from: w */
    public final void mo29595w() {
        if (m29745y()) {
            m29742u();
        }
    }
}

package sg.bigo.ads.ad.b;

import android.app.Activity;
import sg.bigo.ads.ad.b.a;
import sg.bigo.ads.ad.interstitial.AdCountDownButton;
import sg.bigo.ads.ad.interstitial.o;
import sg.bigo.ads.ad.interstitial.q;
import sg.bigo.ads.api.VideoController;

/* loaded from: classes4.dex */
class b extends q {
    protected c B;
    private boolean E;
    private boolean F;

    protected b(Activity activity) {
        super(activity);
        this.E = true;
        this.F = false;
    }

    @Override // sg.bigo.ads.ad.interstitial.c, sg.bigo.ads.controller.f.b, sg.bigo.ads.api.core.BaseAdActivityImpl
    public final void A() {
        super.A();
        if (this.v == 0) {
            return;
        }
        if (this.v instanceof c) {
            this.B = (c) this.v;
        }
        if (this.B == null || !L()) {
            a("Illegal video content.");
        }
    }

    @Override // sg.bigo.ads.ad.interstitial.c, sg.bigo.ads.controller.f.b, sg.bigo.ads.api.core.BaseAdActivityImpl
    public final void F() {
        if (this.E && ((sg.bigo.ads.ad.interstitial.a) this).f17724a == 0) {
            a(true);
        }
    }

    @Override // sg.bigo.ads.ad.interstitial.k
    public final int I() {
        return this.f17727d.a("interstitial_video_style.video_play_page.icon_strategy") == 2 ? 2 : 1;
    }

    @Override // sg.bigo.ads.ad.interstitial.q, sg.bigo.ads.ad.interstitial.a
    public final o a() {
        o a2 = super.a();
        if (!this.E) {
            a2.f18138b = 0;
            a2.f18139c = -1;
        }
        return a2;
    }

    @Override // sg.bigo.ads.ad.interstitial.q, sg.bigo.ads.ad.interstitial.a
    public final void a(AdCountDownButton adCountDownButton) {
        super.a(adCountDownButton);
        adCountDownButton.setShowCloseButtonInCountdown(this.E);
    }

    @Override // sg.bigo.ads.ad.interstitial.q, sg.bigo.ads.ad.interstitial.a
    public final boolean c(boolean z) {
        if (this.f17740q && !this.F) {
            this.x.c();
            c cVar = this.B;
            if (cVar != null) {
                this.F = true;
                cVar.v();
            }
        } else if (this.E && ((sg.bigo.ads.ad.interstitial.a) this).f17724a == 0) {
            final VideoController K = K();
            new a(this.C).a(new a.InterfaceC0326a() { // from class: sg.bigo.ads.ad.b.b.1

                /* renamed from: c, reason: collision with root package name */
                private int f17626c = -1;

                /* renamed from: d, reason: collision with root package name */
                private boolean f17627d = false;

                /* renamed from: e, reason: collision with root package name */
                private boolean f17628e = false;

                private void d() {
                    if (((sg.bigo.ads.ad.interstitial.a) b.this).f17724a == 3) {
                        b.this.a(this.f17626c);
                    }
                }

                @Override // sg.bigo.ads.ad.b.a.InterfaceC0326a
                public final void a() {
                    this.f17626c = ((sg.bigo.ads.ad.interstitial.a) b.this).f17724a;
                    b.this.a(3);
                    VideoController videoController = K;
                    if (videoController != null && videoController.isPlaying()) {
                        K.pause();
                        this.f17627d = true;
                    }
                    if (b.this.B != null) {
                        sg.bigo.ads.core.d.a.a(b.this.B.o(), ((sg.bigo.ads.ad.interstitial.a) b.this).f17724a, 2);
                    }
                }

                @Override // sg.bigo.ads.ad.b.a.InterfaceC0326a
                public final void b() {
                    VideoController videoController;
                    d();
                    if (this.f17628e || !this.f17627d || (videoController = K) == null || !videoController.isPaused()) {
                        return;
                    }
                    K.play();
                }

                @Override // sg.bigo.ads.ad.b.a.InterfaceC0326a
                public final void c() {
                    this.f17628e = true;
                    if (b.this.f17741r != null && b.this.f17741r.u.a()) {
                        d();
                    } else if (!b.this.f17729f && b.this.f17727d.a("interstitial_video_style.video_play_page.skip_type") != 2) {
                        b.this.E();
                    } else {
                        d();
                        b.this.b(6);
                    }
                }
            });
            return false;
        }
        return super.c(z);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001f, code lost:
    
        if (r5.f17727d.a("interstitial_video_style.style") != 2) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x0011, code lost:
    
        if (r5.f17728e.a("video_play_page.force_staying_time") != (-1)) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0022, code lost:
    
        r1 = false;
     */
    @Override // sg.bigo.ads.ad.interstitial.q, sg.bigo.ads.ad.interstitial.a, sg.bigo.ads.ad.interstitial.k, sg.bigo.ads.ad.interstitial.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void g() {
        /*
            r5 = this;
            sg.bigo.ads.api.a.j r0 = r5.f17728e
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L14
            boolean r0 = r5.E
            sg.bigo.ads.api.a.j r3 = r5.f17728e
            java.lang.String r4 = "video_play_page.force_staying_time"
            int r3 = r3.a(r4)
            r4 = -1
            if (r3 == r4) goto L22
            goto L23
        L14:
            boolean r0 = r5.E
            sg.bigo.ads.api.a.j r3 = r5.f17727d
            java.lang.String r4 = "interstitial_video_style.style"
            int r3 = r3.a(r4)
            r4 = 2
            if (r3 == r4) goto L22
            goto L23
        L22:
            r1 = 0
        L23:
            r0 = r0 & r1
            r5.E = r0
            super.g()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: sg.bigo.ads.ad.b.b.g():void");
    }

    @Override // sg.bigo.ads.ad.interstitial.q, sg.bigo.ads.ad.interstitial.a
    public final void i() {
        super.i();
        this.x.c();
        c cVar = this.B;
        if (cVar == null || this.F) {
            sg.bigo.ads.common.k.a.a(2, "", "Failed to claim reward because of null RewardVideoAd.");
        } else {
            this.F = true;
            cVar.v();
        }
    }

    @Override // sg.bigo.ads.ad.interstitial.q, sg.bigo.ads.ad.interstitial.a, sg.bigo.ads.ad.interstitial.c, sg.bigo.ads.ad.interstitial.e.b
    public final void w() {
        if (y()) {
            u();
        }
    }
}

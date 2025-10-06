package sg.bigo.ads.core.adview;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.util.Pair;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import sg.bigo.ads.api.MediaView;
import sg.bigo.ads.api.VideoController;
import sg.bigo.ads.api.core.m;
import sg.bigo.ads.api.core.n;
import sg.bigo.ads.common.j;
import sg.bigo.ads.common.utils.u;
import sg.bigo.ads.common.view.AdImageView;
import sg.bigo.ads.core.f.a.p;
import sg.bigo.ads.core.player.d;

/* loaded from: classes4.dex */
public final class e extends c implements MediaView.a {

    /* renamed from: b, reason: collision with root package name */
    public sg.bigo.ads.core.player.b.b f19400b;

    /* renamed from: c, reason: collision with root package name */
    public AdImageView f19401c;

    /* renamed from: d, reason: collision with root package name */
    public Boolean f19402d;

    /* renamed from: e, reason: collision with root package name */
    public Boolean f19403e;

    /* renamed from: f, reason: collision with root package name */
    public VideoController f19404f;

    static class a implements VideoController {

        /* renamed from: a, reason: collision with root package name */
        private final sg.bigo.ads.core.player.b.b f19405a;

        /* renamed from: b, reason: collision with root package name */
        private VideoController.VideoLifeCallback f19406b;

        /* renamed from: c, reason: collision with root package name */
        private VideoController.c f19407c;

        /* renamed from: d, reason: collision with root package name */
        private VideoController.b f19408d;

        a(sg.bigo.ads.core.player.b.b bVar) {
            this.f19405a = bVar;
        }

        @Override // sg.bigo.ads.api.VideoController
        public final VideoController.b getLoadHTMLCallback() {
            return this.f19408d;
        }

        @Override // sg.bigo.ads.api.VideoController
        public final VideoController.c getProgressChangeListener() {
            return this.f19407c;
        }

        @Override // sg.bigo.ads.api.VideoController
        public final VideoController.VideoLifeCallback getVideoLifeCallback() {
            return this.f19406b;
        }

        @Override // sg.bigo.ads.api.VideoController
        public final boolean isMuted() {
            sg.bigo.ads.core.player.d unused;
            unused = d.a.f20031a;
            return this.f19405a.f19985f;
        }

        @Override // sg.bigo.ads.api.VideoController
        public final boolean isPaused() {
            sg.bigo.ads.core.player.d unused;
            unused = d.a.f20031a;
            return this.f19405a.getPlayStatus() == 3;
        }

        @Override // sg.bigo.ads.api.VideoController
        public final boolean isPlaying() {
            sg.bigo.ads.core.player.d unused;
            unused = d.a.f20031a;
            return this.f19405a.k();
        }

        @Override // sg.bigo.ads.api.VideoController
        public final void mute(boolean z) {
            sg.bigo.ads.core.player.d unused;
            unused = d.a.f20031a;
            this.f19405a.setMute(z);
        }

        @Override // sg.bigo.ads.api.VideoController
        public final void notifyResourceReady() {
            sg.bigo.ads.core.player.d unused;
            unused = d.a.f20031a;
            final sg.bigo.ads.core.player.b.b bVar = this.f19405a;
            if (bVar.f19987h == null || bVar.f19980a == null || !bVar.f19980a.isAvailable() || bVar.f19987h.aK()) {
                return;
            }
            sg.bigo.ads.common.f.c.a(bVar.f19986g);
            if (bVar.f19987h != null) {
                final String path = Uri.parse(j.b(bVar.f19987h.au())).getPath();
                sg.bigo.ads.common.f.c.a(3, new Runnable() { // from class: sg.bigo.ads.core.player.b.b.3

                    /* renamed from: a */
                    final /* synthetic */ String f20006a;

                    public AnonymousClass3(final String path2) {
                        r2 = path2;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        Bitmap a2 = sg.bigo.ads.common.utils.d.a(Uri.parse(r2).getPath());
                        sg.bigo.ads.common.k.a.a(0, 3, "VideoPlayView", "real video is download success, update img for Endpage:  ".concat(String.valueOf(a2)));
                        b.this.f19987h.a(new Pair<>(a2, 0));
                    }
                });
            }
            bVar.f19988i = true;
            sg.bigo.ads.common.k.a.a(0, 3, "VideoPlayView", "real video is download success, update media player datasource:  " + bVar.f19987h.aC());
            bVar.f19984e.a(bVar.f19987h.aC());
        }

        @Override // sg.bigo.ads.api.VideoController
        public final void pause() {
            sg.bigo.ads.core.player.d unused;
            unused = d.a.f20031a;
            this.f19405a.j();
        }

        @Override // sg.bigo.ads.api.VideoController
        public final void play() {
            sg.bigo.ads.core.player.d unused;
            unused = d.a.f20031a;
            this.f19405a.b(true);
        }

        @Override // sg.bigo.ads.api.VideoController
        public final void setLoadHTMLCallback(VideoController.b bVar) {
            this.f19408d = bVar;
        }

        @Override // sg.bigo.ads.api.VideoController
        public final void setProgressChangeListener(VideoController.c cVar) {
            this.f19407c = cVar;
        }

        @Override // sg.bigo.ads.api.VideoController
        public final void setVideoLifeCallback(VideoController.VideoLifeCallback videoLifeCallback) {
            this.f19406b = videoLifeCallback;
        }
    }

    public e(sg.bigo.ads.api.a<?> aVar) {
        super(aVar);
        this.f19400b = null;
        this.f19401c = null;
        this.f19402d = Boolean.TRUE;
        this.f19403e = Boolean.TRUE;
    }

    private boolean b(int i2, int i3) {
        AdImageView adImageView = this.f19401c;
        if (adImageView != null) {
            return u.a(i2, i3, adImageView);
        }
        sg.bigo.ads.core.player.b.b bVar = this.f19400b;
        if (bVar != null) {
            return u.a(i2, i3, bVar);
        }
        return false;
    }

    public final int a() {
        AdImageView adImageView = this.f19401c;
        if (adImageView == null || adImageView.getDrawable() == null) {
            return 0;
        }
        return this.f19401c.getDrawable().getIntrinsicHeight();
    }

    @Override // sg.bigo.ads.core.adview.c
    protected final void a(View view) {
        if (view.getLayoutParams() == null) {
            view.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, 17));
        }
        u.a(view, this.f19389a, null, -1);
    }

    public final void a(String str) {
        sg.bigo.ads.core.player.b.b bVar = new sg.bigo.ads.core.player.b.b(this.f19389a.getContext(), 0, 0, sg.bigo.ads.core.player.b.a(1), null);
        this.f19400b = bVar;
        a(bVar);
        this.f19400b.setPlayInfo$505cff1c(str);
        this.f19404f = new a(this.f19400b);
    }

    public final void a(n nVar, sg.bigo.ads.common.h.e eVar) {
        AdImageView adImageView;
        ImageView.ScaleType scaleType;
        AdImageView adImageView2;
        FrameLayout.LayoutParams layoutParams;
        sg.bigo.ads.core.player.b a2 = sg.bigo.ads.core.player.b.a(nVar.u());
        if (this.f19401c == null) {
            this.f19401c = new AdImageView(this.f19389a.getContext());
        }
        int i2 = a2.f19960a;
        if (i2 != 1) {
            if (i2 == 2) {
                adImageView = this.f19401c;
                scaleType = ImageView.ScaleType.CENTER_CROP;
                adImageView.setScaleType(scaleType);
                String aB = nVar.aB();
                a(this.f19401c);
                this.f19401c.setBlurBorder(true);
                this.f19401c.a(eVar);
                this.f19401c.a(aB, nVar.aa());
            }
            if (i2 != 3) {
                if (i2 == 4) {
                    adImageView2 = this.f19401c;
                    layoutParams = new FrameLayout.LayoutParams(-1, -1, 17);
                }
                String aB2 = nVar.aB();
                a(this.f19401c);
                this.f19401c.setBlurBorder(true);
                this.f19401c.a(eVar);
                this.f19401c.a(aB2, nVar.aa());
            }
            adImageView2 = this.f19401c;
            layoutParams = new FrameLayout.LayoutParams(-1, -2, 17);
            adImageView2.setLayoutParams(layoutParams);
        }
        adImageView = this.f19401c;
        scaleType = ImageView.ScaleType.FIT_CENTER;
        adImageView.setScaleType(scaleType);
        String aB22 = nVar.aB();
        a(this.f19401c);
        this.f19401c.setBlurBorder(true);
        this.f19401c.a(eVar);
        this.f19401c.a(aB22, nVar.aa());
    }

    public final void a(n nVar, p pVar, sg.bigo.ads.core.g.a aVar) {
        sg.bigo.ads.core.player.b a2 = sg.bigo.ads.core.player.b.a(nVar.u());
        m aE = nVar.aE();
        int i2 = pVar.x;
        int i3 = pVar.w;
        if (aE != null) {
            if (aE.f18310a > 0) {
                i2 = aE.f18310a;
            }
            if (aE.f18311b > 0) {
                i3 = aE.f18311b;
            }
        }
        Context context = this.f19389a.getContext();
        sg.bigo.ads.core.player.b.b bVar = new sg.bigo.ads.core.player.b.b(context, i2, i3, a2, nVar);
        this.f19400b = bVar;
        a(bVar);
        this.f19400b.setPlayInfo$505cff1c(nVar.aC());
        this.f19400b.setOnEventListener(aVar);
        this.f19404f = new a(this.f19400b);
    }

    @Override // sg.bigo.ads.api.MediaView.a
    public final void a(boolean z) {
        sg.bigo.ads.core.player.b.b bVar = this.f19400b;
        if (bVar != null) {
            bVar.setClickable(z);
        }
    }

    @Override // sg.bigo.ads.core.adview.c
    public final boolean a(int i2, int i3) {
        int i4;
        boolean b2 = b(i2, i3);
        if ((super.a(i2, i3) && (b(i2, i3) ^ true)) && this.f19402d.booleanValue()) {
            i4 = 9;
        } else {
            if (!b2 || !this.f19403e.booleanValue()) {
                return false;
            }
            i4 = 5;
        }
        a(i4);
        return true;
    }

    public final int b() {
        AdImageView adImageView = this.f19401c;
        if (adImageView == null || adImageView.getDrawable() == null) {
            return 0;
        }
        return this.f19401c.getDrawable().getIntrinsicWidth();
    }
}

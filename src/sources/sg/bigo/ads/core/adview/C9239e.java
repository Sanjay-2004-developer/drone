package sg.bigo.ads.core.adview;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.util.Pair;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import sg.bigo.ads.api.AbstractC8990a;
import sg.bigo.ads.api.MediaView;
import sg.bigo.ads.api.VideoController;
import sg.bigo.ads.api.core.C9017m;
import sg.bigo.ads.api.core.InterfaceC9018n;
import sg.bigo.ads.common.C9077j;
import sg.bigo.ads.common.p465f.C9060c;
import sg.bigo.ads.common.p467h.InterfaceC9073e;
import sg.bigo.ads.common.p470k.C9080a;
import sg.bigo.ads.common.utils.C9119d;
import sg.bigo.ads.common.utils.C9136u;
import sg.bigo.ads.common.view.AdImageView;
import sg.bigo.ads.core.p504f.p505a.C9299p;
import sg.bigo.ads.core.p508g.InterfaceC9301a;
import sg.bigo.ads.core.player.C9342b;
import sg.bigo.ads.core.player.C9348d;
import sg.bigo.ads.core.player.p513b.C9344b;

/* renamed from: sg.bigo.ads.core.adview.e */
/* loaded from: classes4.dex */
public final class C9239e extends AbstractC9237c implements MediaView.InterfaceC8985a {

    /* renamed from: b */
    public C9344b f27264b;

    /* renamed from: c */
    public AdImageView f27265c;

    /* renamed from: d */
    public Boolean f27266d;

    /* renamed from: e */
    public Boolean f27267e;

    /* renamed from: f */
    public VideoController f27268f;

    /* renamed from: sg.bigo.ads.core.adview.e$a */
    static class a implements VideoController {

        /* renamed from: a */
        private final C9344b f27269a;

        /* renamed from: b */
        private VideoController.VideoLifeCallback f27270b;

        /* renamed from: c */
        private VideoController.InterfaceC8989c f27271c;

        /* renamed from: d */
        private VideoController.InterfaceC8988b f27272d;

        a(C9344b c9344b) {
            this.f27269a = c9344b;
        }

        @Override // sg.bigo.ads.api.VideoController
        public final VideoController.InterfaceC8988b getLoadHTMLCallback() {
            return this.f27272d;
        }

        @Override // sg.bigo.ads.api.VideoController
        public final VideoController.InterfaceC8989c getProgressChangeListener() {
            return this.f27271c;
        }

        @Override // sg.bigo.ads.api.VideoController
        public final VideoController.VideoLifeCallback getVideoLifeCallback() {
            return this.f27270b;
        }

        @Override // sg.bigo.ads.api.VideoController
        public final boolean isMuted() {
            C9348d unused;
            unused = C9348d.a.f27937a;
            return this.f27269a.f27884f;
        }

        @Override // sg.bigo.ads.api.VideoController
        public final boolean isPaused() {
            C9348d unused;
            unused = C9348d.a.f27937a;
            return this.f27269a.getPlayStatus() == 3;
        }

        @Override // sg.bigo.ads.api.VideoController
        public final boolean isPlaying() {
            C9348d unused;
            unused = C9348d.a.f27937a;
            return this.f27269a.m31606k();
        }

        @Override // sg.bigo.ads.api.VideoController
        public final void mute(boolean z) {
            C9348d unused;
            unused = C9348d.a.f27937a;
            this.f27269a.setMute(z);
        }

        @Override // sg.bigo.ads.api.VideoController
        public final void notifyResourceReady() {
            C9348d unused;
            unused = C9348d.a.f27937a;
            final C9344b c9344b = this.f27269a;
            if (c9344b.f27886h == null || c9344b.f27879a == null || !c9344b.f27879a.isAvailable() || c9344b.f27886h.mo30185aK()) {
                return;
            }
            C9060c.m30441a(c9344b.f27885g);
            if (c9344b.f27886h != null) {
                final String path = Uri.parse(C9077j.m30517b(c9344b.f27886h.mo30210au())).getPath();
                C9060c.m30439a(3, new Runnable() { // from class: sg.bigo.ads.core.player.b.b.3

                    /* renamed from: a */
                    final /* synthetic */ String f27912a;

                    public AnonymousClass3(final String path2) {
                        r2 = path2;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        Bitmap m30720a = C9119d.m30720a(Uri.parse(r2).getPath());
                        C9080a.m30531a(0, 3, "VideoPlayView", "real video is download success, update img for Endpage:  ".concat(String.valueOf(m30720a)));
                        C9344b.this.f27886h.mo30170a(new Pair<>(m30720a, 0));
                    }
                });
            }
            c9344b.f27887i = true;
            C9080a.m30531a(0, 3, "VideoPlayView", "real video is download success, update media player datasource:  " + c9344b.f27886h.mo30177aC());
            c9344b.f27883e.m31553a(c9344b.f27886h.mo30177aC());
        }

        @Override // sg.bigo.ads.api.VideoController
        public final void pause() {
            C9348d unused;
            unused = C9348d.a.f27937a;
            this.f27269a.m31605j();
        }

        @Override // sg.bigo.ads.api.VideoController
        public final void play() {
            C9348d unused;
            unused = C9348d.a.f27937a;
            this.f27269a.m31602b(true);
        }

        @Override // sg.bigo.ads.api.VideoController
        public final void setLoadHTMLCallback(VideoController.InterfaceC8988b interfaceC8988b) {
            this.f27272d = interfaceC8988b;
        }

        @Override // sg.bigo.ads.api.VideoController
        public final void setProgressChangeListener(VideoController.InterfaceC8989c interfaceC8989c) {
            this.f27271c = interfaceC8989c;
        }

        @Override // sg.bigo.ads.api.VideoController
        public final void setVideoLifeCallback(VideoController.VideoLifeCallback videoLifeCallback) {
            this.f27270b = videoLifeCallback;
        }
    }

    public C9239e(AbstractC8990a<?> abstractC8990a) {
        super(abstractC8990a);
        this.f27264b = null;
        this.f27265c = null;
        this.f27266d = Boolean.TRUE;
        this.f27267e = Boolean.TRUE;
    }

    /* renamed from: b */
    private boolean m31063b(int i2, int i3) {
        AdImageView adImageView = this.f27265c;
        if (adImageView != null) {
            return C9136u.m30811a(i2, i3, adImageView);
        }
        C9344b c9344b = this.f27264b;
        if (c9344b != null) {
            return C9136u.m30811a(i2, i3, c9344b);
        }
        return false;
    }

    /* renamed from: a */
    public final int m31064a() {
        AdImageView adImageView = this.f27265c;
        if (adImageView == null || adImageView.getDrawable() == null) {
            return 0;
        }
        return this.f27265c.getDrawable().getIntrinsicHeight();
    }

    @Override // sg.bigo.ads.core.adview.AbstractC9237c
    /* renamed from: a */
    protected final void mo31058a(View view) {
        if (view.getLayoutParams() == null) {
            view.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, 17));
        }
        C9136u.m30810a(view, this.f27253a, null, -1);
    }

    /* renamed from: a */
    public final void m31065a(String str) {
        C9344b c9344b = new C9344b(this.f27253a.getContext(), 0, 0, C9342b.m31544a(1), null);
        this.f27264b = c9344b;
        mo31058a(c9344b);
        this.f27264b.setPlayInfo$505cff1c(str);
        this.f27268f = new a(this.f27264b);
    }

    /* renamed from: a */
    public final void m31066a(InterfaceC9018n interfaceC9018n, InterfaceC9073e interfaceC9073e) {
        AdImageView adImageView;
        ImageView.ScaleType scaleType;
        AdImageView adImageView2;
        FrameLayout.LayoutParams layoutParams;
        C9342b m31544a = C9342b.m31544a(interfaceC9018n.mo30123u());
        if (this.f27265c == null) {
            this.f27265c = new AdImageView(this.f27253a.getContext());
        }
        int i2 = m31544a.f27846a;
        if (i2 != 1) {
            if (i2 == 2) {
                adImageView = this.f27265c;
                scaleType = ImageView.ScaleType.CENTER_CROP;
                adImageView.setScaleType(scaleType);
                String mo30176aB = interfaceC9018n.mo30176aB();
                mo31058a(this.f27265c);
                this.f27265c.setBlurBorder(true);
                this.f27265c.m30816a(interfaceC9073e);
                this.f27265c.m30815a(mo30176aB, interfaceC9018n.mo30100aa());
            }
            if (i2 != 3) {
                if (i2 == 4) {
                    adImageView2 = this.f27265c;
                    layoutParams = new FrameLayout.LayoutParams(-1, -1, 17);
                }
                String mo30176aB2 = interfaceC9018n.mo30176aB();
                mo31058a(this.f27265c);
                this.f27265c.setBlurBorder(true);
                this.f27265c.m30816a(interfaceC9073e);
                this.f27265c.m30815a(mo30176aB2, interfaceC9018n.mo30100aa());
            }
            adImageView2 = this.f27265c;
            layoutParams = new FrameLayout.LayoutParams(-1, -2, 17);
            adImageView2.setLayoutParams(layoutParams);
        }
        adImageView = this.f27265c;
        scaleType = ImageView.ScaleType.FIT_CENTER;
        adImageView.setScaleType(scaleType);
        String mo30176aB22 = interfaceC9018n.mo30176aB();
        mo31058a(this.f27265c);
        this.f27265c.setBlurBorder(true);
        this.f27265c.m30816a(interfaceC9073e);
        this.f27265c.m30815a(mo30176aB22, interfaceC9018n.mo30100aa());
    }

    /* renamed from: a */
    public final void m31067a(InterfaceC9018n interfaceC9018n, C9299p c9299p, InterfaceC9301a interfaceC9301a) {
        C9342b m31544a = C9342b.m31544a(interfaceC9018n.mo30123u());
        C9017m mo30179aE = interfaceC9018n.mo30179aE();
        int i2 = c9299p.f27567x;
        int i3 = c9299p.f27566w;
        if (mo30179aE != null) {
            if (mo30179aE.f26082a > 0) {
                i2 = mo30179aE.f26082a;
            }
            if (mo30179aE.f26083b > 0) {
                i3 = mo30179aE.f26083b;
            }
        }
        Context context = this.f27253a.getContext();
        C9344b c9344b = new C9344b(context, i2, i3, m31544a, interfaceC9018n);
        this.f27264b = c9344b;
        mo31058a(c9344b);
        this.f27264b.setPlayInfo$505cff1c(interfaceC9018n.mo30177aC());
        this.f27264b.setOnEventListener(interfaceC9301a);
        this.f27268f = new a(this.f27264b);
    }

    @Override // sg.bigo.ads.api.MediaView.InterfaceC8985a
    /* renamed from: a */
    public final void mo29977a(boolean z) {
        C9344b c9344b = this.f27264b;
        if (c9344b != null) {
            c9344b.setClickable(z);
        }
    }

    @Override // sg.bigo.ads.core.adview.AbstractC9237c
    /* renamed from: a */
    public final boolean mo31059a(int i2, int i3) {
        int i4;
        boolean m31063b = m31063b(i2, i3);
        if ((super.mo31059a(i2, i3) && (m31063b(i2, i3) ^ true)) && this.f27266d.booleanValue()) {
            i4 = 9;
        } else {
            if (!m31063b || !this.f27267e.booleanValue()) {
                return false;
            }
            i4 = 5;
        }
        m31057a(i4);
        return true;
    }

    /* renamed from: b */
    public final int m31068b() {
        AdImageView adImageView = this.f27265c;
        if (adImageView == null || adImageView.getDrawable() == null) {
            return 0;
        }
        return this.f27265c.getDrawable().getIntrinsicWidth();
    }
}

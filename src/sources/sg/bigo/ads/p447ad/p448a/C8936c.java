package sg.bigo.ads.p447ad.p448a;

import android.graphics.Bitmap;
import android.graphics.Point;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.iab.omid.library.bigosg.p294b.p295a.EnumC6601a;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.List;
import sg.bigo.ads.api.AdIconView;
import sg.bigo.ads.api.AdOptionsView;
import sg.bigo.ads.api.MediaView;
import sg.bigo.ads.api.NativeAd;
import sg.bigo.ads.api.NativeAdView;
import sg.bigo.ads.api.VideoController;
import sg.bigo.ads.api.core.C9009e;
import sg.bigo.ads.api.core.C9011g;
import sg.bigo.ads.api.core.C9017m;
import sg.bigo.ads.api.core.InterfaceC9007c;
import sg.bigo.ads.api.core.InterfaceC9018n;
import sg.bigo.ads.common.p456b.C9025a;
import sg.bigo.ads.common.p467h.C9069a;
import sg.bigo.ads.common.p467h.C9071c;
import sg.bigo.ads.common.p467h.C9072d;
import sg.bigo.ads.common.p467h.InterfaceC9073e;
import sg.bigo.ads.common.utils.C9132q;
import sg.bigo.ads.controller.p488g.C9204d;
import sg.bigo.ads.core.adview.InterfaceC9241g;
import sg.bigo.ads.core.p497c.C9249a;
import sg.bigo.ads.core.p497c.C9250b;
import sg.bigo.ads.core.p497c.C9251c;
import sg.bigo.ads.core.p498d.C9252a;
import sg.bigo.ads.p447ad.AbstractC8940b;

/* renamed from: sg.bigo.ads.ad.a.c */
/* loaded from: classes4.dex */
public class C8936c extends AbstractC8938e<NativeAd> implements NativeAd, InterfaceC9241g {

    /* renamed from: n */
    private InterfaceC9073e f25275n;

    /* renamed from: q */
    protected final InterfaceC9018n f25276q;

    /* renamed from: r */
    protected C9250b f25277r;

    /* renamed from: s */
    protected ViewGroup f25278s;

    /* renamed from: t */
    protected MediaView f25279t;

    /* renamed from: u */
    public int f25280u;

    public C8936c(C9011g c9011g) {
        super(c9011g);
        this.f25275n = null;
        this.f25280u = 0;
        this.f25276q = (InterfaceC9018n) c9011g.f26070a;
    }

    /* renamed from: a */
    private void m29502a(Point point, int i2, int i3) {
        InterfaceC9007c.b K = this.f25276q.mo30080K();
        C9009e m30958a = C9204d.m30958a(C9025a.f26104a, K.mo30133b(), K.mo30131a(), K.mo30137f(), this.f25276q.mo30099a(2), K.mo30134c(), this);
        mo29565l();
        m29552a(point, i3, i2, m30958a);
        C9250b c9250b = this.f25277r;
        if (c9250b != null) {
            c9250b.m31101a(EnumC6601a.CLICK);
        }
    }

    /* renamed from: a */
    private static void m29503a(ViewGroup viewGroup, View view) {
        Object tag = view.getTag();
        if (tag == null) {
            throw new IllegalStateException("Have you added a valid tag in AdComponentView?");
        }
        if (viewGroup.findViewWithTag(tag) == null) {
            throw new IllegalStateException("The target AdComponentView must be contained in NativeAdView.");
        }
    }

    /* renamed from: a */
    private boolean m29505a(ViewGroup viewGroup) {
        if (viewGroup == null) {
            m29550a(2001, "NativeAdView cannot be null.");
            return false;
        }
        if (isExpired()) {
            m29550a(2000, "The ad is expired.");
            return false;
        }
        if (!this.f25315i) {
            return true;
        }
        m29550a(2000, "The ad is destroyed.");
        return false;
    }

    /* renamed from: a */
    public final void m29506a(int i2) {
        this.f25276q.mo30220d(i2);
    }

    @Override // sg.bigo.ads.core.adview.InterfaceC9241g
    /* renamed from: a */
    public final void mo29507a(int i2, int i3, int i4, int i5) {
        m29502a(new Point(i2, i3), i4, i5);
    }

    /* renamed from: a */
    public final void m29508a(long j2) {
        this.f25276q.mo30216b(j2);
    }

    /* renamed from: a */
    protected void mo29483a(ViewGroup viewGroup, MediaView mediaView, View view, AdOptionsView adOptionsView, List<View> list, int i2, View... viewArr) {
        C9251c c9251c;
        this.f25278s = viewGroup;
        viewGroup.setTag(11);
        int i3 = 1;
        if (view != null) {
            view.setTag(1);
            m29503a(viewGroup, view);
            InterfaceC9018n.a mo30192ac = this.f25276q.mo30192ac();
            if (mo30192ac != null) {
                if (view instanceof ImageView) {
                    new C9069a((ImageView) view).m30480a(mo30192ac.mo30226a(), this.f25276q.mo30100aa());
                } else if (view instanceof AdIconView) {
                    ((AdIconView) view).m29964a(mo30192ac.mo30226a(), this.f25276q.mo30100aa());
                }
            }
            C8932a.m29477a(viewGroup, view, i2, this, this.f25280u);
            i3 = 5;
        }
        if (adOptionsView != null) {
            adOptionsView.setTag(4);
            m29503a(viewGroup, adOptionsView);
            InterfaceC9018n interfaceC9018n = this.f25276q;
            adOptionsView.m29965a(interfaceC9018n, interfaceC9018n.mo30111i());
            i3 |= 8;
        }
        if (mediaView != null) {
            mediaView.setTag(5);
            m29503a(viewGroup, mediaView);
            mo29511a(mediaView);
            C8932a.m29477a(viewGroup, mediaView, i2, this, this.f25280u);
            i3 |= 2;
            this.f25279t = mediaView;
        }
        for (View view2 : C8932a.m29482b(list)) {
            if (view2 != null) {
                C8932a.m29477a(viewGroup, view2, i2, this, this.f25280u);
            }
        }
        c9251c = C9251c.a.f27330a;
        this.f25277r = c9251c.m31108a(mo29515u(), mo29516v(), this.f25278s, viewArr);
        m29554a("render_style", Integer.valueOf(i3));
        m29568p();
        this.f25309c = viewGroup;
        m29684q();
    }

    /* renamed from: a */
    public void mo29509a(ViewGroup viewGroup, MediaView mediaView, ImageView imageView, AdOptionsView adOptionsView, List<View> list, int i2, View... viewArr) {
        mo29483a(viewGroup, mediaView, (View) imageView, adOptionsView, list, i2, viewArr);
    }

    @Override // sg.bigo.ads.p447ad.AbstractC8940b
    /* renamed from: a */
    public final void mo29510a(AbstractC8940b.a<NativeAd> aVar) {
        super.mo29510a(aVar);
        mo29487a(aVar, this.f25308b.f26071b.mo30008d());
    }

    /* renamed from: a */
    public void mo29487a(final AbstractC8940b.a<NativeAd> aVar, int i2) {
        final String mo30176aB = this.f25276q.mo30176aB();
        if (C9132q.m30789a((CharSequence) mo30176aB)) {
            aVar.mo29498a(this, 1006, IronSourceConstants.RV_AUCTION_REQUEST, "Missing media image.");
            return;
        }
        final long elapsedRealtime = SystemClock.elapsedRealtime();
        if (i2 == 0) {
            C9071c.m30485a(mo30176aB, this.f25276q.mo30100aa(), new InterfaceC9073e() { // from class: sg.bigo.ads.ad.a.c.1
                @Override // sg.bigo.ads.common.p467h.InterfaceC9073e
                /* renamed from: a */
                public final void mo29500a(int i3, String str, String str2) {
                    C8936c.this.f25276q.mo30217b(str2);
                    aVar.mo29498a(C8936c.this, 1006, i3, "Failed to download media image: ".concat(String.valueOf(str)));
                    C9252a.m31154a((InterfaceC9007c) C8936c.this.f25276q, mo30176aB, str, SystemClock.elapsedRealtime() - elapsedRealtime, 0L, 1, str2, false);
                }

                @Override // sg.bigo.ads.common.p467h.InterfaceC9073e
                /* renamed from: a */
                public final void mo29501a(Bitmap bitmap, C9072d c9072d) {
                    C8936c.this.f25276q.mo30217b(c9072d.f26309b);
                    C9017m c9017m = new C9017m();
                    c9017m.f26082a = bitmap.getWidth();
                    c9017m.f26083b = bitmap.getHeight();
                    c9017m.f26085d = c9072d.f26310c;
                    C8936c.this.f25276q.mo30172a(c9017m);
                    C8936c.this.m29535a(bitmap);
                    C8936c.this.m29554a("is_cache", Boolean.valueOf(c9072d.f26308a != 1));
                    aVar.mo29497a(C8936c.this);
                    C9252a.m31148a((InterfaceC9007c) C8936c.this.f25276q, mo30176aB, c9072d.f26308a, SystemClock.elapsedRealtime() - elapsedRealtime, c9072d.f26310c, 0, 1, c9072d.f26309b, false);
                }
            });
            return;
        }
        if (i2 == 1) {
            C9071c.m30485a(mo30176aB, this.f25276q.mo30100aa(), new InterfaceC9073e() { // from class: sg.bigo.ads.ad.a.c.2
                @Override // sg.bigo.ads.common.p467h.InterfaceC9073e
                /* renamed from: a */
                public final void mo29500a(int i3, String str, String str2) {
                    C8936c.this.f25276q.mo30217b(str2);
                    C9252a.m31154a((InterfaceC9007c) C8936c.this.f25276q, mo30176aB, str, SystemClock.elapsedRealtime() - elapsedRealtime, 0L, 1, str2, false);
                }

                @Override // sg.bigo.ads.common.p467h.InterfaceC9073e
                /* renamed from: a */
                public final void mo29501a(Bitmap bitmap, C9072d c9072d) {
                    C8936c.this.f25276q.mo30217b(c9072d.f26309b);
                    C9017m c9017m = new C9017m();
                    c9017m.f26082a = bitmap.getWidth();
                    c9017m.f26083b = bitmap.getHeight();
                    c9017m.f26085d = c9072d.f26310c;
                    C8936c.this.f25276q.mo30172a(c9017m);
                    C8936c.this.m29535a(bitmap);
                    C9252a.m31148a((InterfaceC9007c) C8936c.this.f25276q, mo30176aB, c9072d.f26308a, SystemClock.elapsedRealtime() - elapsedRealtime, c9072d.f26310c, 0, 1, c9072d.f26309b, false);
                }
            });
        }
        aVar.mo29497a(this);
    }

    /* renamed from: a */
    protected void mo29511a(MediaView mediaView) {
        if (this.f25308b.f26071b.mo30008d() == 2) {
            final long elapsedRealtime = SystemClock.elapsedRealtime();
            this.f25275n = new InterfaceC9073e() { // from class: sg.bigo.ads.ad.a.c.3
                @Override // sg.bigo.ads.common.p467h.InterfaceC9073e
                /* renamed from: a */
                public final void mo29500a(int i2, String str, String str2) {
                    C9252a.m31154a((InterfaceC9007c) C8936c.this.f25276q, C8936c.this.f25276q.mo30176aB(), str, SystemClock.elapsedRealtime() - elapsedRealtime, 0L, 1, str2, false);
                }

                @Override // sg.bigo.ads.common.p467h.InterfaceC9073e
                /* renamed from: a */
                public final void mo29501a(Bitmap bitmap, C9072d c9072d) {
                    C9252a.m31148a((InterfaceC9007c) C8936c.this.f25276q, C8936c.this.f25276q.mo30176aB(), c9072d.f26308a, SystemClock.elapsedRealtime() - elapsedRealtime, c9072d.f26310c, 0, 1, c9072d.f26309b, false);
                }
            };
        }
        mediaView.m29972a(this.f25276q, this.f25275n);
    }

    @Override // sg.bigo.ads.p447ad.AbstractC8940b
    /* renamed from: d */
    public void mo29512d() {
        super.mo29512d();
        C9250b c9250b = this.f25277r;
        if (c9250b != null) {
            c9250b.m31099a();
        }
    }

    @Override // sg.bigo.ads.p447ad.AbstractC8950c, sg.bigo.ads.p447ad.AbstractC8940b, sg.bigo.ads.api.InterfaceC8983Ad
    public void destroy() {
        super.destroy();
        C9250b c9250b = this.f25277r;
        if (c9250b != null) {
            c9250b.m31103b();
        }
        this.f25309c = null;
        this.f25278s = null;
        MediaView mediaView = this.f25279t;
        if (mediaView != null) {
            mediaView.m29976c();
            this.f25279t = null;
        }
        this.f25317k = -1;
        this.f25275n = null;
    }

    @Override // sg.bigo.ads.api.NativeAd
    public String getAdvertiser() {
        return this.f25276q.mo30108f();
    }

    @Override // sg.bigo.ads.api.NativeAd
    public String getCallToAction() {
        return this.f25276q.mo30120r();
    }

    @Override // sg.bigo.ads.api.InterfaceC8983Ad
    public String getCreativeId() {
        InterfaceC9018n interfaceC9018n = this.f25276q;
        return interfaceC9018n != null ? interfaceC9018n.mo30125w() : "";
    }

    @Override // sg.bigo.ads.api.NativeAd
    public NativeAd.CreativeType getCreativeType() {
        return NativeAd.CreativeType.IMAGE;
    }

    @Override // sg.bigo.ads.api.NativeAd
    public String getDescription() {
        return this.f25276q.mo30119q();
    }

    @Override // sg.bigo.ads.api.NativeAd
    public InterfaceC9007c.d getPopPage() {
        return this.f25276q.mo30116n();
    }

    @Override // sg.bigo.ads.api.NativeAd
    public String getTitle() {
        return this.f25276q.mo30118p();
    }

    @Override // sg.bigo.ads.api.NativeAd
    public VideoController getVideoController() {
        return null;
    }

    @Override // sg.bigo.ads.api.NativeAd
    public String getWarning() {
        InterfaceC9007c.e y = this.f25276q.mo30127y();
        return y != null ? y.mo30153c() : "";
    }

    @Override // sg.bigo.ads.api.NativeAd
    public boolean hasIcon() {
        InterfaceC9018n.a mo30192ac = this.f25276q.mo30192ac();
        return (mo30192ac == null || C9132q.m30789a((CharSequence) mo30192ac.mo30226a())) ? false : true;
    }

    @Override // sg.bigo.ads.p447ad.AbstractC8940b
    /* renamed from: o */
    public final /* bridge */ /* synthetic */ InterfaceC9007c mo29513o() {
        return this.f25276q;
    }

    @Override // sg.bigo.ads.api.NativeAd
    public void registerViewForInteraction(ViewGroup viewGroup, MediaView mediaView, ImageView imageView, AdOptionsView adOptionsView, List<View> list) {
        if (m29505a(viewGroup)) {
            mo29483a(viewGroup, mediaView, (View) imageView, adOptionsView, list, 1, null);
        }
    }

    @Override // sg.bigo.ads.api.NativeAd
    public void registerViewForInteraction(NativeAdView nativeAdView, MediaView mediaView, AdIconView adIconView, AdOptionsView adOptionsView, List<View> list) {
        if (m29505a(nativeAdView)) {
            mo29483a(nativeAdView, mediaView, adIconView, adOptionsView, list, 1, null);
        }
    }

    /* renamed from: t */
    public final InterfaceC9018n m29514t() {
        return this.f25276q;
    }

    /* renamed from: u */
    protected List<C9249a> mo29515u() {
        return C8932a.m29475a(this.f25276q.mo30073D());
    }

    /* renamed from: v */
    protected boolean mo29516v() {
        return false;
    }

    /* renamed from: w */
    public final void m29517w() {
        m29502a((Point) null, 8, 22);
    }
}

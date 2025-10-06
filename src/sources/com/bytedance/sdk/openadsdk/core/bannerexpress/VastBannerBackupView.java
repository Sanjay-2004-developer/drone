package com.bytedance.sdk.openadsdk.core.bannerexpress;

import android.content.Context;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c;
import com.bytedance.sdk.component.utils.C2535s;
import com.bytedance.sdk.openadsdk.activity.TTDelegateActivity;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.core.customview.PAGImageView;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.core.model.C2940m;
import com.bytedance.sdk.openadsdk.core.nativeexpress.BackupView;
import com.bytedance.sdk.openadsdk.core.nativeexpress.C2981m;
import com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.C3029c;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.RatioFrameLayout;
import com.bytedance.sdk.openadsdk.core.widget.ShadowImageView;
import com.bytedance.sdk.openadsdk.p268k.C3105c;
import com.bytedance.sdk.openadsdk.utils.C3165ad;
import com.com.bytedance.overseas.sdk.p280a.InterfaceC3194c;
import com.google.android.material.badge.BadgeDrawable;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public class VastBannerBackupView extends BackupView implements InterfaceC1930c.c, InterfaceC1930c.d {

    /* renamed from: a */
    public boolean f10879a;

    /* renamed from: m */
    private NativeExpressView f10880m;

    /* renamed from: n */
    private InterfaceC3194c f10881n;

    /* renamed from: o */
    private NativeVideoTsView f10882o;

    /* renamed from: p */
    private ShadowImageView f10883p;

    /* renamed from: q */
    private String f10884q;

    /* renamed from: r */
    private long f10885r;

    /* renamed from: s */
    private PAGBannerAdWrapperListener f10886s;

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c.c
    /* renamed from: a_ */
    public void mo10673a_() {
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c.c
    /* renamed from: d_ */
    public void mo10674d_() {
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c.c
    /* renamed from: e_ */
    public void mo10675e_() {
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c.d
    /* renamed from: g_ */
    public void mo10678g_() {
    }

    public VastBannerBackupView(Context context) {
        super(context);
        this.f10879a = true;
        this.f11570b = context;
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.BackupView
    /* renamed from: a */
    protected void mo14087a(View view, int i2, C2940m c2940m) {
        NativeExpressView nativeExpressView = this.f10880m;
        if (nativeExpressView != null) {
            nativeExpressView.mo11426a(view, i2, c2940m);
            NativeVideoTsView nativeVideoTsView = this.f10882o;
            if (nativeVideoTsView == null || !(nativeVideoTsView.getNativeVideoController() instanceof C3029c)) {
                return;
            }
            ((C3029c) this.f10882o.getNativeVideoController()).m17342G();
        }
    }

    public void setClosedListenerKey(String str) {
        this.f10884q = str;
    }

    /* renamed from: a */
    public void m15551a(AbstractC2944q abstractC2944q, NativeExpressView nativeExpressView, InterfaceC3194c interfaceC3194c) {
        setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        this.f11571c = abstractC2944q;
        this.f10880m = nativeExpressView;
        this.f10881n = interfaceC3194c;
        this.f11574f = "banner_ad";
        this.f10880m.addView(this, new ViewGroup.LayoutParams(-2, -2));
        m15542f();
    }

    /* renamed from: f */
    private void m15542f() {
        C2981m m15504a = BannerExpressBackupView.m15504a(this.f10880m.getExpectExpressWidth(), this.f10880m.getExpectExpressHeight());
        if (this.f10880m.getExpectExpressWidth() > 0 && this.f10880m.getExpectExpressHeight() > 0) {
            this.f11575g = C3165ad.m18372b(this.f11570b, this.f10880m.getExpectExpressWidth());
            this.f11576h = C3165ad.m18372b(this.f11570b, this.f10880m.getExpectExpressHeight());
        } else {
            this.f11575g = C3165ad.m18382c(this.f11570b);
            this.f11576h = Float.valueOf(this.f11575g / m15504a.f11746b).intValue();
        }
        if (this.f11575g > 0 && this.f11575g > C3165ad.m18382c(this.f11570b)) {
            this.f11575g = C3165ad.m18382c(this.f11570b);
            this.f11576h = Float.valueOf(this.f11576h * (C3165ad.m18382c(this.f11570b) / this.f11575g)).intValue();
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(this.f11575g, this.f11576h);
        }
        layoutParams.width = this.f11575g;
        layoutParams.height = this.f11576h;
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            ((FrameLayout.LayoutParams) layoutParams).gravity = 17;
        }
        setLayoutParams(layoutParams);
        m15544g();
    }

    /* renamed from: g */
    private void m15544g() {
        if (this.f11571c != null) {
            int mo16304ad = this.f11571c.mo16304ad();
            C2879a m15545h = m15545h();
            if (m15545h == null || m15545h.f10891a == null) {
                return;
            }
            addView(m15545h.f10891a);
            ShadowImageView shadowImageView = m15545h.f10894d;
            PAGLogoView pAGLogoView = m15545h.f10895e;
            PAGImageView pAGImageView = m15545h.f10896f;
            if (pAGImageView != null && this.f11571c.mo16379h()) {
                C3165ad.m18358a((View) pAGImageView, 0);
                C3105c.m17819a().m17821a((int) C3165ad.m18348a(C2985o.m16723a(), 11.0f, true), pAGImageView, this.f11571c);
            }
            this.f10883p = m15545h.f10893c;
            NativeVideoTsView videoView = getVideoView();
            if (videoView instanceof NativeVideoTsView) {
                this.f10882o = videoView;
                videoView.setVideoAdLoadListener(this);
                this.f10882o.setVideoAdInteractionListener(this);
                ArrayList arrayList = new ArrayList();
                arrayList.add(new Pair(shadowImageView, FriendlyObstructionPurpose.CLOSE_AD));
                arrayList.add(new Pair(pAGLogoView, FriendlyObstructionPurpose.OTHER));
                arrayList.add(new Pair(pAGImageView, FriendlyObstructionPurpose.OTHER));
                arrayList.add(new Pair(this.f10883p, FriendlyObstructionPurpose.VIDEO_CONTROLS));
                this.f10882o.m17217a(arrayList);
                this.f10882o.setAdCreativeClickListener(new NativeVideoTsView.InterfaceC3025a() { // from class: com.bytedance.sdk.openadsdk.core.bannerexpress.VastBannerBackupView.1
                    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView.InterfaceC3025a
                    /* renamed from: a */
                    public void mo14078a(View view, int i2) {
                        if (VastBannerBackupView.this.f10886s != null) {
                            VastBannerBackupView.this.f10886s.onAdClicked(view, i2);
                        }
                    }
                });
            }
            if (pAGLogoView != null) {
                pAGLogoView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.bannerexpress.VastBannerBackupView.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        TTWebsiteActivity.m13959a(VastBannerBackupView.this.f11570b, VastBannerBackupView.this.f11571c, VastBannerBackupView.this.f11574f);
                    }
                });
            }
            if (shadowImageView != null) {
                shadowImageView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.bannerexpress.VastBannerBackupView.3
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        VastBannerBackupView.this.mo15521a();
                    }
                });
                NativeExpressView nativeExpressView = this.f10880m;
                if (nativeExpressView != null) {
                    if (nativeExpressView.getClickListener() != null) {
                        this.f10880m.getClickListener().m15492b(shadowImageView);
                    }
                    if (this.f10880m.getClickCreativeListener() != null) {
                        this.f10880m.getClickCreativeListener().m15492b(shadowImageView);
                    }
                }
            }
            ShadowImageView shadowImageView2 = this.f10883p;
            if (shadowImageView2 != null) {
                shadowImageView2.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.bannerexpress.VastBannerBackupView.4
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        if (VastBannerBackupView.this.f10882o != null) {
                            boolean z = !VastBannerBackupView.this.f10882o.m17224i();
                            VastBannerBackupView vastBannerBackupView = VastBannerBackupView.this;
                            int m13529d = z ? C2535s.m13529d(vastBannerBackupView.getContext(), "tt_mute_wrapper") : C2535s.m13529d(vastBannerBackupView.getContext(), "tt_unmute_wrapper");
                            VastBannerBackupView.this.f10882o.setIsQuiet(z);
                            VastBannerBackupView.this.f10883p.setImageResource(m13529d);
                            if (VastBannerBackupView.this.f11571c == null || VastBannerBackupView.this.f11571c.mo16321au() == null || VastBannerBackupView.this.f11571c.mo16321au().m15680a() == null) {
                                return;
                            }
                            if (z) {
                                VastBannerBackupView.this.f11571c.mo16321au().m15680a().m15824h(VastBannerBackupView.this.f10885r);
                            } else {
                                VastBannerBackupView.this.f11571c.mo16321au().m15680a().m15826i(VastBannerBackupView.this.f10885r);
                            }
                        }
                    }
                });
            }
            RatioFrameLayout ratioFrameLayout = m15545h.f10892b;
            if (this.f11571c != null && this.f11571c.mo16321au() != null && ratioFrameLayout != null) {
                int m15705l = this.f11571c.mo16321au().m15705l();
                float m15706m = this.f11571c.mo16321au().m15706m();
                if (m15705l > 0 && m15706m > 0.0f) {
                    ratioFrameLayout.setRatio(m15705l / m15706m);
                } else if (mo16304ad == 15) {
                    ratioFrameLayout.setRatio(0.5625f);
                } else if (mo16304ad == 5) {
                    ratioFrameLayout.setRatio(1.7777778f);
                } else {
                    ratioFrameLayout.setRatio(1.0f);
                }
            }
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            if (videoView != null && ratioFrameLayout != null) {
                ratioFrameLayout.addView(videoView, layoutParams);
                videoView.setTag(520093762, true);
            }
            m16540a((View) videoView, true);
            m16540a((View) this, true);
            m16539a(ratioFrameLayout);
        }
    }

    /* renamed from: h */
    private C2879a m15545h() {
        C2879a c2879a = new C2879a();
        c2879a.f10891a = new FrameLayout(this.f11570b);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -2);
        layoutParams.width = -1;
        layoutParams.height = -1;
        c2879a.f10891a.setLayoutParams(layoutParams);
        c2879a.f10892b = new RatioFrameLayout(this.f11570b);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -1);
        layoutParams2.gravity = 17;
        c2879a.f10892b.setLayoutParams(layoutParams2);
        c2879a.f10891a.addView(c2879a.f10892b);
        int m18372b = C3165ad.m18372b(this.f11570b, 20.0f);
        int m18372b2 = C3165ad.m18372b(this.f11570b, 5.0f);
        c2879a.f10893c = new ShadowImageView(this.f11570b);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(m18372b, m18372b);
        layoutParams3.setMargins(m18372b2, m18372b2, m18372b2, m18372b2);
        c2879a.f10893c.setScaleType(ImageView.ScaleType.CENTER);
        c2879a.f10893c.setImageDrawable(C2535s.m13528c(this.f11570b, "tt_mute_wrapper"));
        c2879a.f10893c.setBackground(C2535s.m13528c(this.f11570b, "tt_mute_btn_bg"));
        c2879a.f10893c.setLayoutParams(layoutParams3);
        c2879a.f10891a.addView(c2879a.f10893c);
        c2879a.f10894d = new ShadowImageView(this.f11570b);
        c2879a.f10894d.setId(520093697);
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(m18372b, m18372b);
        layoutParams4.gravity = GravityCompat.END;
        int m18372b3 = C3165ad.m18372b(this.f11570b, 7.0f);
        int m18372b4 = C3165ad.m18372b(this.f11570b, 3.0f);
        layoutParams4.setMargins(m18372b3, m18372b3, m18372b3, m18372b3);
        c2879a.f10894d.setScaleType(ImageView.ScaleType.FIT_CENTER);
        c2879a.f10894d.setPadding(m18372b4, m18372b4, m18372b4, m18372b4);
        c2879a.f10894d.setImageDrawable(C2535s.m13528c(this.f11570b, "tt_pangle_ad_close_drawable"));
        c2879a.f10894d.setBackground(C2535s.m13528c(this.f11570b, "tt_mute_btn_bg"));
        c2879a.f10894d.setLayoutParams(layoutParams4);
        c2879a.f10891a.addView(c2879a.f10894d);
        c2879a.f10895e = new PAGLogoView(this.f11570b);
        FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams5.gravity = BadgeDrawable.BOTTOM_START;
        layoutParams5.setMargins(m18372b2, m18372b2, m18372b2, m18372b2);
        c2879a.f10895e.setLayoutParams(layoutParams5);
        c2879a.f10891a.addView(c2879a.f10895e);
        c2879a.f10896f = new PAGImageView(this.f11570b);
        int m18372b5 = C3165ad.m18372b(this.f11570b, 11.0f);
        FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams(m18372b5, m18372b5);
        layoutParams6.gravity = BadgeDrawable.BOTTOM_END;
        layoutParams6.rightMargin = m18372b2;
        layoutParams6.bottomMargin = m18372b2;
        c2879a.f10896f.setVisibility(8);
        c2879a.f10896f.setScaleType(ImageView.ScaleType.FIT_CENTER);
        c2879a.f10896f.setLayoutParams(layoutParams6);
        c2879a.f10891a.addView(c2879a.f10896f);
        return c2879a;
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.BackupView
    /* renamed from: a */
    public void mo15521a() {
        if (this.f11573e != null) {
            this.f11573e.show();
        } else if (this.f11572d != null) {
            this.f11572d.mo16980a();
        } else {
            TTDelegateActivity.m13775a(this.f11571c, this.f10884q);
        }
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c.d
    /* renamed from: a */
    public void mo10677a(int i2, int i3) {
        ShadowImageView shadowImageView = this.f10883p;
        if (shadowImageView != null) {
            shadowImageView.setVisibility(8);
        }
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c.c
    /* renamed from: a */
    public void mo10672a(long j2, long j3) {
        this.f10885r = j2;
    }

    @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c.c
    /* renamed from: f_ */
    public void mo10676f_() {
        ShadowImageView shadowImageView = this.f10883p;
        if (shadowImageView != null) {
            shadowImageView.setVisibility(8);
        }
    }

    public long getVideoProgress() {
        return this.f10885r;
    }

    public void setAdInteractionListener(PAGBannerAdWrapperListener pAGBannerAdWrapperListener) {
        this.f10886s = pAGBannerAdWrapperListener;
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.bannerexpress.VastBannerBackupView$a */
    private static class C2879a {

        /* renamed from: a */
        public FrameLayout f10891a;

        /* renamed from: b */
        public RatioFrameLayout f10892b;

        /* renamed from: c */
        public ShadowImageView f10893c;

        /* renamed from: d */
        public ShadowImageView f10894d;

        /* renamed from: e */
        public PAGLogoView f10895e;

        /* renamed from: f */
        public PAGImageView f10896f;

        private C2879a() {
        }
    }
}

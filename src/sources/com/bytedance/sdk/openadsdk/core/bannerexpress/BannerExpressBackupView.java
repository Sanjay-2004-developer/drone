package com.bytedance.sdk.openadsdk.core.bannerexpress;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.view.GravityCompat;
import com.amazon.device.ads.DtbConstants;
import com.bytedance.sdk.component.utils.C2535s;
import com.bytedance.sdk.openadsdk.activity.TTDelegateActivity;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.core.model.C2940m;
import com.bytedance.sdk.openadsdk.core.nativeexpress.BackupView;
import com.bytedance.sdk.openadsdk.core.nativeexpress.C2974f;
import com.bytedance.sdk.openadsdk.core.nativeexpress.C2981m;
import com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressVideoView;
import com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.RatioFrameLayout;
import com.bytedance.sdk.openadsdk.core.widget.RatioImageView;
import com.bytedance.sdk.openadsdk.core.widget.TTRatingBar2;
import com.bytedance.sdk.openadsdk.p268k.C3105c;
import com.bytedance.sdk.openadsdk.utils.C3165ad;
import com.com.bytedance.overseas.sdk.p280a.InterfaceC3194c;
import java.util.concurrent.atomic.AtomicInteger;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* loaded from: classes2.dex */
public class BannerExpressBackupView extends BackupView {

    /* renamed from: a */
    public static C2981m[] f10842a = {new C2981m(1, 6.4f, DtbConstants.DEFAULT_PLAYER_WIDTH, 50), new C2981m(4, 1.2f, IjkMediaCodecInfo.RANK_SECURE, 250)};

    /* renamed from: m */
    private static final AtomicInteger f10843m = new AtomicInteger(1);

    /* renamed from: n */
    private C2870a f10844n;

    /* renamed from: o */
    private NativeExpressView f10845o;

    /* renamed from: p */
    private String f10846p;

    /* renamed from: q */
    private PAGBannerAdWrapperListener f10847q;

    public void setClosedListenerKey(String str) {
        this.f10846p = str;
    }

    public BannerExpressBackupView(Context context) {
        super(context);
        this.f11570b = context;
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.BackupView
    /* renamed from: a */
    protected void mo14087a(View view, int i2, C2940m c2940m) {
        C2870a c2870a;
        if (this.f10845o != null) {
            if ((i2 == 1 || i2 == 2) && (c2870a = this.f10844n) != null) {
                ImageView imageView = c2870a.f10864j;
                if (i2 == 1) {
                    this.f10845o.getClickListener().m15492b(imageView);
                } else {
                    this.f10845o.getClickCreativeListener().m15492b(imageView);
                }
            }
            this.f10845o.mo11426a(view, i2, c2940m);
        }
    }

    /* renamed from: a */
    void m15522a(AbstractC2944q abstractC2944q, NativeExpressView nativeExpressView, InterfaceC3194c interfaceC3194c) {
        setBackgroundColor(-1);
        this.f11571c = abstractC2944q;
        this.f10845o = nativeExpressView;
        this.f11574f = "banner_ad";
        this.f10845o.addView(this, new ViewGroup.LayoutParams(-2, -2));
        m15507b();
    }

    /* renamed from: b */
    private void m15507b() {
        C2981m m15504a = m15504a(this.f10845o.getExpectExpressWidth(), this.f10845o.getExpectExpressHeight());
        if (this.f10845o.getExpectExpressWidth() > 0 && this.f10845o.getExpectExpressHeight() > 0) {
            this.f11575g = C3165ad.m18372b(this.f11570b, this.f10845o.getExpectExpressWidth());
            this.f11576h = C3165ad.m18372b(this.f11570b, this.f10845o.getExpectExpressHeight());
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
        if (m15504a.f11745a == 1) {
            m15509c();
        } else if (m15504a.f11745a == 4) {
            m15511d();
        } else {
            m15511d();
        }
    }

    /* renamed from: a */
    private void m15505a(ImageView imageView) {
        C3105c.m17819a().m17822a(this.f11571c.mo16242Q().get(0), imageView, this.f11571c);
    }

    /* renamed from: c */
    private void m15509c() {
        float m18372b = (this.f11576h * 1.0f) / C3165ad.m18372b(this.f11570b, 50.0f);
        if ((this.f11576h * 1.0f) / this.f11575g > 0.21875f) {
            m18372b = (this.f11575g * 1.0f) / C3165ad.m18372b(this.f11570b, 320.0f);
        }
        C2870a m15512e = m15512e();
        this.f10844n = m15512e;
        ImageView imageView = m15512e.f10864j;
        ImageView imageView2 = this.f10844n.f10858d;
        TextView textView = this.f10844n.f10859e;
        TextView textView2 = this.f10844n.f10860f;
        TTRatingBar2 tTRatingBar2 = this.f10844n.f10861g;
        TextView textView3 = this.f10844n.f10863i;
        textView.setTextSize(2, C3165ad.m18349a(this.f11570b, textView.getTextSize()) * m18372b);
        textView2.setTextSize(2, C3165ad.m18349a(this.f11570b, textView2.getTextSize()) * m18372b);
        textView3.setTextSize(2, C3165ad.m18349a(this.f11570b, textView3.getTextSize()) * m18372b);
        View view = this.f10844n.f10862h;
        if (view != null) {
            view.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.bannerexpress.BannerExpressBackupView.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    TTWebsiteActivity.m13959a(BannerExpressBackupView.this.f11570b, BannerExpressBackupView.this.f11571c, BannerExpressBackupView.this.f11574f);
                }
            });
        }
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.bannerexpress.BannerExpressBackupView.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                BannerExpressBackupView.this.mo15521a();
            }
        });
        ViewGroup.LayoutParams layoutParams = imageView2.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = (int) (C3165ad.m18372b(this.f11570b, 45.0f) * m18372b);
            layoutParams.height = (int) (C3165ad.m18372b(this.f11570b, 45.0f) * m18372b);
        }
        if (this.f11571c.mo16239N() != null && !TextUtils.isEmpty(this.f11571c.mo16239N().m16133a())) {
            C3105c.m17819a().m17823a(this.f11571c.mo16239N().m16133a(), this.f11571c.mo16239N().m16137b(), this.f11571c.mo16239N().m16140c(), imageView2, this.f11571c);
        }
        textView.setText(getTitle());
        if (!TextUtils.isEmpty(this.f11571c.mo16249X())) {
            textView3.setText(this.f11571c.mo16249X());
        } else {
            textView3.setVisibility(8);
        }
        C3165ad.m18366a(textView2, tTRatingBar2, this.f11571c);
        m16540a((View) imageView2, true);
        imageView2.setTag(520093762, true);
        m16540a((View) this, true);
        m16540a((View) textView3, true);
    }

    /* renamed from: d */
    private void m15511d() {
        TextView textView;
        TextView textView2;
        TextView textView3;
        TextView textView4;
        if (this.f11571c != null) {
            int mo16304ad = this.f11571c.mo16304ad();
            float m18372b = (this.f11576h * 1.0f) / C3165ad.m18372b(this.f11570b, 250.0f);
            if (this.f11571c.mo16236K() == null) {
                C2870a m15514f = m15514f();
                this.f10844n = m15514f;
                ImageView imageView = m15514f.f10864j;
                RatioImageView ratioImageView = this.f10844n.f10855a;
                ImageView imageView2 = this.f10844n.f10858d;
                TextView textView5 = this.f10844n.f10859e;
                TextView textView6 = this.f10844n.f10856b;
                TextView textView7 = this.f10844n.f10857c;
                TextView textView8 = this.f10844n.f10863i;
                ViewGroup.LayoutParams layoutParams = imageView2.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.width = (int) (C3165ad.m18372b(this.f11570b, 45.0f) * m18372b);
                    layoutParams.height = (int) (C3165ad.m18372b(this.f11570b, 45.0f) * m18372b);
                }
                textView5.setTextSize(2, C3165ad.m18349a(this.f11570b, textView5.getTextSize()) * m18372b);
                textView6.setTextSize(2, C3165ad.m18349a(this.f11570b, textView6.getTextSize()) * m18372b);
                textView7.setTextSize(2, C3165ad.m18349a(this.f11570b, textView7.getTextSize()) * m18372b);
                textView8.setTextSize(2, C3165ad.m18349a(this.f11570b, textView8.getTextSize()) * m18372b);
                try {
                    RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) textView5.getLayoutParams();
                    float f2 = m18372b - 1.0f;
                    if (f2 > 0.0f) {
                        layoutParams2.topMargin = C3165ad.m18372b(this.f11570b, f2 * 8.0f);
                    }
                    ((LinearLayout.LayoutParams) textView8.getLayoutParams()).setMargins(0, (int) (C3165ad.m18372b(this.f11570b, 16.0f) * m18372b), 0, 0);
                } catch (Throwable unused) {
                }
                View view = this.f10844n.f10862h;
                if (view != null) {
                    view.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.bannerexpress.BannerExpressBackupView.3
                        @Override // android.view.View.OnClickListener
                        public void onClick(View view2) {
                            TTWebsiteActivity.m13959a(BannerExpressBackupView.this.f11570b, BannerExpressBackupView.this.f11571c, BannerExpressBackupView.this.f11574f);
                        }
                    });
                }
                if (mo16304ad == 33) {
                    ratioImageView.setRatio(1.0f);
                } else {
                    if (ratioImageView.getParent() instanceof FrameLayout) {
                        ((LinearLayout.LayoutParams) ((FrameLayout) ratioImageView.getParent()).getLayoutParams()).weight = 2.5f;
                    }
                    ratioImageView.setRatio(1.91f);
                }
                imageView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.bannerexpress.BannerExpressBackupView.4
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        BannerExpressBackupView.this.mo15521a();
                    }
                });
                int m18372b2 = C3165ad.m18372b(this.f11570b, 15.0f);
                C3165ad.m18359a(imageView, m18372b2, m18372b2, m18372b2, m18372b2);
                m15505a((ImageView) ratioImageView);
                if (this.f11571c.mo16239N() == null || TextUtils.isEmpty(this.f11571c.mo16239N().m16133a())) {
                    textView = textView8;
                    textView2 = textView7;
                    textView3 = textView6;
                    textView4 = textView5;
                } else {
                    textView = textView8;
                    textView2 = textView7;
                    textView3 = textView6;
                    textView4 = textView5;
                    C3105c.m17819a().m17823a(this.f11571c.mo16239N().m16133a(), this.f11571c.mo16239N().m16137b(), this.f11571c.mo16239N().m16140c(), imageView2, this.f11571c);
                }
                textView2.setText(getNameOrSource());
                textView4.setText(getNameOrSource());
                textView3.setText(getDescription());
                if (!TextUtils.isEmpty(this.f11571c.mo16249X())) {
                    textView.setText(this.f11571c.mo16249X());
                } else {
                    textView.setVisibility(8);
                }
                m16540a((View) ratioImageView, true);
                ratioImageView.setTag(520093762, true);
                m16540a((View) this, true);
                m16540a((View) textView, true);
                return;
            }
            C2870a m15517g = m15517g();
            this.f10844n = m15517g;
            ImageView imageView3 = m15517g.f10864j;
            TextView textView9 = this.f10844n.f10859e;
            TextView textView10 = this.f10844n.f10856b;
            TextView textView11 = this.f10844n.f10863i;
            RatioFrameLayout ratioFrameLayout = this.f10844n.f10865k;
            textView9.setTextSize(2, C3165ad.m18349a(this.f11570b, textView9.getTextSize()) * m18372b);
            textView10.setTextSize(2, C3165ad.m18349a(this.f11570b, textView10.getTextSize()) * m18372b);
            textView11.setTextSize(2, C3165ad.m18349a(this.f11570b, textView11.getTextSize()) * m18372b);
            View view2 = this.f10844n.f10862h;
            if (view2 != null) {
                view2.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.bannerexpress.BannerExpressBackupView.5
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view3) {
                        TTWebsiteActivity.m13959a(BannerExpressBackupView.this.f11570b, BannerExpressBackupView.this.f11571c, BannerExpressBackupView.this.f11574f);
                    }
                });
            }
            if (mo16304ad == 15) {
                ratioFrameLayout.setRatio(0.5625f);
            } else if (mo16304ad == 5) {
                ratioFrameLayout.setRatio(1.7777778f);
            } else {
                ratioFrameLayout.setRatio(1.0f);
            }
            ratioFrameLayout.removeAllViews();
            FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -1);
            NativeVideoTsView videoView = getVideoView();
            if (videoView != null) {
                NativeExpressView nativeExpressView = this.f10845o;
                if (nativeExpressView instanceof NativeExpressVideoView) {
                    videoView.setVideoAdInteractionListener((NativeExpressVideoView) nativeExpressView);
                }
                ratioFrameLayout.addView(videoView, layoutParams3);
                videoView.setAdCreativeClickListener(new NativeVideoTsView.InterfaceC3025a() { // from class: com.bytedance.sdk.openadsdk.core.bannerexpress.BannerExpressBackupView.6
                    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView.InterfaceC3025a
                    /* renamed from: a */
                    public void mo14078a(View view3, int i2) {
                        if (BannerExpressBackupView.this.f10847q != null) {
                            BannerExpressBackupView.this.f10847q.onAdClicked(view3, i2);
                        }
                    }
                });
                C2974f clickCreativeListener = this.f10845o.getClickCreativeListener();
                if (clickCreativeListener != null) {
                    clickCreativeListener.m15480a(videoView.getNativeVideoController());
                }
            }
            textView9.setText(getNameOrSource());
            textView10.setText(getDescription());
            if (!TextUtils.isEmpty(this.f11571c.mo16249X())) {
                textView11.setText(this.f11571c.mo16249X());
            } else {
                textView11.setVisibility(8);
            }
            imageView3.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.bannerexpress.BannerExpressBackupView.7
                @Override // android.view.View.OnClickListener
                public void onClick(View view3) {
                    BannerExpressBackupView.this.mo15521a();
                }
            });
            int m18372b3 = C3165ad.m18372b(this.f11570b, 15.0f);
            C3165ad.m18359a(imageView3, m18372b3, m18372b3, m18372b3, m18372b3);
            m16540a((View) videoView, true);
            if (videoView != null) {
                videoView.setTag(520093762, true);
            }
            m16540a((View) this, true);
            m16540a((View) textView11, true);
            m16539a(ratioFrameLayout);
        }
    }

    /* renamed from: a */
    public static C2981m m15504a(int i2, int i3) {
        try {
            return ((double) i3) >= Math.floor((((double) i2) * 450.0d) / 600.0d) ? f10842a[1] : f10842a[0];
        } catch (Throwable unused) {
            return f10842a[0];
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.BackupView
    /* renamed from: a */
    public void mo15521a() {
        if (this.f11573e != null) {
            this.f11573e.show();
        } else if (this.f11572d != null) {
            this.f11572d.mo16980a();
        } else {
            TTDelegateActivity.m13775a(this.f11571c, this.f10846p);
        }
    }

    /* renamed from: e */
    private C2870a m15512e() {
        int m18372b = C3165ad.m18372b(this.f11570b, 45.0f);
        int m18372b2 = C3165ad.m18372b(this.f11570b, 25.0f);
        int i2 = (int) (m18372b2 / 5.0d);
        int m18372b3 = C3165ad.m18372b(this.f11570b, 10.0f);
        int m18372b4 = C3165ad.m18372b(this.f11570b, 2.0f);
        int m18372b5 = C3165ad.m18372b(this.f11570b, 3.0f);
        C3165ad.m18372b(this.f11570b, 11.0f);
        RelativeLayout relativeLayout = new RelativeLayout(this.f11570b);
        addView(relativeLayout, -1, -1);
        ImageView imageView = new ImageView(this.f11570b);
        imageView.setId(520093738);
        TextView textView = new TextView(this.f11570b);
        textView.setId(520093730);
        TextView textView2 = new TextView(this.f11570b);
        textView2.setId(520093731);
        TTRatingBar2 tTRatingBar2 = new TTRatingBar2(this.f11570b, null);
        tTRatingBar2.setId(520093735);
        View pAGLogoView = new PAGLogoView(this.f11570b);
        pAGLogoView.setId(520093739);
        TextView textView3 = new TextView(this.f11570b);
        textView3.setId(520093703);
        ImageView imageView2 = new ImageView(this.f11570b);
        imageView2.setId(520093697);
        C2870a c2870a = new C2870a(imageView, textView, textView2, tTRatingBar2, pAGLogoView, textView3, imageView2);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(m18372b, m18372b);
        layoutParams.addRule(15);
        layoutParams.addRule(9);
        layoutParams.addRule(20);
        imageView.setLayoutParams(layoutParams);
        imageView.setBackgroundColor(C2535s.m13533h(this.f11570b, "tt_white"));
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        relativeLayout.addView(imageView);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, m18372b2);
        layoutParams2.setMarginStart(m18372b3);
        layoutParams2.addRule(16, textView3.getId());
        layoutParams2.addRule(17, imageView.getId());
        textView.setTextDirection(5);
        layoutParams2.leftMargin = m18372b3;
        layoutParams2.addRule(0, textView3.getId());
        layoutParams2.addRule(1, imageView.getId());
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity(80);
        textView.setMaxLines(1);
        textView.setTextColor(Color.parseColor("#FF333333"));
        textView.setTextSize(12.0f);
        textView.setLayoutParams(layoutParams2);
        relativeLayout.addView(textView);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, m18372b2);
        layoutParams3.addRule(3, textView.getId());
        layoutParams3.setMarginStart(m18372b3);
        layoutParams3.addRule(17, imageView.getId());
        layoutParams3.leftMargin = m18372b3;
        layoutParams3.topMargin = m18372b4;
        layoutParams3.addRule(1, imageView.getId());
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setMaxLines(1);
        textView2.setTextColor(Color.parseColor("#FF333333"));
        textView2.setTextSize(12.0f);
        textView2.setTypeface(Typeface.defaultFromStyle(1));
        textView2.setLayoutParams(layoutParams3);
        relativeLayout.addView(textView2);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams4.topMargin = m18372b4;
        layoutParams4.addRule(3, textView.getId());
        layoutParams4.addRule(6, textView2.getId());
        layoutParams4.setMarginStart(m18372b4);
        layoutParams4.addRule(17, textView2.getId());
        layoutParams4.addRule(16, textView3.getId());
        layoutParams4.leftMargin = m18372b4;
        layoutParams4.addRule(1, textView2.getId());
        layoutParams4.addRule(0, textView3.getId());
        tTRatingBar2.setLayoutParams(layoutParams4);
        relativeLayout.addView(tTRatingBar2);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams5.addRule(21);
        layoutParams5.setMarginEnd(m18372b5);
        layoutParams5.addRule(11);
        layoutParams5.addRule(12);
        layoutParams5.topMargin = m18372b5;
        layoutParams5.rightMargin = m18372b5;
        pAGLogoView.setLayoutParams(layoutParams5);
        relativeLayout.addView(pAGLogoView);
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams6.addRule(11);
        layoutParams6.addRule(15);
        layoutParams6.setMarginEnd(m18372b2);
        layoutParams6.addRule(21);
        layoutParams6.rightMargin = m18372b2;
        textView3.setBackgroundResource(C2535s.m13529d(this.f11570b, "tt_backup_btn_1"));
        textView3.setEllipsize(TextUtils.TruncateAt.END);
        textView3.setGravity(17);
        textView3.setMaxLines(1);
        textView3.setPadding(m18372b3, i2, m18372b3, i2);
        textView3.setText(C2535s.m13523a(this.f11570b, "tt_video_download_apk"));
        textView3.setTextColor(Color.parseColor("#f0f0f0"));
        textView3.setTextSize(10.0f);
        textView3.setLayoutParams(layoutParams6);
        relativeLayout.addView(textView3);
        int i3 = m18372b5 * 5;
        RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(i3, i3);
        layoutParams7.addRule(21);
        layoutParams7.setMarginEnd(m18372b5);
        layoutParams7.addRule(11);
        layoutParams7.topMargin = m18372b5;
        layoutParams7.rightMargin = m18372b5;
        imageView2.setScaleType(ImageView.ScaleType.FIT_XY);
        imageView2.setImageResource(C2535s.m13529d(this.f11570b, "tt_dislike_icon"));
        imageView2.setLayoutParams(layoutParams7);
        relativeLayout.addView(imageView2);
        return c2870a;
    }

    /* renamed from: f */
    private C2870a m15514f() {
        float m18372b = C3165ad.m18372b(this.f11570b, 5.0f);
        float m18372b2 = C3165ad.m18372b(this.f11570b, 7.0f);
        float m18372b3 = C3165ad.m18372b(this.f11570b, 8.0f);
        float m18372b4 = C3165ad.m18372b(this.f11570b, 18.0f);
        float m18372b5 = C3165ad.m18372b(this.f11570b, 15.0f);
        float m18372b6 = C3165ad.m18372b(this.f11570b, 45.0f);
        RelativeLayout relativeLayout = new RelativeLayout(this.f11570b);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        int i2 = (int) m18372b3;
        relativeLayout.setPadding(i2, i2, i2, i2);
        relativeLayout.setLayoutParams(layoutParams);
        addView(relativeLayout);
        TextView textView = new TextView(this.f11570b);
        textView.setId(520093730);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.width = -1;
        layoutParams2.setMarginEnd((int) m18372b4);
        textView.setTextDirection(5);
        int i3 = (int) m18372b4;
        layoutParams2.rightMargin = i3;
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity(GravityCompat.START);
        textView.setMaxLines(1);
        textView.setTextColor(Color.parseColor("#FF3E3E3E"));
        textView.setTextSize(14.0f);
        textView.setLayoutParams(layoutParams2);
        relativeLayout.addView(textView);
        TextView textView2 = new TextView(this.f11570b);
        textView2.setId(520093733);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams3.width = -1;
        layoutParams3.addRule(3, textView.getId());
        layoutParams3.topMargin = (int) (m18372b3 / 2.0f);
        layoutParams3.setMarginEnd(i3);
        textView2.setTextDirection(5);
        layoutParams3.rightMargin = i3;
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setGravity(GravityCompat.START);
        textView2.setMaxLines(2);
        textView2.setTextColor(Color.parseColor("#FFAEAEAE"));
        textView2.setTextSize(12.0f);
        textView2.setLayoutParams(layoutParams3);
        relativeLayout.addView(textView2);
        ImageView imageView = new ImageView(this.f11570b);
        imageView.setId(520093697);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -2);
        int i4 = (int) m18372b5;
        layoutParams4.width = i4;
        layoutParams4.height = i4;
        layoutParams4.addRule(21);
        layoutParams4.addRule(11);
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        imageView.setImageResource(C2535s.m13529d(this.f11570b, "tt_titlebar_close_press_for_dark"));
        imageView.setLayoutParams(layoutParams4);
        relativeLayout.addView(imageView);
        LinearLayout linearLayout = new LinearLayout(this.f11570b);
        linearLayout.setLayoutDirection(3);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams5.addRule(3, textView2.getId());
        linearLayout.setLayoutParams(layoutParams5);
        linearLayout.setOrientation(0);
        relativeLayout.addView(linearLayout);
        FrameLayout frameLayout = new FrameLayout(this.f11570b);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(0, -1);
        layoutParams6.weight = 1.0f;
        frameLayout.setLayoutParams(layoutParams6);
        linearLayout.addView(frameLayout);
        RatioImageView ratioImageView = new RatioImageView(this.f11570b);
        ratioImageView.setId(520093736);
        ratioImageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        frameLayout.addView(ratioImageView, new FrameLayout.LayoutParams(-1, -1));
        LinearLayout linearLayout2 = new LinearLayout(this.f11570b);
        linearLayout2.setId(520093737);
        LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(0, -1);
        layoutParams7.weight = 1.0f;
        linearLayout2.setGravity(17);
        linearLayout2.setOrientation(1);
        linearLayout2.setLayoutParams(layoutParams7);
        linearLayout.addView(linearLayout2);
        ImageView imageView2 = new ImageView(this.f11570b);
        imageView2.setId(520093738);
        LinearLayout.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(-2, -2);
        int i5 = (int) m18372b6;
        layoutParams8.width = i5;
        layoutParams8.height = i5;
        imageView2.setScaleType(ImageView.ScaleType.FIT_XY);
        imageView2.setLayoutParams(layoutParams8);
        linearLayout2.addView(imageView2);
        TextView textView3 = new TextView(this.f11570b);
        textView3.setId(520093730);
        LinearLayout.LayoutParams layoutParams9 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams9.topMargin = (int) m18372b2;
        textView3.setEllipsize(TextUtils.TruncateAt.END);
        textView3.setGravity(17);
        textView3.setMaxLines(1);
        textView3.setTextColor(Color.parseColor("#FF3E3E3E"));
        textView3.setTextSize(12.0f);
        textView3.setLayoutParams(layoutParams9);
        linearLayout2.addView(textView3);
        TextView textView4 = new TextView(this.f11570b);
        textView4.setId(520093703);
        LinearLayout.LayoutParams layoutParams10 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams10.topMargin = (int) (m18372b3 * 2.0f);
        textView4.setBackgroundResource(C2535s.m13529d(this.f11570b, "tt_backup_btn_1"));
        textView4.setEllipsize(TextUtils.TruncateAt.END);
        textView4.setMaxLines(1);
        int i6 = (int) (m18372b * 2.0f);
        int i7 = (int) m18372b;
        textView4.setPadding(i6, i7, i6, i7);
        textView4.setText(C2535s.m13523a(this.f11570b, "tt_video_download_apk"));
        textView4.setTextColor(C2535s.m13533h(this.f11570b, "tt_white"));
        textView4.setTextSize(10.0f);
        textView4.setLayoutParams(layoutParams10);
        linearLayout2.addView(textView4);
        View pAGLogoView = new PAGLogoView(this.f11570b);
        pAGLogoView.setId(520093739);
        RelativeLayout.LayoutParams layoutParams11 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams11.addRule(12);
        pAGLogoView.setLayoutParams(layoutParams11);
        relativeLayout.addView(pAGLogoView);
        return new C2870a(imageView2, textView, pAGLogoView, textView4, imageView, textView3, textView2, ratioImageView);
    }

    /* renamed from: g */
    private C2870a m15517g() {
        float m18372b = C3165ad.m18372b(this.f11570b, 4.0f);
        float m18372b2 = C3165ad.m18372b(this.f11570b, 5.0f);
        float m18372b3 = C3165ad.m18372b(this.f11570b, 8.0f);
        float m18372b4 = C3165ad.m18372b(this.f11570b, 15.0f);
        float m18372b5 = C3165ad.m18372b(this.f11570b, 18.0f);
        RelativeLayout relativeLayout = new RelativeLayout(this.f11570b);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        int i2 = (int) m18372b3;
        relativeLayout.setPadding(i2, i2, i2, i2);
        relativeLayout.setLayoutParams(layoutParams);
        addView(relativeLayout);
        TextView textView = new TextView(this.f11570b);
        textView.setId(520093730);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams2.width = -1;
        layoutParams2.setMarginEnd((int) m18372b5);
        textView.setTextDirection(5);
        layoutParams2.rightMargin = (int) m18372b5;
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity(GravityCompat.START);
        textView.setMaxLines(1);
        textView.setTextColor(Color.parseColor("#FF3E3E3E"));
        textView.setTextSize(14.0f);
        textView.setLayoutParams(layoutParams2);
        relativeLayout.addView(textView);
        ImageView imageView = new ImageView(this.f11570b);
        imageView.setId(520093697);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
        int i3 = (int) m18372b4;
        layoutParams3.width = i3;
        layoutParams3.height = i3;
        layoutParams3.addRule(21);
        layoutParams3.addRule(11);
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        imageView.setImageResource(C2535s.m13529d(this.f11570b, "tt_titlebar_close_press_for_dark"));
        imageView.setLayoutParams(layoutParams3);
        relativeLayout.addView(imageView);
        TextView textView2 = new TextView(this.f11570b);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -2);
        textView2.setId(520093703);
        layoutParams4.addRule(11);
        layoutParams4.addRule(21);
        layoutParams4.addRule(12);
        layoutParams4.topMargin = i2;
        textView2.setBackgroundResource(C2535s.m13529d(this.f11570b, "tt_backup_btn_1"));
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setGravity(17);
        textView2.setMaxLines(1);
        int i4 = (int) (2.0f * m18372b2);
        int i5 = (int) m18372b2;
        textView2.setPadding(i4, i5, i4, i5);
        textView2.setText(C2535s.m13523a(this.f11570b, "tt_video_download_apk"));
        textView2.setTextColor(C2535s.m13533h(this.f11570b, "tt_white"));
        textView2.setTextSize(10.0f);
        textView2.setLayoutParams(layoutParams4);
        relativeLayout.addView(textView2);
        TextView textView3 = new TextView(this.f11570b);
        textView3.setId(520093733);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams5.addRule(4, textView2.getId());
        layoutParams5.addRule(20);
        layoutParams5.addRule(16, textView2.getId());
        textView3.setTextDirection(5);
        layoutParams5.addRule(12);
        layoutParams5.rightMargin = (int) m18372b;
        layoutParams5.addRule(0, textView2.getId());
        textView3.setEllipsize(TextUtils.TruncateAt.END);
        textView3.setGravity(GravityCompat.START);
        textView3.setMaxLines(1);
        textView3.setTextColor(Color.parseColor("#FFAEAEAE"));
        textView3.setTextSize(12.0f);
        textView3.setLayoutParams(layoutParams5);
        relativeLayout.addView(textView3);
        FrameLayout frameLayout = new FrameLayout(this.f11570b);
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams6.addRule(2, textView2.getId());
        layoutParams6.addRule(3, textView.getId());
        layoutParams6.topMargin = i2;
        frameLayout.setLayoutParams(layoutParams6);
        relativeLayout.addView(frameLayout);
        RatioFrameLayout ratioFrameLayout = new RatioFrameLayout(this.f11570b);
        ratioFrameLayout.setId(520093736);
        FrameLayout.LayoutParams layoutParams7 = new FrameLayout.LayoutParams(-2, -1);
        layoutParams7.gravity = 17;
        ratioFrameLayout.setLayoutParams(layoutParams7);
        frameLayout.addView(ratioFrameLayout);
        View pAGLogoView = new PAGLogoView(this.f11570b);
        pAGLogoView.setId(520093739);
        RelativeLayout.LayoutParams layoutParams8 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams8.addRule(2, textView2.getId());
        pAGLogoView.setLayoutParams(layoutParams8);
        relativeLayout.addView(pAGLogoView);
        return new C2870a(textView, pAGLogoView, textView2, imageView, textView3, ratioFrameLayout);
    }

    public void setAdInteractionListener(PAGBannerAdWrapperListener pAGBannerAdWrapperListener) {
        this.f10847q = pAGBannerAdWrapperListener;
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.bannerexpress.BannerExpressBackupView$a */
    private static class C2870a {

        /* renamed from: a */
        public RatioImageView f10855a;

        /* renamed from: b */
        public TextView f10856b;

        /* renamed from: c */
        public TextView f10857c;

        /* renamed from: d */
        ImageView f10858d;

        /* renamed from: e */
        TextView f10859e;

        /* renamed from: f */
        TextView f10860f;

        /* renamed from: g */
        TTRatingBar2 f10861g;

        /* renamed from: h */
        View f10862h;

        /* renamed from: i */
        TextView f10863i;

        /* renamed from: j */
        ImageView f10864j;

        /* renamed from: k */
        private RatioFrameLayout f10865k;

        C2870a(ImageView imageView, TextView textView, TextView textView2, TTRatingBar2 tTRatingBar2, View view, TextView textView3, ImageView imageView2) {
            this.f10858d = imageView;
            this.f10859e = textView;
            this.f10860f = textView2;
            this.f10861g = tTRatingBar2;
            this.f10862h = view;
            this.f10863i = textView3;
            this.f10864j = imageView2;
        }

        C2870a(ImageView imageView, TextView textView, View view, TextView textView2, ImageView imageView2, TextView textView3, TextView textView4, RatioImageView ratioImageView) {
            this(imageView, textView, null, null, view, textView2, imageView2);
            this.f10857c = textView3;
            this.f10856b = textView4;
            this.f10855a = ratioImageView;
        }

        C2870a(TextView textView, View view, TextView textView2, ImageView imageView, TextView textView3, RatioFrameLayout ratioFrameLayout) {
            this(null, textView, null, null, view, textView2, imageView);
            this.f10856b = textView3;
            this.f10865k = ratioFrameLayout;
        }
    }
}

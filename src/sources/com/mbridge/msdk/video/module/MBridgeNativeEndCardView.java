package com.mbridge.msdk.video.module;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.dycreator.baseview.MBHeatLevelLayoutView;
import com.mbridge.msdk.dycreator.baseview.MBStarLevelLayoutView;
import com.mbridge.msdk.dycreator.baseview.cusview.MBridgeBaitClickView;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.p335c.C7532b;
import com.mbridge.msdk.foundation.p335c.InterfaceC7530a;
import com.mbridge.msdk.foundation.same.C7604a;
import com.mbridge.msdk.foundation.same.p341c.C7617b;
import com.mbridge.msdk.foundation.same.p341c.InterfaceC7618c;
import com.mbridge.msdk.foundation.same.p344f.C7630b;
import com.mbridge.msdk.foundation.same.report.C7697m;
import com.mbridge.msdk.foundation.same.report.C7701q;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7717af;
import com.mbridge.msdk.foundation.tools.C7723al;
import com.mbridge.msdk.shake.AbstractC8113b;
import com.mbridge.msdk.shake.C8112a;
import com.mbridge.msdk.shake.MBShakeView;
import com.mbridge.msdk.video.dynview.moffer.C8304a;
import com.mbridge.msdk.video.dynview.widget.MBridgeLevelLayoutView;
import com.mbridge.msdk.video.module.p415a.p416a.C8385j;
import com.mbridge.msdk.video.module.p417b.C8391a;
import com.mbridge.msdk.video.signal.factory.C8506b;
import com.mbridge.msdk.videocommon.view.RoundImageView;
import com.mbridge.msdk.videocommon.view.StarLevelView;
import com.mbridge.msdk.widget.AbstractViewOnClickListenerC8540a;
import com.mbridge.msdk.widget.FeedBackButton;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class MBridgeNativeEndCardView extends MBridgeBaseView {

    /* renamed from: A */
    private LinearLayout f23728A;

    /* renamed from: B */
    private Runnable f23729B;

    /* renamed from: C */
    private RelativeLayout f23730C;

    /* renamed from: D */
    private C8506b f23731D;

    /* renamed from: E */
    private boolean f23732E;

    /* renamed from: F */
    private boolean f23733F;

    /* renamed from: G */
    private boolean f23734G;

    /* renamed from: H */
    private boolean f23735H;

    /* renamed from: I */
    private int f23736I;

    /* renamed from: J */
    private AlphaAnimation f23737J;

    /* renamed from: K */
    private int f23738K;

    /* renamed from: L */
    private int f23739L;

    /* renamed from: M */
    private int f23740M;

    /* renamed from: N */
    private int f23741N;

    /* renamed from: O */
    private Bitmap f23742O;

    /* renamed from: P */
    private View f23743P;

    /* renamed from: Q */
    private View f23744Q;

    /* renamed from: R */
    private FeedBackButton f23745R;

    /* renamed from: S */
    private String f23746S;

    /* renamed from: T */
    private CampaignUnit f23747T;

    /* renamed from: U */
    private MBShakeView f23748U;

    /* renamed from: V */
    private AbstractC8113b f23749V;

    /* renamed from: W */
    private MBridgeBaitClickView f23750W;

    /* renamed from: aa */
    private boolean f23751aa;

    /* renamed from: n */
    private ViewGroup f23752n;

    /* renamed from: o */
    private ViewGroup f23753o;

    /* renamed from: p */
    private RelativeLayout f23754p;

    /* renamed from: q */
    private RelativeLayout f23755q;

    /* renamed from: r */
    private ImageView f23756r;

    /* renamed from: s */
    private ImageView f23757s;

    /* renamed from: t */
    private ImageView f23758t;

    /* renamed from: u */
    private ImageView f23759u;

    /* renamed from: v */
    private ImageView f23760v;

    /* renamed from: w */
    private TextView f23761w;

    /* renamed from: x */
    private TextView f23762x;

    /* renamed from: y */
    private TextView f23763y;

    /* renamed from: z */
    private LinearLayout f23764z;

    @Override // com.mbridge.msdk.video.module.MBridgeBaseView
    public void init(Context context) {
    }

    public void setCloseBtnDelay(int i2) {
        this.f23736I = i2;
    }

    public void setUnitId(String str) {
        this.f23746S = str;
    }

    public MBridgeNativeEndCardView(Context context) {
        super(context);
        this.f23732E = false;
        this.f23733F = false;
        this.f23734G = false;
        this.f23735H = false;
        this.f23736I = 0;
        this.f23751aa = false;
    }

    public MBridgeNativeEndCardView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f23732E = false;
        this.f23733F = false;
        this.f23734G = false;
        this.f23735H = false;
        this.f23736I = 0;
        this.f23751aa = false;
    }

    public MBridgeNativeEndCardView(Context context, AttributeSet attributeSet, boolean z, int i2, boolean z2, int i3, int i4) {
        super(context, attributeSet, z, i2, z2, i3, i4);
        this.f23732E = false;
        this.f23733F = false;
        this.f23734G = false;
        this.f23735H = false;
        this.f23736I = 0;
        this.f23751aa = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        int parseInt;
        int parseInt2;
        int i2;
        MBridgeBaitClickView mBridgeBaitClickView;
        super.onAttachedToWindow();
        if (this.f23729B == null) {
            this.f23729B = new Runnable() { // from class: com.mbridge.msdk.video.module.MBridgeNativeEndCardView.1
                @Override // java.lang.Runnable
                public final void run() {
                    MBridgeNativeEndCardView.this.f23733F = true;
                    if (MBridgeNativeEndCardView.this.f23743P != null) {
                        MBridgeNativeEndCardView.this.f23743P.setVisibility(0);
                    }
                }
            };
        }
        Runnable runnable = this.f23729B;
        if (runnable != null) {
            postDelayed(runnable, this.f23736I * 1000);
            if (!this.f23734G) {
                this.f23734G = true;
            }
            try {
                if (this.f23610b != null && this.f23610b.isDynamicView()) {
                    String str = this.f23610b.getendcard_url();
                    if (TextUtils.isEmpty(str)) {
                        str = this.f23610b.getEndScreenUrl();
                    }
                    String m26320a = C7723al.m26320a(str, "alac");
                    if (!TextUtils.isEmpty(m26320a) && m26320a.equals("1")) {
                        postDelayed(new Runnable() { // from class: com.mbridge.msdk.video.module.MBridgeNativeEndCardView.8
                            @Override // java.lang.Runnable
                            public final void run() {
                                MBridgeNativeEndCardView.m28359a(MBridgeNativeEndCardView.this, 2);
                            }
                        }, 1000L);
                    }
                }
            } catch (Throwable th) {
                C7712aa.m26198d(MBridgeBaseView.TAG, th.getMessage());
            }
        }
        try {
            if (this.f23610b != null && this.f23610b.isDynamicView()) {
                String str2 = this.f23610b.getendcard_url();
                if (TextUtils.isEmpty(str2)) {
                    str2 = this.f23610b.getEndScreenUrl();
                }
                String m26320a2 = C7723al.m26320a(str2, "bait_click");
                try {
                    i2 = Integer.parseInt(m26320a2);
                } catch (Throwable th2) {
                    C7712aa.m26198d(MBridgeBaseView.TAG, th2.getMessage());
                    i2 = 1;
                }
                if (!TextUtils.isEmpty(m26320a2) && i2 != 0 && (mBridgeBaitClickView = this.f23750W) != null) {
                    mBridgeBaitClickView.setVisibility(0);
                    this.f23750W.init(1342177280, i2);
                    this.f23750W.startAnimation();
                    this.f23750W.setOnClickListener(new View.OnClickListener() { // from class: com.mbridge.msdk.video.module.MBridgeNativeEndCardView.7
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            MBridgeNativeEndCardView.m28359a(MBridgeNativeEndCardView.this, 0);
                        }
                    });
                }
            }
        } catch (Throwable th3) {
            C7712aa.m26198d(MBridgeBaseView.TAG, th3.getMessage());
        }
        try {
            if (this.f23610b != null && this.f23610b.isDynamicView()) {
                String str3 = this.f23610b.getendcard_url();
                if (TextUtils.isEmpty(str3)) {
                    str3 = this.f23610b.getEndScreenUrl();
                }
                String m26320a3 = C7723al.m26320a(str3, "shake_show");
                String m26320a4 = C7723al.m26320a(str3, "shake_strength");
                String m26320a5 = C7723al.m26320a(str3, "shake_time");
                if (!TextUtils.isEmpty(m26320a3) && m26320a3.equals("1") && this.f23748U == null) {
                    MBridgeBaitClickView mBridgeBaitClickView2 = this.f23750W;
                    if (mBridgeBaitClickView2 != null) {
                        mBridgeBaitClickView2.setVisibility(8);
                    }
                    MBShakeView mBShakeView = new MBShakeView(getContext());
                    this.f23748U = mBShakeView;
                    mBShakeView.initView(this.f23610b.getAdCall(), true);
                    RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
                    if (!isLandscape()) {
                        layoutParams.addRule(2, filterFindViewId(this.f23751aa, "mbridge_iv_logo"));
                        layoutParams.addRule(14);
                        this.f23748U.setPadding(0, 0, 0, C7717af.m26267b(getContext(), 20.0f));
                    } else {
                        layoutParams.addRule(13);
                    }
                    this.f23748U.setLayoutParams(layoutParams);
                    RelativeLayout relativeLayout = this.f23754p;
                    if (relativeLayout != null && relativeLayout.isShown()) {
                        this.f23754p.addView(this.f23748U);
                        View view = this.f23744Q;
                        if (view != null) {
                            view.setVisibility(4);
                        }
                        this.f23744Q.setVisibility(4);
                        this.f23748U.setOnClickListener(new View.OnClickListener() { // from class: com.mbridge.msdk.video.module.MBridgeNativeEndCardView.5
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                MBridgeNativeEndCardView.m28359a(MBridgeNativeEndCardView.this, 0);
                            }
                        });
                        int i3 = 10;
                        if (!TextUtils.isEmpty(m26320a4) && (parseInt2 = Integer.parseInt(m26320a4)) > 0) {
                            i3 = parseInt2;
                        }
                        int i4 = 5000;
                        if (!TextUtils.isEmpty(m26320a5) && (parseInt = Integer.parseInt(m26320a5)) > 0) {
                            i4 = parseInt * 1000;
                        }
                        this.f23749V = new AbstractC8113b(i3, i4) { // from class: com.mbridge.msdk.video.module.MBridgeNativeEndCardView.6
                            @Override // com.mbridge.msdk.shake.AbstractC8113b
                            /* renamed from: a */
                            public final void mo24730a() {
                                if (!MBridgeNativeEndCardView.this.f23735H && MBridgeNativeEndCardView.this.f23734G) {
                                    MBridgeNativeEndCardView.this.f23615g = 0.0f;
                                    MBridgeNativeEndCardView.this.f23616h = 0.0f;
                                    MBridgeNativeEndCardView.m28359a(MBridgeNativeEndCardView.this, 4);
                                }
                            }
                        };
                        C8112a.m27553a().m27554a(this.f23749V);
                    }
                }
            }
        } catch (Throwable th4) {
            C7712aa.m26198d(MBridgeBaseView.TAG, th4.getMessage());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Runnable runnable = this.f23729B;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
        if (this.f23749V != null) {
            C8112a.m27553a().m27555b(this.f23749V);
            this.f23749V = null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x003f, code lost:
    
        if (r6.f23619k != false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x005b, code lost:
    
        r1 = "mbridge_reward_endcard_native_land";
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x005c, code lost:
    
        r3 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0058, code lost:
    
        if (r6.f23619k != false) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setLayout() {
        /*
            r6 = this;
            boolean r0 = r6.f23617i
            if (r0 == 0) goto L25
            com.mbridge.msdk.video.dynview.j.c r0 = new com.mbridge.msdk.video.dynview.j.c
            r0.<init>()
            android.content.Context r1 = r6.getContext()
            com.mbridge.msdk.foundation.entity.CampaignEx r2 = r6.f23610b
            int r3 = r6.f23618j
            java.lang.String r4 = "en_"
            com.mbridge.msdk.video.dynview.c r0 = r0.m28280a(r1, r2, r3, r4)
            com.mbridge.msdk.video.dynview.b r1 = com.mbridge.msdk.video.dynview.C8268b.m28128a()
            com.mbridge.msdk.video.module.MBridgeNativeEndCardView$9 r2 = new com.mbridge.msdk.video.module.MBridgeNativeEndCardView$9
            r2.<init>()
            r1.m28129a(r0, r2)
            goto L96
        L25:
            int r0 = r6.f23620l
            java.lang.String r1 = "mbridge_reward_endcard_native_half_landscape"
            java.lang.String r2 = "mbridge_reward_endcard_native_land"
            java.lang.String r3 = "mbridge_reward_endcard_native_half_portrait"
            java.lang.String r4 = "mbridge_reward_endcard_native_hor"
            if (r0 != 0) goto L42
            boolean r0 = r6.f23619k
            if (r0 == 0) goto L36
            goto L37
        L36:
            r3 = r4
        L37:
            boolean r0 = r6.isLandscape()
            if (r0 == 0) goto L5d
            boolean r0 = r6.f23619k
            if (r0 == 0) goto L5b
            goto L5c
        L42:
            int r0 = r6.f23620l
            r5 = 1
            if (r0 != r5) goto L4e
            boolean r0 = r6.f23619k
            if (r0 == 0) goto L4c
            goto L51
        L4c:
            r3 = r4
            goto L51
        L4e:
            java.lang.String r0 = ""
            r3 = r0
        L51:
            int r0 = r6.f23620l
            r4 = 2
            if (r0 != r4) goto L5d
            boolean r0 = r6.f23619k
            if (r0 == 0) goto L5b
            goto L5c
        L5b:
            r1 = r2
        L5c:
            r3 = r1
        L5d:
            int r0 = r6.findLayout(r3)
            if (r0 <= 0) goto L96
            boolean r1 = r6.isLandscape()
            r2 = 0
            if (r1 == 0) goto L7e
            android.view.LayoutInflater r1 = r6.f23611c
            android.view.View r0 = r1.inflate(r0, r2)
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            r6.f23753o = r0
            r6.addView(r0)
            android.view.ViewGroup r0 = r6.f23753o
            boolean r0 = r6.m28366b(r0)
            goto L91
        L7e:
            android.view.LayoutInflater r1 = r6.f23611c
            android.view.View r0 = r1.inflate(r0, r2)
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            r6.f23752n = r0
            r6.addView(r0)
            android.view.ViewGroup r0 = r6.f23752n
            boolean r0 = r6.m28366b(r0)
        L91:
            r6.f23614f = r0
            r6.m28357a()
        L96:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.video.module.MBridgeNativeEndCardView.setLayout():void");
    }

    public void preLoadData(C8506b c8506b) {
        this.f23731D = c8506b;
        try {
            if (this.f23610b == null || !this.f23614f) {
                return;
            }
            C7617b.m25692a(this.f23609a.getApplicationContext()).m25705a(this.f23610b.getImageUrl(), new InterfaceC7618c() { // from class: com.mbridge.msdk.video.module.MBridgeNativeEndCardView.10
                @Override // com.mbridge.msdk.foundation.same.p341c.InterfaceC7618c
                public final void onFailedLoad(String str, String str2) {
                }

                @Override // com.mbridge.msdk.foundation.same.p341c.InterfaceC7618c
                public final void onSuccessLoad(Bitmap bitmap, String str) {
                    if (bitmap == null || bitmap.isRecycled()) {
                        return;
                    }
                    try {
                        if (MBridgeNativeEndCardView.this.f23757s != null) {
                            if (MBridgeNativeEndCardView.this.f23617i) {
                                MBridgeNativeEndCardView.this.f23757s.setBackground(null);
                            }
                            MBridgeNativeEndCardView.this.f23757s.setImageBitmap(bitmap);
                        }
                        MBridgeNativeEndCardView.m28360a(MBridgeNativeEndCardView.this, bitmap);
                    } catch (Throwable unused) {
                        if (MBridgeNativeEndCardView.this.f23756r != null) {
                            MBridgeNativeEndCardView.this.f23756r.setVisibility(4);
                        }
                    }
                }
            });
            C7617b.m25692a(this.f23609a.getApplicationContext()).m25705a(this.f23610b.getIconUrl(), new C8385j(this.f23758t, C7717af.m26267b(C7535b.m25216d().m25238g(), 8.0f)));
            this.f23761w.setText(this.f23610b.getAppName());
            View view = this.f23744Q;
            if (view != null && (view instanceof TextView)) {
                ((TextView) view).setText(this.f23610b.getAdCall());
            }
            TextView textView = this.f23762x;
            if (textView != null) {
                textView.setText(this.f23610b.getAppDesc());
            }
            TextView textView2 = this.f23763y;
            if (textView2 != null) {
                textView2.setText(this.f23610b.getNumberRating() + ")");
            }
            this.f23764z.removeAllViews();
            double rating = this.f23610b.getRating();
            if (rating <= 0.0d) {
                rating = 5.0d;
            }
            LinearLayout linearLayout = this.f23764z;
            if (linearLayout instanceof StarLevelView) {
                ((StarLevelView) linearLayout).initScore(rating);
            }
            LinearLayout linearLayout2 = this.f23764z;
            if (linearLayout2 instanceof MBridgeLevelLayoutView) {
                ((MBridgeLevelLayoutView) linearLayout2).setRatingAndUser(rating, this.f23610b.getNumberRating());
            }
            LinearLayout linearLayout3 = this.f23764z;
            if (linearLayout3 instanceof MBStarLevelLayoutView) {
                ((MBStarLevelLayoutView) linearLayout3).setRating((int) rating);
            }
            LinearLayout linearLayout4 = this.f23728A;
            if (linearLayout4 != null && (linearLayout4 instanceof MBHeatLevelLayoutView)) {
                ((MBHeatLevelLayoutView) linearLayout4).setHeatCount(this.f23610b.getNumberRating());
            }
            if (!TextUtils.isEmpty(this.f23610b.getendcard_url()) && this.f23610b.getendcard_url().contains("alecfc=1")) {
                this.f23732E = true;
            }
            String language = Locale.getDefault().getLanguage();
            if (!TextUtils.isEmpty(language) && language.equals("zh")) {
                this.f23759u.setImageDrawable(getResources().getDrawable(getResources().getIdentifier("mbridge_reward_flag_cn", "drawable", C7535b.m25216d().m25227b())));
            } else {
                this.f23759u.setImageDrawable(getResources().getDrawable(getResources().getIdentifier("mbridge_reward_flag_en", "drawable", C7535b.m25216d().m25227b())));
            }
            C7717af.m26256a(2, this.f23760v, this.f23610b, this.f23609a, true, new InterfaceC7530a() { // from class: com.mbridge.msdk.video.module.MBridgeNativeEndCardView.11
                @Override // com.mbridge.msdk.foundation.p335c.InterfaceC7530a
                /* renamed from: a */
                public final void mo24072a() {
                    MBridgeNativeEndCardView.this.f23735H = true;
                }

                @Override // com.mbridge.msdk.foundation.p335c.InterfaceC7530a
                /* renamed from: b */
                public final void mo24074b() {
                    MBridgeNativeEndCardView.this.f23735H = false;
                }

                @Override // com.mbridge.msdk.foundation.p335c.InterfaceC7530a
                /* renamed from: a */
                public final void mo24073a(String str) {
                    MBridgeNativeEndCardView.this.f23735H = false;
                }
            });
            if (this.f23733F) {
                return;
            }
            this.f23743P.setVisibility(8);
        } catch (Throwable th) {
            C7712aa.m26192a(MBridgeBaseView.TAG, th.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m28357a() {
        mo28316c();
        if (!this.f23614f) {
            this.f23613e.mo28042a(104, "");
        }
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 100.0f);
        this.f23737J = alphaAnimation;
        alphaAnimation.setDuration(200L);
    }

    @Override // com.mbridge.msdk.video.module.MBridgeBaseView
    public void onSelfConfigurationChanged(Configuration configuration) {
        super.onSelfConfigurationChanged(configuration);
        if (this.f23610b == null || !this.f23610b.isDynamicView()) {
            RelativeLayout relativeLayout = this.f23730C;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(4);
            }
            this.f23612d = configuration.orientation;
            if (this.f23612d == 2) {
                removeView(this.f23752n);
                m28358a(this.f23753o);
            } else {
                removeView(this.f23753o);
                m28358a(this.f23752n);
            }
        }
    }

    public boolean canBackPress() {
        View view = this.f23743P;
        return view != null && view.getVisibility() == 0;
    }

    public void notifyShowListener() {
        this.f23613e.mo28042a(110, "");
    }

    /* renamed from: a */
    private void m28358a(View view) {
        if (view == null) {
            setLayout();
            preLoadData(this.f23731D);
        } else {
            if (view.getParent() != null) {
                ((ViewGroup) view.getParent()).removeView(view);
            }
            addView(view);
            m28366b(view);
            mo28316c();
        }
        m28364b();
    }

    @Override // com.mbridge.msdk.video.module.MBridgeBaseView
    /* renamed from: c */
    protected final void mo28316c() {
        if (this.f23614f) {
            this.f23754p.setOnClickListener(new View.OnClickListener() { // from class: com.mbridge.msdk.video.module.MBridgeNativeEndCardView.13
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    if (MBridgeNativeEndCardView.this.f23732E) {
                        MBridgeNativeEndCardView.m28359a(MBridgeNativeEndCardView.this, 1);
                    }
                }
            });
            this.f23743P.setOnClickListener(new View.OnClickListener() { // from class: com.mbridge.msdk.video.module.MBridgeNativeEndCardView.14
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    if (MBridgeNativeEndCardView.this.f23617i) {
                        try {
                            C8304a.m28288a().m28295b();
                        } catch (Exception e2) {
                            C7712aa.m26198d(MBridgeBaseView.TAG, e2.getMessage());
                        }
                        try {
                            if (MBridgeNativeEndCardView.this.f23610b != null) {
                                HashMap hashMap = new HashMap();
                                String m26320a = C7723al.m26320a(MBridgeNativeEndCardView.this.f23610b.getendcard_url(), "ec_id");
                                String m26320a2 = C7723al.m26320a(MBridgeNativeEndCardView.this.f23610b.getendcard_url(), "mof");
                                hashMap.put("type", "choseFromTwoClose");
                                hashMap.put("endcard_id", m26320a);
                                hashMap.put("mof", m26320a2);
                                C8391a.m28483a("2000103", MBridgeNativeEndCardView.this.f23610b, hashMap);
                            }
                        } catch (Exception e3) {
                            if (MBridgeConstans.DEBUG) {
                                e3.printStackTrace();
                            }
                        }
                    }
                    try {
                        if (MBridgeNativeEndCardView.this.f23610b != null) {
                            HashMap hashMap2 = new HashMap();
                            hashMap2.put("type", "2");
                            C7697m.m26065a().m26099c(MBridgeNativeEndCardView.this.f23610b.getCurrentLRid(), "2000152", hashMap2);
                            C7697m.m26065a().m26083a("2000134", MBridgeNativeEndCardView.this.f23610b, new HashMap());
                        }
                    } catch (Throwable th) {
                        if (MBridgeConstans.DEBUG) {
                            th.printStackTrace();
                        }
                    }
                    MBridgeNativeEndCardView.this.f23613e.mo28042a(104, "");
                }
            });
            this.f23744Q.setOnClickListener(new AbstractViewOnClickListenerC8540a() { // from class: com.mbridge.msdk.video.module.MBridgeNativeEndCardView.15
                @Override // com.mbridge.msdk.widget.AbstractViewOnClickListenerC8540a
                /* renamed from: a */
                protected final void mo26913a(View view) {
                    MBridgeNativeEndCardView.m28359a(MBridgeNativeEndCardView.this, 0);
                }
            });
            this.f23758t.setOnClickListener(new AbstractViewOnClickListenerC8540a() { // from class: com.mbridge.msdk.video.module.MBridgeNativeEndCardView.16
                @Override // com.mbridge.msdk.widget.AbstractViewOnClickListenerC8540a
                /* renamed from: a */
                protected final void mo26913a(View view) {
                    MBridgeNativeEndCardView.m28359a(MBridgeNativeEndCardView.this, 0);
                }
            });
            this.f23757s.setOnClickListener(new AbstractViewOnClickListenerC8540a() { // from class: com.mbridge.msdk.video.module.MBridgeNativeEndCardView.2
                @Override // com.mbridge.msdk.widget.AbstractViewOnClickListenerC8540a
                /* renamed from: a */
                protected final void mo26913a(View view) {
                    MBridgeNativeEndCardView.m28359a(MBridgeNativeEndCardView.this, 0);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public boolean m28366b(View view) {
        try {
            this.f23754p = (RelativeLayout) view.findViewById(filterFindViewId(this.f23751aa, "mbridge_native_ec_layout"));
            this.f23755q = (RelativeLayout) view.findViewById(filterFindViewId(this.f23751aa, "mbridge_native_ec_layer_layout"));
            this.f23757s = (ImageView) view.findViewById(filterFindViewId(this.f23751aa, "mbridge_iv_adbanner"));
            this.f23758t = (ImageView) view.findViewById(filterFindViewId(this.f23751aa, "mbridge_iv_icon"));
            this.f23759u = (ImageView) view.findViewById(filterFindViewId(this.f23751aa, "mbridge_iv_flag"));
            this.f23760v = (ImageView) view.findViewById(filterFindViewId(this.f23751aa, "mbridge_iv_link"));
            this.f23761w = (TextView) view.findViewById(filterFindViewId(this.f23751aa, "mbridge_tv_apptitle"));
            this.f23764z = (LinearLayout) view.findViewById(filterFindViewId(this.f23751aa, "mbridge_sv_starlevel"));
            this.f23728A = (LinearLayout) view.findViewById(filterFindViewId(this.f23751aa, "mbridge_sv_heat_count_level"));
            this.f23743P = view.findViewById(filterFindViewId(this.f23751aa, "mbridge_iv_close"));
            this.f23744Q = view.findViewById(filterFindViewId(this.f23751aa, "mbridge_tv_cta"));
            this.f23745R = (FeedBackButton) view.findViewById(filterFindViewId(this.f23751aa, "mbridge_native_endcard_feed_btn"));
            this.f23730C = (RelativeLayout) view.findViewById(filterFindViewId(this.f23751aa, "mbridge_native_ec_controller"));
            this.f23756r = (ImageView) view.findViewById(filterFindViewId(this.f23751aa, "mbridge_iv_adbanner_bg"));
            this.f23750W = (MBridgeBaitClickView) findViewById(filterFindViewId(this.f23751aa, "mbridge_animation_click_view"));
            if (this.f23617i) {
                ImageView imageView = this.f23757s;
                if (imageView != null && (imageView instanceof RoundImageView)) {
                    ((RoundImageView) imageView).setBorderRadius(10);
                }
                ImageView imageView2 = this.f23758t;
                if (imageView2 != null && (imageView2 instanceof RoundImageView)) {
                    ((RoundImageView) imageView2).setBorderRadius(10);
                }
                return isNotNULL(this.f23756r, this.f23757s, this.f23758t, this.f23761w, this.f23764z, this.f23743P, this.f23744Q);
            }
            this.f23762x = (TextView) view.findViewById(filterFindViewId(this.f23751aa, "mbridge_tv_appdesc"));
            TextView textView = (TextView) view.findViewById(filterFindViewId(this.f23751aa, "mbridge_tv_number"));
            this.f23763y = textView;
            return isNotNULL(this.f23756r, this.f23757s, this.f23758t, this.f23761w, this.f23762x, textView, this.f23764z, this.f23743P, this.f23744Q);
        } catch (Throwable th) {
            C7712aa.m26196b(MBridgeBaseView.TAG, th.getMessage(), th);
            return false;
        }
    }

    public Bitmap blurBitmap(Bitmap bitmap) {
        try {
            Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_4444);
            RenderScript create = RenderScript.create(this.f23609a.getApplicationContext());
            ScriptIntrinsicBlur create2 = ScriptIntrinsicBlur.create(create, Element.U8_4(create));
            Allocation createFromBitmap = Allocation.createFromBitmap(create, bitmap);
            Allocation createFromBitmap2 = Allocation.createFromBitmap(create, createBitmap);
            create2.setRadius(25.0f);
            create2.setInput(createFromBitmap);
            create2.forEach(createFromBitmap2);
            createFromBitmap2.copyTo(createBitmap);
            create.destroy();
            return createBitmap;
        } catch (Throwable unused) {
            return null;
        }
    }

    public void setNotchPadding(int i2, int i3, int i4, int i5) {
        C7712aa.m26198d(MBridgeBaseView.TAG, "NOTCH NativeEndCard " + String.format("%1s-%2s-%3s-%4s", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5)));
        this.f23738K = i2;
        this.f23739L = i3;
        this.f23740M = i4;
        this.f23741N = i5;
        m28364b();
    }

    /* renamed from: b */
    private void m28364b() {
        RelativeLayout relativeLayout;
        if (!this.f23614f || (relativeLayout = this.f23730C) == null) {
            return;
        }
        relativeLayout.postDelayed(new Runnable() { // from class: com.mbridge.msdk.video.module.MBridgeNativeEndCardView.3
            @Override // java.lang.Runnable
            public final void run() {
                if (MBridgeNativeEndCardView.this.f23730C != null) {
                    if (MBridgeNativeEndCardView.this.f23610b != null && !MBridgeNativeEndCardView.this.f23610b.isDynamicView() && MBridgeNativeEndCardView.this.f23610b.getAdSpaceT() != 2) {
                        MBridgeNativeEndCardView.this.f23730C.setPadding(MBridgeNativeEndCardView.this.f23738K, MBridgeNativeEndCardView.this.f23740M, MBridgeNativeEndCardView.this.f23739L, MBridgeNativeEndCardView.this.f23741N);
                        MBridgeNativeEndCardView.this.f23730C.startAnimation(MBridgeNativeEndCardView.this.f23737J);
                    }
                    MBridgeNativeEndCardView.this.f23730C.setVisibility(0);
                }
                if (MBridgeNativeEndCardView.this.f23743P != null && MBridgeNativeEndCardView.this.f23743P.getVisibility() != 0 && MBridgeNativeEndCardView.this.f23733F) {
                    MBridgeNativeEndCardView.this.f23743P.setVisibility(0);
                }
                MBridgeNativeEndCardView.m28380n(MBridgeNativeEndCardView.this);
            }
        }, 200L);
    }

    public void setMoreOfferCampaignUnit(CampaignUnit campaignUnit) {
        MBShakeView mBShakeView;
        if (this.f23610b == null || !this.f23610b.isDynamicView()) {
            return;
        }
        this.f23747T = campaignUnit;
        if (campaignUnit == null || campaignUnit.getAds() == null || this.f23747T.getAds().size() <= 5 || (mBShakeView = this.f23748U) == null) {
            return;
        }
        mBShakeView.setPadding(0, 0, 0, C7717af.m26267b(getContext(), 5.0f));
    }

    public void clearMoreOfferBitmap() {
        CampaignUnit campaignUnit;
        if (this.f23610b == null || !this.f23610b.isDynamicView() || (campaignUnit = this.f23747T) == null || campaignUnit.getAds() == null || this.f23747T.getAds().size() <= 0) {
            return;
        }
        Iterator<CampaignEx> it = this.f23747T.getAds().iterator();
        while (it.hasNext()) {
            CampaignEx next = it.next();
            if (!TextUtils.isEmpty(next.getIconUrl())) {
                C7617b.m25692a(C7535b.m25216d().m25238g()).m25708c(next.getIconUrl());
            }
        }
    }

    public void release() {
        try {
            removeAllViews();
            AlphaAnimation alphaAnimation = this.f23737J;
            if (alphaAnimation != null) {
                alphaAnimation.cancel();
            }
            this.f23729B = null;
        } catch (Exception e2) {
            C7712aa.m26198d(MBridgeBaseView.TAG, e2.getMessage());
        }
    }

    public void setOnResume() {
        this.f23734G = true;
    }

    public void setOnPause() {
        this.f23734G = false;
    }

    public boolean isDyXmlSuccess() {
        return this.f23751aa;
    }

    /* renamed from: a */
    static /* synthetic */ void m28360a(MBridgeNativeEndCardView mBridgeNativeEndCardView, final Bitmap bitmap) {
        try {
            C7630b.m25753c().execute(new Runnable() { // from class: com.mbridge.msdk.video.module.MBridgeNativeEndCardView.12
                @Override // java.lang.Runnable
                public final void run() {
                    MBridgeNativeEndCardView mBridgeNativeEndCardView2 = MBridgeNativeEndCardView.this;
                    mBridgeNativeEndCardView2.f23742O = mBridgeNativeEndCardView2.blurBitmap(bitmap);
                    if (MBridgeNativeEndCardView.this.f23742O == null || MBridgeNativeEndCardView.this.f23742O.isRecycled() || MBridgeNativeEndCardView.this.f23756r == null) {
                        return;
                    }
                    MBridgeNativeEndCardView.this.f23756r.post(new Runnable() { // from class: com.mbridge.msdk.video.module.MBridgeNativeEndCardView.12.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            if (MBridgeNativeEndCardView.this.f23617i) {
                                MBridgeNativeEndCardView.this.f23756r.setBackground(null);
                            }
                            C7712aa.m26198d("async", "执行异步加载图");
                            MBridgeNativeEndCardView.this.f23756r.setImageBitmap(MBridgeNativeEndCardView.this.f23742O);
                        }
                    });
                }
            });
        } catch (Exception e2) {
            C7712aa.m26192a(MBridgeBaseView.TAG, e2.getMessage());
        }
    }

    /* renamed from: a */
    static /* synthetic */ void m28359a(MBridgeNativeEndCardView mBridgeNativeEndCardView, int i2) {
        JSONObject jSONObject;
        if (mBridgeNativeEndCardView.f23610b != null && mBridgeNativeEndCardView.f23610b.isDynamicView()) {
            try {
                CampaignEx.C7587c rewardTemplateMode = mBridgeNativeEndCardView.f23610b.getRewardTemplateMode();
                String str = "";
                if (rewardTemplateMode != null) {
                    str = rewardTemplateMode.m25409b() + "";
                }
                C7701q.m26142a(C7535b.m25216d().m25238g(), "end_card_click", mBridgeNativeEndCardView.f23610b.getCampaignUnitId(), mBridgeNativeEndCardView.f23610b.isBidCampaign(), mBridgeNativeEndCardView.f23610b.getRequestId(), mBridgeNativeEndCardView.f23610b.getRequestIdNotice(), mBridgeNativeEndCardView.f23610b.getId(), str);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        JSONObject jSONObject2 = null;
        try {
            jSONObject = new JSONObject();
            try {
                jSONObject.put(C7604a.f20484h, mBridgeNativeEndCardView.m28315a(i2));
                if (mBridgeNativeEndCardView.f23610b.getDynamicTempCode() == 5) {
                    jSONObject.put("camp_position", 0);
                }
            } catch (JSONException e3) {
                e = e3;
                jSONObject2 = jSONObject;
                e.printStackTrace();
                jSONObject = jSONObject2;
                mBridgeNativeEndCardView.f23613e.mo28042a(105, jSONObject);
            }
        } catch (JSONException e4) {
            e = e4;
        }
        mBridgeNativeEndCardView.f23613e.mo28042a(105, jSONObject);
    }

    /* renamed from: n */
    static /* synthetic */ void m28380n(MBridgeNativeEndCardView mBridgeNativeEndCardView) {
        if (mBridgeNativeEndCardView.f23610b != null) {
            mBridgeNativeEndCardView.f23610b.setCampaignUnitId(mBridgeNativeEndCardView.f23746S);
            C7532b.m25161a().m25173a(mBridgeNativeEndCardView.f23746S + "_2", mBridgeNativeEndCardView.f23610b);
        }
        if (C7532b.m25161a().m25179b()) {
            C7532b.m25161a().m25172a(mBridgeNativeEndCardView.f23746S + "_2", new InterfaceC7530a() { // from class: com.mbridge.msdk.video.module.MBridgeNativeEndCardView.4
                @Override // com.mbridge.msdk.foundation.p335c.InterfaceC7530a
                /* renamed from: a */
                public final void mo24072a() {
                    MBridgeNativeEndCardView.this.f23735H = true;
                }

                @Override // com.mbridge.msdk.foundation.p335c.InterfaceC7530a
                /* renamed from: b */
                public final void mo24074b() {
                    MBridgeNativeEndCardView.this.f23735H = false;
                }

                @Override // com.mbridge.msdk.foundation.p335c.InterfaceC7530a
                /* renamed from: a */
                public final void mo24073a(String str) {
                    MBridgeNativeEndCardView.this.f23735H = false;
                }
            });
            C7532b.m25161a().m25180c(mBridgeNativeEndCardView.f23746S + "_1");
            if (mBridgeNativeEndCardView.f23745R != null) {
                C7532b.m25161a().m25174a(mBridgeNativeEndCardView.f23746S + "_2", mBridgeNativeEndCardView.f23745R);
                return;
            }
            return;
        }
        FeedBackButton feedBackButton = mBridgeNativeEndCardView.f23745R;
        if (feedBackButton != null) {
            feedBackButton.setVisibility(8);
        }
    }
}

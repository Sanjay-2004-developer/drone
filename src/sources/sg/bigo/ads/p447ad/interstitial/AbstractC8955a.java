package sg.bigo.ads.p447ad.interstitial;

import android.app.Activity;
import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.TranslateAnimation;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import java.util.ArrayList;
import java.util.List;
import sg.bigo.ads.C8922R;
import sg.bigo.ads.api.MediaView;
import sg.bigo.ads.api.VideoController;
import sg.bigo.ads.api.core.InterfaceC9007c;
import sg.bigo.ads.api.core.InterfaceC9018n;
import sg.bigo.ads.api.p454a.InterfaceC9000j;
import sg.bigo.ads.common.p456b.C9025a;
import sg.bigo.ads.common.p465f.C9060c;
import sg.bigo.ads.common.p470k.C9080a;
import sg.bigo.ads.common.utils.AbstractC9129n;
import sg.bigo.ads.common.utils.C9116a;
import sg.bigo.ads.common.utils.C9117b;
import sg.bigo.ads.common.utils.C9120e;
import sg.bigo.ads.common.utils.C9132q;
import sg.bigo.ads.common.utils.C9136u;
import sg.bigo.ads.common.view.RoundedFrameLayout;
import sg.bigo.ads.core.adview.InterfaceC9241g;
import sg.bigo.ads.core.p498d.C9252a;
import sg.bigo.ads.core.player.C9342b;
import sg.bigo.ads.p447ad.interstitial.AdCountDownButton;
import sg.bigo.ads.p447ad.interstitial.C8971i;
import sg.bigo.ads.p447ad.interstitial.C8972j;
import sg.bigo.ads.p447ad.interstitial.C8975m;
import sg.bigo.ads.p447ad.interstitial.p451a.C8956a;
import sg.bigo.ads.p447ad.interstitial.p451a.C8960b;
import sg.bigo.ads.p447ad.p448a.C8932a;
import sg.bigo.ads.p447ad.p448a.C8935b;
import sg.bigo.ads.p447ad.p448a.C8936c;
import sg.bigo.ads.p447ad.p448a.C8937d;

/* renamed from: sg.bigo.ads.ad.interstitial.a */
/* loaded from: classes4.dex */
public abstract class AbstractC8955a extends AbstractC8973k {

    /* renamed from: B */
    private int f25441B;

    /* renamed from: E */
    private C8971i<C8975m> f25442E;

    /* renamed from: F */
    private final C8968f f25443F;

    /* renamed from: G */
    private int f25444G;

    /* renamed from: H */
    private int f25445H;

    /* renamed from: I */
    private final Runnable f25446I;

    /* renamed from: a */
    public int f25447a;

    /* renamed from: b */
    protected View f25448b;

    /* renamed from: c */
    protected InterfaceC9241g f25449c;

    /* renamed from: d */
    public InterfaceC9000j f25450d;

    /* renamed from: e */
    protected InterfaceC9000j f25451e;

    /* renamed from: f */
    public boolean f25452f;

    /* renamed from: g */
    protected boolean f25453g;

    /* renamed from: h */
    protected boolean f25454h;

    /* renamed from: i */
    protected boolean f25455i;

    /* renamed from: j */
    protected boolean f25456j;

    /* renamed from: k */
    protected C8977o f25457k;

    /* renamed from: l */
    protected final Handler f25458l;

    /* renamed from: m */
    protected String f25459m;

    /* renamed from: n */
    protected int f25460n;

    /* renamed from: o */
    protected int f25461o;

    /* renamed from: p */
    protected int f25462p;

    /* renamed from: q */
    protected boolean f25463q;

    /* renamed from: r */
    public C8972j f25464r;

    /* renamed from: s */
    protected AbstractC9129n f25465s;

    /* renamed from: t */
    protected AbstractC9129n f25466t;

    /* renamed from: u */
    protected AbstractC9129n f25467u;

    protected AbstractC8955a(Activity activity) {
        super(activity);
        this.f25447a = -1;
        this.f25449c = new InterfaceC9241g() { // from class: sg.bigo.ads.ad.interstitial.a.1
            @Override // sg.bigo.ads.core.adview.InterfaceC9241g
            /* renamed from: a */
            public final void mo29507a(int i2, int i3, int i4, int i5) {
                C9080a.m30531a(0, 4, "emptyClick", "emptyClick stop event Propagation");
            }
        };
        this.f25441B = -1;
        this.f25452f = false;
        this.f25453g = false;
        this.f25454h = false;
        this.f25455i = false;
        this.f25456j = false;
        this.f25458l = new Handler(Looper.getMainLooper());
        this.f25460n = 0;
        this.f25461o = 0;
        this.f25462p = 0;
        this.f25463q = false;
        this.f25443F = new C8968f();
        this.f25444G = 0;
        this.f25445H = 0;
        this.f25446I = new Runnable() { // from class: sg.bigo.ads.ad.interstitial.a.5
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC8955a.this.mo29739r();
            }
        };
    }

    /* renamed from: a */
    static /* synthetic */ double m29710a(int i2, int i3, int i4, int i5) {
        return Math.max(Math.abs(i2 - i4), Math.abs(i3 - i5));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m29717e(boolean z) {
        if (this.f25859A != null) {
            this.f25859A.setBackgroundResource(z ? C8922R.drawable.bigo_ad_ic_media_mute : C8922R.drawable.bigo_ad_ic_media_unmute);
        }
    }

    /* renamed from: a */
    protected abstract C8977o mo29590a();

    /* renamed from: a */
    public final void m29718a(int i2) {
        C8968f c8968f;
        int i3;
        C8972j c8972j;
        this.f25441B = this.f25447a;
        this.f25447a = i2;
        if (((i2 == 0) | (i2 == 1) | (i2 == 2) | (i2 == 4) | (i2 == 5) | (i2 == 6) | (i2 == 7) | (i2 == 8) | (i2 == 9)) && this.f25861y != null) {
            this.f25861y.m29508a(SystemClock.elapsedRealtime());
        }
        if (i2 != 0 && i2 != 10 && i2 != 3 && (c8972j = this.f25464r) != null) {
            C9080a.m30531a(0, 3, "InterstitialMidPageRenderer", "Disable mid page.");
            c8972j.f25727g = false;
        }
        int i4 = this.f25447a;
        if (i4 == 0) {
            c8968f = this.f25443F;
            i3 = c8968f.f25588b;
        } else if (i4 == 10) {
            c8968f = this.f25443F;
            i3 = c8968f.f25589c;
        } else if (i4 == 1) {
            c8968f = this.f25443F;
            i3 = c8968f.f25590d;
        } else if (i4 == 2 || i4 == 8 || i4 == 9) {
            c8968f = this.f25443F;
            i3 = c8968f.f25591e;
        } else if (i4 == 5) {
            c8968f = this.f25443F;
            i3 = c8968f.f25592f;
        } else {
            if (i4 != 4) {
                if (i4 == 7) {
                    C8968f c8968f2 = this.f25443F;
                    c8968f2.m29816a(c8968f2.f25594h);
                    return;
                }
                return;
            }
            c8968f = this.f25443F;
            i3 = c8968f.f25593g;
        }
        c8968f.m29816a(i3);
    }

    /* renamed from: a */
    protected final void m29719a(long j2) {
        if (j2 <= 0) {
            mo29739r();
            return;
        }
        m29740s();
        this.f25458l.removeCallbacks(this.f25446I);
        this.f25458l.postDelayed(this.f25446I, j2);
    }

    /* renamed from: a */
    protected final void m29720a(View view, int i2, InterfaceC9241g interfaceC9241g, int i3) {
        ViewGroup viewGroup = this.f25862z;
        if (viewGroup == null) {
            C9080a.m30532a(0, "InterstitialNativeActivityImpl", "Failed to set ad click due to native ad view is null.");
        } else {
            C8932a.m29477a(viewGroup, view, i2, interfaceC9241g, i3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00b2  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected final void m29721a(final android.view.View r7, int r8, boolean r9, int r10, boolean r11, int r12, int r13) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof android.widget.FrameLayout
            if (r0 != 0) goto L11
            boolean r0 = r7 instanceof android.widget.RelativeLayout
            if (r0 != 0) goto L11
            java.lang.String r7 = "Failed to update up or below area click due to unsupported view."
            r8 = 0
            java.lang.String r9 = "InterstitialNativeActivityImpl"
            sg.bigo.ads.common.p470k.C9080a.m30532a(r8, r9, r7)
            return
        L11:
            r0 = r7
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            android.content.Context r1 = r7.getContext()
            if (r1 != 0) goto L1b
            return
        L1b:
            r2 = -1
            if (r8 <= 0) goto L73
            android.view.View r3 = new android.view.View
            r3.<init>(r1)
            int r4 = sg.bigo.ads.C8922R.id.bigo_id_interstitial_below_area_click
            r3.setId(r4)
            r4 = 25
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r3.setTag(r4)
            boolean r4 = r0 instanceof android.widget.FrameLayout
            if (r4 == 0) goto L44
            android.widget.FrameLayout$LayoutParams r4 = new android.widget.FrameLayout$LayoutParams
            int r8 = sg.bigo.ads.common.utils.C9120e.m30723a(r1, r8)
            r5 = 80
            r4.<init>(r2, r8, r5)
        L40:
            r0.addView(r3, r4)
            goto L57
        L44:
            boolean r4 = r0 instanceof android.widget.RelativeLayout
            if (r4 == 0) goto L57
            android.widget.RelativeLayout$LayoutParams r4 = new android.widget.RelativeLayout$LayoutParams
            int r8 = sg.bigo.ads.common.utils.C9120e.m30723a(r1, r8)
            r4.<init>(r2, r8)
            r8 = 12
            r4.addRule(r8)
            goto L40
        L57:
            android.view.ViewGroup r8 = r6.f25862z
            if (r9 == 0) goto L67
            if (r8 == 0) goto L73
            T extends sg.bigo.ads.ad.interstitial.e r8 = r6.f25579v
            sg.bigo.ads.ad.interstitial.m r8 = (sg.bigo.ads.p447ad.interstitial.C8975m) r8
            sg.bigo.ads.ad.a.c r8 = r8.f25863o
            r6.m29720a(r3, r12, r8, r13)
            goto L73
        L67:
            if (r8 == 0) goto L73
            android.view.ViewGroup r8 = r6.f25862z
            sg.bigo.ads.ad.interstitial.a$6 r9 = new sg.bigo.ads.ad.interstitial.a$6
            r9.<init>()
            sg.bigo.ads.p447ad.p448a.C8932a.m29477a(r8, r3, r12, r9, r13)
        L73:
            if (r10 <= 0) goto Lba
            android.view.View r8 = new android.view.View
            r8.<init>(r1)
            r9 = 24
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            r8.setTag(r9)
            boolean r9 = r0 instanceof android.widget.FrameLayout
            if (r9 == 0) goto L94
            android.widget.FrameLayout$LayoutParams r9 = new android.widget.FrameLayout$LayoutParams
            int r10 = sg.bigo.ads.common.utils.C9120e.m30723a(r1, r10)
            r9.<init>(r2, r10)
        L90:
            r0.addView(r8, r9)
            goto La2
        L94:
            boolean r9 = r0 instanceof android.widget.RelativeLayout
            if (r9 == 0) goto La2
            android.widget.RelativeLayout$LayoutParams r9 = new android.widget.RelativeLayout$LayoutParams
            int r10 = sg.bigo.ads.common.utils.C9120e.m30723a(r1, r10)
            r9.<init>(r2, r10)
            goto L90
        La2:
            if (r11 == 0) goto Lb2
            android.view.ViewGroup r7 = r6.f25862z
            if (r7 == 0) goto Lba
            T extends sg.bigo.ads.ad.interstitial.e r7 = r6.f25579v
            sg.bigo.ads.ad.interstitial.m r7 = (sg.bigo.ads.p447ad.interstitial.C8975m) r7
            sg.bigo.ads.ad.a.c r7 = r7.f25863o
            r6.m29720a(r8, r12, r7, r13)
            return
        Lb2:
            sg.bigo.ads.ad.interstitial.a$7 r9 = new sg.bigo.ads.ad.interstitial.a$7
            r9.<init>()
            r8.setOnClickListener(r9)
        Lba:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: sg.bigo.ads.p447ad.interstitial.AbstractC8955a.m29721a(android.view.View, int, boolean, int, boolean, int, int):void");
    }

    /* renamed from: a */
    protected final void m29722a(TextView textView) {
        if (textView == null) {
            return;
        }
        if (TextUtils.isEmpty(this.f25459m)) {
            textView.setVisibility(8);
            return;
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(2, C8922R.id.inter_ad_info);
        layoutParams.addRule(12, 0);
        layoutParams.leftMargin = 18;
        layoutParams.setMarginStart(18);
        layoutParams.bottomMargin = 15;
        TextView textView2 = (TextView) this.f25862z.findViewById(C8922R.id.inter_advertiser);
        textView2.setLayoutParams(layoutParams);
        textView2.setText(this.f25459m);
    }

    /* renamed from: a */
    protected void mo29591a(AdCountDownButton adCountDownButton) {
    }

    @Override // sg.bigo.ads.p447ad.interstitial.AbstractC8965c
    /* renamed from: a */
    protected final void mo29723a(boolean z) {
        if (this.f25581x.getVisibility() == 0 && this.f25581x.f25429c) {
            m29725b(z);
        }
    }

    /* renamed from: b */
    public int mo29724b() {
        return this.f25441B;
    }

    /* renamed from: b */
    protected final void m29725b(boolean z) {
        if (mo29592c(z)) {
            super.mo29723a(true);
        }
    }

    @Override // sg.bigo.ads.p447ad.interstitial.AbstractC8965c
    /* renamed from: c */
    protected final boolean mo29726c() {
        FrameLayout.LayoutParams layoutParams;
        String str;
        if (!(((C8975m) this.f25579v).f25863o instanceof C8935b)) {
            return false;
        }
        Context context = this.f26047C;
        if (context == null) {
            context = C9025a.f26104a;
        }
        if (context == null) {
            return false;
        }
        C8971i<C8975m> c8971i = new C8971i<>(context, (C8935b) ((C8975m) this.f25579v).f25863o, this, new C8971i.b() { // from class: sg.bigo.ads.ad.interstitial.a.8
            @Override // sg.bigo.ads.p447ad.interstitial.C8971i.b
            /* renamed from: a */
            public final void mo29751a(C8937d c8937d) {
                if (c8937d == null) {
                    AbstractC8955a.this.mo30056M();
                    return;
                }
                C8975m c8975m = (C8975m) AbstractC8955a.this.f25579v;
                if (c8975m.f25866r != null) {
                    c8975m.f25863o = c8937d;
                    C8975m.b bVar = c8975m.f25866r;
                    Pair<C8960b, C8956a> pair = (c8937d == null || bVar.f25872a == null) ? null : bVar.f25872a.get(c8937d);
                    if (pair != null) {
                        c8975m.f25864p = (C8960b) pair.first;
                        c8975m.f25865q = (C8956a) pair.second;
                    }
                }
                AbstractC8955a.this.f25861y = c8937d;
                AbstractC8955a.this.m29800B();
            }
        });
        this.f25442E = c8971i;
        c8971i.f25631q = this.f25443F;
        C8971i<C8975m> c8971i2 = this.f25442E;
        ViewGroup viewGroup = (ViewGroup) c8971i2.f25616b.m30059e(C8922R.id.inter_container);
        if (viewGroup == null) {
            C9080a.m30532a(0, "InterstitialDoubleVideoRenderer", "Failed to start with null container.");
            str = "Error container";
        } else {
            InterfaceC9000j interfaceC9000j = c8971i2.f25618d;
            if (interfaceC9000j != null) {
                List<C8937d> m29490s = c8971i2.f25617c.m29490s();
                if (m29490s == null || m29490s.size() == 0) {
                    C9080a.m30532a(0, "InterstitialDoubleVideoRenderer", "Failed to start with null ready video list.");
                    c8971i2.f25620f.mo29751a(null);
                    C8971i.c.m29834a("Error native videos");
                    return true;
                }
                C8935b c8935b = c8971i2.f25617c;
                String[] strArr = c8935b.f25242p != null ? c8935b.f25242p.f25249e : new String[]{"", ""};
                if (m29490s.size() == 1) {
                    C8937d c8937d = m29490s.get(0);
                    c8971i2.m29832a(false, null, c8937d, c8937d == c8971i2.f25617c.f25240n ? 1 : c8937d == c8971i2.f25617c.f25241o ? 2 : 0, false, true);
                    return true;
                }
                boolean z = c8971i2.f25618d.mo30028a("multi_ads.page_layout") == 2;
                Context context2 = c8971i2.f25619e;
                FrameLayout frameLayout = new FrameLayout(context2);
                c8971i2.f25621g = frameLayout;
                viewGroup.addView(frameLayout, new FrameLayout.LayoutParams(-1, -1));
                View view = new View(context2);
                C8937d c8937d2 = m29490s.get(0);
                C8937d c8937d3 = m29490s.get(1);
                Integer z2 = c8937d2.m29536z();
                Integer z3 = c8937d3.m29536z();
                if (z2 == null) {
                    z2 = Integer.valueOf(C9132q.m30791b("#01B5FF", -16776961));
                }
                if (z3 == null) {
                    z3 = Integer.valueOf(C9132q.m30791b("#FF0054", -65536));
                }
                c8971i2.f25626l = new C8971i.d((byte) 0);
                C8971i.d dVar = c8971i2.f25626l;
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setGradientType(0);
                gradientDrawable.setColors(new int[]{z2.intValue(), z3.intValue()});
                gradientDrawable.setOrientation(GradientDrawable.Orientation.BR_TL);
                gradientDrawable.setGradientCenter(0.0f, 0.0f);
                dVar.f25700c = z2;
                dVar.f25701d = z3;
                dVar.f25699b = gradientDrawable;
                view.setBackground(gradientDrawable);
                c8971i2.f25632r = view;
                frameLayout.addView(view, new FrameLayout.LayoutParams(-1, -1));
                LinearLayout linearLayout = new LinearLayout(context2);
                linearLayout.setOrientation(1);
                frameLayout.addView(linearLayout);
                FrameLayout frameLayout2 = new FrameLayout(context2);
                linearLayout.addView(frameLayout2, new LinearLayout.LayoutParams(-1, C9120e.m30723a(context2, z ? 32 : 50)));
                if (!z) {
                    RoundedFrameLayout roundedFrameLayout = new RoundedFrameLayout(context2);
                    roundedFrameLayout.setCornerRadius(C9120e.m30723a(context2, 16));
                    roundedFrameLayout.setStrokeWidth(C9120e.m30723a(context2, 1) * 1.5f);
                    roundedFrameLayout.setStrokeColor(C9132q.m30791b("#7FFFFFFF", -1));
                    FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, C9120e.m30723a(context2, 25), 21);
                    layoutParams2.rightMargin = C9120e.m30723a(context2, 10);
                    frameLayout2.addView(roundedFrameLayout, layoutParams2);
                    FrameLayout frameLayout3 = new FrameLayout(context2);
                    frameLayout3.setBackgroundColor(C9132q.m30791b("#1C000000", -7829368));
                    FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -1);
                    int m30723a = C9120e.m30723a(context2, 2);
                    layoutParams3.setMargins(m30723a, m30723a, m30723a, m30723a);
                    roundedFrameLayout.addView(frameLayout3, layoutParams3);
                    TextView textView = new TextView(context2);
                    textView.setTextColor(-1);
                    textView.setTextSize(14.0f);
                    FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-2, -2, 17);
                    layoutParams4.leftMargin = C9120e.m30723a(context2, 12);
                    layoutParams4.rightMargin = C9120e.m30723a(context2, 12);
                    frameLayout3.addView(textView, layoutParams4);
                    c8971i2.f25622h = textView;
                }
                RoundedFrameLayout roundedFrameLayout2 = new RoundedFrameLayout(context2);
                roundedFrameLayout2.setCornerRadius(C9120e.m30723a(context2, 6));
                LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, -1, 1.0f);
                layoutParams5.leftMargin = C9120e.m30723a(context2, 10);
                layoutParams5.rightMargin = C9120e.m30723a(context2, 10);
                linearLayout.addView(roundedFrameLayout2, layoutParams5);
                c8971i2.f25623i = roundedFrameLayout2;
                c8971i2.m29830a(context2, roundedFrameLayout2, m29490s.get(0), strArr[0], c8971i2.f25628n);
                FrameLayout frameLayout4 = new FrameLayout(context2);
                linearLayout.addView(frameLayout4, new LinearLayout.LayoutParams(-1, C9120e.m30723a(context2, z ? 80 : 64)));
                TextView textView2 = new TextView(context2);
                textView2.setTextColor(-1);
                textView2.setTextSize(20.0f);
                textView2.setTypeface(Typeface.defaultFromStyle(1));
                textView2.setSingleLine(true);
                textView2.setText(C8922R.string.bigo_ad_double_video_choose_video);
                if (z) {
                    layoutParams = new FrameLayout.LayoutParams(-2, -2, 49);
                    layoutParams.topMargin = C9120e.m30723a(context2, 16);
                    frameLayout4.addView(textView2, layoutParams);
                    TextView textView3 = new TextView(context2);
                    textView3.setTextColor(C9132q.m30791b("#C8FFFFFF", -1));
                    textView3.setTextSize(13.0f);
                    FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams(-2, -2, 81);
                    layoutParams6.bottomMargin = C9120e.m30723a(context2, 18);
                    frameLayout4.addView(textView3, layoutParams6);
                    c8971i2.f25622h = textView3;
                } else {
                    layoutParams = new FrameLayout.LayoutParams(-2, -2, 17);
                    frameLayout4.addView(textView2, layoutParams);
                }
                RoundedFrameLayout roundedFrameLayout3 = new RoundedFrameLayout(context2);
                roundedFrameLayout3.setCornerRadius(C9120e.m30723a(context2, 6));
                LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(-1, -1, 1.0f);
                layoutParams7.leftMargin = C9120e.m30723a(context2, 10);
                layoutParams7.rightMargin = C9120e.m30723a(context2, 10);
                linearLayout.addView(roundedFrameLayout3, layoutParams7);
                c8971i2.f25624j = roundedFrameLayout3;
                c8971i2.m29830a(context2, roundedFrameLayout3, m29490s.get(1), strArr[1], c8971i2.f25629o);
                linearLayout.addView(new FrameLayout(context2), new LinearLayout.LayoutParams(-1, C9120e.m30723a(context2, 32)));
                roundedFrameLayout2.post(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.i.1

                    /* renamed from: a */
                    final /* synthetic */ RoundedFrameLayout f25634a;

                    /* renamed from: b */
                    final /* synthetic */ Context f25635b;

                    AnonymousClass1(RoundedFrameLayout roundedFrameLayout22, Context context22) {
                        r2 = roundedFrameLayout22;
                        r3 = context22;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        C8964b.m29787a(r2, -C9120e.m30723a(r3, 40));
                    }
                });
                roundedFrameLayout3.post(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.i.4

                    /* renamed from: a */
                    final /* synthetic */ RoundedFrameLayout f25654a;

                    /* renamed from: b */
                    final /* synthetic */ Context f25655b;

                    AnonymousClass4(RoundedFrameLayout roundedFrameLayout32, Context context22) {
                        r2 = roundedFrameLayout32;
                        r3 = context22;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        C8964b.m29787a(r2, C9120e.m30723a(r3, 40));
                    }
                });
                C9060c.m30439a(2, new Runnable() { // from class: sg.bigo.ads.ad.interstitial.i.5

                    /* renamed from: a */
                    final /* synthetic */ InterfaceC9000j f25657a;

                    AnonymousClass5(InterfaceC9000j interfaceC9000j2) {
                        r2 = interfaceC9000j2;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        int mo30028a = r2.mo30028a("multi_ads.auto_play_time");
                        int i2 = mo30028a != 1 ? mo30028a == 2 ? 5 : mo30028a == 3 ? 10 : 15 : 3;
                        C8971i c8971i3 = C8971i.this;
                        c8971i3.f25625k = new e(i2);
                        C8971i.this.f25625k.f25702a.m30757c();
                    }
                });
                C8971i<T>.c cVar = c8971i2.f25615a;
                C8937d c8937d4 = c8971i2.f25617c.f25240n;
                cVar.f25694a = SystemClock.elapsedRealtime();
                C9252a.m31158a(c8937d4 == null ? null : c8937d4.m29514t(), true, 1, 0, false, -1L, C8971i.this.f25628n.f25689a, C8971i.this.f25628n.f25690b, -1L, C8971i.this.f25629o.f25689a, C8971i.this.f25629o.f25690b, -1L);
                if (c8971i2.f25631q == null) {
                    return true;
                }
                C8968f c8968f = c8971i2.f25631q;
                c8968f.m29816a(c8968f.f25587a);
                return true;
            }
            C9080a.m30532a(0, "InterstitialDoubleVideoRenderer", "Failed to start with null style config.");
            str = "Error style config";
        }
        C8971i.c.m29834a(str);
        c8971i2.f25620f.mo29751a(null);
        return true;
    }

    /* renamed from: c */
    protected abstract boolean mo29592c(boolean z);

    @Override // sg.bigo.ads.p447ad.interstitial.AbstractC8973k, sg.bigo.ads.p447ad.interstitial.AbstractC8965c, sg.bigo.ads.controller.p487f.AbstractC9194b, sg.bigo.ads.api.core.BaseAdActivityImpl
    /* renamed from: d */
    public void mo29727d() {
        C8968f c8968f;
        InterfaceC9007c mo29513o;
        int i2;
        super.mo29727d();
        C8972j c8972j = this.f25464r;
        if (c8972j != null) {
            c8972j.m29860b();
        }
        C8971i<C8975m> c8971i = this.f25442E;
        if (c8971i != null && !c8971i.f25627m) {
            if (c8971i.f25625k != null) {
                c8971i.f25625k.f25702a.m30757c();
            }
            if (c8971i.f25615a != null) {
                C8971i<T>.c cVar = c8971i.f25615a;
                if (cVar.f25695b != 0) {
                    cVar.f25696c += SystemClock.elapsedRealtime() - cVar.f25695b;
                }
            }
            if (c8971i.f25631q != null) {
                C8968f c8968f2 = c8971i.f25631q;
                c8968f2.m29817a(c8971i.f25617c.m29514t(), c8968f2.f25587a);
            }
        }
        int i3 = this.f25447a;
        if (i3 == 0) {
            c8968f = this.f25443F;
            mo29513o = ((C8975m) this.f25579v).mo29513o();
            i2 = c8968f.f25588b;
        } else if (i3 == 10) {
            c8968f = this.f25443F;
            mo29513o = ((C8975m) this.f25579v).mo29513o();
            i2 = c8968f.f25589c;
        } else if (i3 == 1) {
            c8968f = this.f25443F;
            mo29513o = ((C8975m) this.f25579v).mo29513o();
            i2 = c8968f.f25590d;
        } else if (i3 == 2 || i3 == 8 || i3 == 9) {
            c8968f = this.f25443F;
            mo29513o = ((C8975m) this.f25579v).mo29513o();
            i2 = c8968f.f25591e;
        } else if (i3 == 5) {
            c8968f = this.f25443F;
            mo29513o = ((C8975m) this.f25579v).mo29513o();
            i2 = c8968f.f25592f;
        } else {
            if (i3 != 4) {
                if (i3 == 7) {
                    C8968f c8968f3 = this.f25443F;
                    c8968f3.m29817a(((C8975m) this.f25579v).mo29513o(), c8968f3.f25594h);
                    return;
                }
                return;
            }
            c8968f = this.f25443F;
            mo29513o = ((C8975m) this.f25579v).mo29513o();
            i2 = c8968f.f25593g;
        }
        c8968f.m29817a(mo29513o, i2);
    }

    @Override // sg.bigo.ads.p447ad.interstitial.AbstractC8973k, sg.bigo.ads.p447ad.interstitial.AbstractC8965c, sg.bigo.ads.controller.p487f.AbstractC9194b, sg.bigo.ads.api.core.BaseAdActivityImpl
    /* renamed from: e */
    public void mo29728e() {
        super.mo29728e();
        C8972j c8972j = this.f25464r;
        if (c8972j != null) {
            c8972j.m29861c();
        }
        C8971i<C8975m> c8971i = this.f25442E;
        if (c8971i != null && !c8971i.f25627m) {
            if (c8971i.f25625k != null) {
                c8971i.f25625k.f25702a.m30758d();
            }
            if (c8971i.f25615a != null) {
                c8971i.f25615a.f25695b = SystemClock.elapsedRealtime();
            }
            if (c8971i.f25631q != null) {
                C8968f c8968f = c8971i.f25631q;
                c8968f.m29818a(c8971i.f25617c.m29514t(), c8968f.f25587a, c8971i.f25628n.f25689a, c8971i.f25628n.f25690b, c8971i.f25629o.f25689a, c8971i.f25629o.f25690b);
            }
        }
        int i2 = this.f25447a;
        if (i2 == 0) {
            C8968f c8968f2 = this.f25443F;
            c8968f2.m29818a(((C8975m) this.f25579v).mo29513o(), c8968f2.f25588b, -1, -1, -1, -1);
            return;
        }
        if (i2 == 10) {
            C8968f c8968f3 = this.f25443F;
            c8968f3.m29818a(((C8975m) this.f25579v).mo29513o(), c8968f3.f25589c, -1, -1, -1, -1);
            return;
        }
        if (i2 == 1) {
            C8968f c8968f4 = this.f25443F;
            c8968f4.m29818a(((C8975m) this.f25579v).mo29513o(), c8968f4.f25590d, -1, -1, -1, -1);
            return;
        }
        if (i2 == 2 || i2 == 8 || i2 == 9) {
            C8968f c8968f5 = this.f25443F;
            c8968f5.m29818a(((C8975m) this.f25579v).mo29513o(), c8968f5.f25591e, -1, -1, -1, -1);
            return;
        }
        if (i2 == 5) {
            C8968f c8968f6 = this.f25443F;
            c8968f6.m29818a(((C8975m) this.f25579v).mo29513o(), c8968f6.f25592f, -1, -1, -1, -1);
        } else if (i2 == 4) {
            C8968f c8968f7 = this.f25443F;
            c8968f7.m29818a(((C8975m) this.f25579v).mo29513o(), c8968f7.f25593g, -1, -1, -1, -1);
        } else if (i2 == 7) {
            C8968f c8968f8 = this.f25443F;
            c8968f8.m29818a(((C8975m) this.f25579v).mo29513o(), c8968f8.f25594h, -1, -1, -1, -1);
        }
    }

    @Override // sg.bigo.ads.p447ad.interstitial.AbstractC8965c
    /* renamed from: f */
    protected final void mo29729f() {
        this.f25459m = ((C8975m) this.f25579v).mo29513o().mo30108f();
        this.f25451e = ((C8975m) this.f25579v).mo29513o().mo30104c();
        String mo30113k = ((C8975m) this.f25579v).mo29513o().mo30113k();
        if (this.f25451e != null) {
            this.f25452f = true;
        }
        this.f25456j = !C9132q.m30789a((CharSequence) mo30113k);
        this.f25450d = ((C8975m) this.f25579v).mo29513o().mo30102b().mo30020p();
    }

    @Override // sg.bigo.ads.p447ad.interstitial.AbstractC8973k, sg.bigo.ads.p447ad.interstitial.AbstractC8965c
    /* renamed from: g */
    protected void mo29593g() {
        InterfaceC9000j interfaceC9000j;
        ViewGroup viewGroup;
        View findViewById;
        super.mo29593g();
        if (this.f25862z == null) {
            return;
        }
        ((C8975m) this.f25579v).f25867s = this.f25443F;
        this.f25457k = mo29590a();
        if ((((C8975m) this.f25579v).mo29513o() instanceof InterfaceC9018n) && ((C8975m) this.f25579v).mo29811r()) {
            this.f25463q = !((InterfaceC9018n) ((C8975m) this.f25579v).mo29513o()).mo30183aI();
        }
        if (this.f25862z != null) {
            Button button = (Button) this.f25862z.findViewById(C8922R.id.inter_btn_cta);
            TextView textView = (TextView) this.f25862z.findViewById(C8922R.id.inter_company);
            InterfaceC9000j interfaceC9000j2 = this.f25451e;
            if (interfaceC9000j2 != null) {
                int mo30028a = interfaceC9000j2.mo30028a("video_play_page.cta_color");
                int mo30028a2 = this.f25451e.mo30028a("endpage.cta_color");
                int mo30028a3 = this.f25451e.mo30028a("layer.cta_color");
                this.f25460n = C8974l.m29886a(((C8975m) this.f25579v).f25863o, mo30028a);
                this.f25461o = C8974l.m29886a(((C8975m) this.f25579v).f25863o, mo30028a2);
                this.f25462p = C8974l.m29886a(((C8975m) this.f25579v).f25863o, mo30028a3);
                if (button != null) {
                    button.setBackgroundColor(this.f25460n);
                }
                if (textView != null) {
                    textView.setTextColor(this.f25460n);
                }
            }
        }
        if (this.f25862z != null && (findViewById = (viewGroup = this.f25862z).findViewById(C8922R.id.download_msg)) != null) {
            if (this.f25456j) {
                Button button2 = (Button) viewGroup.findViewById(C8922R.id.inter_btn_cta);
                if (button2 != null) {
                    button2.setText(C8922R.string.bigo_ad_cta_download_default);
                }
                m29883J().m29904a(viewGroup, findViewById, mo29589I(), 8, this.f25457k.f25897i, new View[0]);
            } else {
                findViewById.setVisibility(8);
            }
        }
        ViewGroup viewGroup2 = this.f25862z;
        C8936c c8936c = this.f25861y;
        if (viewGroup2 != null && c8936c != null) {
            if (mo29736o() && ((C8975m) this.f25579v).mo29513o().mo30122t() == 2) {
                C9342b.m31545a();
            }
            m29883J().m29904a(viewGroup2, viewGroup2, mo29589I(), mo29802D() ? 8 : 1, this.f25457k.f25897i, this.f25581x);
            final VideoController videoController = c8936c.getVideoController();
            if (videoController != null) {
                this.f25859A = (Button) m30059e(C8922R.id.inter_btn_mute);
                if (!this.f25463q && this.f25859A != null) {
                    this.f25859A.setVisibility(0);
                    m29717e(videoController.isMuted());
                    this.f25859A.setOnClickListener(new View.OnClickListener() { // from class: sg.bigo.ads.ad.interstitial.a.13
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            videoController.mute(!r2.isMuted());
                        }
                    });
                }
                videoController.setVideoLifeCallback(new VideoController.InterfaceC8987a() { // from class: sg.bigo.ads.ad.interstitial.a.14
                    @Override // sg.bigo.ads.api.VideoController.InterfaceC8987a
                    /* renamed from: a */
                    public final void mo29747a() {
                        AbstractC8955a.this.mo29731j();
                    }

                    @Override // sg.bigo.ads.api.VideoController.InterfaceC8987a
                    /* renamed from: b */
                    public final void mo29748b() {
                        AbstractC8955a.this.mo29733l();
                    }

                    @Override // sg.bigo.ads.api.VideoController.VideoLifeCallback
                    public final void onMuteChange(boolean z) {
                        AbstractC8955a.this.m29717e(z);
                    }

                    @Override // sg.bigo.ads.api.VideoController.VideoLifeCallback
                    public final void onVideoEnd() {
                        AbstractC8955a.this.mo29594i();
                    }

                    @Override // sg.bigo.ads.api.VideoController.VideoLifeCallback
                    public final void onVideoPause() {
                        if (!AbstractC8955a.this.f25581x.f25429c) {
                            AbstractC8955a.this.f25581x.m29700a();
                        }
                        if (AbstractC8955a.this.f25464r != null) {
                            AbstractC8955a.this.f25464r.m29861c();
                        }
                    }

                    @Override // sg.bigo.ads.api.VideoController.VideoLifeCallback
                    public final void onVideoPlay() {
                        if (!AbstractC8955a.this.f25581x.f25429c) {
                            AbstractC8955a.this.f25581x.m29703b();
                        }
                        if (AbstractC8955a.this.f25464r != null) {
                            AbstractC8955a.this.f25464r.m29860b();
                        }
                        if (AbstractC8955a.this.f25447a == 10) {
                            AbstractC8955a.this.mo29732k();
                        }
                    }

                    @Override // sg.bigo.ads.api.VideoController.VideoLifeCallback
                    public final void onVideoStart() {
                        if (AbstractC8955a.this.f25859A == null || AbstractC8955a.this.f25859A.getVisibility() != 4) {
                            return;
                        }
                        if (AbstractC8955a.this.f25581x != null) {
                            AbstractC8955a.this.f25581x.m29705d();
                        }
                        AbstractC8955a.this.f25463q = false;
                        AbstractC8955a.this.f25859A.setVisibility(0);
                        AbstractC8955a.this.m29717e(videoController.isMuted());
                        AbstractC8955a.this.f25859A.setOnClickListener(new View.OnClickListener() { // from class: sg.bigo.ads.ad.interstitial.a.14.1
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                videoController.mute(!videoController.isMuted());
                            }
                        });
                    }
                });
                videoController.setLoadHTMLCallback(new VideoController.InterfaceC8988b() { // from class: sg.bigo.ads.ad.interstitial.a.15
                    @Override // sg.bigo.ads.api.VideoController.InterfaceC8988b
                    /* renamed from: a */
                    public final void mo29749a() {
                        AbstractC8955a.this.mo29734m();
                    }

                    @Override // sg.bigo.ads.api.VideoController.InterfaceC8988b
                    /* renamed from: b */
                    public final void mo29750b() {
                        AbstractC8955a.this.mo29735n();
                    }
                });
            }
        }
        if (this.f25452f && (interfaceC9000j = this.f25451e) != null) {
            long mo30028a4 = interfaceC9000j.mo30028a("video_play_page.guided_click_gesture_show_time") * 1000;
            if (mo30028a4 != 0) {
                AbstractC9129n abstractC9129n = new AbstractC9129n(mo30028a4) { // from class: sg.bigo.ads.ad.interstitial.a.2
                    @Override // sg.bigo.ads.common.utils.AbstractC9129n
                    /* renamed from: a */
                    public final void mo29706a() {
                        if (AbstractC8955a.this.f25862z != null) {
                            C9116a.m30692a(AbstractC8955a.this.f25862z.getContext(), C8922R.layout.bigo_ad_view_slide_gesture, AbstractC8955a.this.f25862z, AbstractC8955a.this.f25862z != null);
                            View findViewById2 = AbstractC8955a.this.f25862z.findViewById(C8922R.id.slide_gesture_contain);
                            AbstractC8955a abstractC8955a = AbstractC8955a.this;
                            abstractC8955a.f25448b = abstractC8955a.f25862z.findViewById(C8922R.id.slide_gesture);
                            if (AbstractC8955a.this.f25448b == null) {
                                return;
                            }
                            AbstractC8955a.this.f25448b.setTag(16);
                            AbstractC8955a.this.m29883J().m29904a(AbstractC8955a.this.f25862z, findViewById2, AbstractC8955a.this.mo29589I(), 8, 0, AbstractC8955a.this.f25448b);
                            AbstractC8955a.this.m29738q();
                            View view = AbstractC8955a.this.f25448b;
                            AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
                            alphaAnimation.setDuration(300L);
                            AlphaAnimation alphaAnimation2 = new AlphaAnimation(1.0f, 0.0f);
                            alphaAnimation2.setDuration(200L);
                            alphaAnimation2.setStartOffset(200L);
                            TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, 160.0f, 0.0f);
                            translateAnimation.setDuration(300L);
                            AnimationSet animationSet = new AnimationSet(true);
                            animationSet.addAnimation(translateAnimation);
                            animationSet.addAnimation(alphaAnimation);
                            animationSet.setAnimationListener(new C9117b.a() { // from class: sg.bigo.ads.ad.interstitial.b.3

                                /* renamed from: a */
                                final /* synthetic */ View f25564a;

                                /* renamed from: b */
                                final /* synthetic */ AlphaAnimation f25565b;

                                AnonymousClass3(View view2, AlphaAnimation alphaAnimation22) {
                                    r1 = view2;
                                    r2 = alphaAnimation22;
                                }

                                @Override // sg.bigo.ads.common.utils.C9117b.a, android.view.animation.Animation.AnimationListener
                                public final void onAnimationEnd(Animation animation) {
                                    r1.startAnimation(r2);
                                }
                            });
                            alphaAnimation22.setAnimationListener(new C9117b.a() { // from class: sg.bigo.ads.ad.interstitial.b.4

                                /* renamed from: a */
                                final /* synthetic */ AnimationSet f25566a;

                                /* renamed from: b */
                                final /* synthetic */ View f25567b;

                                AnonymousClass4(AnimationSet animationSet2, View view2) {
                                    r1 = animationSet2;
                                    r2 = view2;
                                }

                                @Override // sg.bigo.ads.common.utils.C9117b.a, android.view.animation.Animation.AnimationListener
                                public final void onAnimationEnd(Animation animation) {
                                    r1.setStartOffset(200L);
                                    r2.startAnimation(r1);
                                }
                            });
                            view2.startAnimation(animationSet2);
                            AbstractC8955a.this.f25448b.postDelayed(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.a.2.1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    AbstractC8955a.this.m29737p();
                                }
                            }, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
                        }
                    }

                    @Override // sg.bigo.ads.common.utils.AbstractC9129n
                    /* renamed from: a */
                    public final void mo29707a(long j2) {
                    }
                };
                this.f25466t = abstractC9129n;
                abstractC9129n.m30757c();
            }
        }
        m29718a(0);
        mo29746z();
        ((C8975m) this.f25579v).mo29513o().mo30098a(this.f25452f);
        ViewGroup viewGroup3 = this.f25862z;
        MediaView mediaView = (MediaView) viewGroup3.findViewById(C8922R.id.inter_media);
        if (mediaView != null) {
            mediaView.setTag(5);
        }
        if (this.f25457k.f25889a) {
            viewGroup3.setTag(11);
            m29720a(viewGroup3, 1, ((C8975m) this.f25579v).f25863o, this.f25457k.f25897i);
            if (mediaView != null) {
                mediaView.m29975b().mo29977a(false);
            }
        } else if (this.f25452f) {
            if (mediaView != null) {
                m29720a(mediaView, 8, ((C8975m) this.f25579v).f25863o, this.f25457k.f25897i);
                if (this.f25457k.f25894f) {
                    mediaView.setMediaAreaClickable(true);
                    mediaView.m29975b().mo29977a(false);
                } else {
                    mediaView.setMediaAreaClickable(false);
                    mediaView.m29975b().mo29977a(true);
                }
            }
            View findViewById2 = viewGroup3.findViewById(C8922R.id.inter_ad_info);
            findViewById2.setTag(18);
            if (mo29736o()) {
                findViewById2 = viewGroup3.findViewById(C8922R.id.inter_media_container);
                findViewById2.setTag(18);
            }
            if (this.f25457k.f25896h) {
                m29720a(findViewById2, 8, ((C8975m) this.f25579v).f25863o, this.f25457k.f25897i);
            } else {
                m29720a(findViewById2, 8, this.f25449c, 0);
            }
            View findViewById3 = viewGroup3.findViewById(C8922R.id.inter_media_container);
            if (mo29736o()) {
                findViewById3 = viewGroup3.findViewById(C8922R.id.inter_media_layout);
            }
            findViewById3.setTag(9);
            if (this.f25457k.f25895g) {
                if (mediaView != null) {
                    mediaView.setOtherClickAreaClick(true);
                }
                m29720a(findViewById3, 8, ((C8975m) this.f25579v).f25863o, this.f25457k.f25897i);
            } else {
                if (mediaView != null) {
                    mediaView.setOtherClickAreaClick(false);
                }
                m29720a(findViewById3, 8, this.f25449c, 0);
            }
        } else {
            m29720a(viewGroup3, 8, (InterfaceC9241g) null, 0);
        }
        mo29591a(this.f25581x);
        m29719a(this.f25457k.f25890b * 1000);
        this.f25464r = new C8972j(this.f26047C, ((C8975m) this.f25579v).f25863o, ((C8975m) this.f25579v).mo29513o(), this.f25451e, new Runnable() { // from class: sg.bigo.ads.ad.interstitial.a.9
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC8955a.this.f25581x.setAlpha(0.0f);
                AbstractC8955a.this.m29718a(10);
            }
        }, new Runnable() { // from class: sg.bigo.ads.ad.interstitial.a.10
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC8955a.this.f25581x.setAlpha(1.0f);
                AbstractC8955a abstractC8955a = AbstractC8955a.this;
                abstractC8955a.m29718a(abstractC8955a.f25441B);
            }
        }, new Runnable() { // from class: sg.bigo.ads.ad.interstitial.a.11
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC8955a.this.mo29723a(false);
            }
        });
        C9060c.m30439a(2, new Runnable() { // from class: sg.bigo.ads.ad.interstitial.a.12
            @Override // java.lang.Runnable
            public final void run() {
                C8972j c8972j = AbstractC8955a.this.f25464r;
                C9080a.m30531a(0, 3, "InterstitialMidPageRenderer", "Active mid page.");
                InterfaceC9000j interfaceC9000j3 = c8972j.f25724d;
                Context context = c8972j.f25721a;
                if (interfaceC9000j3 == null) {
                    C9080a.m30531a(0, 3, "InterstitialMidPageRenderer", "Inactive mid page due to empty style config.");
                    return;
                }
                if (context == null) {
                    C9080a.m30531a(0, 3, "InterstitialMidPageRenderer", "Inactive mid page due to empty context.");
                    return;
                }
                int mo30028a5 = interfaceC9000j3.mo30028a("mid_page.show_time");
                if (mo30028a5 != -1 && mo30028a5 != 0 && mo30028a5 != 3 && mo30028a5 != 5 && mo30028a5 != 10) {
                    mo30028a5 = 0;
                }
                if (mo30028a5 == 0) {
                    c8972j.f25727g = false;
                    C9080a.m30531a(0, 3, "InterstitialMidPageRenderer", "Inactive mid page due to show_time in config.");
                    return;
                }
                C8972j.c cVar = c8972j.f25743w;
                cVar.f25853b = interfaceC9000j3.mo30028a("mid_page.pop_layout");
                cVar.f25852a = interfaceC9000j3.mo30028a("mid_page.pop_method");
                cVar.f25854c = interfaceC9000j3.mo30028a("mid_page.cta_color");
                C8972j.a aVar = c8972j.f25742v;
                aVar.f25835p = c8972j;
                aVar.f25824e = interfaceC9000j3.mo30030c("mid_page.is_cta_show_animation");
                aVar.f25820a = interfaceC9000j3.mo30028a("mid_page.click_type");
                aVar.f25821b = interfaceC9000j3.mo30030c("mid_page.ad_component_clickable_switch");
                aVar.f25822c = interfaceC9000j3.mo30030c("mid_page.media_view_clickable_switch");
                aVar.f25823d = interfaceC9000j3.mo30030c("mid_page.other_space_clickable_switch");
                int mo30028a6 = interfaceC9000j3.mo30028a("mid_page.below_area_dp");
                if (mo30028a6 > 0) {
                    aVar.f25825f = C9120e.m30723a(context, mo30028a6);
                }
                aVar.f25826g = interfaceC9000j3.mo30028a("mid_page.below_area_clickable") == 1;
                int mo30028a7 = interfaceC9000j3.mo30028a("mid_page.up_area_dp");
                if (mo30028a7 > 0) {
                    aVar.f25827h = C9120e.m30723a(context, mo30028a7);
                }
                aVar.f25828i = interfaceC9000j3.mo30028a("mid_page.up_area_clickable") == 1;
                aVar.f25829j = C9120e.m30725c(context);
                aVar.f25833n = new View(context);
                aVar.f25834o = new View(context);
                Context context2 = c8972j.f25721a;
                C8936c c8936c2 = c8972j.f25722b;
                InterfaceC9007c interfaceC9007c = c8972j.f25723c;
                if (c8972j.m29858a(context2, c8936c2, interfaceC9007c, c8972j.f25724d)) {
                    C9080a.m30531a(0, 3, "InterstitialMidPageRenderer", "Start render mid page.");
                    int i2 = c8972j.f25743w.f25852a;
                    ArrayList arrayList = new ArrayList();
                    if (i2 == 1) {
                        arrayList.add(1);
                    }
                    if (i2 == 2) {
                        arrayList.add(1);
                        arrayList.add(2);
                        arrayList.add(3);
                        arrayList.add(4);
                    }
                    if (i2 == 3) {
                        arrayList.add(2);
                    }
                    if (i2 == 4) {
                        arrayList.add(2);
                        arrayList.add(3);
                        arrayList.add(1);
                        arrayList.add(4);
                    }
                    if (i2 == 5) {
                        arrayList.add(2);
                        arrayList.add(3);
                        arrayList.add(4);
                    }
                    if (i2 == 6) {
                        arrayList.add(3);
                    }
                    if (i2 == 7) {
                        arrayList.add(3);
                        arrayList.add(2);
                        arrayList.add(1);
                        arrayList.add(4);
                    }
                    if (i2 == 8) {
                        arrayList.add(3);
                        arrayList.add(2);
                        arrayList.add(4);
                    }
                    if (i2 == 9) {
                        arrayList.add(4);
                    }
                    c8972j.f25736p = arrayList;
                    C9060c.m30445b(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.j.4

                        /* renamed from: a */
                        final /* synthetic */ Context f25798a;

                        /* renamed from: b */
                        final /* synthetic */ C8936c f25799b;

                        /* renamed from: c */
                        final /* synthetic */ InterfaceC9007c f25800c;

                        AnonymousClass4(Context context22, C8936c c8936c22, InterfaceC9007c interfaceC9007c2) {
                            r2 = context22;
                            r3 = c8936c22;
                            r4 = interfaceC9007c2;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            C8972j.m29844a(C8972j.this, r2, r3, r4);
                        }
                    });
                }
                C8972j.AnonymousClass1 anonymousClass1 = new Runnable() { // from class: sg.bigo.ads.ad.interstitial.j.1
                    AnonymousClass1() {
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (!C8972j.m29848a(C8972j.this)) {
                            if (C8972j.this.f25740t != null) {
                                C8972j.this.f25740t.run();
                                C8972j.this.f25740t = null;
                            }
                            C8972j.this.m29864f();
                        }
                        C8972j.m29850b(C8972j.this);
                    }
                };
                if (mo30028a5 <= 0) {
                    if (mo30028a5 != -1) {
                        C9080a.m30531a(0, 3, "InterstitialMidPageRenderer", "Mid page can not be shown due to invalid show delay.");
                        return;
                    }
                    C9080a.m30531a(0, 3, "InterstitialMidPageRenderer", "Mid page will be shown after video completion.");
                    c8972j.f25739s = anonymousClass1;
                    c8972j.m29854a();
                    return;
                }
                c8972j.f25737q = mo30028a5 * 1000;
                C9080a.m30531a(0, 3, "InterstitialMidPageRenderer", "Mid page will be shown after " + mo30028a5 + "s.");
                c8972j.f25738r = anonymousClass1;
                c8972j.m29856a(c8972j.f25737q);
                c8972j.m29854a();
            }
        });
    }

    /* renamed from: h */
    protected final void m29730h() {
        AbstractC9129n abstractC9129n = this.f25466t;
        if (abstractC9129n != null) {
            abstractC9129n.m30756b();
            this.f25466t = null;
        }
        AbstractC9129n abstractC9129n2 = this.f25465s;
        if (abstractC9129n2 != null) {
            abstractC9129n2.m30756b();
            this.f25465s = null;
        }
        AbstractC9129n abstractC9129n3 = this.f25467u;
        if (abstractC9129n3 != null) {
            abstractC9129n3.m30756b();
            this.f25467u = null;
        }
    }

    /* renamed from: i */
    protected void mo29594i() {
    }

    /* renamed from: j */
    protected void mo29731j() {
    }

    /* renamed from: k */
    protected void mo29732k() {
    }

    /* renamed from: l */
    protected void mo29733l() {
    }

    /* renamed from: m */
    protected void mo29734m() {
    }

    /* renamed from: n */
    protected void mo29735n() {
    }

    /* renamed from: o */
    protected boolean mo29736o() {
        if (!this.f25452f) {
            return false;
        }
        InterfaceC9000j interfaceC9000j = this.f25451e;
        switch (interfaceC9000j != null ? interfaceC9000j.mo30028a("video_play_page.ad_component_layout") : 0) {
            case 6:
            case 7:
            case 8:
            case 9:
                this.f25455i = false;
                this.f25454h = false;
                break;
            case 10:
                this.f25455i = false;
                this.f25454h = true;
                break;
            case 11:
            case 12:
                this.f25455i = true;
                this.f25454h = false;
                break;
            default:
                this.f25455i = false;
                this.f25454h = false;
                break;
        }
        return false;
    }

    /* renamed from: p */
    protected final void m29737p() {
        View findViewById;
        if (this.f25862z == null || (findViewById = this.f25862z.findViewById(C8922R.id.slide_gesture_contain)) == null) {
            return;
        }
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation.setDuration(500L);
        alphaAnimation.setAnimationListener(new C9117b.a() { // from class: sg.bigo.ads.ad.interstitial.b.5

            /* renamed from: a */
            final /* synthetic */ View f25568a;

            AnonymousClass5(View findViewById2) {
                r1 = findViewById2;
            }

            @Override // sg.bigo.ads.common.utils.C9117b.a, android.view.animation.Animation.AnimationListener
            public final void onAnimationEnd(Animation animation) {
                C9136u.m30809a(r1);
            }
        });
        findViewById2.startAnimation(alphaAnimation);
        findViewById2.setVisibility(8);
    }

    /* renamed from: q */
    protected final void m29738q() {
        View findViewById = this.f25862z.findViewById(C8922R.id.slide_gesture_contain);
        if (findViewById == null) {
            return;
        }
        findViewById.setTag(16);
        findViewById.setOnTouchListener(new View.OnTouchListener() { // from class: sg.bigo.ads.ad.interstitial.a.3
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    AbstractC8955a.this.f25444G = (int) motionEvent.getX();
                    AbstractC8955a.this.f25445H = (int) motionEvent.getY();
                } else if (action == 1 && AbstractC8955a.m29710a(AbstractC8955a.this.f25444G, AbstractC8955a.this.f25445H, (int) motionEvent.getX(), (int) motionEvent.getY()) > 10.0d) {
                    AbstractC8955a.this.m29737p();
                    ((C8975m) AbstractC8955a.this.f25579v).f25863o.mo29507a(((int) motionEvent.getX()) + view.getLeft(), ((int) motionEvent.getY()) + view.getTop(), 8, ((Integer) view.getTag()).intValue());
                }
                return true;
            }
        });
    }

    /* renamed from: r */
    protected void mo29739r() {
        if (this.f25581x.getVisibility() != 0) {
            this.f25581x.setVisibility(0);
            C8964b.m29792b(this.f25581x);
        }
        if (this.f25447a == 0) {
            int i2 = this.f25457k.f25891c;
            this.f25581x.m29701a((i2 >= 0 || ((C8975m) this.f25579v).mo29513o().mo30123u() == 4) ? i2 : 0, (AdCountDownButton.InterfaceC8954b) null);
        }
    }

    /* renamed from: s */
    protected final void m29740s() {
        if (this.f25581x.getVisibility() == 0) {
            this.f25581x.clearAnimation();
            this.f25581x.setVisibility(4);
        }
    }

    /* renamed from: t */
    protected final boolean m29741t() {
        int i2;
        InterfaceC9000j interfaceC9000j;
        if (this.f25862z == null || (i2 = this.f25447a) == 2 || i2 == 8 || !this.f25457k.f25892d) {
            return false;
        }
        C9116a.m30692a(this.f25862z.getContext(), C8922R.layout.bigo_ad_view_click_guide, this.f25862z, this.f25862z != null);
        View findViewById = this.f25862z.findViewById(C8922R.id.click_guide_container);
        if (findViewById != null) {
            m29883J().m29904a(this.f25862z, findViewById, mo29589I(), 10, this.f25457k.f25900l, findViewById);
            findViewById.setTag(12);
            Button button = (Button) findViewById.findViewById(C8922R.id.inter_btn_cta);
            button.setTag(17);
            findViewById.findViewById(C8922R.id.inter_icon).setTag(17);
            if (this.f25452f) {
                button.setBackgroundColor(this.f25462p);
                if (this.f25457k.f25899k) {
                    m29720a(findViewById, 10, ((C8975m) this.f25579v).f25863o, this.f25457k.f25900l);
                } else {
                    m29720a(findViewById, 10, this.f25449c, 0);
                }
            } else {
                m29720a(findViewById, 5, ((C8975m) this.f25579v).f25863o, this.f25457k.f25900l);
            }
            C8964b.m29792b(findViewById);
            View findViewById2 = findViewById.findViewById(C8922R.id.click_guide);
            View findViewById3 = findViewById.findViewById(C8922R.id.click_ripple);
            if (findViewById2 != null && findViewById3 != null) {
                C8964b.m29790a(findViewById2, findViewById3, 560);
            }
        }
        View findViewById4 = this.f25862z.findViewById(C8922R.id.layout_click_guide);
        View view = findViewById4 == null ? findViewById : findViewById4;
        if (view != null && (interfaceC9000j = this.f25451e) != null) {
            m29721a(view, this.f25452f ? interfaceC9000j.mo30028a("layer.below_area_dp") : 0, this.f25452f && this.f25451e.mo30028a("layer.below_area_clickable") == 1, this.f25452f ? this.f25451e.mo30028a("layer.up_area_dp") : 0, this.f25452f && this.f25451e.mo30028a("layer.up_area_clickable") == 1, 10, this.f25457k.f25900l);
        }
        m29718a(9);
        m29719a(this.f25457k.f25893e * 1000);
        return true;
    }

    /* renamed from: u */
    protected final void m29742u() {
        if (this.f25862z == null) {
            return;
        }
        View findViewById = this.f25862z.findViewById(C8922R.id.layout_click_guide);
        if (findViewById == null) {
            findViewById = this.f25862z.findViewById(C8922R.id.click_guide_container);
        }
        if (findViewById != null) {
            C9136u.m30809a(findViewById);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0022 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0019 A[RETURN, SYNTHETIC] */
    @Override // sg.bigo.ads.p447ad.interstitial.AbstractC8965c
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected final int mo29743v() {
        /*
            r5 = this;
            int r0 = r5.f25447a
            r1 = 1
            r2 = 4
            r3 = 5
            r4 = 2
            switch(r0) {
                case 1: goto L22;
                case 2: goto L1d;
                case 3: goto L1b;
                case 4: goto L9;
                case 5: goto L19;
                case 6: goto L19;
                case 7: goto L17;
                case 8: goto L17;
                case 9: goto La;
                default: goto L9;
            }
        L9:
            goto L23
        La:
            int r0 = r5.mo29724b()
            if (r0 != r1) goto L11
            goto L22
        L11:
            if (r0 != r3) goto L14
            goto L19
        L14:
            r1 = 9
            goto L23
        L17:
            r1 = 5
            goto L23
        L19:
            r1 = 4
            goto L23
        L1b:
            r1 = 3
            goto L23
        L1d:
            int r0 = r5.f25441B
            if (r0 != r3) goto L22
            goto L19
        L22:
            r1 = 2
        L23:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: sg.bigo.ads.p447ad.interstitial.AbstractC8955a.mo29743v():int");
    }

    @Override // sg.bigo.ads.p447ad.interstitial.AbstractC8965c, sg.bigo.ads.p447ad.interstitial.AbstractC8967e.b
    /* renamed from: w */
    public void mo29595w() {
        if (m29745y()) {
            mo29739r();
            m29742u();
        }
    }

    @Override // sg.bigo.ads.p447ad.interstitial.AbstractC8973k, sg.bigo.ads.p447ad.interstitial.AbstractC8965c, sg.bigo.ads.controller.p487f.AbstractC9194b, sg.bigo.ads.api.core.BaseAdActivityImpl
    /* renamed from: x */
    public void mo29744x() {
        super.mo29744x();
        this.f25458l.removeCallbacksAndMessages(null);
    }

    /* renamed from: y */
    protected final boolean m29745y() {
        int i2 = this.f25447a;
        return i2 == 2 || i2 == 6 || i2 == 8 || i2 == 9;
    }

    /* renamed from: z */
    protected void mo29746z() {
        if (this.f25457k.f25898j == 2 && (((C8975m) this.f25579v).mo29513o() instanceof InterfaceC9018n)) {
            if (((InterfaceC9018n) ((C8975m) this.f25579v).mo29513o()).mo30208as() <= DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS) {
                C9080a.m30531a(0, 4, "Interstitial Video", "Video duration is less than 5s，can't trigger auto click");
                return;
            }
            AbstractC9129n abstractC9129n = new AbstractC9129n() { // from class: sg.bigo.ads.ad.interstitial.a.4
                @Override // sg.bigo.ads.common.utils.AbstractC9129n
                /* renamed from: a */
                public final void mo29706a() {
                    AbstractC8955a.this.f25453g = true;
                    C9080a.m30531a(0, 4, "Interstitial Video", "auto click after 5s");
                    ((C8975m) AbstractC8955a.this.f25579v).f25863o.m29517w();
                }

                @Override // sg.bigo.ads.common.utils.AbstractC9129n
                /* renamed from: a */
                public final void mo29707a(long j2) {
                }
            };
            this.f25467u = abstractC9129n;
            abstractC9129n.m30757c();
        }
    }
}

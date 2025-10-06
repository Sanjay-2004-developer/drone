package sg.bigo.ads.ad.interstitial;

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
import sg.bigo.ads.R;
import sg.bigo.ads.ad.interstitial.AdCountDownButton;
import sg.bigo.ads.ad.interstitial.i;
import sg.bigo.ads.ad.interstitial.j;
import sg.bigo.ads.ad.interstitial.m;
import sg.bigo.ads.api.MediaView;
import sg.bigo.ads.api.VideoController;
import sg.bigo.ads.common.utils.b;
import sg.bigo.ads.common.utils.u;
import sg.bigo.ads.common.view.RoundedFrameLayout;

/* loaded from: classes4.dex */
public abstract class a extends k {
    private int B;
    private i<m> E;
    private final f F;
    private int G;
    private int H;
    private final Runnable I;

    /* renamed from: a, reason: collision with root package name */
    public int f17724a;

    /* renamed from: b, reason: collision with root package name */
    protected View f17725b;

    /* renamed from: c, reason: collision with root package name */
    protected sg.bigo.ads.core.adview.g f17726c;

    /* renamed from: d, reason: collision with root package name */
    public sg.bigo.ads.api.a.j f17727d;

    /* renamed from: e, reason: collision with root package name */
    protected sg.bigo.ads.api.a.j f17728e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f17729f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f17730g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f17731h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f17732i;

    /* renamed from: j, reason: collision with root package name */
    protected boolean f17733j;

    /* renamed from: k, reason: collision with root package name */
    protected o f17734k;

    /* renamed from: l, reason: collision with root package name */
    protected final Handler f17735l;

    /* renamed from: m, reason: collision with root package name */
    protected String f17736m;

    /* renamed from: n, reason: collision with root package name */
    protected int f17737n;

    /* renamed from: o, reason: collision with root package name */
    protected int f17738o;

    /* renamed from: p, reason: collision with root package name */
    protected int f17739p;

    /* renamed from: q, reason: collision with root package name */
    protected boolean f17740q;

    /* renamed from: r, reason: collision with root package name */
    public j f17741r;

    /* renamed from: s, reason: collision with root package name */
    protected sg.bigo.ads.common.utils.n f17742s;
    protected sg.bigo.ads.common.utils.n t;
    protected sg.bigo.ads.common.utils.n u;

    protected a(Activity activity) {
        super(activity);
        this.f17724a = -1;
        this.f17726c = new sg.bigo.ads.core.adview.g() { // from class: sg.bigo.ads.ad.interstitial.a.1
            @Override // sg.bigo.ads.core.adview.g
            public final void a(int i2, int i3, int i4, int i5) {
                sg.bigo.ads.common.k.a.a(0, 4, "emptyClick", "emptyClick stop event Propagation");
            }
        };
        this.B = -1;
        this.f17729f = false;
        this.f17730g = false;
        this.f17731h = false;
        this.f17732i = false;
        this.f17733j = false;
        this.f17735l = new Handler(Looper.getMainLooper());
        this.f17737n = 0;
        this.f17738o = 0;
        this.f17739p = 0;
        this.f17740q = false;
        this.F = new f();
        this.G = 0;
        this.H = 0;
        this.I = new Runnable() { // from class: sg.bigo.ads.ad.interstitial.a.5
            @Override // java.lang.Runnable
            public final void run() {
                a.this.r();
            }
        };
    }

    static /* synthetic */ double a(int i2, int i3, int i4, int i5) {
        return Math.max(Math.abs(i2 - i4), Math.abs(i3 - i5));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(boolean z) {
        if (this.A != null) {
            this.A.setBackgroundResource(z ? R.drawable.bigo_ad_ic_media_mute : R.drawable.bigo_ad_ic_media_unmute);
        }
    }

    protected abstract o a();

    public final void a(int i2) {
        f fVar;
        int i3;
        j jVar;
        this.B = this.f17724a;
        this.f17724a = i2;
        if (((i2 == 0) | (i2 == 1) | (i2 == 2) | (i2 == 4) | (i2 == 5) | (i2 == 6) | (i2 == 7) | (i2 == 8) | (i2 == 9)) && this.y != null) {
            this.y.a(SystemClock.elapsedRealtime());
        }
        if (i2 != 0 && i2 != 10 && i2 != 3 && (jVar = this.f17741r) != null) {
            sg.bigo.ads.common.k.a.a(0, 3, "InterstitialMidPageRenderer", "Disable mid page.");
            jVar.f17985g = false;
        }
        int i4 = this.f17724a;
        if (i4 == 0) {
            fVar = this.F;
            i3 = fVar.f17858b;
        } else if (i4 == 10) {
            fVar = this.F;
            i3 = fVar.f17859c;
        } else if (i4 == 1) {
            fVar = this.F;
            i3 = fVar.f17860d;
        } else if (i4 == 2 || i4 == 8 || i4 == 9) {
            fVar = this.F;
            i3 = fVar.f17861e;
        } else if (i4 == 5) {
            fVar = this.F;
            i3 = fVar.f17862f;
        } else {
            if (i4 != 4) {
                if (i4 == 7) {
                    f fVar2 = this.F;
                    fVar2.a(fVar2.f17864h);
                    return;
                }
                return;
            }
            fVar = this.F;
            i3 = fVar.f17863g;
        }
        fVar.a(i3);
    }

    protected final void a(long j2) {
        if (j2 <= 0) {
            r();
            return;
        }
        s();
        this.f17735l.removeCallbacks(this.I);
        this.f17735l.postDelayed(this.I, j2);
    }

    protected final void a(View view, int i2, sg.bigo.ads.core.adview.g gVar, int i3) {
        ViewGroup viewGroup = this.z;
        if (viewGroup == null) {
            sg.bigo.ads.common.k.a.a(0, "InterstitialNativeActivityImpl", "Failed to set ad click due to native ad view is null.");
        } else {
            sg.bigo.ads.ad.a.a.a(viewGroup, view, i2, gVar, i3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00b2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected final void a(final android.view.View r7, int r8, boolean r9, int r10, boolean r11, int r12, int r13) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof android.widget.FrameLayout
            if (r0 != 0) goto L11
            boolean r0 = r7 instanceof android.widget.RelativeLayout
            if (r0 != 0) goto L11
            java.lang.String r7 = "Failed to update up or below area click due to unsupported view."
            r8 = 0
            java.lang.String r9 = "InterstitialNativeActivityImpl"
            sg.bigo.ads.common.k.a.a(r8, r9, r7)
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
            int r4 = sg.bigo.ads.R.id.bigo_id_interstitial_below_area_click
            r3.setId(r4)
            r4 = 25
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r3.setTag(r4)
            boolean r4 = r0 instanceof android.widget.FrameLayout
            if (r4 == 0) goto L44
            android.widget.FrameLayout$LayoutParams r4 = new android.widget.FrameLayout$LayoutParams
            int r8 = sg.bigo.ads.common.utils.e.a(r1, r8)
            r5 = 80
            r4.<init>(r2, r8, r5)
        L40:
            r0.addView(r3, r4)
            goto L57
        L44:
            boolean r4 = r0 instanceof android.widget.RelativeLayout
            if (r4 == 0) goto L57
            android.widget.RelativeLayout$LayoutParams r4 = new android.widget.RelativeLayout$LayoutParams
            int r8 = sg.bigo.ads.common.utils.e.a(r1, r8)
            r4.<init>(r2, r8)
            r8 = 12
            r4.addRule(r8)
            goto L40
        L57:
            android.view.ViewGroup r8 = r6.z
            if (r9 == 0) goto L67
            if (r8 == 0) goto L73
            T extends sg.bigo.ads.ad.interstitial.e r8 = r6.v
            sg.bigo.ads.ad.interstitial.m r8 = (sg.bigo.ads.ad.interstitial.m) r8
            sg.bigo.ads.ad.a.c r8 = r8.f18111o
            r6.a(r3, r12, r8, r13)
            goto L73
        L67:
            if (r8 == 0) goto L73
            android.view.ViewGroup r8 = r6.z
            sg.bigo.ads.ad.interstitial.a$6 r9 = new sg.bigo.ads.ad.interstitial.a$6
            r9.<init>()
            sg.bigo.ads.ad.a.a.a(r8, r3, r12, r9, r13)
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
            int r10 = sg.bigo.ads.common.utils.e.a(r1, r10)
            r9.<init>(r2, r10)
        L90:
            r0.addView(r8, r9)
            goto La2
        L94:
            boolean r9 = r0 instanceof android.widget.RelativeLayout
            if (r9 == 0) goto La2
            android.widget.RelativeLayout$LayoutParams r9 = new android.widget.RelativeLayout$LayoutParams
            int r10 = sg.bigo.ads.common.utils.e.a(r1, r10)
            r9.<init>(r2, r10)
            goto L90
        La2:
            if (r11 == 0) goto Lb2
            android.view.ViewGroup r7 = r6.z
            if (r7 == 0) goto Lba
            T extends sg.bigo.ads.ad.interstitial.e r7 = r6.v
            sg.bigo.ads.ad.interstitial.m r7 = (sg.bigo.ads.ad.interstitial.m) r7
            sg.bigo.ads.ad.a.c r7 = r7.f18111o
            r6.a(r8, r12, r7, r13)
            return
        Lb2:
            sg.bigo.ads.ad.interstitial.a$7 r9 = new sg.bigo.ads.ad.interstitial.a$7
            r9.<init>()
            r8.setOnClickListener(r9)
        Lba:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: sg.bigo.ads.ad.interstitial.a.a(android.view.View, int, boolean, int, boolean, int, int):void");
    }

    protected final void a(TextView textView) {
        if (textView == null) {
            return;
        }
        if (TextUtils.isEmpty(this.f17736m)) {
            textView.setVisibility(8);
            return;
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(2, R.id.inter_ad_info);
        layoutParams.addRule(12, 0);
        layoutParams.leftMargin = 18;
        layoutParams.setMarginStart(18);
        layoutParams.bottomMargin = 15;
        TextView textView2 = (TextView) this.z.findViewById(R.id.inter_advertiser);
        textView2.setLayoutParams(layoutParams);
        textView2.setText(this.f17736m);
    }

    protected void a(AdCountDownButton adCountDownButton) {
    }

    @Override // sg.bigo.ads.ad.interstitial.c
    protected final void a(boolean z) {
        if (this.x.getVisibility() == 0 && this.x.f17712c) {
            b(z);
        }
    }

    public int b() {
        return this.B;
    }

    protected final void b(boolean z) {
        if (c(z)) {
            super.a(true);
        }
    }

    @Override // sg.bigo.ads.ad.interstitial.c
    protected final boolean c() {
        FrameLayout.LayoutParams layoutParams;
        String str;
        if (!(((m) this.v).f18111o instanceof sg.bigo.ads.ad.a.b)) {
            return false;
        }
        Context context = this.C;
        if (context == null) {
            context = sg.bigo.ads.common.b.a.f18332a;
        }
        if (context == null) {
            return false;
        }
        i<m> iVar = new i<>(context, (sg.bigo.ads.ad.a.b) ((m) this.v).f18111o, this, new i.b() { // from class: sg.bigo.ads.ad.interstitial.a.8
            @Override // sg.bigo.ads.ad.interstitial.i.b
            public final void a(sg.bigo.ads.ad.a.d dVar) {
                if (dVar == null) {
                    a.this.M();
                    return;
                }
                m mVar = (m) a.this.v;
                if (mVar.f18114r != null) {
                    mVar.f18111o = dVar;
                    m.b bVar = mVar.f18114r;
                    Pair<sg.bigo.ads.ad.interstitial.a.b, sg.bigo.ads.ad.interstitial.a.a> pair = (dVar == null || bVar.f18120a == null) ? null : bVar.f18120a.get(dVar);
                    if (pair != null) {
                        mVar.f18112p = (sg.bigo.ads.ad.interstitial.a.b) pair.first;
                        mVar.f18113q = (sg.bigo.ads.ad.interstitial.a.a) pair.second;
                    }
                }
                a.this.y = dVar;
                a.this.B();
            }
        });
        this.E = iVar;
        iVar.f17901q = this.F;
        i<m> iVar2 = this.E;
        ViewGroup viewGroup = (ViewGroup) iVar2.f17886b.e(R.id.inter_container);
        if (viewGroup == null) {
            sg.bigo.ads.common.k.a.a(0, "InterstitialDoubleVideoRenderer", "Failed to start with null container.");
            str = "Error container";
        } else {
            sg.bigo.ads.api.a.j jVar = iVar2.f17888d;
            if (jVar != null) {
                List<sg.bigo.ads.ad.a.d> s2 = iVar2.f17887c.s();
                if (s2 == null || s2.size() == 0) {
                    sg.bigo.ads.common.k.a.a(0, "InterstitialDoubleVideoRenderer", "Failed to start with null ready video list.");
                    iVar2.f17890f.a(null);
                    i.c.a("Error native videos");
                    return true;
                }
                sg.bigo.ads.ad.a.b bVar = iVar2.f17887c;
                String[] strArr = bVar.f17542p != null ? bVar.f17542p.f17549e : new String[]{"", ""};
                if (s2.size() == 1) {
                    sg.bigo.ads.ad.a.d dVar = s2.get(0);
                    iVar2.a(false, null, dVar, dVar == iVar2.f17887c.f17540n ? 1 : dVar == iVar2.f17887c.f17541o ? 2 : 0, false, true);
                    return true;
                }
                boolean z = iVar2.f17888d.a("multi_ads.page_layout") == 2;
                Context context2 = iVar2.f17889e;
                FrameLayout frameLayout = new FrameLayout(context2);
                iVar2.f17891g = frameLayout;
                viewGroup.addView(frameLayout, new FrameLayout.LayoutParams(-1, -1));
                View view = new View(context2);
                sg.bigo.ads.ad.a.d dVar2 = s2.get(0);
                sg.bigo.ads.ad.a.d dVar3 = s2.get(1);
                Integer z2 = dVar2.z();
                Integer z3 = dVar3.z();
                if (z2 == null) {
                    z2 = Integer.valueOf(sg.bigo.ads.common.utils.q.b("#01B5FF", -16776961));
                }
                if (z3 == null) {
                    z3 = Integer.valueOf(sg.bigo.ads.common.utils.q.b("#FF0054", -65536));
                }
                iVar2.f17896l = new i.d((byte) 0);
                i.d dVar4 = iVar2.f17896l;
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setGradientType(0);
                gradientDrawable.setColors(new int[]{z2.intValue(), z3.intValue()});
                gradientDrawable.setOrientation(GradientDrawable.Orientation.BR_TL);
                gradientDrawable.setGradientCenter(0.0f, 0.0f);
                dVar4.f17970c = z2;
                dVar4.f17971d = z3;
                dVar4.f17969b = gradientDrawable;
                view.setBackground(gradientDrawable);
                iVar2.f17902r = view;
                frameLayout.addView(view, new FrameLayout.LayoutParams(-1, -1));
                LinearLayout linearLayout = new LinearLayout(context2);
                linearLayout.setOrientation(1);
                frameLayout.addView(linearLayout);
                FrameLayout frameLayout2 = new FrameLayout(context2);
                linearLayout.addView(frameLayout2, new LinearLayout.LayoutParams(-1, sg.bigo.ads.common.utils.e.a(context2, z ? 32 : 50)));
                if (!z) {
                    RoundedFrameLayout roundedFrameLayout = new RoundedFrameLayout(context2);
                    roundedFrameLayout.setCornerRadius(sg.bigo.ads.common.utils.e.a(context2, 16));
                    roundedFrameLayout.setStrokeWidth(sg.bigo.ads.common.utils.e.a(context2, 1) * 1.5f);
                    roundedFrameLayout.setStrokeColor(sg.bigo.ads.common.utils.q.b("#7FFFFFFF", -1));
                    FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, sg.bigo.ads.common.utils.e.a(context2, 25), 21);
                    layoutParams2.rightMargin = sg.bigo.ads.common.utils.e.a(context2, 10);
                    frameLayout2.addView(roundedFrameLayout, layoutParams2);
                    FrameLayout frameLayout3 = new FrameLayout(context2);
                    frameLayout3.setBackgroundColor(sg.bigo.ads.common.utils.q.b("#1C000000", -7829368));
                    FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -1);
                    int a2 = sg.bigo.ads.common.utils.e.a(context2, 2);
                    layoutParams3.setMargins(a2, a2, a2, a2);
                    roundedFrameLayout.addView(frameLayout3, layoutParams3);
                    TextView textView = new TextView(context2);
                    textView.setTextColor(-1);
                    textView.setTextSize(14.0f);
                    FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-2, -2, 17);
                    layoutParams4.leftMargin = sg.bigo.ads.common.utils.e.a(context2, 12);
                    layoutParams4.rightMargin = sg.bigo.ads.common.utils.e.a(context2, 12);
                    frameLayout3.addView(textView, layoutParams4);
                    iVar2.f17892h = textView;
                }
                RoundedFrameLayout roundedFrameLayout2 = new RoundedFrameLayout(context2);
                roundedFrameLayout2.setCornerRadius(sg.bigo.ads.common.utils.e.a(context2, 6));
                LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, -1, 1.0f);
                layoutParams5.leftMargin = sg.bigo.ads.common.utils.e.a(context2, 10);
                layoutParams5.rightMargin = sg.bigo.ads.common.utils.e.a(context2, 10);
                linearLayout.addView(roundedFrameLayout2, layoutParams5);
                iVar2.f17893i = roundedFrameLayout2;
                iVar2.a(context2, roundedFrameLayout2, s2.get(0), strArr[0], iVar2.f17898n);
                FrameLayout frameLayout4 = new FrameLayout(context2);
                linearLayout.addView(frameLayout4, new LinearLayout.LayoutParams(-1, sg.bigo.ads.common.utils.e.a(context2, z ? 80 : 64)));
                TextView textView2 = new TextView(context2);
                textView2.setTextColor(-1);
                textView2.setTextSize(20.0f);
                textView2.setTypeface(Typeface.defaultFromStyle(1));
                textView2.setSingleLine(true);
                textView2.setText(R.string.bigo_ad_double_video_choose_video);
                if (z) {
                    layoutParams = new FrameLayout.LayoutParams(-2, -2, 49);
                    layoutParams.topMargin = sg.bigo.ads.common.utils.e.a(context2, 16);
                    frameLayout4.addView(textView2, layoutParams);
                    TextView textView3 = new TextView(context2);
                    textView3.setTextColor(sg.bigo.ads.common.utils.q.b("#C8FFFFFF", -1));
                    textView3.setTextSize(13.0f);
                    FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams(-2, -2, 81);
                    layoutParams6.bottomMargin = sg.bigo.ads.common.utils.e.a(context2, 18);
                    frameLayout4.addView(textView3, layoutParams6);
                    iVar2.f17892h = textView3;
                } else {
                    layoutParams = new FrameLayout.LayoutParams(-2, -2, 17);
                    frameLayout4.addView(textView2, layoutParams);
                }
                RoundedFrameLayout roundedFrameLayout3 = new RoundedFrameLayout(context2);
                roundedFrameLayout3.setCornerRadius(sg.bigo.ads.common.utils.e.a(context2, 6));
                LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(-1, -1, 1.0f);
                layoutParams7.leftMargin = sg.bigo.ads.common.utils.e.a(context2, 10);
                layoutParams7.rightMargin = sg.bigo.ads.common.utils.e.a(context2, 10);
                linearLayout.addView(roundedFrameLayout3, layoutParams7);
                iVar2.f17894j = roundedFrameLayout3;
                iVar2.a(context2, roundedFrameLayout3, s2.get(1), strArr[1], iVar2.f17899o);
                linearLayout.addView(new FrameLayout(context2), new LinearLayout.LayoutParams(-1, sg.bigo.ads.common.utils.e.a(context2, 32)));
                roundedFrameLayout2.post(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.i.1

                    /* renamed from: a */
                    final /* synthetic */ RoundedFrameLayout f17904a;

                    /* renamed from: b */
                    final /* synthetic */ Context f17905b;

                    AnonymousClass1(RoundedFrameLayout roundedFrameLayout22, Context context22) {
                        r2 = roundedFrameLayout22;
                        r3 = context22;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        sg.bigo.ads.ad.interstitial.b.a(r2, -sg.bigo.ads.common.utils.e.a(r3, 40));
                    }
                });
                roundedFrameLayout3.post(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.i.4

                    /* renamed from: a */
                    final /* synthetic */ RoundedFrameLayout f17924a;

                    /* renamed from: b */
                    final /* synthetic */ Context f17925b;

                    AnonymousClass4(RoundedFrameLayout roundedFrameLayout32, Context context22) {
                        r2 = roundedFrameLayout32;
                        r3 = context22;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        sg.bigo.ads.ad.interstitial.b.a(r2, sg.bigo.ads.common.utils.e.a(r3, 40));
                    }
                });
                sg.bigo.ads.common.f.c.a(2, new Runnable() { // from class: sg.bigo.ads.ad.interstitial.i.5

                    /* renamed from: a */
                    final /* synthetic */ sg.bigo.ads.api.a.j f17927a;

                    AnonymousClass5(sg.bigo.ads.api.a.j jVar2) {
                        r2 = jVar2;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        int a3 = r2.a("multi_ads.auto_play_time");
                        int i2 = a3 != 1 ? a3 == 2 ? 5 : a3 == 3 ? 10 : 15 : 3;
                        i iVar3 = i.this;
                        iVar3.f17895k = new e(i2);
                        i.this.f17895k.f17972a.c();
                    }
                });
                i<T>.c cVar = iVar2.f17885a;
                sg.bigo.ads.ad.a.d dVar5 = iVar2.f17887c.f17540n;
                cVar.f17964a = SystemClock.elapsedRealtime();
                sg.bigo.ads.core.d.a.a(dVar5 == null ? null : dVar5.t(), true, 1, 0, false, -1L, i.this.f17898n.f17959a, i.this.f17898n.f17960b, -1L, i.this.f17899o.f17959a, i.this.f17899o.f17960b, -1L);
                if (iVar2.f17901q == null) {
                    return true;
                }
                f fVar = iVar2.f17901q;
                fVar.a(fVar.f17857a);
                return true;
            }
            sg.bigo.ads.common.k.a.a(0, "InterstitialDoubleVideoRenderer", "Failed to start with null style config.");
            str = "Error style config";
        }
        i.c.a(str);
        iVar2.f17890f.a(null);
        return true;
    }

    protected abstract boolean c(boolean z);

    @Override // sg.bigo.ads.ad.interstitial.k, sg.bigo.ads.ad.interstitial.c, sg.bigo.ads.controller.f.b, sg.bigo.ads.api.core.BaseAdActivityImpl
    public void d() {
        f fVar;
        sg.bigo.ads.api.core.c o2;
        int i2;
        super.d();
        j jVar = this.f17741r;
        if (jVar != null) {
            jVar.b();
        }
        i<m> iVar = this.E;
        if (iVar != null && !iVar.f17897m) {
            if (iVar.f17895k != null) {
                iVar.f17895k.f17972a.c();
            }
            if (iVar.f17885a != null) {
                i<T>.c cVar = iVar.f17885a;
                if (cVar.f17965b != 0) {
                    cVar.f17966c += SystemClock.elapsedRealtime() - cVar.f17965b;
                }
            }
            if (iVar.f17901q != null) {
                f fVar2 = iVar.f17901q;
                fVar2.a(iVar.f17887c.t(), fVar2.f17857a);
            }
        }
        int i3 = this.f17724a;
        if (i3 == 0) {
            fVar = this.F;
            o2 = ((m) this.v).o();
            i2 = fVar.f17858b;
        } else if (i3 == 10) {
            fVar = this.F;
            o2 = ((m) this.v).o();
            i2 = fVar.f17859c;
        } else if (i3 == 1) {
            fVar = this.F;
            o2 = ((m) this.v).o();
            i2 = fVar.f17860d;
        } else if (i3 == 2 || i3 == 8 || i3 == 9) {
            fVar = this.F;
            o2 = ((m) this.v).o();
            i2 = fVar.f17861e;
        } else if (i3 == 5) {
            fVar = this.F;
            o2 = ((m) this.v).o();
            i2 = fVar.f17862f;
        } else {
            if (i3 != 4) {
                if (i3 == 7) {
                    f fVar3 = this.F;
                    fVar3.a(((m) this.v).o(), fVar3.f17864h);
                    return;
                }
                return;
            }
            fVar = this.F;
            o2 = ((m) this.v).o();
            i2 = fVar.f17863g;
        }
        fVar.a(o2, i2);
    }

    @Override // sg.bigo.ads.ad.interstitial.k, sg.bigo.ads.ad.interstitial.c, sg.bigo.ads.controller.f.b, sg.bigo.ads.api.core.BaseAdActivityImpl
    public void e() {
        super.e();
        j jVar = this.f17741r;
        if (jVar != null) {
            jVar.c();
        }
        i<m> iVar = this.E;
        if (iVar != null && !iVar.f17897m) {
            if (iVar.f17895k != null) {
                iVar.f17895k.f17972a.d();
            }
            if (iVar.f17885a != null) {
                iVar.f17885a.f17965b = SystemClock.elapsedRealtime();
            }
            if (iVar.f17901q != null) {
                f fVar = iVar.f17901q;
                fVar.a(iVar.f17887c.t(), fVar.f17857a, iVar.f17898n.f17959a, iVar.f17898n.f17960b, iVar.f17899o.f17959a, iVar.f17899o.f17960b);
            }
        }
        int i2 = this.f17724a;
        if (i2 == 0) {
            f fVar2 = this.F;
            fVar2.a(((m) this.v).o(), fVar2.f17858b, -1, -1, -1, -1);
            return;
        }
        if (i2 == 10) {
            f fVar3 = this.F;
            fVar3.a(((m) this.v).o(), fVar3.f17859c, -1, -1, -1, -1);
            return;
        }
        if (i2 == 1) {
            f fVar4 = this.F;
            fVar4.a(((m) this.v).o(), fVar4.f17860d, -1, -1, -1, -1);
            return;
        }
        if (i2 == 2 || i2 == 8 || i2 == 9) {
            f fVar5 = this.F;
            fVar5.a(((m) this.v).o(), fVar5.f17861e, -1, -1, -1, -1);
            return;
        }
        if (i2 == 5) {
            f fVar6 = this.F;
            fVar6.a(((m) this.v).o(), fVar6.f17862f, -1, -1, -1, -1);
        } else if (i2 == 4) {
            f fVar7 = this.F;
            fVar7.a(((m) this.v).o(), fVar7.f17863g, -1, -1, -1, -1);
        } else if (i2 == 7) {
            f fVar8 = this.F;
            fVar8.a(((m) this.v).o(), fVar8.f17864h, -1, -1, -1, -1);
        }
    }

    @Override // sg.bigo.ads.ad.interstitial.c
    protected final void f() {
        this.f17736m = ((m) this.v).o().f();
        this.f17728e = ((m) this.v).o().c();
        String k2 = ((m) this.v).o().k();
        if (this.f17728e != null) {
            this.f17729f = true;
        }
        this.f17733j = !sg.bigo.ads.common.utils.q.a((CharSequence) k2);
        this.f17727d = ((m) this.v).o().b().p();
    }

    @Override // sg.bigo.ads.ad.interstitial.k, sg.bigo.ads.ad.interstitial.c
    protected void g() {
        sg.bigo.ads.api.a.j jVar;
        ViewGroup viewGroup;
        View findViewById;
        super.g();
        if (this.z == null) {
            return;
        }
        ((m) this.v).f18115s = this.F;
        this.f17734k = a();
        if ((((m) this.v).o() instanceof sg.bigo.ads.api.core.n) && ((m) this.v).r()) {
            this.f17740q = !((sg.bigo.ads.api.core.n) ((m) this.v).o()).aI();
        }
        if (this.z != null) {
            Button button = (Button) this.z.findViewById(R.id.inter_btn_cta);
            TextView textView = (TextView) this.z.findViewById(R.id.inter_company);
            sg.bigo.ads.api.a.j jVar2 = this.f17728e;
            if (jVar2 != null) {
                int a2 = jVar2.a("video_play_page.cta_color");
                int a3 = this.f17728e.a("endpage.cta_color");
                int a4 = this.f17728e.a("layer.cta_color");
                this.f17737n = l.a(((m) this.v).f18111o, a2);
                this.f17738o = l.a(((m) this.v).f18111o, a3);
                this.f17739p = l.a(((m) this.v).f18111o, a4);
                if (button != null) {
                    button.setBackgroundColor(this.f17737n);
                }
                if (textView != null) {
                    textView.setTextColor(this.f17737n);
                }
            }
        }
        if (this.z != null && (findViewById = (viewGroup = this.z).findViewById(R.id.download_msg)) != null) {
            if (this.f17733j) {
                Button button2 = (Button) viewGroup.findViewById(R.id.inter_btn_cta);
                if (button2 != null) {
                    button2.setText(R.string.bigo_ad_cta_download_default);
                }
                J().a(viewGroup, findViewById, I(), 8, this.f17734k.f18145i, new View[0]);
            } else {
                findViewById.setVisibility(8);
            }
        }
        ViewGroup viewGroup2 = this.z;
        sg.bigo.ads.ad.a.c cVar = this.y;
        if (viewGroup2 != null && cVar != null) {
            if (o() && ((m) this.v).o().t() == 2) {
                sg.bigo.ads.core.player.b.a();
            }
            J().a(viewGroup2, viewGroup2, I(), D() ? 8 : 1, this.f17734k.f18145i, this.x);
            final VideoController videoController = cVar.getVideoController();
            if (videoController != null) {
                this.A = (Button) e(R.id.inter_btn_mute);
                if (!this.f17740q && this.A != null) {
                    this.A.setVisibility(0);
                    e(videoController.isMuted());
                    this.A.setOnClickListener(new View.OnClickListener() { // from class: sg.bigo.ads.ad.interstitial.a.13
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            videoController.mute(!r2.isMuted());
                        }
                    });
                }
                videoController.setVideoLifeCallback(new VideoController.a() { // from class: sg.bigo.ads.ad.interstitial.a.14
                    @Override // sg.bigo.ads.api.VideoController.a
                    public final void a() {
                        a.this.j();
                    }

                    @Override // sg.bigo.ads.api.VideoController.a
                    public final void b() {
                        a.this.l();
                    }

                    @Override // sg.bigo.ads.api.VideoController.VideoLifeCallback
                    public final void onMuteChange(boolean z) {
                        a.this.e(z);
                    }

                    @Override // sg.bigo.ads.api.VideoController.VideoLifeCallback
                    public final void onVideoEnd() {
                        a.this.i();
                    }

                    @Override // sg.bigo.ads.api.VideoController.VideoLifeCallback
                    public final void onVideoPause() {
                        if (!a.this.x.f17712c) {
                            a.this.x.a();
                        }
                        if (a.this.f17741r != null) {
                            a.this.f17741r.c();
                        }
                    }

                    @Override // sg.bigo.ads.api.VideoController.VideoLifeCallback
                    public final void onVideoPlay() {
                        if (!a.this.x.f17712c) {
                            a.this.x.b();
                        }
                        if (a.this.f17741r != null) {
                            a.this.f17741r.b();
                        }
                        if (a.this.f17724a == 10) {
                            a.this.k();
                        }
                    }

                    @Override // sg.bigo.ads.api.VideoController.VideoLifeCallback
                    public final void onVideoStart() {
                        if (a.this.A == null || a.this.A.getVisibility() != 4) {
                            return;
                        }
                        if (a.this.x != null) {
                            a.this.x.d();
                        }
                        a.this.f17740q = false;
                        a.this.A.setVisibility(0);
                        a.this.e(videoController.isMuted());
                        a.this.A.setOnClickListener(new View.OnClickListener() { // from class: sg.bigo.ads.ad.interstitial.a.14.1
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                videoController.mute(!videoController.isMuted());
                            }
                        });
                    }
                });
                videoController.setLoadHTMLCallback(new VideoController.b() { // from class: sg.bigo.ads.ad.interstitial.a.15
                    @Override // sg.bigo.ads.api.VideoController.b
                    public final void a() {
                        a.this.m();
                    }

                    @Override // sg.bigo.ads.api.VideoController.b
                    public final void b() {
                        a.this.n();
                    }
                });
            }
        }
        if (this.f17729f && (jVar = this.f17728e) != null) {
            long a5 = jVar.a("video_play_page.guided_click_gesture_show_time") * 1000;
            if (a5 != 0) {
                sg.bigo.ads.common.utils.n nVar = new sg.bigo.ads.common.utils.n(a5) { // from class: sg.bigo.ads.ad.interstitial.a.2
                    @Override // sg.bigo.ads.common.utils.n
                    public final void a() {
                        if (a.this.z != null) {
                            sg.bigo.ads.common.utils.a.a(a.this.z.getContext(), R.layout.bigo_ad_view_slide_gesture, a.this.z, a.this.z != null);
                            View findViewById2 = a.this.z.findViewById(R.id.slide_gesture_contain);
                            a aVar = a.this;
                            aVar.f17725b = aVar.z.findViewById(R.id.slide_gesture);
                            if (a.this.f17725b == null) {
                                return;
                            }
                            a.this.f17725b.setTag(16);
                            a.this.J().a(a.this.z, findViewById2, a.this.I(), 8, 0, a.this.f17725b);
                            a.this.q();
                            View view = a.this.f17725b;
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
                            animationSet.setAnimationListener(new b.a() { // from class: sg.bigo.ads.ad.interstitial.b.3

                                /* renamed from: a */
                                final /* synthetic */ View f17837a;

                                /* renamed from: b */
                                final /* synthetic */ AlphaAnimation f17838b;

                                AnonymousClass3(View view2, AlphaAnimation alphaAnimation22) {
                                    r1 = view2;
                                    r2 = alphaAnimation22;
                                }

                                @Override // sg.bigo.ads.common.utils.b.a, android.view.animation.Animation.AnimationListener
                                public final void onAnimationEnd(Animation animation) {
                                    r1.startAnimation(r2);
                                }
                            });
                            alphaAnimation22.setAnimationListener(new b.a() { // from class: sg.bigo.ads.ad.interstitial.b.4

                                /* renamed from: a */
                                final /* synthetic */ AnimationSet f17839a;

                                /* renamed from: b */
                                final /* synthetic */ View f17840b;

                                AnonymousClass4(AnimationSet animationSet2, View view2) {
                                    r1 = animationSet2;
                                    r2 = view2;
                                }

                                @Override // sg.bigo.ads.common.utils.b.a, android.view.animation.Animation.AnimationListener
                                public final void onAnimationEnd(Animation animation) {
                                    r1.setStartOffset(200L);
                                    r2.startAnimation(r1);
                                }
                            });
                            view2.startAnimation(animationSet2);
                            a.this.f17725b.postDelayed(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.a.2.1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    a.this.p();
                                }
                            }, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
                        }
                    }

                    @Override // sg.bigo.ads.common.utils.n
                    public final void a(long j2) {
                    }
                };
                this.t = nVar;
                nVar.c();
            }
        }
        a(0);
        z();
        ((m) this.v).o().a(this.f17729f);
        ViewGroup viewGroup3 = this.z;
        MediaView mediaView = (MediaView) viewGroup3.findViewById(R.id.inter_media);
        if (mediaView != null) {
            mediaView.setTag(5);
        }
        if (this.f17734k.f18137a) {
            viewGroup3.setTag(11);
            a(viewGroup3, 1, ((m) this.v).f18111o, this.f17734k.f18145i);
            if (mediaView != null) {
                mediaView.b().a(false);
            }
        } else if (this.f17729f) {
            if (mediaView != null) {
                a(mediaView, 8, ((m) this.v).f18111o, this.f17734k.f18145i);
                if (this.f17734k.f18142f) {
                    mediaView.setMediaAreaClickable(true);
                    mediaView.b().a(false);
                } else {
                    mediaView.setMediaAreaClickable(false);
                    mediaView.b().a(true);
                }
            }
            View findViewById2 = viewGroup3.findViewById(R.id.inter_ad_info);
            findViewById2.setTag(18);
            if (o()) {
                findViewById2 = viewGroup3.findViewById(R.id.inter_media_container);
                findViewById2.setTag(18);
            }
            if (this.f17734k.f18144h) {
                a(findViewById2, 8, ((m) this.v).f18111o, this.f17734k.f18145i);
            } else {
                a(findViewById2, 8, this.f17726c, 0);
            }
            View findViewById3 = viewGroup3.findViewById(R.id.inter_media_container);
            if (o()) {
                findViewById3 = viewGroup3.findViewById(R.id.inter_media_layout);
            }
            findViewById3.setTag(9);
            if (this.f17734k.f18143g) {
                if (mediaView != null) {
                    mediaView.setOtherClickAreaClick(true);
                }
                a(findViewById3, 8, ((m) this.v).f18111o, this.f17734k.f18145i);
            } else {
                if (mediaView != null) {
                    mediaView.setOtherClickAreaClick(false);
                }
                a(findViewById3, 8, this.f17726c, 0);
            }
        } else {
            a(viewGroup3, 8, (sg.bigo.ads.core.adview.g) null, 0);
        }
        a(this.x);
        a(this.f17734k.f18138b * 1000);
        this.f17741r = new j(this.C, ((m) this.v).f18111o, ((m) this.v).o(), this.f17728e, new Runnable() { // from class: sg.bigo.ads.ad.interstitial.a.9
            @Override // java.lang.Runnable
            public final void run() {
                a.this.x.setAlpha(0.0f);
                a.this.a(10);
            }
        }, new Runnable() { // from class: sg.bigo.ads.ad.interstitial.a.10
            @Override // java.lang.Runnable
            public final void run() {
                a.this.x.setAlpha(1.0f);
                a aVar = a.this;
                aVar.a(aVar.B);
            }
        }, new Runnable() { // from class: sg.bigo.ads.ad.interstitial.a.11
            @Override // java.lang.Runnable
            public final void run() {
                a.this.a(false);
            }
        });
        sg.bigo.ads.common.f.c.a(2, new Runnable() { // from class: sg.bigo.ads.ad.interstitial.a.12
            @Override // java.lang.Runnable
            public final void run() {
                j jVar3 = a.this.f17741r;
                sg.bigo.ads.common.k.a.a(0, 3, "InterstitialMidPageRenderer", "Active mid page.");
                sg.bigo.ads.api.a.j jVar4 = jVar3.f17982d;
                Context context = jVar3.f17979a;
                if (jVar4 == null) {
                    sg.bigo.ads.common.k.a.a(0, 3, "InterstitialMidPageRenderer", "Inactive mid page due to empty style config.");
                    return;
                }
                if (context == null) {
                    sg.bigo.ads.common.k.a.a(0, 3, "InterstitialMidPageRenderer", "Inactive mid page due to empty context.");
                    return;
                }
                int a6 = jVar4.a("mid_page.show_time");
                if (a6 != -1 && a6 != 0 && a6 != 3 && a6 != 5 && a6 != 10) {
                    a6 = 0;
                }
                if (a6 == 0) {
                    jVar3.f17985g = false;
                    sg.bigo.ads.common.k.a.a(0, 3, "InterstitialMidPageRenderer", "Inactive mid page due to show_time in config.");
                    return;
                }
                j.c cVar2 = jVar3.w;
                cVar2.f18104b = jVar4.a("mid_page.pop_layout");
                cVar2.f18103a = jVar4.a("mid_page.pop_method");
                cVar2.f18105c = jVar4.a("mid_page.cta_color");
                j.a aVar = jVar3.v;
                aVar.f18086p = jVar3;
                aVar.f18075e = jVar4.c("mid_page.is_cta_show_animation");
                aVar.f18071a = jVar4.a("mid_page.click_type");
                aVar.f18072b = jVar4.c("mid_page.ad_component_clickable_switch");
                aVar.f18073c = jVar4.c("mid_page.media_view_clickable_switch");
                aVar.f18074d = jVar4.c("mid_page.other_space_clickable_switch");
                int a7 = jVar4.a("mid_page.below_area_dp");
                if (a7 > 0) {
                    aVar.f18076f = sg.bigo.ads.common.utils.e.a(context, a7);
                }
                aVar.f18077g = jVar4.a("mid_page.below_area_clickable") == 1;
                int a8 = jVar4.a("mid_page.up_area_dp");
                if (a8 > 0) {
                    aVar.f18078h = sg.bigo.ads.common.utils.e.a(context, a8);
                }
                aVar.f18079i = jVar4.a("mid_page.up_area_clickable") == 1;
                aVar.f18080j = sg.bigo.ads.common.utils.e.c(context);
                aVar.f18084n = new View(context);
                aVar.f18085o = new View(context);
                Context context2 = jVar3.f17979a;
                sg.bigo.ads.ad.a.c cVar3 = jVar3.f17980b;
                sg.bigo.ads.api.core.c cVar4 = jVar3.f17981c;
                if (jVar3.a(context2, cVar3, cVar4, jVar3.f17982d)) {
                    sg.bigo.ads.common.k.a.a(0, 3, "InterstitialMidPageRenderer", "Start render mid page.");
                    int i2 = jVar3.w.f18103a;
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
                    jVar3.f17994p = arrayList;
                    sg.bigo.ads.common.f.c.b(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.j.4

                        /* renamed from: a */
                        final /* synthetic */ Context f18049a;

                        /* renamed from: b */
                        final /* synthetic */ sg.bigo.ads.ad.a.c f18050b;

                        /* renamed from: c */
                        final /* synthetic */ sg.bigo.ads.api.core.c f18051c;

                        AnonymousClass4(Context context22, sg.bigo.ads.ad.a.c cVar32, sg.bigo.ads.api.core.c cVar42) {
                            r2 = context22;
                            r3 = cVar32;
                            r4 = cVar42;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            j.a(j.this, r2, r3, r4);
                        }
                    });
                }
                j.AnonymousClass1 anonymousClass1 = new Runnable() { // from class: sg.bigo.ads.ad.interstitial.j.1
                    AnonymousClass1() {
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (!j.a(j.this)) {
                            if (j.this.t != null) {
                                j.this.t.run();
                                j.this.t = null;
                            }
                            j.this.f();
                        }
                        j.b(j.this);
                    }
                };
                if (a6 <= 0) {
                    if (a6 != -1) {
                        sg.bigo.ads.common.k.a.a(0, 3, "InterstitialMidPageRenderer", "Mid page can not be shown due to invalid show delay.");
                        return;
                    }
                    sg.bigo.ads.common.k.a.a(0, 3, "InterstitialMidPageRenderer", "Mid page will be shown after video completion.");
                    jVar3.f17997s = anonymousClass1;
                    jVar3.a();
                    return;
                }
                jVar3.f17995q = a6 * 1000;
                sg.bigo.ads.common.k.a.a(0, 3, "InterstitialMidPageRenderer", "Mid page will be shown after " + a6 + "s.");
                jVar3.f17996r = anonymousClass1;
                jVar3.a(jVar3.f17995q);
                jVar3.a();
            }
        });
    }

    protected final void h() {
        sg.bigo.ads.common.utils.n nVar = this.t;
        if (nVar != null) {
            nVar.b();
            this.t = null;
        }
        sg.bigo.ads.common.utils.n nVar2 = this.f17742s;
        if (nVar2 != null) {
            nVar2.b();
            this.f17742s = null;
        }
        sg.bigo.ads.common.utils.n nVar3 = this.u;
        if (nVar3 != null) {
            nVar3.b();
            this.u = null;
        }
    }

    protected void i() {
    }

    protected void j() {
    }

    protected void k() {
    }

    protected void l() {
    }

    protected void m() {
    }

    protected void n() {
    }

    protected boolean o() {
        if (!this.f17729f) {
            return false;
        }
        sg.bigo.ads.api.a.j jVar = this.f17728e;
        switch (jVar != null ? jVar.a("video_play_page.ad_component_layout") : 0) {
            case 6:
            case 7:
            case 8:
            case 9:
                this.f17732i = false;
                this.f17731h = false;
                break;
            case 10:
                this.f17732i = false;
                this.f17731h = true;
                break;
            case 11:
            case 12:
                this.f17732i = true;
                this.f17731h = false;
                break;
            default:
                this.f17732i = false;
                this.f17731h = false;
                break;
        }
        return false;
    }

    protected final void p() {
        View findViewById;
        if (this.z == null || (findViewById = this.z.findViewById(R.id.slide_gesture_contain)) == null) {
            return;
        }
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation.setDuration(500L);
        alphaAnimation.setAnimationListener(new b.a() { // from class: sg.bigo.ads.ad.interstitial.b.5

            /* renamed from: a */
            final /* synthetic */ View f17841a;

            AnonymousClass5(View findViewById2) {
                r1 = findViewById2;
            }

            @Override // sg.bigo.ads.common.utils.b.a, android.view.animation.Animation.AnimationListener
            public final void onAnimationEnd(Animation animation) {
                u.a(r1);
            }
        });
        findViewById2.startAnimation(alphaAnimation);
        findViewById2.setVisibility(8);
    }

    protected final void q() {
        View findViewById = this.z.findViewById(R.id.slide_gesture_contain);
        if (findViewById == null) {
            return;
        }
        findViewById.setTag(16);
        findViewById.setOnTouchListener(new View.OnTouchListener() { // from class: sg.bigo.ads.ad.interstitial.a.3
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    a.this.G = (int) motionEvent.getX();
                    a.this.H = (int) motionEvent.getY();
                } else if (action == 1 && a.a(a.this.G, a.this.H, (int) motionEvent.getX(), (int) motionEvent.getY()) > 10.0d) {
                    a.this.p();
                    ((m) a.this.v).f18111o.a(((int) motionEvent.getX()) + view.getLeft(), ((int) motionEvent.getY()) + view.getTop(), 8, ((Integer) view.getTag()).intValue());
                }
                return true;
            }
        });
    }

    protected void r() {
        if (this.x.getVisibility() != 0) {
            this.x.setVisibility(0);
            b.b(this.x);
        }
        if (this.f17724a == 0) {
            int i2 = this.f17734k.f18139c;
            this.x.a((i2 >= 0 || ((m) this.v).o().u() == 4) ? i2 : 0, (AdCountDownButton.b) null);
        }
    }

    protected final void s() {
        if (this.x.getVisibility() == 0) {
            this.x.clearAnimation();
            this.x.setVisibility(4);
        }
    }

    protected final boolean t() {
        int i2;
        sg.bigo.ads.api.a.j jVar;
        if (this.z == null || (i2 = this.f17724a) == 2 || i2 == 8 || !this.f17734k.f18140d) {
            return false;
        }
        sg.bigo.ads.common.utils.a.a(this.z.getContext(), R.layout.bigo_ad_view_click_guide, this.z, this.z != null);
        View findViewById = this.z.findViewById(R.id.click_guide_container);
        if (findViewById != null) {
            J().a(this.z, findViewById, I(), 10, this.f17734k.f18148l, findViewById);
            findViewById.setTag(12);
            Button button = (Button) findViewById.findViewById(R.id.inter_btn_cta);
            button.setTag(17);
            findViewById.findViewById(R.id.inter_icon).setTag(17);
            if (this.f17729f) {
                button.setBackgroundColor(this.f17739p);
                if (this.f17734k.f18147k) {
                    a(findViewById, 10, ((m) this.v).f18111o, this.f17734k.f18148l);
                } else {
                    a(findViewById, 10, this.f17726c, 0);
                }
            } else {
                a(findViewById, 5, ((m) this.v).f18111o, this.f17734k.f18148l);
            }
            b.b(findViewById);
            View findViewById2 = findViewById.findViewById(R.id.click_guide);
            View findViewById3 = findViewById.findViewById(R.id.click_ripple);
            if (findViewById2 != null && findViewById3 != null) {
                b.a(findViewById2, findViewById3, 560);
            }
        }
        View findViewById4 = this.z.findViewById(R.id.layout_click_guide);
        View view = findViewById4 == null ? findViewById : findViewById4;
        if (view != null && (jVar = this.f17728e) != null) {
            a(view, this.f17729f ? jVar.a("layer.below_area_dp") : 0, this.f17729f && this.f17728e.a("layer.below_area_clickable") == 1, this.f17729f ? this.f17728e.a("layer.up_area_dp") : 0, this.f17729f && this.f17728e.a("layer.up_area_clickable") == 1, 10, this.f17734k.f18148l);
        }
        a(9);
        a(this.f17734k.f18141e * 1000);
        return true;
    }

    protected final void u() {
        if (this.z == null) {
            return;
        }
        View findViewById = this.z.findViewById(R.id.layout_click_guide);
        if (findViewById == null) {
            findViewById = this.z.findViewById(R.id.click_guide_container);
        }
        if (findViewById != null) {
            u.a(findViewById);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0022 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0019 A[RETURN, SYNTHETIC] */
    @Override // sg.bigo.ads.ad.interstitial.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected final int v() {
        /*
            r5 = this;
            int r0 = r5.f17724a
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
            int r0 = r5.b()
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
            int r0 = r5.B
            if (r0 != r3) goto L22
            goto L19
        L22:
            r1 = 2
        L23:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: sg.bigo.ads.ad.interstitial.a.v():int");
    }

    @Override // sg.bigo.ads.ad.interstitial.c, sg.bigo.ads.ad.interstitial.e.b
    public void w() {
        if (y()) {
            r();
            u();
        }
    }

    @Override // sg.bigo.ads.ad.interstitial.k, sg.bigo.ads.ad.interstitial.c, sg.bigo.ads.controller.f.b, sg.bigo.ads.api.core.BaseAdActivityImpl
    public void x() {
        super.x();
        this.f17735l.removeCallbacksAndMessages(null);
    }

    protected final boolean y() {
        int i2 = this.f17724a;
        return i2 == 2 || i2 == 6 || i2 == 8 || i2 == 9;
    }

    protected void z() {
        if (this.f17734k.f18146j == 2 && (((m) this.v).o() instanceof sg.bigo.ads.api.core.n)) {
            if (((sg.bigo.ads.api.core.n) ((m) this.v).o()).as() <= DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS) {
                sg.bigo.ads.common.k.a.a(0, 4, "Interstitial Video", "Video duration is less than 5s，can't trigger auto click");
                return;
            }
            sg.bigo.ads.common.utils.n nVar = new sg.bigo.ads.common.utils.n() { // from class: sg.bigo.ads.ad.interstitial.a.4
                @Override // sg.bigo.ads.common.utils.n
                public final void a() {
                    a.this.f17730g = true;
                    sg.bigo.ads.common.k.a.a(0, 4, "Interstitial Video", "auto click after 5s");
                    ((m) a.this.v).f18111o.w();
                }

                @Override // sg.bigo.ads.common.utils.n
                public final void a(long j2) {
                }
            };
            this.u = nVar;
            nVar.c();
        }
    }
}

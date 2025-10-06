package com.bytedance.sdk.openadsdk.core.video.nativevideo;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.os.Message;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c;
import com.bykv.p106vk.openvk.component.video.p107a.p120e.C1917a;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.component.utils.C2535s;
import com.bytedance.sdk.component.utils.HandlerC2540x;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.core.widget.C3044d;
import com.bytedance.sdk.openadsdk.p268k.C3105c;
import com.bytedance.sdk.openadsdk.utils.C3165ad;
import com.bytedance.sdk.openadsdk.utils.C3174i;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* compiled from: NativeVideoDetailLayout.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.video.nativevideo.d */
/* loaded from: classes2.dex */
public class C3030d extends C3031e {

    /* renamed from: G */
    private TextView f12154G;

    /* renamed from: H */
    private ImageView f12155H;

    /* renamed from: I */
    private View f12156I;

    /* renamed from: J */
    private TextView f12157J;

    /* renamed from: K */
    private TextView f12158K;

    /* renamed from: L */
    private TextView f12159L;

    /* renamed from: M */
    private ImageView f12160M;

    /* renamed from: N */
    private View f12161N;

    /* renamed from: O */
    private ImageView f12162O;

    /* renamed from: P */
    private TextView f12163P;

    /* renamed from: Q */
    private View f12164Q;

    /* renamed from: R */
    private SeekBar f12165R;

    /* renamed from: S */
    private TextView f12166S;

    /* renamed from: T */
    private TextView f12167T;

    /* renamed from: U */
    private ImageView f12168U;

    /* renamed from: V */
    private final HandlerC2540x f12169V;

    /* renamed from: W */
    private boolean f12170W;

    /* renamed from: X */
    private boolean f12171X;

    /* renamed from: Y */
    private int f12172Y;

    /* renamed from: Z */
    private int f12173Z;

    /* renamed from: aa */
    private int f12174aa;

    /* renamed from: ab */
    private int f12175ab;

    /* renamed from: ac */
    private int f12176ac;

    /* renamed from: ad */
    private final Rect f12177ad;

    /* renamed from: ae */
    private ColorStateList f12178ae;

    /* renamed from: af */
    private float f12179af;

    /* renamed from: ag */
    private final Rect f12180ag;

    /* renamed from: ah */
    private int f12181ah;

    /* renamed from: ai */
    private final int f12182ai;

    /* renamed from: aj */
    private final int f12183aj;

    /* renamed from: ak */
    private final C3044d f12184ak;

    /* renamed from: al */
    private final View.OnTouchListener f12185al;

    /* renamed from: am */
    private float f12186am;

    /* renamed from: an */
    private ColorStateList f12187an;

    /* renamed from: ao */
    private float f12188ao;

    /* renamed from: ap */
    private final Rect f12189ap;

    /* renamed from: aq */
    private float f12190aq;

    /* renamed from: ar */
    private ColorStateList f12191ar;

    /* renamed from: as */
    private float f12192as;

    /* renamed from: at */
    private final Rect f12193at;

    /* renamed from: au */
    private final Rect f12194au;

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.C3031e, com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1929b
    /* renamed from: a */
    public /* bridge */ /* synthetic */ void mo10631a(AbstractC2944q abstractC2944q, WeakReference weakReference, boolean z) {
        mo17363a(abstractC2944q, (WeakReference<Context>) weakReference, z);
    }

    public C3030d(Context context, ViewGroup viewGroup, boolean z, int i2, AbstractC2944q abstractC2944q, InterfaceC1930c interfaceC1930c, boolean z2) {
        super(context, viewGroup, z, i2, abstractC2944q, interfaceC1930c, z2);
        this.f12169V = new HandlerC2540x(this);
        this.f12170W = false;
        this.f12171X = false;
        this.f12172Y = 0;
        this.f12173Z = 0;
        this.f12174aa = 0;
        this.f12175ab = 0;
        this.f12176ac = 0;
        this.f12177ad = new Rect();
        this.f12180ag = new Rect();
        this.f12181ah = 0;
        this.f12185al = new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.d.7
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 2) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                } else if (actionMasked == 3) {
                    view.getParent().requestDisallowInterceptTouchEvent(false);
                }
                return false;
            }
        };
        this.f12189ap = new Rect();
        this.f12193at = new Rect();
        this.f12194au = new Rect();
        this.f12234x = C2985o.m16723a().getApplicationContext();
        m17397d(z2);
        this.f12211a = viewGroup;
        this.f12229s = z;
        C3044d c3044d = new C3044d(this);
        this.f12184ak = c3044d;
        c3044d.m17490a(this.f12229s);
        DisplayMetrics displayMetrics = this.f12234x.getResources().getDisplayMetrics();
        this.f12182ai = displayMetrics.widthPixels;
        this.f12183aj = displayMetrics.heightPixels;
        this.f12232v = i2;
        this.f12204C = interfaceC1930c;
        this.f12233w = abstractC2944q;
        m17396d(8);
        mo17360a(context, this.f12211a);
        mo17371d();
        m17398l();
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.C3031e
    /* renamed from: a */
    protected void mo17360a(Context context, View view) {
        super.mo17360a(context, view);
        this.f12154G = (TextView) view.findViewById(C3174i.f13137aZ);
        this.f12155H = (ImageView) view.findViewById(C3174i.f13125aN);
        this.f12156I = view.findViewById(C3174i.f13127aP);
        this.f12160M = (ImageView) view.findViewById(C3174i.f13128aQ);
        this.f12157J = (TextView) view.findViewById(C3174i.f13126aO);
        this.f12158K = (TextView) view.findViewById(C3174i.f13129aR);
        this.f12159L = (TextView) view.findViewById(C3174i.f13131aT);
        this.f12161N = view.findViewById(C3174i.f13122aK);
        this.f12162O = (ImageView) view.findViewById(C3174i.f13123aL);
        TextView textView = (TextView) view.findViewById(C3174i.f13124aM);
        this.f12163P = textView;
        textView.setText(C2535s.m13523a(context, "tt_video_retry_des_txt"));
        this.f12165R = (SeekBar) view.findViewById(C3174i.f13134aW);
        this.f12166S = (TextView) view.findViewById(C3174i.f13135aX);
        this.f12167T = (TextView) view.findViewById(C3174i.f13133aV);
        this.f12164Q = view.findViewById(C3174i.f13132aU);
        this.f12168U = (ImageView) view.findViewById(C3174i.f13136aY);
        this.f12217g = view.findViewById(C3174i.f13115aD);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.C3031e
    /* renamed from: d */
    protected void mo17371d() {
        super.mo17371d();
        this.f12184ak.m17489a(this.f12211a);
        C3165ad.m18358a((View) this.f12155H, (this.f12229s || (this.f12232v & 1) == 1) ? 8 : 0);
        this.f12155H.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.d.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (C3030d.this.m17402p()) {
                    C3030d.this.f12236z.mo10625c(C3030d.this, view);
                }
            }
        });
        C3165ad.m18358a((View) this.f12154G, (!this.f12229s || (this.f12232v & 2) == 2) ? 0 : 8);
        this.f12154G.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.d.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (C3030d.this.m17402p()) {
                    C3030d.this.f12236z.mo10626d(C3030d.this, view);
                }
            }
        });
        this.f12160M.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.d.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (C3030d.this.m17402p()) {
                    C3030d.this.f12236z.mo10627e(C3030d.this, view);
                }
            }
        });
        this.f12162O.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.d.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                C3030d.this.m17392b(false, true);
                C3030d.this.mo17375h();
                C3030d.this.mo17374g();
                if (C3030d.this.m17402p()) {
                    C3030d.this.f12236z.mo10628f(C3030d.this, view);
                }
            }
        });
        this.f12168U.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.d.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (C3030d.this.m17402p()) {
                    C3030d.this.f12236z.mo10624b(C3030d.this, view);
                }
            }
        });
        this.f12165R.setThumbOffset(0);
        this.f12165R.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.d.6
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar) {
                if (!C3030d.this.f12170W && C3030d.this.f12234x != null) {
                    seekBar.setThumb(C2535s.m13528c(C2985o.m16723a(), "tt_seek_thumb_normal"));
                }
                if (C3030d.this.m17402p()) {
                    seekBar.setThumbOffset(0);
                    C3030d.this.f12236z.mo10614a(C3030d.this, seekBar.getProgress());
                }
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar) {
                if (!C3030d.this.f12170W && C3030d.this.f12234x != null) {
                    seekBar.setThumb(C2535s.m13528c(C2985o.m16723a(), "tt_seek_thumb_press"));
                }
                if (C3030d.this.m17402p()) {
                    seekBar.setThumbOffset(0);
                    C3030d.this.f12236z.mo10621b(C3030d.this, seekBar.getProgress());
                }
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar, int i2, boolean z) {
                if (C3030d.this.m17402p()) {
                    C3030d.this.f12236z.mo10615a(C3030d.this, i2, z);
                }
            }
        });
        this.f12165R.setOnTouchListener(this.f12185al);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.C3031e
    /* renamed from: e */
    public void mo17372e() {
        this.f12169V.removeMessages(1);
        this.f12169V.sendMessageDelayed(this.f12169V.obtainMessage(1), 2000L);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.C3031e
    /* renamed from: f */
    public void mo17373f() {
        this.f12169V.removeMessages(1);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.C3031e
    /* renamed from: b */
    public void mo17368b(boolean z) {
        int i2 = mo17377j() ? this.f12183aj : this.f12225o;
        int i3 = mo17377j() ? this.f12182ai : this.f12226p;
        if (this.f12228r <= 0 || this.f12227q <= 0 || i2 <= 0) {
            return;
        }
        if (!m17407u() && !mo17377j() && (this.f12232v & 8) != 8) {
            i3 = this.f12234x.getResources().getDimensionPixelSize(C2535s.m13532g(this.f12234x, "tt_video_container_maxheight"));
        }
        int i4 = (int) (this.f12228r * ((i2 * 1.0f) / this.f12227q));
        if (i4 > i3) {
            i2 = (int) (this.f12227q * ((i3 * 1.0f) / this.f12228r));
        } else {
            i3 = i4;
        }
        if (!z && !mo17377j()) {
            i2 = this.f12225o;
            i3 = this.f12226p;
        }
        this.f12212b.mo10703a(i2, i3);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.C3031e
    /* renamed from: a */
    public void mo17364a(String str) {
        TextView textView = this.f12157J;
        if (textView != null) {
            textView.setText(str);
        }
        TextView textView2 = this.f12158K;
        if (textView2 != null) {
            textView2.setText(str);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.C3031e
    /* renamed from: a */
    public void mo17357a(int i2) {
        View view = this.f12164Q;
        if (view == null || view.getVisibility() != 0) {
            this.f12165R.setProgress(i2);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.C3031e
    /* renamed from: a */
    public void mo17359a(long j2, long j3) {
        this.f12166S.setText(C1917a.m10500a(j3));
        this.f12167T.setText(C1917a.m10500a(j2));
        this.f12165R.setProgress(C1917a.m10499a(j2, j3));
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.C3031e
    /* renamed from: g */
    public void mo17374g() {
        C3165ad.m18393f(this.f12214d);
        C3165ad.m18393f(this.f12215e);
        C3165ad.m18391e(this.f12161N);
        if (this.f12216f != null && this.f12233w != null && this.f12233w.mo16236K() != null && this.f12233w.mo16236K().m10563j() != null) {
            C3165ad.m18393f(this.f12216f);
            C3105c.m17819a().m17823a(this.f12233w.mo16236K().m10563j(), this.f12233w.mo16236K().m10545c(), this.f12233w.mo16236K().m10542b(), this.f12216f, this.f12233w);
        }
        if (this.f12213c.getVisibility() == 0) {
            C3165ad.m18358a((View) this.f12213c, 8);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.C3031e, com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1929b
    /* renamed from: a */
    public void mo10629a() {
        mo17365a(false, this.f12229s);
        m17405s();
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.C3031e
    /* renamed from: a */
    public void mo17358a(long j2) {
        this.f12167T.setText(C1917a.m10500a(j2));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.C3031e
    /* renamed from: a */
    public void mo17363a(AbstractC2944q abstractC2944q, WeakReference<Context> weakReference, boolean z) {
        String mo16248W;
        String m13523a;
        if (abstractC2944q == null) {
            return;
        }
        m17386a(this.f12211a, C2985o.m16723a());
        mo17365a(false, this.f12229s);
        C3165ad.m18358a(this.f12218h, 0);
        C3165ad.m18358a((View) this.f12219i, 0);
        C3165ad.m18358a(this.f12220j, 0);
        if (this.f12219i != null && this.f12233w != null && this.f12233w.mo16236K() != null && this.f12233w.mo16236K().m10563j() != null) {
            C3105c.m17819a().m17823a(this.f12233w.mo16236K().m10563j(), this.f12233w.mo16236K().m10545c(), this.f12233w.mo16236K().m10542b(), this.f12219i, this.f12233w);
        }
        if (!TextUtils.isEmpty(abstractC2944q.mo16237L())) {
            mo16248W = abstractC2944q.mo16237L();
        } else if (!TextUtils.isEmpty(abstractC2944q.mo16247V())) {
            mo16248W = abstractC2944q.mo16247V();
        } else {
            mo16248W = !TextUtils.isEmpty(abstractC2944q.mo16248W()) ? abstractC2944q.mo16248W() : "";
        }
        if (this.f12233w != null && this.f12233w.mo16239N() != null && this.f12233w.mo16239N().m16133a() != null) {
            C3165ad.m18358a((View) this.f12221k, 0);
            C3165ad.m18358a((View) this.f12222l, 4);
            if (this.f12221k != null) {
                C3105c.m17819a().m17822a(this.f12233w.mo16239N(), this.f12221k, abstractC2944q);
                this.f12221k.setOnClickListener(this.f12205D);
                this.f12221k.setOnTouchListener(this.f12205D);
            }
        } else if (!TextUtils.isEmpty(mo16248W)) {
            C3165ad.m18358a((View) this.f12221k, 4);
            C3165ad.m18358a((View) this.f12222l, 0);
            if (this.f12222l != null) {
                this.f12222l.setText(mo16248W.substring(0, 1));
                this.f12222l.setOnClickListener(this.f12205D);
                this.f12222l.setOnTouchListener(this.f12205D);
            }
        }
        if (this.f12223m != null && !TextUtils.isEmpty(mo16248W)) {
            this.f12223m.setText(mo16248W);
        }
        C3165ad.m18358a((View) this.f12223m, 0);
        C3165ad.m18358a((View) this.f12224n, 0);
        int mo16238M = abstractC2944q.mo16238M();
        if (mo16238M == 4) {
            m13523a = C2535s.m13523a(this.f12234x, "tt_video_download_apk");
        } else if (mo16238M == 5) {
            m13523a = C2535s.m13523a(this.f12234x, "tt_video_dial_phone");
        } else {
            m13523a = C2535s.m13523a(this.f12234x, "tt_video_mobile_go_detail");
        }
        if (this.f12224n != null) {
            this.f12224n.setText(m13523a);
            this.f12224n.setOnClickListener(this.f12205D);
            this.f12224n.setOnTouchListener(this.f12205D);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.C3031e
    /* renamed from: h */
    public void mo17375h() {
        C3165ad.m18391e(this.f12214d);
        C3165ad.m18391e(this.f12161N);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.C3031e
    /* renamed from: i */
    public void mo17376i() {
        this.f12165R.setProgress(0);
        this.f12165R.setSecondaryProgress(0);
        this.f12166S.setText(C2535s.m13526b(this.f12234x, "tt_00_00"));
        this.f12167T.setText(C2535s.m13526b(this.f12234x, "tt_00_00"));
        m17396d(8);
        if (m17410x()) {
            this.f12212b.setVisibility(8);
        }
        if (this.f12216f != null) {
            this.f12216f.setImageDrawable(null);
        }
        m17396d(8);
        C3165ad.m18358a(this.f12164Q, 8);
        C3165ad.m18358a(this.f12218h, 8);
        C3165ad.m18358a((View) this.f12219i, 8);
        C3165ad.m18358a(this.f12220j, 8);
        C3165ad.m18358a((View) this.f12221k, 8);
        C3165ad.m18358a((View) this.f12222l, 8);
        C3165ad.m18358a((View) this.f12223m, 8);
        if (this.f12235y != null) {
            this.f12235y.m17502a(true);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.C3031e, com.bytedance.sdk.openadsdk.core.widget.C3045e.b
    /* renamed from: j */
    public boolean mo17377j() {
        return this.f12170W;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.C3031e
    /* renamed from: a */
    public void mo17362a(ViewGroup viewGroup) {
        if (viewGroup != null && (this.f12211a.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            this.f12170W = true;
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f12211a.getLayoutParams();
            this.f12173Z = marginLayoutParams.leftMargin;
            this.f12172Y = marginLayoutParams.topMargin;
            this.f12174aa = marginLayoutParams.width;
            this.f12175ab = marginLayoutParams.height;
            marginLayoutParams.width = -1;
            marginLayoutParams.height = -1;
            marginLayoutParams.topMargin = 0;
            marginLayoutParams.leftMargin = 0;
            this.f12211a.setLayoutParams(marginLayoutParams);
            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
            if (layoutParams instanceof RelativeLayout.LayoutParams) {
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
                int[] rules = layoutParams2.getRules();
                this.f12176ac = rules.length > 0 ? rules[3] : 0;
                layoutParams2.addRule(3, 0);
                viewGroup.setLayoutParams(layoutParams2);
            }
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams;
                this.f12177ad.set(marginLayoutParams2.leftMargin, marginLayoutParams2.topMargin, marginLayoutParams2.rightMargin, marginLayoutParams2.bottomMargin);
                C3165ad.m18377b(viewGroup, 0, 0, 0, 0);
            }
            mo17368b(true);
            this.f12168U.setImageDrawable(C2535s.m13528c(this.f12234x, "tt_shrink_video"));
            this.f12165R.setThumb(C2535s.m13528c(this.f12234x, "tt_seek_thumb_fullscreen_selector"));
            this.f12165R.setThumbOffset(0);
            C1917a.m10501a((View) this.f12211a, false);
            m17354e(this.f12170W);
            C3165ad.m18358a(this.f12156I, 8);
            if (!this.f12229s) {
                C3165ad.m18358a((View) this.f12155H, 8);
                C3165ad.m18358a((View) this.f12154G, 8);
            } else if ((this.f12232v & 1) == 1) {
                C3165ad.m18358a((View) this.f12155H, 8);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.C3031e
    /* renamed from: b */
    public void mo17367b(ViewGroup viewGroup) {
        C2528l.m13490e("FullScreen", "Detail exitFullScreen.....");
        if (viewGroup == null || this.f12211a == null || !(this.f12211a.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            return;
        }
        this.f12170W = false;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f12211a.getLayoutParams();
        marginLayoutParams.width = this.f12174aa;
        marginLayoutParams.height = this.f12175ab;
        marginLayoutParams.leftMargin = this.f12173Z;
        marginLayoutParams.topMargin = this.f12172Y;
        this.f12211a.setLayoutParams(marginLayoutParams);
        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
        if (layoutParams instanceof RelativeLayout.LayoutParams) {
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
            layoutParams2.addRule(3, this.f12176ac);
            viewGroup.setLayoutParams(layoutParams2);
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            C3165ad.m18377b(viewGroup, this.f12177ad.left, this.f12177ad.top, this.f12177ad.right, this.f12177ad.bottom);
        }
        mo17368b(true);
        this.f12168U.setImageDrawable(C2535s.m13528c(this.f12234x, "tt_enlarge_video"));
        this.f12165R.setThumb(C2535s.m13528c(this.f12234x, "tt_seek_thumb_normal"));
        this.f12165R.setThumbOffset(0);
        C1917a.m10501a((View) this.f12211a, true);
        m17354e(this.f12170W);
        C3165ad.m18358a(this.f12156I, 8);
        if ((this.f12232v & 2) == 2) {
            C3165ad.m18358a((View) this.f12154G, 0);
        }
    }

    /* renamed from: e */
    private void m17354e(boolean z) {
        if (z) {
            m17355y();
        } else {
            m17356z();
        }
    }

    /* renamed from: y */
    private void m17355y() {
        DisplayMetrics displayMetrics = this.f12234x.getResources().getDisplayMetrics();
        TextView textView = this.f12167T;
        if (textView != null) {
            this.f12186am = textView.getTextSize();
            this.f12167T.setTextSize(2, 14.0f);
            ColorStateList textColors = this.f12167T.getTextColors();
            this.f12187an = textColors;
            if (textColors != null) {
                this.f12167T.setTextColor(C2535s.m13533h(this.f12234x, "tt_ssxinzi15"));
            }
            this.f12188ao = this.f12167T.getAlpha();
            this.f12167T.setAlpha(0.85f);
            this.f12167T.setShadowLayer(0.0f, C3165ad.m18372b(this.f12234x, 0.5f), C3165ad.m18372b(this.f12234x, 0.5f), C2535s.m13533h(this.f12234x, "tt_video_shaoow_color_fullscreen"));
            ViewGroup.LayoutParams layoutParams = this.f12167T.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                this.f12189ap.set(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
                C3165ad.m18377b(this.f12167T, (int) TypedValue.applyDimension(1, 16.0f, displayMetrics), this.f12189ap.top, (int) TypedValue.applyDimension(1, 14.0f, displayMetrics), this.f12189ap.bottom);
            }
        }
        TextView textView2 = this.f12166S;
        if (textView2 != null) {
            this.f12190aq = textView2.getTextSize();
            this.f12166S.setTextSize(2, 14.0f);
            ColorStateList textColors2 = this.f12166S.getTextColors();
            this.f12191ar = textColors2;
            if (textColors2 != null) {
                this.f12166S.setTextColor(C2535s.m13533h(this.f12234x, "tt_ssxinzi15"));
            }
            this.f12192as = this.f12166S.getAlpha();
            this.f12166S.setAlpha(0.85f);
            this.f12166S.setShadowLayer(0.0f, C3165ad.m18372b(this.f12234x, 0.5f), C3165ad.m18372b(this.f12234x, 0.5f), C2535s.m13533h(this.f12234x, "tt_video_shaoow_color_fullscreen"));
            ViewGroup.LayoutParams layoutParams2 = this.f12166S.getLayoutParams();
            if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                this.f12193at.set(marginLayoutParams2.leftMargin, marginLayoutParams2.topMargin, marginLayoutParams2.rightMargin, marginLayoutParams2.bottomMargin);
                C3165ad.m18377b(this.f12166S, (int) TypedValue.applyDimension(1, 14.0f, displayMetrics), this.f12193at.top, this.f12193at.right, this.f12193at.bottom);
            }
        }
        ImageView imageView = this.f12168U;
        if (imageView != null) {
            ViewGroup.LayoutParams layoutParams3 = imageView.getLayoutParams();
            if (layoutParams3 instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams3;
                this.f12194au.set(marginLayoutParams3.leftMargin, marginLayoutParams3.topMargin, marginLayoutParams3.rightMargin, marginLayoutParams3.bottomMargin);
                C3165ad.m18377b(this.f12168U, this.f12194au.left, this.f12194au.top, (int) TypedValue.applyDimension(1, 16.0f, displayMetrics), this.f12194au.bottom);
            }
        }
        ImageView imageView2 = this.f12168U;
        if (imageView2 != null) {
            imageView2.setImageDrawable(C2535s.m13528c(this.f12234x, "tt_shrink_fullscreen"));
        }
        TextView textView3 = this.f12158K;
        if (textView3 != null) {
            ColorStateList textColors3 = textView3.getTextColors();
            this.f12178ae = textColors3;
            if (textColors3 != null) {
                this.f12158K.setTextColor(C2535s.m13533h(this.f12234x, "tt_ssxinzi15"));
            }
            this.f12179af = this.f12158K.getAlpha();
            this.f12158K.setAlpha(0.85f);
            ViewGroup.LayoutParams layoutParams4 = this.f12158K.getLayoutParams();
            if (layoutParams4 instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams4;
                this.f12180ag.set(marginLayoutParams4.leftMargin, marginLayoutParams4.topMargin, marginLayoutParams4.rightMargin, marginLayoutParams4.bottomMargin);
                C3165ad.m18377b(this.f12158K, (int) TypedValue.applyDimension(1, 1.0f, displayMetrics), this.f12193at.top, this.f12193at.right, this.f12193at.bottom);
            }
        }
        View view = this.f12156I;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams5 = view.getLayoutParams();
            this.f12181ah = layoutParams5.height;
            layoutParams5.height = (int) TypedValue.applyDimension(1, 49.0f, displayMetrics);
            this.f12156I.setLayoutParams(layoutParams5);
            this.f12156I.setBackgroundResource(C2535s.m13529d(this.f12234x, "tt_shadow_fullscreen_top"));
        }
        m17392b(false, true);
    }

    /* renamed from: z */
    private void m17356z() {
        TextView textView = this.f12167T;
        if (textView != null) {
            textView.setTextSize(0, this.f12186am);
            ColorStateList colorStateList = this.f12187an;
            if (colorStateList != null) {
                this.f12167T.setTextColor(colorStateList);
            }
            this.f12167T.setAlpha(this.f12188ao);
            this.f12167T.setShadowLayer(C3165ad.m18372b(this.f12234x, 1.0f), 0.0f, 0.0f, C2535s.m13533h(this.f12234x, "tt_video_shadow_color"));
            C3165ad.m18377b(this.f12167T, this.f12189ap.left, this.f12189ap.top, this.f12189ap.right, this.f12189ap.bottom);
        }
        TextView textView2 = this.f12166S;
        if (textView2 != null) {
            textView2.setTextSize(0, this.f12190aq);
            ColorStateList colorStateList2 = this.f12191ar;
            if (colorStateList2 != null) {
                this.f12166S.setTextColor(colorStateList2);
            }
            this.f12166S.setAlpha(this.f12192as);
            this.f12166S.setShadowLayer(C3165ad.m18372b(this.f12234x, 1.0f), 0.0f, 0.0f, C2535s.m13533h(this.f12234x, "tt_video_shadow_color"));
            C3165ad.m18377b(this.f12166S, this.f12193at.left, this.f12193at.top, this.f12193at.right, this.f12193at.bottom);
        }
        ImageView imageView = this.f12168U;
        if (imageView != null) {
            C3165ad.m18377b(imageView, this.f12194au.left, this.f12194au.top, this.f12194au.right, this.f12194au.bottom);
        }
        ImageView imageView2 = this.f12168U;
        if (imageView2 != null) {
            imageView2.setImageDrawable(C2535s.m13528c(this.f12234x, "tt_enlarge_video"));
        }
        TextView textView3 = this.f12158K;
        if (textView3 != null) {
            ColorStateList colorStateList3 = this.f12178ae;
            if (colorStateList3 != null) {
                textView3.setTextColor(colorStateList3);
            }
            this.f12158K.setAlpha(this.f12179af);
            C3165ad.m18377b(this.f12158K, this.f12193at.left, this.f12193at.top, this.f12193at.right, this.f12193at.bottom);
        }
        View view = this.f12156I;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.height = this.f12181ah;
            this.f12156I.setLayoutParams(layoutParams);
            this.f12156I.setBackgroundResource(C2535s.m13529d(this.f12234x, "tt_video_black_desc_gradient"));
        }
        m17392b(false, true);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.C3031e, com.bytedance.sdk.component.utils.HandlerC2540x.a
    /* renamed from: a */
    public void mo10470a(Message message) {
        if (message.what != 1) {
            return;
        }
        mo17378k();
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.C3031e
    /* renamed from: a */
    public void mo17366a(boolean z, boolean z2, boolean z3) {
        C3165ad.m18358a(this.f12164Q, 0);
        if (this.f12170W) {
            C3165ad.m18358a(this.f12156I, 0);
            C3165ad.m18358a((View) this.f12158K, 0);
        } else if (z3) {
            C3165ad.m18358a(this.f12156I, 8);
        }
        C3165ad.m18358a((View) this.f12213c, (!z || this.f12214d.getVisibility() == 0) ? 8 : 0);
        if (!this.f12229s && !this.f12170W) {
            if ((this.f12232v & 1) != 1 && !z3) {
                C3165ad.m18358a((View) this.f12155H, 0);
            }
            C3165ad.m18358a((View) this.f12154G, z3 ? 8 : 0);
        }
        C3165ad.m18358a((View) this.f12166S, 0);
        C3165ad.m18358a((View) this.f12167T, 0);
        C3165ad.m18358a((View) this.f12165R, 0);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.C3031e
    /* renamed from: a */
    public void mo17365a(boolean z, boolean z2) {
        C3165ad.m18358a(this.f12164Q, 8);
        C3165ad.m18358a(this.f12156I, 8);
        C3165ad.m18358a((View) this.f12213c, 8);
        if (!this.f12229s && !this.f12170W) {
            C3165ad.m18358a((View) this.f12155H, 8);
            if ((this.f12232v & 2) != 2) {
                C3165ad.m18358a((View) this.f12154G, 8);
            }
        } else if ((this.f12232v & 1) == 1) {
            C3165ad.m18358a((View) this.f12155H, 8);
        }
        if (z2) {
            C3165ad.m18358a((View) this.f12155H, 8);
            C3165ad.m18358a((View) this.f12154G, 8);
        }
        mo17370c(false);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.C3031e, com.bytedance.sdk.openadsdk.core.widget.C3045e.b
    /* renamed from: k */
    public void mo17378k() {
        mo17365a(true, false);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.C3031e
    /* renamed from: b */
    public boolean mo17369b(int i2) {
        SeekBar seekBar = this.f12165R;
        return seekBar != null && i2 > seekBar.getSecondaryProgress();
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.C3031e
    /* renamed from: c */
    public void mo17370c(boolean z) {
        if (this.f12157J != null) {
            if (this.f12229s) {
                C3165ad.m18358a((View) this.f12157J, 8);
            } else {
                C3165ad.m18358a((View) this.f12157J, z ? 0 : 8);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.C3031e, com.bytedance.sdk.openadsdk.core.widget.C3044d.a
    /* renamed from: a */
    public void mo17361a(View view, boolean z) {
        if (mo17377j()) {
            String format = new SimpleDateFormat("HH:mm", Locale.getDefault()).format(new Date());
            if (this.f12233w != null && !TextUtils.isEmpty(this.f12233w.mo16247V())) {
                mo17364a(this.f12233w.mo16247V());
            }
            this.f12159L.setText(format);
        } else {
            mo17364a("");
            this.f12159L.setText("");
        }
        if (this.f12202A) {
            return;
        }
        mo17370c(this.f12229s && !this.f12170W);
        if (m17402p()) {
            this.f12236z.mo10620a(this, view, true, this.f12214d.getVisibility() != 0);
        }
    }
}

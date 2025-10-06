package com.applovin.exoplayer2.p066ui;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.applovin.exoplayer2.AbstractC0935ba;
import com.applovin.exoplayer2.C0884ab;
import com.applovin.exoplayer2.C0885ac;
import com.applovin.exoplayer2.C0893ak;
import com.applovin.exoplayer2.C0895am;
import com.applovin.exoplayer2.C1253h;
import com.applovin.exoplayer2.C1341j;
import com.applovin.exoplayer2.C1445o;
import com.applovin.exoplayer2.C1450t;
import com.applovin.exoplayer2.InterfaceC0896an;
import com.applovin.exoplayer2.InterfaceC1288i;
import com.applovin.exoplayer2.p040g.C1212a;
import com.applovin.exoplayer2.p048h.C1259ad;
import com.applovin.exoplayer2.p061j.C1349h;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1385ab;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.applovin.exoplayer2.p064m.C1443o;
import com.applovin.exoplayer2.p066ui.InterfaceC1466k;
import com.applovin.sdk.C1872R;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import java.util.Arrays;
import java.util.Formatter;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: com.applovin.exoplayer2.ui.f */
/* loaded from: classes.dex */
public class C1461f extends FrameLayout {

    /* renamed from: U */
    private final AbstractC0935ba.c f5368U;

    /* renamed from: WG */
    private boolean f5369WG;

    /* renamed from: WJ */
    private long[] f5370WJ;

    /* renamed from: WK */
    private boolean[] f5371WK;

    /* renamed from: WL */
    private final b f5372WL;

    /* renamed from: WM */
    private final CopyOnWriteArrayList<d> f5373WM;

    /* renamed from: WN */
    private final View f5374WN;

    /* renamed from: WO */
    private final View f5375WO;

    /* renamed from: WP */
    private final View f5376WP;

    /* renamed from: WQ */
    private final View f5377WQ;

    /* renamed from: WR */
    private final View f5378WR;

    /* renamed from: WS */
    private final View f5379WS;

    /* renamed from: WT */
    private final ImageView f5380WT;

    /* renamed from: WU */
    private final ImageView f5381WU;

    /* renamed from: WV */
    private final View f5382WV;

    /* renamed from: WW */
    private final TextView f5383WW;

    /* renamed from: WX */
    private final TextView f5384WX;

    /* renamed from: WY */
    private final InterfaceC1466k f5385WY;

    /* renamed from: WZ */
    private final Runnable f5386WZ;

    /* renamed from: Wu */
    private final StringBuilder f5387Wu;

    /* renamed from: Wv */
    private final Formatter f5388Wv;

    /* renamed from: XA */
    private long f5389XA;

    /* renamed from: XB */
    private long[] f5390XB;

    /* renamed from: XC */
    private boolean[] f5391XC;

    /* renamed from: XD */
    private long f5392XD;

    /* renamed from: XE */
    private long f5393XE;

    /* renamed from: XF */
    private long f5394XF;

    /* renamed from: Xa */
    private final Runnable f5395Xa;

    /* renamed from: Xb */
    private final Drawable f5396Xb;

    /* renamed from: Xc */
    private final Drawable f5397Xc;

    /* renamed from: Xd */
    private final Drawable f5398Xd;

    /* renamed from: Xe */
    private final String f5399Xe;

    /* renamed from: Xf */
    private final String f5400Xf;

    /* renamed from: Xg */
    private final String f5401Xg;

    /* renamed from: Xh */
    private final Drawable f5402Xh;

    /* renamed from: Xi */
    private final Drawable f5403Xi;

    /* renamed from: Xj */
    private final float f5404Xj;

    /* renamed from: Xk */
    private final float f5405Xk;

    /* renamed from: Xl */
    private final String f5406Xl;

    /* renamed from: Xm */
    private final String f5407Xm;

    /* renamed from: Xn */
    private InterfaceC1288i f5408Xn;

    /* renamed from: Xo */
    private c f5409Xo;

    /* renamed from: Xp */
    private boolean f5410Xp;

    /* renamed from: Xq */
    private boolean f5411Xq;

    /* renamed from: Xr */
    private boolean f5412Xr;

    /* renamed from: Xs */
    private int f5413Xs;

    /* renamed from: Xt */
    private int f5414Xt;

    /* renamed from: Xu */
    private int f5415Xu;

    /* renamed from: Xv */
    private boolean f5416Xv;

    /* renamed from: Xw */
    private boolean f5417Xw;

    /* renamed from: Xx */
    private boolean f5418Xx;

    /* renamed from: Xy */
    private boolean f5419Xy;

    /* renamed from: Xz */
    private boolean f5420Xz;

    /* renamed from: bI */
    private final AbstractC0935ba.a f5421bI;

    /* renamed from: jb */
    private InterfaceC0896an f5422jb;

    /* renamed from: com.applovin.exoplayer2.ui.f$c */
    public interface c {
        /* renamed from: z */
        void m6567z(long j2, long j3);
    }

    /* renamed from: com.applovin.exoplayer2.ui.f$d */
    public interface d {
        /* renamed from: eZ */
        void mo6568eZ(int i2);
    }

    /* renamed from: eY */
    private static boolean m6528eY(int i2) {
        return i2 == 90 || i2 == 89 || i2 == 85 || i2 == 79 || i2 == 126 || i2 == 127 || i2 == 87 || i2 == 88;
    }

    static {
        C1450t.m6476f("goog.exo.ui");
    }

    public C1461f(Context context, AttributeSet attributeSet, int i2, AttributeSet attributeSet2) {
        super(context, attributeSet, i2);
        int i3 = C1872R.layout.applovin_exo_player_control_view;
        this.f5413Xs = 5000;
        this.f5415Xu = 0;
        this.f5414Xt = 200;
        this.f5389XA = C7963C.TIME_UNSET;
        this.f5416Xv = true;
        this.f5417Xw = true;
        this.f5418Xx = true;
        this.f5419Xy = true;
        this.f5420Xz = false;
        if (attributeSet2 != null) {
            TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet2, C1872R.styleable.AppLovinPlayerControlView, i2, 0);
            try {
                this.f5413Xs = obtainStyledAttributes.getInt(C1872R.styleable.AppLovinPlayerControlView_al_show_timeout, this.f5413Xs);
                i3 = obtainStyledAttributes.getResourceId(C1872R.styleable.AppLovinPlayerControlView_al_controller_layout_id, i3);
                this.f5415Xu = m6514a(obtainStyledAttributes, this.f5415Xu);
                this.f5416Xv = obtainStyledAttributes.getBoolean(C1872R.styleable.AppLovinPlayerControlView_al_show_rewind_button, this.f5416Xv);
                this.f5417Xw = obtainStyledAttributes.getBoolean(C1872R.styleable.AppLovinPlayerControlView_al_show_fastforward_button, this.f5417Xw);
                this.f5418Xx = obtainStyledAttributes.getBoolean(C1872R.styleable.AppLovinPlayerControlView_al_show_previous_button, this.f5418Xx);
                this.f5419Xy = obtainStyledAttributes.getBoolean(C1872R.styleable.AppLovinPlayerControlView_al_show_next_button, this.f5419Xy);
                this.f5420Xz = obtainStyledAttributes.getBoolean(C1872R.styleable.AppLovinPlayerControlView_al_show_shuffle_button, this.f5420Xz);
                setTimeBarMinUpdateInterval(obtainStyledAttributes.getInt(C1872R.styleable.AppLovinPlayerControlView_al_time_bar_min_update_interval, this.f5414Xt));
            } finally {
                obtainStyledAttributes.recycle();
            }
        }
        this.f5373WM = new CopyOnWriteArrayList<>();
        this.f5421bI = new AbstractC0935ba.a();
        this.f5368U = new AbstractC0935ba.c();
        StringBuilder sb = new StringBuilder();
        this.f5387Wu = sb;
        this.f5388Wv = new Formatter(sb, Locale.getDefault());
        this.f5370WJ = new long[0];
        this.f5371WK = new boolean[0];
        this.f5390XB = new long[0];
        this.f5391XC = new boolean[0];
        b bVar = new b();
        this.f5372WL = bVar;
        this.f5408Xn = new C1341j();
        this.f5386WZ = new Runnable() { // from class: com.applovin.exoplayer2.ui.f$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                C1461f.this.m6542nB();
            }
        };
        this.f5395Xa = new Runnable() { // from class: com.applovin.exoplayer2.ui.f$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                C1461f.this.m6562nt();
            }
        };
        LayoutInflater.from(context).inflate(i3, this);
        setDescendantFocusability(262144);
        InterfaceC1466k interfaceC1466k = (InterfaceC1466k) findViewById(C1872R.id.al_exo_progress);
        View findViewById = findViewById(C1872R.id.al_exo_progress_placeholder);
        if (interfaceC1466k != null) {
            this.f5385WY = interfaceC1466k;
        } else if (findViewById != null) {
            C1459d c1459d = new C1459d(context, null, 0, attributeSet2);
            c1459d.setId(C1872R.id.al_exo_progress);
            c1459d.setLayoutParams(findViewById.getLayoutParams());
            ViewGroup viewGroup = (ViewGroup) findViewById.getParent();
            int indexOfChild = viewGroup.indexOfChild(findViewById);
            viewGroup.removeView(findViewById);
            viewGroup.addView(c1459d, indexOfChild);
            this.f5385WY = c1459d;
        } else {
            this.f5385WY = null;
        }
        this.f5383WW = (TextView) findViewById(C1872R.id.al_exo_duration);
        this.f5384WX = (TextView) findViewById(C1872R.id.al_exo_position);
        InterfaceC1466k interfaceC1466k2 = this.f5385WY;
        if (interfaceC1466k2 != null) {
            interfaceC1466k2.mo6510a(bVar);
        }
        View findViewById2 = findViewById(C1872R.id.al_exo_play);
        this.f5376WP = findViewById2;
        if (findViewById2 != null) {
            findViewById2.setOnClickListener(bVar);
        }
        View findViewById3 = findViewById(C1872R.id.al_exo_pause);
        this.f5377WQ = findViewById3;
        if (findViewById3 != null) {
            findViewById3.setOnClickListener(bVar);
        }
        View findViewById4 = findViewById(C1872R.id.al_exo_prev);
        this.f5374WN = findViewById4;
        if (findViewById4 != null) {
            findViewById4.setOnClickListener(bVar);
        }
        View findViewById5 = findViewById(C1872R.id.al_exo_next);
        this.f5375WO = findViewById5;
        if (findViewById5 != null) {
            findViewById5.setOnClickListener(bVar);
        }
        View findViewById6 = findViewById(C1872R.id.al_exo_rew);
        this.f5379WS = findViewById6;
        if (findViewById6 != null) {
            findViewById6.setOnClickListener(bVar);
        }
        View findViewById7 = findViewById(C1872R.id.al_exo_ffwd);
        this.f5378WR = findViewById7;
        if (findViewById7 != null) {
            findViewById7.setOnClickListener(bVar);
        }
        ImageView imageView = (ImageView) findViewById(C1872R.id.al_exo_repeat_toggle);
        this.f5380WT = imageView;
        if (imageView != null) {
            imageView.setOnClickListener(bVar);
        }
        ImageView imageView2 = (ImageView) findViewById(C1872R.id.al_exo_shuffle);
        this.f5381WU = imageView2;
        if (imageView2 != null) {
            imageView2.setOnClickListener(bVar);
        }
        View findViewById8 = findViewById(C1872R.id.al_exo_vr);
        this.f5382WV = findViewById8;
        setShowVrButton(false);
        m6518a(false, false, findViewById8);
        Resources resources = context.getResources();
        this.f5404Xj = resources.getInteger(C1872R.integer.al_exo_media_button_opacity_percentage_enabled) / 100.0f;
        this.f5405Xk = resources.getInteger(C1872R.integer.al_exo_media_button_opacity_percentage_disabled) / 100.0f;
        this.f5396Xb = resources.getDrawable(C1872R.drawable.al_exo_controls_repeat_off);
        this.f5397Xc = resources.getDrawable(C1872R.drawable.al_exo_controls_repeat_one);
        this.f5398Xd = resources.getDrawable(C1872R.drawable.al_exo_controls_repeat_all);
        this.f5402Xh = resources.getDrawable(C1872R.drawable.al_exo_controls_shuffle_on);
        this.f5403Xi = resources.getDrawable(C1872R.drawable.al_exo_controls_shuffle_off);
        this.f5399Xe = resources.getString(C1872R.string.al_exo_controls_repeat_off_description);
        this.f5400Xf = resources.getString(C1872R.string.al_exo_controls_repeat_one_description);
        this.f5401Xg = resources.getString(C1872R.string.al_exo_controls_repeat_all_description);
        this.f5406Xl = resources.getString(C1872R.string.al_exo_controls_shuffle_on_description);
        this.f5407Xm = resources.getString(C1872R.string.al_exo_controls_shuffle_off_description);
    }

    public InterfaceC0896an getPlayer() {
        return this.f5422jb;
    }

    public void setPlayer(InterfaceC0896an interfaceC0896an) {
        boolean z = true;
        C1383a.checkState(Looper.myLooper() == Looper.getMainLooper());
        if (interfaceC0896an != null && interfaceC0896an.mo2705az() != Looper.getMainLooper()) {
            z = false;
        }
        C1383a.checkArgument(z);
        InterfaceC0896an interfaceC0896an2 = this.f5422jb;
        if (interfaceC0896an2 == interfaceC0896an) {
            return;
        }
        if (interfaceC0896an2 != null) {
            interfaceC0896an2.mo2709b(this.f5372WL);
        }
        this.f5422jb = interfaceC0896an;
        if (interfaceC0896an != null) {
            interfaceC0896an.mo2677a(this.f5372WL);
        }
        m6547nv();
    }

    public void setShowMultiWindowTimeBar(boolean z) {
        this.f5411Xq = z;
        m6541nA();
    }

    /* renamed from: a */
    public void m6558a(d dVar) {
        C1383a.checkNotNull(dVar);
        this.f5373WM.add(dVar);
    }

    /* renamed from: b */
    public void m6560b(d dVar) {
        this.f5373WM.remove(dVar);
    }

    public void setProgressUpdateListener(c cVar) {
        this.f5409Xo = cVar;
    }

    @Deprecated
    public void setControlDispatcher(InterfaceC1288i interfaceC1288i) {
        if (this.f5408Xn != interfaceC1288i) {
            this.f5408Xn = interfaceC1288i;
            m6549nx();
        }
    }

    public void setShowRewindButton(boolean z) {
        this.f5416Xv = z;
        m6549nx();
    }

    public void setShowFastForwardButton(boolean z) {
        this.f5417Xw = z;
        m6549nx();
    }

    public void setShowPreviousButton(boolean z) {
        this.f5418Xx = z;
        m6549nx();
    }

    public void setShowNextButton(boolean z) {
        this.f5419Xy = z;
        m6549nx();
    }

    public int getShowTimeoutMs() {
        return this.f5413Xs;
    }

    public void setShowTimeoutMs(int i2) {
        this.f5413Xs = i2;
        if (m6561mx()) {
            m6546nu();
        }
    }

    public int getRepeatToggleModes() {
        return this.f5415Xu;
    }

    public void setRepeatToggleModes(int i2) {
        this.f5415Xu = i2;
        InterfaceC0896an interfaceC0896an = this.f5422jb;
        if (interfaceC0896an != null) {
            int mo2683aF = interfaceC0896an.mo2683aF();
            if (i2 == 0 && mo2683aF != 0) {
                this.f5408Xn.mo5143a(this.f5422jb, 0);
            } else if (i2 == 1 && mo2683aF == 2) {
                this.f5408Xn.mo5143a(this.f5422jb, 1);
            } else if (i2 == 2 && mo2683aF == 1) {
                this.f5408Xn.mo5143a(this.f5422jb, 2);
            }
        }
        m6550ny();
    }

    public boolean getShowShuffleButton() {
        return this.f5420Xz;
    }

    public void setShowShuffleButton(boolean z) {
        this.f5420Xz = z;
        m6551nz();
    }

    public boolean getShowVrButton() {
        View view = this.f5382WV;
        return view != null && view.getVisibility() == 0;
    }

    public void setShowVrButton(boolean z) {
        View view = this.f5382WV;
        if (view != null) {
            view.setVisibility(z ? 0 : 8);
        }
    }

    public void setVrButtonListener(View.OnClickListener onClickListener) {
        View view = this.f5382WV;
        if (view != null) {
            view.setOnClickListener(onClickListener);
            m6518a(getShowVrButton(), onClickListener != null, this.f5382WV);
        }
    }

    public void setTimeBarMinUpdateInterval(int i2) {
        this.f5414Xt = C1392ai.m5912k(i2, 16, 1000);
    }

    public void show() {
        if (!m6561mx()) {
            setVisibility(0);
            Iterator<d> it = this.f5373WM.iterator();
            while (it.hasNext()) {
                it.next().mo6568eZ(getVisibility());
            }
            m6547nv();
            m6543nC();
            m6544nD();
        }
        m6546nu();
    }

    /* renamed from: nt */
    public void m6562nt() {
        if (m6561mx()) {
            setVisibility(8);
            Iterator<d> it = this.f5373WM.iterator();
            while (it.hasNext()) {
                it.next().mo6568eZ(getVisibility());
            }
            removeCallbacks(this.f5386WZ);
            removeCallbacks(this.f5395Xa);
            this.f5389XA = C7963C.TIME_UNSET;
        }
    }

    /* renamed from: mx */
    public boolean m6561mx() {
        return getVisibility() == 0;
    }

    /* renamed from: nu */
    private void m6546nu() {
        removeCallbacks(this.f5395Xa);
        if (this.f5413Xs > 0) {
            long uptimeMillis = SystemClock.uptimeMillis();
            int i2 = this.f5413Xs;
            this.f5389XA = uptimeMillis + i2;
            if (this.f5410Xp) {
                postDelayed(this.f5395Xa, i2);
                return;
            }
            return;
        }
        this.f5389XA = C7963C.TIME_UNSET;
    }

    /* renamed from: nv */
    private void m6547nv() {
        m6548nw();
        m6549nx();
        m6550ny();
        m6551nz();
        m6541nA();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: nw */
    public void m6548nw() {
        boolean z;
        boolean z2;
        boolean z3;
        if (m6561mx() && this.f5410Xp) {
            boolean m6545nE = m6545nE();
            View view = this.f5376WP;
            boolean z4 = true;
            if (view != null) {
                z = (m6545nE && view.isFocused()) | false;
                if (C1392ai.acV < 21) {
                    z3 = z;
                } else {
                    z3 = m6545nE && a.m6563g(this.f5376WP);
                }
                z2 = z3 | false;
                this.f5376WP.setVisibility(m6545nE ? 8 : 0);
            } else {
                z = false;
                z2 = false;
            }
            View view2 = this.f5377WQ;
            if (view2 != null) {
                z |= !m6545nE && view2.isFocused();
                if (C1392ai.acV < 21) {
                    z4 = z;
                } else if (m6545nE || !a.m6563g(this.f5377WQ)) {
                    z4 = false;
                }
                z2 |= z4;
                this.f5377WQ.setVisibility(m6545nE ? 0 : 8);
            }
            if (z) {
                m6543nC();
            }
            if (z2) {
                m6544nD();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: nx */
    public void m6549nx() {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        if (m6561mx() && this.f5410Xp) {
            InterfaceC0896an interfaceC0896an = this.f5422jb;
            boolean z5 = false;
            if (interfaceC0896an != null) {
                boolean mo2713n = interfaceC0896an.mo2713n(4);
                boolean mo2713n2 = interfaceC0896an.mo2713n(6);
                z4 = interfaceC0896an.mo2713n(10) && this.f5408Xn.mo5146aj();
                if (interfaceC0896an.mo2713n(11) && this.f5408Xn.mo5147ak()) {
                    z5 = true;
                }
                z2 = interfaceC0896an.mo2713n(8);
                z = z5;
                z5 = mo2713n2;
                z3 = mo2713n;
            } else {
                z = false;
                z2 = false;
                z3 = false;
                z4 = false;
            }
            m6518a(this.f5418Xx, z5, this.f5374WN);
            m6518a(this.f5416Xv, z4, this.f5379WS);
            m6518a(this.f5417Xw, z, this.f5378WR);
            m6518a(this.f5419Xy, z2, this.f5375WO);
            InterfaceC1466k interfaceC1466k = this.f5385WY;
            if (interfaceC1466k != null) {
                interfaceC1466k.setEnabled(z3);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ny */
    public void m6550ny() {
        ImageView imageView;
        if (m6561mx() && this.f5410Xp && (imageView = this.f5380WT) != null) {
            if (this.f5415Xu == 0) {
                m6518a(false, false, (View) imageView);
                return;
            }
            InterfaceC0896an interfaceC0896an = this.f5422jb;
            if (interfaceC0896an == null) {
                m6518a(true, false, (View) imageView);
                this.f5380WT.setImageDrawable(this.f5396Xb);
                this.f5380WT.setContentDescription(this.f5399Xe);
                return;
            }
            m6518a(true, true, (View) imageView);
            int mo2683aF = interfaceC0896an.mo2683aF();
            if (mo2683aF == 0) {
                this.f5380WT.setImageDrawable(this.f5396Xb);
                this.f5380WT.setContentDescription(this.f5399Xe);
            } else if (mo2683aF == 1) {
                this.f5380WT.setImageDrawable(this.f5397Xc);
                this.f5380WT.setContentDescription(this.f5400Xf);
            } else if (mo2683aF == 2) {
                this.f5380WT.setImageDrawable(this.f5398Xd);
                this.f5380WT.setContentDescription(this.f5401Xg);
            }
            this.f5380WT.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: nz */
    public void m6551nz() {
        ImageView imageView;
        String str;
        if (m6561mx() && this.f5410Xp && (imageView = this.f5381WU) != null) {
            InterfaceC0896an interfaceC0896an = this.f5422jb;
            if (!this.f5420Xz) {
                m6518a(false, false, (View) imageView);
                return;
            }
            if (interfaceC0896an == null) {
                m6518a(true, false, (View) imageView);
                this.f5381WU.setImageDrawable(this.f5403Xi);
                this.f5381WU.setContentDescription(this.f5407Xm);
                return;
            }
            m6518a(true, true, (View) imageView);
            this.f5381WU.setImageDrawable(interfaceC0896an.mo2684aG() ? this.f5402Xh : this.f5403Xi);
            ImageView imageView2 = this.f5381WU;
            if (interfaceC0896an.mo2684aG()) {
                str = this.f5406Xl;
            } else {
                str = this.f5407Xm;
            }
            imageView2.setContentDescription(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: nA */
    public void m6541nA() {
        long j2;
        int i2;
        InterfaceC0896an interfaceC0896an = this.f5422jb;
        if (interfaceC0896an == null) {
            return;
        }
        boolean z = true;
        this.f5412Xr = this.f5411Xq && m6519a(interfaceC0896an.mo2701aX(), this.f5368U);
        this.f5392XD = 0L;
        AbstractC0935ba mo2701aX = interfaceC0896an.mo2701aX();
        if (mo2701aX.isEmpty()) {
            j2 = 0;
            i2 = 0;
        } else {
            int mo2689aL = interfaceC0896an.mo2689aL();
            boolean z2 = this.f5412Xr;
            int i3 = z2 ? 0 : mo2689aL;
            int mo2748cP = z2 ? mo2701aX.mo2748cP() - 1 : mo2689aL;
            long j3 = 0;
            i2 = 0;
            while (true) {
                if (i3 > mo2748cP) {
                    break;
                }
                if (i3 == mo2689aL) {
                    this.f5392XD = C1253h.m4879f(j3);
                }
                mo2701aX.m3204a(i3, this.f5368U);
                if (this.f5368U.f2243fH == C7963C.TIME_UNSET) {
                    C1383a.checkState(this.f5412Xr ^ z);
                    break;
                }
                for (int i4 = this.f5368U.f2253iQ; i4 <= this.f5368U.f2254iR; i4++) {
                    mo2701aX.m3203a(i4, this.f5421bI);
                    int m3222dg = this.f5421bI.m3222dg();
                    for (int m3223dh = this.f5421bI.m3223dh(); m3223dh < m3222dg; m3223dh++) {
                        long m3213al = this.f5421bI.m3213al(m3223dh);
                        if (m3213al == Long.MIN_VALUE) {
                            if (this.f5421bI.f2227fH != C7963C.TIME_UNSET) {
                                m3213al = this.f5421bI.f2227fH;
                            }
                        }
                        long m3221df = m3213al + this.f5421bI.m3221df();
                        if (m3221df >= 0) {
                            long[] jArr = this.f5370WJ;
                            if (i2 == jArr.length) {
                                int length = jArr.length == 0 ? 1 : jArr.length * 2;
                                this.f5370WJ = Arrays.copyOf(jArr, length);
                                this.f5371WK = Arrays.copyOf(this.f5371WK, length);
                            }
                            this.f5370WJ[i2] = C1253h.m4879f(j3 + m3221df);
                            this.f5371WK[i2] = this.f5421bI.m3215an(m3223dh);
                            i2++;
                        }
                    }
                }
                j3 += this.f5368U.f2243fH;
                i3++;
                z = true;
            }
            j2 = j3;
        }
        long m4879f = C1253h.m4879f(j2);
        TextView textView = this.f5383WW;
        if (textView != null) {
            textView.setText(C1392ai.m5860a(this.f5387Wu, this.f5388Wv, m4879f));
        }
        InterfaceC1466k interfaceC1466k = this.f5385WY;
        if (interfaceC1466k != null) {
            interfaceC1466k.setDuration(m4879f);
            int length2 = this.f5390XB.length;
            int i5 = i2 + length2;
            long[] jArr2 = this.f5370WJ;
            if (i5 > jArr2.length) {
                this.f5370WJ = Arrays.copyOf(jArr2, i5);
                this.f5371WK = Arrays.copyOf(this.f5371WK, i5);
            }
            System.arraycopy(this.f5390XB, 0, this.f5370WJ, i2, length2);
            System.arraycopy(this.f5391XC, 0, this.f5371WK, i2, length2);
            this.f5385WY.mo6511a(this.f5370WJ, this.f5371WK, i5);
        }
        m6542nB();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: nB */
    public void m6542nB() {
        long j2;
        long j3;
        if (m6561mx() && this.f5410Xp) {
            InterfaceC0896an interfaceC0896an = this.f5422jb;
            if (interfaceC0896an != null) {
                j2 = this.f5392XD + interfaceC0896an.mo2696aS();
                j3 = this.f5392XD + interfaceC0896an.mo2697aT();
            } else {
                j2 = 0;
                j3 = 0;
            }
            boolean z = j2 != this.f5393XE;
            boolean z2 = j3 != this.f5394XF;
            this.f5393XE = j2;
            this.f5394XF = j3;
            TextView textView = this.f5384WX;
            if (textView != null && !this.f5369WG && z) {
                textView.setText(C1392ai.m5860a(this.f5387Wu, this.f5388Wv, j2));
            }
            InterfaceC1466k interfaceC1466k = this.f5385WY;
            if (interfaceC1466k != null) {
                interfaceC1466k.setPosition(j2);
                this.f5385WY.setBufferedPosition(j3);
            }
            c cVar = this.f5409Xo;
            if (cVar != null && (z || z2)) {
                cVar.m6567z(j2, j3);
            }
            removeCallbacks(this.f5386WZ);
            int mo2679aB = interfaceC0896an == null ? 1 : interfaceC0896an.mo2679aB();
            if (interfaceC0896an == null || !interfaceC0896an.mo2715v()) {
                if (mo2679aB == 4 || mo2679aB == 1) {
                    return;
                }
                postDelayed(this.f5386WZ, 1000L);
                return;
            }
            InterfaceC1466k interfaceC1466k2 = this.f5385WY;
            long min = Math.min(interfaceC1466k2 != null ? interfaceC1466k2.getPreferredUpdateDelay() : 1000L, 1000 - (j2 % 1000));
            float f2 = interfaceC0896an.mo2703av().f1802gD;
            postDelayed(this.f5386WZ, C1392ai.m5879b(f2 > 0.0f ? (long) (min / f2) : 1000L, this.f5414Xt, 1000L));
        }
    }

    /* renamed from: nC */
    private void m6543nC() {
        View view;
        View view2;
        boolean m6545nE = m6545nE();
        if (!m6545nE && (view2 = this.f5376WP) != null) {
            view2.requestFocus();
        } else {
            if (!m6545nE || (view = this.f5377WQ) == null) {
                return;
            }
            view.requestFocus();
        }
    }

    /* renamed from: nD */
    private void m6544nD() {
        View view;
        View view2;
        boolean m6545nE = m6545nE();
        if (!m6545nE && (view2 = this.f5376WP) != null) {
            view2.sendAccessibilityEvent(8);
        } else {
            if (!m6545nE || (view = this.f5377WQ) == null) {
                return;
            }
            view.sendAccessibilityEvent(8);
        }
    }

    /* renamed from: a */
    private void m6518a(boolean z, boolean z2, View view) {
        if (view == null) {
            return;
        }
        view.setEnabled(z2);
        view.setAlpha(z2 ? this.f5404Xj : this.f5405Xk);
        view.setVisibility(z ? 0 : 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m6521b(InterfaceC0896an interfaceC0896an, long j2) {
        int mo2689aL;
        AbstractC0935ba mo2701aX = interfaceC0896an.mo2701aX();
        if (this.f5412Xr && !mo2701aX.isEmpty()) {
            int mo2748cP = mo2701aX.mo2748cP();
            mo2689aL = 0;
            while (true) {
                long m3232dl = mo2701aX.m3204a(mo2689aL, this.f5368U).m3232dl();
                if (j2 < m3232dl) {
                    break;
                }
                if (mo2689aL == mo2748cP - 1) {
                    j2 = m3232dl;
                    break;
                } else {
                    j2 -= m3232dl;
                    mo2689aL++;
                }
            }
        } else {
            mo2689aL = interfaceC0896an.mo2689aL();
        }
        m6524b(interfaceC0896an, mo2689aL, j2);
        m6542nB();
    }

    /* renamed from: b */
    private boolean m6524b(InterfaceC0896an interfaceC0896an, int i2, long j2) {
        return this.f5408Xn.mo5144a(interfaceC0896an, i2, j2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f5410Xp = true;
        long j2 = this.f5389XA;
        if (j2 != C7963C.TIME_UNSET) {
            long uptimeMillis = j2 - SystemClock.uptimeMillis();
            if (uptimeMillis <= 0) {
                m6562nt();
            } else {
                postDelayed(this.f5395Xa, uptimeMillis);
            }
        } else if (m6561mx()) {
            m6546nu();
        }
        m6547nv();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f5410Xp = false;
        removeCallbacks(this.f5386WZ);
        removeCallbacks(this.f5395Xa);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            removeCallbacks(this.f5395Xa);
        } else if (motionEvent.getAction() == 1) {
            m6546nu();
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return m6559a(keyEvent) || super.dispatchKeyEvent(keyEvent);
    }

    /* renamed from: a */
    public boolean m6559a(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        InterfaceC0896an interfaceC0896an = this.f5422jb;
        if (interfaceC0896an == null || !m6528eY(keyCode)) {
            return false;
        }
        if (keyEvent.getAction() != 0) {
            return true;
        }
        if (keyCode == 90) {
            if (interfaceC0896an.mo2679aB() == 4) {
                return true;
            }
            this.f5408Xn.mo5152e(interfaceC0896an);
            return true;
        }
        if (keyCode == 89) {
            this.f5408Xn.mo5151d(interfaceC0896an);
            return true;
        }
        if (keyEvent.getRepeatCount() != 0) {
            return true;
        }
        if (keyCode == 79 || keyCode == 85) {
            m6532h(interfaceC0896an);
            return true;
        }
        if (keyCode == 87) {
            this.f5408Xn.mo5150c(interfaceC0896an);
            return true;
        }
        if (keyCode == 88) {
            this.f5408Xn.mo5148b(interfaceC0896an);
            return true;
        }
        if (keyCode == 126) {
            m6534i(interfaceC0896an);
            return true;
        }
        if (keyCode != 127) {
            return true;
        }
        m6536j(interfaceC0896an);
        return true;
    }

    /* renamed from: nE */
    private boolean m6545nE() {
        InterfaceC0896an interfaceC0896an = this.f5422jb;
        return (interfaceC0896an == null || interfaceC0896an.mo2679aB() == 4 || this.f5422jb.mo2679aB() == 1 || !this.f5422jb.mo2682aE()) ? false : true;
    }

    /* renamed from: h */
    private void m6532h(InterfaceC0896an interfaceC0896an) {
        int mo2679aB = interfaceC0896an.mo2679aB();
        if (mo2679aB == 1 || mo2679aB == 4 || !interfaceC0896an.mo2682aE()) {
            m6534i(interfaceC0896an);
        } else {
            m6536j(interfaceC0896an);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public void m6534i(InterfaceC0896an interfaceC0896an) {
        int mo2679aB = interfaceC0896an.mo2679aB();
        if (mo2679aB == 1) {
            this.f5408Xn.mo5142a(interfaceC0896an);
        } else if (mo2679aB == 4) {
            m6524b(interfaceC0896an, interfaceC0896an.mo2689aL(), C7963C.TIME_UNSET);
        }
        this.f5408Xn.mo5145a(interfaceC0896an, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public void m6536j(InterfaceC0896an interfaceC0896an) {
        this.f5408Xn.mo5145a(interfaceC0896an, false);
    }

    /* renamed from: a */
    private static boolean m6519a(AbstractC0935ba abstractC0935ba, AbstractC0935ba.c cVar) {
        if (abstractC0935ba.mo2748cP() > 100) {
            return false;
        }
        int mo2748cP = abstractC0935ba.mo2748cP();
        for (int i2 = 0; i2 < mo2748cP; i2++) {
            if (abstractC0935ba.m3204a(i2, cVar).f2243fH == C7963C.TIME_UNSET) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    private static int m6514a(TypedArray typedArray, int i2) {
        return typedArray.getInt(C1872R.styleable.AppLovinPlayerControlView_al_repeat_toggle_modes, i2);
    }

    /* renamed from: com.applovin.exoplayer2.ui.f$b */
    private final class b implements View.OnClickListener, InterfaceC0896an.d, InterfaceC1466k.a {
        @Override // com.applovin.exoplayer2.InterfaceC0896an.d, com.applovin.exoplayer2.p023b.InterfaceC0916g
        /* renamed from: A */
        public /* synthetic */ void mo2293A(boolean z) {
            InterfaceC0896an.d.CC.$default$A(this, z);
        }

        @Override // com.applovin.exoplayer2.InterfaceC0896an.d, com.applovin.exoplayer2.InterfaceC0896an.b
        /* renamed from: Z */
        public /* synthetic */ void mo2294Z(int i2) {
            InterfaceC0896an.d.CC.$default$Z(this, i2);
        }

        @Override // com.applovin.exoplayer2.InterfaceC0896an.d, com.applovin.exoplayer2.InterfaceC0896an.b
        /* renamed from: a */
        public /* synthetic */ void mo2305a(C0884ab c0884ab, int i2) {
            InterfaceC0896an.d.CC.$default$a(this, c0884ab, i2);
        }

        @Override // com.applovin.exoplayer2.InterfaceC0896an.d, com.applovin.exoplayer2.InterfaceC0896an.b
        /* renamed from: a */
        public /* synthetic */ void mo2306a(C0885ac c0885ac) {
            InterfaceC0896an.d.CC.$default$a(this, c0885ac);
        }

        @Override // com.applovin.exoplayer2.InterfaceC0896an.d, com.applovin.exoplayer2.InterfaceC0896an.b
        /* renamed from: a */
        public /* synthetic */ void mo2307a(C0893ak c0893ak) {
            InterfaceC0896an.d.CC.$default$a(this, c0893ak);
        }

        @Override // com.applovin.exoplayer2.InterfaceC0896an.d, com.applovin.exoplayer2.InterfaceC0896an.b
        /* renamed from: a */
        public /* synthetic */ void mo2308a(InterfaceC0896an.e eVar, InterfaceC0896an.e eVar2, int i2) {
            InterfaceC0896an.d.CC.$default$a(this, eVar, eVar2, i2);
        }

        @Override // com.applovin.exoplayer2.InterfaceC0896an.d
        /* renamed from: a */
        public /* synthetic */ void mo2312a(C1212a c1212a) {
            InterfaceC0896an.d.CC.$default$a(this, c1212a);
        }

        @Override // com.applovin.exoplayer2.InterfaceC0896an.d, com.applovin.exoplayer2.InterfaceC0896an.b
        /* renamed from: a */
        public /* synthetic */ void mo2313a(C1259ad c1259ad, C1349h c1349h) {
            InterfaceC0896an.d.CC.$default$a(this, c1259ad, c1349h);
        }

        @Override // com.applovin.exoplayer2.InterfaceC0896an.d, com.applovin.exoplayer2.p064m.InterfaceC1442n
        /* renamed from: a */
        public /* synthetic */ void mo2314a(C1443o c1443o) {
            InterfaceC0896an.d.CC.$default$a(this, c1443o);
        }

        @Override // com.applovin.exoplayer2.InterfaceC0896an.d
        /* renamed from: a */
        public /* synthetic */ void mo2315a(C1445o c1445o) {
            InterfaceC0896an.d.CC.$default$a(this, c1445o);
        }

        @Override // com.applovin.exoplayer2.InterfaceC0896an.d, com.applovin.exoplayer2.InterfaceC0896an.b
        /* renamed from: aa */
        public /* synthetic */ void mo2321aa(int i2) {
            InterfaceC0896an.d.CC.$default$aa(this, i2);
        }

        @Override // com.applovin.exoplayer2.InterfaceC0896an.d, com.applovin.exoplayer2.InterfaceC0896an.b
        /* renamed from: ab */
        public /* synthetic */ void mo2322ab(int i2) {
            InterfaceC0896an.d.CC.$default$ab(this, i2);
        }

        @Override // com.applovin.exoplayer2.InterfaceC0896an.b
        /* renamed from: ac */
        public /* synthetic */ void mo2323ac(int i2) {
            InterfaceC0896an.b.CC.$default$ac(this, i2);
        }

        @Override // com.applovin.exoplayer2.InterfaceC0896an.d, com.applovin.exoplayer2.InterfaceC0896an.b
        /* renamed from: b */
        public /* synthetic */ void mo2328b(C0893ak c0893ak) {
            InterfaceC0896an.d.CC.$default$b(this, c0893ak);
        }

        @Override // com.applovin.exoplayer2.InterfaceC0896an.d, com.applovin.exoplayer2.InterfaceC0896an.b
        /* renamed from: b */
        public /* synthetic */ void mo2329b(C0895am c0895am) {
            InterfaceC0896an.d.CC.$default$b(this, c0895am);
        }

        @Override // com.applovin.exoplayer2.InterfaceC0896an.d, com.applovin.exoplayer2.InterfaceC0896an.b
        /* renamed from: b */
        public /* synthetic */ void mo2330b(AbstractC0935ba abstractC0935ba, int i2) {
            InterfaceC0896an.d.CC.$default$b(this, abstractC0935ba, i2);
        }

        @Override // com.applovin.exoplayer2.InterfaceC0896an.b
        /* renamed from: cD */
        public /* synthetic */ void mo2340cD() {
            InterfaceC0896an.b.CC.$default$cD(this);
        }

        @Override // com.applovin.exoplayer2.InterfaceC0896an.d
        /* renamed from: cE */
        public /* synthetic */ void mo2341cE() {
            InterfaceC0896an.d.CC.$default$cE(this);
        }

        @Override // com.applovin.exoplayer2.InterfaceC0896an.d, com.applovin.exoplayer2.InterfaceC0896an.b
        /* renamed from: d */
        public /* synthetic */ void mo2343d(InterfaceC0896an.a aVar) {
            InterfaceC0896an.d.CC.$default$d(this, aVar);
        }

        @Override // com.applovin.exoplayer2.InterfaceC0896an.b
        /* renamed from: d */
        public /* synthetic */ void mo2345d(boolean z, int i2) {
            InterfaceC0896an.b.CC.$default$d(this, z, i2);
        }

        @Override // com.applovin.exoplayer2.InterfaceC0896an.d
        /* renamed from: e */
        public /* synthetic */ void mo2348e(int i2, boolean z) {
            InterfaceC0896an.d.CC.$default$e(this, i2, z);
        }

        @Override // com.applovin.exoplayer2.InterfaceC0896an.d
        /* renamed from: e */
        public /* synthetic */ void mo2349e(List list) {
            InterfaceC0896an.d.CC.$default$e(this, list);
        }

        @Override // com.applovin.exoplayer2.InterfaceC0896an.d, com.applovin.exoplayer2.InterfaceC0896an.b
        /* renamed from: e */
        public /* synthetic */ void mo2350e(boolean z, int i2) {
            InterfaceC0896an.d.CC.$default$e(this, z, i2);
        }

        @Override // com.applovin.exoplayer2.InterfaceC0896an.d
        /* renamed from: f */
        public /* synthetic */ void mo2351f(int i2, int i3) {
            InterfaceC0896an.d.CC.$default$f(this, i2, i3);
        }

        @Override // com.applovin.exoplayer2.InterfaceC0896an.d
        /* renamed from: g */
        public /* synthetic */ void mo2352g(float f2) {
            InterfaceC0896an.d.CC.$default$g(this, f2);
        }

        @Override // com.applovin.exoplayer2.InterfaceC0896an.d, com.applovin.exoplayer2.InterfaceC0896an.b
        /* renamed from: w */
        public /* synthetic */ void mo2356w(boolean z) {
            InterfaceC0896an.d.CC.$default$w(this, z);
        }

        @Override // com.applovin.exoplayer2.InterfaceC0896an.b
        /* renamed from: x */
        public /* synthetic */ void mo2357x(boolean z) {
            InterfaceC0896an.b.CC.$default$x(this, z);
        }

        @Override // com.applovin.exoplayer2.InterfaceC0896an.d, com.applovin.exoplayer2.InterfaceC0896an.b
        /* renamed from: y */
        public /* synthetic */ void mo2359y(boolean z) {
            InterfaceC0896an.d.CC.$default$y(this, z);
        }

        @Override // com.applovin.exoplayer2.InterfaceC0896an.d, com.applovin.exoplayer2.InterfaceC0896an.b
        /* renamed from: z */
        public /* synthetic */ void mo2361z(boolean z) {
            InterfaceC0896an.d.CC.$default$z(this, z);
        }

        private b() {
        }

        @Override // com.applovin.exoplayer2.InterfaceC0896an.d, com.applovin.exoplayer2.InterfaceC0896an.b
        /* renamed from: a */
        public void mo2310a(InterfaceC0896an interfaceC0896an, InterfaceC0896an.c cVar) {
            if (cVar.m2728b(4, 5)) {
                C1461f.this.m6548nw();
            }
            if (cVar.m2728b(4, 5, 7)) {
                C1461f.this.m6542nB();
            }
            if (cVar.m2727X(8)) {
                C1461f.this.m6550ny();
            }
            if (cVar.m2727X(9)) {
                C1461f.this.m6551nz();
            }
            if (cVar.m2728b(8, 9, 11, 0, 13)) {
                C1461f.this.m6549nx();
            }
            if (cVar.m2728b(11, 0)) {
                C1461f.this.m6541nA();
            }
        }

        @Override // com.applovin.exoplayer2.p066ui.InterfaceC1466k.a
        /* renamed from: a */
        public void mo6564a(InterfaceC1466k interfaceC1466k, long j2) {
            C1461f.this.f5369WG = true;
            if (C1461f.this.f5384WX != null) {
                C1461f.this.f5384WX.setText(C1392ai.m5860a(C1461f.this.f5387Wu, C1461f.this.f5388Wv, j2));
            }
        }

        @Override // com.applovin.exoplayer2.p066ui.InterfaceC1466k.a
        /* renamed from: b */
        public void mo6566b(InterfaceC1466k interfaceC1466k, long j2) {
            if (C1461f.this.f5384WX != null) {
                C1461f.this.f5384WX.setText(C1392ai.m5860a(C1461f.this.f5387Wu, C1461f.this.f5388Wv, j2));
            }
        }

        @Override // com.applovin.exoplayer2.p066ui.InterfaceC1466k.a
        /* renamed from: a */
        public void mo6565a(InterfaceC1466k interfaceC1466k, long j2, boolean z) {
            C1461f.this.f5369WG = false;
            if (z || C1461f.this.f5422jb == null) {
                return;
            }
            C1461f c1461f = C1461f.this;
            c1461f.m6521b(c1461f.f5422jb, j2);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            InterfaceC0896an interfaceC0896an = C1461f.this.f5422jb;
            if (interfaceC0896an == null) {
                return;
            }
            if (C1461f.this.f5375WO == view) {
                C1461f.this.f5408Xn.mo5150c(interfaceC0896an);
                return;
            }
            if (C1461f.this.f5374WN == view) {
                C1461f.this.f5408Xn.mo5148b(interfaceC0896an);
                return;
            }
            if (C1461f.this.f5378WR != view) {
                if (C1461f.this.f5379WS == view) {
                    C1461f.this.f5408Xn.mo5151d(interfaceC0896an);
                    return;
                }
                if (C1461f.this.f5376WP == view) {
                    C1461f.this.m6534i(interfaceC0896an);
                    return;
                }
                if (C1461f.this.f5377WQ == view) {
                    C1461f.this.m6536j(interfaceC0896an);
                    return;
                } else {
                    if (C1461f.this.f5380WT != view) {
                        if (C1461f.this.f5381WU == view) {
                            C1461f.this.f5408Xn.mo5149b(interfaceC0896an, !interfaceC0896an.mo2684aG());
                            return;
                        }
                        return;
                    }
                    C1461f.this.f5408Xn.mo5143a(interfaceC0896an, C1385ab.m5798L(interfaceC0896an.mo2683aF(), C1461f.this.f5415Xu));
                    return;
                }
            }
            if (interfaceC0896an.mo2679aB() != 4) {
                C1461f.this.f5408Xn.mo5152e(interfaceC0896an);
            }
        }
    }

    /* renamed from: com.applovin.exoplayer2.ui.f$a */
    private static final class a {
        /* renamed from: g */
        public static boolean m6563g(View view) {
            return view.isAccessibilityFocused();
        }
    }
}

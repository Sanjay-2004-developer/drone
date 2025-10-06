package com.applovin.exoplayer2.ui;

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
import com.applovin.exoplayer2.ab;
import com.applovin.exoplayer2.ac;
import com.applovin.exoplayer2.ak;
import com.applovin.exoplayer2.am;
import com.applovin.exoplayer2.an;
import com.applovin.exoplayer2.ba;
import com.applovin.exoplayer2.h.ad;
import com.applovin.exoplayer2.l.ai;
import com.applovin.exoplayer2.m.o;
import com.applovin.exoplayer2.t;
import com.applovin.exoplayer2.ui.k;
import com.applovin.sdk.R;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.Arrays;
import java.util.Formatter;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public class f extends FrameLayout {
    private final ba.c U;
    private boolean WG;
    private long[] WJ;
    private boolean[] WK;
    private final b WL;
    private final CopyOnWriteArrayList<d> WM;
    private final View WN;
    private final View WO;
    private final View WP;
    private final View WQ;
    private final View WR;
    private final View WS;
    private final ImageView WT;
    private final ImageView WU;
    private final View WV;
    private final TextView WW;
    private final TextView WX;
    private final k WY;
    private final Runnable WZ;
    private final StringBuilder Wu;
    private final Formatter Wv;
    private long XA;
    private long[] XB;
    private boolean[] XC;
    private long XD;
    private long XE;
    private long XF;
    private final Runnable Xa;
    private final Drawable Xb;
    private final Drawable Xc;
    private final Drawable Xd;
    private final String Xe;
    private final String Xf;
    private final String Xg;
    private final Drawable Xh;
    private final Drawable Xi;
    private final float Xj;
    private final float Xk;
    private final String Xl;
    private final String Xm;
    private com.applovin.exoplayer2.i Xn;
    private c Xo;
    private boolean Xp;
    private boolean Xq;
    private boolean Xr;
    private int Xs;
    private int Xt;
    private int Xu;
    private boolean Xv;
    private boolean Xw;
    private boolean Xx;
    private boolean Xy;
    private boolean Xz;
    private final ba.a bI;
    private an jb;

    public interface c {
        void z(long j2, long j3);
    }

    public interface d {
        void eZ(int i2);
    }

    private static boolean eY(int i2) {
        return i2 == 90 || i2 == 89 || i2 == 85 || i2 == 79 || i2 == 126 || i2 == 127 || i2 == 87 || i2 == 88;
    }

    static {
        t.f("goog.exo.ui");
    }

    public f(Context context, AttributeSet attributeSet, int i2, AttributeSet attributeSet2) {
        super(context, attributeSet, i2);
        int i3 = R.layout.applovin_exo_player_control_view;
        this.Xs = 5000;
        this.Xu = 0;
        this.Xt = 200;
        this.XA = C.TIME_UNSET;
        this.Xv = true;
        this.Xw = true;
        this.Xx = true;
        this.Xy = true;
        this.Xz = false;
        if (attributeSet2 != null) {
            TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet2, R.styleable.AppLovinPlayerControlView, i2, 0);
            try {
                this.Xs = obtainStyledAttributes.getInt(R.styleable.AppLovinPlayerControlView_al_show_timeout, this.Xs);
                i3 = obtainStyledAttributes.getResourceId(R.styleable.AppLovinPlayerControlView_al_controller_layout_id, i3);
                this.Xu = a(obtainStyledAttributes, this.Xu);
                this.Xv = obtainStyledAttributes.getBoolean(R.styleable.AppLovinPlayerControlView_al_show_rewind_button, this.Xv);
                this.Xw = obtainStyledAttributes.getBoolean(R.styleable.AppLovinPlayerControlView_al_show_fastforward_button, this.Xw);
                this.Xx = obtainStyledAttributes.getBoolean(R.styleable.AppLovinPlayerControlView_al_show_previous_button, this.Xx);
                this.Xy = obtainStyledAttributes.getBoolean(R.styleable.AppLovinPlayerControlView_al_show_next_button, this.Xy);
                this.Xz = obtainStyledAttributes.getBoolean(R.styleable.AppLovinPlayerControlView_al_show_shuffle_button, this.Xz);
                setTimeBarMinUpdateInterval(obtainStyledAttributes.getInt(R.styleable.AppLovinPlayerControlView_al_time_bar_min_update_interval, this.Xt));
            } finally {
                obtainStyledAttributes.recycle();
            }
        }
        this.WM = new CopyOnWriteArrayList<>();
        this.bI = new ba.a();
        this.U = new ba.c();
        StringBuilder sb = new StringBuilder();
        this.Wu = sb;
        this.Wv = new Formatter(sb, Locale.getDefault());
        this.WJ = new long[0];
        this.WK = new boolean[0];
        this.XB = new long[0];
        this.XC = new boolean[0];
        b bVar = new b();
        this.WL = bVar;
        this.Xn = new com.applovin.exoplayer2.j();
        this.WZ = new Runnable() { // from class: com.applovin.exoplayer2.ui.f$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                f.this.nB();
            }
        };
        this.Xa = new Runnable() { // from class: com.applovin.exoplayer2.ui.f$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                f.this.nt();
            }
        };
        LayoutInflater.from(context).inflate(i3, this);
        setDescendantFocusability(262144);
        k kVar = (k) findViewById(R.id.al_exo_progress);
        View findViewById = findViewById(R.id.al_exo_progress_placeholder);
        if (kVar != null) {
            this.WY = kVar;
        } else if (findViewById != null) {
            com.applovin.exoplayer2.ui.d dVar = new com.applovin.exoplayer2.ui.d(context, null, 0, attributeSet2);
            dVar.setId(R.id.al_exo_progress);
            dVar.setLayoutParams(findViewById.getLayoutParams());
            ViewGroup viewGroup = (ViewGroup) findViewById.getParent();
            int indexOfChild = viewGroup.indexOfChild(findViewById);
            viewGroup.removeView(findViewById);
            viewGroup.addView(dVar, indexOfChild);
            this.WY = dVar;
        } else {
            this.WY = null;
        }
        this.WW = (TextView) findViewById(R.id.al_exo_duration);
        this.WX = (TextView) findViewById(R.id.al_exo_position);
        k kVar2 = this.WY;
        if (kVar2 != null) {
            kVar2.a(bVar);
        }
        View findViewById2 = findViewById(R.id.al_exo_play);
        this.WP = findViewById2;
        if (findViewById2 != null) {
            findViewById2.setOnClickListener(bVar);
        }
        View findViewById3 = findViewById(R.id.al_exo_pause);
        this.WQ = findViewById3;
        if (findViewById3 != null) {
            findViewById3.setOnClickListener(bVar);
        }
        View findViewById4 = findViewById(R.id.al_exo_prev);
        this.WN = findViewById4;
        if (findViewById4 != null) {
            findViewById4.setOnClickListener(bVar);
        }
        View findViewById5 = findViewById(R.id.al_exo_next);
        this.WO = findViewById5;
        if (findViewById5 != null) {
            findViewById5.setOnClickListener(bVar);
        }
        View findViewById6 = findViewById(R.id.al_exo_rew);
        this.WS = findViewById6;
        if (findViewById6 != null) {
            findViewById6.setOnClickListener(bVar);
        }
        View findViewById7 = findViewById(R.id.al_exo_ffwd);
        this.WR = findViewById7;
        if (findViewById7 != null) {
            findViewById7.setOnClickListener(bVar);
        }
        ImageView imageView = (ImageView) findViewById(R.id.al_exo_repeat_toggle);
        this.WT = imageView;
        if (imageView != null) {
            imageView.setOnClickListener(bVar);
        }
        ImageView imageView2 = (ImageView) findViewById(R.id.al_exo_shuffle);
        this.WU = imageView2;
        if (imageView2 != null) {
            imageView2.setOnClickListener(bVar);
        }
        View findViewById8 = findViewById(R.id.al_exo_vr);
        this.WV = findViewById8;
        setShowVrButton(false);
        a(false, false, findViewById8);
        Resources resources = context.getResources();
        this.Xj = resources.getInteger(R.integer.al_exo_media_button_opacity_percentage_enabled) / 100.0f;
        this.Xk = resources.getInteger(R.integer.al_exo_media_button_opacity_percentage_disabled) / 100.0f;
        this.Xb = resources.getDrawable(R.drawable.al_exo_controls_repeat_off);
        this.Xc = resources.getDrawable(R.drawable.al_exo_controls_repeat_one);
        this.Xd = resources.getDrawable(R.drawable.al_exo_controls_repeat_all);
        this.Xh = resources.getDrawable(R.drawable.al_exo_controls_shuffle_on);
        this.Xi = resources.getDrawable(R.drawable.al_exo_controls_shuffle_off);
        this.Xe = resources.getString(R.string.al_exo_controls_repeat_off_description);
        this.Xf = resources.getString(R.string.al_exo_controls_repeat_one_description);
        this.Xg = resources.getString(R.string.al_exo_controls_repeat_all_description);
        this.Xl = resources.getString(R.string.al_exo_controls_shuffle_on_description);
        this.Xm = resources.getString(R.string.al_exo_controls_shuffle_off_description);
    }

    public an getPlayer() {
        return this.jb;
    }

    public void setPlayer(an anVar) {
        boolean z = true;
        com.applovin.exoplayer2.l.a.checkState(Looper.myLooper() == Looper.getMainLooper());
        if (anVar != null && anVar.az() != Looper.getMainLooper()) {
            z = false;
        }
        com.applovin.exoplayer2.l.a.checkArgument(z);
        an anVar2 = this.jb;
        if (anVar2 == anVar) {
            return;
        }
        if (anVar2 != null) {
            anVar2.b(this.WL);
        }
        this.jb = anVar;
        if (anVar != null) {
            anVar.a(this.WL);
        }
        nv();
    }

    public void setShowMultiWindowTimeBar(boolean z) {
        this.Xq = z;
        nA();
    }

    public void a(d dVar) {
        com.applovin.exoplayer2.l.a.checkNotNull(dVar);
        this.WM.add(dVar);
    }

    public void b(d dVar) {
        this.WM.remove(dVar);
    }

    public void setProgressUpdateListener(c cVar) {
        this.Xo = cVar;
    }

    @Deprecated
    public void setControlDispatcher(com.applovin.exoplayer2.i iVar) {
        if (this.Xn != iVar) {
            this.Xn = iVar;
            nx();
        }
    }

    public void setShowRewindButton(boolean z) {
        this.Xv = z;
        nx();
    }

    public void setShowFastForwardButton(boolean z) {
        this.Xw = z;
        nx();
    }

    public void setShowPreviousButton(boolean z) {
        this.Xx = z;
        nx();
    }

    public void setShowNextButton(boolean z) {
        this.Xy = z;
        nx();
    }

    public int getShowTimeoutMs() {
        return this.Xs;
    }

    public void setShowTimeoutMs(int i2) {
        this.Xs = i2;
        if (mx()) {
            nu();
        }
    }

    public int getRepeatToggleModes() {
        return this.Xu;
    }

    public void setRepeatToggleModes(int i2) {
        this.Xu = i2;
        an anVar = this.jb;
        if (anVar != null) {
            int aF = anVar.aF();
            if (i2 == 0 && aF != 0) {
                this.Xn.a(this.jb, 0);
            } else if (i2 == 1 && aF == 2) {
                this.Xn.a(this.jb, 1);
            } else if (i2 == 2 && aF == 1) {
                this.Xn.a(this.jb, 2);
            }
        }
        ny();
    }

    public boolean getShowShuffleButton() {
        return this.Xz;
    }

    public void setShowShuffleButton(boolean z) {
        this.Xz = z;
        nz();
    }

    public boolean getShowVrButton() {
        View view = this.WV;
        return view != null && view.getVisibility() == 0;
    }

    public void setShowVrButton(boolean z) {
        View view = this.WV;
        if (view != null) {
            view.setVisibility(z ? 0 : 8);
        }
    }

    public void setVrButtonListener(View.OnClickListener onClickListener) {
        View view = this.WV;
        if (view != null) {
            view.setOnClickListener(onClickListener);
            a(getShowVrButton(), onClickListener != null, this.WV);
        }
    }

    public void setTimeBarMinUpdateInterval(int i2) {
        this.Xt = ai.k(i2, 16, 1000);
    }

    public void show() {
        if (!mx()) {
            setVisibility(0);
            Iterator<d> it = this.WM.iterator();
            while (it.hasNext()) {
                it.next().eZ(getVisibility());
            }
            nv();
            nC();
            nD();
        }
        nu();
    }

    public void nt() {
        if (mx()) {
            setVisibility(8);
            Iterator<d> it = this.WM.iterator();
            while (it.hasNext()) {
                it.next().eZ(getVisibility());
            }
            removeCallbacks(this.WZ);
            removeCallbacks(this.Xa);
            this.XA = C.TIME_UNSET;
        }
    }

    public boolean mx() {
        return getVisibility() == 0;
    }

    private void nu() {
        removeCallbacks(this.Xa);
        if (this.Xs > 0) {
            long uptimeMillis = SystemClock.uptimeMillis();
            int i2 = this.Xs;
            this.XA = uptimeMillis + i2;
            if (this.Xp) {
                postDelayed(this.Xa, i2);
                return;
            }
            return;
        }
        this.XA = C.TIME_UNSET;
    }

    private void nv() {
        nw();
        nx();
        ny();
        nz();
        nA();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void nw() {
        boolean z;
        boolean z2;
        boolean z3;
        if (mx() && this.Xp) {
            boolean nE = nE();
            View view = this.WP;
            boolean z4 = true;
            if (view != null) {
                z = (nE && view.isFocused()) | false;
                if (ai.acV < 21) {
                    z3 = z;
                } else {
                    z3 = nE && a.g(this.WP);
                }
                z2 = z3 | false;
                this.WP.setVisibility(nE ? 8 : 0);
            } else {
                z = false;
                z2 = false;
            }
            View view2 = this.WQ;
            if (view2 != null) {
                z |= !nE && view2.isFocused();
                if (ai.acV < 21) {
                    z4 = z;
                } else if (nE || !a.g(this.WQ)) {
                    z4 = false;
                }
                z2 |= z4;
                this.WQ.setVisibility(nE ? 0 : 8);
            }
            if (z) {
                nC();
            }
            if (z2) {
                nD();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void nx() {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        if (mx() && this.Xp) {
            an anVar = this.jb;
            boolean z5 = false;
            if (anVar != null) {
                boolean n2 = anVar.n(4);
                boolean n3 = anVar.n(6);
                z4 = anVar.n(10) && this.Xn.aj();
                if (anVar.n(11) && this.Xn.ak()) {
                    z5 = true;
                }
                z2 = anVar.n(8);
                z = z5;
                z5 = n3;
                z3 = n2;
            } else {
                z = false;
                z2 = false;
                z3 = false;
                z4 = false;
            }
            a(this.Xx, z5, this.WN);
            a(this.Xv, z4, this.WS);
            a(this.Xw, z, this.WR);
            a(this.Xy, z2, this.WO);
            k kVar = this.WY;
            if (kVar != null) {
                kVar.setEnabled(z3);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ny() {
        ImageView imageView;
        if (mx() && this.Xp && (imageView = this.WT) != null) {
            if (this.Xu == 0) {
                a(false, false, (View) imageView);
                return;
            }
            an anVar = this.jb;
            if (anVar == null) {
                a(true, false, (View) imageView);
                this.WT.setImageDrawable(this.Xb);
                this.WT.setContentDescription(this.Xe);
                return;
            }
            a(true, true, (View) imageView);
            int aF = anVar.aF();
            if (aF == 0) {
                this.WT.setImageDrawable(this.Xb);
                this.WT.setContentDescription(this.Xe);
            } else if (aF == 1) {
                this.WT.setImageDrawable(this.Xc);
                this.WT.setContentDescription(this.Xf);
            } else if (aF == 2) {
                this.WT.setImageDrawable(this.Xd);
                this.WT.setContentDescription(this.Xg);
            }
            this.WT.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void nz() {
        ImageView imageView;
        String str;
        if (mx() && this.Xp && (imageView = this.WU) != null) {
            an anVar = this.jb;
            if (!this.Xz) {
                a(false, false, (View) imageView);
                return;
            }
            if (anVar == null) {
                a(true, false, (View) imageView);
                this.WU.setImageDrawable(this.Xi);
                this.WU.setContentDescription(this.Xm);
                return;
            }
            a(true, true, (View) imageView);
            this.WU.setImageDrawable(anVar.aG() ? this.Xh : this.Xi);
            ImageView imageView2 = this.WU;
            if (anVar.aG()) {
                str = this.Xl;
            } else {
                str = this.Xm;
            }
            imageView2.setContentDescription(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void nA() {
        long j2;
        int i2;
        an anVar = this.jb;
        if (anVar == null) {
            return;
        }
        boolean z = true;
        this.Xr = this.Xq && a(anVar.aX(), this.U);
        this.XD = 0L;
        ba aX = anVar.aX();
        if (aX.isEmpty()) {
            j2 = 0;
            i2 = 0;
        } else {
            int aL = anVar.aL();
            boolean z2 = this.Xr;
            int i3 = z2 ? 0 : aL;
            int cP = z2 ? aX.cP() - 1 : aL;
            long j3 = 0;
            i2 = 0;
            while (true) {
                if (i3 > cP) {
                    break;
                }
                if (i3 == aL) {
                    this.XD = com.applovin.exoplayer2.h.f(j3);
                }
                aX.a(i3, this.U);
                if (this.U.fH == C.TIME_UNSET) {
                    com.applovin.exoplayer2.l.a.checkState(this.Xr ^ z);
                    break;
                }
                for (int i4 = this.U.iQ; i4 <= this.U.iR; i4++) {
                    aX.a(i4, this.bI);
                    int dg = this.bI.dg();
                    for (int dh = this.bI.dh(); dh < dg; dh++) {
                        long al = this.bI.al(dh);
                        if (al == Long.MIN_VALUE) {
                            if (this.bI.fH != C.TIME_UNSET) {
                                al = this.bI.fH;
                            }
                        }
                        long df = al + this.bI.df();
                        if (df >= 0) {
                            long[] jArr = this.WJ;
                            if (i2 == jArr.length) {
                                int length = jArr.length == 0 ? 1 : jArr.length * 2;
                                this.WJ = Arrays.copyOf(jArr, length);
                                this.WK = Arrays.copyOf(this.WK, length);
                            }
                            this.WJ[i2] = com.applovin.exoplayer2.h.f(j3 + df);
                            this.WK[i2] = this.bI.an(dh);
                            i2++;
                        }
                    }
                }
                j3 += this.U.fH;
                i3++;
                z = true;
            }
            j2 = j3;
        }
        long f2 = com.applovin.exoplayer2.h.f(j2);
        TextView textView = this.WW;
        if (textView != null) {
            textView.setText(ai.a(this.Wu, this.Wv, f2));
        }
        k kVar = this.WY;
        if (kVar != null) {
            kVar.setDuration(f2);
            int length2 = this.XB.length;
            int i5 = i2 + length2;
            long[] jArr2 = this.WJ;
            if (i5 > jArr2.length) {
                this.WJ = Arrays.copyOf(jArr2, i5);
                this.WK = Arrays.copyOf(this.WK, i5);
            }
            System.arraycopy(this.XB, 0, this.WJ, i2, length2);
            System.arraycopy(this.XC, 0, this.WK, i2, length2);
            this.WY.a(this.WJ, this.WK, i5);
        }
        nB();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void nB() {
        long j2;
        long j3;
        if (mx() && this.Xp) {
            an anVar = this.jb;
            if (anVar != null) {
                j2 = this.XD + anVar.aS();
                j3 = this.XD + anVar.aT();
            } else {
                j2 = 0;
                j3 = 0;
            }
            boolean z = j2 != this.XE;
            boolean z2 = j3 != this.XF;
            this.XE = j2;
            this.XF = j3;
            TextView textView = this.WX;
            if (textView != null && !this.WG && z) {
                textView.setText(ai.a(this.Wu, this.Wv, j2));
            }
            k kVar = this.WY;
            if (kVar != null) {
                kVar.setPosition(j2);
                this.WY.setBufferedPosition(j3);
            }
            c cVar = this.Xo;
            if (cVar != null && (z || z2)) {
                cVar.z(j2, j3);
            }
            removeCallbacks(this.WZ);
            int aB = anVar == null ? 1 : anVar.aB();
            if (anVar == null || !anVar.v()) {
                if (aB == 4 || aB == 1) {
                    return;
                }
                postDelayed(this.WZ, 1000L);
                return;
            }
            k kVar2 = this.WY;
            long min = Math.min(kVar2 != null ? kVar2.getPreferredUpdateDelay() : 1000L, 1000 - (j2 % 1000));
            float f2 = anVar.av().gD;
            postDelayed(this.WZ, ai.b(f2 > 0.0f ? (long) (min / f2) : 1000L, this.Xt, 1000L));
        }
    }

    private void nC() {
        View view;
        View view2;
        boolean nE = nE();
        if (!nE && (view2 = this.WP) != null) {
            view2.requestFocus();
        } else {
            if (!nE || (view = this.WQ) == null) {
                return;
            }
            view.requestFocus();
        }
    }

    private void nD() {
        View view;
        View view2;
        boolean nE = nE();
        if (!nE && (view2 = this.WP) != null) {
            view2.sendAccessibilityEvent(8);
        } else {
            if (!nE || (view = this.WQ) == null) {
                return;
            }
            view.sendAccessibilityEvent(8);
        }
    }

    private void a(boolean z, boolean z2, View view) {
        if (view == null) {
            return;
        }
        view.setEnabled(z2);
        view.setAlpha(z2 ? this.Xj : this.Xk);
        view.setVisibility(z ? 0 : 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(an anVar, long j2) {
        int aL;
        ba aX = anVar.aX();
        if (this.Xr && !aX.isEmpty()) {
            int cP = aX.cP();
            aL = 0;
            while (true) {
                long dl = aX.a(aL, this.U).dl();
                if (j2 < dl) {
                    break;
                }
                if (aL == cP - 1) {
                    j2 = dl;
                    break;
                } else {
                    j2 -= dl;
                    aL++;
                }
            }
        } else {
            aL = anVar.aL();
        }
        b(anVar, aL, j2);
        nB();
    }

    private boolean b(an anVar, int i2, long j2) {
        return this.Xn.a(anVar, i2, j2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.Xp = true;
        long j2 = this.XA;
        if (j2 != C.TIME_UNSET) {
            long uptimeMillis = j2 - SystemClock.uptimeMillis();
            if (uptimeMillis <= 0) {
                nt();
            } else {
                postDelayed(this.Xa, uptimeMillis);
            }
        } else if (mx()) {
            nu();
        }
        nv();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.Xp = false;
        removeCallbacks(this.WZ);
        removeCallbacks(this.Xa);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            removeCallbacks(this.Xa);
        } else if (motionEvent.getAction() == 1) {
            nu();
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return a(keyEvent) || super.dispatchKeyEvent(keyEvent);
    }

    public boolean a(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        an anVar = this.jb;
        if (anVar == null || !eY(keyCode)) {
            return false;
        }
        if (keyEvent.getAction() != 0) {
            return true;
        }
        if (keyCode == 90) {
            if (anVar.aB() == 4) {
                return true;
            }
            this.Xn.e(anVar);
            return true;
        }
        if (keyCode == 89) {
            this.Xn.d(anVar);
            return true;
        }
        if (keyEvent.getRepeatCount() != 0) {
            return true;
        }
        if (keyCode == 79 || keyCode == 85) {
            h(anVar);
            return true;
        }
        if (keyCode == 87) {
            this.Xn.c(anVar);
            return true;
        }
        if (keyCode == 88) {
            this.Xn.b(anVar);
            return true;
        }
        if (keyCode == 126) {
            i(anVar);
            return true;
        }
        if (keyCode != 127) {
            return true;
        }
        j(anVar);
        return true;
    }

    private boolean nE() {
        an anVar = this.jb;
        return (anVar == null || anVar.aB() == 4 || this.jb.aB() == 1 || !this.jb.aE()) ? false : true;
    }

    private void h(an anVar) {
        int aB = anVar.aB();
        if (aB == 1 || aB == 4 || !anVar.aE()) {
            i(anVar);
        } else {
            j(anVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i(an anVar) {
        int aB = anVar.aB();
        if (aB == 1) {
            this.Xn.a(anVar);
        } else if (aB == 4) {
            b(anVar, anVar.aL(), C.TIME_UNSET);
        }
        this.Xn.a(anVar, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(an anVar) {
        this.Xn.a(anVar, false);
    }

    private static boolean a(ba baVar, ba.c cVar) {
        if (baVar.cP() > 100) {
            return false;
        }
        int cP = baVar.cP();
        for (int i2 = 0; i2 < cP; i2++) {
            if (baVar.a(i2, cVar).fH == C.TIME_UNSET) {
                return false;
            }
        }
        return true;
    }

    private static int a(TypedArray typedArray, int i2) {
        return typedArray.getInt(R.styleable.AppLovinPlayerControlView_al_repeat_toggle_modes, i2);
    }

    private final class b implements View.OnClickListener, an.d, k.a {
        @Override // com.applovin.exoplayer2.an.d, com.applovin.exoplayer2.b.g
        public /* synthetic */ void A(boolean z) {
            an.d.CC.$default$A(this, z);
        }

        @Override // com.applovin.exoplayer2.an.d, com.applovin.exoplayer2.an.b
        public /* synthetic */ void Z(int i2) {
            an.d.CC.$default$Z(this, i2);
        }

        @Override // com.applovin.exoplayer2.an.d, com.applovin.exoplayer2.an.b
        public /* synthetic */ void a(ab abVar, int i2) {
            an.d.CC.$default$a(this, abVar, i2);
        }

        @Override // com.applovin.exoplayer2.an.d, com.applovin.exoplayer2.an.b
        public /* synthetic */ void a(ac acVar) {
            an.d.CC.$default$a(this, acVar);
        }

        @Override // com.applovin.exoplayer2.an.d, com.applovin.exoplayer2.an.b
        public /* synthetic */ void a(ak akVar) {
            an.d.CC.$default$a(this, akVar);
        }

        @Override // com.applovin.exoplayer2.an.d, com.applovin.exoplayer2.an.b
        public /* synthetic */ void a(an.e eVar, an.e eVar2, int i2) {
            an.d.CC.$default$a(this, eVar, eVar2, i2);
        }

        @Override // com.applovin.exoplayer2.an.d
        public /* synthetic */ void a(com.applovin.exoplayer2.g.a aVar) {
            an.d.CC.$default$a(this, aVar);
        }

        @Override // com.applovin.exoplayer2.an.d, com.applovin.exoplayer2.an.b
        public /* synthetic */ void a(ad adVar, com.applovin.exoplayer2.j.h hVar) {
            an.d.CC.$default$a(this, adVar, hVar);
        }

        @Override // com.applovin.exoplayer2.an.d, com.applovin.exoplayer2.m.n
        public /* synthetic */ void a(o oVar) {
            an.d.CC.$default$a(this, oVar);
        }

        @Override // com.applovin.exoplayer2.an.d
        public /* synthetic */ void a(com.applovin.exoplayer2.o oVar) {
            an.d.CC.$default$a(this, oVar);
        }

        @Override // com.applovin.exoplayer2.an.d, com.applovin.exoplayer2.an.b
        public /* synthetic */ void aa(int i2) {
            an.d.CC.$default$aa(this, i2);
        }

        @Override // com.applovin.exoplayer2.an.d, com.applovin.exoplayer2.an.b
        public /* synthetic */ void ab(int i2) {
            an.d.CC.$default$ab(this, i2);
        }

        @Override // com.applovin.exoplayer2.an.b
        public /* synthetic */ void ac(int i2) {
            an.b.CC.$default$ac(this, i2);
        }

        @Override // com.applovin.exoplayer2.an.d, com.applovin.exoplayer2.an.b
        public /* synthetic */ void b(ak akVar) {
            an.d.CC.$default$b(this, akVar);
        }

        @Override // com.applovin.exoplayer2.an.d, com.applovin.exoplayer2.an.b
        public /* synthetic */ void b(am amVar) {
            an.d.CC.$default$b(this, amVar);
        }

        @Override // com.applovin.exoplayer2.an.d, com.applovin.exoplayer2.an.b
        public /* synthetic */ void b(ba baVar, int i2) {
            an.d.CC.$default$b(this, baVar, i2);
        }

        @Override // com.applovin.exoplayer2.an.b
        public /* synthetic */ void cD() {
            an.b.CC.$default$cD(this);
        }

        @Override // com.applovin.exoplayer2.an.d
        public /* synthetic */ void cE() {
            an.d.CC.$default$cE(this);
        }

        @Override // com.applovin.exoplayer2.an.d, com.applovin.exoplayer2.an.b
        public /* synthetic */ void d(an.a aVar) {
            an.d.CC.$default$d(this, aVar);
        }

        @Override // com.applovin.exoplayer2.an.b
        public /* synthetic */ void d(boolean z, int i2) {
            an.b.CC.$default$d(this, z, i2);
        }

        @Override // com.applovin.exoplayer2.an.d
        public /* synthetic */ void e(int i2, boolean z) {
            an.d.CC.$default$e(this, i2, z);
        }

        @Override // com.applovin.exoplayer2.an.d
        public /* synthetic */ void e(List list) {
            an.d.CC.$default$e(this, list);
        }

        @Override // com.applovin.exoplayer2.an.d, com.applovin.exoplayer2.an.b
        public /* synthetic */ void e(boolean z, int i2) {
            an.d.CC.$default$e(this, z, i2);
        }

        @Override // com.applovin.exoplayer2.an.d
        public /* synthetic */ void f(int i2, int i3) {
            an.d.CC.$default$f(this, i2, i3);
        }

        @Override // com.applovin.exoplayer2.an.d
        public /* synthetic */ void g(float f2) {
            an.d.CC.$default$g(this, f2);
        }

        @Override // com.applovin.exoplayer2.an.d, com.applovin.exoplayer2.an.b
        public /* synthetic */ void w(boolean z) {
            an.d.CC.$default$w(this, z);
        }

        @Override // com.applovin.exoplayer2.an.b
        public /* synthetic */ void x(boolean z) {
            an.b.CC.$default$x(this, z);
        }

        @Override // com.applovin.exoplayer2.an.d, com.applovin.exoplayer2.an.b
        public /* synthetic */ void y(boolean z) {
            an.d.CC.$default$y(this, z);
        }

        @Override // com.applovin.exoplayer2.an.d, com.applovin.exoplayer2.an.b
        public /* synthetic */ void z(boolean z) {
            an.d.CC.$default$z(this, z);
        }

        private b() {
        }

        @Override // com.applovin.exoplayer2.an.d, com.applovin.exoplayer2.an.b
        public void a(an anVar, an.c cVar) {
            if (cVar.b(4, 5)) {
                f.this.nw();
            }
            if (cVar.b(4, 5, 7)) {
                f.this.nB();
            }
            if (cVar.X(8)) {
                f.this.ny();
            }
            if (cVar.X(9)) {
                f.this.nz();
            }
            if (cVar.b(8, 9, 11, 0, 13)) {
                f.this.nx();
            }
            if (cVar.b(11, 0)) {
                f.this.nA();
            }
        }

        @Override // com.applovin.exoplayer2.ui.k.a
        public void a(k kVar, long j2) {
            f.this.WG = true;
            if (f.this.WX != null) {
                f.this.WX.setText(ai.a(f.this.Wu, f.this.Wv, j2));
            }
        }

        @Override // com.applovin.exoplayer2.ui.k.a
        public void b(k kVar, long j2) {
            if (f.this.WX != null) {
                f.this.WX.setText(ai.a(f.this.Wu, f.this.Wv, j2));
            }
        }

        @Override // com.applovin.exoplayer2.ui.k.a
        public void a(k kVar, long j2, boolean z) {
            f.this.WG = false;
            if (z || f.this.jb == null) {
                return;
            }
            f fVar = f.this;
            fVar.b(fVar.jb, j2);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            an anVar = f.this.jb;
            if (anVar == null) {
                return;
            }
            if (f.this.WO == view) {
                f.this.Xn.c(anVar);
                return;
            }
            if (f.this.WN == view) {
                f.this.Xn.b(anVar);
                return;
            }
            if (f.this.WR != view) {
                if (f.this.WS == view) {
                    f.this.Xn.d(anVar);
                    return;
                }
                if (f.this.WP == view) {
                    f.this.i(anVar);
                    return;
                }
                if (f.this.WQ == view) {
                    f.this.j(anVar);
                    return;
                } else {
                    if (f.this.WT != view) {
                        if (f.this.WU == view) {
                            f.this.Xn.b(anVar, !anVar.aG());
                            return;
                        }
                        return;
                    }
                    f.this.Xn.a(anVar, com.applovin.exoplayer2.l.ab.L(anVar.aF(), f.this.Xu));
                    return;
                }
            }
            if (anVar.aB() != 4) {
                f.this.Xn.e(anVar);
            }
        }
    }

    private static final class a {
        public static boolean g(View view) {
            return view.isAccessibilityFocused();
        }
    }
}

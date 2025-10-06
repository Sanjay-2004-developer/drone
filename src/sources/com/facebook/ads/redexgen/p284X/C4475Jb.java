package com.facebook.ads.redexgen.p284X;

import android.R;
import android.animation.ObjectAnimator;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ScaleDrawable;
import android.view.animation.LinearInterpolator;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import androidx.core.view.GravityCompat;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.Jb */
/* loaded from: assets/audience_network.dex */
public final class C4475Jb extends RelativeLayout implements InterfaceC4853Pk {
    public static byte[] A08;
    public static final int A09;
    public int A00;
    public ObjectAnimator A01;
    public ProgressBar A02;
    public AbstractC38228a A03;
    public AbstractC38228a A04;
    public AbstractC38228a A05;
    public AbstractC38228a A06;
    public C4964RX A07;

    public static String A01(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A08, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] - i4) - 20);
        }
        return new String(copyOfRange);
    }

    public static void A03() {
        A08 = new byte[]{-71, -69, -72, -80, -69, -82, -68, -68};
    }

    static {
        A03();
        A09 = (int) (C4553Ku.A02 * 6.0f);
    }

    public C4475Jb(C5371YA c5371ya) {
        this(c5371ya, A09, -12549889, 0);
    }

    public C4475Jb(C5371YA c5371ya, int i2, int i3, int i4) {
        super(c5371ya);
        this.A00 = -1;
        this.A06 = new AbstractC4630M9() { // from class: com.facebook.ads.redexgen.X.4y
            public static String[] A01 = {"5cZwmFwOCvoIimHKJKs7c8Wrfuwl5", "kR6Rx7ETQGlVhfpD5OxJcFg21Ovz094i", "oaAjYFLN3m9AYmyloxlSIBJp6ETHW3KF", "dCQrNLE74jmKWuOaqJJ4Sbhiwuuv5ad", "onBgfHhqxGhqxLvpU2wfKqg3mDsyExyq", "SCROov7hAW1gh5oss5LLtyUv0yBfa", "SAPoZVZ00ZwZwmL71sxtzrpJli3hIy2X", "TEn6j3AzMnGgqeyMrOghHZKrMbMLSMuC"};

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.p284X.AbstractC38228a
            /* renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void A03(C373271 c373271) {
                C4964RX c4964rx;
                c4964rx = C4475Jb.this.A07;
                if (c4964rx != null) {
                    C4475Jb c4475Jb = C4475Jb.this;
                    String[] strArr = A01;
                    if (strArr[2].charAt(14) == strArr[4].charAt(14)) {
                        throw new RuntimeException();
                    }
                    A01[1] = "B8raFzKF2tgWcMrESvgtBPeFcOBIsHL1";
                    c4475Jb.A07(true);
                }
            }
        };
        this.A04 = new AbstractC4651MU() { // from class: com.facebook.ads.redexgen.X.4q
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.p284X.AbstractC38228a
            /* renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void A03(C373372 c373372) {
                C4475Jb.this.A02();
            }
        };
        this.A05 = new AbstractC4639MI() { // from class: com.facebook.ads.redexgen.X.4e
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.p284X.AbstractC38228a
            /* renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void A03(C4640MJ c4640mj) {
                C4964RX c4964rx;
                c4964rx = C4475Jb.this.A07;
                if (c4964rx != null) {
                    C4475Jb.this.A07(true);
                }
            }
        };
        this.A03 = new AbstractC4782Ob() { // from class: com.facebook.ads.redexgen.X.4b
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.p284X.AbstractC38228a
            /* renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void A03(C373575 c373575) {
                C4964RX c4964rx;
                c4964rx = C4475Jb.this.A07;
                if (c4964rx != null) {
                    C4475Jb.this.A05();
                }
            }
        };
        this.A02 = new ProgressBar(c5371ya, null, R.attr.progressBarStyleHorizontal);
        A06(i3, i4);
        this.A02.setMax(10000);
        addView(this.A02, new RelativeLayout.LayoutParams(-1, i2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A02() {
        ObjectAnimator objectAnimator = this.A01;
        if (objectAnimator != null) {
            objectAnimator.cancel();
            this.A01.setTarget(null);
            this.A01 = null;
            this.A02.clearAnimation();
        }
    }

    public final void A05() {
        A02();
        ObjectAnimator ofInt = ObjectAnimator.ofInt(this.A02, A01(0, 8, 53), 0, 0);
        this.A01 = ofInt;
        ofInt.setDuration(0L);
        this.A01.setInterpolator(new LinearInterpolator());
        this.A01.start();
        this.A00 = -1;
    }

    public final void A06(int i2, int i3) {
        ColorDrawable colorDrawable = new ColorDrawable(i3);
        ColorDrawable colorDrawable2 = new ColorDrawable(i3);
        Drawable secProgressDr = new ScaleDrawable(new ColorDrawable(i2), GravityCompat.START, 1.0f, -1.0f);
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{colorDrawable, colorDrawable2, secProgressDr});
        layerDrawable.setId(0, R.id.background);
        layerDrawable.setId(1, R.id.secondaryProgress);
        layerDrawable.setId(2, R.id.progress);
        this.A02.setProgressDrawable(layerDrawable);
    }

    public final void A07(boolean z) {
        if (this.A07 == null) {
            return;
        }
        A02();
        int currentPositionInMillis = this.A07.getCurrentPositionInMillis();
        int duration = this.A07.getDuration();
        int i2 = duration > 0 ? (currentPositionInMillis * 10000) / duration : 0;
        int i3 = this.A00;
        if (i3 >= i2 || duration <= currentPositionInMillis) {
            return;
        }
        if (z) {
            ObjectAnimator ofInt = ObjectAnimator.ofInt(this.A02, A01(0, 8, 53), i3, i2);
            this.A01 = ofInt;
            int position = Math.min(250, duration - currentPositionInMillis);
            ofInt.setDuration(position);
            this.A01.setInterpolator(new LinearInterpolator());
            this.A01.start();
        } else {
            this.A02.setProgress(i2);
        }
        this.A00 = i2;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4853Pk
    public final void A9D(C4964RX c4964rx) {
        this.A07 = c4964rx;
        c4964rx.getEventBus().A03(this.A04, this.A05, this.A06, this.A03);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4853Pk
    public final void AG0(C4964RX c4964rx) {
        c4964rx.getEventBus().A04(this.A06, this.A05, this.A04, this.A03);
        this.A07 = null;
    }
}

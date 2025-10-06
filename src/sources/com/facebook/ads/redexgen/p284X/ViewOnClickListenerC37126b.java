package com.facebook.ads.redexgen.p284X;

import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;

/* renamed from: com.facebook.ads.redexgen.X.6b */
/* loaded from: assets/audience_network.dex */
public final class ViewOnClickListenerC37126b extends AbstractC4840PX implements View.OnClickListener {
    public static String[] A05 = {"dj2bca5KMhic7lU7SNdjndSTQwmssf52", "TPlcacN2BRfqpmqqou3eGj4ypEirHC", "lK1i5T", "LDnNwGMA5Xj1Rc4RK", "9vPtQslMJEvaRYxyY6ZiMi1q6kn3NQTo", "pbwCeIFhJ07zfEQSECI2TdcOW", "Wj7W52", "ztBFgo3EeJBil6N8wes8zN"};
    public final AbstractC4782Ob A00;
    public final AbstractC4651MU A01;
    public final AbstractC4639MI A02;
    public final AbstractC4631MA A03;
    public final C4873Q4 A04;

    public ViewOnClickListenerC37126b(C5371YA c5371ya) {
        this(c5371ya, null);
    }

    public ViewOnClickListenerC37126b(C5371YA c5371ya, AttributeSet attributeSet) {
        this(c5371ya, attributeSet, 0);
    }

    public ViewOnClickListenerC37126b(C5371YA c5371ya, AttributeSet attributeSet, int i2) {
        super(c5371ya, attributeSet, i2);
        this.A03 = new AbstractC4631MA() { // from class: com.facebook.ads.redexgen.X.6i
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.p284X.AbstractC38228a
            /* renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void A03(C4634MD c4634md) {
                ViewOnClickListenerC37126b.this.setVisibility(0);
            }
        };
        this.A01 = new AbstractC4651MU() { // from class: com.facebook.ads.redexgen.X.6h
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.p284X.AbstractC38228a
            /* renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void A03(C373372 c373372) {
                C4873Q4 c4873q4;
                c4873q4 = ViewOnClickListenerC37126b.this.A04;
                c4873q4.setChecked(true);
            }
        };
        this.A02 = new AbstractC4639MI() { // from class: com.facebook.ads.redexgen.X.6d
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.p284X.AbstractC38228a
            /* renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void A03(C4640MJ c4640mj) {
                C4873Q4 c4873q4;
                c4873q4 = ViewOnClickListenerC37126b.this.A04;
                c4873q4.setChecked(false);
            }
        };
        this.A00 = new AbstractC4782Ob() { // from class: com.facebook.ads.redexgen.X.6c
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.p284X.AbstractC38228a
            /* renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void A03(C373575 c373575) {
                C4873Q4 c4873q4;
                c4873q4 = ViewOnClickListenerC37126b.this.A04;
                c4873q4.setChecked(true);
            }
        };
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        C4873Q4 c4873q4 = new C4873Q4(c5371ya);
        this.A04 = c4873q4;
        c4873q4.setChecked(true);
        ViewGroup.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) (displayMetrics.density * 25.0f), (int) (displayMetrics.density * 25.0f));
        setVisibility(8);
        addView(c4873q4, layoutParams);
        setClickable(true);
        setFocusable(true);
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC4840PX
    public final void A07() {
        super.A07();
        setOnClickListener(this);
        this.A04.setOnClickListener(this);
        if (getVideoView() != null) {
            getVideoView().getEventBus().A03(this.A03, this.A00, this.A01, this.A02);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC4840PX
    public final void A08() {
        if (getVideoView() != null) {
            getVideoView().getEventBus().A04(this.A02, this.A01, this.A00, this.A03);
        }
        setOnClickListener(null);
        this.A04.setOnClickListener(null);
        super.A08();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            C4964RX videoView = getVideoView();
            if (videoView == null) {
                return;
            }
            if (videoView.getState() == EnumC4903QY.A07 || videoView.getState() == EnumC4903QY.A05 || videoView.getState() == EnumC4903QY.A06) {
                videoView.A0b(EnumC4852Pj.A04, 11);
            } else if (videoView.getState() == EnumC4903QY.A0A) {
                videoView.A0e(true, 7);
            }
        } catch (Throwable th) {
            if (A05[5].length() != 25) {
                throw new RuntimeException();
            }
            A05[7] = "YsoDkb8mAWGLBYzRGBa3i8";
            C4499K0.A00(th, this);
        }
    }

    public void setPauseAccessibilityLabel(String str) {
        this.A04.setPauseAccessibilityLabel(str);
    }

    public void setPlayAccessibilityLabel(String str) {
        this.A04.setPlayAccessibilityLabel(str);
    }
}

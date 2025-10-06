package com.facebook.ads.redexgen.p284X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.core.view.ViewCompat;
import java.util.Map;

/* renamed from: com.facebook.ads.redexgen.X.97 */
/* loaded from: assets/audience_network.dex */
public abstract class AbstractC385597 extends AbstractC5039Sk {
    public RelativeLayout A00;
    public C4633MC A01;
    public InterfaceC4768ON A02;
    public C4993S0 A03;
    public C4821PE A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public final Paint A08;
    public final Path A09;
    public final RectF A0A;
    public final C5371YA A0B;
    public final AbstractC4782Ob A0C;
    public final AbstractC4651MU A0D;
    public final AbstractC4639MI A0E;
    public final AbstractC4631MA A0F;
    public final AbstractC4519KK A0G;
    public final String A0H;
    public static String[] A0I = {"ZJd3r9AhG0a", "i1M", "myOt", "scTs", "x2qjzjwt5KjNEBlbZiSy7b60v5gMv07i", "l9mbaUlHikXHnlqbzXlarwn", "RgzjkxP8tSu3AToRYAuzqOa1HsgYA", "48ukShptsWaLS3SUfEjE876"};
    public static final int A0K = (int) (C4553Ku.A02 * 1.0f);
    public static final int A0L = (int) (C4553Ku.A02 * 4.0f);
    public static final int A0J = (int) (C4553Ku.A02 * 6.0f);

    public abstract void A18(C5371YA c5371ya);

    public AbstractC385597(C4744Nz c4744Nz, boolean z, String str, C4993S0 c4993s0) {
        super(c4744Nz, z);
        this.A09 = new Path();
        this.A0A = new RectF();
        this.A0G = new AbstractC4519KK() { // from class: com.facebook.ads.redexgen.X.9C
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.p284X.AbstractC38228a
            /* renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void A03(C4544Kl c4544Kl) {
                C4993S0 c4993s02;
                c4993s02 = AbstractC385597.this.A03;
                c4993s02.A0P().setVolume(AbstractC385597.this.getVideoView().getVolume());
            }
        };
        this.A0C = new AbstractC4782Ob() { // from class: com.facebook.ads.redexgen.X.9B
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.p284X.AbstractC38228a
            /* renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void A03(C373575 c373575) {
                C4993S0 c4993s02;
                c4993s02 = AbstractC385597.this.A03;
                c4993s02.A0N().ADJ(((Integer) AbstractC385597.this.getTag(-1593835536)).intValue());
            }
        };
        this.A0E = new AbstractC4639MI() { // from class: com.facebook.ads.redexgen.X.9A
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.p284X.AbstractC38228a
            /* renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void A03(C4640MJ c4640mj) {
                C4993S0 c4993s02;
                c4993s02 = AbstractC385597.this.A03;
                c4993s02.A0O().ADT(AbstractC385597.this);
            }
        };
        this.A0D = new AbstractC4651MU() { // from class: com.facebook.ads.redexgen.X.99
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.p284X.AbstractC38228a
            /* renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void A03(C373372 c373372) {
                C4993S0 c4993s02;
                c4993s02 = AbstractC385597.this.A03;
                c4993s02.A0O().ADR(AbstractC385597.this);
            }
        };
        this.A0F = new AbstractC4631MA() { // from class: com.facebook.ads.redexgen.X.98
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.p284X.AbstractC38228a
            /* renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void A03(C4634MD c4634md) {
                AbstractC385597.this.A07 = true;
                AbstractC385597.this.A03();
            }
        };
        this.A03 = c4993s0;
        this.A0H = str;
        C5371YA A05 = c4744Nz.A05();
        this.A0B = A05;
        setGravity(17);
        int i2 = A0K;
        setPadding(i2, 0, i2, i2);
        C4590LV.A0M(this, 0);
        setUpView(A05);
        Paint paint = new Paint();
        this.A08 = paint;
        paint.setColor(ViewCompat.MEASURED_STATE_MASK);
        paint.setStyle(Paint.Style.FILL);
        paint.setAlpha(16);
        paint.setAntiAlias(true);
        if (Build.VERSION.SDK_INT < 18) {
            setLayerType(1, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A03() {
        if (this.A02 == null) {
            return;
        }
        if ((A17() && this.A07) || (!A17() && this.A06)) {
            this.A02.AAY();
        }
    }

    private void A04(View view) {
        view.setLayoutParams(new RelativeLayout.LayoutParams(-1, -2));
        C4590LV.A0K(view);
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC4740Nv
    public boolean A0D() {
        return false;
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC4740Nv
    public final boolean A10() {
        return false;
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC5039Sk
    public final void A13() {
        if (A17()) {
            this.A04.A01();
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC5039Sk
    public final void A14() {
        if (A17()) {
            A15();
            this.A04.A05(EnumC4852Pj.A02);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC5039Sk
    public final void A15() {
        float volume = this.A03.A0P().getVolume();
        if (A17()) {
            float newVolume = this.A04.getVolume();
            if (volume != newVolume) {
                this.A04.setVolume(volume);
            }
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC5039Sk
    public final boolean A16() {
        return A17() && this.A04.A06();
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC5039Sk
    public final boolean A17() {
        return this.A05;
    }

    public final void A19(Map<String, String> extraParams) {
        this.A04.A02();
        if (A17()) {
            this.A04.A04(getAdEventManager(), this.A0H, extraParams);
        }
    }

    public final RelativeLayout getMediaContainer() {
        return this.A00;
    }

    public final C4821PE getVideoView() {
        return this.A04;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        this.A09.reset();
        this.A0A.set(0.0f, 0.0f, getWidth(), getHeight());
        Path path = this.A09;
        RectF rectF = this.A0A;
        int i2 = A0J;
        path.addRoundRect(rectF, i2, i2, Path.Direction.CW);
        canvas.drawPath(this.A09, this.A08);
        this.A0A.set(A0K, 0.0f, getWidth() - r3, getHeight() - r3);
        Path path2 = this.A09;
        RectF rectF2 = this.A0A;
        int i3 = A0L;
        path2.addRoundRect(rectF2, i3, i3, Path.Direction.CW);
        canvas.clipPath(this.A09);
        super.onDraw(canvas);
    }

    public void setAdTitleAndDescription(String str, String str2) {
        getTitleDescContainer().A03(str, str2, null, true, false);
    }

    public void setCTAInfo(C33931N c33931n, Map<String, String> extraData) {
        getCtaButton().setCta(c33931n, this.A0H, extraData);
    }

    public void setImageUrl(String str) {
        this.A01.setVisibility(0);
        this.A04.setVisibility(8);
        new AsyncTaskC5063T8(this.A01, this.A0B).A04().A06(new C5038Sj(this)).A07(str);
    }

    public void setIsVideo(boolean z) {
        this.A05 = z;
    }

    public void setOnAssetsLoadedListener(InterfaceC4768ON interfaceC4768ON) {
        this.A02 = interfaceC4768ON;
    }

    public void setUpImageView(C5371YA c5371ya) {
        this.A01 = new C4633MC(c5371ya);
        if (C4403IP.A17(c5371ya)) {
            C4707NO.A00(this.A01, C4403IP.A18(c5371ya), new ViewOnClickListenerC4772OR(this));
        }
        A04(this.A01);
    }

    public void setUpMediaContainer(C5371YA c5371ya) {
        RelativeLayout relativeLayout = new RelativeLayout(c5371ya);
        this.A00 = relativeLayout;
        A04(relativeLayout);
    }

    public void setUpVideoView(C5371YA c5371ya) {
        this.A04 = new C4821PE(c5371ya, new C4427In(this.A0H, getAdEventManager()));
        if (C4403IP.A19(c5371ya)) {
            C4707NO.A00(this.A04, C4403IP.A1A(c5371ya), new ViewOnClickListenerC4773OS(this));
        }
        A04(this.A04);
        String[] strArr = A0I;
        if (strArr[5].length() != strArr[7].length()) {
            throw new RuntimeException();
        }
        A0I[4] = "V2iAUpZbaEbKk91ZDPvMgym9lCZNc3yl";
    }

    private void setUpView(C5371YA c5371ya) {
        setUpImageView(c5371ya);
        setUpVideoView(c5371ya);
        setUpMediaContainer(c5371ya);
        this.A00.addView(this.A01);
        this.A00.addView(this.A04);
        A18(c5371ya);
    }

    public void setVideoPlaceholderUrl(String str) {
        this.A04.setPlaceholderUrl(str);
    }

    public void setVideoUrl(String str) {
        this.A01.setVisibility(8);
        this.A04.setVisibility(0);
        this.A04.setVideoURI(str);
        this.A04.A03(this.A0G);
        this.A04.A03(this.A0C);
        this.A04.A03(this.A0E);
        this.A04.A03(this.A0D);
        this.A04.A03(this.A0F);
    }
}

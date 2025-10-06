package com.facebook.ads.redexgen.p284X;

import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.core.view.ViewCompat;
import java.util.Map;

/* renamed from: com.facebook.ads.redexgen.X.9G */
/* loaded from: assets/audience_network.dex */
public class C38649G extends AbstractC5039Sk {
    public C4633MC A00;
    public InterfaceC4768ON A01;
    public C4821PE A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;
    public RelativeLayout A06;
    public C4993S0 A07;
    public final C5371YA A08;
    public final AbstractC4782Ob A09;
    public final AbstractC4651MU A0A;
    public final AbstractC4639MI A0B;
    public final AbstractC4631MA A0C;
    public final AbstractC4519KK A0D;
    public final String A0E;
    public final Paint A0F;
    public final Path A0G;
    public final RectF A0H;
    public final C4744Nz A0I;
    public static String[] A0J = {"dJoea1DbFsfm9GTpKIzcXYdmCRfBe4FS", "N1xc2MysRccxXRgwDgHXZSQeh7bFq7uk", "3nDu3mubCrSGPsHb", "SUxuavEQD34fwSKO8hxc7w", "hmAyL1Y1BI3zOyZEMNvfuG", "1nycCDmAbpyAo4RWRzHJ2ixoeiRT", "fh6VcnyoMwgZMcb2oBIx6", "bmD"};
    public static final int A0L = (int) (C4553Ku.A02 * 0.0f);
    public static final int A0M = (int) (C4553Ku.A02 * 9.0f);
    public static final int A0K = (int) (C4553Ku.A02 * 9.0f);

    public C38649G(C4744Nz c4744Nz, boolean z, String str, C4993S0 c4993s0) {
        super(c4744Nz, z);
        this.A0G = new Path();
        this.A0H = new RectF();
        this.A0D = new AbstractC4519KK() { // from class: com.facebook.ads.redexgen.X.9h
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.p284X.AbstractC38228a
            /* renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void A03(C4544Kl c4544Kl) {
                if (C38649G.this.getVideoView() != null) {
                    C38649G.this.A07.A0P().setVolume(C38649G.this.getVideoView().getVolume());
                }
            }
        };
        this.A09 = new AbstractC4782Ob() { // from class: com.facebook.ads.redexgen.X.9g
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.p284X.AbstractC38228a
            /* renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void A03(C373575 c373575) {
                C38649G.this.A03();
                Object tag = C38649G.this.getTag(-1593835536);
                if (tag != null) {
                    C38649G.this.A07.A0N().ADJ(((Integer) tag).intValue());
                }
            }
        };
        this.A0B = new AbstractC4639MI() { // from class: com.facebook.ads.redexgen.X.9L
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.p284X.AbstractC38228a
            /* renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void A03(C4640MJ c4640mj) {
                C38649G.this.A02();
                C38649G.this.A07.A0O().ADT(C38649G.this);
            }
        };
        this.A0A = new AbstractC4651MU() { // from class: com.facebook.ads.redexgen.X.9J
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.p284X.AbstractC38228a
            /* renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void A03(C373372 c373372) {
                C38649G.this.A03();
                C38649G.this.A07.A0O().ADR(C38649G.this);
            }
        };
        this.A0C = new AbstractC4631MA() { // from class: com.facebook.ads.redexgen.X.9I
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.p284X.AbstractC38228a
            /* renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void A03(C4634MD c4634md) {
                C38649G.this.A05 = true;
                C38649G.this.A04();
            }
        };
        this.A0I = c4744Nz;
        this.A07 = c4993s0;
        this.A0E = str;
        C5371YA A05 = c4744Nz.A05();
        this.A08 = A05;
        setGravity(17);
        int i2 = A0L;
        setPadding(i2, 0, i2, i2);
        C4590LV.A0M(this, 0);
        setUpView(A05);
        Paint paint = new Paint();
        this.A0F = paint;
        paint.setColor(ViewCompat.MEASURED_STATE_MASK);
        paint.setStyle(Paint.Style.FILL);
        paint.setAlpha(16);
        paint.setAntiAlias(true);
        if (Build.VERSION.SDK_INT < 18) {
            setLayerType(1, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A02() {
        if (this.A0I.A0A() != null && this.A02 != null) {
            this.A0I.A0A().A9D(this.A02.getSimpleVideoView());
            if (C4403IP.A1n(getContext())) {
                this.A0I.A0A().A07(false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A03() {
        if (this.A0I.A0A() != null) {
            this.A0I.A0A().A05();
            if (this.A02 != null) {
                this.A0I.A0A().AG0(this.A02.getSimpleVideoView());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A04() {
        if (this.A01 == null) {
            return;
        }
        if (!A17() || !this.A05) {
            boolean A17 = A17();
            String[] strArr = A0J;
            if (strArr[3].length() != strArr[4].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0J;
            strArr2[3] = "whWH7G9NZGoicUCMK8TGye";
            strArr2[4] = "jQqQ2QRGHP0rmsCqitHuog";
            if (A17 || !this.A04) {
                return;
            }
        }
        this.A01.AAY();
    }

    private void A05(View view) {
        RelativeLayout.LayoutParams layoutParams;
        if (view == null || (layoutParams = (RelativeLayout.LayoutParams) view.getLayoutParams()) == null) {
            return;
        }
        layoutParams.addRule(13, -1);
        view.setLayoutParams(layoutParams);
    }

    public static void A06(View view) {
        view.setLayoutParams(new RelativeLayout.LayoutParams(-1, -2));
        C4590LV.A0K(view);
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC4740Nv
    public final boolean A0D() {
        return false;
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC4740Nv
    public final boolean A10() {
        return false;
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC5039Sk
    public final void A13() {
        C4821PE c4821pe;
        if (A17() && (c4821pe = this.A02) != null) {
            c4821pe.A01();
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC5039Sk
    public final void A14() {
        if (A17()) {
            A15();
            C4821PE c4821pe = this.A02;
            if (c4821pe != null) {
                c4821pe.A05(EnumC4852Pj.A02);
            }
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC5039Sk
    public final void A15() {
        C4821PE c4821pe;
        float volume = this.A07.A0P().getVolume();
        if (!A17() || (c4821pe = this.A02) == null) {
            return;
        }
        float newVolume = c4821pe.getVolume();
        if (volume != newVolume) {
            this.A02.setVolume(volume);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC5039Sk
    public final boolean A16() {
        C4821PE c4821pe;
        return A17() && (c4821pe = this.A02) != null && c4821pe.A06();
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC5039Sk
    public final boolean A17() {
        return this.A03;
    }

    public final void A18(Map<String, String> extraParams) {
        C4821PE c4821pe = this.A02;
        if (c4821pe != null) {
            c4821pe.A02();
            if (A17()) {
                this.A02.A04(getAdEventManager(), this.A0E, extraParams);
            }
        }
    }

    public final C4821PE getVideoView() {
        return this.A02;
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC4740Nv, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        this.A0G.reset();
        this.A0H.set(0.0f, 0.0f, getWidth(), getHeight());
        int i2 = 0;
        int radius = getResources().getConfiguration().orientation;
        boolean z = radius == 1;
        if (z) {
            i2 = A0K;
        }
        this.A0G.addRoundRect(this.A0H, i2, i2, Path.Direction.CW);
        canvas.drawPath(this.A0G, this.A0F);
        RectF rectF = this.A0H;
        int i3 = A0L;
        int radius2 = getWidth();
        float f2 = radius2 - i3;
        int radius3 = getHeight();
        rectF.set(i3, 0.0f, f2, radius3 - i3);
        if (z) {
            i2 = A0M;
        }
        this.A0G.addRoundRect(this.A0H, i2, i2, Path.Direction.CW);
        canvas.clipPath(this.A0G);
        super.onDraw(canvas);
    }

    public void setCTAInfo(C33931N c33931n, Map<String, String> extraData) {
        getCtaButton().setCta(c33931n, this.A0E, extraData);
    }

    public void setImageUrl(String str) {
        C4633MC c4633mc = this.A00;
        if (c4633mc != null) {
            c4633mc.setVisibility(0);
            new AsyncTaskC5063T8(this.A00, this.A08).A04().A06(new C5055T0(this)).A07(str);
        }
        C4821PE c4821pe = this.A02;
        if (c4821pe != null) {
            c4821pe.setVisibility(8);
        }
    }

    public void setIsVideo(boolean z) {
        this.A03 = z;
    }

    public void setOnAssetsLoadedListener(InterfaceC4768ON interfaceC4768ON) {
        this.A01 = interfaceC4768ON;
    }

    public void setUpImageView(C5371YA c5371ya) {
        this.A00 = new C4633MC(c5371ya);
        if (C4403IP.A17(c5371ya)) {
            C4707NO.A00(this.A00, C4403IP.A18(c5371ya), new ViewOnClickListenerC4720Nb(this));
        }
        A06(this.A00);
    }

    public void setUpMediaContainer(C5371YA c5371ya) {
        RelativeLayout relativeLayout = new RelativeLayout(c5371ya);
        this.A06 = relativeLayout;
        A06(relativeLayout);
        C4633MC c4633mc = this.A00;
        if (c4633mc != null) {
            this.A06.addView(c4633mc);
            A05(this.A00);
        }
        C4821PE c4821pe = this.A02;
        if (c4821pe != null) {
            this.A06.addView(c4821pe);
            A05(this.A02);
        }
        addView(this.A06);
    }

    public void setUpVideoView(C5371YA c5371ya) {
        this.A02 = new C4821PE(c5371ya, new C4427In(this.A0E, getAdEventManager()));
        if (C4403IP.A19(c5371ya)) {
            C4707NO.A00(this.A02, C4403IP.A1A(c5371ya), new ViewOnClickListenerC4721Nc(this));
        }
        A06(this.A02);
    }

    private void setUpView(C5371YA c5371ya) {
        setUpImageView(c5371ya);
        setUpVideoView(c5371ya);
        setUpMediaContainer(c5371ya);
    }

    public void setVideoPlaceholderUrl(String str) {
        C4821PE c4821pe = this.A02;
        if (c4821pe != null) {
            c4821pe.setPlaceholderUrl(str);
        }
    }

    public void setVideoUrl(String str) {
        C4633MC c4633mc = this.A00;
        if (c4633mc != null) {
            if (A0J[5].length() == 10) {
                throw new RuntimeException();
            }
            A0J[2] = "s54OOOYMcUndmM7F";
            c4633mc.setVisibility(8);
        }
        C4821PE c4821pe = this.A02;
        if (c4821pe != null) {
            c4821pe.setVisibility(0);
            this.A02.setVideoURI(str);
            this.A02.A03(this.A0D);
            this.A02.A03(this.A09);
            this.A02.A03(this.A0B);
            this.A02.A03(this.A0A);
            this.A02.A03(this.A0C);
        }
    }
}

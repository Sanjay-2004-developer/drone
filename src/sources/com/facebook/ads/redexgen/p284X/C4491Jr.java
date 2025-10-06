package com.facebook.ads.redexgen.p284X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.ImageView;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.Jr */
/* loaded from: assets/audience_network.dex */
public final class C4491Jr extends ImageView implements InterfaceC4853Pk {
    public static byte[] A05;
    public static String[] A06 = {"CZ6R6baQKTb1E5sAmpDqVkfMXF7zVnG4", "nQZGX73N3q5NRRZlZyP90gUTrDeeLYBu", "LfCM6PYFJNbwOvLH4thVDQon3h1Zk2zk", "bpUakkTElIOqaP65ISNG9oh", "gJtMODfbj2e7z8MJG7ZRKfD", "8rYwk9o7IGDDsMQbyUTj4ra1LUt9E6qX", "3WiLQHXTUUJ8WctEatoRQ", "Xo7nIXQ5hsw2R0tzDjIU8fyfjH4jtFIR"};
    public static final int A07;
    public C4964RX A00;
    public final Paint A01;
    public final C5371YA A02;
    public final C4427In A03;
    public final AbstractC4519KK A04;

    public static String A03(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A05, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] ^ i4) ^ 19);
        }
        return new String(copyOfRange);
    }

    public static void A06() {
        A05 = new byte[]{101, 93, 92, 77, 8, 105, 76};
    }

    static {
        A06();
        A07 = (int) (C4553Ku.A02 * 4.0f);
    }

    public C4491Jr(C5371YA c5371ya, C4427In c4427In) {
        super(c5371ya);
        this.A04 = new AbstractC4519KK() { // from class: com.facebook.ads.redexgen.X.6k
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.p284X.AbstractC38228a
            /* renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void A03(C4544Kl c4544Kl) {
                C4491Jr.this.A09();
            }
        };
        this.A03 = c4427In;
        this.A02 = c5371ya;
        Paint paint = new Paint();
        this.A01 = paint;
        paint.setColor(-1728053248);
        setColorFilter(-1);
        int i2 = A07;
        setPadding(i2, i2, i2, i2);
        setContentDescription(A03(0, 7, 59));
        A05();
        setOnClickListener(new ViewOnClickListenerC4867Py(this));
    }

    private void A04() {
        setImageBitmap(C4599Le.A01(EnumC4598Ld.SOUND_OFF));
    }

    private void A05() {
        setImageBitmap(C4599Le.A01(EnumC4598Ld.SOUND_ON));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean A07() {
        C4964RX c4964rx = this.A00;
        if (c4964rx != null) {
            float volume = c4964rx.getVolume();
            String[] strArr = A06;
            if (strArr[5].charAt(12) == strArr[1].charAt(12)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A06;
            strArr2[3] = "7LwdJMyLjSlNEKSwxkcw7Q3";
            strArr2[6] = "d5nTRpYYugpReKnwSxkEX";
            if (volume == 0.0f) {
                return true;
            }
        }
        return false;
    }

    public final void A09() {
        if (this.A00 == null) {
            return;
        }
        if (A07()) {
            A04();
        } else {
            A05();
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4853Pk
    public final void A9D(C4964RX c4964rx) {
        this.A00 = c4964rx;
        if (c4964rx != null) {
            c4964rx.getEventBus().A05(this.A04);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4853Pk
    public final void AG0(C4964RX c4964rx) {
        C4964RX c4964rx2 = this.A00;
        if (c4964rx2 != null) {
            c4964rx2.getEventBus().A06(this.A04);
        }
        this.A00 = null;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        int y = getWidth() / 2;
        int x = getHeight() / 2;
        canvas.drawCircle(y, x, Math.min(y, x), this.A01);
        super.onDraw(canvas);
    }
}

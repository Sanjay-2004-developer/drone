package com.facebook.ads.redexgen.p284X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import okio.Utf8;

/* renamed from: com.facebook.ads.redexgen.X.T3 */
/* loaded from: assets/audience_network.dex */
public final class ViewOnClickListenerC5058T3 extends C4719Na implements View.OnClickListener {
    public static byte[] A0D;
    public static String[] A0E = {"idQnrwKrPQs0c3zYYHT6WTvW1aXoRMqQ", "Gekt1WHQiHnIJqxdwB9j8FzDtIJy1cfJ", "sF2V", "CdtBVDHmuEaNC9R8", "jtmNaJ8NDkAfiILRFeCM3WK", "aXO2Ks7stxeTyHMnCxwSATKtkmhK3bmt", "xmLEl9t0StR", ""};
    public static final int A0F;
    public int A00;
    public int A01;
    public Bitmap A02;
    public Paint A03;
    public Rect A04;
    public C5371YA A05;
    public C4546Kn A06;
    public C5060T5 A07;
    public String A08;
    public String A09;
    public boolean A0A;
    public final C4715NW A0B;
    public final Map<String, String> A0C;

    public static String A04(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A0D, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            int i6 = copyOfRange[i5] ^ i4;
            if (A0E[2].length() != 4) {
                throw new RuntimeException();
            }
            A0E[3] = "DG";
            copyOfRange[i5] = (byte) (i6 ^ 83);
        }
        return new String(copyOfRange);
    }

    public static void A07() {
        A0D = new byte[]{3, 12, 9, 3, 11, Utf8.REPLACEMENT_BYTE, 19, 15, 21, 18, 3, 5, 8, 12, 67, 3, 11, 29, 29, 11, 0, 9, 11, 28, Byte.MAX_VALUE, 121, 111, 120, 105, 102, 99, 105, 97};
    }

    static {
        A07();
        A0F = (int) (C4553Ku.A02 * 24.0f);
    }

    public ViewOnClickListenerC5058T3(C5371YA c5371ya, String str, C33921M c33921m, InterfaceC4419If interfaceC4419If, InterfaceC4614Lt interfaceC4614Lt, C4906Qb c4906Qb, C4582LN c4582ln, C33971R c33971r) {
        this(c5371ya, str, c33921m, false, interfaceC4419If, interfaceC4614Lt, c4906Qb, c4582ln, c33971r);
    }

    public ViewOnClickListenerC5058T3(C5371YA c5371ya, String str, C33921M c33921m, boolean z, InterfaceC4419If interfaceC4419If, InterfaceC4614Lt interfaceC4614Lt, C4906Qb c4906Qb, C4582LN c4582ln, C33971R c33971r) {
        super(c5371ya, c33921m);
        this.A0C = new HashMap();
        this.A05 = c5371ya;
        this.A0A = z;
        this.A0B = new C4715NW(c5371ya, str, c4906Qb, c4582ln, interfaceC4419If, c33971r, interfaceC4614Lt);
        setOnClickListener(this);
        C4590LV.A0G(1001, this);
    }

    public static Bitmap A03(Drawable drawable) {
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        Bitmap createBitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        return createBitmap;
    }

    private void A05() {
        String str;
        if (this.A0A && (str = this.A09) != null) {
            this.A02 = A03(C4599Le.A03(this.A05, str.contains(A04(12, 12, 61)) ? EnumC4598Ld.MESSENGER : EnumC4598Ld.WHATSAPP));
            this.A03 = new Paint();
            int i2 = A0F;
            setPadding(i2, 0, i2, 0);
        }
    }

    private void A06() {
        C4546Kn c4546Kn = this.A06;
        if (c4546Kn != null) {
            c4546Kn.A07();
        }
        C5060T5 c5060t5 = this.A07;
        if (c5060t5 != null) {
            c5060t5.A04();
        }
    }

    public static boolean A08(AbstractC5510aS abstractC5510aS) {
        return ((long) abstractC5510aS.A0s()) > 0 && abstractC5510aS.A0q() >= 0;
    }

    public final void A09(String str) {
        if (TextUtils.isEmpty(this.A08) || TextUtils.isEmpty(this.A09)) {
            return;
        }
        A06();
        this.A0C.put(A04(0, 12, 51), str);
        this.A0B.A08(this.A08, this.A09, this.A0C);
    }

    public final boolean A0A(AbstractC5510aS abstractC5510aS, AbstractC4613Ls abstractC4613Ls) {
        if (this.A06 != null || !A08(abstractC5510aS) || abstractC5510aS.A10().A01() == null || abstractC5510aS.A10().A00() == null) {
            return false;
        }
        this.A07 = new C5060T5(abstractC5510aS.A0q(), abstractC5510aS.A0s(), abstractC5510aS.A0r(), abstractC5510aS.A10().A01(), abstractC5510aS.A10().A00(), abstractC4613Ls, this);
        C4546Kn c4546Kn = new C4546Kn(abstractC5510aS.A0s(), this.A07);
        this.A06 = c4546Kn;
        c4546Kn.A08();
        return true;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A09(A04(24, 9, 89));
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        A06();
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.A02 != null) {
            this.A04 = new Rect(0, 0, this.A02.getWidth(), this.A02.getHeight());
            int width = this.A02.getWidth();
            this.A01 = width;
            this.A00 = 12;
            int shift = (width + 12) / 2;
            canvas.save();
            canvas.translate(shift, 0.0f);
        }
        super.onDraw(canvas);
        if (this.A02 != null) {
            float width2 = (getWidth() / 2.0f) - ((getPaint().measureText((String) getText()) + 10.0f) / 2.0f);
            float textWidth = this.A01;
            float f2 = width2 - textWidth;
            float textWidth2 = this.A00;
            int i2 = (int) (f2 - textWidth2);
            int top = (getHeight() / 2) - (this.A01 / 2);
            int left = this.A01;
            Rect destRect = new Rect(i2, top, i2 + left, left + top);
            canvas.drawBitmap(this.A02, this.A04, destRect, this.A03);
            canvas.restore();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onVisibilityChanged(View view, int i2) {
        super.onVisibilityChanged(view, i2);
        if (i2 != 0) {
            A06();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (!z) {
            A06();
        }
    }

    public void setCta(C33931N c33931n, String str, Map<String, String> extraData) {
        setCta(c33931n, str, extraData, null);
    }

    public void setCta(C33931N c33931n, String str, Map<String, String> extraData, InterfaceC4714NV interfaceC4714NV) {
        this.A08 = str;
        this.A09 = c33931n.A05();
        this.A0C.putAll(extraData);
        this.A0B.A07(interfaceC4714NV);
        String A04 = c33931n.A04();
        if (!TextUtils.isEmpty(A04)) {
            String buttonText = this.A09;
            if (!TextUtils.isEmpty(buttonText)) {
                setText(A04);
                A05();
                return;
            }
        }
        setVisibility(8);
    }

    public void setIsInAppBrowser(boolean z) {
        this.A0B.A09(z);
    }
}

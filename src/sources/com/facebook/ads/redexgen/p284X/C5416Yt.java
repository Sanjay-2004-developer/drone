package com.facebook.ads.redexgen.p284X;

import android.view.View;
import android.widget.RelativeLayout;
import java.lang.ref.WeakReference;

/* renamed from: com.facebook.ads.redexgen.X.Yt */
/* loaded from: assets/audience_network.dex */
public class C5416Yt implements InterfaceC4614Lt {
    public static String[] A01 = {"JdxG2e87fiw1QxhKtyp6wy4hCZ34K54h", "5l6PiVFmWkFi4LSRmzN6ZIbVVY4PyA16", "qh41B7qjlQhNnOsbjTqj3JtjZfsrgLHf", "L6JKyztUTZrhaC2oSi2AGhNMneOalgfU", "mLvzPn8zSeH", "6Oneq6t5dYPlbDhRy7qxaYTJsizasisX", "J8", "lXMgpjBtmdYXVX4s4nwhe"};
    public final WeakReference<C36345J> A00;

    public C5416Yt(C36345J c36345j) {
        this.A00 = new WeakReference<>(c36345j);
    }

    public /* synthetic */ C5416Yt(C36345J c36345j, C36305F c36305f) {
        this(c36345j);
    }

    private void A00(C36345J c36345j) {
        C4827PK c4827pk;
        RelativeLayout relativeLayout;
        c4827pk = c36345j.A0B;
        if (c4827pk != null) {
            relativeLayout = c36345j.A06;
            relativeLayout.bringChildToFront(c4827pk);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4614Lt
    public final void A3P(View view, int i2, RelativeLayout.LayoutParams layoutParams) {
        RelativeLayout relativeLayout;
        C36345J c36345j = this.A00.get();
        if (c36345j != null) {
            relativeLayout = c36345j.A06;
            relativeLayout.addView(view, i2, layoutParams);
            A00(c36345j);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4614Lt
    public final void A3Q(View view, RelativeLayout.LayoutParams layoutParams) {
        RelativeLayout relativeLayout;
        C36345J c36345j = this.A00.get();
        if (c36345j != null) {
            relativeLayout = c36345j.A06;
            relativeLayout.addView(view, layoutParams);
            A00(c36345j);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4614Lt
    public void A3z(String str) {
        if (this.A00.get() != null) {
            this.A00.get().A0F(str);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4614Lt
    public void A40(String str, C38208Y c38208y) {
        if (this.A00.get() != null) {
            this.A00.get().A0H(str, c38208y);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4614Lt
    public final void A98(String str, C34031X c34031x) {
        if (this.A00.get() != null) {
            C36345J c36345j = this.A00.get();
            String[] strArr = A01;
            if (strArr[0].charAt(19) != strArr[1].charAt(19)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A01;
            strArr2[0] = "LaehfLm13EgRqqa58La6JsJDVjNkKsjm";
            strArr2[1] = "U7opStToMRhy5hKGwjx6Oh4Ofub1lgfJ";
            c36345j.A0G(str, c34031x);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4614Lt
    public final void AAl(int i2) {
        C36345J activityApi = this.A00.get();
        if (activityApi != null) {
            activityApi.finish(i2);
        }
    }
}

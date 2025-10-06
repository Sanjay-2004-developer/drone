package com.facebook.ads.redexgen.X;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import com.facebook.ads.NativeAdLayout;
import com.facebook.ads.internal.api.AdNativeComponentView;
import java.lang.ref.WeakReference;

/* loaded from: assets/audience_network.dex */
public class UN extends AbstractC1010Qa {
    public static String[] A04 = {"oSoBkaWeyKsp", "KBeBF", "kSDces9j50gwfjS4QfNYnWgLw2iPkymV", "EJmszBWYtRUz1Vdq", "qn5qycmxyPd80aqzWiKeSrAoNfum3VnE", "21Cce2q6wYIDkABj", "e4Lw2G3U", "jRNkDTlKn5mABl6KQSYrYYCrXHx6B19g"};
    public final /* synthetic */ View A00;
    public final /* synthetic */ C1307ah A01;
    public final /* synthetic */ UJ A02;
    public final /* synthetic */ boolean A03;

    public UN(UJ uj, View view, boolean z, C1307ah c1307ah) {
        this.A02 = uj;
        this.A00 = view;
        this.A03 = z;
        this.A01 = c1307ah;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1010Qa
    public final void A00() {
        JE je;
        je = this.A02.A0e;
        je.A06();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1010Qa
    public final void A02() {
        JE je;
        je = this.A02.A0e;
        je.A0A();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1010Qa
    public final void A03() {
        JE je;
        JE je2;
        YA ya;
        C1011Qb c1011Qb;
        WeakReference weakReference;
        LN ln;
        JE je3;
        C1297aX c1297aX;
        View view;
        View view2;
        C1297aX c1297aX2;
        View view3;
        C1297aX c1297aX3;
        View view4;
        C1297aX c1297aX4;
        J7 j7;
        C1297aX c1297aX5;
        boolean z;
        C1297aX c1297aX6;
        boolean z2;
        C1297aX c1297aX7;
        boolean z3;
        C1297aX c1297aX8;
        boolean A0p;
        C1297aX c1297aX9;
        AnonymousClass10 anonymousClass10;
        C1297aX c1297aX10;
        boolean z4;
        C1297aX c1297aX11;
        NativeAdLayout nativeAdLayout;
        C1297aX c1297aX12;
        String str;
        C1297aX c1297aX13;
        C1297aX c1297aX14;
        WeakReference weakReference2;
        WeakReference weakReference3;
        C1011Qb c1011Qb2;
        Drawable drawable;
        C1011Qb c1011Qb3;
        JE je4;
        C1011Qb c1011Qb4;
        JE je5;
        je = this.A02.A0e;
        je.A0B();
        if (IP.A1k(this.A02.A11())) {
            View view5 = this.A00;
            if (view5 instanceof AdNativeComponentView) {
                View adContentsView = ((AdNativeComponentView) view5).getAdContentsView();
                if ((adContentsView instanceof C0990Pg) && !((C0990Pg) adContentsView).A02()) {
                    c1011Qb4 = this.A02.A0R;
                    c1011Qb4.A0T();
                    je5 = this.A02.A0e;
                    je5.A08();
                    return;
                }
            }
        }
        if (this.A03) {
            ImageView imageView = (ImageView) this.A00;
            if (A04[6].length() != 8) {
                throw new RuntimeException();
            }
            A04[4] = "kV1RqodiW8kqR1rQOQ4NCiAB35VpASKe";
            drawable = this.A02.A01;
            if (drawable == null) {
                c1011Qb3 = this.A02.A0R;
                c1011Qb3.A0T();
                je4 = this.A02.A0e;
                je4.A07();
                return;
            }
            UJ.A0e(drawable, imageView);
        }
        je2 = this.A02.A0e;
        ya = this.A02.A0c;
        je2.A0C(ya, this.A01.A0G());
        c1011Qb = this.A02.A0R;
        if (c1011Qb != null) {
            c1011Qb2 = this.A02.A0R;
            c1011Qb2.A0V();
        }
        weakReference = this.A02.A0V;
        if (weakReference != null) {
            weakReference2 = this.A02.A0V;
            if (weakReference2.get() != null) {
                weakReference3 = this.A02.A0V;
                ((AbstractC1010Qa) weakReference3.get()).A03();
            }
        }
        ln = this.A02.A0f;
        if (ln.A07()) {
            je3 = this.A02.A0e;
            je3.A04();
            return;
        }
        this.A02.A0b();
        c1297aX = this.A02.A09;
        if (c1297aX != null) {
            view = this.A02.A04;
            if (view != null) {
                view2 = this.A02.A06;
                if (view2 != null) {
                    c1297aX2 = this.A02.A09;
                    view3 = this.A02.A04;
                    c1297aX2.A08(view3);
                    c1297aX3 = this.A02.A09;
                    view4 = this.A02.A06;
                    c1297aX3.A07(view4);
                    c1297aX4 = this.A02.A09;
                    j7 = this.A02.A0I;
                    c1297aX4.A0B(j7);
                    c1297aX5 = this.A02.A09;
                    z = this.A02.A0W;
                    c1297aX5.A0E(z);
                    c1297aX6 = this.A02.A09;
                    z2 = this.A02.A0Z;
                    c1297aX6.A0I(z2);
                    c1297aX7 = this.A02.A09;
                    z3 = this.A02.A0Y;
                    c1297aX7.A0H(z3);
                    c1297aX8 = this.A02.A09;
                    A0p = this.A02.A0p();
                    c1297aX8.A0F(A0p);
                    c1297aX9 = this.A02.A09;
                    anonymousClass10 = this.A02.A08;
                    c1297aX9.A09(anonymousClass10);
                    c1297aX10 = this.A02.A09;
                    z4 = this.A02.A0X;
                    c1297aX10.A0G(z4);
                    c1297aX11 = this.A02.A09;
                    nativeAdLayout = this.A02.A07;
                    c1297aX11.A0A(MS.A00(nativeAdLayout));
                    c1297aX12 = this.A02.A09;
                    str = this.A02.A0S;
                    c1297aX12.A0C(str);
                    c1297aX13 = this.A02.A09;
                    c1297aX13.A0J(this.A03);
                    c1297aX14 = this.A02.A09;
                    c1297aX14.A02();
                }
            }
        }
    }
}

package com.facebook.ads.redexgen.p284X;

import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.facebook.ads.redexgen.X.Zf */
/* loaded from: assets/audience_network.dex */
public final class C5461Zf implements InterfaceC4573LE<Bundle> {
    public static byte[] A03;
    public final C34472F A00;
    public final InterfaceC4850Ph A01;
    public final List<C5460Ze> A02;

    static {
        A01();
    }

    public static String A00(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A03, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] ^ i4) ^ 49);
        }
        return new String(copyOfRange);
    }

    public static void A01() {
        A03 = new byte[]{126, 121, 108, 121, 100, 126, 121, 100, 110, 126, 106, 123, 109, 106, 109};
    }

    public C5461Zf(List<AbstractC34452D> list, Bundle bundle, InterfaceC4850Ph interfaceC4850Ph) {
        this.A02 = new ArrayList(list.size());
        this.A01 = interfaceC4850Ph;
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(A00(10, 5, 15));
        for (int i2 = 0; i2 < list.size(); i2++) {
            this.A02.add(new C5460Ze(list.get(i2), (Bundle) parcelableArrayList.get(i2)));
        }
        this.A00 = (C34472F) C4567L8.A00(bundle.getByteArray(A00(0, 10, 28)));
    }

    public C5461Zf(List<AbstractC34452D> list, InterfaceC4850Ph interfaceC4850Ph) {
        this.A02 = new ArrayList(list.size());
        this.A01 = interfaceC4850Ph;
        Iterator<AbstractC34452D> it = list.iterator();
        while (it.hasNext()) {
            this.A02.add(new C5460Ze(it.next()));
        }
        this.A00 = new C34472F();
    }

    public final Bundle A02() {
        Bundle bundle = new Bundle();
        bundle.putByteArray(A00(0, 10, 28), C4567L8.A01(this.A00));
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(this.A02.size());
        Iterator<C5460Ze> it = this.A02.iterator();
        while (it.hasNext()) {
            Bundle bundle2 = it.next().A05();
            arrayList.add(bundle2);
        }
        bundle.putParcelableArrayList(A00(10, 5, 15), arrayList);
        return bundle;
    }

    public final C34472F A03() {
        return this.A00;
    }

    public final void A04() {
        this.A00.A03();
        Iterator<C5460Ze> it = this.A02.iterator();
        while (it.hasNext()) {
            it.next().A06();
        }
    }

    public final void A05() {
        this.A00.A02();
    }

    public final void A06(double d2, double d3) {
        if (d3 >= 0.0d) {
            this.A00.A05(d2, d3);
        }
        double A8B = this.A01.A8B();
        this.A00.A04(d2, A8B);
        Iterator<C5460Ze> it = this.A02.iterator();
        while (it.hasNext()) {
            it.next().A07(d2, A8B);
        }
    }
}

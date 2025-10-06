package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.api.BuildConfigApi;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: assets/audience_network.dex */
public final class YL implements InterfaceC05235u {
    public static byte[] A03;
    public static String[] A04 = {"Yyt8Jrp", "FvQHlihhdkZe9tXm7YLHdG4gIBqm", "h7ITXytSbKbsxwMfZDKdUPEvMsTrizAq", "0TuNzKSIMRKA8K3EzRQL94hbriXTa7QT", "ySuQOOQJHVodSpCznPaDLfXVVxuxvbGA", "XYB8XYCfCTfWBGtKG07Wi1HuHmIQx2qC", "71D0xe3tljOi7f3b0iOVOXaXnoSWhNo4", "dwdYeokke3ChTNA3vTF4hdqHGwVronGN"};
    public final R6 A01;
    public Set<InterfaceC05265x> A00 = new HashSet();
    public final List<InterfaceC05255w> A02 = new ArrayList();

    public static String A00(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A03, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] - i4) - 107);
        }
        return new String(copyOfRange);
    }

    public static void A02() {
        A03 = new byte[]{-72, -72, -67, 11, -46, -72, -67, 11, 41, 59, 59, 45, 60, 59};
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public synchronized void A03() {
        if (!this.A01.A90()) {
            BuildConfigApi.isDebug();
            return;
        }
        Set<InterfaceC05265x> A01 = A01(this.A01.A6b());
        if (!this.A00.equals(A01) && A01 != null) {
            this.A00 = A01;
            Iterator<InterfaceC05255w> it = this.A02.iterator();
            while (it.hasNext()) {
                it.next().A3Z();
            }
        }
        if (BuildConfigApi.isDebug()) {
            for (InterfaceC05265x interfaceC05265x : this.A00) {
                String.format(Locale.US, A00(0, 8, 45), interfaceC05265x.A84(), interfaceC05265x.getUrl());
            }
        }
    }

    static {
        A02();
    }

    public YL(InterfaceC0761Ge interfaceC0761Ge) {
        R6 A4e = interfaceC0761Ge.A4e(R7.A0B);
        this.A01 = A4e;
        A4e.A3N(new YM(this));
        A03();
    }

    public static Set<InterfaceC05265x> A01(JSONObject jSONObject) {
        YK A00;
        HashSet hashSet = new HashSet();
        JSONArray optJSONArray = jSONObject.optJSONArray(A00(8, 6, 93));
        if (optJSONArray == null) {
            return null;
        }
        for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
            JSONObject optJSONObject = optJSONArray.optJSONObject(i2);
            if (optJSONObject == null || (A00 = YK.A00(optJSONObject)) == null) {
                return null;
            }
            hashSet.add(A00);
            if (A04[1].length() == 21) {
                throw new RuntimeException();
            }
            String[] strArr = A04;
            strArr[6] = "2zeGpFgTpOohtr7xv9EhLTO87hKhrQIZ";
            strArr[3] = "Z45Lb0RXWpRaUi2IX7mXCACeVe5qt7dU";
        }
        return hashSet;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC05235u
    public final void A3L(InterfaceC05255w interfaceC05255w) {
        this.A02.add(interfaceC05255w);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC05235u
    public final synchronized Set<InterfaceC05265x> A5x() {
        return new HashSet(this.A00);
    }
}

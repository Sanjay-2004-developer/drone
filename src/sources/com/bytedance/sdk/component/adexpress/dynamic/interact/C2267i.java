package com.bytedance.sdk.component.adexpress.dynamic.interact;

import android.content.Context;
import com.bytedance.sdk.component.adexpress.C2172d;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget;
import com.bytedance.sdk.component.adexpress.dynamic.p169b.C2205g;

/* compiled from: InteractViewFactory.java */
/* renamed from: com.bytedance.sdk.component.adexpress.dynamic.interact.i */
/* loaded from: classes2.dex */
public class C2267i {
    /* renamed from: a */
    public static InterfaceC2265g m12125a(Context context, DynamicBaseWidget dynamicBaseWidget, C2205g c2205g, int i2, int i3, int i4, int i5) {
        String m11893K;
        if (context == null || dynamicBaseWidget == null || c2205g == null) {
            return null;
        }
        m11893K = c2205g.m11893K();
        m11893K.hashCode();
        switch (m11893K) {
            case "0":
                return new C2263e(context, dynamicBaseWidget, c2205g);
            case "2":
                return new C2261c(context, dynamicBaseWidget, c2205g);
            case "5":
                if (c2205g.m11894L() == 1) {
                    return new C2274p(context, dynamicBaseWidget, c2205g, c2205g.m11906X());
                }
                return new C2272n(context, dynamicBaseWidget, c2205g);
            case "6":
            case "11":
                return new C2270l(context, dynamicBaseWidget, c2205g);
            case "7":
            case "14":
                return new C2268j(context, dynamicBaseWidget, c2205g);
            case "8":
                return new C2269k(context, dynamicBaseWidget, c2205g);
            case "9":
            case "16":
                return new C2271m(context, dynamicBaseWidget, c2205g, m11893K, i2, i3, i5);
            case "10":
                return new C2262d(context, dynamicBaseWidget, c2205g);
            case "12":
                return new C2272n(context, dynamicBaseWidget, c2205g);
            case "13":
                return new C2274p(context, dynamicBaseWidget, c2205g);
            case "17":
            case "18":
                return new C2276r(context, dynamicBaseWidget, c2205g, m11893K, i4);
            case "20":
                return new C2260b(context, dynamicBaseWidget, c2205g);
            case "22":
                if (C2172d.m11569b()) {
                    return new C2273o(context, dynamicBaseWidget, c2205g);
                }
                return new C2275q(context, dynamicBaseWidget, c2205g);
            case "24":
                if (C2172d.m11569b()) {
                    return new C2253a(context, dynamicBaseWidget, c2205g);
                }
                return new C2273o(context, dynamicBaseWidget, c2205g);
            case "29":
                return new C2264f(context, dynamicBaseWidget, c2205g, i2, i3, i5);
            default:
                return null;
        }
    }
}

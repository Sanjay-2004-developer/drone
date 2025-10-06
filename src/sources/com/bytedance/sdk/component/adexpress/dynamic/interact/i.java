package com.bytedance.sdk.component.adexpress.dynamic.interact;

import android.content.Context;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget;

/* compiled from: InteractViewFactory.java */
/* loaded from: classes2.dex */
public class i {
    public static g a(Context context, DynamicBaseWidget dynamicBaseWidget, com.bytedance.sdk.component.adexpress.dynamic.b.g gVar, int i2, int i3, int i4, int i5) {
        String K;
        if (context == null || dynamicBaseWidget == null || gVar == null) {
            return null;
        }
        K = gVar.K();
        K.hashCode();
        switch (K) {
            case "0":
                return new e(context, dynamicBaseWidget, gVar);
            case "2":
                return new c(context, dynamicBaseWidget, gVar);
            case "5":
                if (gVar.L() == 1) {
                    return new p(context, dynamicBaseWidget, gVar, gVar.X());
                }
                return new n(context, dynamicBaseWidget, gVar);
            case "6":
            case "11":
                return new l(context, dynamicBaseWidget, gVar);
            case "7":
            case "14":
                return new j(context, dynamicBaseWidget, gVar);
            case "8":
                return new k(context, dynamicBaseWidget, gVar);
            case "9":
            case "16":
                return new m(context, dynamicBaseWidget, gVar, K, i2, i3, i5);
            case "10":
                return new d(context, dynamicBaseWidget, gVar);
            case "12":
                return new n(context, dynamicBaseWidget, gVar);
            case "13":
                return new p(context, dynamicBaseWidget, gVar);
            case "17":
            case "18":
                return new r(context, dynamicBaseWidget, gVar, K, i4);
            case "20":
                return new b(context, dynamicBaseWidget, gVar);
            case "22":
                if (com.bytedance.sdk.component.adexpress.d.b()) {
                    return new o(context, dynamicBaseWidget, gVar);
                }
                return new q(context, dynamicBaseWidget, gVar);
            case "24":
                if (com.bytedance.sdk.component.adexpress.d.b()) {
                    return new a(context, dynamicBaseWidget, gVar);
                }
                return new o(context, dynamicBaseWidget, gVar);
            case "29":
                return new f(context, dynamicBaseWidget, gVar, i2, i3, i5);
            default:
                return null;
        }
    }
}

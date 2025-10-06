package com.mbridge.msdk.dycreator.p323e;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import com.mbridge.msdk.dycreator.binding.C7435b;
import com.mbridge.msdk.foundation.tools.C7712aa;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

/* compiled from: CommUtil.java */
/* renamed from: com.mbridge.msdk.dycreator.e.c */
/* loaded from: classes3.dex */
public final class C7444c {
    /* renamed from: a */
    public static double m24754a(double d2, double d3, int i2) {
        if (i2 < 0) {
            return 1.0d;
        }
        try {
            return new BigDecimal(Double.toString(d2)).divide(new BigDecimal(Double.toString(d3)), i2, 4).doubleValue();
        } catch (Exception e2) {
            C7712aa.m26198d("CommUtil", e2.getMessage());
            return 1.0d;
        }
    }

    /* renamed from: a */
    public static int m24755a(Context context, float f2) {
        if (context == null) {
            return 0;
        }
        try {
            Resources resources = context.getResources();
            if (resources == null) {
                return 0;
            }
            return (int) ((f2 * resources.getDisplayMetrics().density) + 0.5f);
        } catch (Exception e2) {
            C7712aa.m26198d("CommUtil", e2.getMessage());
            return 0;
        }
    }

    /* renamed from: a */
    public static Map<String, String> m24756a(Context context, AttributeSet attributeSet) {
        HashMap hashMap = new HashMap();
        if (context != null && attributeSet != null) {
            int attributeCount = attributeSet.getAttributeCount();
            for (int i2 = 0; i2 < attributeCount; i2++) {
                String attributeName = attributeSet.getAttributeName(i2);
                if (!TextUtils.isEmpty(attributeName)) {
                    if (attributeName.equals("mbridge_data")) {
                        try {
                            hashMap.put("mbridgeData", C7443b.f19779a.get(attributeSet.getAttributeValue(i2).substring(8)));
                        } catch (Exception e2) {
                            e2.printStackTrace();
                        }
                    }
                    if (attributeName.equals("mbridge_click")) {
                        try {
                            hashMap.put("mbridgeAction", C7443b.f19779a.get(attributeSet.getAttributeValue(i2).substring(8)));
                        } catch (Exception e3) {
                            e3.printStackTrace();
                        }
                    }
                    if (attributeName.equals("mbridge_strategy")) {
                        try {
                            hashMap.put("mbridgeStrategy", C7443b.f19779a.get(attributeSet.getAttributeValue(i2).substring(8)));
                        } catch (Exception e4) {
                            e4.printStackTrace();
                        }
                    }
                    if (attributeName.equals("mbridge_effect")) {
                        try {
                            hashMap.put("mbridgeEffect", C7443b.f19779a.get(attributeSet.getAttributeValue(i2).substring(8)));
                        } catch (Exception e5) {
                            e5.printStackTrace();
                        }
                    }
                    if (attributeName.equals("mbridge_report")) {
                        try {
                            hashMap.put("mbridgeReport", attributeSet.getAttributeValue(i2));
                        } catch (Exception e6) {
                            e6.printStackTrace();
                        }
                    }
                }
            }
        }
        return hashMap;
    }

    /* renamed from: a */
    public static void m24758a(Map<String, String> map, View view) {
        if (map == null || view == null) {
            return;
        }
        if (map.containsKey("mbridgeData")) {
            C7435b.m24713a().m24724c(view);
        }
        if (map.containsKey("mbridgeAction")) {
            C7435b.m24713a().m24725d(view);
        }
        if (map.containsKey("mbridgeEffect")) {
            C7435b.m24713a().m24723b(view);
        }
        if (map.containsKey("mbridgeReport")) {
            C7435b.m24713a().m24720a(view);
        }
    }

    /* renamed from: a */
    public static Map<String, Boolean> m24757a(String str) {
        HashMap hashMap = new HashMap();
        if (!TextUtils.isEmpty(str)) {
            String[] split = str.split("\\|");
            if (split != null && split.length > 0) {
                for (String str2 : split) {
                    if (str2.equals("mbridgeAttached")) {
                        hashMap.put("mbridgeAttached", true);
                    }
                    if (str2.equals("mbridgeDetached")) {
                        hashMap.put("mbridgeDetached", true);
                    }
                }
            } else {
                if (str.equals("mbridgeAttached")) {
                    hashMap.put("mbridgeAttached", true);
                }
                if (str.equals("mbridgeDetached")) {
                    hashMap.put("mbridgeDetached", true);
                }
            }
        }
        return hashMap;
    }
}

package com.mbridge.msdk.dycreator.p323e;

import android.text.TextUtils;
import android.view.View;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.mbridge.msdk.dycreator.baseview.inter.InterBase;
import com.mbridge.msdk.dycreator.p324f.p325a.InterfaceC7450a;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.lang.reflect.Method;

/* compiled from: DYLogicUtil.java */
/* renamed from: com.mbridge.msdk.dycreator.e.d */
/* loaded from: classes3.dex */
public final class C7445d {
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static boolean m24762a(View view, InterfaceC7450a interfaceC7450a) {
        String[] split;
        if (view == 0) {
            return true;
        }
        try {
            if (!(view instanceof InterBase) || interfaceC7450a == null) {
                return true;
            }
            String actionDes = ((InterBase) view).getActionDes();
            if (TextUtils.isEmpty(actionDes) || (split = actionDes.split("\\|")) == null || split.length < 2 || TextUtils.isEmpty(split[0]) || !split[0].startsWith(CampaignEx.JSON_NATIVE_VIDEO_CLICK) || TextUtils.isEmpty(split[1]) || !split[1].equals("alecfc") || interfaceC7450a.getEffectData() == null) {
                return true;
            }
            return interfaceC7450a.getEffectData().isClickScreen();
        } catch (Exception e2) {
            e2.printStackTrace();
            return true;
        }
    }

    /* renamed from: a */
    public static void m24761a(String str, View view, boolean z) {
        if (view == null || !(view instanceof InterBase) || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            String[] split = str.split("\\|");
            if (split == null || split.length < 2 || TextUtils.isEmpty(split[0]) || !split[0].startsWith("visible") || TextUtils.isEmpty(split[1]) || !split[1].equals("parent") || !z) {
                return;
            }
            view.setVisibility(8);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: a */
    public static Object m24759a(Object obj, String str) {
        Method method;
        try {
            try {
                method = obj.getClass().getMethod(str, new Class[0]);
                if (method != null) {
                    try {
                        return method.invoke(obj, new Object[0]);
                    } catch (NoSuchMethodException unused) {
                        if (obj instanceof InterfaceC7450a) {
                            method = ((InterfaceC7450a) obj).getBindData().getClass().getMethod(str, new Class[0]);
                        }
                        if (method != null) {
                            return method.invoke(((InterfaceC7450a) obj).getBindData(), new Object[0]);
                        }
                        return null;
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        } catch (NoSuchMethodException unused2) {
            method = null;
        }
        return null;
    }

    /* renamed from: a */
    public static String m24760a(boolean z, int i2, String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        if (TextUtils.isEmpty(str2) || !str2.contains("zh")) {
            return str + " " + i2 + ApsMetricsDataMap.APSMETRICS_FIELD_SDK;
        }
        if (z) {
            return str + i2 + ApsMetricsDataMap.APSMETRICS_FIELD_SDK;
        }
        return i2 + "s " + str;
    }
}

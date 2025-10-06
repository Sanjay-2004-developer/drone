package com.mbridge.msdk.foundation.same.report;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.p312c.C7353e;
import org.json.JSONArray;

/* compiled from: DomainReport.java */
/* renamed from: com.mbridge.msdk.foundation.same.report.g */
/* loaded from: classes3.dex */
public class C7691g {

    /* renamed from: a */
    private static String f20955a = "DomainReport";

    /* renamed from: a */
    public static boolean m26024a(C7353e c7353e, String str) {
        if (c7353e == null) {
            return true;
        }
        try {
            if (TextUtils.isEmpty(str)) {
                return true;
            }
            int m24301aq = c7353e.m24301aq();
            JSONArray m24365w = c7353e.m24365w();
            JSONArray m24367x = c7353e.m24367x();
            if (m24367x != null) {
                for (int i2 = 0; i2 < m24367x.length(); i2++) {
                    if (str.contains(m24367x.getString(i2))) {
                        return false;
                    }
                }
            }
            if (m24301aq != 2) {
                return true;
            }
            if (m24365w != null) {
                for (int i3 = 0; i3 < m24365w.length(); i3++) {
                    if (str.contains(m24365w.getString(i3))) {
                        return true;
                    }
                }
            }
            return false;
        } catch (Exception e2) {
            C7712aa.m26198d(f20955a, e2.getMessage());
            return true;
        }
    }
}

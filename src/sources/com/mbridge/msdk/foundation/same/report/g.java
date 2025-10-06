package com.mbridge.msdk.foundation.same.report;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.tools.aa;
import org.json.JSONArray;

/* compiled from: DomainReport.java */
/* loaded from: classes3.dex */
public class g {

    /* renamed from: a, reason: collision with root package name */
    private static String f14046a = "DomainReport";

    public static boolean a(com.mbridge.msdk.c.e eVar, String str) {
        if (eVar == null) {
            return true;
        }
        try {
            if (TextUtils.isEmpty(str)) {
                return true;
            }
            int aq = eVar.aq();
            JSONArray w = eVar.w();
            JSONArray x = eVar.x();
            if (x != null) {
                for (int i2 = 0; i2 < x.length(); i2++) {
                    if (str.contains(x.getString(i2))) {
                        return false;
                    }
                }
            }
            if (aq != 2) {
                return true;
            }
            if (w != null) {
                for (int i3 = 0; i3 < w.length(); i3++) {
                    if (str.contains(w.getString(i3))) {
                        return true;
                    }
                }
            }
            return false;
        } catch (Exception e2) {
            aa.d(f14046a, e2.getMessage());
            return true;
        }
    }
}

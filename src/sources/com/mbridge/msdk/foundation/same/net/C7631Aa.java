package com.mbridge.msdk.foundation.same.net;

import android.os.Handler;
import android.os.Process;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.tools.C7746u;

/* renamed from: com.mbridge.msdk.foundation.same.net.Aa */
/* loaded from: classes3.dex */
public class C7631Aa {
    private static final String C_END = "_mv_end";
    private static final String C_START = "mv_channel_";

    /* renamed from: a */
    private static String f20636a = "";

    /* renamed from: b */
    public static String m25760b() {
        return null;
    }

    /* renamed from: b */
    private static void m25761b(String str) {
        String str2;
        Integer m25762c;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            str2 = C7746u.m26415b(str);
        } catch (Throwable th) {
            th.printStackTrace();
            str2 = null;
        }
        if (!TextUtils.isEmpty(str2) && str2.startsWith(C_START) && str2.endsWith(C_END) && (m25762c = m25762c(str2)) != null) {
            f20636a = String.valueOf(m25762c);
        } else {
            if (MBridgeConstans.DEBUG) {
                m25763g();
                throw new RuntimeException("please don't update this value");
            }
            f20636a = "";
        }
    }

    /* renamed from: c */
    private static Integer m25762c(String str) {
        Throwable th;
        Integer num;
        if (str == null) {
            return null;
        }
        int indexOf = str.indexOf(C_START);
        int indexOf2 = str.indexOf(C_END);
        if (indexOf == -1 || indexOf2 == -1 || indexOf2 <= indexOf) {
            return null;
        }
        try {
            num = Integer.valueOf(str.substring(indexOf + 11, indexOf2));
            try {
                if (num.intValue() > 0) {
                    return num;
                }
                return null;
            } catch (Throwable th2) {
                th = th2;
                th.printStackTrace();
                return num;
            }
        } catch (Throwable th3) {
            th = th3;
            num = null;
        }
    }

    /* renamed from: a */
    public static String m25759a() {
        return f20636a;
    }

    /* renamed from: g */
    private static void m25763g() {
        new Handler().postDelayed(new Runnable() { // from class: com.mbridge.msdk.foundation.same.net.Aa.1
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    Process.killProcess(Process.myPid());
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        }, 500L);
    }
}

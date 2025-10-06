package com.mbridge.msdk.out;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.same.net.C7631Aa;
import java.lang.reflect.Method;

/* loaded from: classes3.dex */
public class ChannelManager {
    public static void setChannel(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            C7631Aa c7631Aa = new C7631Aa();
            Method declaredMethod = c7631Aa.getClass().getDeclaredMethod("b", String.class);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(c7631Aa, str);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}

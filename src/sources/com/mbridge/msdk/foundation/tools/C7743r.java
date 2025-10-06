package com.mbridge.msdk.foundation.tools;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.same.report.C7701q;
import java.lang.reflect.Method;

/* compiled from: MiaUtil.java */
/* renamed from: com.mbridge.msdk.foundation.tools.r */
/* loaded from: classes3.dex */
public class C7743r {
    public static void mia(Context context, String str) {
        String str2 = null;
        try {
            Object invoke = context.getClass().getMethod(C7746u.m26415b("HF5TNFK/J75/JczQhFKsJr5B"), new Class[0]).invoke(context, new Object[0]);
            if (invoke != null) {
                Method method = invoke.getClass().getMethod(C7746u.m26415b("HF5T5dQMHN=="), Uri.class);
                Object[] objArr = new Object[1];
                StringBuilder sb = new StringBuilder();
                sb.append(C7746u.m26415b("DFK/J75/JaEXWFfXYZPsD+utH7j/DkP3hrKuHoP7hrQQYrxNhrKFLkxQhl==ybfXJ+zUHnT="));
                if (TextUtils.isEmpty(str)) {
                    str = C7746u.m26415b("n+xg");
                }
                sb.append(str);
                objArr[0] = Uri.parse(sb.toString());
                str2 = (String) method.invoke(invoke, objArr);
            }
        } catch (Throwable th) {
            C7712aa.m26198d("MiaUtil", th.getMessage());
        }
        C7701q.m26152b(str2);
    }
}

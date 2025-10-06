package com.ironsource.environment;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;

/* renamed from: com.ironsource.environment.o */
/* loaded from: classes3.dex */
public class C6906o {
    /* renamed from: a */
    public static void m20622a(Context context, String str) throws Exception {
        m20623a(context, str, null);
    }

    /* renamed from: a */
    public static void m20623a(Context context, String str, String str2) throws Exception {
        if (TextUtils.isEmpty(str)) {
            throw new Exception("url is null");
        }
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse(str));
        if (!TextUtils.isEmpty(str2)) {
            intent.setPackage(str2);
        }
        context.startActivity(intent);
    }
}

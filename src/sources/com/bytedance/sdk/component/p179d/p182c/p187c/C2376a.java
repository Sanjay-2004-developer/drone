package com.bytedance.sdk.component.p179d.p182c.p187c;

import android.graphics.BitmapFactory;

/* compiled from: FileUtil.java */
/* renamed from: com.bytedance.sdk.component.d.c.c.a */
/* loaded from: classes2.dex */
public class C2376a {
    /* renamed from: a */
    public static boolean m12640a(byte[] bArr) {
        if (bArr == null) {
            return false;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
        return options.outWidth > 0;
    }

    /* renamed from: b */
    public static boolean m12641b(byte[] bArr) {
        return bArr != null && bArr.length >= 3 && bArr[0] == 71 && bArr[1] == 73 && bArr[2] == 70;
    }
}

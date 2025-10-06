package com.mbridge.msdk.dycreator.p323e;

import android.util.Log;

/* compiled from: Logger.java */
/* renamed from: com.mbridge.msdk.dycreator.e.g */
/* loaded from: classes3.dex */
public final class C7448g {

    /* renamed from: a */
    public static boolean f19782a = false;

    /* renamed from: a */
    public static void m24768a(String str) {
        if (f19782a) {
            new SecurityManager();
            Log.e(new Throwable().getStackTrace()[1].getFileName(), str);
        }
    }
}

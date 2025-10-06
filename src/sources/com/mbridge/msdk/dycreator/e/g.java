package com.mbridge.msdk.dycreator.e;

import android.util.Log;

/* compiled from: Logger.java */
/* loaded from: classes3.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public static boolean f12974a = false;

    public static void a(String str) {
        if (f12974a) {
            new SecurityManager();
            Log.e(new Throwable().getStackTrace()[1].getFileName(), str);
        }
    }
}

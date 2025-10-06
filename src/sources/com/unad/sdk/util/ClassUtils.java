package com.unad.sdk.util;

/* loaded from: classes4.dex */
public final class ClassUtils {
    /* renamed from: a */
    public static boolean m29223a(String str) {
        try {
            Class.forName(str);
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }
}

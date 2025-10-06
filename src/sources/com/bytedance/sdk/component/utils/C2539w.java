package com.bytedance.sdk.component.utils;

import android.text.TextUtils;
import java.lang.reflect.Method;

/* compiled from: TTReflectUtils.java */
/* renamed from: com.bytedance.sdk.component.utils.w */
/* loaded from: classes2.dex */
public class C2539w {
    /* renamed from: a */
    public static Method m13563a(String str, String str2, Class<?>... clsArr) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return null;
        }
        try {
            Class<?> m13561a = m13561a(str);
            if (m13561a != null) {
                return m13561a.getMethod(str2, clsArr);
            }
            return null;
        } catch (Throwable th) {
            C2528l.m13472a("TTClassLoader", "get method: " + str + ", " + str2, th);
            return null;
        }
    }

    /* renamed from: a */
    public static Class<?> m13561a(String str) {
        try {
            try {
                try {
                    return Class.forName(str, true, m13562a());
                } catch (ClassNotFoundException unused) {
                    return Class.forName(str);
                }
            } catch (ClassNotFoundException unused2) {
                return null;
            }
        } catch (ClassNotFoundException unused3) {
            return Class.forName(str, true, C2539w.class.getClassLoader());
        }
    }

    /* renamed from: a */
    private static ClassLoader m13562a() {
        ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
        return contextClassLoader == null ? C2539w.class.getClassLoader() : contextClassLoader;
    }
}

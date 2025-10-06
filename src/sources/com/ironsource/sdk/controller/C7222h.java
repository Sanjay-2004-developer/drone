package com.ironsource.sdk.controller;

import android.webkit.JavascriptInterface;
import com.ironsource.sdk.controller.C7219f0;
import com.ironsource.sdk.utils.Logger;
import java.lang.reflect.Method;
import java.security.AccessControlException;

/* renamed from: com.ironsource.sdk.controller.h */
/* loaded from: classes3.dex */
class C7222h {

    /* renamed from: b */
    private static final String f18040b = "h";

    /* renamed from: a */
    private final C7219f0.v f18041a;

    C7222h(C7219f0.v vVar) {
        this.f18041a = vVar;
    }

    /* renamed from: a */
    void m23335a(String str) {
        C7219f0.v vVar = this.f18041a;
        if (vVar != null) {
            vVar.m23310b(str);
        }
    }

    /* renamed from: a */
    synchronized void m23336a(String str, String str2) throws Exception {
        if (this.f18041a == null) {
            Logger.m23806e(f18040b, "!!! nativeAPI == null !!!");
            return;
        }
        Method declaredMethod = C7219f0.v.class.getDeclaredMethod(str, String.class);
        if (declaredMethod.isAnnotationPresent(JavascriptInterface.class)) {
            declaredMethod.invoke(this.f18041a, str2);
        } else {
            throw new AccessControlException("Trying to access a private function: " + str);
        }
    }
}

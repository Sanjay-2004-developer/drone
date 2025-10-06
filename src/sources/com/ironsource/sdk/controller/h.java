package com.ironsource.sdk.controller;

import android.webkit.JavascriptInterface;
import com.ironsource.sdk.controller.f0;
import com.ironsource.sdk.utils.Logger;
import java.lang.reflect.Method;
import java.security.AccessControlException;

/* loaded from: classes3.dex */
class h {

    /* renamed from: b, reason: collision with root package name */
    private static final String f11464b = "h";

    /* renamed from: a, reason: collision with root package name */
    private final f0.v f11465a;

    h(f0.v vVar) {
        this.f11465a = vVar;
    }

    void a(String str) {
        f0.v vVar = this.f11465a;
        if (vVar != null) {
            vVar.b(str);
        }
    }

    synchronized void a(String str, String str2) throws Exception {
        if (this.f11465a == null) {
            Logger.e(f11464b, "!!! nativeAPI == null !!!");
            return;
        }
        Method declaredMethod = f0.v.class.getDeclaredMethod(str, String.class);
        if (declaredMethod.isAnnotationPresent(JavascriptInterface.class)) {
            declaredMethod.invoke(this.f11465a, str2);
        } else {
            throw new AccessControlException("Trying to access a private function: " + str);
        }
    }
}

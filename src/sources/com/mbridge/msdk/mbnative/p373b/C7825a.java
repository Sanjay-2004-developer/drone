package com.mbridge.msdk.mbnative.p373b;

import java.io.PrintWriter;
import java.io.StringWriter;

/* compiled from: NativeConst.java */
/* renamed from: com.mbridge.msdk.mbnative.b.a */
/* loaded from: classes3.dex */
public final class C7825a {
    /* renamed from: a */
    public static String m26837a(Exception exc) {
        if (exc == null) {
            return "";
        }
        StringWriter stringWriter = new StringWriter();
        exc.printStackTrace(new PrintWriter(stringWriter));
        return stringWriter.toString();
    }
}

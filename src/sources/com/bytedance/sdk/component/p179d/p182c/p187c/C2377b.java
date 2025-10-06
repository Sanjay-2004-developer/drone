package com.bytedance.sdk.component.p179d.p182c.p187c;

import java.io.Closeable;

/* compiled from: IOUtils.java */
/* renamed from: com.bytedance.sdk.component.d.c.c.b */
/* loaded from: classes2.dex */
public class C2377b {
    /* renamed from: a */
    public static void m12644a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e2) {
                throw e2;
            } catch (Exception unused) {
            }
        }
    }
}

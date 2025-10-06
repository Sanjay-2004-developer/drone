package com.mbridge.msdk.dycreator.binding;

/* compiled from: ViewDataFactory.java */
/* renamed from: com.mbridge.msdk.dycreator.binding.c */
/* loaded from: classes3.dex */
public final class C7436c {

    /* renamed from: a */
    private static volatile C7436c f19713a;

    private C7436c() {
    }

    /* renamed from: a */
    public static C7436c m24731a() {
        if (f19713a == null) {
            synchronized (C7436c.class) {
                if (f19713a == null) {
                    f19713a = new C7436c();
                }
            }
        }
        return f19713a;
    }
}

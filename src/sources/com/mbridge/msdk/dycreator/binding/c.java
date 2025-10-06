package com.mbridge.msdk.dycreator.binding;

/* compiled from: ViewDataFactory.java */
/* loaded from: classes3.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    private static volatile c f12905a;

    private c() {
    }

    public static c a() {
        if (f12905a == null) {
            synchronized (c.class) {
                if (f12905a == null) {
                    f12905a = new c();
                }
            }
        }
        return f12905a;
    }
}

package com.mbridge.msdk.dycreator.p319b;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* compiled from: DyError.java */
/* renamed from: com.mbridge.msdk.dycreator.b.a */
/* loaded from: classes3.dex */
public final class C7382a {

    /* renamed from: a */
    private int f19400a;

    /* renamed from: b */
    private String f19401b;

    public C7382a(EnumC7383b enumC7383b) {
        if (enumC7383b != null) {
            this.f19400a = enumC7383b.m24663a();
            this.f19401b = enumC7383b.m24664b();
        }
    }

    public C7382a(int i2, String str) {
        this.f19400a = i2;
        this.f19401b = str;
    }

    public final String toString() {
        return "DyError{errorCode=" + this.f19400a + AbstractJsonLexerKt.END_OBJ;
    }
}

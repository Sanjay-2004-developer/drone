package com.mbridge.msdk.dycreator.b;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* compiled from: DyError.java */
/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private int f12595a;

    /* renamed from: b, reason: collision with root package name */
    private String f12596b;

    public a(b bVar) {
        if (bVar != null) {
            this.f12595a = bVar.a();
            this.f12596b = bVar.b();
        }
    }

    public a(int i2, String str) {
        this.f12595a = i2;
        this.f12596b = str;
    }

    public final String toString() {
        return "DyError{errorCode=" + this.f12595a + AbstractJsonLexerKt.END_OBJ;
    }
}

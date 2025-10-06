package com.iab.omid.library.bigosg.b;

import com.ironsource.sdk.constants.a;

/* loaded from: classes3.dex */
public enum h {
    DEFINED_BY_JAVASCRIPT("definedByJavaScript"),
    UNSPECIFIED("unspecified"),
    LOADED(a.h.f11170r),
    BEGIN_TO_RENDER("beginToRender"),
    ONE_PIXEL("onePixel"),
    VIEWABLE("viewable"),
    AUDIBLE("audible"),
    OTHER("other");


    /* renamed from: i, reason: collision with root package name */
    private final String f8229i;

    h(String str) {
        this.f8229i = str;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f8229i;
    }
}

package com.mbridge.msdk.e.a;

import android.text.TextUtils;
import com.ironsource.sdk.constants.a;

/* compiled from: Header.java */
/* loaded from: classes3.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    private final String f13081a;

    /* renamed from: b, reason: collision with root package name */
    private final String f13082b;

    public g(String str, String str2) {
        this.f13081a = str;
        this.f13082b = str2;
    }

    public final String a() {
        return this.f13081a;
    }

    public final String b() {
        return this.f13082b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        g gVar = (g) obj;
        return TextUtils.equals(this.f13081a, gVar.f13081a) && TextUtils.equals(this.f13082b, gVar.f13082b);
    }

    public final int hashCode() {
        return (this.f13081a.hashCode() * 31) + this.f13082b.hashCode();
    }

    public final String toString() {
        return "Header[name=" + this.f13081a + ",value=" + this.f13082b + a.i.f11176e;
    }
}

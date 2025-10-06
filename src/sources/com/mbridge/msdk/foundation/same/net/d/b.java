package com.mbridge.msdk.foundation.same.net.d;

import android.text.TextUtils;
import com.ironsource.sdk.constants.a;

/* compiled from: Header.java */
/* loaded from: classes3.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    private final String f13824a;

    /* renamed from: b, reason: collision with root package name */
    private final String f13825b;

    public b(String str, String str2) {
        this.f13824a = str;
        this.f13825b = str2;
    }

    public final String a() {
        return this.f13824a;
    }

    public final String b() {
        return this.f13825b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        return TextUtils.equals(this.f13824a, bVar.f13824a) && TextUtils.equals(this.f13825b, bVar.f13825b);
    }

    public final int hashCode() {
        return (this.f13824a.hashCode() * 31) + this.f13825b.hashCode();
    }

    public final String toString() {
        return "Header[name=" + this.f13824a + ",value=" + this.f13825b + a.i.f11176e;
    }
}

package com.mbridge.msdk.foundation.same.net.p348d;

import android.text.TextUtils;
import com.ironsource.sdk.constants.C7198a;

/* compiled from: Header.java */
/* renamed from: com.mbridge.msdk.foundation.same.net.d.b */
/* loaded from: classes3.dex */
public final class C7642b {

    /* renamed from: a */
    private final String f20687a;

    /* renamed from: b */
    private final String f20688b;

    public C7642b(String str, String str2) {
        this.f20687a = str;
        this.f20688b = str2;
    }

    /* renamed from: a */
    public final String m25795a() {
        return this.f20687a;
    }

    /* renamed from: b */
    public final String m25796b() {
        return this.f20688b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C7642b c7642b = (C7642b) obj;
        return TextUtils.equals(this.f20687a, c7642b.f20687a) && TextUtils.equals(this.f20688b, c7642b.f20688b);
    }

    public final int hashCode() {
        return (this.f20687a.hashCode() * 31) + this.f20688b.hashCode();
    }

    public final String toString() {
        return "Header[name=" + this.f20687a + ",value=" + this.f20688b + C7198a.i.f17669e;
    }
}

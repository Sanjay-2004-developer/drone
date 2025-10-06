package com.mbridge.msdk.foundation.same.net.p349e;

import com.ironsource.sdk.constants.C7199b;
import com.mbridge.msdk.foundation.same.net.AbstractC7667j;
import com.mbridge.msdk.foundation.same.net.InterfaceC7643e;
import com.mbridge.msdk.foundation.tools.C7712aa;
import java.io.UnsupportedEncodingException;

/* compiled from: JsonRequest.java */
/* renamed from: com.mbridge.msdk.foundation.same.net.e.e */
/* loaded from: classes3.dex */
public abstract class AbstractC7648e<T> extends AbstractC7667j<T> {

    /* renamed from: c */
    private static final String f20705c = "e";

    /* renamed from: d */
    private final String f20706d;

    public AbstractC7648e(int i2, String str, String str2, InterfaceC7643e<T> interfaceC7643e) {
        super(i2, str, interfaceC7643e);
        this.f20706d = str2;
    }

    public AbstractC7648e(int i2, String str, String str2, InterfaceC7643e<T> interfaceC7643e, boolean z) {
        super(i2, str, interfaceC7643e, z);
        this.f20706d = str2;
    }

    @Override // com.mbridge.msdk.foundation.same.net.AbstractC7667j
    /* renamed from: f */
    public final byte[] mo25808f() {
        try {
            String str = this.f20706d;
            if (str == null) {
                return null;
            }
            return str.getBytes(C7199b.f17716L);
        } catch (UnsupportedEncodingException unused) {
            C7712aa.m26198d(f20705c, "Unsupported Encoding while trying to get the bytes of " + this.f20706d + " using utf-8");
            return null;
        }
    }
}

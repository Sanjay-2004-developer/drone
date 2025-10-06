package com.mbridge.msdk.mbsignalcommon.base;

import android.net.Uri;
import android.text.TextUtils;
import com.mbridge.msdk.click.C7361b;
import com.mbridge.msdk.foundation.controller.C7535b;

/* compiled from: IntentFilter.java */
/* renamed from: com.mbridge.msdk.mbsignalcommon.base.c */
/* loaded from: classes3.dex */
public final class C7863c implements InterfaceC7861a {
    @Override // com.mbridge.msdk.mbsignalcommon.base.InterfaceC7861a
    /* renamed from: a */
    public final boolean mo27017a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String scheme = Uri.parse(str).getScheme();
        if (TextUtils.isEmpty(scheme) || !scheme.equals("intent")) {
            return false;
        }
        return C7361b.m24536d(C7535b.m25216d().m25238g(), str);
    }
}

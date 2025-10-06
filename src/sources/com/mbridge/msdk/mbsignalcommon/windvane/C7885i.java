package com.mbridge.msdk.mbsignalcommon.windvane;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.mbridge.msdk.mbsignalcommon.p380c.C7866a;
import java.util.regex.Pattern;

/* compiled from: WindVaneSignalCommunication.java */
/* renamed from: com.mbridge.msdk.mbsignalcommon.windvane.i */
/* loaded from: classes3.dex */
public final class C7885i implements Handler.Callback, InterfaceC7879c {

    /* renamed from: a */
    protected Pattern f21945a;

    /* renamed from: b */
    protected String f21946b;

    /* renamed from: d */
    protected Context f21948d;

    /* renamed from: e */
    protected WindVaneWebView f21949e;

    /* renamed from: c */
    protected final int f21947c = 1;

    /* renamed from: f */
    protected Handler f21950f = new Handler(Looper.getMainLooper(), this);

    public C7885i(Context context) {
        this.f21948d = context;
    }

    @Override // com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC7879c
    /* renamed from: a */
    public final void mo27068a(WindVaneWebView windVaneWebView) {
        this.f21949e = windVaneWebView;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x006f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0070  */
    @Override // com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC7879c
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void mo27070b(java.lang.String r8) {
        /*
            r7 = this;
            boolean r0 = android.text.TextUtils.isEmpty(r8)
            if (r0 == 0) goto L7
            return
        L7:
            r0 = 2
            r1 = 0
            r2 = 1
            if (r8 != 0) goto Ld
            goto L6c
        Ld:
            com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView r3 = r7.f21949e
            com.mbridge.msdk.mbsignalcommon.windvane.a r3 = com.mbridge.msdk.mbsignalcommon.mraid.C7872c.m27053a(r3, r8)
            if (r3 == 0) goto L1a
            com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView r8 = r7.f21949e
            r3.f21918a = r8
            goto L6d
        L1a:
            java.util.regex.Pattern r3 = r7.f21945a
            java.util.regex.Matcher r8 = r3.matcher(r8)
            boolean r3 = r8.matches()
            if (r3 == 0) goto L6c
            com.mbridge.msdk.mbsignalcommon.windvane.a r3 = new com.mbridge.msdk.mbsignalcommon.windvane.a
            r3.<init>()
            int r4 = r8.groupCount()
            r5 = 5
            if (r4 < r5) goto L38
            java.lang.String r5 = r8.group(r5)
            r3.f21923f = r5
        L38:
            r5 = 3
            if (r4 < r5) goto L6c
            java.lang.String r4 = r8.group(r2)
            r3.f21921d = r4
            java.lang.String r4 = r8.group(r0)
            r3.f21924g = r4
            java.lang.String r8 = r8.group(r5)
            r3.f21922e = r8
            java.util.HashMap<java.lang.String, java.lang.String> r8 = com.mbridge.msdk.mbsignalcommon.base.C7865e.f21871k
            if (r8 == 0) goto L67
            java.util.HashMap<java.lang.String, java.lang.String> r8 = com.mbridge.msdk.mbsignalcommon.base.C7865e.f21871k
            java.lang.String r4 = r3.f21922e
            boolean r8 = r8.containsKey(r4)
            if (r8 == 0) goto L67
            java.util.HashMap<java.lang.String, java.lang.String> r8 = com.mbridge.msdk.mbsignalcommon.base.C7865e.f21871k
            java.lang.String r4 = r3.f21922e
            java.lang.Object r8 = r8.get(r4)
            java.lang.String r8 = (java.lang.String) r8
            r3.f21922e = r8
        L67:
            com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView r8 = r7.f21949e
            r3.f21918a = r8
            goto L6d
        L6c:
            r3 = r1
        L6d:
            if (r3 != 0) goto L70
            return
        L70:
            com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView r8 = r3.f21918a
            if (r8 != 0) goto L75
            goto L7d
        L75:
            com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView r8 = r3.f21918a
            java.lang.String r1 = r3.f21921d
            java.lang.Object r1 = r8.getJsObject(r1)
        L7d:
            if (r1 != 0) goto L80
            goto Lc9
        L80:
            android.content.Context r8 = r7.f21948d     // Catch: java.lang.Exception -> Lc0 com.mbridge.msdk.mbsignalcommon.p380c.C7866a.b.a -> Lc5
            java.lang.ClassLoader r8 = r8.getClassLoader()     // Catch: java.lang.Exception -> Lc0 com.mbridge.msdk.mbsignalcommon.p380c.C7866a.b.a -> Lc5
            java.lang.Class r4 = r1.getClass()     // Catch: java.lang.Exception -> Lc0 com.mbridge.msdk.mbsignalcommon.p380c.C7866a.b.a -> Lc5
            java.lang.String r4 = r4.getName()     // Catch: java.lang.Exception -> Lc0 com.mbridge.msdk.mbsignalcommon.p380c.C7866a.b.a -> Lc5
            com.mbridge.msdk.mbsignalcommon.c.a$c r8 = com.mbridge.msdk.mbsignalcommon.p380c.C7866a.m27021a(r8, r4)     // Catch: java.lang.Exception -> Lc0 com.mbridge.msdk.mbsignalcommon.p380c.C7866a.b.a -> Lc5
            java.lang.String r4 = r3.f21922e     // Catch: java.lang.Exception -> Lc0 com.mbridge.msdk.mbsignalcommon.p380c.C7866a.b.a -> Lc5
            java.lang.Class[] r0 = new java.lang.Class[r0]     // Catch: java.lang.Exception -> Lc0 com.mbridge.msdk.mbsignalcommon.p380c.C7866a.b.a -> Lc5
            java.lang.Class<java.lang.Object> r5 = java.lang.Object.class
            r6 = 0
            r0[r6] = r5     // Catch: java.lang.Exception -> Lc0 com.mbridge.msdk.mbsignalcommon.p380c.C7866a.b.a -> Lc5
            java.lang.Class<java.lang.String> r5 = java.lang.String.class
            r0[r2] = r5     // Catch: java.lang.Exception -> Lc0 com.mbridge.msdk.mbsignalcommon.p380c.C7866a.b.a -> Lc5
            com.mbridge.msdk.mbsignalcommon.c.a$d r8 = r8.m27027a(r4, r0)     // Catch: java.lang.Exception -> Lc0 com.mbridge.msdk.mbsignalcommon.p380c.C7866a.b.a -> Lc5
            r8.m27029a()     // Catch: java.lang.Exception -> Lc0 com.mbridge.msdk.mbsignalcommon.p380c.C7866a.b.a -> Lc5
            if (r1 == 0) goto Lc9
            boolean r0 = r1 instanceof com.mbridge.msdk.mbsignalcommon.windvane.AbstractC7884h     // Catch: java.lang.Exception -> Lc0 com.mbridge.msdk.mbsignalcommon.p380c.C7866a.b.a -> Lc5
            if (r0 == 0) goto Lc9
            r3.f21919b = r1     // Catch: java.lang.Exception -> Lc0 com.mbridge.msdk.mbsignalcommon.p380c.C7866a.b.a -> Lc5
            r3.f21920c = r8     // Catch: java.lang.Exception -> Lc0 com.mbridge.msdk.mbsignalcommon.p380c.C7866a.b.a -> Lc5
            r3.f21919b = r1     // Catch: java.lang.Exception -> Lc0 com.mbridge.msdk.mbsignalcommon.p380c.C7866a.b.a -> Lc5
            android.os.Message r8 = android.os.Message.obtain()     // Catch: java.lang.Exception -> Lc0 com.mbridge.msdk.mbsignalcommon.p380c.C7866a.b.a -> Lc5
            r8.what = r2     // Catch: java.lang.Exception -> Lc0 com.mbridge.msdk.mbsignalcommon.p380c.C7866a.b.a -> Lc5
            r8.obj = r3     // Catch: java.lang.Exception -> Lc0 com.mbridge.msdk.mbsignalcommon.p380c.C7866a.b.a -> Lc5
            android.os.Handler r0 = r7.f21950f     // Catch: java.lang.Exception -> Lc0 com.mbridge.msdk.mbsignalcommon.p380c.C7866a.b.a -> Lc5
            r0.sendMessage(r8)     // Catch: java.lang.Exception -> Lc0 com.mbridge.msdk.mbsignalcommon.p380c.C7866a.b.a -> Lc5
            goto Lc9
        Lc0:
            r8 = move-exception
            r8.printStackTrace()
            goto Lc9
        Lc5:
            r8 = move-exception
            r8.printStackTrace()
        Lc9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.mbsignalcommon.windvane.C7885i.mo27070b(java.lang.String):void");
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        C7877a c7877a = (C7877a) message.obj;
        if (c7877a == null) {
            return false;
        }
        try {
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        if (message.what != 1) {
            return false;
        }
        Object obj = c7877a.f21919b;
        C7866a.d dVar = c7877a.f21920c;
        Object[] objArr = new Object[2];
        objArr[0] = c7877a;
        objArr[1] = TextUtils.isEmpty(c7877a.f21923f) ? JsonUtils.EMPTY_JSON : c7877a.f21923f;
        dVar.m27028a(obj, objArr);
        return true;
    }

    @Override // com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC7879c
    /* renamed from: a */
    public final boolean mo27069a(String str) {
        if (!C7886j.m27084a(str)) {
            return false;
        }
        this.f21945a = C7886j.m27085b(str);
        this.f21946b = str;
        return true;
    }
}

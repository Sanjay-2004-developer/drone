package com.mbridge.msdk.dycreator.p323e;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.mbridge.msdk.dycreator.p318a.C7380b;
import java.io.File;

/* compiled from: InflaterUtil.java */
/* renamed from: com.mbridge.msdk.dycreator.e.f */
/* loaded from: classes3.dex */
public class C7447f {

    /* renamed from: a */
    private static volatile C7447f f19780a;

    /* renamed from: b */
    private C7380b f19781b;

    /* renamed from: a */
    public static C7447f m24765a(Context context) {
        if (f19780a == null) {
            synchronized (C7447f.class) {
                if (f19780a == null) {
                    f19780a = new C7447f(context.getApplicationContext());
                }
            }
        }
        return f19780a;
    }

    private C7447f(Context context) {
        this.f19781b = null;
        C7380b m24649a = C7380b.m24649a();
        this.f19781b = m24649a;
        m24649a.m24654a(context, "");
    }

    /* renamed from: a */
    public final View m24767a(String str) {
        if (new File(str).exists()) {
            return this.f19781b.m24662f(str);
        }
        return null;
    }

    /* renamed from: a */
    public final View m24766a(ViewGroup viewGroup, String str) {
        if (viewGroup != null && !TextUtils.isEmpty(str)) {
            if (viewGroup.getId() == str.hashCode()) {
                return viewGroup;
            }
            int childCount = viewGroup.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = viewGroup.getChildAt(i2);
                if (childAt.getId() == str.hashCode()) {
                    return childAt;
                }
                if (childAt instanceof ViewGroup) {
                    m24766a((ViewGroup) childAt, str);
                }
            }
        }
        return null;
    }
}

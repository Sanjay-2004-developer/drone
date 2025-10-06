package com.ironsource.sdk.handlers;

import android.app.Activity;
import android.content.Context;
import com.ironsource.sdk.agent.C7193b;
import com.ironsource.sdk.controller.C7219f0;
import com.ironsource.sdk.data.C7246d;
import com.ironsource.sdk.utils.C7292b;

/* renamed from: com.ironsource.sdk.handlers.a */
/* loaded from: classes3.dex */
public class C7260a {

    /* renamed from: a */
    public static C7260a f18400a;

    /* renamed from: com.ironsource.sdk.handlers.a$a */
    static /* synthetic */ class a {

        /* renamed from: a */
        static final /* synthetic */ int[] f18401a;

        static {
            int[] iArr = new int[C7246d.a.values().length];
            f18401a = iArr;
            try {
                iArr[C7246d.a.None.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f18401a[C7246d.a.Device.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f18401a[C7246d.a.Controller.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* renamed from: a */
    public static C7260a m23577a() {
        C7260a c7260a = f18400a;
        return c7260a == null ? new C7260a() : c7260a;
    }

    /* renamed from: a */
    public boolean m23578a(Activity activity) {
        if (a.f18401a[C7292b.m23826e().m23831b().ordinal()] != 3) {
            return false;
        }
        try {
            C7219f0 c7219f0 = (C7219f0) C7193b.m22987b((Context) activity).mo22999a().m23385i();
            if (c7219f0 == null) {
                return true;
            }
            c7219f0.m23286k("back");
            return true;
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }
}

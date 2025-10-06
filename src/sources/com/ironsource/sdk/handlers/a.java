package com.ironsource.sdk.handlers;

import android.app.Activity;
import android.content.Context;
import com.ironsource.sdk.controller.f0;
import com.ironsource.sdk.data.d;
import com.ironsource.sdk.utils.b;

/* loaded from: classes3.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public static a f11824a;

    /* renamed from: com.ironsource.sdk.handlers.a$a, reason: collision with other inner class name */
    static /* synthetic */ class C0247a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f11825a;

        static {
            int[] iArr = new int[d.a.values().length];
            f11825a = iArr;
            try {
                iArr[d.a.None.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11825a[d.a.Device.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11825a[d.a.Controller.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static a a() {
        a aVar = f11824a;
        return aVar == null ? new a() : aVar;
    }

    public boolean a(Activity activity) {
        if (C0247a.f11825a[b.e().b().ordinal()] != 3) {
            return false;
        }
        try {
            f0 f0Var = (f0) com.ironsource.sdk.agent.b.b((Context) activity).a().i();
            if (f0Var == null) {
                return true;
            }
            f0Var.k("back");
            return true;
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }
}

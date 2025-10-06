package com.bytedance.sdk.component.utils;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;

/* compiled from: ResourceHelp.java */
/* renamed from: com.bytedance.sdk.component.utils.s */
/* loaded from: classes2.dex */
public final class C2535s {

    /* renamed from: a */
    private static String f8727a;

    /* renamed from: b */
    private static Resources f8728b;

    /* renamed from: c */
    private static Context f8729c;

    /* renamed from: a */
    public static void m13525a(String str) {
        f8727a = str;
    }

    /* renamed from: b */
    private static String m13527b(Context context) {
        if (f8727a == null) {
            f8727a = context.getPackageName();
        }
        return f8727a;
    }

    /* renamed from: a */
    private static int m13522a(Context context, String str, String str2) {
        if (f8728b == null) {
            f8728b = context.getResources();
        }
        return f8728b.getIdentifier(str, str2, m13527b(context));
    }

    /* renamed from: a */
    public static String m13523a(Context context, String str) {
        Context context2 = f8729c;
        if (context2 == null) {
            return context.getResources().getString(m13526b(context, str));
        }
        return context2.getResources().getString(m13526b(f8729c, str));
    }

    /* renamed from: a */
    public static void m13524a(Context context) {
        f8729c = context;
    }

    /* renamed from: b */
    public static int m13526b(Context context, String str) {
        return m13522a(context, str, "string");
    }

    /* renamed from: c */
    public static Drawable m13528c(Context context, String str) {
        return context.getResources().getDrawable(m13529d(context, str));
    }

    /* renamed from: d */
    public static int m13529d(Context context, String str) {
        return m13522a(context, str, "drawable");
    }

    /* renamed from: e */
    public static int m13530e(Context context, String str) {
        return m13522a(context, str, "id");
    }

    /* renamed from: f */
    public static int m13531f(Context context, String str) {
        return m13522a(context, str, TtmlNode.TAG_STYLE);
    }

    /* renamed from: g */
    public static int m13532g(Context context, String str) {
        return m13522a(context, str, "dimen");
    }

    /* renamed from: h */
    public static int m13533h(Context context, String str) {
        return context.getResources().getColor(m13534i(context, str));
    }

    /* renamed from: i */
    public static int m13534i(Context context, String str) {
        return m13522a(context, str, "color");
    }

    /* renamed from: j */
    public static int m13535j(Context context, String str) {
        return m13522a(context, str, "anim");
    }

    /* renamed from: k */
    public static int m13536k(Context context, String str) {
        return m13522a(context, str, "integer");
    }

    /* renamed from: l */
    public static int m13537l(Context context, String str) {
        return context.getResources().getInteger(m13536k(context, str));
    }
}

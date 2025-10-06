package com.bytedance.sdk.component.utils;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;

/* compiled from: ResourceHelp.java */
/* loaded from: classes2.dex */
public final class s {

    /* renamed from: a, reason: collision with root package name */
    private static String f4029a;

    /* renamed from: b, reason: collision with root package name */
    private static Resources f4030b;

    /* renamed from: c, reason: collision with root package name */
    private static Context f4031c;

    public static void a(String str) {
        f4029a = str;
    }

    private static String b(Context context) {
        if (f4029a == null) {
            f4029a = context.getPackageName();
        }
        return f4029a;
    }

    private static int a(Context context, String str, String str2) {
        if (f4030b == null) {
            f4030b = context.getResources();
        }
        return f4030b.getIdentifier(str, str2, b(context));
    }

    public static String a(Context context, String str) {
        Context context2 = f4031c;
        if (context2 == null) {
            return context.getResources().getString(b(context, str));
        }
        return context2.getResources().getString(b(f4031c, str));
    }

    public static void a(Context context) {
        f4031c = context;
    }

    public static int b(Context context, String str) {
        return a(context, str, "string");
    }

    public static Drawable c(Context context, String str) {
        return context.getResources().getDrawable(d(context, str));
    }

    public static int d(Context context, String str) {
        return a(context, str, "drawable");
    }

    public static int e(Context context, String str) {
        return a(context, str, "id");
    }

    public static int f(Context context, String str) {
        return a(context, str, TtmlNode.TAG_STYLE);
    }

    public static int g(Context context, String str) {
        return a(context, str, "dimen");
    }

    public static int h(Context context, String str) {
        return context.getResources().getColor(i(context, str));
    }

    public static int i(Context context, String str) {
        return a(context, str, "color");
    }

    public static int j(Context context, String str) {
        return a(context, str, "anim");
    }

    public static int k(Context context, String str) {
        return a(context, str, "integer");
    }

    public static int l(Context context, String str) {
        return context.getResources().getInteger(k(context, str));
    }
}

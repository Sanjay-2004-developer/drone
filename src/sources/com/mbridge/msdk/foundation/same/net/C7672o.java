package com.mbridge.msdk.foundation.same.net;

import android.content.Context;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.same.net.p349e.C7645b;

/* compiled from: VolleyManager.java */
/* renamed from: com.mbridge.msdk.foundation.same.net.o */
/* loaded from: classes3.dex */
public final class C7672o {

    /* renamed from: d */
    private static C7672o f20843d;

    /* renamed from: a */
    private C7668k f20844a;

    /* renamed from: b */
    private C7668k f20845b;

    /* renamed from: c */
    private C7645b f20846c;

    private C7672o() {
    }

    /* renamed from: a */
    public static void m25902a(Context context) {
        if (f20843d == null) {
            C7672o c7672o = new C7672o();
            f20843d = c7672o;
            c7672o.f20844a = new C7668k(context.getApplicationContext());
            f20843d.f20846c = new C7645b(m25904b(), 3);
        }
    }

    /* renamed from: b */
    public static void m25905b(AbstractC7667j abstractC7667j) {
        m25904b().m25890a(abstractC7667j);
    }

    /* renamed from: b */
    private static C7668k m25904b() {
        C7672o c7672o = f20843d;
        if (c7672o != null) {
            C7668k c7668k = c7672o.f20844a;
            if (c7668k != null) {
                return c7668k;
            }
            c7672o.f20844a = new C7668k(C7535b.m25216d().m25238g());
            return f20843d.f20844a;
        }
        C7672o c7672o2 = new C7672o();
        f20843d = c7672o2;
        if (c7672o2.f20844a == null) {
            c7672o2.f20844a = new C7668k(C7535b.m25216d().m25238g());
        }
        return f20843d.f20844a;
    }

    /* renamed from: a */
    public static C7645b m25901a() {
        C7672o c7672o = f20843d;
        if (c7672o != null) {
            C7645b c7645b = c7672o.f20846c;
            if (c7645b != null) {
                return c7645b;
            }
            c7672o.f20846c = new C7645b(m25904b(), 3);
            return f20843d.f20846c;
        }
        C7672o c7672o2 = new C7672o();
        f20843d = c7672o2;
        if (c7672o2.f20846c == null) {
            c7672o2.f20846c = new C7645b(m25904b(), 3);
        }
        return f20843d.f20846c;
    }

    /* renamed from: a */
    public static void m25903a(AbstractC7667j abstractC7667j) {
        C7672o c7672o = f20843d;
        if (c7672o != null) {
            if (c7672o.f20845b == null) {
                c7672o.f20845b = new C7668k(C7535b.m25216d().m25238g(), null);
            }
        } else {
            C7672o c7672o2 = new C7672o();
            f20843d = c7672o2;
            if (c7672o2.f20845b == null) {
                c7672o2.f20845b = new C7668k(C7535b.m25216d().m25238g(), null);
            }
        }
        f20843d.f20845b.m25890a(abstractC7667j);
    }
}

package com.ironsource.sdk.Events;

import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.sdk.constants.C7199b;

/* renamed from: com.ironsource.sdk.Events.h */
/* loaded from: classes3.dex */
public class C7179h {

    /* renamed from: a */
    public static a f17165a = new a(2001, m22897a("initsdk"));

    /* renamed from: b */
    public static a f17166b = new a(2026, m22897a("sdkrecoverstart"));

    /* renamed from: c */
    public static a f17167c = new a(2002, m22897a("createcontrollerweb"));

    /* renamed from: d */
    public static a f17168d = new a(2003, m22897a("createcontrollernative"));

    /* renamed from: e */
    public static a f17169e = new a(2004, m22897a("controllerstageready"));

    /* renamed from: f */
    public static a f17170f = new a(2005, m22897a("loadad"));

    /* renamed from: g */
    public static a f17171g = new a(2006, m22897a("loadadfailed"));

    /* renamed from: h */
    public static a f17172h = new a(2007, m22897a("initproduct"));

    /* renamed from: i */
    public static a f17173i = new a(2008, m22897a("initproductfailed"));

    /* renamed from: j */
    public static a f17174j = new a(2009, m22897a("loadproduct"));

    /* renamed from: k */
    public static a f17175k = new a(2010, m22897a("parseadmfailed"));

    /* renamed from: l */
    public static a f17176l = new a(2011, m22897a("loadadsuccess"));

    /* renamed from: m */
    public static a f17177m = new a(2027, m22897a("destroyproduct"));

    /* renamed from: n */
    public static a f17178n = new a(2030, m22897a("registerad"));

    /* renamed from: o */
    public static a f17179o = new a(2013, m22897a("controllerfailed"));

    /* renamed from: p */
    public static a f17180p = new a(2015, m22897a("appendnativefeaturesdatafailed"));

    /* renamed from: q */
    public static a f17181q = new a(2016, m22897a("adunitcouldnotloadtowebview"));

    /* renamed from: r */
    public static a f17182r = new a(2017, m22897a("webviewcleanupfailed"));

    /* renamed from: s */
    public static a f17183s = new a(2018, m22897a("removewebviewfailed"));

    /* renamed from: t */
    public static a f17184t = new a(IronSourceConstants.IS_INSTANCE_COLLECT_TOKEN, m22897a("banneralreadydestroyed"));

    /* renamed from: u */
    public static a f17185u = new a(IronSourceConstants.IS_INSTANCE_COLLECT_TOKEN_SUCCESS, m22897a("fialedregactlifecycle"));

    /* renamed from: v */
    public static a f17186v = new a(IronSourceConstants.IS_INSTANCE_COLLECT_TOKEN_FAILED, m22897a("loadcontrollerhtml"));

    /* renamed from: w */
    public static a f17187w = new a(IronSourceConstants.IS_INSTANCE_COLLECT_TOKEN_TIMED_OUT, m22897a("controllerhtmlsuccess"));

    /* renamed from: x */
    public static a f17188x = new a(2024, m22897a("controllerhtmlfailed"));

    /* renamed from: y */
    public static a f17189y = new a(2025, m22897a("webviewcrashrpg"));

    /* renamed from: z */
    public static a f17190z = new a(2031, m22897a("getorientationcalled"));

    /* renamed from: com.ironsource.sdk.Events.h$a */
    public static class a {

        /* renamed from: a */
        String f17191a;

        /* renamed from: b */
        int f17192b;

        a(int i2, String str) {
            this.f17192b = i2;
            this.f17191a = str;
        }
    }

    /* renamed from: a */
    static String m22897a(String str) {
        return C7199b.f17726c + str;
    }
}

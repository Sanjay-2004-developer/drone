package com.ironsource.sdk.Events;

import com.ironsource.mediationsdk.utils.IronSourceConstants;

/* loaded from: classes3.dex */
public class h {

    /* renamed from: a, reason: collision with root package name */
    public static a f10849a = new a(2001, a("initsdk"));

    /* renamed from: b, reason: collision with root package name */
    public static a f10850b = new a(2026, a("sdkrecoverstart"));

    /* renamed from: c, reason: collision with root package name */
    public static a f10851c = new a(2002, a("createcontrollerweb"));

    /* renamed from: d, reason: collision with root package name */
    public static a f10852d = new a(2003, a("createcontrollernative"));

    /* renamed from: e, reason: collision with root package name */
    public static a f10853e = new a(2004, a("controllerstageready"));

    /* renamed from: f, reason: collision with root package name */
    public static a f10854f = new a(2005, a("loadad"));

    /* renamed from: g, reason: collision with root package name */
    public static a f10855g = new a(2006, a("loadadfailed"));

    /* renamed from: h, reason: collision with root package name */
    public static a f10856h = new a(2007, a("initproduct"));

    /* renamed from: i, reason: collision with root package name */
    public static a f10857i = new a(2008, a("initproductfailed"));

    /* renamed from: j, reason: collision with root package name */
    public static a f10858j = new a(2009, a("loadproduct"));

    /* renamed from: k, reason: collision with root package name */
    public static a f10859k = new a(2010, a("parseadmfailed"));

    /* renamed from: l, reason: collision with root package name */
    public static a f10860l = new a(2011, a("loadadsuccess"));

    /* renamed from: m, reason: collision with root package name */
    public static a f10861m = new a(2027, a("destroyproduct"));

    /* renamed from: n, reason: collision with root package name */
    public static a f10862n = new a(2030, a("registerad"));

    /* renamed from: o, reason: collision with root package name */
    public static a f10863o = new a(2013, a("controllerfailed"));

    /* renamed from: p, reason: collision with root package name */
    public static a f10864p = new a(2015, a("appendnativefeaturesdatafailed"));

    /* renamed from: q, reason: collision with root package name */
    public static a f10865q = new a(2016, a("adunitcouldnotloadtowebview"));

    /* renamed from: r, reason: collision with root package name */
    public static a f10866r = new a(2017, a("webviewcleanupfailed"));

    /* renamed from: s, reason: collision with root package name */
    public static a f10867s = new a(2018, a("removewebviewfailed"));
    public static a t = new a(IronSourceConstants.IS_INSTANCE_COLLECT_TOKEN, a("banneralreadydestroyed"));
    public static a u = new a(IronSourceConstants.IS_INSTANCE_COLLECT_TOKEN_SUCCESS, a("fialedregactlifecycle"));
    public static a v = new a(IronSourceConstants.IS_INSTANCE_COLLECT_TOKEN_FAILED, a("loadcontrollerhtml"));
    public static a w = new a(IronSourceConstants.IS_INSTANCE_COLLECT_TOKEN_TIMED_OUT, a("controllerhtmlsuccess"));
    public static a x = new a(2024, a("controllerhtmlfailed"));
    public static a y = new a(2025, a("webviewcrashrpg"));
    public static a z = new a(2031, a("getorientationcalled"));

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        String f10868a;

        /* renamed from: b, reason: collision with root package name */
        int f10869b;

        a(int i2, String str) {
            this.f10869b = i2;
            this.f10868a = str;
        }
    }

    static String a(String str) {
        return com.ironsource.sdk.constants.b.f11194c + str;
    }
}

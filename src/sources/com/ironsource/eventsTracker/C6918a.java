package com.ironsource.eventsTracker;

import android.util.Pair;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.ironsource.eventsTracker.a */
/* loaded from: classes3.dex */
public final class C6918a {

    /* renamed from: a */
    private String f14917a;

    /* renamed from: b */
    private boolean f14918b;

    /* renamed from: c */
    private String f14919c;

    /* renamed from: d */
    private InterfaceC6921d f14920d;

    /* renamed from: e */
    private boolean f14921e;

    /* renamed from: f */
    private ArrayList<Pair<String, String>> f14922f;

    /* renamed from: com.ironsource.eventsTracker.a$a */
    public static class a {

        /* renamed from: a */
        private String f14923a;

        /* renamed from: d */
        private InterfaceC6921d f14926d;

        /* renamed from: b */
        private boolean f14924b = false;

        /* renamed from: c */
        private String f14925c = "POST";

        /* renamed from: e */
        private boolean f14927e = false;

        /* renamed from: f */
        private ArrayList<Pair<String, String>> f14928f = new ArrayList<>();

        public a(String str) {
            this.f14923a = "";
            if (str == null || str.isEmpty()) {
                return;
            }
            this.f14923a = str;
        }

        /* renamed from: a */
        public a m20666a(Pair<String, String> pair) {
            this.f14928f.add(pair);
            return this;
        }

        /* renamed from: a */
        public a m20667a(InterfaceC6921d interfaceC6921d) {
            this.f14926d = interfaceC6921d;
            return this;
        }

        /* renamed from: a */
        public a m20668a(List<Pair<String, String>> list) {
            this.f14928f.addAll(list);
            return this;
        }

        /* renamed from: a */
        public a m20669a(boolean z) {
            this.f14927e = z;
            return this;
        }

        /* renamed from: a */
        public C6918a m20670a() {
            return new C6918a(this);
        }

        /* renamed from: b */
        public a m20671b() {
            this.f14925c = "GET";
            return this;
        }

        /* renamed from: b */
        public a m20672b(boolean z) {
            this.f14924b = z;
            return this;
        }

        /* renamed from: c */
        public a m20673c() {
            this.f14925c = "POST";
            return this;
        }
    }

    C6918a(a aVar) {
        this.f14921e = false;
        this.f14917a = aVar.f14923a;
        this.f14918b = aVar.f14924b;
        this.f14919c = aVar.f14925c;
        this.f14920d = aVar.f14926d;
        this.f14921e = aVar.f14927e;
        if (aVar.f14928f != null) {
            this.f14922f = new ArrayList<>(aVar.f14928f);
        }
    }

    /* renamed from: a */
    public boolean m20654a() {
        return this.f14918b;
    }

    /* renamed from: b */
    public String m20655b() {
        return this.f14917a;
    }

    /* renamed from: c */
    public InterfaceC6921d m20656c() {
        return this.f14920d;
    }

    /* renamed from: d */
    public ArrayList<Pair<String, String>> m20657d() {
        return new ArrayList<>(this.f14922f);
    }

    /* renamed from: e */
    public String m20658e() {
        return this.f14919c;
    }

    /* renamed from: f */
    public boolean m20659f() {
        return this.f14921e;
    }
}

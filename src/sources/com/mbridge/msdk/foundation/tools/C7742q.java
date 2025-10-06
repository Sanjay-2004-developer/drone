package com.mbridge.msdk.foundation.tools;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.ironsource.mediationsdk.metadata.C7069a;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.p344f.C7630b;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: MIMManager.java */
/* renamed from: com.mbridge.msdk.foundation.tools.q */
/* loaded from: classes3.dex */
public final class C7742q {

    /* renamed from: d */
    private static volatile String f21192d;

    /* renamed from: a */
    private CopyOnWriteArrayList<CampaignEx> f21193a;

    /* renamed from: b */
    private volatile b f21194b;

    /* renamed from: c */
    private final AtomicBoolean f21195c;

    /* renamed from: e */
    private volatile Boolean f21196e;

    /* renamed from: f */
    private CampaignEx f21197f;

    /* renamed from: g */
    private int f21198g;

    /* renamed from: h */
    private Context f21199h;

    private C7742q() {
        this.f21198g = 0;
        this.f21193a = new CopyOnWriteArrayList<>();
        this.f21195c = new AtomicBoolean(false);
    }

    /* renamed from: a */
    public static C7742q m26394a() {
        return a.f21216a;
    }

    /* renamed from: a */
    public final void m26403a(CampaignEx campaignEx) {
        try {
            if (this.f21196e == null || campaignEx == null || !this.f21196e.booleanValue()) {
                return;
            }
            this.f21197f = campaignEx;
            this.f21193a.add(campaignEx);
        } catch (Exception e2) {
            C7712aa.m26198d("MIMManager", e2.getMessage());
        }
    }

    /* renamed from: b */
    public final void m26405b(CampaignEx campaignEx) {
        try {
            if (this.f21196e == null || campaignEx == null || !this.f21196e.booleanValue()) {
                return;
            }
            this.f21197f = null;
            try {
                this.f21193a.remove(campaignEx);
            } catch (Exception e2) {
                C7712aa.m26192a("MIMManager", e2.getMessage());
            }
        } catch (Exception e3) {
            C7712aa.m26198d("MIMManager", e3.getMessage());
        }
    }

    /* renamed from: b */
    final CampaignEx m26404b() {
        return this.f21197f;
    }

    /* renamed from: c */
    public final void m26406c() {
        this.f21198g++;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: d */
    public final void m26407d() {
        int i2 = this.f21198g - 1;
        this.f21198g = i2;
        if (i2 <= 0) {
            Context context = this.f21199h;
            if (this.f21194b == null || context == null) {
                return;
            }
            try {
                try {
                    context.unregisterReceiver(this.f21194b);
                } catch (Exception e2) {
                    C7712aa.m26192a("MIMManager", e2.getMessage());
                }
            } finally {
                this.f21197f = null;
                this.f21193a.clear();
                this.f21193a = null;
                this.f21194b = null;
                this.f21199h = null;
            }
        }
    }

    /* renamed from: a */
    public final void m26402a(final Context context) {
        this.f21199h = context;
        C7630b.m25751a().execute(new Runnable() { // from class: com.mbridge.msdk.foundation.tools.q.1
            @Override // java.lang.Runnable
            public final void run() {
                if (C7742q.this.f21195c.compareAndSet(false, true)) {
                    try {
                        C7742q c7742q = C7742q.this;
                        c7742q.f21196e = c7742q.m26401g();
                    } catch (Exception e2) {
                        C7712aa.m26192a("MIMManager", e2.getMessage());
                    }
                    if (C7742q.this.f21196e == null || !C7742q.this.f21196e.booleanValue() || context == null) {
                        return;
                    }
                    try {
                        C7742q.this.f21194b = new b();
                        IntentFilter intentFilter = new IntentFilter();
                        intentFilter.addAction(C7746u.m26415b("DFKwWgtuDkKwLZPwD+z8H+N/xj26Vjcdx5KyVj5GxVN="));
                        intentFilter.addAction(C7746u.m26415b("DFKwWgtuDkKwLZPwD+z8H+N/xj26Vjcdx5KanjKnxVN="));
                        intentFilter.addAction(C7746u.m26415b("DFKwWgtuDkKwLZPwD+z8H+N/xjQZxVfV+T2SZVe6V2xS5c5n"));
                        context.registerReceiver(C7742q.this.f21194b, intentFilter);
                    } catch (Exception e3) {
                        C7712aa.m26192a("MIMManager", e3.getMessage());
                    }
                }
            }
        });
    }

    /* renamed from: e */
    public final Boolean m26408e() {
        return this.f21196e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public Boolean m26401g() {
        Cursor cursor;
        Context m25238g = C7535b.m25216d().m25238g();
        Boolean bool = null;
        if (m25238g != null) {
            try {
                if (m25238g.getContentResolver() != null) {
                    try {
                        cursor = m25238g.getContentResolver().query(Uri.parse(C7746u.m26415b("DFK/J75/JaEXWFfXYZP9LkcXYk3/YkcBLF5TWgSBYbHuH75BW3xuhr5UJj2tLkeNhrKFLkxQhl==")), null, null, null, null);
                    } catch (Exception unused) {
                        cursor = null;
                    }
                    if (cursor != null) {
                        while (cursor.moveToNext()) {
                            try {
                                String string = cursor.getString(cursor.getColumnIndex("support"));
                                if (!TextUtils.isEmpty(string) && !string.equalsIgnoreCase("null") && (string.equalsIgnoreCase("false") || string.equalsIgnoreCase(C7069a.f16126e))) {
                                    bool = Boolean.valueOf(Boolean.parseBoolean(string));
                                }
                            } catch (Exception e2) {
                                C7712aa.m26192a("MIMManager", e2.getMessage());
                            }
                            try {
                                f21192d = cursor.getString(cursor.getColumnIndex("detailStyle"));
                            } catch (Exception e3) {
                                C7712aa.m26192a("MIMManager", e3.getMessage());
                            }
                        }
                        try {
                            cursor.close();
                        } catch (Exception e4) {
                            C7712aa.m26192a("MIMManager", e4.getMessage());
                        }
                    }
                }
            } catch (Exception e5) {
                C7712aa.m26198d("MIMManager", e5.getMessage());
            }
        }
        return bool;
    }

    /* renamed from: f */
    public final String m26409f() {
        try {
            return f21192d == null ? "" : String.format("[%s]", f21192d);
        } catch (Exception unused) {
            return "";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: MIMManager.java */
    /* renamed from: com.mbridge.msdk.foundation.tools.q$a */
    static final class a {

        /* renamed from: a */
        private static final C7742q f21216a = new C7742q();
    }

    /* compiled from: MIMManager.java */
    /* renamed from: com.mbridge.msdk.foundation.tools.q$b */
    private static class b extends BroadcastReceiver {
        private b() {
        }

        /* JADX WARN: Removed duplicated region for block: B:32:0x0083 A[Catch: Exception -> 0x00a8, TryCatch #0 {Exception -> 0x00a8, blocks: (B:12:0x0033, B:15:0x003a, B:17:0x004b, B:21:0x0052, B:24:0x005d, B:32:0x0083, B:33:0x008a, B:36:0x006f, B:38:0x0075, B:39:0x007b), top: B:11:0x0033 }] */
        @Override // android.content.BroadcastReceiver
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void onReceive(final android.content.Context r9, android.content.Intent r10) {
            /*
                r8 = this;
                java.lang.String r0 = r10.getAction()
                boolean r1 = android.text.TextUtils.isEmpty(r0)
                if (r1 == 0) goto Lb
                return
            Lb:
                java.lang.String r1 = "DFKwWgtuDkKwLZPwD+z8H+N/xj26Vjcdx5KyVj5GxVN="
                java.lang.String r1 = com.mbridge.msdk.foundation.tools.C7746u.m26415b(r1)
                boolean r1 = r0.equals(r1)
                if (r1 == 0) goto L19
                goto Lb2
            L19:
                java.lang.String r1 = "DFKwWgtuDkKwLZPwD+z8H+N/xj26Vjcdx5KanjKnxVN="
                java.lang.String r1 = com.mbridge.msdk.foundation.tools.C7746u.m26415b(r1)
                boolean r1 = r0.equals(r1)
                if (r1 == 0) goto L27
                goto Lb2
            L27:
                java.lang.String r1 = "DFKwWgtuDkKwLZPwD+z8H+N/xjQZxVfV+T2SZVe6V2xS5c5n"
                java.lang.String r1 = com.mbridge.msdk.foundation.tools.C7746u.m26415b(r1)
                boolean r0 = r0.equals(r1)
                if (r0 == 0) goto Lb2
                android.os.Bundle r10 = r10.getExtras()     // Catch: java.lang.Exception -> La8
                if (r10 != 0) goto L3a
                return
            L3a:
                java.lang.String r0 = "statusCode"
                r1 = -1
                int r7 = r10.getInt(r0, r1)     // Catch: java.lang.Exception -> La8
                java.lang.String r0 = "packageName"
                java.lang.String r2 = ""
                java.lang.String r10 = r10.getString(r0, r2)     // Catch: java.lang.Exception -> La8
                if (r7 == r1) goto La7
                boolean r0 = android.text.TextUtils.isEmpty(r10)     // Catch: java.lang.Exception -> La8
                if (r0 == 0) goto L52
                goto La7
            L52:
                com.mbridge.msdk.foundation.tools.q r0 = com.mbridge.msdk.foundation.tools.C7742q.a.m26410a()     // Catch: java.lang.Exception -> La8
                com.mbridge.msdk.foundation.entity.CampaignEx r10 = com.mbridge.msdk.foundation.tools.C7742q.m26391a(r0, r10)     // Catch: java.lang.Exception -> La8
                if (r10 != 0) goto L5d
                return
            L5d:
                com.mbridge.msdk.foundation.tools.q r0 = com.mbridge.msdk.foundation.tools.C7742q.a.m26410a()     // Catch: java.lang.Exception -> La8
                r1 = 3001(0xbb9, float:4.205E-42)
                if (r7 == r1) goto L7b
                r1 = 3002(0xbba, float:4.207E-42)
                if (r7 == r1) goto L75
                r1 = 3008(0xbc0, float:4.215E-42)
                if (r7 == r1) goto L6f
                r10 = 0
                goto L81
            L6f:
                com.mbridge.msdk.foundation.tools.q$2 r1 = new com.mbridge.msdk.foundation.tools.q$2     // Catch: java.lang.Exception -> La8
                r1.<init>()     // Catch: java.lang.Exception -> La8
                goto L80
            L75:
                com.mbridge.msdk.foundation.tools.q$3 r1 = new com.mbridge.msdk.foundation.tools.q$3     // Catch: java.lang.Exception -> La8
                r1.<init>()     // Catch: java.lang.Exception -> La8
                goto L80
            L7b:
                com.mbridge.msdk.foundation.tools.q$4 r1 = new com.mbridge.msdk.foundation.tools.q$4     // Catch: java.lang.Exception -> La8
                r1.<init>()     // Catch: java.lang.Exception -> La8
            L80:
                r10 = r1
            L81:
                if (r10 == 0) goto L8a
                java.util.concurrent.ThreadPoolExecutor r0 = com.mbridge.msdk.foundation.same.p344f.C7630b.m25751a()     // Catch: java.lang.Exception -> La8
                r0.execute(r10)     // Catch: java.lang.Exception -> La8
            L8a:
                com.mbridge.msdk.foundation.tools.q r3 = com.mbridge.msdk.foundation.tools.C7742q.a.m26410a()     // Catch: java.lang.Exception -> La8
                java.lang.String r5 = "dm_page_status"
                com.mbridge.msdk.foundation.tools.q r10 = com.mbridge.msdk.foundation.tools.C7742q.a.m26410a()     // Catch: java.lang.Exception -> La8
                com.mbridge.msdk.foundation.entity.CampaignEx r6 = r10.m26404b()     // Catch: java.lang.Exception -> La8
                java.util.concurrent.ThreadPoolExecutor r10 = com.mbridge.msdk.foundation.same.p344f.C7630b.m25751a()     // Catch: java.lang.Exception -> La8
                com.mbridge.msdk.foundation.tools.q$5 r0 = new com.mbridge.msdk.foundation.tools.q$5     // Catch: java.lang.Exception -> La8
                r2 = r0
                r4 = r9
                r2.<init>()     // Catch: java.lang.Exception -> La8
                r10.execute(r0)     // Catch: java.lang.Exception -> La8
                goto Lb2
            La7:
                return
            La8:
                r9 = move-exception
                java.lang.String r10 = "MIMManager"
                java.lang.String r9 = r9.getMessage()
                com.mbridge.msdk.foundation.tools.C7712aa.m26198d(r10, r9)
            Lb2:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.tools.C7742q.b.onReceive(android.content.Context, android.content.Intent):void");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public CampaignEx m26392a(String str) {
        try {
            CampaignEx campaignEx = this.f21197f;
            if (campaignEx != null && TextUtils.equals(campaignEx.getPackageName(), str)) {
                return this.f21197f;
            }
            CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList = this.f21193a;
            if (copyOnWriteArrayList == null || copyOnWriteArrayList.size() <= 0) {
                return null;
            }
            Iterator<CampaignEx> it = this.f21193a.iterator();
            while (it.hasNext()) {
                CampaignEx next = it.next();
                if (next != null && TextUtils.equals(next.getPackageName(), str)) {
                    return next;
                }
            }
            return null;
        } catch (Exception e2) {
            C7712aa.m26198d("MIMManager", e2.getMessage());
            return null;
        }
    }
}

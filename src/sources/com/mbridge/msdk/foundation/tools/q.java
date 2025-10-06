package com.mbridge.msdk.foundation.tools;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: MIMManager.java */
/* loaded from: classes3.dex */
public final class q {

    /* renamed from: d, reason: collision with root package name */
    private static volatile String f14278d;

    /* renamed from: a, reason: collision with root package name */
    private CopyOnWriteArrayList<CampaignEx> f14279a;

    /* renamed from: b, reason: collision with root package name */
    private volatile b f14280b;

    /* renamed from: c, reason: collision with root package name */
    private final AtomicBoolean f14281c;

    /* renamed from: e, reason: collision with root package name */
    private volatile Boolean f14282e;

    /* renamed from: f, reason: collision with root package name */
    private CampaignEx f14283f;

    /* renamed from: g, reason: collision with root package name */
    private int f14284g;

    /* renamed from: h, reason: collision with root package name */
    private Context f14285h;

    private q() {
        this.f14284g = 0;
        this.f14279a = new CopyOnWriteArrayList<>();
        this.f14281c = new AtomicBoolean(false);
    }

    public static q a() {
        return a.f14302a;
    }

    public final void a(CampaignEx campaignEx) {
        try {
            if (this.f14282e == null || campaignEx == null || !this.f14282e.booleanValue()) {
                return;
            }
            this.f14283f = campaignEx;
            this.f14279a.add(campaignEx);
        } catch (Exception e2) {
            aa.d("MIMManager", e2.getMessage());
        }
    }

    public final void b(CampaignEx campaignEx) {
        try {
            if (this.f14282e == null || campaignEx == null || !this.f14282e.booleanValue()) {
                return;
            }
            this.f14283f = null;
            try {
                this.f14279a.remove(campaignEx);
            } catch (Exception e2) {
                aa.a("MIMManager", e2.getMessage());
            }
        } catch (Exception e3) {
            aa.d("MIMManager", e3.getMessage());
        }
    }

    final CampaignEx b() {
        return this.f14283f;
    }

    public final void c() {
        this.f14284g++;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d() {
        int i2 = this.f14284g - 1;
        this.f14284g = i2;
        if (i2 <= 0) {
            Context context = this.f14285h;
            if (this.f14280b == null || context == null) {
                return;
            }
            try {
                try {
                    context.unregisterReceiver(this.f14280b);
                } catch (Exception e2) {
                    aa.a("MIMManager", e2.getMessage());
                }
            } finally {
                this.f14283f = null;
                this.f14279a.clear();
                this.f14279a = null;
                this.f14280b = null;
                this.f14285h = null;
            }
        }
    }

    public final void a(final Context context) {
        this.f14285h = context;
        com.mbridge.msdk.foundation.same.f.b.a().execute(new Runnable() { // from class: com.mbridge.msdk.foundation.tools.q.1
            @Override // java.lang.Runnable
            public final void run() {
                if (q.this.f14281c.compareAndSet(false, true)) {
                    try {
                        q qVar = q.this;
                        qVar.f14282e = qVar.g();
                    } catch (Exception e2) {
                        aa.a("MIMManager", e2.getMessage());
                    }
                    if (q.this.f14282e == null || !q.this.f14282e.booleanValue() || context == null) {
                        return;
                    }
                    try {
                        q.this.f14280b = new b();
                        IntentFilter intentFilter = new IntentFilter();
                        intentFilter.addAction(u.b("DFKwWgtuDkKwLZPwD+z8H+N/xj26Vjcdx5KyVj5GxVN="));
                        intentFilter.addAction(u.b("DFKwWgtuDkKwLZPwD+z8H+N/xj26Vjcdx5KanjKnxVN="));
                        intentFilter.addAction(u.b("DFKwWgtuDkKwLZPwD+z8H+N/xjQZxVfV+T2SZVe6V2xS5c5n"));
                        context.registerReceiver(q.this.f14280b, intentFilter);
                    } catch (Exception e3) {
                        aa.a("MIMManager", e3.getMessage());
                    }
                }
            }
        });
    }

    public final Boolean e() {
        return this.f14282e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Boolean g() {
        Cursor cursor;
        Context g2 = com.mbridge.msdk.foundation.controller.b.d().g();
        Boolean bool = null;
        if (g2 != null) {
            try {
                if (g2.getContentResolver() != null) {
                    try {
                        cursor = g2.getContentResolver().query(Uri.parse(u.b("DFK/J75/JaEXWFfXYZP9LkcXYk3/YkcBLF5TWgSBYbHuH75BW3xuhr5UJj2tLkeNhrKFLkxQhl==")), null, null, null, null);
                    } catch (Exception unused) {
                        cursor = null;
                    }
                    if (cursor != null) {
                        while (cursor.moveToNext()) {
                            try {
                                String string = cursor.getString(cursor.getColumnIndex("support"));
                                if (!TextUtils.isEmpty(string) && !string.equalsIgnoreCase("null") && (string.equalsIgnoreCase("false") || string.equalsIgnoreCase(com.ironsource.mediationsdk.metadata.a.f10009e))) {
                                    bool = Boolean.valueOf(Boolean.parseBoolean(string));
                                }
                            } catch (Exception e2) {
                                aa.a("MIMManager", e2.getMessage());
                            }
                            try {
                                f14278d = cursor.getString(cursor.getColumnIndex("detailStyle"));
                            } catch (Exception e3) {
                                aa.a("MIMManager", e3.getMessage());
                            }
                        }
                        try {
                            cursor.close();
                        } catch (Exception e4) {
                            aa.a("MIMManager", e4.getMessage());
                        }
                    }
                }
            } catch (Exception e5) {
                aa.d("MIMManager", e5.getMessage());
            }
        }
        return bool;
    }

    public final String f() {
        try {
            return f14278d == null ? "" : String.format("[%s]", f14278d);
        } catch (Exception unused) {
            return "";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: MIMManager.java */
    static final class a {

        /* renamed from: a, reason: collision with root package name */
        private static final q f14302a = new q();
    }

    /* compiled from: MIMManager.java */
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
                java.lang.String r1 = com.mbridge.msdk.foundation.tools.u.b(r1)
                boolean r1 = r0.equals(r1)
                if (r1 == 0) goto L19
                goto Lb2
            L19:
                java.lang.String r1 = "DFKwWgtuDkKwLZPwD+z8H+N/xj26Vjcdx5KanjKnxVN="
                java.lang.String r1 = com.mbridge.msdk.foundation.tools.u.b(r1)
                boolean r1 = r0.equals(r1)
                if (r1 == 0) goto L27
                goto Lb2
            L27:
                java.lang.String r1 = "DFKwWgtuDkKwLZPwD+z8H+N/xjQZxVfV+T2SZVe6V2xS5c5n"
                java.lang.String r1 = com.mbridge.msdk.foundation.tools.u.b(r1)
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
                com.mbridge.msdk.foundation.tools.q r0 = com.mbridge.msdk.foundation.tools.q.a.a()     // Catch: java.lang.Exception -> La8
                com.mbridge.msdk.foundation.entity.CampaignEx r10 = com.mbridge.msdk.foundation.tools.q.a(r0, r10)     // Catch: java.lang.Exception -> La8
                if (r10 != 0) goto L5d
                return
            L5d:
                com.mbridge.msdk.foundation.tools.q r0 = com.mbridge.msdk.foundation.tools.q.a.a()     // Catch: java.lang.Exception -> La8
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
                java.util.concurrent.ThreadPoolExecutor r0 = com.mbridge.msdk.foundation.same.f.b.a()     // Catch: java.lang.Exception -> La8
                r0.execute(r10)     // Catch: java.lang.Exception -> La8
            L8a:
                com.mbridge.msdk.foundation.tools.q r3 = com.mbridge.msdk.foundation.tools.q.a.a()     // Catch: java.lang.Exception -> La8
                java.lang.String r5 = "dm_page_status"
                com.mbridge.msdk.foundation.tools.q r10 = com.mbridge.msdk.foundation.tools.q.a.a()     // Catch: java.lang.Exception -> La8
                com.mbridge.msdk.foundation.entity.CampaignEx r6 = r10.b()     // Catch: java.lang.Exception -> La8
                java.util.concurrent.ThreadPoolExecutor r10 = com.mbridge.msdk.foundation.same.f.b.a()     // Catch: java.lang.Exception -> La8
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
                com.mbridge.msdk.foundation.tools.aa.d(r10, r9)
            Lb2:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.tools.q.b.onReceive(android.content.Context, android.content.Intent):void");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public CampaignEx a(String str) {
        try {
            CampaignEx campaignEx = this.f14283f;
            if (campaignEx != null && TextUtils.equals(campaignEx.getPackageName(), str)) {
                return this.f14283f;
            }
            CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList = this.f14279a;
            if (copyOnWriteArrayList == null || copyOnWriteArrayList.size() <= 0) {
                return null;
            }
            Iterator<CampaignEx> it = this.f14279a.iterator();
            while (it.hasNext()) {
                CampaignEx next = it.next();
                if (next != null && TextUtils.equals(next.getPackageName(), str)) {
                    return next;
                }
            }
            return null;
        } catch (Exception e2) {
            aa.d("MIMManager", e2.getMessage());
            return null;
        }
    }
}

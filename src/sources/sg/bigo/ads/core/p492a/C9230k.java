package sg.bigo.ads.core.p492a;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import sg.bigo.ads.common.p465f.C9060c;
import sg.bigo.ads.common.p470k.C9080a;
import sg.bigo.ads.common.utils.C9118c;
import sg.bigo.ads.common.utils.C9132q;

/* renamed from: sg.bigo.ads.core.a.k */
/* loaded from: classes4.dex */
public final class C9230k extends BroadcastReceiver {

    /* renamed from: a */
    private static final long f27213a = TimeUnit.SECONDS.toMillis(3);

    /* renamed from: b */
    private static volatile C9230k f27214b;

    /* renamed from: c */
    private static C9220a f27215c;

    /* renamed from: d */
    private final List<a> f27216d = new ArrayList();

    /* renamed from: e */
    private final Set<String> f27217e = new HashSet();

    /* renamed from: sg.bigo.ads.core.a.k$a */
    public interface a {
        /* renamed from: a */
        void mo31013a(String str, long j2);

        /* renamed from: a */
        void mo31014a(String str, long j2, long j3);

        /* renamed from: b */
        void mo31016b(String str, long j2);
    }

    /* renamed from: sg.bigo.ads.core.a.k$b */
    static class b implements Runnable {

        /* renamed from: a */
        private final Set<String> f27221a;

        /* renamed from: b */
        private final String f27222b;

        private b(Set<String> set, String str) {
            this.f27221a = set;
            this.f27222b = str;
        }

        /* synthetic */ b(Set set, String str, byte b2) {
            this(set, str);
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f27221a.remove(this.f27222b);
        }
    }

    /* renamed from: a */
    private void m31032a(Context context, String str) {
        long m30713e = C9118c.m30713e(context, str);
        long m30714f = C9118c.m30714f(context, str);
        if (m30713e == 0) {
            m30713e = System.currentTimeMillis();
        }
        C9080a.m30531a(0, 3, "InstReceiver", "handler inst, " + str + " inst, inst_ts=" + m30713e + ", update_ts=" + m30714f);
        if (m30713e == m30714f || m30714f == 0) {
            synchronized (this.f27216d) {
                for (a aVar : this.f27216d) {
                    if (aVar != null) {
                        aVar.mo31013a(str, m30713e);
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004a A[Catch: all -> 0x0087, TryCatch #1 {, blocks: (B:4:0x0003, B:6:0x0009, B:8:0x001f, B:10:0x0029, B:11:0x002d, B:12:0x0040, B:14:0x004a, B:15:0x0051, B:17:0x005b, B:18:0x0062, B:19:0x0031, B:21:0x003b, B:22:0x0075, B:23:0x0079, B:33:0x0086, B:25:0x007a, B:26:0x0081), top: B:3:0x0003, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005b A[Catch: all -> 0x0087, TryCatch #1 {, blocks: (B:4:0x0003, B:6:0x0009, B:8:0x001f, B:10:0x0029, B:11:0x002d, B:12:0x0040, B:14:0x004a, B:15:0x0051, B:17:0x005b, B:18:0x0062, B:19:0x0031, B:21:0x003b, B:22:0x0075, B:23:0x0079, B:33:0x0086, B:25:0x007a, B:26:0x0081), top: B:3:0x0003, inners: #0 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static synchronized void m31033a(android.content.Context r3, sg.bigo.ads.core.p492a.C9230k.a r4, sg.bigo.ads.core.p492a.C9220a r5) {
        /*
            java.lang.Class<sg.bigo.ads.core.a.k> r0 = sg.bigo.ads.core.p492a.C9230k.class
            monitor-enter(r0)
            sg.bigo.ads.core.p492a.C9230k.f27215c = r5     // Catch: java.lang.Throwable -> L87
            sg.bigo.ads.core.a.k r5 = sg.bigo.ads.core.p492a.C9230k.f27214b     // Catch: java.lang.Throwable -> L87
            if (r5 != 0) goto L75
            sg.bigo.ads.core.a.k r5 = new sg.bigo.ads.core.a.k     // Catch: java.lang.Throwable -> L87
            r5.<init>()     // Catch: java.lang.Throwable -> L87
            sg.bigo.ads.core.p492a.C9230k.f27214b = r5     // Catch: java.lang.Throwable -> L87
            android.content.IntentFilter r5 = new android.content.IntentFilter     // Catch: java.lang.Throwable -> L87
            r5.<init>()     // Catch: java.lang.Throwable -> L87
            sg.bigo.ads.core.a.a r1 = sg.bigo.ads.core.p492a.C9230k.f27215c     // Catch: java.lang.Throwable -> L87
            java.lang.String r1 = r1.f27132a     // Catch: java.lang.Throwable -> L87
            boolean r1 = sg.bigo.ads.common.utils.C9118c.m30708a(r3, r1)     // Catch: java.lang.Throwable -> L87
            if (r1 == 0) goto L31
            sg.bigo.ads.core.a.a r1 = sg.bigo.ads.core.p492a.C9230k.f27215c     // Catch: java.lang.Throwable -> L87
            java.lang.String r1 = r1.f27134c     // Catch: java.lang.Throwable -> L87
            boolean r1 = sg.bigo.ads.common.utils.C9132q.m30789a(r1)     // Catch: java.lang.Throwable -> L87
            if (r1 != 0) goto L40
            sg.bigo.ads.core.a.a r1 = sg.bigo.ads.core.p492a.C9230k.f27215c     // Catch: java.lang.Throwable -> L87
            java.lang.String r1 = r1.f27134c     // Catch: java.lang.Throwable -> L87
        L2d:
            r5.addAction(r1)     // Catch: java.lang.Throwable -> L87
            goto L40
        L31:
            sg.bigo.ads.core.a.a r1 = sg.bigo.ads.core.p492a.C9230k.f27215c     // Catch: java.lang.Throwable -> L87
            java.lang.String r1 = r1.f27133b     // Catch: java.lang.Throwable -> L87
            boolean r1 = sg.bigo.ads.common.utils.C9132q.m30789a(r1)     // Catch: java.lang.Throwable -> L87
            if (r1 != 0) goto L40
            sg.bigo.ads.core.a.a r1 = sg.bigo.ads.core.p492a.C9230k.f27215c     // Catch: java.lang.Throwable -> L87
            java.lang.String r1 = r1.f27133b     // Catch: java.lang.Throwable -> L87
            goto L2d
        L40:
            sg.bigo.ads.core.a.a r1 = sg.bigo.ads.core.p492a.C9230k.f27215c     // Catch: java.lang.Throwable -> L87
            java.lang.String r1 = r1.f27135d     // Catch: java.lang.Throwable -> L87
            boolean r1 = sg.bigo.ads.common.utils.C9132q.m30789a(r1)     // Catch: java.lang.Throwable -> L87
            if (r1 != 0) goto L51
            sg.bigo.ads.core.a.a r1 = sg.bigo.ads.core.p492a.C9230k.f27215c     // Catch: java.lang.Throwable -> L87
            java.lang.String r1 = r1.f27135d     // Catch: java.lang.Throwable -> L87
            r5.addAction(r1)     // Catch: java.lang.Throwable -> L87
        L51:
            sg.bigo.ads.core.a.a r1 = sg.bigo.ads.core.p492a.C9230k.f27215c     // Catch: java.lang.Throwable -> L87
            java.lang.String r1 = r1.f27136e     // Catch: java.lang.Throwable -> L87
            boolean r1 = sg.bigo.ads.common.utils.C9132q.m30789a(r1)     // Catch: java.lang.Throwable -> L87
            if (r1 != 0) goto L62
            sg.bigo.ads.core.a.a r1 = sg.bigo.ads.core.p492a.C9230k.f27215c     // Catch: java.lang.Throwable -> L87
            java.lang.String r1 = r1.f27136e     // Catch: java.lang.Throwable -> L87
            r5.addAction(r1)     // Catch: java.lang.Throwable -> L87
        L62:
            java.lang.String r1 = "package"
            r5.addDataScheme(r1)     // Catch: java.lang.Throwable -> L87
            sg.bigo.ads.core.a.k r1 = sg.bigo.ads.core.p492a.C9230k.f27214b     // Catch: java.lang.Throwable -> L87
            r3.registerReceiver(r1, r5)     // Catch: java.lang.Throwable -> L87
            java.lang.String r3 = "InstReceiver"
            java.lang.String r5 = "Register install receiver"
            r1 = 0
            r2 = 3
            sg.bigo.ads.common.p470k.C9080a.m30531a(r1, r2, r3, r5)     // Catch: java.lang.Throwable -> L87
        L75:
            sg.bigo.ads.core.a.k r3 = sg.bigo.ads.core.p492a.C9230k.f27214b     // Catch: java.lang.Throwable -> L87
            java.util.List<sg.bigo.ads.core.a.k$a> r3 = r3.f27216d     // Catch: java.lang.Throwable -> L87
            monitor-enter(r3)     // Catch: java.lang.Throwable -> L87
            sg.bigo.ads.core.a.k r5 = sg.bigo.ads.core.p492a.C9230k.f27214b     // Catch: java.lang.Throwable -> L84
            java.util.List<sg.bigo.ads.core.a.k$a> r5 = r5.f27216d     // Catch: java.lang.Throwable -> L84
            r5.add(r4)     // Catch: java.lang.Throwable -> L84
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L84
            monitor-exit(r0)
            return
        L84:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L84
            throw r4     // Catch: java.lang.Throwable -> L87
        L87:
            r3 = move-exception
            monitor-exit(r0)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: sg.bigo.ads.core.p492a.C9230k.m31033a(android.content.Context, sg.bigo.ads.core.a.k$a, sg.bigo.ads.core.a.a):void");
    }

    /* renamed from: a */
    private void m31034a(String str) {
        long currentTimeMillis = System.currentTimeMillis();
        synchronized (this.f27216d) {
            for (a aVar : this.f27216d) {
                if (aVar != null) {
                    aVar.mo31016b(str, currentTimeMillis);
                }
            }
        }
    }

    /* renamed from: a */
    static /* synthetic */ void m31035a(C9230k c9230k, Context context, Intent intent) {
        String action = intent.getAction();
        String replaceFirst = intent.getDataString().replaceFirst("package:", "");
        if (C9132q.m30789a((CharSequence) replaceFirst)) {
            return;
        }
        byte b2 = 0;
        boolean booleanExtra = intent.getBooleanExtra("android.intent.extra.REPLACING", false);
        C9080a.m30531a(0, 3, "InstReceiver", "handleReceiveInternal, " + replaceFirst + " update is " + booleanExtra + ", action=" + action);
        if (action.equals(f27215c.f27133b)) {
            if (!c9230k.f27217e.contains(replaceFirst)) {
                if (booleanExtra) {
                    return;
                }
                c9230k.m31032a(context, replaceFirst);
                return;
            } else {
                C9080a.m30532a(0, "InstReceiver", "handleReceiveInternal, " + replaceFirst + " in pkg set, return.");
                return;
            }
        }
        if (action.equals(f27215c.f27134c)) {
            if (booleanExtra) {
                return;
            }
            c9230k.m31032a(context, replaceFirst);
        } else if (!action.equals(f27215c.f27135d)) {
            if (action.equals(f27215c.f27136e)) {
                c9230k.m31036b(context, replaceFirst);
            }
        } else {
            if (booleanExtra) {
                return;
            }
            if (!C9118c.m30708a(context, f27215c.f27132a)) {
                c9230k.f27217e.add(replaceFirst);
                C9060c.m30440a(3, new b(c9230k.f27217e, replaceFirst, b2), f27213a);
            }
            c9230k.m31034a(replaceFirst);
        }
    }

    /* renamed from: b */
    private void m31036b(Context context, String str) {
        long m30713e = C9118c.m30713e(context, str);
        long m30714f = C9118c.m30714f(context, str);
        if (m30713e == 0) {
            m30713e = System.currentTimeMillis();
        }
        if (m30714f == 0) {
            m30714f = System.currentTimeMillis();
        }
        C9080a.m30531a(0, 3, "InstReceiver", "handler replaced, " + str + ", inst_ts=" + m30713e + ", update_ts=" + m30714f);
        synchronized (this.f27216d) {
            for (a aVar : this.f27216d) {
                if (aVar != null) {
                    aVar.mo31014a(str, m30713e, m30714f);
                }
            }
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(final Context context, final Intent intent) {
        if (intent == null || intent.getAction() == null) {
            return;
        }
        C9080a.m30531a(0, 3, "InstReceiver", "onReceive, ".concat(String.valueOf(intent)));
        C9060c.m30439a(3, new Runnable() { // from class: sg.bigo.ads.core.a.k.1
            @Override // java.lang.Runnable
            public final void run() {
                C9230k.m31035a(C9230k.this, context, intent);
            }
        });
    }
}

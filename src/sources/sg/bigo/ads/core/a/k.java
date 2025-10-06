package sg.bigo.ads.core.a;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import sg.bigo.ads.common.utils.q;

/* loaded from: classes4.dex */
public final class k extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    private static final long f19349a = TimeUnit.SECONDS.toMillis(3);

    /* renamed from: b, reason: collision with root package name */
    private static volatile k f19350b;

    /* renamed from: c, reason: collision with root package name */
    private static sg.bigo.ads.core.a.a f19351c;

    /* renamed from: d, reason: collision with root package name */
    private final List<a> f19352d = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    private final Set<String> f19353e = new HashSet();

    public interface a {
        void a(String str, long j2);

        void a(String str, long j2, long j3);

        void b(String str, long j2);
    }

    static class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        private final Set<String> f19357a;

        /* renamed from: b, reason: collision with root package name */
        private final String f19358b;

        private b(Set<String> set, String str) {
            this.f19357a = set;
            this.f19358b = str;
        }

        /* synthetic */ b(Set set, String str, byte b2) {
            this(set, str);
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f19357a.remove(this.f19358b);
        }
    }

    private void a(Context context, String str) {
        long e2 = sg.bigo.ads.common.utils.c.e(context, str);
        long f2 = sg.bigo.ads.common.utils.c.f(context, str);
        if (e2 == 0) {
            e2 = System.currentTimeMillis();
        }
        sg.bigo.ads.common.k.a.a(0, 3, "InstReceiver", "handler inst, " + str + " inst, inst_ts=" + e2 + ", update_ts=" + f2);
        if (e2 == f2 || f2 == 0) {
            synchronized (this.f19352d) {
                for (a aVar : this.f19352d) {
                    if (aVar != null) {
                        aVar.a(str, e2);
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004a A[Catch: all -> 0x0087, TryCatch #1 {, blocks: (B:4:0x0003, B:6:0x0009, B:8:0x001f, B:10:0x0029, B:11:0x002d, B:12:0x0040, B:14:0x004a, B:15:0x0051, B:17:0x005b, B:18:0x0062, B:19:0x0031, B:21:0x003b, B:22:0x0075, B:23:0x0079, B:33:0x0086, B:25:0x007a, B:26:0x0081), top: B:3:0x0003, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005b A[Catch: all -> 0x0087, TryCatch #1 {, blocks: (B:4:0x0003, B:6:0x0009, B:8:0x001f, B:10:0x0029, B:11:0x002d, B:12:0x0040, B:14:0x004a, B:15:0x0051, B:17:0x005b, B:18:0x0062, B:19:0x0031, B:21:0x003b, B:22:0x0075, B:23:0x0079, B:33:0x0086, B:25:0x007a, B:26:0x0081), top: B:3:0x0003, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static synchronized void a(android.content.Context r3, sg.bigo.ads.core.a.k.a r4, sg.bigo.ads.core.a.a r5) {
        /*
            java.lang.Class<sg.bigo.ads.core.a.k> r0 = sg.bigo.ads.core.a.k.class
            monitor-enter(r0)
            sg.bigo.ads.core.a.k.f19351c = r5     // Catch: java.lang.Throwable -> L87
            sg.bigo.ads.core.a.k r5 = sg.bigo.ads.core.a.k.f19350b     // Catch: java.lang.Throwable -> L87
            if (r5 != 0) goto L75
            sg.bigo.ads.core.a.k r5 = new sg.bigo.ads.core.a.k     // Catch: java.lang.Throwable -> L87
            r5.<init>()     // Catch: java.lang.Throwable -> L87
            sg.bigo.ads.core.a.k.f19350b = r5     // Catch: java.lang.Throwable -> L87
            android.content.IntentFilter r5 = new android.content.IntentFilter     // Catch: java.lang.Throwable -> L87
            r5.<init>()     // Catch: java.lang.Throwable -> L87
            sg.bigo.ads.core.a.a r1 = sg.bigo.ads.core.a.k.f19351c     // Catch: java.lang.Throwable -> L87
            java.lang.String r1 = r1.f19268a     // Catch: java.lang.Throwable -> L87
            boolean r1 = sg.bigo.ads.common.utils.c.a(r3, r1)     // Catch: java.lang.Throwable -> L87
            if (r1 == 0) goto L31
            sg.bigo.ads.core.a.a r1 = sg.bigo.ads.core.a.k.f19351c     // Catch: java.lang.Throwable -> L87
            java.lang.String r1 = r1.f19270c     // Catch: java.lang.Throwable -> L87
            boolean r1 = sg.bigo.ads.common.utils.q.a(r1)     // Catch: java.lang.Throwable -> L87
            if (r1 != 0) goto L40
            sg.bigo.ads.core.a.a r1 = sg.bigo.ads.core.a.k.f19351c     // Catch: java.lang.Throwable -> L87
            java.lang.String r1 = r1.f19270c     // Catch: java.lang.Throwable -> L87
        L2d:
            r5.addAction(r1)     // Catch: java.lang.Throwable -> L87
            goto L40
        L31:
            sg.bigo.ads.core.a.a r1 = sg.bigo.ads.core.a.k.f19351c     // Catch: java.lang.Throwable -> L87
            java.lang.String r1 = r1.f19269b     // Catch: java.lang.Throwable -> L87
            boolean r1 = sg.bigo.ads.common.utils.q.a(r1)     // Catch: java.lang.Throwable -> L87
            if (r1 != 0) goto L40
            sg.bigo.ads.core.a.a r1 = sg.bigo.ads.core.a.k.f19351c     // Catch: java.lang.Throwable -> L87
            java.lang.String r1 = r1.f19269b     // Catch: java.lang.Throwable -> L87
            goto L2d
        L40:
            sg.bigo.ads.core.a.a r1 = sg.bigo.ads.core.a.k.f19351c     // Catch: java.lang.Throwable -> L87
            java.lang.String r1 = r1.f19271d     // Catch: java.lang.Throwable -> L87
            boolean r1 = sg.bigo.ads.common.utils.q.a(r1)     // Catch: java.lang.Throwable -> L87
            if (r1 != 0) goto L51
            sg.bigo.ads.core.a.a r1 = sg.bigo.ads.core.a.k.f19351c     // Catch: java.lang.Throwable -> L87
            java.lang.String r1 = r1.f19271d     // Catch: java.lang.Throwable -> L87
            r5.addAction(r1)     // Catch: java.lang.Throwable -> L87
        L51:
            sg.bigo.ads.core.a.a r1 = sg.bigo.ads.core.a.k.f19351c     // Catch: java.lang.Throwable -> L87
            java.lang.String r1 = r1.f19272e     // Catch: java.lang.Throwable -> L87
            boolean r1 = sg.bigo.ads.common.utils.q.a(r1)     // Catch: java.lang.Throwable -> L87
            if (r1 != 0) goto L62
            sg.bigo.ads.core.a.a r1 = sg.bigo.ads.core.a.k.f19351c     // Catch: java.lang.Throwable -> L87
            java.lang.String r1 = r1.f19272e     // Catch: java.lang.Throwable -> L87
            r5.addAction(r1)     // Catch: java.lang.Throwable -> L87
        L62:
            java.lang.String r1 = "package"
            r5.addDataScheme(r1)     // Catch: java.lang.Throwable -> L87
            sg.bigo.ads.core.a.k r1 = sg.bigo.ads.core.a.k.f19350b     // Catch: java.lang.Throwable -> L87
            r3.registerReceiver(r1, r5)     // Catch: java.lang.Throwable -> L87
            java.lang.String r3 = "InstReceiver"
            java.lang.String r5 = "Register install receiver"
            r1 = 0
            r2 = 3
            sg.bigo.ads.common.k.a.a(r1, r2, r3, r5)     // Catch: java.lang.Throwable -> L87
        L75:
            sg.bigo.ads.core.a.k r3 = sg.bigo.ads.core.a.k.f19350b     // Catch: java.lang.Throwable -> L87
            java.util.List<sg.bigo.ads.core.a.k$a> r3 = r3.f19352d     // Catch: java.lang.Throwable -> L87
            monitor-enter(r3)     // Catch: java.lang.Throwable -> L87
            sg.bigo.ads.core.a.k r5 = sg.bigo.ads.core.a.k.f19350b     // Catch: java.lang.Throwable -> L84
            java.util.List<sg.bigo.ads.core.a.k$a> r5 = r5.f19352d     // Catch: java.lang.Throwable -> L84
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
        throw new UnsupportedOperationException("Method not decompiled: sg.bigo.ads.core.a.k.a(android.content.Context, sg.bigo.ads.core.a.k$a, sg.bigo.ads.core.a.a):void");
    }

    private void a(String str) {
        long currentTimeMillis = System.currentTimeMillis();
        synchronized (this.f19352d) {
            for (a aVar : this.f19352d) {
                if (aVar != null) {
                    aVar.b(str, currentTimeMillis);
                }
            }
        }
    }

    static /* synthetic */ void a(k kVar, Context context, Intent intent) {
        String action = intent.getAction();
        String replaceFirst = intent.getDataString().replaceFirst("package:", "");
        if (q.a((CharSequence) replaceFirst)) {
            return;
        }
        byte b2 = 0;
        boolean booleanExtra = intent.getBooleanExtra("android.intent.extra.REPLACING", false);
        sg.bigo.ads.common.k.a.a(0, 3, "InstReceiver", "handleReceiveInternal, " + replaceFirst + " update is " + booleanExtra + ", action=" + action);
        if (action.equals(f19351c.f19269b)) {
            if (!kVar.f19353e.contains(replaceFirst)) {
                if (booleanExtra) {
                    return;
                }
                kVar.a(context, replaceFirst);
                return;
            } else {
                sg.bigo.ads.common.k.a.a(0, "InstReceiver", "handleReceiveInternal, " + replaceFirst + " in pkg set, return.");
                return;
            }
        }
        if (action.equals(f19351c.f19270c)) {
            if (booleanExtra) {
                return;
            }
            kVar.a(context, replaceFirst);
        } else if (!action.equals(f19351c.f19271d)) {
            if (action.equals(f19351c.f19272e)) {
                kVar.b(context, replaceFirst);
            }
        } else {
            if (booleanExtra) {
                return;
            }
            if (!sg.bigo.ads.common.utils.c.a(context, f19351c.f19268a)) {
                kVar.f19353e.add(replaceFirst);
                sg.bigo.ads.common.f.c.a(3, new b(kVar.f19353e, replaceFirst, b2), f19349a);
            }
            kVar.a(replaceFirst);
        }
    }

    private void b(Context context, String str) {
        long e2 = sg.bigo.ads.common.utils.c.e(context, str);
        long f2 = sg.bigo.ads.common.utils.c.f(context, str);
        if (e2 == 0) {
            e2 = System.currentTimeMillis();
        }
        if (f2 == 0) {
            f2 = System.currentTimeMillis();
        }
        sg.bigo.ads.common.k.a.a(0, 3, "InstReceiver", "handler replaced, " + str + ", inst_ts=" + e2 + ", update_ts=" + f2);
        synchronized (this.f19352d) {
            for (a aVar : this.f19352d) {
                if (aVar != null) {
                    aVar.a(str, e2, f2);
                }
            }
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(final Context context, final Intent intent) {
        if (intent == null || intent.getAction() == null) {
            return;
        }
        sg.bigo.ads.common.k.a.a(0, 3, "InstReceiver", "onReceive, ".concat(String.valueOf(intent)));
        sg.bigo.ads.common.f.c.a(3, new Runnable() { // from class: sg.bigo.ads.core.a.k.1
            @Override // java.lang.Runnable
            public final void run() {
                k.a(k.this, context, intent);
            }
        });
    }
}
